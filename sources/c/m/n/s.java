package c.m.n;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.leanback.widget.SearchBar;

/* JADX INFO: loaded from: classes.dex */
public class s implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchBar f1305b;

    public s(SearchBar searchBar) {
        this.f1305b = searchBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1305b.f257c.requestFocusFromTouch();
        this.f1305b.f257c.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, this.f1305b.f257c.getWidth(), this.f1305b.f257c.getHeight(), 0));
        this.f1305b.f257c.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, this.f1305b.f257c.getWidth(), this.f1305b.f257c.getHeight(), 0));
    }
}
