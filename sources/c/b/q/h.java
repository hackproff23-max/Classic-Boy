package c.b.q;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class h extends CheckedTextView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f669c = {R.attr.checkMark};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f670b;

    public h(Context context, AttributeSet attributeSet) {
        super(u0.a(context), attributeSet, R.attr.checkedTextViewStyle);
        s0.a(this, getContext());
        y yVar = new y(this);
        this.f670b = yVar;
        yVar.a(attributeSet, R.attr.checkedTextViewStyle);
        this.f670b.a();
        x0 x0VarA = x0.a(getContext(), attributeSet, f669c, R.attr.checkedTextViewStyle, 0);
        setCheckMarkDrawable(x0VarA.b(0));
        x0VarA.f768b.recycle();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        y yVar = this.f670b;
        if (yVar != null) {
            yVar.a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        b.a.a.a.a.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(c.b.l.a.a.c(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(b.a.a.a.a.a((TextView) this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f670b;
        if (yVar != null) {
            yVar.a(context, i);
        }
    }
}
