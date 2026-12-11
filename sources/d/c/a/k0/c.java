package d.c.a.k0;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c.k.d.r;
import c.r.f;
import c.r.j;
import com.portableandroid.classicboy.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends f {
    public boolean f0 = false;
    public boolean g0 = false;

    public class a implements RecyclerView.q {
        public final /* synthetic */ RecyclerView a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.g f2397b;

        /* JADX INFO: renamed from: d.c.a.k0.c$a$a, reason: collision with other inner class name */
        public class ViewOnKeyListenerC0089a implements View.OnKeyListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ LinearLayoutManager f2399b;

            public ViewOnKeyListenerC0089a(LinearLayoutManager linearLayoutManager) {
                this.f2399b = linearLayoutManager;
            }

            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                int childAdapterPosition = a.this.a.getChildAdapterPosition(this.f2399b.e());
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                c.a.c cVarG = c.this.g();
                if (cVarG instanceof e) {
                    ((e) cVarG).a(childAdapterPosition, i, keyEvent);
                }
                if (i == 19) {
                    return childAdapterPosition == 0;
                }
                if (i != 20) {
                    return i == 22;
                }
                return childAdapterPosition >= a.this.f2397b.a() - 1;
            }
        }

        public a(RecyclerView recyclerView, RecyclerView.g gVar) {
            this.a = recyclerView;
            this.f2397b = gVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void a(View view) {
            RecyclerView.d0 d0VarFindViewHolderForItemId;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.a.getLayoutManager();
            view.setOnKeyListener(new ViewOnKeyListenerC0089a(linearLayoutManager));
            view.setFocusable(true);
            if (this.f2397b.a() > 0) {
                View viewA = linearLayoutManager.a(0, linearLayoutManager.d(), true, false);
                int iJ = viewA == null ? -1 : linearLayoutManager.j(viewA);
                if (iJ == -1 || (d0VarFindViewHolderForItemId = this.a.findViewHolderForItemId(this.f2397b.a(iJ))) == null) {
                    return;
                }
                c cVar = c.this;
                if (cVar.f0) {
                    return;
                }
                cVar.f0 = true;
                d0VarFindViewHolderForItemId.a.requestFocus();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void b(View view) {
        }
    }

    public interface b {
        c.k.d.c a(Preference preference);
    }

    /* JADX INFO: renamed from: d.c.a.k0.c$c, reason: collision with other inner class name */
    public interface InterfaceC0090c {
        void a(c cVar);
    }

    public interface d {
        void a(Bundle bundle, String str);
    }

    public interface e {
        void a(int i, int i2, KeyEvent keyEvent);
    }

    public static c a(String str, int i, String str2) {
        c cVar = new c();
        Bundle bundle = new Bundle();
        bundle.putString("STATE_SHATED_PREFS_NAME", str);
        bundle.putInt("STATE_RESOURCE_ID", i);
        bundle.putString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT", str2);
        cVar.f(bundle);
        return cVar;
    }

    @Override // c.r.f
    public void F() {
        RecyclerView recyclerView = this.Y;
        recyclerView.addOnChildAttachStateChangeListener(new a(recyclerView, recyclerView.getAdapter()));
    }

    @Override // c.r.f, androidx.fragment.app.Fragment
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (g() instanceof InterfaceC0090c) {
            ((InterfaceC0090c) g()).a(this);
        }
        this.f0 = false;
        return super.a(layoutInflater, viewGroup, bundle);
    }

    @Override // c.r.f
    public void a(Bundle bundle, String str) {
        c(true);
        Bundle bundle2 = this.g;
        if (bundle2 == null) {
            return;
        }
        String string = bundle2.getString("STATE_SHATED_PREFS_NAME");
        int i = bundle2.getInt("STATE_RESOURCE_ID");
        if (string != null) {
            j jVar = this.X;
            jVar.f = string;
            jVar.f1370c = null;
        }
        if (str == null) {
            d(i);
        } else {
            a(i, str);
        }
        c.a.c cVarG = g();
        if (cVarG instanceof d) {
            ((d) cVarG).a(bundle, str);
        }
    }

    @Override // c.r.f, androidx.fragment.app.Fragment
    public void a(View view, Bundle bundle) {
        super.a(view, bundle);
        view.setBackgroundColor(c.h.e.a.a(j(), R.color.background_material_dark));
        if (this.g0) {
            a(new ColorDrawable(0));
            f.c cVar = this.W;
            cVar.f1354b = 0;
            f.this.Y.invalidateItemDecorations();
        }
    }

    @Override // c.r.f, c.r.j.a
    public void a(Preference preference) {
        c.k.d.c cVarA;
        if (g() instanceof b) {
            cVarA = ((b) g()).a(preference);
            if (cVarA != null) {
                cVarA.a(this, 0);
                r rVar = this.s;
                if (rVar != null) {
                    cVarA.a(rVar, "androidx.preference.PreferenceFragment.DIALOG");
                }
            }
        } else {
            cVarA = null;
        }
        if (cVarA == null) {
            super.a(preference);
        }
    }
}
