package c.b.q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class k extends EditText implements c.h.l.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f695d;

    public k(Context context) {
        this(context, null);
    }

    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.b.a.editTextStyle);
    }

    public k(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        s0.a(this, getContext());
        e eVar = new e(this);
        this.f693b = eVar;
        eVar.a(attributeSet, i);
        y yVar = new y(this);
        this.f694c = yVar;
        yVar.a(attributeSet, i);
        this.f694c.a();
        this.f695d = new x(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f693b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.a();
        }
    }

    @Override // c.h.l.o
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f693b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // c.h.l.o
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f693b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        x xVar;
        return (Build.VERSION.SDK_INT >= 28 || (xVar = this.f695d) == null) ? super.getTextClassifier() : xVar.a();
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
        e eVar = this.f693b;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f693b;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(b.a.a.a.a.a((TextView) this, callback));
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f693b;
        if (eVar != null) {
            eVar.b(colorStateList);
        }
    }

    @Override // c.h.l.o
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f693b;
        if (eVar != null) {
            eVar.a(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f694c;
        if (yVar != null) {
            yVar.a(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        x xVar;
        if (Build.VERSION.SDK_INT >= 28 || (xVar = this.f695d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            xVar.f767b = textClassifier;
        }
    }
}
