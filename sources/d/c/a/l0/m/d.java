package d.c.a.l0.m;

import android.app.Instrumentation;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import com.bda.controller.Controller;
import com.bda.controller.ControllerListener;
import com.bda.controller.MotionEvent;
import com.bda.controller.StateEvent;

/* JADX INFO: loaded from: classes.dex */
public class d extends d.c.a.l0.m.a implements ControllerListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Controller f2429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f2430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f2431e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Instrumentation f2433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f2434d;

        public a(d dVar, int i, Instrumentation instrumentation, int i2) {
            this.f2432b = i;
            this.f2433c = instrumentation;
            this.f2434d = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f2432b;
            switch (i) {
                case 96:
                case 97:
                    i = 4;
                    break;
                case 99:
                case 100:
                    i = 23;
                    break;
            }
            this.f2433c.sendKeySync(new KeyEvent(this.f2434d, i));
        }
    }

    public d(View view, Controller controller) {
        this.f2429c = controller;
        if (controller != null) {
            controller.setListener(this, new Handler());
        }
        this.f2431e = view;
        int[] iArr = new int[10];
        this.f2430d = iArr;
        iArr[0] = d.c.a.l0.m.a.a(0, true);
        this.f2430d[1] = d.c.a.l0.m.a.a(0, false);
        this.f2430d[2] = d.c.a.l0.m.a.a(1, true);
        this.f2430d[3] = d.c.a.l0.m.a.a(1, false);
        this.f2430d[4] = d.c.a.l0.m.a.a(11, true);
        this.f2430d[5] = d.c.a.l0.m.a.a(11, false);
        this.f2430d[6] = d.c.a.l0.m.a.a(14, true);
        this.f2430d[7] = d.c.a.l0.m.a.a(14, false);
        this.f2430d[8] = d.c.a.l0.m.a.a(17, true);
        this.f2430d[9] = d.c.a.l0.m.a.a(18, true);
    }

    @Override // com.bda.controller.ControllerListener
    public void onKeyEvent(com.bda.controller.KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        float f = action == 0 ? 1.0f : 0.0f;
        d.c.a.s0.a aVarA = d.c.a.s0.a.a();
        View view = this.f2431e;
        if (view != null && view.hasWindowFocus()) {
            a(keyCode, f, keyEvent.getControllerId() + 1000);
        } else if (aVarA.h) {
            new Thread(new a(this, keyCode, new Instrumentation(), action)).start();
        }
    }

    @Override // com.bda.controller.ControllerListener
    public void onMotionEvent(MotionEvent motionEvent) {
        float[] fArr = new float[this.f2430d.length];
        int i = 0;
        while (true) {
            int[] iArr = this.f2430d;
            if (i >= iArr.length) {
                a(this.f2430d, fArr, motionEvent.getControllerId() + 1000);
                return;
            }
            int i2 = iArr[i];
            float axisValue = motionEvent.getAxisValue(d.c.a.l0.m.a.b(i2));
            if (d.c.a.l0.m.a.c(i2) == (axisValue > 0.0f)) {
                fArr[i] = Math.abs(axisValue);
            } else {
                fArr[i] = 0.0f;
            }
            i++;
        }
    }

    @Override // com.bda.controller.ControllerListener
    public void onStateEvent(StateEvent stateEvent) {
    }
}
