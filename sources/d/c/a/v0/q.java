package d.c.a.v0;

import android.content.Context;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public final class q implements e1 {
    public final /* synthetic */ r a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileFilter f2761d;

    public q(r rVar, Context context, String str, FileFilter fileFilter) {
        this.a = rVar;
        this.f2759b = context;
        this.f2760c = str;
        this.f2761d = fileFilter;
    }

    @Override // d.c.a.v0.e1
    public void a(File file, int i) {
        if (i >= 0) {
            if (!file.isFile()) {
                c.h.e.b.a.a(this.f2759b, file, this.f2760c, this.f2761d, this.a);
                return;
            }
            r rVar = this.a;
            if (rVar != null) {
                rVar.a(file);
            }
        }
    }
}
