package d.c.a.q0;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public class b implements DialogInterface.OnMultiChoiceClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f2578b;

    public b(e eVar) {
        this.f2578b = eVar;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public void onClick(DialogInterface dialogInterface, int i, boolean z) {
        if (i >= 0) {
            e eVar = this.f2578b;
            if (z) {
                if (eVar.f.contains(Integer.valueOf(i))) {
                    return;
                }
                this.f2578b.f.add(Integer.valueOf(i));
            } else if (eVar.f.contains(Integer.valueOf(i))) {
                this.f2578b.f.remove(Integer.valueOf(i));
            }
        }
    }
}
