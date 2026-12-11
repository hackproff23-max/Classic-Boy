package c.m.n;

import android.util.Property;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p<PropertyT extends Property> {
    public final List<PropertyT> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f1302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<q> f1303d;

    public p() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Collections.unmodifiableList(arrayList);
        this.f1301b = new int[4];
        this.f1302c = new float[4];
        this.f1303d = new ArrayList(4);
    }

    public final float a(int i) {
        return this.f1302c[i];
    }

    public void a() {
        for (int i = 0; i < this.f1303d.size(); i++) {
            q qVar = this.f1303d.get(i);
            if (qVar.a.size() >= 2) {
                b();
                Number numberA = null;
                boolean z = false;
                for (int i2 = 0; i2 < qVar.f1304b.size(); i2++) {
                    r rVar = qVar.f1304b.get(i2);
                    if (rVar.b()) {
                        if (numberA == null) {
                            numberA = qVar.a(this);
                        }
                        rVar.a();
                    } else {
                        if (!z) {
                            qVar.b(this);
                            z = true;
                        }
                        rVar.c();
                    }
                }
            }
        }
    }

    public final void b() {
        if (this.a.size() < 2) {
            return;
        }
        float fA = a(0);
        int i = 1;
        while (i < this.a.size()) {
            float fA2 = a(i);
            if (fA2 < fA) {
                int i2 = i - 1;
                throw new IllegalStateException(String.format("Parallax Property[%d]\"%s\" is smaller than Property[%d]\"%s\"", Integer.valueOf(i), this.a.get(i).getName(), Integer.valueOf(i2), this.a.get(i2).getName()));
            }
            if (fA == -3.4028235E38f && fA2 == Float.MAX_VALUE) {
                int i3 = i - 1;
                throw new IllegalStateException(String.format("Parallax Property[%d]\"%s\" is UNKNOWN_BEFORE and Property[%d]\"%s\" is UNKNOWN_AFTER", Integer.valueOf(i3), this.a.get(i3).getName(), Integer.valueOf(i), this.a.get(i).getName()));
            }
            i++;
            fA = fA2;
        }
    }
}
