package d.c.a.s0;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.portableandroid.classicboy.settings.AppData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final String[] a = {"1234567", "abcdef"};

    public static class a {
        public static String a;

        public static synchronized String a(Context context) {
            if (a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                try {
                    if (!file.exists()) {
                        b(file);
                    }
                    a = a(file);
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            return a;
        }

        public static String a(File file) throws IOException {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                byte[] bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.readFully(bArr);
                randomAccessFile.close();
                return new String(bArr);
            } finally {
                randomAccessFile.close();
            }
        }

        public static void b(File file) throws IOException {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(UUID.randomUUID().toString().getBytes());
            } finally {
                fileOutputStream.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    public static String a(Context context) {
        String string;
        boolean z;
        if (AppData.O) {
            string = null;
        } else {
            try {
                string = Build.SERIAL;
            } catch (NoSuchFieldError unused) {
                string = null;
            }
        }
        if (TextUtils.isEmpty(string) || "unknown".equals(string)) {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (!TextUtils.isEmpty(string) || "9774d56d682e549c".equals(string)) {
                string = a.a(context);
            } else {
                if ((TextUtils.isEmpty(string) || TextUtils.isEmpty(string.replace('0', ' ').replace('-', ' ').trim())) || string.length() != 16) {
                    string = a.a(context);
                }
            }
        } else {
            if (!TextUtils.isEmpty(string)) {
                String lowerCase = string.toLowerCase(Locale.US);
                String[] strArr = a;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    if (lowerCase.contains(strArr[i])) {
                        z = true;
                        break;
                    }
                    i++;
                }
            } else {
                z = true;
                break;
            }
            if (z) {
                string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (TextUtils.isEmpty(string)) {
                    string = a.a(context);
                } else {
                    string = a.a(context);
                }
            }
        }
        return UUID.nameUUIDFromBytes(string.getBytes()).toString();
    }
}
