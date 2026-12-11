package c.r;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.preference.DialogPreference;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends c.k.d.c implements DialogInterface.OnClickListener {
    public DialogPreference k0;
    public CharSequence l0;
    public CharSequence m0;
    public CharSequence n0;
    public CharSequence o0;
    public int p0;
    public BitmapDrawable q0;
    public int r0;

    public DialogPreference G() {
        if (this.k0 == null) {
            this.k0 = (DialogPreference) ((DialogPreference.a) r()).a(this.g.getString(TransferTable.COLUMN_KEY));
        }
        return this.k0;
    }

    public boolean H() {
        return false;
    }

    public void a(c.b.k.i.a aVar) {
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        BitmapDrawable bitmapDrawable;
        super.b(bundle);
        c.n.j jVarR = r();
        if (!(jVarR instanceof DialogPreference.a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.a aVar = (DialogPreference.a) jVarR;
        String string = this.g.getString(TransferTable.COLUMN_KEY);
        if (bundle != null) {
            this.l0 = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.m0 = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.n0 = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.o0 = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.p0 = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.q0 = new BitmapDrawable(o(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) aVar.a(string);
        this.k0 = dialogPreference;
        this.l0 = dialogPreference.Q;
        this.m0 = dialogPreference.T;
        this.n0 = dialogPreference.U;
        this.o0 = dialogPreference.R;
        this.p0 = dialogPreference.V;
        Drawable drawable = dialogPreference.S;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            bitmapDrawable = (BitmapDrawable) drawable;
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            bitmapDrawable = new BitmapDrawable(o(), bitmapCreateBitmap);
        }
        this.q0 = bitmapDrawable;
    }

    public void b(View view) {
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.o0;
            int i = 8;
            if (!TextUtils.isEmpty(charSequence)) {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i = 0;
            }
            if (viewFindViewById.getVisibility() != i) {
                viewFindViewById.setVisibility(i);
            }
        }
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public void d(Bundle bundle) {
        super.d(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.l0);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.m0);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.n0);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.o0);
        bundle.putInt("PreferenceDialogFragment.layout", this.p0);
        BitmapDrawable bitmapDrawable = this.q0;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    public abstract void e(boolean z);

    @Override // c.k.d.c
    public Dialog g(Bundle bundle) {
        c.k.d.e eVarG = g();
        this.r0 = -2;
        c.b.k.i.a aVar = new c.b.k.i.a(eVarG);
        CharSequence charSequence = this.l0;
        AlertController.b bVar = aVar.a;
        bVar.f = charSequence;
        bVar.f80d = this.q0;
        aVar.b(this.m0, this);
        aVar.a(this.n0, this);
        int i = this.p0;
        View viewInflate = null;
        if (i != 0) {
            LayoutInflater layoutInflaterE = this.O;
            if (layoutInflaterE == null) {
                layoutInflaterE = e((Bundle) null);
            }
            viewInflate = layoutInflaterE.inflate(i, (ViewGroup) null);
        }
        if (viewInflate != null) {
            b(viewInflate);
            AlertController.b bVar2 = aVar.a;
            bVar2.w = viewInflate;
            bVar2.v = 0;
            bVar2.x = false;
        } else {
            aVar.a.h = this.o0;
        }
        a(aVar);
        c.b.k.i iVarA = aVar.a();
        if (H()) {
            iVarA.getWindow().setSoftInputMode(5);
        }
        return iVarA;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.r0 = i;
    }

    @Override // c.k.d.c, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        e(this.r0 == -1);
    }
}
