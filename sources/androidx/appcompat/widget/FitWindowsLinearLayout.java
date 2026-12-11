package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import c.b.k.o;
import c.b.q.g0;
import c.h.l.y;

/* JADX INFO: loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g0.a f112b;

    public FitWindowsLinearLayout(Context context) {
        super(context);
    }

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        g0.a aVar = this.f112b;
        if (aVar != null) {
            rect.top = ((o) aVar).a.a((y) null, rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // c.b.q.g0
    public void setOnFitSystemWindowsListener(g0.a aVar) {
        this.f112b = aVar;
    }
}
