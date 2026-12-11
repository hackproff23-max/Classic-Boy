package d.c.a.v0;

/* JADX INFO: loaded from: classes.dex */
public class j implements Comparable<j> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2708d;

    public j(String str, String str2, String str3) {
        this.f2706b = str;
        this.f2707c = str2;
        this.f2708d = str3;
    }

    @Override // java.lang.Comparable
    public int compareTo(j jVar) {
        j jVar2 = jVar;
        String str = this.f2706b;
        if (str != null) {
            return str.toLowerCase().compareTo(jVar2.f2706b.toLowerCase());
        }
        throw new IllegalArgumentException();
    }
}
