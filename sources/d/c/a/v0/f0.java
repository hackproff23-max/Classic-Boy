package d.c.a.v0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1 f2685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f2686c;

    public f0(d1 d1Var, Context context) {
        this.f2685b = d1Var;
        this.f2686c = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            Log.w(EmuFunctionJni.LOG_TAG, "[JAVA]Extractor Cancel!!");
            EmuFunction.setOnExtractorCallbackListener(null);
            q1.a = true;
            n.e();
            d1 d1Var = this.f2685b;
            if (d1Var != null) {
                ((n.a) d1Var).a(null, i);
            }
            EmuFunction.setOnExtractorCallbackListener(null);
            dialogInterface.dismiss();
            Activity activity = (Activity) this.f2686c;
            a0.a(activity, true, activity.getString(R.string.toast_extractorCanceled, new Object[0]));
        }
    }
}
