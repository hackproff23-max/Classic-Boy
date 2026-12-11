package d.c.a.v0;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class m1 {
    public static String a(String str, String str2, String str3) {
        if (str2 == null || str3 == null || !str.startsWith(str2)) {
            return str;
        }
        StringBuilder sbA = d.a.a.a.a.a(str3);
        sbA.append(str.substring(str2.length()));
        return sbA.toString();
    }

    public static int[] a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(str2);
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            iArr[i] = c.h.e.b.a.b(strArrSplit[i], -1);
        }
        return iArr;
    }

    public static boolean[] a(String str, String str2, int i) {
        boolean[] zArr = new boolean[i];
        if (TextUtils.isEmpty(str)) {
            return zArr;
        }
        for (String str3 : str.split(str2)) {
            int iB = c.h.e.b.a.b(str3, -1);
            if (iB >= 0 && iB < i) {
                zArr[iB] = true;
            }
        }
        return zArr;
    }
}
