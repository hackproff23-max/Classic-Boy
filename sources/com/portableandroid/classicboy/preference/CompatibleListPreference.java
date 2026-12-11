package com.portableandroid.classicboy.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController;
import androidx.preference.ListPreference;
import c.b.k.i;
import c.k.d.e;
import c.r.l;
import com.portableandroid.classicboy.R;
import d.c.a.k0.b;

/* JADX INFO: loaded from: classes.dex */
public class CompatibleListPreference extends ListPreference implements b.a {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            CompatibleListPreference compatibleListPreference = CompatibleListPreference.this;
            compatibleListPreference.e(compatibleListPreference.X[i].toString());
            dialogInterface.dismiss();
        }
    }

    public CompatibleListPreference(Context context) {
        super(context);
    }

    public CompatibleListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // d.c.a.k0.b.a
    public /* synthetic */ void a(Dialog dialog, e eVar) {
        d.c.a.k0.a.a(this, dialog, eVar);
    }

    @Override // d.c.a.k0.b.a
    public void a(Context context, i.a aVar) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.list_item_preference, this.W);
        int iD = d(a((String) null));
        aVar.a.f = this.j;
        a aVar2 = new a();
        AlertController.b bVar = aVar.a;
        bVar.t = arrayAdapter;
        bVar.u = aVar2;
        bVar.B = iD;
        bVar.A = true;
        aVar.b(null, null);
    }

    @Override // d.c.a.k0.b.a
    public void a(View view, e eVar) {
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        super.a(lVar);
    }

    @Override // d.c.a.k0.b.a
    public void a(boolean z) {
    }

    @Override // androidx.preference.ListPreference, androidx.preference.Preference
    public CharSequence d() {
        if (super.d() == null) {
            return null;
        }
        String string = super.d().toString();
        int iIndexOf = string.indexOf(10);
        return iIndexOf > 0 ? string.substring(0, iIndexOf) : string;
    }
}
