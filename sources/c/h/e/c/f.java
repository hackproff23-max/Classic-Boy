package c.h.e.c;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f982b;

    public f(int i, int i2) {
        this.a = new int[]{i, i2};
        this.f982b = new float[]{0.0f, 1.0f};
    }

    public f(int i, int i2, int i3) {
        this.a = new int[]{i, i2, i3};
        this.f982b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public f(List<Integer> list, List<Float> list2) {
        int size = list.size();
        this.a = new int[size];
        this.f982b = new float[size];
        for (int i = 0; i < size; i++) {
            this.a[i] = list.get(i).intValue();
            this.f982b[i] = list2.get(i).floatValue();
        }
    }
}
