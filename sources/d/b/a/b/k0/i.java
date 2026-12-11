package d.b.a.b.k0;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class i implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f2098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f2099c;

    public i(h hVar, AutoCompleteTextView autoCompleteTextView) {
        this.f2099c = hVar;
        this.f2098b = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.f2099c.c()) {
                this.f2099c.g = false;
            }
            h.a(this.f2099c, this.f2098b);
            view.performClick();
        }
        return false;
    }
}
