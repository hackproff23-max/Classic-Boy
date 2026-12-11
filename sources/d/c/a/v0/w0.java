package d.c.a.v0;

import android.content.DialogInterface;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f2768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f2769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ File f2770e;

    public w0(List list, e1 e1Var, List list2, File file) {
        this.f2767b = list;
        this.f2768c = e1Var;
        this.f2769d = list2;
        this.f2770e = file;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        e1 e1Var;
        File file;
        if (i >= 0 && i < this.f2767b.size()) {
            e1Var = this.f2768c;
            file = new File((String) this.f2769d.get(i));
        } else if (i == -1) {
            e1Var = this.f2768c;
            file = this.f2770e;
        } else {
            e1Var = this.f2768c;
            file = null;
        }
        e1Var.a(file, i);
    }
}
