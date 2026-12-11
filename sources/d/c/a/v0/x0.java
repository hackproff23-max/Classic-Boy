package d.c.a.v0;

import android.content.DialogInterface;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j1 f2771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EditText f2772c;

    public x0(j1 j1Var, EditText editText) {
        this.f2771b = j1Var;
        this.f2772c = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        j1 j1Var;
        String string;
        if (i == -1) {
            j1Var = this.f2771b;
            string = this.f2772c.getText().toString();
        } else {
            j1Var = this.f2771b;
            string = null;
        }
        j1Var.a(string, i);
    }
}
