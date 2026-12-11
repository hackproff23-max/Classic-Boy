package c.k.d;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f1176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.e.a f1177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0.b f1179e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ View g;
    public final /* synthetic */ Fragment h;
    public final /* synthetic */ Fragment i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ ArrayList k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Rect m;

    public g0(m0 m0Var, c.e.a aVar, Object obj, h0.b bVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f1176b = m0Var;
        this.f1177c = aVar;
        this.f1178d = obj;
        this.f1179e = bVar;
        this.f = arrayList;
        this.g = view;
        this.h = fragment;
        this.i = fragment2;
        this.j = z;
        this.k = arrayList2;
        this.l = obj2;
        this.m = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        c.e.a<String, View> aVarA = h0.a(this.f1176b, (c.e.a<String, String>) this.f1177c, this.f1178d, this.f1179e);
        if (aVarA != null) {
            this.f.addAll(aVarA.values());
            this.f.add(this.g);
        }
        h0.a(this.h, this.i, this.j, aVarA, false);
        Object obj = this.f1178d;
        if (obj != null) {
            this.f1176b.b(obj, this.k, this.f);
            View viewA = h0.a(aVarA, this.f1179e, this.l, this.j);
            if (viewA != null) {
                this.f1176b.a(viewA, this.m);
            }
        }
    }
}
