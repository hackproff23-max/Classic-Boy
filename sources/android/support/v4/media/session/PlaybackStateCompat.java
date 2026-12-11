package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f50b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f51c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f52d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f53e;
    public final long f;
    public final int g;
    public final CharSequence h;
    public final long i;
    public List<CustomAction> j;
    public final long k;
    public final Bundle l;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f54b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CharSequence f55c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f56d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f57e;

        public static class a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public CustomAction[] newArray(int i) {
                return new CustomAction[i];
            }
        }

        public CustomAction(Parcel parcel) {
            this.f54b = parcel.readString();
            this.f55c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f56d = parcel.readInt();
            this.f57e = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sbA = d.a.a.a.a.a("Action:mName='");
            sbA.append((Object) this.f55c);
            sbA.append(", mIcon=");
            sbA.append(this.f56d);
            sbA.append(", mExtras=");
            sbA.append(this.f57e);
            return sbA.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f54b);
            TextUtils.writeToParcel(this.f55c, parcel, i);
            parcel.writeInt(this.f56d);
            parcel.writeBundle(this.f57e);
        }
    }

    public static class a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PlaybackStateCompat[] newArray(int i) {
            return new PlaybackStateCompat[i];
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f50b = parcel.readInt();
        this.f51c = parcel.readLong();
        this.f53e = parcel.readFloat();
        this.i = parcel.readLong();
        this.f52d = parcel.readLong();
        this.f = parcel.readLong();
        this.h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.j = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.k = parcel.readLong();
        this.l = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.g = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f50b + ", position=" + this.f51c + ", buffered position=" + this.f52d + ", speed=" + this.f53e + ", updated=" + this.i + ", actions=" + this.f + ", error code=" + this.g + ", error message=" + this.h + ", custom actions=" + this.j + ", active item id=" + this.k + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f50b);
        parcel.writeLong(this.f51c);
        parcel.writeFloat(this.f53e);
        parcel.writeLong(this.i);
        parcel.writeLong(this.f52d);
        parcel.writeLong(this.f);
        TextUtils.writeToParcel(this.h, parcel, i);
        parcel.writeTypedList(this.j);
        parcel.writeLong(this.k);
        parcel.writeBundle(this.l);
        parcel.writeInt(this.g);
    }
}
