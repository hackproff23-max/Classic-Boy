package d.c.a.r0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.Preference;

/* JADX INFO: loaded from: classes.dex */
public class a extends Preference.b {
    public static final Parcelable.Creator<a> CREATOR = new C0098a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2594b;

    /* JADX INFO: renamed from: d.c.a.r0.a$a, reason: collision with other inner class name */
    public static class C0098a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public a(Parcel parcel) {
        super(parcel);
        this.f2594b = parcel.readInt();
    }

    public a(Parcelable parcelable) {
        super(parcelable);
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f2594b);
    }
}
