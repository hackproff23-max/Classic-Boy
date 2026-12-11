package d.c.a.p0;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.portableandroid.classicboy.R;

/* JADX INFO: loaded from: classes.dex */
public class h implements Parcelable, Cloneable {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f2569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2572e;
    public String f;
    public String g;
    public String h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public boolean n;

    public static class a implements Parcelable.Creator<h> {
        @Override // android.os.Parcelable.Creator
        public h createFromParcel(Parcel parcel) {
            return new h(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public h[] newArray(int i) {
            return new h[i];
        }
    }

    public h() {
    }

    public /* synthetic */ h(Parcel parcel, a aVar) {
        this.f2569b = (Bitmap) parcel.readParcelable(h.class.getClassLoader());
        this.f2570c = parcel.readString();
        this.f2571d = parcel.readString();
        this.f2572e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readByte() != 0;
        this.m = parcel.readByte() != 0;
        this.n = parcel.readByte() != 0;
    }

    public h(String str) {
        this.f2570c = str;
    }

    public String c(Context context) {
        int i;
        if (this.l) {
            i = R.string.cloudState_lock;
        } else {
            int i2 = this.j;
            if (i2 != 1) {
                i = i2 != 2 ? R.string.cloudState_new : R.string.cloudState_uptodate;
            } else {
                i = R.string.cloudState_update;
            }
        }
        return context.getString(i);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public h m8clone() {
        return (h) super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        if (this.i == 0) {
            return null;
        }
        StringBuilder sbA = d.a.a.a.a.a("v");
        sbA.append(this.i / 100);
        sbA.append(InstructionFileId.DOT);
        sbA.append((this.i % 100) / 10);
        sbA.append(InstructionFileId.DOT);
        sbA.append(this.i % 10);
        return sbA.toString();
    }

    public boolean f() {
        return this.j != 2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f2569b, i);
        parcel.writeString(this.f2570c);
        parcel.writeString(this.f2571d);
        parcel.writeString(this.f2572e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
    }
}
