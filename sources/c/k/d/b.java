package c.k.d;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<String> f1151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f1152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f1153e;
    public final int f;
    public final String g;
    public final int h;
    public final int i;
    public final CharSequence j;
    public final int k;
    public final CharSequence l;
    public final ArrayList<String> m;
    public final ArrayList<String> n;
    public final boolean o;

    public static class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    public b(Parcel parcel) {
        this.f1150b = parcel.createIntArray();
        this.f1151c = parcel.createStringArrayList();
        this.f1152d = parcel.createIntArray();
        this.f1153e = parcel.createIntArray();
        this.f = parcel.readInt();
        this.g = parcel.readString();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.k = parcel.readInt();
        this.l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.m = parcel.createStringArrayList();
        this.n = parcel.createStringArrayList();
        this.o = parcel.readInt() != 0;
    }

    public b(c.k.d.a aVar) {
        int size = aVar.a.size();
        this.f1150b = new int[size * 5];
        if (!aVar.g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1151c = new ArrayList<>(size);
        this.f1152d = new int[size];
        this.f1153e = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            a0.a aVar2 = aVar.a.get(i);
            int i3 = i2 + 1;
            this.f1150b[i2] = aVar2.a;
            ArrayList<String> arrayList = this.f1151c;
            Fragment fragment = aVar2.f1146b;
            arrayList.add(fragment != null ? fragment.f : null);
            int[] iArr = this.f1150b;
            int i4 = i3 + 1;
            iArr[i3] = aVar2.f1147c;
            int i5 = i4 + 1;
            iArr[i4] = aVar2.f1148d;
            int i6 = i5 + 1;
            iArr[i5] = aVar2.f1149e;
            iArr[i6] = aVar2.f;
            this.f1152d[i] = aVar2.g.ordinal();
            this.f1153e[i] = aVar2.h.ordinal();
            i++;
            i2 = i6 + 1;
        }
        this.f = aVar.f;
        this.g = aVar.i;
        this.h = aVar.t;
        this.i = aVar.j;
        this.j = aVar.k;
        this.k = aVar.l;
        this.l = aVar.m;
        this.m = aVar.n;
        this.n = aVar.o;
        this.o = aVar.p;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f1150b);
        parcel.writeStringList(this.f1151c);
        parcel.writeIntArray(this.f1152d);
        parcel.writeIntArray(this.f1153e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        TextUtils.writeToParcel(this.j, parcel, 0);
        parcel.writeInt(this.k);
        TextUtils.writeToParcel(this.l, parcel, 0);
        parcel.writeStringList(this.m);
        parcel.writeStringList(this.n);
        parcel.writeInt(this.o ? 1 : 0);
    }
}
