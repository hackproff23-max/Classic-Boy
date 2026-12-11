package d.c.a.k0;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import c.b.k.i;
import c.b.k.j;
import c.k.d.e;
import c.k.d.r;
import c.r.f;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.portableandroid.classicboy.R;
import d.c.a.v0.g;

/* JADX INFO: loaded from: classes.dex */
public class b extends j implements c.b, f.InterfaceC0042f, c.InterfaceC0090c {
    public int r;
    public Toolbar t;
    public String q = null;
    public boolean s = false;
    public c u = null;

    public interface a {
        void a(Dialog dialog, e eVar);

        void a(Context context, i.a aVar);

        void a(View view, e eVar);

        void a(boolean z);
    }

    /* JADX INFO: renamed from: d.c.a.k0.b$b, reason: collision with other inner class name */
    public static class C0088b extends c.r.e {
        @Override // c.r.e
        public void a(i.a aVar) {
            g.a();
            if (G() instanceof a) {
                ((a) G()).a(g(), aVar);
            } else {
                Log.e("PreferenceDialog", "DialogPreference must implement OnPreferenceDialogListener");
            }
        }

        @Override // c.r.e, c.k.d.c, androidx.fragment.app.Fragment
        public void b(Bundle bundle) {
            g.a();
            super.b(bundle);
            c(true);
        }

        @Override // c.r.e
        public void b(View view) {
            g.a();
            super.b(view);
            if (G() instanceof a) {
                ((a) G()).a(view, g());
            } else {
                Log.e("PreferenceDialog", "DialogPreference must implement OnPreferenceDialogListener");
            }
        }

        @Override // c.r.e
        public void e(boolean z) {
            g.a();
            if (G() instanceof a) {
                ((a) G()).a(z);
            } else {
                Log.e("PreferenceDialog", "DialogPreference must implement OnPreferenceDialogListener");
            }
        }

        @Override // c.r.e, c.k.d.c
        public Dialog g(Bundle bundle) {
            g.a();
            Dialog dialogG = super.g(bundle);
            if (G() instanceof a) {
                ((a) G()).a(dialogG, g());
            }
            return dialogG;
        }

        @Override // c.k.d.c, androidx.fragment.app.Fragment
        public void x() {
            g.a();
            Dialog dialog = this.g0;
            if (dialog != null && this.B) {
                dialog.setDismissMessage(null);
            }
            super.x();
        }
    }

    public Preference a(CharSequence charSequence) {
        return this.u.a(charSequence);
    }

    public Preference a(CharSequence charSequence, CharSequence charSequence2) {
        Preference preferenceA = this.u.a(charSequence);
        return preferenceA == null ? this.u.a(charSequence2) : preferenceA;
    }

    @Override // d.c.a.k0.c.b
    public c.k.d.c a(Preference preference) {
        g.a();
        if (!(preference instanceof a)) {
            return null;
        }
        C0088b c0088b = new C0088b();
        Bundle bundle = new Bundle();
        bundle.putString(TransferTable.COLUMN_KEY, preference.n);
        preference.d();
        c0088b.f(bundle);
        return c0088b;
    }

    @Override // d.c.a.k0.c.InterfaceC0090c
    public void a(c cVar) {
        View view;
        g.a();
        c cVar2 = this.u;
        if (cVar2 != null && (view = cVar2.H) != null) {
            view.setVisibility(8);
        }
        this.u = cVar;
        View view2 = cVar.H;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        b(this.u.y);
    }

    public void a(String str, int i) {
        this.q = str;
        this.r = i;
        if (this.u == null) {
            this.u = c.a(str, i, (String) null);
            r rVarF = f();
            if (rVarF == null) {
                throw null;
            }
            c.k.d.a aVar = new c.k.d.a(rVarF);
            aVar.a(R.id.content, this.u, "STATE_PREFERENCE_FRAGMENT");
            aVar.a();
        }
    }

    @Override // c.r.f.InterfaceC0042f
    public boolean a(f fVar, PreferenceScreen preferenceScreen) {
        g.a();
        r rVarF = f();
        if (rVarF == null) {
            throw null;
        }
        c.k.d.a aVar = new c.k.d.a(rVarF);
        aVar.a(R.id.content, c.a(this.q, this.r, preferenceScreen.n), preferenceScreen.n);
        if (!aVar.h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        aVar.g = true;
        aVar.i = null;
        aVar.a();
        return true;
    }

    public void b(String str) {
        g.b();
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        super.onCreate(bundle);
        setContentView(R.layout.preference_activity);
        if (this.s) {
            Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
            this.t = toolbar;
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        } else {
            Toolbar toolbar2 = (Toolbar) findViewById(R.id.toolbar);
            this.t = toolbar2;
            toolbar2.setVisibility(8);
        }
        if (bundle != null) {
            this.u = (c) f().b(R.id.content);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
