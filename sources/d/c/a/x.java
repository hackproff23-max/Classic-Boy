package d.c.a;

import android.content.DialogInterface;
import com.portableandroid.classicboy.MainMenuActivity;

/* JADX INFO: loaded from: classes.dex */
public class x implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainMenuActivity f2784b;

    public x(MainMenuActivity mainMenuActivity) {
        this.f2784b = mainMenuActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f2784b.finish();
    }
}
