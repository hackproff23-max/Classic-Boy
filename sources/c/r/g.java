package c.r;

import android.R;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: loaded from: classes.dex */
public class g extends RecyclerView.g<l> implements Preference.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PreferenceGroup f1357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Preference> f1358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<Preference> f1359e;
    public List<b> f;
    public Runnable h = new a();
    public Handler g = new Handler();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.b();
        }
    }

    public static class b {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f1362c;

        public b(Preference preference) {
            this.f1362c = preference.getClass().getName();
            this.a = preference.H;
            this.f1361b = preference.I;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.f1361b == bVar.f1361b && TextUtils.equals(this.f1362c, bVar.f1362c);
        }

        public int hashCode() {
            return this.f1362c.hashCode() + ((((527 + this.a) * 31) + this.f1361b) * 31);
        }
    }

    public g(PreferenceGroup preferenceGroup) {
        this.f1357c = preferenceGroup;
        this.f1357c.J = this;
        this.f1358d = new ArrayList();
        this.f1359e = new ArrayList();
        this.f = new ArrayList();
        PreferenceGroup preferenceGroup2 = this.f1357c;
        a(preferenceGroup2 instanceof PreferenceScreen ? ((PreferenceScreen) preferenceGroup2).Z : true);
        b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int a() {
        return this.f1359e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long a(int i) {
        if (this.f358b) {
            return c(i).a();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public RecyclerView.d0 a(ViewGroup viewGroup, int i) {
        b bVar = this.f.get(i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, t.BackgroundStyle);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(t.BackgroundStyle_android_selectableItemBackground);
        if (drawable == null) {
            drawable = c.b.l.a.a.c(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(bVar.a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            c.h.l.p.a(viewInflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i2 = bVar.f1361b;
            if (i2 != 0) {
                layoutInflaterFrom.inflate(i2, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new l(viewInflate);
    }

    public final List<Preference> a(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iQ = preferenceGroup.q();
        int i = 0;
        for (int i2 = 0; i2 < iQ; i2++) {
            Preference preferenceD = preferenceGroup.d(i2);
            if (preferenceD.z) {
                if (!b(preferenceGroup) || i < preferenceGroup.W) {
                    arrayList.add(preferenceD);
                } else {
                    arrayList2.add(preferenceD);
                }
                if (preferenceD instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceD;
                    if (!preferenceGroup2.r()) {
                        continue;
                    } else {
                        if (b(preferenceGroup) && b(preferenceGroup2)) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : a(preferenceGroup2)) {
                            if (!b(preferenceGroup) || i < preferenceGroup.W) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i++;
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        if (b(preferenceGroup) && i > preferenceGroup.W) {
            c.r.b bVar = new c.r.b(preferenceGroup.f308b, arrayList2, preferenceGroup.f310d);
            bVar.g = new h(this, preferenceGroup);
            arrayList.add(bVar);
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void a(RecyclerView.d0 d0Var, int i) {
        c(i).a((l) d0Var);
    }

    public final void a(List<Preference> list, PreferenceGroup preferenceGroup) {
        preferenceGroup.t();
        int iQ = preferenceGroup.q();
        for (int i = 0; i < iQ; i++) {
            Preference preferenceD = preferenceGroup.d(i);
            list.add(preferenceD);
            b bVar = new b(preferenceD);
            if (!this.f.contains(bVar)) {
                this.f.add(bVar);
            }
            if (preferenceD instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceD;
                if (preferenceGroup2.r()) {
                    a(list, preferenceGroup2);
                }
            }
            preferenceD.J = this;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int b(int i) {
        b bVar = new b(c(i));
        int iIndexOf = this.f.indexOf(bVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = this.f.size();
        this.f.add(bVar);
        return size;
    }

    public void b() {
        Iterator<Preference> it = this.f1358d.iterator();
        while (it.hasNext()) {
            it.next().J = null;
        }
        ArrayList arrayList = new ArrayList(this.f1358d.size());
        this.f1358d = arrayList;
        a(arrayList, this.f1357c);
        this.f1359e = a(this.f1357c);
        j jVar = this.f1357c.f309c;
        this.a.b();
        Iterator<Preference> it2 = this.f1358d.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                throw null;
            }
        }
    }

    public final boolean b(PreferenceGroup preferenceGroup) {
        return preferenceGroup.W != Integer.MAX_VALUE;
    }

    public Preference c(int i) {
        if (i < 0 || i >= a()) {
            return null;
        }
        return this.f1359e.get(i);
    }
}
