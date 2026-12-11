package c.b.k;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: c.b.k.a$a, reason: collision with other inner class name */
    public static class C0009a extends ViewGroup.MarginLayoutParams {
        public int a;

        public C0009a(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.a = 8388627;
        }

        public C0009a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.b.j.ActionBarLayout);
            this.a = typedArrayObtainStyledAttributes.getInt(c.b.j.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0009a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
        }

        public C0009a(C0009a c0009a) {
            super((ViewGroup.MarginLayoutParams) c0009a);
            this.a = 0;
            this.a = c0009a.a;
        }
    }

    public interface b {
        void a(boolean z);
    }

    @Deprecated
    public static abstract class c {
        public abstract void a();
    }

    public c.b.p.a a(c.b.p.a.InterfaceC0013a interfaceC0013a) {
        return null;
    }

    public abstract void a(int i);

    public abstract void a(Configuration configuration);

    public abstract void a(Drawable drawable);

    public abstract void a(CharSequence charSequence);

    public abstract void a(boolean z);

    public boolean a() {
        return false;
    }

    public abstract boolean a(int i, KeyEvent keyEvent);

    public boolean a(KeyEvent keyEvent) {
        return false;
    }

    public abstract void b(boolean z);

    public abstract boolean b();

    public abstract int c();

    public abstract void c(boolean z);

    public abstract Context d();

    public abstract void d(boolean z);

    public abstract void e();

    public abstract void e(boolean z);

    public boolean f() {
        return false;
    }

    public void g() {
    }

    public boolean h() {
        return false;
    }
}
