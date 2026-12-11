package d.c.a.s0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f2610d;

    public static class a implements Parcelable.Creator<d> {
        @Override // android.os.Parcelable.Creator
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public d[] newArray(int i) {
            return new d[i];
        }
    }

    public /* synthetic */ d(Parcel parcel, a aVar) {
        this.f2608b = parcel.readString();
        parcel.readIntArray(this.f2609c);
        parcel.readIntArray(this.f2610d);
    }

    public d(String str) {
        b.c cVarA;
        this.f2608b = str;
        this.f2609c = new int[10];
        this.f2610d = new int[10];
        if (!d.a.a.a.a.b(str) || (cVarA = new b(str).a("SlotRate")) == null) {
            return;
        }
        for (int i = 0; i < 10; i++) {
            String strA = cVarA.a("slot" + i);
            if (strA != null) {
                try {
                    int[] iArr = this.f2609c;
                    int[] iArr2 = this.f2610d;
                    int i2 = Integer.parseInt(strA);
                    iArr2[i] = i2;
                    iArr[i] = i2;
                } catch (NumberFormatException unused) {
                    int[] iArr3 = this.f2609c;
                    this.f2610d[i] = 0;
                    iArr3[i] = 0;
                }
            }
        }
    }

    public int a(int i) {
        if (i < 0 || i >= 10) {
            return 0;
        }
        return this.f2610d[i];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2608b);
        parcel.writeIntArray(this.f2609c);
        parcel.writeIntArray(this.f2610d);
    }
}
