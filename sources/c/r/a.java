package c.r;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.preference.EditTextPreference;

/* JADX INFO: loaded from: classes.dex */
public class a extends e {
    public EditText s0;
    public CharSequence t0;

    @Override // c.r.e
    public boolean H() {
        return true;
    }

    public final EditTextPreference I() {
        return (EditTextPreference) G();
    }

    @Override // c.r.e, c.k.d.c, androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        super.b(bundle);
        this.t0 = bundle == null ? I().W : bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
    }

    @Override // c.r.e
    public void b(View view) {
        super.b(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.s0 = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.s0.setText(this.t0);
        EditText editText2 = this.s0;
        editText2.setSelection(editText2.getText().length());
        if (I() == null) {
            throw null;
        }
    }

    @Override // c.r.e, c.k.d.c, androidx.fragment.app.Fragment
    public void d(Bundle bundle) {
        super.d(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.t0);
    }

    @Override // c.r.e
    public void e(boolean z) {
        if (z) {
            String string = this.s0.getText().toString();
            EditTextPreference editTextPreferenceI = I();
            if (editTextPreferenceI.a((Object) string)) {
                editTextPreferenceI.d(string);
            }
        }
    }
}
