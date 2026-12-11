package c.b.k;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class s extends Dialog implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.h.l.c.a f481c;

    public class a implements c.h.l.c.a {
        public a() {
        }

        @Override // c.h.l.c.a
        public boolean a(KeyEvent keyEvent) {
            return s.this.a(keyEvent);
        }
    }

    public s(Context context, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(c.b.a.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(context, i2);
        this.f481c = new a();
        l lVarA = a();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(c.b.a.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((m) lVarA).O = i;
        lVarA.a((Bundle) null);
    }

    public l a() {
        if (this.f480b == null) {
            this.f480b = l.a(this, this);
        }
        return this.f480b;
    }

    @Override // c.b.k.k
    public c.b.p.a a(c.b.p.a.InterfaceC0013a interfaceC0013a) {
        return null;
    }

    @Override // c.b.k.k
    public void a(c.b.p.a aVar) {
    }

    public boolean a(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().a(view, layoutParams);
    }

    @Override // c.b.k.k
    public void b(c.b.p.a aVar) {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        a().c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return c.h.l.c.a(this.f481c, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        m mVar = (m) a();
        mVar.f();
        return (T) mVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        a().b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        a().a();
        super.onCreate(bundle);
        a().a(bundle);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        m mVar = (m) a();
        mVar.L = false;
        mVar.i();
        c.b.k.a aVar = mVar.i;
        if (aVar != null) {
            aVar.e(false);
        }
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        a().b(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().a(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().b(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        a().a(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().a(charSequence);
    }
}
