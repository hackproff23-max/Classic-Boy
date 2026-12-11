package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import c.r.l;
import c.r.m;
import c.r.p;

/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {
    public final Context b0;
    public final ArrayAdapter c0;
    public Spinner d0;
    public final AdapterView.OnItemSelectedListener e0;

    public class a implements AdapterView.OnItemSelectedListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (i >= 0) {
                String string = DropDownPreference.this.X[i].toString();
                if (string.equals(DropDownPreference.this.Y) || !DropDownPreference.this.a((Object) string)) {
                    return;
                }
                DropDownPreference.this.e(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, m.dropdownPreferenceStyle, 0);
        this.e0 = new a();
        this.b0 = context;
        this.c0 = new ArrayAdapter(this.b0, R.layout.simple_spinner_dropdown_item);
        r();
    }

    @Override // androidx.preference.Preference
    public void a(l lVar) {
        Spinner spinner = (Spinner) lVar.a.findViewById(p.spinner);
        this.d0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.c0);
        this.d0.setOnItemSelectedListener(this.e0);
        Spinner spinner2 = this.d0;
        String str = this.Y;
        CharSequence[] charSequenceArr = this.X;
        int i = -1;
        if (str != null && charSequenceArr != null) {
            for (int length = charSequenceArr.length - 1; length >= 0; length--) {
                if (charSequenceArr[length].equals(str)) {
                    i = length;
                    break;
                }
            }
        }
        spinner2.setSelection(i);
        super.a(lVar);
    }

    @Override // androidx.preference.Preference
    public void g() {
        super.g();
        ArrayAdapter arrayAdapter = this.c0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void j() {
        this.d0.performClick();
    }

    public final void r() {
        this.c0.clear();
        CharSequence[] charSequenceArr = this.W;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                this.c0.add(charSequence.toString());
            }
        }
    }
}
