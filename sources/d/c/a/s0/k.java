package d.c.a.s0;

import android.app.AlertDialog;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class k {
    public final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f2629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AlertDialog.Builder f2630c;

    public interface a {
    }

    public k(Context context, String str, String[] strArr, a aVar) {
        this.a = aVar;
        this.f2629b = strArr;
        this.f2630c = new AlertDialog.Builder(context).setTitle(str);
    }
}
