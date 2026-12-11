package d.c.a.n0;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import c.b.k.i;
import d.c.a.v0.q1;

/* JADX INFO: loaded from: classes.dex */
public class b extends c.k.d.c {
    public int k0 = 0;

    public class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean[] f2501b;

        public a(boolean[] zArr) {
            this.f2501b = zArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (b.this.g() instanceof c) {
                ((c) b.this.g()).a(b.this.k0, this.f2501b, i);
            } else {
                Log.e("MultiSelectListDialog", "Activity doesn't implement DialogMultiSelectListener");
            }
        }
    }

    /* JADX INFO: renamed from: d.c.a.n0.b$b, reason: collision with other inner class name */
    public class DialogInterfaceOnMultiChoiceClickListenerC0095b implements DialogInterface.OnMultiChoiceClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean[] f2503b;

        public DialogInterfaceOnMultiChoiceClickListenerC0095b(b bVar, boolean[] zArr) {
            this.f2503b = zArr;
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i, boolean z) {
            boolean[] zArr = this.f2503b;
            if (z) {
                if (i < zArr.length) {
                    zArr[i] = true;
                }
            } else if (i < zArr.length) {
                zArr[i] = false;
            }
        }
    }

    public interface c {
        void a(int i, boolean[] zArr, int i2);
    }

    public static b a(int i, String str, CharSequence[] charSequenceArr, boolean[] zArr) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putInt("STATE_ID", i);
        bundle.putString("STATE_TITLE", str);
        bundle.putCharSequenceArray("STATE_ARRAY", charSequenceArr);
        bundle.putBooleanArray("STATE_CHECKED", zArr);
        bVar.f(bundle);
        return bVar;
    }

    @Override // c.k.d.c
    public Dialog g(Bundle bundle) {
        c(true);
        String string = this.g.getString("STATE_TITLE");
        CharSequence[] charSequenceArray = this.g.getCharSequenceArray("STATE_ARRAY");
        boolean[] booleanArray = this.g.getBooleanArray("STATE_CHECKED");
        this.k0 = this.g.getInt("STATE_ID");
        a aVar = new a(booleanArray);
        DialogInterfaceOnMultiChoiceClickListenerC0095b dialogInterfaceOnMultiChoiceClickListenerC0095b = new DialogInterfaceOnMultiChoiceClickListenerC0095b(this, booleanArray);
        i.a aVar2 = new i.a(g());
        aVar2.a.f = string;
        aVar2.a(charSequenceArray, booleanArray, dialogInterfaceOnMultiChoiceClickListenerC0095b);
        aVar2.a.o = false;
        aVar2.a(g().getString(R.string.cancel), aVar);
        aVar2.b(g().getString(R.string.ok), aVar);
        i iVarA = aVar2.a();
        ListView listView = iVarA.f459d.g;
        listView.setDivider(g().getResources().getDrawable(R.drawable.divider_horizontal_dark));
        listView.setDividerHeight(q1.a(g(), 2));
        return iVarA;
    }

    @Override // c.k.d.c, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (g() instanceof c) {
            ((c) g()).a(this.k0, null, -2);
        } else {
            Log.e("RadioSelectListDialog", "Activity doesn't implement DialogRadioSelectListener");
        }
    }

    @Override // c.k.d.c, androidx.fragment.app.Fragment
    public void x() {
        Dialog dialog = this.g0;
        if (dialog != null && this.B) {
            dialog.setDismissMessage(null);
        }
        super.x();
    }
}
