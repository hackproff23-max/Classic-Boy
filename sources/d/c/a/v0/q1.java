package d.c.a.v0;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.RuntimeHttpUtils;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.settings.AppData;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class q1 {
    public static boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2762b;

    static {
        "0123456789ABCDEF".toCharArray();
        f2762b = new String[]{".html", ".htm", ".txt", ".bmp", ".png", ".jpg", ".doc", ".docx", ".pdf"};
    }

    public static int a(int i, int i2) {
        double dRandom = Math.random();
        double d2 = (i2 - i) + 1;
        Double.isNaN(d2);
        return ((int) (dRandom * d2)) + i;
    }

    public static int a(Context context, int i) {
        return Math.round(i * context.getResources().getDisplayMetrics().density);
    }

    public static int a(ZipFile zipFile, ZipEntry zipEntry, byte[] bArr) {
        if (zipEntry.isDirectory()) {
            StringBuilder sbA = d.a.a.a.a.a("Error! .zip entry '");
            sbA.append(zipEntry.getName());
            sbA.append("' is a directory, not a file");
            g.a("CBLOG_ERROR", sbA.toString());
            return 0;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
            try {
                int i = bufferedInputStream.read(bArr);
                bufferedInputStream.close();
                return i;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable unused) {
                    }
                    throw th2;
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static long a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static Bitmap a(Context context, String str, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = i;
        options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
        return BitmapFactory.decodeFile(str, options);
    }

    public static Point a(int i, int i2, int i3) {
        float f;
        float f2;
        float f3 = i3;
        float fSqrt = ((float) Math.sqrt(0.5d)) * f3;
        float f4 = i < 0 ? -1.0f : 1.0f;
        float f5 = i2 >= 0 ? 1.0f : -1.0f;
        Point point = new Point();
        point.x = i;
        point.y = i2;
        float f6 = i;
        float f7 = i2;
        if (f4 * f6 > f5 * f7) {
            f = f4 * f3;
            f2 = 0.0f;
        } else {
            f = 0.0f;
            f2 = f5 * f3;
        }
        a(0.0f, 0.0f, f6, f7, f, f2, f4 * fSqrt, f5 * fSqrt, point);
        return point;
    }

    @TargetApi(17)
    public static DisplayMetrics a(View view, boolean z) {
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        if (!(context instanceof Activity)) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (AppData.K && z) {
            ((Activity) context).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    public static <T extends Comparable<? super T>> T a(T t, T t2, T t3) {
        if (t.compareTo(t3) >= 0) {
            t = t3;
        }
        return t.compareTo(t2) > 0 ? t : t2;
    }

    public static String a(InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line);
                sb.append("\n");
            }
        } catch (IOException unused) {
            return "";
        }
    }

    public static String a(String str) {
        int iIndexOf;
        if (str == null || str.length() < 3 || (iIndexOf = str.indexOf(32)) < 1 || iIndexOf >= str.length() - 1) {
            return null;
        }
        if (str.length() == 17) {
            return str.toUpperCase(Locale.US);
        }
        StringBuilder sbA = d.a.a.a.a.a("00000000");
        sbA.append(str.substring(0, iIndexOf).toUpperCase(Locale.US).trim());
        String string = sbA.toString();
        StringBuilder sbA2 = d.a.a.a.a.a("00000000");
        sbA2.append(str.substring(iIndexOf + 1, str.length()).toUpperCase(Locale.US).trim());
        String string2 = sbA2.toString();
        return string.substring(string.length() - 8, string.length()) + RuntimeHttpUtils.SPACE + string2.substring(string2.length() - 8, string2.length());
    }

    public static String a(String str, char c2) {
        if (str == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != c2) {
                stringBuffer.append(cCharAt);
            }
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        return stringBuffer.toString();
    }

    public static String a(ZipFile zipFile, ZipEntry zipEntry, File file) {
        if (zipEntry.isDirectory()) {
            StringBuilder sbA = d.a.a.a.a.a("Error! .zip entry '");
            sbA.append(zipEntry.getName());
            sbA.append("' is a directory, not a file");
            g.a("CBLOG_ERROR", sbA.toString());
            return null;
        }
        a = false;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = bufferedInputStream.read(bArr, 0, 1024);
                        if (i < 0) {
                            bufferedOutputStream.close();
                            bufferedInputStream.close();
                            return file.getAbsolutePath();
                        }
                        if (a) {
                            bufferedOutputStream.close();
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                            bufferedInputStream.close();
                            return null;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable unused) {
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String a(ZipFile zipFile, ZipEntry zipEntry, String str, String str2) throws IOException {
        File file;
        if (zipEntry.isDirectory()) {
            StringBuilder sbA = d.a.a.a.a.a("Error! .zip entry '");
            sbA.append(zipEntry.getName());
            sbA.append("' is a directory, not a file");
            String string = sbA.toString();
            m.f2725b = string;
            Log.e("Utility", string);
            return null;
        }
        a = false;
        if (str2 != null) {
            file = new File(str, str2);
        } else {
            file = new File(str, zipEntry.getName());
            if (!file.getCanonicalPath().startsWith(str)) {
                throw new SecurityException("Zip Path Traversal Vulnerability!");
            }
        }
        String absolutePath = file.getAbsolutePath();
        if (file.exists() && file.length() == zipEntry.getSize()) {
            StringBuilder sbA2 = d.a.a.a.a.a("UNZIP File:");
            sbA2.append(file.getName());
            sbA2.append(" exists !");
            Log.w(EmuFunctionJni.LOG_TAG, sbA2.toString());
            return absolutePath;
        }
        file.getParentFile().mkdirs();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        byte[] bArr = new byte[1024];
        while (true) {
            int i = bufferedInputStream.read(bArr, 0, 1024);
            if (i < 0) {
                bufferedOutputStream.close();
                bufferedInputStream.close();
                return absolutePath;
            }
            if (a) {
                Log.w(EmuFunctionJni.LOG_TAG, "[unzipEntry] Extracting is cancelled!");
                bufferedOutputStream.close();
                bufferedInputStream.close();
                return null;
            }
            bufferedOutputStream.write(bArr, 0, i);
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            while (string.length() < 32) {
                string = d.a.a.a.a.b("0", string);
            }
            return string;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String a(String... strArr) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line + "\n");
            }
        } catch (IOException unused) {
            return "";
        }
    }

    public static void a(Context context, AppData appData) {
        byte[] bArr = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(7)];
        EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr, appData.h ? 11 : 7);
        String str = new String(bArr);
        byte[] bArr2 = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(9)];
        EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr2, 9);
        String str2 = new String(bArr2);
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", str, null));
        intent.putExtra("android.intent.extra.SUBJECT", str2);
        context.startActivity(Intent.createChooser(intent, "Send email..."));
    }

    public static void a(Context context, String str) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public static boolean a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Point point) {
        float f9 = f3 - f;
        float f10 = f4 - f2;
        float f11 = f7 - f5;
        float f12 = f8 - f6;
        float f13 = (f9 * f12) + ((-f11) * f10);
        if (f13 == 0.0f) {
            return false;
        }
        float f14 = f - f5;
        float f15 = f2 - f6;
        float f16 = ((f9 * f15) + ((-f10) * f14)) / f13;
        float f17 = ((f11 * f15) - (f12 * f14)) / f13;
        if (f16 < 0.0f || f16 >= 1.0f || f17 < 0.0f || f17 > 1.0f) {
            return false;
        }
        point.x = (int) ((f9 * f17) + f);
        point.y = (int) ((f17 * f10) + f2);
        return true;
    }

    public static boolean a(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.widthPixels;
        int i = displayMetrics.densityDpi;
        float f2 = f / i;
        float f3 = displayMetrics.heightPixels / i;
        return ((float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)))) >= 7.0f;
    }

    public static boolean a(String str, String str2, int i) {
        if (str2 == null) {
            return false;
        }
        if (i == 0) {
            return str.equals(str2);
        }
        if (i == 1) {
            return str2.startsWith(str);
        }
        if (i == 3) {
            return str2.contains(str);
        }
        if (i != 2) {
            return false;
        }
        int length = str.length();
        if (length <= 0) {
            return str2.length() <= 0;
        }
        int length2 = str2.length();
        char cCharAt = str.charAt(0);
        int i2 = 0;
        int i3 = 0;
        while (i2 < length && i3 < length2) {
            i2++;
            char cCharAt2 = i2 < length ? str.charAt(i2) : (char) 0;
            boolean z = cCharAt == '\\';
            if (z) {
                i2++;
                char c2 = cCharAt2;
                cCharAt2 = i2 < length ? str.charAt(i2) : (char) 0;
                cCharAt = c2;
            }
            if (cCharAt2 == '*') {
                if (z || cCharAt != '.') {
                    while (str2.charAt(i3) == cCharAt && (i3 = i3 + 1) < length2) {
                    }
                    i2++;
                    cCharAt = i2 < length ? str.charAt(i2) : (char) 0;
                } else {
                    if (i2 >= length - 1) {
                        return true;
                    }
                    int i4 = i2 + 1;
                    char cCharAt3 = str.charAt(i4);
                    if (cCharAt3 == '\\') {
                        i4++;
                        cCharAt3 = i4 < length ? str.charAt(i4) : (char) 0;
                    }
                    while (str2.charAt(i3) != cCharAt3 && (i3 = i3 + 1) < length2) {
                    }
                    if (i3 == length2) {
                        return false;
                    }
                    i2 = i4 + 1;
                    cCharAt = i2 < length ? str.charAt(i2) : (char) 0;
                    i3++;
                }
            } else {
                if (cCharAt != '.' && str2.charAt(i3) != cCharAt) {
                    return false;
                }
                i3++;
                cCharAt = cCharAt2;
            }
        }
        if (i2 < length || i3 < length2) {
            return i2 == length - 2 && str.charAt(i2) == '.' && str.charAt(i2 + 1) == '*';
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b A[Catch: Exception -> 0x00a6, IOException -> 0x00ae, ZipException -> 0x00b6, TryCatch #2 {ZipException -> 0x00b6, IOException -> 0x00ae, Exception -> 0x00a6, blocks: (B:16:0x0046, B:17:0x0055, B:19:0x005b, B:21:0x0063, B:23:0x0069, B:25:0x0074, B:28:0x0081, B:30:0x0085, B:32:0x0091, B:33:0x0098), top: B:44:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static int[] a(File file, boolean z) {
        StringBuilder sbA;
        String str;
        String string;
        String str2;
        Enumeration<? extends ZipEntry> enumerationEntries;
        ZipEntry zipEntryNextElement;
        String name;
        int iLastIndexOf;
        if (file == null) {
            string = "Zip file null in method unzipAll";
        } else {
            if (file.exists()) {
                if (!file.isFile()) {
                    sbA = d.a.a.a.a.a("Zip file '");
                    sbA.append(file.getAbsolutePath());
                    str = "' is not a file (method unzipFirstROM)";
                }
                if (m.a()) {
                    Log.e("Utility", m.f2725b);
                    return null;
                }
                try {
                    ZipFile zipFile = new ZipFile(file);
                    enumerationEntries = zipFile.entries();
                    int i = 0;
                    int size = 0;
                    int i2 = 0;
                    boolean z2 = true;
                    while (enumerationEntries.hasMoreElements()) {
                        zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement == null && !zipEntryNextElement.isDirectory()) {
                            size = (int) (((long) size) + zipEntryNextElement.getSize());
                            i++;
                            if (z ? !h(zipEntryNextElement.getName()) : true) {
                                i2++;
                                if (z2 && (iLastIndexOf = (name = zipEntryNextElement.getName()).lastIndexOf(InstructionFileId.DOT)) > 0) {
                                    name.substring(iLastIndexOf + 1);
                                    z2 = false;
                                }
                            }
                        }
                    }
                    zipFile.close();
                    return new int[]{i, size, i2};
                } catch (ZipException e2) {
                    e = e2;
                    m.f2725b = "Zip Error!  Ensure file is a valid .zip archive and is not corrupt";
                    str2 = "ZipException in method unzipAll";
                    Log.e("Utility", str2, e);
                    return null;
                } catch (IOException e3) {
                    e = e3;
                    m.f2725b = "IO Error!  Please report, so problem can be fixed in future update";
                    str2 = "IOException in method unzipAll";
                    Log.e("Utility", str2, e);
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    m.f2725b = "Error! Please report, so problem can be fixed in future update";
                    str2 = "Unzip error";
                    Log.e("Utility", str2, e);
                    return null;
                }
            }
            sbA = d.a.a.a.a.a("Zip file '");
            sbA.append(file.getAbsolutePath());
            str = "' does not exist";
            sbA.append(str);
            string = sbA.toString();
        }
        m.f2725b = string;
        if (m.a()) {
            Log.e("Utility", m.f2725b);
            return null;
        }
        ZipFile zipFile2 = new ZipFile(file);
        enumerationEntries = zipFile2.entries();
        int i3 = 0;
        int size2 = 0;
        int i4 = 0;
        boolean z3 = true;
        while (enumerationEntries.hasMoreElements()) {
            zipEntryNextElement = enumerationEntries.nextElement();
            if (zipEntryNextElement == null) {
            }
        }
        zipFile2.close();
        return new int[]{i3, size2, i4};
    }

    public static int b(Context context, int i) {
        return Math.round(i / context.getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Drawable b(Context context, String str, int i) throws Throwable {
        InputStream inputStreamOpen;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = i;
        options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
        InputStream inputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (bitmapDecodeStream != null) {
                        return new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                    }
                    return null;
                } catch (IOException unused2) {
                    Log.e(EmuFunctionJni.LOG_TAG, "Reading emu icon from asset fail!");
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static Locale b(String str) {
        String[] strArrSplit = str.split("_");
        int length = strArrSplit.length;
        if (length == 1) {
            return new Locale(strArrSplit[0]);
        }
        if (length == 2) {
            return new Locale(strArrSplit[0], strArrSplit[1]);
        }
        if (length != 3) {
            return null;
        }
        return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
    }

    public static void b(Activity activity) {
        int i;
        if (activity == null) {
            return;
        }
        if (activity.getWindowManager().getDefaultDisplay().getRotation() == 0) {
            activity.setRequestedOrientation(1);
            return;
        }
        if (activity.getWindowManager().getDefaultDisplay().getRotation() == 1) {
            i = 0;
        } else if (activity.getWindowManager().getDefaultDisplay().getRotation() == 3) {
            i = 8;
        } else if (activity.getWindowManager().getDefaultDisplay().getRotation() != 2) {
            return;
        } else {
            i = 9;
        }
        activity.setRequestedOrientation(i);
    }

    public static Drawable c(Context context, String str, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = i;
        options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        if (bitmapDecodeFile != null) {
            return new BitmapDrawable(context.getResources(), bitmapDecodeFile);
        }
        return null;
    }

    public static String c(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf("/");
            return iLastIndexOf >= 0 ? str.substring(iLastIndexOf + 1) : str;
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    public static void c(Activity activity) {
        activity.setRequestedOrientation(-1);
    }

    public static String d(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                String strSubstring = str.substring(0, iLastIndexOf);
                int iLastIndexOf2 = strSubstring.lastIndexOf("/");
                return iLastIndexOf2 >= 0 ? strSubstring.substring(iLastIndexOf2 + 1) : strSubstring;
            }
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
        }
        return "";
    }

    public static String e(String str) {
        try {
            int iIndexOf = str.indexOf("/");
            return iIndexOf >= 0 ? str.substring(iIndexOf + 1) : str;
        } catch (IndexOutOfBoundsException unused) {
            return str;
        } catch (NullPointerException unused2) {
            return null;
        }
    }

    public static Spanned f(String str) {
        return AppData.N ? Html.fromHtml(str, 0) : Html.fromHtml(str);
    }

    public static int g(String str) {
        return (str.equals("x86") || str.equals("armeabi-v7a")) ? 32 : 64;
    }

    public static boolean h(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : f2762b) {
            if (str.toLowerCase(Locale.US).endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static final String i(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static void j(String str) {
        if (str.length() > 0) {
            Log.d(EmuFunctionJni.LOG_TAG, str);
        }
        StringBuilder sbA = d.a.a.a.a.a("Trace: file ");
        sbA.append(new Throwable().getStackTrace()[1].getFileName());
        sbA.append(" class ");
        sbA.append(new Throwable().getStackTrace()[1].getClassName());
        sbA.append(" method ");
        sbA.append(new Throwable().getStackTrace()[1].getMethodName());
        sbA.append(" line ");
        sbA.append(new Throwable().getStackTrace()[1].getLineNumber());
        Log.d(EmuFunctionJni.LOG_TAG, sbA.toString());
    }
}
