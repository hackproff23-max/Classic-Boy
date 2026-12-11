package c.r;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertController;
import androidx.preference.ListPreference;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {
    public int s0;
    public CharSequence[] t0;
    public CharSequence[] u0;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            c cVar = c.this;
            cVar.s0 = i;
            cVar.r0 = -1;
            dialogInterface.dismiss();
        }
    }

    @Override // c.r.e
    public void a(c.b.k.i.a aVar) {
        CharSequence[] charSequenceArr = this.t0;
        int i = this.s0;
        a aVar2 = new a();
        AlertController.b bVar = aVar.a;
        bVar.s = charSequenceArr;
        bVar.u = aVar2;
        bVar.B = i;
        bVar.A = true;
        aVar.b(null, null);
    }

    @Override // c.r.e, c.k.d.c, androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        super.b(bundle);
        if (bundle != null) {
            this.s0 = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.t0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.u0 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) G();
        if (listPreference.W == null || listPreference.X == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.s0 = listPreference.d(listPreference.Y);
        this.t0 = listPreference.W;
        this.u0 = listPreference.X;
    }

    @Override // c.r.e, c.k.d.c, androidx.fragment.app.Fragment
    public void d(Bundle bundle) {
        super.d(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.s0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.t0);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.u0);
    }

    @Override // c.r.e
    public void e(boolean z) {
        int i;
        if (!z || (i = this.s0) < 0) {
            return;
        }
        String string = this.u0[i].toString();
        ListPreference listPreference = (ListPreference) G();
        if (listPreference.a((Object) string)) {
            listPreference.e(string);
        }
    }
}
