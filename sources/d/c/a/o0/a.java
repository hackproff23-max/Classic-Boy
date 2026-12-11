package d.c.a.o0;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2507e;
    public String f;
    public String g;
    public String h;
    public int i;
    public int j;
    public int n;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int k = 0;
    public int l = 0;
    public int o = 0;
    public int p = 0;
    public int x = 0;
    public String y = null;
    public int z = 0;
    public SparseArray<b> A = new SparseArray<>();
    public String B = null;
    public int m = 32767;

    public a(String str, String str2, String str3, int i, boolean z) {
        this.n = 0;
        this.a = str;
        this.f2504b = str2;
        this.f2505c = str3;
        this.n = i;
        this.r = z;
    }

    public int a(String str) {
        boolean zContains;
        for (int i = 0; i < this.n; i++) {
            b bVarA = a(i);
            if (bVarA == null) {
                throw null;
            }
            try {
                zContains = bVarA.h.contains(str.toLowerCase(Locale.US));
            } catch (ClassCastException | NullPointerException unused) {
                zContains = false;
            }
            if (zContains) {
                return i;
            }
        }
        return -1;
    }

    public b a(int i) {
        return this.A.get(i);
    }

    public String a() {
        return this.g;
    }

    public b b() {
        int i = this.o;
        if (i < this.n) {
            return this.A.get(i);
        }
        return null;
    }

    public void b(int i) {
        this.o = i;
    }

    public int c() {
        return this.j;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return !TextUtils.isEmpty(this.f2506d) ? this.f2506d : this.a;
    }

    public int f() {
        return this.i;
    }
}
