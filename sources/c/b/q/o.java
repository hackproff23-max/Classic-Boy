package c.b.q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class o extends MultiAutoCompleteTextView implements c.h.l.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f713d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f715c;

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Context context, AttributeSet attributeSet) {
        int i = c.b.a.autoCompleteTextViewStyle;
        super(u0.a(context), attributeSet, i);
        s0.a(this, getContext());
        x0 x0VarA = x0.a(getContext(), attributeSet, f713d, i, 0);
        if (x0VarA.f(0)) {
            setDropDownBackgroundDrawable(x0VarA.b(0));
        }
        x0VarA.f768b.recycle();
        e eVar = new e(this);
        this.f714b = eVar;
        eVar.a(attributeSet, i);
        y yVar = new y(this);
        this.f715c = yVar;
        yVar.a(attributeSet, i);
        this.f715c.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f714b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f715c;
        if (yVar != null) {
            yVar.a();
        }
    }

    @Override // c.h.l.o
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f714b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // c.h.l.o
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f714b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        b.a.a.a.a.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f714b;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f714b;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(c.b.l.a.a.c(getContext(), i));
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f714b;
        if (eVar != null) {
            eVar.b(colorStateList);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f714b;
        if (eVar != null) {
            eVar.a(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f715c;
        if (yVar != null) {
            yVar.a(context, i);
        }
    }
}
