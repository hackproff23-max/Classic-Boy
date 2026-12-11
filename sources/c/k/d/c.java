package c.k.d;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import c.k.d.r.f;

/* JADX INFO: loaded from: classes.dex */
public class c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler W;
    public Runnable X = new a();
    public DialogInterface.OnCancelListener Y = new b();
    public DialogInterface.OnDismissListener Z = new DialogInterfaceOnDismissListenerC0034c();
    public int a0 = 0;
    public int b0 = 0;
    public boolean c0 = true;
    public boolean d0 = true;
    public int e0 = -1;
    public boolean f0;
    public Dialog g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            c cVar = c.this;
            cVar.Z.onDismiss(cVar.g0);
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            c cVar = c.this;
            Dialog dialog = cVar.g0;
            if (dialog != null) {
                cVar.onCancel(dialog);
            }
        }
    }

    /* JADX INFO: renamed from: c.k.d.c$c, reason: collision with other inner class name */
    public class DialogInterfaceOnDismissListenerC0034c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC0034c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            c cVar = c.this;
            Dialog dialog = cVar.g0;
            if (dialog != null) {
                cVar.onDismiss(dialog);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void A() {
        this.F = true;
        Dialog dialog = this.g0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public final Dialog F() {
        Dialog dialog = this.g0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // androidx.fragment.app.Fragment
    public void a(Context context) {
        super.a(context);
        if (this.j0) {
            return;
        }
        this.i0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void a(Bundle bundle) {
        Bundle bundle2;
        this.F = true;
        if (this.d0) {
            View view = this.H;
            if (this.g0 != null) {
                if (view != null) {
                    if (view.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    this.g0.setContentView(view);
                }
                e eVarG = g();
                if (eVarG != null) {
                    this.g0.setOwnerActivity(eVarG);
                }
                this.g0.setCancelable(this.c0);
                this.g0.setOnCancelListener(this.Y);
                this.g0.setOnDismissListener(this.Z);
                if (bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
                    return;
                }
                this.g0.onRestoreInstanceState(bundle2);
            }
        }
    }

    public void a(r rVar, String str) {
        this.i0 = false;
        this.j0 = true;
        if (rVar == null) {
            throw null;
        }
        c.k.d.a aVar = new c.k.d.a(rVar);
        aVar.a(0, this, str, 1);
        aVar.a();
    }

    public final void a(boolean z, boolean z2) {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        this.j0 = false;
        Dialog dialog = this.g0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.g0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.W.getLooper()) {
                    onDismiss(this.g0);
                } else {
                    this.W.post(this.X);
                }
            }
        }
        this.h0 = true;
        if (this.e0 >= 0) {
            r rVarN = n();
            int i = this.e0;
            if (rVarN == null) {
                throw null;
            }
            if (i < 0) {
                throw new IllegalArgumentException(d.a.a.a.a.a("Bad id: ", i));
            }
            rVarN.a((r.e) rVarN.new f(null, i, 1), false);
            this.e0 = -1;
            return;
        }
        r rVarN2 = n();
        if (rVarN2 == null) {
            throw null;
        }
        c.k.d.a aVar = new c.k.d.a(rVarN2);
        aVar.a(this);
        if (z) {
            aVar.a(true);
        } else {
            aVar.a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        super.b(bundle);
        this.W = new Handler();
        this.d0 = this.x == 0;
        if (bundle != null) {
            this.a0 = bundle.getInt("android:style", 0);
            this.b0 = bundle.getInt("android:theme", 0);
            this.c0 = bundle.getBoolean("android:cancelable", true);
            this.d0 = bundle.getBoolean("android:showsDialog", this.d0);
            this.e0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater c(Bundle bundle) {
        LayoutInflater layoutInflaterC = super.c(bundle);
        if (!this.d0 || this.f0) {
            return layoutInflaterC;
        }
        try {
            this.f0 = true;
            Dialog dialogG = g(bundle);
            this.g0 = dialogG;
            int i = this.a0;
            if (i == 1 || i == 2) {
                dialogG.requestWindowFeature(1);
            } else if (i == 3) {
                Window window = dialogG.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
                dialogG.requestWindowFeature(1);
            }
            return layoutInflaterC.cloneInContext(F().getContext());
        } finally {
            this.f0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void d(Bundle bundle) {
        Dialog dialog = this.g0;
        if (dialog != null) {
            bundle.putBundle("android:savedDialogState", dialog.onSaveInstanceState());
        }
        int i = this.a0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.b0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.c0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.d0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.e0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    public Dialog g(Bundle bundle) {
        return new Dialog(C(), this.b0);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.h0) {
            return;
        }
        a(true, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void x() {
        this.F = true;
        Dialog dialog = this.g0;
        if (dialog != null) {
            this.h0 = true;
            dialog.setOnDismissListener(null);
            this.g0.dismiss();
            if (!this.i0) {
                onDismiss(this.g0);
            }
            this.g0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void y() {
        this.F = true;
        if (this.j0 || this.i0) {
            return;
        }
        this.i0 = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void z() {
        this.F = true;
        Dialog dialog = this.g0;
        if (dialog != null) {
            this.h0 = false;
            dialog.show();
        }
    }
}
