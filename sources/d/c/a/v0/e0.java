package d.c.a.v0;

import android.content.DialogInterface;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f2681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SeekBar f2682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2683d;

    public e0(i1 i1Var, SeekBar seekBar, int i) {
        this.f2681b = i1Var;
        this.f2682c = seekBar;
        this.f2683d = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        i1 i1Var = this.f2681b;
        if (i1Var != null) {
            i1Var.a(Integer.valueOf(this.f2682c.getProgress() + this.f2683d), i);
        }
    }
}
