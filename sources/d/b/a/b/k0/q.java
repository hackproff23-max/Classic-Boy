package d.b.a.b.k0;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public class q extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f2111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextInputLayout.f f2112e;
    public final TextInputLayout.g f;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            q qVar = q.this;
            qVar.f2102c.setChecked(!q.a(qVar));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            q qVar = q.this;
            qVar.f2102c.setChecked(!q.a(qVar));
            editText.removeTextChangedListener(q.this.f2111d);
            editText.addTextChangedListener(q.this.f2111d);
        }
    }

    public class c implements TextInputLayout.g {
        public c(q qVar) {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = q.this.a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(q.a(q.this) ? null : PasswordTransformationMethod.getInstance());
            editText.setSelection(selectionEnd);
        }
    }

    public q(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2111d = new a();
        this.f2112e = new b();
        this.f = new c(this);
    }

    public static /* synthetic */ boolean a(q qVar) {
        EditText editText = qVar.a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // d.b.a.b.k0.n
    public void a() {
        this.a.setEndIconDrawable(c.b.l.a.a.c(this.f2101b, d.b.a.b.e.design_password_eye));
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(d.b.a.b.j.password_toggle_content_description));
        this.a.setEndIconOnClickListener(new d());
        this.a.a(this.f2112e);
        TextInputLayout textInputLayout2 = this.a;
        textInputLayout2.R.add(this.f);
    }
}
