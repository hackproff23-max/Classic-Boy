package d.c.a.v0;

import android.content.DialogInterface;
import android.widget.CheckBox;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheckBox f2748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1 f2749c;

    public o0(CheckBox checkBox, i1 i1Var) {
        this.f2748b = checkBox;
        this.f2749c = i1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f2749c.a(Integer.valueOf((int) (i == -1 ? this.f2748b.isChecked() : -1)), i);
    }
}
