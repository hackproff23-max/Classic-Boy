package d.c.a.v0;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final Object a = new Object();

    public static void a() {
    }

    public static void a(String str, String str2) {
        if (str.equals("CBLOG_ERROR")) {
            synchronized (a) {
                String[] strArrA = a(Thread.currentThread().getStackTrace(), 3);
                if (strArrA == null) {
                    strArrA = new String[]{"?", "?"};
                }
                byte b2 = -1;
                int iHashCode = str.hashCode();
                if (iHashCode != 402783138) {
                    if (iHashCode != 1466773465) {
                        if (iHashCode == 1468099470 && str.equals("CBLOG_ERROR")) {
                            b2 = 2;
                        }
                    } else if (str.equals("CBLOG_DEBUG")) {
                        b2 = 0;
                    }
                } else if (str.equals("CBLOG_WARNING")) {
                    b2 = 1;
                }
                if (b2 == 0) {
                    Log.d(str, strArrA[0] + " | " + strArrA[1] + " : " + str2);
                } else if (b2 == 1) {
                    Log.w(str, strArrA[0] + " | " + strArrA[1] + " : " + str2);
                } else if (b2 != 2) {
                    Log.i(str, strArrA[0] + " | " + strArrA[1] + " : " + str2);
                } else {
                    Log.e(str, strArrA[0] + " | " + strArrA[1] + " : " + str2);
                }
            }
        }
    }

    public static void a(boolean z) {
        String str;
        if (z) {
            return;
        }
        synchronized (a) {
            String[] strArrA = a(Thread.currentThread().getStackTrace(), 3);
            if (strArrA == null) {
                strArrA = new String[]{"?", "?"};
            }
            str = strArrA[0] + " | " + strArrA[1] + " : assert fail!";
            Log.e("CBLOG_INFO", str);
        }
        throw new RuntimeException(str);
    }

    public static String[] a(StackTraceElement[] stackTraceElementArr, int i) {
        if (stackTraceElementArr == null || stackTraceElementArr.length < i || stackTraceElementArr[i] == null) {
            return null;
        }
        return new String[]{stackTraceElementArr[i].getFileName(), stackTraceElementArr[i].getMethodName() + "[" + stackTraceElementArr[i].getLineNumber() + "]"};
    }

    public static void b() {
    }
}
