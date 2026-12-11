package c.m.n;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public class z {
    public int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1315b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.e.h<String, SparseArray<Parcelable>> f1316c;

    public void a() {
        c.e.h<String, SparseArray<Parcelable>> hVar;
        int i = this.a;
        if (i == 2) {
            if (this.f1315b <= 0) {
                throw new IllegalArgumentException();
            }
            c.e.h<String, SparseArray<Parcelable>> hVar2 = this.f1316c;
            if (hVar2 != null && hVar2.a() == this.f1315b) {
                return;
            } else {
                hVar = new c.e.h<>(this.f1315b);
            }
        } else if (i == 3 || i == 1) {
            c.e.h<String, SparseArray<Parcelable>> hVar3 = this.f1316c;
            if (hVar3 != null && hVar3.a() == Integer.MAX_VALUE) {
                return;
            } else {
                hVar = new c.e.h<>(Integer.MAX_VALUE);
            }
        } else {
            hVar = null;
        }
        this.f1316c = hVar;
    }

    public void b() {
        c.e.h<String, SparseArray<Parcelable>> hVar = this.f1316c;
        if (hVar != null) {
            hVar.a(-1);
        }
    }
}
