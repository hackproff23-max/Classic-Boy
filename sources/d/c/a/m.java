package d.c.a;

import android.content.DialogInterface;
import com.portableandroid.classicboy.EntryActivity;
import com.portableandroid.classicboy.R;

/* JADX INFO: loaded from: classes.dex */
public class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f2476b;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            m.this.f2476b.finish();
        }
    }

    public m(EntryActivity entryActivity) {
        this.f2476b = entryActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        EntryActivity entryActivity = this.f2476b;
        c.b.k.i.a aVar = new c.b.k.i.a(entryActivity);
        aVar.a.f = this.f2476b.getString(R.string.error_title);
        aVar.a.h = this.f2476b.getString(R.string.assetExtractor_failed_permissions);
        aVar.b(this.f2476b.getString(android.R.string.ok), new a());
        aVar.a.o = false;
        entryActivity.B = aVar.b();
    }
}
