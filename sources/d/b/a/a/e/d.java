package d.b.a.a.e;

import com.amazonaws.regions.ServiceAbbreviations;
import com.google.android.gms.common.api.Scope;
import d.b.a.a.b.l.o;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d.b.a.a.b.k.a.f<d.b.a.a.e.b.a> a = new d.b.a.a.b.k.a.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d.b.a.a.b.k.a.f<d.b.a.a.e.b.a> f1973b = new d.b.a.a.b.k.a.f<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d.b.a.a.b.k.a.AbstractC0066a<d.b.a.a.e.b.a, a> f1974c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d.b.a.a.b.k.a.AbstractC0066a<d.b.a.a.e.b.a, Object> f1975d = new f();

    static {
        new Scope(1, "profile");
        new Scope(1, ServiceAbbreviations.Email);
        d.b.a.a.b.k.a.AbstractC0066a<d.b.a.a.e.b.a, a> abstractC0066a = f1974c;
        d.b.a.a.b.k.a.f<d.b.a.a.e.b.a> fVar = a;
        o.a(abstractC0066a, "Cannot construct an Api with a null ClientBuilder");
        o.a(fVar, "Cannot construct an Api with a null ClientKey");
        d.b.a.a.b.k.a.AbstractC0066a<d.b.a.a.e.b.a, Object> abstractC0066a2 = f1975d;
        d.b.a.a.b.k.a.f<d.b.a.a.e.b.a> fVar2 = f1973b;
        o.a(abstractC0066a2, "Cannot construct an Api with a null ClientBuilder");
        o.a(fVar2, "Cannot construct an Api with a null ClientKey");
    }
}
