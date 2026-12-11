package d.b.a.b.q;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MenuItem;
import c.b.p.i.i;
import c.b.p.i.m;
import c.b.p.i.r;
import c.v.o;

/* JADX INFO: loaded from: classes.dex */
public class f implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.b.p.i.g f2171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f2172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2173d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2174e;

    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0080a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d.b.a.b.c0.f f2176c;

        /* JADX INFO: renamed from: d.b.a.b.q.f$a$a, reason: collision with other inner class name */
        public static class C0080a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public a[] newArray(int i) {
                return new a[i];
            }
        }

        public a() {
        }

        public a(Parcel parcel) {
            this.f2175b = parcel.readInt();
            this.f2176c = (d.b.a.b.c0.f) parcel.readParcelable(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f2175b);
            parcel.writeParcelable(this.f2176c, 0);
        }
    }

    @Override // c.b.p.i.m
    public void a(Context context, c.b.p.i.g gVar) {
        this.f2171b = gVar;
        this.f2172c.z = gVar;
    }

    @Override // c.b.p.i.m
    public void a(Parcelable parcelable) {
        if (parcelable instanceof a) {
            e eVar = this.f2172c;
            a aVar = (a) parcelable;
            int i = aVar.f2175b;
            int size = eVar.z.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = eVar.z.getItem(i2);
                if (i == item.getItemId()) {
                    eVar.m = i;
                    eVar.n = i2;
                    item.setChecked(true);
                    break;
                }
            }
            this.f2172c.setBadgeDrawables(d.b.a.b.o.b.a(this.f2172c.getContext(), aVar.f2176c));
        }
    }

    @Override // c.b.p.i.m
    public void a(c.b.p.i.g gVar, boolean z) {
    }

    @Override // c.b.p.i.m
    public void a(m.a aVar) {
    }

    @Override // c.b.p.i.m
    public void a(boolean z) {
        if (this.f2173d) {
            return;
        }
        if (z) {
            this.f2172c.a();
            return;
        }
        e eVar = this.f2172c;
        c.b.p.i.g gVar = eVar.z;
        if (gVar == null || eVar.l == null) {
            return;
        }
        int size = gVar.size();
        if (size != eVar.l.length) {
            eVar.a();
            return;
        }
        int i = eVar.m;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = eVar.z.getItem(i2);
            if (item.isChecked()) {
                eVar.m = item.getItemId();
                eVar.n = i2;
            }
        }
        if (i != eVar.m) {
            o.a(eVar, eVar.f2167b);
        }
        boolean zA = eVar.a(eVar.k, eVar.z.d().size());
        for (int i3 = 0; i3 < size; i3++) {
            eVar.y.f2173d = true;
            eVar.l[i3].setLabelVisibilityMode(eVar.k);
            eVar.l[i3].setShifting(zA);
            eVar.l[i3].a((i) eVar.z.getItem(i3), 0);
            eVar.y.f2173d = false;
        }
    }

    @Override // c.b.p.i.m
    public boolean a(c.b.p.i.g gVar, i iVar) {
        return false;
    }

    @Override // c.b.p.i.m
    public boolean a(r rVar) {
        return false;
    }

    @Override // c.b.p.i.m
    public int b() {
        return this.f2174e;
    }

    @Override // c.b.p.i.m
    public boolean b(c.b.p.i.g gVar, i iVar) {
        return false;
    }

    @Override // c.b.p.i.m
    public boolean d() {
        return false;
    }

    @Override // c.b.p.i.m
    public Parcelable e() {
        a aVar = new a();
        aVar.f2175b = this.f2172c.getSelectedItemId();
        aVar.f2176c = d.b.a.b.o.b.a(this.f2172c.getBadgeDrawables());
        return aVar;
    }
}
