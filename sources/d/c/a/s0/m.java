package d.c.a.s0;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class m implements Comparable<m> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, String> f2636c = new HashMap<>();

    public m(boolean z, b.c cVar) {
        this.f2635b = cVar.a;
        cVar.a("comment");
        for (String str : cVar.f2605b.keySet()) {
            this.f2636c.put(str, cVar.a(str));
        }
    }

    public String a(String str, String str2) {
        String str3 = this.f2636c.get(str);
        return str3 == null ? str2 : str3;
    }

    @Override // java.lang.Comparable
    public int compareTo(m mVar) {
        return this.f2635b.compareToIgnoreCase(mVar.f2635b);
    }

    public boolean equals(Object obj) {
        return obj != null && this.f2635b.compareToIgnoreCase(((m) obj).f2635b) == 0;
    }
}
