package d.c.a.l0.m;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import d.c.a.v0.g;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends d.c.a.l0.m.a implements View.OnKeyListener, DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f2422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Integer> f2423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f2424e;

    public enum a {
        DEFAULT,
        USB_BT_JOYSTICK_CENTER,
        BT_CONTROLLER,
        EXAMPLE_IME
    }

    public c(View view, a aVar, List<Integer> list) {
        this.f2422c = aVar;
        this.f2423d = list;
        this.f2424e = view;
        view.setOnKeyListener(this);
        view.requestFocus();
    }

    public boolean a(int i, KeyEvent keyEvent) {
        int i2;
        float f;
        float f2;
        float f3;
        View view = this.f2424e;
        if (view != null && !view.hasWindowFocus()) {
            g.b();
            return false;
        }
        if (d.c.a.l0.b.f2414c) {
            keyEvent = d.c.a.l0.b.a(keyEvent);
            if (keyEvent == null) {
                return true;
            }
            i = keyEvent.getKeyCode();
        }
        List<Integer> list = this.f2423d;
        if (list != null && list.contains(Integer.valueOf(i))) {
            return false;
        }
        g.b();
        if (i <= 255) {
            f3 = 1.0f;
        } else {
            if (this.f2422c.ordinal() != 3) {
                i2 = i / 100;
                f = i % 100.0f;
                f2 = 64.0f;
            } else {
                i2 = i & 255;
                f = i >> 8;
                f2 = 255.0f;
            }
            int i3 = i2;
            f3 = f / f2;
            i = i3;
        }
        if (keyEvent.getAction() == 1) {
            f3 = 0.0f;
        }
        return a(i, f3, keyEvent.getDeviceId());
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return a(i, keyEvent);
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        return a(i, keyEvent);
    }
}
