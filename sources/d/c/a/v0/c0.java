package d.c.a.v0;

import android.content.DialogInterface;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f2672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SeekBar f2673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2674d;

    public c0(i1 i1Var, SeekBar seekBar, int i) {
        this.f2672b = i1Var;
        this.f2673c = seekBar;
        this.f2674d = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        i1 i1Var = this.f2672b;
        if (i1Var != null) {
            i1Var.a(Integer.valueOf(this.f2673c.getProgress() + this.f2674d), i);
        }
    }
}
