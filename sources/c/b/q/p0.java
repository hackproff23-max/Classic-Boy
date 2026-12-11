package c.b.q;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class p0 {
    public int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f717b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f718c = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f719d = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f720e = 0;
    public int f = 0;
    public boolean g = false;
    public boolean h = false;

    public void a(int i, int i2) {
        this.f718c = i;
        this.f719d = i2;
        this.h = true;
        if (this.g) {
            if (i2 != Integer.MIN_VALUE) {
                this.a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f717b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f717b = i2;
        }
    }
}
