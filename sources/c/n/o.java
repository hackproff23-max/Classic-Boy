package c.n;

import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes.dex */
public class o<T> extends LiveData<T> {
    public void a(T t) {
        LiveData.a("setValue");
        this.f++;
        this.f294d = t;
        b(null);
    }
}
