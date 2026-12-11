package c.x;

import android.os.Parcel;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f1563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f1564e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new c.e.a(), new c.e.a(), new c.e.a());
    }

    public b(Parcel parcel, int i, int i2, String str, c.e.a<String, Method> aVar, c.e.a<String, Method> aVar2, c.e.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f1563d = new SparseIntArray();
        this.i = -1;
        this.j = 0;
        this.k = -1;
        this.f1564e = parcel;
        this.f = i;
        this.g = i2;
        this.j = i;
        this.h = str;
    }

    @Override // c.x.a
    public void a() {
        int i = this.i;
        if (i >= 0) {
            int i2 = this.f1563d.get(i);
            int iDataPosition = this.f1564e.dataPosition();
            this.f1564e.setDataPosition(i2);
            this.f1564e.writeInt(iDataPosition - i2);
            this.f1564e.setDataPosition(iDataPosition);
        }
    }

    @Override // c.x.a
    public boolean a(int i) {
        while (this.j < this.g) {
            int i2 = this.k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.f1564e.setDataPosition(this.j);
            int i3 = this.f1564e.readInt();
            this.k = this.f1564e.readInt();
            this.j += i3;
        }
        return this.k == i;
    }

    @Override // c.x.a
    public a b() {
        Parcel parcel = this.f1564e;
        int iDataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f) {
            i = this.g;
        }
        return new b(parcel, iDataPosition, i, d.a.a.a.a.a(new StringBuilder(), this.h, "  "), this.a, this.f1561b, this.f1562c);
    }

    @Override // c.x.a
    public void b(int i) {
        a();
        this.i = i;
        this.f1563d.put(i, this.f1564e.dataPosition());
        this.f1564e.writeInt(0);
        this.f1564e.writeInt(i);
    }
}
