package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f40c;

    public static class a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public RatingCompat[] newArray(int i) {
            return new RatingCompat[i];
        }
    }

    public RatingCompat(int i, float f) {
        this.f39b = i;
        this.f40c = f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f39b;
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("Rating:style=");
        sbA.append(this.f39b);
        sbA.append(" rating=");
        float f = this.f40c;
        sbA.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f39b);
        parcel.writeFloat(this.f40c);
    }
}
