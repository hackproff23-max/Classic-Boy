package b.a.a.b;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f438b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.a.a.b.a f439c;

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* JADX INFO: renamed from: b.a.a.b.b$b, reason: collision with other inner class name */
    public class BinderC0008b extends b.a.a.b.a.AbstractBinderC0006a {
        public BinderC0008b() {
        }

        @Override // b.a.a.b.a
        public void a(int i, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f438b;
            if (handler != null) {
                handler.post(bVar.new c(i, bundle));
            } else {
                bVar.a(i, bundle);
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f441c;

        public c(int i, Bundle bundle) {
            this.f440b = i;
            this.f441c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f440b, this.f441c);
        }
    }

    public b(Parcel parcel) {
        this.f439c = b.a.a.b.a.AbstractBinderC0006a.a(parcel.readStrongBinder());
    }

    public void a(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.f439c == null) {
                this.f439c = new BinderC0008b();
            }
            parcel.writeStrongBinder(this.f439c.asBinder());
        }
    }
}
