package d.b.a.a.b;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class j extends c.k.d.c {
    public Dialog k0 = null;
    public DialogInterface.OnCancelListener l0 = null;

    @Override // c.k.d.c
    public void a(c.k.d.r rVar, String str) {
        super.a(rVar, str);
    }

    @Override // c.k.d.c
    public Dialog g(Bundle bundle) {
        if (this.k0 == null) {
            this.d0 = false;
        }
        return this.k0;
    }

    @Override // c.k.d.c, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.l0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
