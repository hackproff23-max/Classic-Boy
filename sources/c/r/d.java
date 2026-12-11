package c.r;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d extends e {
    public Set<String> s0 = new HashSet();
    public boolean t0;
    public CharSequence[] u0;
    public CharSequence[] v0;

    public class a implements DialogInterface.OnMultiChoiceClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i, boolean z) {
            boolean z2;
            boolean zRemove;
            d dVar = d.this;
            if (z) {
                z2 = dVar.t0;
                zRemove = dVar.s0.add(dVar.v0[i].toString());
            } else {
                z2 = dVar.t0;
                zRemove = dVar.s0.remove(dVar.v0[i].toString());
            }
            dVar.t0 = zRemove | z2;
        }
    }

    @Override // c.r.e
    public void a(c.b.k.i.a aVar) {
        int length = this.v0.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.s0.contains(this.v0[i].toString());
        }
        aVar.a(this.u0, zArr, new a());
    }

    @Override // c.r.e, c.k.d.c, androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        super.b(bundle);
        if (bundle != null) {
            this.s0.clear();
            this.s0.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.t0 = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.u0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.v0 = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) G();
        if (multiSelectListPreference.W == null || multiSelectListPreference.X == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.s0.clear();
        this.s0.addAll(multiSelectListPreference.Y);
        this.t0 = false;
        this.u0 = multiSelectListPreference.W;
        this.v0 = multiSelectListPreference.X;
    }

    @Override // c.r.e, c.k.d.c, androidx.fragment.app.Fragment
    public void d(Bundle bundle) {
        super.d(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.s0));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.t0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.u0);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.v0);
    }

    @Override // c.r.e
    public void e(boolean z) {
        if (z && this.t0) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) G();
            if (multiSelectListPreference.a((Object) this.s0)) {
                multiSelectListPreference.b(this.s0);
            }
        }
        this.t0 = false;
    }
}
