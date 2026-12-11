package d.c.a.v0;

import android.content.Context;
import android.content.DialogInterface;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.settings.AppData;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppData f2758c;

    public p0(Context context, AppData appData) {
        this.f2757b = context;
        this.f2758c = appData;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i != -3) {
            if (i == -1) {
                q1.a(this.f2757b, this.f2758c);
            }
        } else {
            byte[] bArr = new byte[EmuFunctionJni.CB819A7E85291748CB208EF036148CC522(5)];
            EmuFunctionJni.CBC8CDCE9C0B068E0604EC3C658642B9C3(bArr, 5);
            q1.a(this.f2757b, new String(bArr));
        }
    }
}
