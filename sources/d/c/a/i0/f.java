package d.c.a.i0;

import com.portableandroid.classicboy.action.IabHelper;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2376b;

    public f(int i, String str) {
        String strA;
        this.a = i;
        if (str == null || str.trim().length() == 0) {
            strA = IabHelper.a(i);
        } else {
            StringBuilder sbA = d.a.a.a.a.a(str, " (response: ");
            sbA.append(IabHelper.a(i));
            sbA.append(")");
            strA = sbA.toString();
        }
        this.f2376b = strA;
    }

    public boolean a() {
        return !b();
    }

    public boolean b() {
        return this.a == 0;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("IabResult: ");
        sbA.append(this.f2376b);
        return sbA.toString();
    }
}
