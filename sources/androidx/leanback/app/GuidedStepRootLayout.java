package androidx.leanback.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import b.a.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class GuidedStepRootLayout extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f198c;

    public GuidedStepRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197b = false;
        this.f198c = false;
    }

    public GuidedStepRootLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f197b = false;
        this.f198c = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View viewFocusSearch = super.focusSearch(view, i);
        if ((i != 17 && i != 66) || a.a((ViewGroup) this, viewFocusSearch)) {
            return viewFocusSearch;
        }
        if (getLayoutDirection() != 0 ? i != 66 : i != 17) {
            if (!this.f198c) {
                return view;
            }
        } else if (!this.f197b) {
            return view;
        }
        return viewFocusSearch;
    }
}
