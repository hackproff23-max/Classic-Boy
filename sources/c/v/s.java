package c.v;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f1519b;
    public final Map<String, Object> a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<k> f1520c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f1519b == sVar.f1519b && this.a.equals(sVar.a);
    }

    public int hashCode() {
        return this.a.hashCode() + (this.f1519b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("TransitionValues@");
        sbA.append(Integer.toHexString(hashCode()));
        sbA.append(":\n");
        StringBuilder sbA2 = d.a.a.a.a.a(sbA.toString(), "    view = ");
        sbA2.append(this.f1519b);
        sbA2.append("\n");
        String strB = d.a.a.a.a.b(sbA2.toString(), "    values:");
        for (String str : this.a.keySet()) {
            strB = strB + "    " + str + ": " + this.a.get(str) + "\n";
        }
        return strB;
    }
}
