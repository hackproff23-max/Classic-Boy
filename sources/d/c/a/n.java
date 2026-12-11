package d.c.a;

import android.content.DialogInterface;
import com.portableandroid.classicboy.EntryActivity;

/* JADX INFO: loaded from: classes.dex */
public class n implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f2496b;

    public n(EntryActivity entryActivity) {
        this.f2496b = entryActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f2496b.k();
    }
}
