package c.b.q;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0015a f622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionMenuView f624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f625e;
    public int f;
    public c.h.l.u g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: c.b.q.a$a, reason: collision with other inner class name */
    public class C0015a implements c.h.l.v {
        public boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f626b;

        public C0015a() {
        }

        @Override // c.h.l.v
        public void a(View view) {
            if (this.a) {
                return;
            }
            a aVar = a.this;
            aVar.g = null;
            a.super.setVisibility(this.f626b);
        }

        @Override // c.h.l.v
        public void b(View view) {
            a.super.setVisibility(0);
            this.a = false;
        }

        @Override // c.h.l.v
        public void c(View view) {
            this.a = true;
        }
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f622b = new C0015a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(c.b.a.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f623c = context;
        } else {
            this.f623c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public int a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, RecyclerView.UNDEFINED_DURATION), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int a(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public c.h.l.u a(int i, long j) {
        c.h.l.u uVar = this.g;
        if (uVar != null) {
            uVar.a();
        }
        if (i != 0) {
            c.h.l.u uVarA = c.h.l.p.a(this);
            uVarA.a(0.0f);
            uVarA.a(j);
            C0015a c0015a = this.f622b;
            a.this.g = uVarA;
            c0015a.f626b = i;
            View view = uVarA.a.get();
            if (view != null) {
                uVarA.a(view, c0015a);
            }
            return uVarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        c.h.l.u uVarA2 = c.h.l.p.a(this);
        uVarA2.a(1.0f);
        uVarA2.a(j);
        C0015a c0015a2 = this.f622b;
        a.this.g = uVarA2;
        c0015a2.f626b = i;
        View view2 = uVarA2.a.get();
        if (view2 != null) {
            uVarA2.a(view2, c0015a2);
        }
        return uVarA2;
    }

    public int getAnimatedVisibility() {
        return this.g != null ? this.f622b.f626b : getVisibility();
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, c.b.j.ActionBar, c.b.a.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(c.b.j.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f625e;
        if (cVar != null) {
            Configuration configuration2 = cVar.f562c.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            cVar.r = i;
            c.b.p.i.g gVar = cVar.f563d;
            if (gVar != null) {
                gVar.b(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.i = false;
        }
        if (!this.i) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.i = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            c.h.l.u uVar = this.g;
            if (uVar != null) {
                uVar.a();
            }
            super.setVisibility(i);
        }
    }
}
