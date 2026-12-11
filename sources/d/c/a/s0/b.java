package d.c.a.s0;

import android.content.res.AssetManager;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, c> f2601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedList<c> f2602c;

    public static class a {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0099b f2604c;

        public a(int i, String str, C0099b c0099b) {
            this.a = 0;
            this.f2603b = "";
            this.f2604c = null;
            this.a = i;
            this.f2603b = str;
            this.f2604c = c0099b;
        }
    }

    /* JADX INFO: renamed from: d.c.a.s0.b$b, reason: collision with other inner class name */
    public static class C0099b {
        public String a;

        public C0099b(String str, String str2) {
            this.a = str2;
        }
    }

    public static class c {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap<String, C0099b> f2605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LinkedList<a> f2606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2607d;

        public c(String str) {
            this.f2607d = null;
            this.f2605b = new HashMap<>();
            this.f2606c = new LinkedList<>();
            if (!TextUtils.isEmpty(str) && !str.equals("[<sectionless!>]")) {
                this.f2606c.add(new a(1, d.a.a.a.a.a("[", str, "]\n"), null));
            }
            this.a = str;
        }

        public c(String str, BufferedReader bufferedReader) {
            int iIndexOf;
            int iIndexOf2;
            int iIndexOf3;
            this.f2607d = null;
            this.f2605b = new HashMap<>();
            this.f2606c = new LinkedList<>();
            if (!TextUtils.isEmpty(str) && !str.equals("[<sectionless!>]")) {
                this.f2606c.add(new a(1, d.a.a.a.a.a("[", str, "]\n"), null));
            }
            this.a = str;
            if (bufferedReader == null) {
                return;
            }
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        return;
                    }
                    String strTrim = line.trim();
                    if (strTrim.length() < 1 || strTrim.substring(0, 1).equals("#") || strTrim.substring(0, 1).equals(";") || (strTrim.length() > 1 && strTrim.substring(0, 2).equals("//"))) {
                        this.f2606c.add(new a(0, line + "\n", null));
                    } else {
                        if (!strTrim.contains(UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR)) {
                            if (strTrim.contains("[") && strTrim.length() >= 3 && strTrim.contains("]") && (iIndexOf2 = strTrim.indexOf(93)) > (iIndexOf3 = (iIndexOf = strTrim.indexOf(91)) + 1) && iIndexOf != -1 && iIndexOf2 != -1) {
                                this.f2607d = strTrim.substring(iIndexOf3, iIndexOf2).trim();
                                return;
                            }
                            return;
                        }
                        int iIndexOf4 = strTrim.indexOf(61);
                        if (iIndexOf4 < 1) {
                            return;
                        }
                        if (iIndexOf4 < strTrim.length() - 1) {
                            String strTrim2 = strTrim.substring(0, iIndexOf4).trim();
                            if (strTrim2.length() < 1) {
                                return;
                            }
                            String strTrim3 = strTrim.substring(iIndexOf4 + 1, strTrim.length()).trim();
                            if (strTrim3.length() > 0) {
                                C0099b c0099b = this.f2605b.get(strTrim2);
                                if (c0099b != null) {
                                    c0099b.a = strTrim3;
                                } else {
                                    C0099b c0099b2 = new C0099b(strTrim2, strTrim3);
                                    this.f2606c.add(new a(2, line + "\n", c0099b2));
                                    this.f2605b.put(strTrim2, c0099b2);
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (IOException unused) {
                    return;
                }
            }
        }

        public String a(String str) {
            C0099b c0099b;
            if (this.f2605b == null || TextUtils.isEmpty(str) || (c0099b = this.f2605b.get(str)) == null) {
                return null;
            }
            return c0099b.a;
        }

        public void a(FileWriter fileWriter) {
            String strA;
            int iIndexOf;
            for (a aVar : this.f2606c) {
                if (aVar != null) {
                    if (aVar.a != 2) {
                        strA = aVar.f2603b;
                    } else if (aVar.f2603b.contains(UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR) && aVar.f2604c != null && (iIndexOf = aVar.f2603b.indexOf(61)) >= 1 && iIndexOf < aVar.f2603b.length()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(aVar.f2603b.substring(0, iIndexOf + 1));
                        strA = d.a.a.a.a.a(sb, aVar.f2604c.a, "\n");
                    }
                    fileWriter.write(strA);
                }
            }
        }

        public void a(String str, String str2) {
            C0099b c0099b = this.f2605b.get(str);
            if (c0099b != null) {
                c0099b.a = str2;
                return;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            C0099b c0099b2 = new C0099b(str, str2);
            this.f2606c.add(new a(2, str + UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR + str2 + "\n", c0099b2));
            this.f2605b.put(str, c0099b2);
        }
    }

    public b(AssetManager assetManager, String str) {
        this.a = null;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
        if (this.f2601b == null) {
            this.f2601b = new HashMap<>();
        }
        if (this.f2602c == null) {
            this.f2602c = new LinkedList<>();
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assetManager.open(str), "UTF-8"));
            String str2 = "[<sectionless!>]";
            c cVar = new c("[<sectionless!>]", bufferedReader);
            while (true) {
                this.f2601b.put(str2, cVar);
                this.f2602c.add(cVar);
                if (TextUtils.isEmpty(cVar.f2607d)) {
                    bufferedReader.close();
                    return;
                } else {
                    str2 = cVar.f2607d;
                    cVar = new c(str2, bufferedReader);
                }
            }
        } catch (IOException | Exception unused) {
        }
    }

    public b(String str) throws IOException {
        this.a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
        if (this.f2601b == null) {
            this.f2601b = new HashMap<>();
        }
        if (this.f2602c == null) {
            this.f2602c = new LinkedList<>();
        }
        if (!d.a.a.a.a.b(str)) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str), "UTF-8"));
            String str2 = "[<sectionless!>]";
            c cVar = new c("[<sectionless!>]", bufferedReader);
            while (true) {
                this.f2601b.put(str2, cVar);
                this.f2602c.add(cVar);
                if (TextUtils.isEmpty(cVar.f2607d)) {
                    bufferedReader.close();
                    return;
                } else {
                    str2 = cVar.f2607d;
                    cVar = new c(str2, bufferedReader);
                }
            }
        } catch (FileNotFoundException | IOException | Exception unused) {
        }
    }

    public c a(String str) {
        HashMap<String, c> map = this.f2601b;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public String a(String str, String str2) {
        c cVar;
        HashMap<String, C0099b> map;
        C0099b c0099b;
        HashMap<String, c> map2 = this.f2601b;
        if (map2 == null || (cVar = map2.get(str)) == null || (map = cVar.f2605b) == null || (c0099b = map.get(str2)) == null) {
            return null;
        }
        return c0099b.a;
    }

    public void a() {
        HashMap<String, c> map = this.f2601b;
        if (map != null) {
            map.clear();
        }
        LinkedList<c> linkedList = this.f2602c;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    public void a(String str, String str2, String str3) {
        HashMap<String, c> map = this.f2601b;
        if (map == null) {
            return;
        }
        c cVar = map.get(str);
        if (cVar == null) {
            cVar = new c(str);
            this.f2601b.put(str, cVar);
            this.f2602c.add(cVar);
        }
        cVar.a(str2, str3);
    }

    public boolean a(c cVar) {
        if (cVar == null) {
            return false;
        }
        if (this.f2601b == null) {
            this.f2601b = new HashMap<>();
        }
        if (this.f2602c == null) {
            this.f2602c = new LinkedList<>();
        }
        this.f2601b.put(cVar.a, cVar);
        this.f2602c.add(cVar);
        return true;
    }

    public synchronized boolean a(String str, String str2, boolean z) {
        if (this.f2601b == null) {
            return z;
        }
        c cVar = this.f2601b.get(str);
        if (cVar != null && cVar.f2605b != null) {
            C0099b c0099b = cVar.f2605b.get(str2);
            if (c0099b == null) {
                return z;
            }
            return c.h.e.b.a.a(c0099b.a, z);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    public boolean b() throws Throwable {
        FileWriter fileWriter;
        IOException e2;
        StringBuilder sb;
        String string;
        if (TextUtils.isEmpty(this.a)) {
            string = "Filename not specified in method save()";
        } else if (this.f2602c == null) {
            string = "No config data to save in method save()";
        } else {
            File file = new File(this.a);
            ?? Exists = file.exists();
            if (Exists == 0 || file.delete()) {
                FileWriter fileWriter2 = 0;
                try {
                    try {
                        fileWriter = new FileWriter(this.a);
                        try {
                            for (c cVar : this.f2602c) {
                                if (cVar != null) {
                                    cVar.a(fileWriter);
                                }
                            }
                            fileWriter.flush();
                            try {
                                fileWriter.close();
                            } catch (IOException e3) {
                                e = e3;
                                sb = new StringBuilder();
                                sb.append("IOException closing file ");
                                sb.append(this.a);
                                sb.append(", error message: ");
                                sb.append(e.getMessage());
                                Log.e("ConfigFile", sb.toString());
                                return false;
                            }
                        } catch (IOException e4) {
                            e2 = e4;
                            Log.e("ConfigFile", "IOException creating file " + this.a + ", error message: " + e2.getMessage());
                            if (fileWriter == null) {
                                return false;
                            }
                            try {
                                fileWriter.close();
                            } catch (IOException e5) {
                                e = e5;
                                sb = new StringBuilder();
                                sb.append("IOException closing file ");
                                sb.append(this.a);
                                sb.append(", error message: ");
                                sb.append(e.getMessage());
                                Log.e("ConfigFile", sb.toString());
                                return false;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileWriter2 = Exists;
                        if (fileWriter2 != 0) {
                            try {
                                fileWriter2.close();
                            } catch (IOException e6) {
                                StringBuilder sbA = d.a.a.a.a.a("IOException closing file ");
                                sbA.append(this.a);
                                sbA.append(", error message: ");
                                sbA.append(e6.getMessage());
                                Log.e("ConfigFile", sbA.toString());
                            }
                        }
                        throw th;
                    }
                } catch (IOException e7) {
                    fileWriter = null;
                    e2 = e7;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileWriter2 != 0) {
                        fileWriter2.close();
                    }
                    throw th;
                }
                return true;
            }
            StringBuilder sbA2 = d.a.a.a.a.a("Error deleting file ");
            sbA2.append(this.a);
            string = sbA2.toString();
        }
        Log.e("ConfigFile", string);
        return false;
    }

    public boolean b(String str) {
        if (this.f2601b.remove(str) == null) {
            return false;
        }
        int size = this.f2602c.size();
        for (int i = 0; i < size; i++) {
            if (this.f2602c.get(i).a.equals(str)) {
                this.f2602c.remove(i);
                return true;
            }
        }
        return false;
    }
}
