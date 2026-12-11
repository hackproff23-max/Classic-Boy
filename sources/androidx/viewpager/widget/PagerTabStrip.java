package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends c.y.a.b {
    public boolean A;
    public boolean B;
    public int C;
    public boolean D;
    public float E;
    public float F;
    public int G;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public final Paint x;
    public final Rect y;
    public int z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f1565b;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f1565b;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = new Paint();
        this.y = new Rect();
        this.z = 255;
        this.A = false;
        this.B = false;
        int i = this.o;
        this.r = i;
        this.x.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.s = (int) ((3.0f * f) + 0.5f);
        this.t = (int) ((6.0f * f) + 0.5f);
        this.u = (int) (64.0f * f);
        this.w = (int) ((16.0f * f) + 0.5f);
        this.C = (int) ((1.0f * f) + 0.5f);
        this.v = (int) ((f * 32.0f) + 0.5f);
        this.G = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f1566c.setFocusable(true);
        this.f1566c.setOnClickListener(new a());
        this.f1568e.setFocusable(true);
        this.f1568e.setOnClickListener(new b());
        if (getBackground() == null) {
            this.A = true;
        }
    }

    @Override // c.y.a.b
    public void a(int i, float f, boolean z) {
        Rect rect = this.y;
        int height = getHeight();
        int left = this.f1567d.getLeft() - this.w;
        int right = this.f1567d.getRight() + this.w;
        int i2 = height - this.s;
        rect.set(left, i2, right, height);
        super.a(i, f, z);
        this.z = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f1567d.getLeft() - this.w, i2, this.f1567d.getRight() + this.w, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.A;
    }

    @Override // c.y.a.b
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.v);
    }

    public int getTabIndicatorColor() {
        return this.r;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f1567d.getLeft() - this.w;
        int right = this.f1567d.getRight() + this.w;
        int i = height - this.s;
        this.x.setColor((this.z << 24) | (this.r & 16777215));
        float f = height;
        canvas.drawRect(left, i, right, f, this.x);
        if (this.A) {
            this.x.setColor((-16777216) | (this.r & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.C, getWidth() - getPaddingRight(), f, this.x);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action != 0 && this.D) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.E = x;
            this.F = y;
            this.D = false;
        } else if (action == 1) {
            if (x < this.f1567d.getLeft() - this.w) {
                viewPager = this.f1565b;
                currentItem = viewPager.getCurrentItem() - 1;
            } else if (x > this.f1567d.getRight() + this.w) {
                viewPager = this.f1565b;
                currentItem = viewPager.getCurrentItem() + 1;
            }
            viewPager.setCurrentItem(currentItem);
        } else if (action == 2 && (Math.abs(x - this.E) > this.G || Math.abs(y - this.F) > this.G)) {
            this.D = true;
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (this.B) {
            return;
        }
        this.A = (i & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.B) {
            return;
        }
        this.A = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (this.B) {
            return;
        }
        this.A = i == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.A = z;
        this.B = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.t;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.r = i;
        this.x.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(c.h.e.a.a(getContext(), i));
    }

    @Override // c.y.a.b
    public void setTextSpacing(int i) {
        int i2 = this.u;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }
}
