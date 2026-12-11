package c.b.p.i;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.b.k.i f594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f595d;

    public h(g gVar) {
        this.f593b = gVar;
    }

    @Override // c.b.p.i.m.a
    public void a(g gVar, boolean z) {
        c.b.k.i iVar;
        if ((z || gVar == this.f593b) && (iVar = this.f594c) != null) {
            iVar.dismiss();
        }
    }

    @Override // c.b.p.i.m.a
    public boolean a(g gVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f593b.a((i) this.f595d.a().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        e eVar = this.f595d;
        g gVar = this.f593b;
        m.a aVar = eVar.i;
        if (aVar != null) {
            aVar.a(gVar, true);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f594c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f594c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f593b.a(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f593b.performShortcut(i, keyEvent, 0);
    }
}
