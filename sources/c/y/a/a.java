package c.y.a;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final DataSetObservable a = new DataSetObservable();

    public abstract int a();

    public CharSequence a(int i) {
        return null;
    }

    public void a(DataSetObserver dataSetObserver) {
        synchronized (this) {
        }
    }

    public void a(Parcelable parcelable, ClassLoader classLoader) {
    }

    public void a(ViewGroup viewGroup) {
    }

    public void a(ViewGroup viewGroup, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void b(ViewGroup viewGroup) {
    }
}
