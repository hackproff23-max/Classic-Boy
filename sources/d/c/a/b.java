package d.c.a;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import com.portableandroid.classicboy.CheatsActivity;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import d.c.a.v0.q1;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.c.a.v0.n f2336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CheatsActivity f2337c;

    public class a implements DialogInterface.OnCancelListener {
        public a(b bVar) {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            Log.w(EmuFunctionJni.LOG_TAG, "PROGRESS BACK CANCEL!");
            q1.a = true;
            d.c.a.v0.n.e();
        }
    }

    public b(CheatsActivity cheatsActivity, d.c.a.v0.n nVar) {
        this.f2337c = cheatsActivity;
        this.f2336b = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0072  */
    /* JADX WARN: Code duplicated, block: B:14:0x0084  */
    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sbA;
        CheatsActivity cheatsActivity;
        int i;
        CheatsActivity cheatsActivity2;
        ProgressDialog progressDialog;
        String string = this.f2337c.getString(R.string.fileExtractor_message);
        d.c.a.v0.n nVar = this.f2336b;
        if (!nVar.o || nVar.i < q1.a((Context) this.f2337c)) {
            if (this.f2336b.g >= 62914560) {
                sbA = d.a.a.a.a.a(string);
                cheatsActivity = this.f2337c;
                i = R.string.confirm_extractorWarning1;
            }
            cheatsActivity2 = this.f2337c;
            progressDialog = cheatsActivity2.I;
            if (progressDialog == null) {
                cheatsActivity2.I = ProgressDialog.show(cheatsActivity2, "", string, true, true);
                this.f2337c.I.setCanceledOnTouchOutside(false);
            } else {
                progressDialog.setMessage(string);
            }
            this.f2337c.I.setOnCancelListener(new a(this));
        }
        StringBuilder sbA2 = d.a.a.a.a.a("Low memory warning: require=");
        sbA2.append(this.f2336b.i);
        sbA2.append(", available=");
        sbA2.append(q1.a((Context) this.f2337c));
        Log.w(EmuFunctionJni.LOG_TAG, sbA2.toString());
        sbA = new StringBuilder();
        sbA.append(string);
        cheatsActivity = this.f2337c;
        i = R.string.confirm_extractorWarning2;
        sbA.append(cheatsActivity.getString(i));
        string = sbA.toString();
        cheatsActivity2 = this.f2337c;
        progressDialog = cheatsActivity2.I;
        if (progressDialog == null) {
            cheatsActivity2.I = ProgressDialog.show(cheatsActivity2, "", string, true, true);
            this.f2337c.I.setCanceledOnTouchOutside(false);
        } else {
            progressDialog.setMessage(string);
        }
        this.f2337c.I.setOnCancelListener(new a(this));
    }
}
