package c.k.d;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<w> f1232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<String> f1233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b[] f1234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1235e;
    public String f;

    public static class a implements Parcelable.Creator<u> {
        @Override // android.os.Parcelable.Creator
        public u createFromParcel(Parcel parcel) {
            return new u(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public u[] newArray(int i) {
            return new u[i];
        }
    }

    public u() {
        this.f = null;
    }

    public u(Parcel parcel) {
        this.f = null;
        this.f1232b = parcel.createTypedArrayList(w.CREATOR);
        this.f1233c = parcel.createStringArrayList();
        this.f1234d = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f1235e = parcel.readInt();
        this.f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f1232b);
        parcel.writeStringList(this.f1233c);
        parcel.writeTypedArray(this.f1234d, i);
        parcel.writeInt(this.f1235e);
        parcel.writeString(this.f);
    }
}
