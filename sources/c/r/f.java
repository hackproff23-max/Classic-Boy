package c.r;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.preference.DialogPreference;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends Fragment implements j.c, j.a, j.b, DialogPreference.a {
    public j X;
    public RecyclerView Y;
    public boolean Z;
    public boolean a0;
    public Runnable c0;
    public final c W = new c();
    public int b0 = q.preference_list_fragment;
    public Handler d0 = new a();
    public final Runnable e0 = new b();

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            f fVar = f.this;
            PreferenceScreen preferenceScreen = fVar.X.i;
            if (preferenceScreen != null) {
                fVar.Y.setAdapter(new g(preferenceScreen));
                preferenceScreen.i();
            }
            fVar.F();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = f.this.Y;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    public class c extends RecyclerView.n {
        public Drawable a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1355c = true;

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if (a(view, recyclerView)) {
                rect.bottom = this.f1354b;
            }
        }

        public final boolean a(View view, RecyclerView recyclerView) {
            RecyclerView.d0 childViewHolder = recyclerView.getChildViewHolder(view);
            boolean z = false;
            if (!((childViewHolder instanceof l) && ((l) childViewHolder).v)) {
                return false;
            }
            boolean z2 = this.f1355c;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z2;
            }
            RecyclerView.d0 childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(iIndexOfChild + 1));
            if ((childViewHolder2 instanceof l) && ((l) childViewHolder2).u) {
                z = true;
            }
            return z;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void b(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if (this.a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (a(childAt, recyclerView)) {
                    int height = childAt.getHeight() + ((int) childAt.getY());
                    this.a.setBounds(0, height, width, this.f1354b + height);
                    this.a.draw(canvas);
                }
            }
        }
    }

    public interface d {
        boolean a(f fVar, Preference preference);
    }

    public interface e {
        boolean a(f fVar, Preference preference);
    }

    /* JADX INFO: renamed from: c.r.f$f, reason: collision with other inner class name */
    public interface InterfaceC0042f {
        boolean a(f fVar, PreferenceScreen preferenceScreen);
    }

    @Override // androidx.fragment.app.Fragment
    public void A() {
        this.F = true;
        j jVar = this.X;
        jVar.j = null;
        jVar.k = null;
    }

    public void F() {
    }

    @Override // androidx.fragment.app.Fragment
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = j().obtainStyledAttributes(null, t.PreferenceFragmentCompat, m.preferenceFragmentCompatStyle, 0);
        this.b0 = typedArrayObtainStyledAttributes.getResourceId(t.PreferenceFragmentCompat_android_layout, this.b0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(t.PreferenceFragmentCompat_android_divider);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(t.PreferenceFragmentCompat_android_dividerHeight, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(t.PreferenceFragmentCompat_allowDividerAfterLastItem, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(j());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.b0, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!j().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(p.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(q.preference_recyclerview, viewGroup2, false);
            j();
            recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
            recyclerView.setAccessibilityDelegateCompat(new k(recyclerView));
        }
        this.Y = recyclerView;
        recyclerView.addItemDecoration(this.W);
        a(drawable);
        if (dimensionPixelSize != -1) {
            c cVar = this.W;
            cVar.f1354b = dimensionPixelSize;
            f.this.Y.invalidateItemDecorations();
        }
        this.W.f1355c = z;
        if (this.Y.getParent() == null) {
            viewGroup2.addView(this.Y);
        }
        this.d0.post(this.e0);
        return viewInflate;
    }

    @Override // androidx.preference.DialogPreference.a
    public <T extends Preference> T a(CharSequence charSequence) {
        PreferenceScreen preferenceScreen;
        j jVar = this.X;
        if (jVar == null || (preferenceScreen = jVar.i) == null) {
            return null;
        }
        return (T) preferenceScreen.c(charSequence);
    }

    public void a(int i, String str) {
        j jVar = this.X;
        if (jVar == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        PreferenceScreen preferenceScreenA = jVar.a(j(), i, (PreferenceScreen) null);
        Preference preference = preferenceScreenA;
        if (str != null) {
            Preference preferenceC = preferenceScreenA.c((CharSequence) str);
            boolean z = preferenceC instanceof PreferenceScreen;
            preference = preferenceC;
            if (!z) {
                throw new IllegalArgumentException(d.a.a.a.a.a("Preference object with key ", str, " is not a PreferenceScreen"));
            }
        }
        b((PreferenceScreen) preference);
    }

    public void a(Drawable drawable) {
        c cVar = this.W;
        if (cVar == null) {
            throw null;
        }
        cVar.f1354b = drawable != null ? drawable.getIntrinsicHeight() : 0;
        cVar.a = drawable;
        f.this.Y.invalidateItemDecorations();
    }

    public abstract void a(Bundle bundle, String str);

    @Override // androidx.fragment.app.Fragment
    public void a(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen preferenceScreen;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen = this.X.i) != null) {
            preferenceScreen.a(bundle2);
        }
        if (this.Z) {
            PreferenceScreen preferenceScreen2 = this.X.i;
            if (preferenceScreen2 != null) {
                this.Y.setAdapter(new g(preferenceScreen2));
                preferenceScreen2.i();
            }
            F();
            Runnable runnable = this.c0;
            if (runnable != null) {
                runnable.run();
                this.c0 = null;
            }
        }
        this.a0 = true;
    }

    @Override // c.r.j.a
    public void a(Preference preference) {
        c.k.d.c dVar;
        if (!(g() instanceof d ? ((d) g()).a(this, preference) : false) && n().b("androidx.preference.PreferenceFragment.DIALOG") == null) {
            if (preference instanceof EditTextPreference) {
                String str = preference.n;
                dVar = new c.r.a();
                Bundle bundle = new Bundle(1);
                bundle.putString(TransferTable.COLUMN_KEY, str);
                dVar.f(bundle);
            } else if (preference instanceof ListPreference) {
                String str2 = preference.n;
                dVar = new c.r.c();
                Bundle bundle2 = new Bundle(1);
                bundle2.putString(TransferTable.COLUMN_KEY, str2);
                dVar.f(bundle2);
            } else {
                if (!(preference instanceof MultiSelectListPreference)) {
                    StringBuilder sbA = d.a.a.a.a.a("Cannot display dialog for an unknown Preference type: ");
                    sbA.append(preference.getClass().getSimpleName());
                    sbA.append(". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                    throw new IllegalArgumentException(sbA.toString());
                }
                String str3 = preference.n;
                dVar = new c.r.d();
                Bundle bundle3 = new Bundle(1);
                bundle3.putString(TransferTable.COLUMN_KEY, str3);
                dVar.f(bundle3);
            }
            dVar.a(this, 0);
            dVar.a(n(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    @Override // c.r.j.b
    public void a(PreferenceScreen preferenceScreen) {
        if (g() instanceof InterfaceC0042f) {
            ((InterfaceC0042f) g()).a(this, preferenceScreen);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        super.b(bundle);
        TypedValue typedValue = new TypedValue();
        g().getTheme().resolveAttribute(m.preferenceTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = s.PreferenceThemeOverlay;
        }
        g().getTheme().applyStyle(i, false);
        j jVar = new j(j());
        this.X = jVar;
        jVar.l = this;
        Bundle bundle2 = this.g;
        a(bundle, bundle2 != null ? bundle2.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    public void b(PreferenceScreen preferenceScreen) {
        boolean z;
        j jVar = this.X;
        PreferenceScreen preferenceScreen2 = jVar.i;
        if (preferenceScreen != preferenceScreen2) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.k();
            }
            jVar.i = preferenceScreen;
            z = true;
        } else {
            z = false;
        }
        if (!z || preferenceScreen == null) {
            return;
        }
        this.Z = true;
        if (!this.a0 || this.d0.hasMessages(1)) {
            return;
        }
        this.d0.obtainMessage(1).sendToTarget();
    }

    @Override // c.r.j.c
    public boolean b(Preference preference) {
        if (preference.p == null) {
            return false;
        }
        if (!(g() instanceof e ? ((e) g()).a(this, preference) : false)) {
            Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
            c.k.d.r rVarF = B().f();
            if (preference.q == null) {
                preference.q = new Bundle();
            }
            Bundle bundle = preference.q;
            Fragment fragmentA = rVarF.g().a(B().getClassLoader(), preference.p);
            fragmentA.f(bundle);
            fragmentA.a(this, 0);
            c.k.d.a aVar = new c.k.d.a(rVarF);
            aVar.a(((View) this.H.getParent()).getId(), fragmentA, (String) null);
            if (!aVar.h) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            aVar.g = true;
            aVar.i = null;
            aVar.a();
        }
        return true;
    }

    public void d(int i) {
        j jVar = this.X;
        if (jVar == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        b(jVar.a(j(), i, this.X.i));
    }

    @Override // androidx.fragment.app.Fragment
    public void d(Bundle bundle) {
        PreferenceScreen preferenceScreen = this.X.i;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.b(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void x() {
        this.d0.removeCallbacks(this.e0);
        this.d0.removeMessages(1);
        if (this.Z) {
            this.Y.setAdapter(null);
            PreferenceScreen preferenceScreen = this.X.i;
            if (preferenceScreen != null) {
                preferenceScreen.k();
            }
        }
        this.Y = null;
        this.F = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void z() {
        this.F = true;
        j jVar = this.X;
        jVar.j = this;
        jVar.k = this;
    }
}
