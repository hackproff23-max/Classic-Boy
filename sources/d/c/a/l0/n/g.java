package d.c.a.l0.n;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public final SparseIntArray a = new SparseIntArray();

    public String a() {
        String string = "";
        for (int i = 0; i < this.a.size(); i++) {
            StringBuilder sbA = d.a.a.a.a.a(string);
            sbA.append(this.a.valueAt(i));
            sbA.append(":");
            sbA.append(this.a.keyAt(i));
            sbA.append(",");
            string = sbA.toString();
        }
        return string;
    }

    public void a(String str) {
        this.a.clear();
        if (str != null) {
            for (String str2 : str.split(",")) {
                String[] strArrSplit = str2.split(":");
                if (strArrSplit.length == 2) {
                    try {
                        this.a.put(Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[0]));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }
}
