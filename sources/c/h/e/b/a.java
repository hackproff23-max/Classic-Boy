package c.h.e.b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import d.b.a.a.b.l.o;
import d.c.a.v0.g;
import d.c.a.v0.q;
import d.c.a.v0.q1;
import d.c.a.v0.r;
import d.c.a.v0.s;
import d.c.a.v0.w;
import d.c.a.v0.x;
import d.c.a.v0.y;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static float a(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            return f;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f;
        }
    }

    public static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str, 16);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String a(String str) {
        new File(str).getParentFile().mkdirs();
        try {
            try {
                new FileOutputStream(str).close();
                return str;
            } catch (IOException e2) {
                e2.printStackTrace();
                g.a("CBLOG_ERROR", "Create empty file failed");
                return null;
            }
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
            g.a("CBLOG_ERROR", "Create empty file failed");
            return null;
        }
    }

    public static List<File> a(File file, FileFilter fileFilter) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles(fileFilter);
        if (fileArrListFiles != null) {
            Collections.addAll(arrayList, fileArrListFiles);
            Collections.sort(arrayList, new s(null));
        }
        return arrayList;
    }

    public static List<File> a(File file, boolean z, boolean z2, int i, w wVar) {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        if (file.isDirectory()) {
            int i2 = i + 1;
            if (i <= 32 && ((!z2 || !file.getName().startsWith(InstructionFileId.DOT)) && (fileArrListFiles = file.listFiles()) != null)) {
                for (File file2 : fileArrListFiles) {
                    if (wVar != null && wVar.a()) {
                        break;
                    }
                    if (file2.isDirectory() && z) {
                        arrayList.addAll(a(file2, z, z2, i2, wVar));
                    } else {
                        arrayList.add(file2);
                    }
                }
            }
        } else {
            arrayList.add(file);
        }
        return arrayList;
    }

    public static void a(File file, String str) {
        FileWriter fileWriter = new FileWriter(file);
        fileWriter.write(str);
        fileWriter.close();
    }

    public static void a(File file, boolean z, boolean z2, boolean z3, List<CharSequence> list, List<String> list2, FileFilter fileFilter) {
        if (file.exists()) {
            if (file.isFile()) {
                file = file.getParentFile();
            }
            if (file.getParentFile() == null) {
                z = false;
            }
            list.clear();
            list2.clear();
            if (z) {
                list.add(q1.f("<b>..</b>"));
                list2.add(file.getParentFile().getPath());
            }
            q qVar = null;
            if (z2) {
                for (File file2 : (ArrayList) a(file, new x(qVar))) {
                    StringBuilder sbA = d.a.a.a.a.a("<b>");
                    sbA.append(file2.getName());
                    sbA.append("</b>");
                    list.add(q1.f(sbA.toString()));
                    list2.add(file2.getPath());
                }
            }
            if (z3) {
                if (fileFilter == null) {
                    fileFilter = new y(qVar);
                }
                for (File file3 : (ArrayList) a(file, fileFilter)) {
                    list.add(q1.f(file3.getName()));
                    list2.add(file3.getPath());
                }
            }
        }
    }

    public static boolean a(Context context, File file, String str, FileFilter fileFilter, r rVar) {
        o.a(context, str, null, file, true, true, true, false, fileFilter, new q(rVar, context, str, fileFilter));
        return true;
    }

    public static boolean a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean a(File file, File file2) {
        return a(file, file2, false);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean a(File file, File file2, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        IOException e2;
        FileNotFoundException e3;
        FileOutputStream fileOutputStream;
        Throwable th;
        String str;
        if (file == null) {
            str = "src null in method 'copyFile'";
        } else if (file2 == null) {
            str = "dest null in method 'copyFile'";
        } else {
            if (file.isDirectory()) {
                String[] list = file.list();
                file2.mkdirs();
                boolean z2 = true;
                for (String str2 : list) {
                    z2 = z2 && a(new File(file, str2), new File(file2, str2), z);
                }
                return z2;
            }
            File parentFile = file2.getParentFile();
            if (parentFile == null) {
                str = "dest parent folder null in method 'copyFile'";
            } else {
                parentFile.mkdirs();
                if (file2.exists() && z && !file2.isDirectory()) {
                    String str3 = file2.getAbsolutePath() + ".bak";
                    File file3 = new File(str3);
                    int i = 1;
                    while (file3.exists()) {
                        file3 = new File(d.a.a.a.a.a(str3, i));
                        i++;
                    }
                    a(file2, file3);
                }
                FileOutputStream fileOutputStream2 = null;
                fileOutputStream2 = null;
                fileOutputStream2 = null;
                FileInputStream fileInputStream2 = null;
                fileOutputStream2 = null;
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                            }
                            fileInputStream.close();
                            fileOutputStream.close();
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                            return true;
                        } catch (FileNotFoundException e4) {
                            e3 = e4;
                            fileInputStream2 = fileInputStream;
                            try {
                                Log.e("FileUtil", "FileNotFoundException in method 'copyFile': " + e3.getMessage());
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (fileInputStream2 != null) {
                                    try {
                                        fileInputStream2.close();
                                    } catch (IOException unused4) {
                                    }
                                }
                                return false;
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream = fileInputStream2;
                                fileOutputStream2 = fileOutputStream;
                                th = th;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e5) {
                            e2 = e5;
                            fileOutputStream2 = fileOutputStream;
                            try {
                                Log.e("FileUtil", "IOException in method 'copyFile': " + e2.getMessage());
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException unused7) {
                                    }
                                }
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused8) {
                                    }
                                }
                                return false;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileOutputStream2 = fileOutputStream;
                            th = th;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e6) {
                        e3 = e6;
                        fileOutputStream = null;
                    } catch (IOException e7) {
                        e2 = e7;
                    } catch (Throwable th5) {
                        th = th5;
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e8) {
                    e3 = e8;
                    fileOutputStream = null;
                } catch (IOException e9) {
                    e2 = e9;
                    fileInputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    fileInputStream = null;
                }
            }
        }
        Log.e("FileUtil", str);
        return false;
    }

    public static boolean a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (NumberFormatException unused) {
            return z;
        }
    }

    public static String[] a(String[] strArr, boolean z) {
        try {
            Process processExec = Runtime.getRuntime().exec(strArr);
            if (!z) {
                return null;
            }
            processExec.waitFor();
            LinkedList linkedList = new LinkedList();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                linkedList.add(line);
            }
            bufferedReader.close();
            if (linkedList.size() > 0) {
                return (String[]) linkedList.toArray(new String[linkedList.size()]);
            }
            return null;
        } catch (IOException | InterruptedException unused) {
            return null;
        }
    }

    public static int b(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return str.startsWith("0x") || str.startsWith("0X") ? Integer.decode(str).intValue() : Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String b(File file) {
        if (file == null) {
            return null;
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(InstructionFileId.DOT);
        return iLastIndexOf > 0 ? name.substring(0, iLastIndexOf) : name;
    }

    public static String c(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            return Charset.forName("UTF-8").decode(channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size())).toString();
        } finally {
            fileInputStream.close();
        }
    }
}
