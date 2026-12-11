package d.b.a.b.j0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import c.e.j;

/* JADX INFO: loaded from: classes.dex */
public class a extends c.j.a.a {
    public static final Parcelable.Creator<a> CREATOR = new C0075a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j<String, Bundle> f2086d;

    /* JADX INFO: renamed from: d.b.a.b.j0.a$a, reason: collision with other inner class name */
    public static class C0075a implements Parcelable.ClassLoaderCreator<a> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new a(parcel, null, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new a[i];
        }
    }

    public /* synthetic */ a(Parcel parcel, ClassLoader classLoader, C0075a c0075a) {
        super(parcel, classLoader);
        int i = parcel.readInt();
        String[] strArr = new String[i];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f2086d = new j<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.f2086d.put(strArr[i2], bundleArr[i2]);
        }
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f2086d = new j<>();
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("ExtendableSavedState{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        sbA.append(" states=");
        sbA.append(this.f2086d);
        sbA.append("}");
        return sbA.toString();
    }

    @Override // c.j.a.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f1129b, i);
        int i2 = this.f2086d.f854d;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = this.f2086d.c(i3);
            bundleArr[i3] = this.f2086d.e(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
