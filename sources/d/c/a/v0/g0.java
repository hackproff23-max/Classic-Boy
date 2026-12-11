package d.c.a.v0;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements EmuFunction.OnExtractorCallbackListener {
    public final /* synthetic */ Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f2687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f2688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f2689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2690e;
    public final /* synthetic */ ProgressBar f;
    public final /* synthetic */ d1 g;
    public final /* synthetic */ AlertDialog h;
    public final /* synthetic */ y0 i;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f2693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f2694e;
        public final /* synthetic */ int f;

        public a(String str, int i, int i2, int i3, int i4) {
            this.f2691b = str;
            this.f2692c = i;
            this.f2693d = i2;
            this.f2694e = i3;
            this.f = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f2691b;
            if (str != null) {
                g0.this.f2687b.setText(str);
                if (d.b.a.a.b.l.o.f1947d == null) {
                    d.b.a.a.b.l.o.f1947d = this.f2691b;
                }
            }
            g0 g0Var = g0.this;
            if (!g0Var.f2688c.f2730e && this.f2692c != 0) {
                g0Var.f2689d.setProgress(this.f2693d);
                g0.this.f2689d.setMax(this.f2692c);
            }
            g0 g0Var2 = g0.this;
            if ((g0Var2.f2688c.f2730e || g0Var2.f2690e > 1) && this.f2694e != 0) {
                g0.this.f.setProgress(this.f);
                g0.this.f.setMax(this.f2694e);
            }
            int i = this.f2694e;
            if (i != 0 && i == this.f) {
                Log.i(EmuFunctionJni.LOG_TAG, "Extractor ProgressBar dismiss!");
                d1 d1Var = g0.this.g;
                if (d1Var != null) {
                    ((n.a) d1Var).a(d.b.a.a.b.l.o.f1947d, -1);
                }
            }
            g0 g0Var3 = g0.this;
            if (g0Var3.f2688c.f2730e) {
                if (this.f2694e != 0) {
                    return;
                }
                g0Var3.a.getString(R.string.fileExtractor_fail);
                TextUtils.isEmpty(this.f2691b);
                g0Var3 = g0.this;
            } else if (this.f2691b != null || this.f2693d != 0 || this.f2692c != 0 || this.f != 0 || this.f2694e != 0) {
                return;
            }
            g0Var3.h.setMessage(g0Var3.a.getString(R.string.fileExtractor_fail));
        }
    }

    public g0(Context context, TextView textView, n nVar, ProgressBar progressBar, int i, ProgressBar progressBar2, d1 d1Var, AlertDialog alertDialog, y0 y0Var) {
        this.a = context;
        this.f2687b = textView;
        this.f2688c = nVar;
        this.f2689d = progressBar;
        this.f2690e = i;
        this.f = progressBar2;
        this.g = d1Var;
        this.h = alertDialog;
        this.i = y0Var;
    }

    public static /* synthetic */ void a(Context context, final y0 y0Var) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle("Test Dialog").setMessage("Enter password: ").setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: d.c.a.v0.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                g0.c(y0Var, dialogInterface, i);
            }
        }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: d.c.a.v0.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                g0.d(y0Var, dialogInterface, i);
            }
        }).create();
        y0Var.f2774c = alertDialogCreate;
        alertDialogCreate.show();
    }

    public static /* synthetic */ void a(y0 y0Var, DialogInterface dialogInterface, int i) {
        Log.d(EmuFunctionJni.LOG_TAG, "OK press");
        synchronized (y0Var) {
            y0Var.a = 2;
            y0Var.notifyAll();
        }
    }

    public static /* synthetic */ void a(String str, String str2, Context context, final y0 y0Var) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle("Test Dialog").setMessage("Would you like to replace the existing file:\n" + str + "\nwith the file from archive:\n" + str2).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: d.c.a.v0.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                g0.a(y0Var, dialogInterface, i);
            }
        }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: d.c.a.v0.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                g0.b(y0Var, dialogInterface, i);
            }
        }).create();
        y0Var.f2774c = alertDialogCreate;
        alertDialogCreate.show();
    }

    public static /* synthetic */ void b(y0 y0Var, DialogInterface dialogInterface, int i) {
        Log.d(EmuFunctionJni.LOG_TAG, "Cancel press");
        synchronized (y0Var) {
            y0Var.a = 1;
            y0Var.notifyAll();
        }
    }

    public static /* synthetic */ void c(y0 y0Var, DialogInterface dialogInterface, int i) {
        Log.d(EmuFunctionJni.LOG_TAG, "OK press");
        synchronized (y0Var) {
            y0Var.f2773b = "lugodwin88";
            y0Var.notifyAll();
        }
    }

    public static /* synthetic */ void d(y0 y0Var, DialogInterface dialogInterface, int i) {
        Log.d(EmuFunctionJni.LOG_TAG, "Cancel press");
        synchronized (y0Var) {
            y0Var.f2773b = "";
            y0Var.notifyAll();
        }
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnExtractorCallbackListener
    public int a(final String str, long j, long j2, final String str2, long j3, long j4) {
        final Context context = this.a;
        final y0 y0Var = this.i;
        ((Activity) context).runOnUiThread(new Runnable() { // from class: d.c.a.v0.a
            @Override // java.lang.Runnable
            public final void run() {
                g0.a(str, str2, context, y0Var);
            }
        });
        synchronized (this.i) {
            try {
                this.i.wait(600000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        StringBuilder sbA = d.a.a.a.a.a("[7z overwrite callback] User input = ");
        sbA.append(this.i.a);
        Log.d(EmuFunctionJni.LOG_TAG, sbA.toString());
        if (this.i.a == 5) {
            n.e();
            Dialog dialog = this.i.f2774c;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        return this.i.a;
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnExtractorCallbackListener
    public String a(String str) {
        final Context context = this.a;
        final y0 y0Var = this.i;
        ((Activity) context).runOnUiThread(new Runnable() { // from class: d.c.a.v0.b
            @Override // java.lang.Runnable
            public final void run() {
                g0.a(context, y0Var);
            }
        });
        synchronized (this.i) {
            try {
                this.i.wait(600000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        y0 y0Var2 = this.i;
        if (y0Var2.f2773b == null) {
            Dialog dialog = y0Var2.f2774c;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.i.f2773b = "";
        }
        return this.i.f2773b;
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnExtractorCallbackListener
    public void a(String str, int i, int i2, int i3, int i4) {
        if (str != null) {
            Log.i(EmuFunctionJni.LOG_TAG, "File=" + str);
        }
        if (i2 != 0) {
            Log.i(EmuFunctionJni.LOG_TAG, "File total=" + i2 + ",progress=" + i);
        }
        if (i4 != 0) {
            Log.i(EmuFunctionJni.LOG_TAG, "Archive total=" + i4 + ",progress=" + i3);
        }
        ((Activity) this.a).runOnUiThread(new a(str, i2, i, i4, i3));
    }
}
