package d.c.a;

import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.GameActivity;

/* JADX INFO: loaded from: classes.dex */
public class o implements EmuFunction.OnStateCallbackListener {
    public final /* synthetic */ GameActivity a;

    public o(GameActivity gameActivity) {
        this.a = gameActivity;
    }

    @Override // com.portableandroid.classicboy.EmuFunction.OnStateCallbackListener
    public void a(int i, int i2, int i3) {
        if (i == 11) {
            EmuFunction.setOnStateCallbackListener(null);
            StringBuilder sb = new StringBuilder();
            GameActivity gameActivity = this.a;
            sb.append(gameActivity.u.a(gameActivity.q.k, true));
            sb.append(".png");
            EmuFunctionJni.takeScreenshot(sb.toString());
            d.c.a.v0.g.b();
        }
    }
}
