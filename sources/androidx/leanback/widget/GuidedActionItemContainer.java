package androidx.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import b.a.a.a.a;
import c.m.n.l;

/* JADX INFO: loaded from: classes.dex */
public class GuidedActionItemContainer extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f227e;

    public GuidedActionItemContainer(Context context) {
        this(context, null);
    }

    public GuidedActionItemContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GuidedActionItemContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f227e = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        if (this.f227e || !a.a((ViewGroup) this, view)) {
            return super.focusSearch(view, i);
        }
        View viewFocusSearch = super.focusSearch(view, i);
        if (a.a((ViewGroup) this, viewFocusSearch)) {
            return viewFocusSearch;
        }
        return null;
    }
}
