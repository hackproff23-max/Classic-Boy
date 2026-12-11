package d.c.a.q0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.g;
import d.c.a.v0.a0;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UserPrefs f2580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f2581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f2582e;

    public c(e eVar, String str, UserPrefs userPrefs, Context context) {
        this.f2582e = eVar;
        this.f2579b = str;
        this.f2580c = userPrefs;
        this.f2581d = context;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
        File file;
        Context context;
        Activity activity;
        int i2;
        e eVar;
        e.a aVar;
        if (i != -1) {
            e eVar2 = this.f2582e;
            e.a aVar2 = eVar2.n;
            if (aVar2 != null) {
                ((g) aVar2).a(true, false, eVar2.l, null);
                return;
            }
            return;
        }
        e eVar3 = this.f2582e;
        File file2 = eVar3.f2587e.get(eVar3.m).a;
        e eVar4 = this.f2582e;
        String str = eVar4.f2587e.get(eVar4.m).f2588b;
        if (this.f2582e.j != null) {
            file = str != null ? new File(this.f2582e.j, str) : new File(this.f2582e.j, file2.getName());
        } else {
            file = str != null ? new File(file2.getParent(), str) : file2;
        }
        boolean zA = !file2.getAbsolutePath().equals(file.getAbsolutePath()) ? c.h.e.b.a.a(file2, file, true) : true;
        if (zA) {
            if (this.f2579b != null) {
                this.f2580c.x0.edit().putString(this.f2579b, file.getAbsolutePath()).apply();
                if (this.f2582e.f2585c == 1) {
                    context = this.f2581d;
                    activity = (Activity) context;
                    i2 = R.string.toast_biosInstallSuccess;
                }
            }
            eVar = this.f2582e;
            aVar = eVar.n;
            if (aVar != null) {
                ((g) aVar).a(false, zA, eVar.l, file);
            }
        }
        context = this.f2581d;
        activity = (Activity) context;
        i2 = R.string.toast_operationFailed;
        a0.a(activity, context.getString(i2));
        eVar = this.f2582e;
        aVar = eVar.n;
        if (aVar != null) {
            ((g) aVar).a(false, zA, eVar.l, file);
        }
    }
}
