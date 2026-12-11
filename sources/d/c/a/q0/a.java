package d.c.a.q0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.g;
import d.c.a.v0.a0;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UserPrefs f2575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f2576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f2577e;

    public a(e eVar, String str, UserPrefs userPrefs, Context context) {
        this.f2577e = eVar;
        this.f2574b = str;
        this.f2575c = userPrefs;
        this.f2576d = context;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
        Context context;
        Activity activity;
        int i2;
        e eVar;
        e.a aVar;
        File file;
        File file2 = null;
        if (i != -1) {
            e eVar2 = this.f2577e;
            e.a aVar2 = eVar2.n;
            if (aVar2 != null) {
                ((g) aVar2).a(true, false, eVar2.l, null);
                return;
            }
            return;
        }
        Iterator<Integer> it = this.f2577e.f.iterator();
        boolean zA = true;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            File file3 = this.f2577e.f2587e.get(iIntValue).a;
            String str = this.f2577e.f2587e.get(iIntValue).f2588b;
            if (this.f2577e.j != null) {
                if (str != null) {
                    file = new File(this.f2577e.j, str);
                    file2 = file;
                } else {
                    file2 = new File(this.f2577e.j, file3.getName());
                }
            } else if (str != null) {
                file = new File(file3.getParent(), str);
                file2 = file;
            } else {
                file2 = file3;
            }
            if (!file3.getAbsolutePath().equals(file2.getAbsolutePath()) && !(zA = c.h.e.b.a.a(file3, file2, true))) {
                break;
            }
        }
        if (zA) {
            if (this.f2574b != null && file2 != null) {
                this.f2575c.x0.edit().putString(this.f2574b, file2.getParent()).apply();
                if (this.f2577e.f2585c == 1) {
                    context = this.f2576d;
                    activity = (Activity) context;
                    i2 = R.string.toast_biosInstallSuccess;
                }
            }
            eVar = this.f2577e;
            aVar = eVar.n;
            if (aVar != null) {
                ((g) aVar).a(false, zA, eVar.l, file2);
            }
        }
        context = this.f2576d;
        activity = (Activity) context;
        i2 = R.string.toast_operationFailed;
        a0.a(activity, context.getString(i2));
        eVar = this.f2577e;
        aVar = eVar.n;
        if (aVar != null) {
            ((g) aVar).a(false, zA, eVar.l, file2);
        }
    }
}
