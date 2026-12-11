package d.c.a.l0.n;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, String> f2445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SparseIntArray f2446c;

    static {
        HashMap<String, String> map = new HashMap<>();
        f2445b = map;
        map.put("DEFAULT", "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,14:-35,15:105,16:-4,17:-3,18:-2,19:-1");
        f2445b.put("OUYA", "0:19,1:20,2:21,3:22,4:100,5:99,6:97,7:96,8:-30,9:-29,10:-24,11:-23,12:102,13:103,14:104,15:105,16:-4,17:-3,18:-2,19:-1");
        f2445b.put("N64", "0:19,1:20,2:21,3:22,4:197,5:196,6:190,7:189,8:-24,9:-23,10:-29,11:-30,12:194,13:195,16:-4,17:-3,18:-2,19:-1");
        f2445b.put("PS3", "0:19,1:20,2:21,3:22,4:108,5:109,6:97,7:96,8:-30,9:100,9:-29,10:99,10:-24,11:-23,12:102,13:103,14:104,15:105,16:-4,17:-3,18:-2,19:-1");
        f2445b.put("XBOX360", "0:19,0:-34,1:20,1:-33,2:21,2:-32,3:22,3:-31,4:108,5:110,6:97,7:96,8:-28,9:100,9:-27,10:99,10:-26,11:-25,12:102,13:103,14:104,14:106,15:105,15:107,16:-4,17:-3,18:-2,19:-1");
        f2445b.put("XPERIA", "0:19,1:20,2:21,3:22,4:108,5:109,6:97,6:4,7:96,7:23,9:100,10:99,12:102,13:103");
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2446c = sparseIntArray;
        sparseIntArray.put(20, 26);
        f2446c.put(21, 27);
        f2446c.put(22, 28);
        f2446c.put(23, 29);
        f2446c.put(24, 30);
        f2446c.put(25, 31);
        f2446c.put(26, 32);
        f2446c.put(27, 33);
        f2446c.put(28, 34);
        f2446c.put(29, 35);
        f2446c.put(30, 36);
        f2446c.put(31, 37);
        f2446c.put(32, 38);
    }

    public e() {
    }

    public e(String str) {
        a(str);
    }

    public static String b(String str) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        if (str == null) {
            return null;
        }
        for (String str2 : str.split(",")) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length == 2) {
                try {
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    if (i >= 20 && i <= 32) {
                        f2446c.get(i);
                        d.c.a.v0.g.b();
                        i = f2446c.get(i);
                    }
                    sparseIntArray.put(i2, i);
                } catch (NumberFormatException unused) {
                }
            }
        }
        String string = "";
        for (int i3 = 0; i3 < sparseIntArray.size(); i3++) {
            StringBuilder sbA = d.a.a.a.a.a(string);
            sbA.append(sparseIntArray.valueAt(i3));
            sbA.append(":");
            sbA.append(sparseIntArray.keyAt(i3));
            sbA.append(",");
            string = sbA.toString();
        }
        return string;
    }

    public String a(int i) {
        String string;
        StringBuilder sb;
        String strA = "";
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (this.a.valueAt(i2) == i) {
                StringBuilder sbA = d.a.a.a.a.a(strA);
                int iKeyAt = this.a.keyAt(i2);
                if (iKeyAt > 0) {
                    string = AppData.E ? KeyEvent.keyCodeToString(iKeyAt) : d.a.a.a.a.a("KEYCODE_", iKeyAt);
                } else if (iKeyAt < 0) {
                    int iB = d.c.a.l0.m.a.b(iKeyAt);
                    String str = d.c.a.l0.m.a.c(iKeyAt) ? " (+)" : " (-)";
                    if (AppData.E) {
                        sb = new StringBuilder();
                        sb.append(MotionEvent.axisToString(iB));
                    } else {
                        sb = new StringBuilder();
                        sb.append("AXIS_");
                        sb.append(iB);
                    }
                    sb.append(str);
                    string = sb.toString();
                } else {
                    string = "NULL";
                }
                strA = d.a.a.a.a.a(sbA, string, "\n");
            }
        }
        return strA.trim();
    }

    public String a(Context context, int i) {
        int iKeyAt;
        String[] stringArray = context.getResources().getStringArray(R.array.gestureNames);
        String strA = "";
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (this.a.valueAt(i2) == i && (iKeyAt = this.a.keyAt(i2)) > 0) {
                strA = d.a.a.a.a.a(d.a.a.a.a.a(strA), stringArray[(iKeyAt - 1) % 8], "\n");
            }
        }
        return strA.trim();
    }

    public void a(int i, int i2) {
        if (i2 < 0 || i2 >= 41 || i == 0) {
            return;
        }
        this.a.put(i, i2);
    }

    public void b(int i) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (this.a.valueAt(size) == i) {
                this.a.removeAt(size);
            }
        }
    }
}
