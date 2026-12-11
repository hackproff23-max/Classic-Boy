package d.c.a;

import android.text.TextUtils;
import android.util.Log;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.GameActivity;
import d.c.a.v0.j1;

/* JADX INFO: loaded from: classes.dex */
public class p implements j1 {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameActivity f2543b;

    public p(GameActivity gameActivity, String str) {
        this.f2543b = gameActivity;
        this.a = str;
    }

    @Override // d.c.a.v0.j1
    public void a(CharSequence charSequence, int i) {
        if (i == -1) {
            GameActivity.a(this.f2543b, TextUtils.isEmpty(charSequence) ? this.a : charSequence.toString());
        }
        Log.w(EmuFunctionJni.LOG_TAG, "[saveFileFromPrompt->onDialogClosed] emuResume...");
        EmuFunction.resumeEmulator();
        this.f2543b.N = false;
    }
}
