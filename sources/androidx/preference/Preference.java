package androidx.preference;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import c.r.j;
import c.r.l;
import c.r.m;
import c.r.p;
import c.r.q;
import c.r.r;
import c.r.t;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public c J;
    public List<Preference> K;
    public PreferenceGroup L;
    public boolean M;
    public f N;
    public g O;
    public final View.OnClickListener P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f311e;
    public d f;
    public e g;
    public int h;
    public int i;
    public CharSequence j;
    public CharSequence k;
    public int l;
    public Drawable m;
    public String n;
    public Intent o;
    public String p;
    public Bundle q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public String v;
    public Object w;
    public boolean x;
    public boolean y;
    public boolean z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.a(view);
        }
    }

    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        public static class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public b[] newArray(int i) {
                return new b[i];
            }
        }

        public b(Parcel parcel) {
            super(parcel);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public interface c {
    }

    public interface d {
        boolean a(Preference preference, Object obj);
    }

    public interface e {
        boolean b(Preference preference);
    }

    public static class f implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Preference f313b;

        public f(Preference preference) {
            this.f313b = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            CharSequence charSequenceD = this.f313b.d();
            if (!this.f313b.F || TextUtils.isEmpty(charSequenceD)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceD);
            contextMenu.add(0, 0, 0, r.copy).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ClipboardManager clipboardManager = (ClipboardManager) this.f313b.f308b.getSystemService("clipboard");
            CharSequence charSequenceD = this.f313b.d();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceD));
            Context context = this.f313b.f308b;
            Toast.makeText(context, context.getString(r.preference_copied, charSequenceD), 0).show();
            return true;
        }
    }

    public interface g<T extends Preference> {
        CharSequence a(T t);
    }

    public Preference(Context context) {
        this(context, null);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.a.a.a.a.a(context, m.preferenceStyle, R.attr.preferenceStyle));
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0132  */
    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        boolean zHasValue;
        int i3;
        this.h = Integer.MAX_VALUE;
        this.i = 0;
        this.r = true;
        this.s = true;
        this.u = true;
        this.x = true;
        this.y = true;
        this.z = true;
        this.A = true;
        this.B = true;
        this.D = true;
        this.G = true;
        this.H = q.preference;
        this.P = new a();
        this.f308b = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.Preference, i, i2);
        this.l = b.a.a.a.a.a(typedArrayObtainStyledAttributes, t.Preference_icon, t.Preference_android_icon, 0);
        int i4 = t.Preference_key;
        int i5 = t.Preference_android_key;
        String string = typedArrayObtainStyledAttributes.getString(i4);
        this.n = string == null ? typedArrayObtainStyledAttributes.getString(i5) : string;
        int i6 = t.Preference_title;
        int i7 = t.Preference_android_title;
        CharSequence text = typedArrayObtainStyledAttributes.getText(i6);
        this.j = text == null ? typedArrayObtainStyledAttributes.getText(i7) : text;
        int i8 = t.Preference_summary;
        int i9 = t.Preference_android_summary;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(i8);
        this.k = text2 == null ? typedArrayObtainStyledAttributes.getText(i9) : text2;
        this.h = typedArrayObtainStyledAttributes.getInt(t.Preference_order, typedArrayObtainStyledAttributes.getInt(t.Preference_android_order, Integer.MAX_VALUE));
        int i10 = t.Preference_fragment;
        int i11 = t.Preference_android_fragment;
        String string2 = typedArrayObtainStyledAttributes.getString(i10);
        this.p = string2 == null ? typedArrayObtainStyledAttributes.getString(i11) : string2;
        this.H = typedArrayObtainStyledAttributes.getResourceId(t.Preference_layout, typedArrayObtainStyledAttributes.getResourceId(t.Preference_android_layout, q.preference));
        this.I = typedArrayObtainStyledAttributes.getResourceId(t.Preference_widgetLayout, typedArrayObtainStyledAttributes.getResourceId(t.Preference_android_widgetLayout, 0));
        this.r = typedArrayObtainStyledAttributes.getBoolean(t.Preference_enabled, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_enabled, true));
        this.s = typedArrayObtainStyledAttributes.getBoolean(t.Preference_selectable, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_selectable, true));
        this.u = typedArrayObtainStyledAttributes.getBoolean(t.Preference_persistent, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_persistent, true));
        int i12 = t.Preference_dependency;
        int i13 = t.Preference_android_dependency;
        String string3 = typedArrayObtainStyledAttributes.getString(i12);
        this.v = string3 == null ? typedArrayObtainStyledAttributes.getString(i13) : string3;
        int i14 = t.Preference_allowDividerAbove;
        this.A = typedArrayObtainStyledAttributes.getBoolean(i14, typedArrayObtainStyledAttributes.getBoolean(i14, this.s));
        int i15 = t.Preference_allowDividerBelow;
        this.B = typedArrayObtainStyledAttributes.getBoolean(i15, typedArrayObtainStyledAttributes.getBoolean(i15, this.s));
        if (!typedArrayObtainStyledAttributes.hasValue(t.Preference_defaultValue)) {
            i3 = typedArrayObtainStyledAttributes.hasValue(t.Preference_android_defaultValue) ? t.Preference_android_defaultValue : i3;
            this.G = typedArrayObtainStyledAttributes.getBoolean(t.Preference_shouldDisableView, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_shouldDisableView, true));
            zHasValue = typedArrayObtainStyledAttributes.hasValue(t.Preference_singleLineTitle);
            this.C = zHasValue;
            if (zHasValue) {
                this.D = typedArrayObtainStyledAttributes.getBoolean(t.Preference_singleLineTitle, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_singleLineTitle, true));
            }
            this.E = typedArrayObtainStyledAttributes.getBoolean(t.Preference_iconSpaceReserved, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_iconSpaceReserved, false));
            int i16 = t.Preference_isPreferenceVisible;
            this.z = typedArrayObtainStyledAttributes.getBoolean(i16, typedArrayObtainStyledAttributes.getBoolean(i16, true));
            int i17 = t.Preference_enableCopying;
            this.F = typedArrayObtainStyledAttributes.getBoolean(i17, typedArrayObtainStyledAttributes.getBoolean(i17, false));
            typedArrayObtainStyledAttributes.recycle();
        }
        i3 = t.Preference_defaultValue;
        this.w = a(typedArrayObtainStyledAttributes, i3);
        this.G = typedArrayObtainStyledAttributes.getBoolean(t.Preference_shouldDisableView, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_shouldDisableView, true));
        zHasValue = typedArrayObtainStyledAttributes.hasValue(t.Preference_singleLineTitle);
        this.C = zHasValue;
        if (zHasValue) {
            this.D = typedArrayObtainStyledAttributes.getBoolean(t.Preference_singleLineTitle, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_singleLineTitle, true));
        }
        this.E = typedArrayObtainStyledAttributes.getBoolean(t.Preference_iconSpaceReserved, typedArrayObtainStyledAttributes.getBoolean(t.Preference_android_iconSpaceReserved, false));
        int i18 = t.Preference_isPreferenceVisible;
        this.z = typedArrayObtainStyledAttributes.getBoolean(i18, typedArrayObtainStyledAttributes.getBoolean(i18, true));
        int i19 = t.Preference_enableCopying;
        this.F = typedArrayObtainStyledAttributes.getBoolean(i19, typedArrayObtainStyledAttributes.getBoolean(i19, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public int a(int i) {
        if (!o()) {
            return i;
        }
        b();
        return this.f309c.c().getInt(this.n, i);
    }

    public long a() {
        return this.f310d;
    }

    public Object a(TypedArray typedArray, int i) {
        return null;
    }

    public String a(String str) {
        if (!o()) {
            return str;
        }
        b();
        return this.f309c.c().getString(this.n, str);
    }

    public Set<String> a(Set<String> set) {
        if (!o()) {
            return set;
        }
        b();
        return this.f309c.c().getStringSet(this.n, set);
    }

    public void a(Drawable drawable) {
        if (this.m != drawable) {
            this.m = drawable;
            this.l = 0;
            g();
        }
    }

    public void a(Bundle bundle) {
        Parcelable parcelable;
        if (!e() || (parcelable = bundle.getParcelable(this.n)) == null) {
            return;
        }
        this.M = false;
        a(parcelable);
        if (!this.M) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void a(Parcelable parcelable) {
        this.M = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public void a(View view) {
        Intent intent;
        j.c cVar;
        if (f() && this.s) {
            j();
            e eVar = this.g;
            if (eVar == null || !eVar.b(this)) {
                j jVar = this.f309c;
                if ((jVar == null || (cVar = jVar.j) == null || !cVar.b(this)) && (intent = this.o) != null) {
                    this.f308b.startActivity(intent);
                }
            }
        }
    }

    public final void a(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                a(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    @Deprecated
    public void a(c.h.l.z.b bVar) {
    }

    public void a(j jVar) {
        Object obj;
        this.f309c = jVar;
        if (!this.f311e) {
            this.f310d = jVar.b();
        }
        b();
        if (o() && c().contains(this.n)) {
            obj = null;
        } else {
            obj = this.w;
            if (obj == null) {
                return;
            }
        }
        b(obj);
    }

    public void a(l lVar) {
        Integer numValueOf;
        View view = lVar.a;
        view.setOnClickListener(this.P);
        view.setId(this.i);
        TextView textView = (TextView) lVar.c(R.id.summary);
        if (textView != null) {
            CharSequence charSequenceD = d();
            if (TextUtils.isEmpty(charSequenceD)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceD);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) lVar.c(R.id.title);
        if (textView2 != null) {
            CharSequence charSequence = this.j;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.C) {
                    textView2.setSingleLine(this.D);
                }
                if (!this.s && f() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) lVar.c(R.id.icon);
        if (imageView != null) {
            if (this.l != 0 || this.m != null) {
                if (this.m == null) {
                    this.m = c.b.l.a.a.c(this.f308b, this.l);
                }
                Drawable drawable = this.m;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.m != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.E ? 4 : 8);
            }
        }
        View viewC = lVar.c(p.icon_frame);
        if (viewC == null) {
            viewC = lVar.c(R.id.icon_frame);
        }
        if (viewC != null) {
            if (this.m != null) {
                viewC.setVisibility(0);
            } else {
                viewC.setVisibility(this.E ? 4 : 8);
            }
        }
        a(view, this.G ? f() : true);
        boolean z = this.s;
        view.setFocusable(z);
        view.setClickable(z);
        lVar.u = this.A;
        lVar.v = this.B;
        boolean z2 = this.F;
        if (z2 && this.N == null) {
            this.N = new f(this);
        }
        view.setOnCreateContextMenuListener(z2 ? this.N : null);
        view.setLongClickable(z2);
        if (!z2 || z) {
            return;
        }
        c.h.l.p.a(view, (Drawable) null);
    }

    public void a(CharSequence charSequence) {
        if (this.O != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.k, charSequence)) {
            return;
        }
        this.k = charSequence;
        g();
    }

    public boolean a(Object obj) {
        d dVar = this.f;
        return dVar == null || dVar.a(this, obj);
    }

    public void b() {
        if (this.f309c != null) {
        }
    }

    public void b(Bundle bundle) {
        if (e()) {
            this.M = false;
            Parcelable parcelableL = l();
            if (!this.M) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableL != null) {
                bundle.putParcelable(this.n, parcelableL);
            }
        }
    }

    public void b(CharSequence charSequence) {
        if ((charSequence != null || this.j == null) && (charSequence == null || charSequence.equals(this.j))) {
            return;
        }
        this.j = charSequence;
        g();
    }

    public void b(Object obj) {
    }

    public boolean b(int i) {
        if (!o()) {
            return false;
        }
        if (i == a(i ^ (-1))) {
            return true;
        }
        b();
        SharedPreferences.Editor editorA = this.f309c.a();
        editorA.putInt(this.n, i);
        if (!this.f309c.f1372e) {
            editorA.apply();
        }
        return true;
    }

    public boolean b(String str) {
        if (!o()) {
            return false;
        }
        if (TextUtils.equals(str, a((String) null))) {
            return true;
        }
        b();
        SharedPreferences.Editor editorA = this.f309c.a();
        editorA.putString(this.n, str);
        if (!this.f309c.f1372e) {
            editorA.apply();
        }
        return true;
    }

    public boolean b(boolean z) {
        if (!o()) {
            return z;
        }
        b();
        return this.f309c.c().getBoolean(this.n, z);
    }

    public SharedPreferences c() {
        if (this.f309c == null) {
            return null;
        }
        b();
        return this.f309c.c();
    }

    public void c(int i) {
        a(c.b.l.a.a.c(this.f308b, i));
        this.l = i;
    }

    public void c(String str) {
        this.n = str;
        if (!this.t || e()) {
            return;
        }
        if (TextUtils.isEmpty(this.n)) {
            throw new IllegalStateException("Preference does not have a key assigned.");
        }
        this.t = true;
    }

    public void c(boolean z) {
        List<Preference> list = this.K;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Preference preference = list.get(i);
            if (preference.x == z) {
                preference.x = !z;
                preference.c(preference.n());
                preference.g();
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i = this.h;
        int i2 = preference2.h;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.j;
        CharSequence charSequence2 = preference2.j;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference2.j.toString());
    }

    public CharSequence d() {
        g gVar = this.O;
        return gVar != null ? gVar.a(this) : this.k;
    }

    public boolean d(boolean z) {
        if (!o()) {
            return false;
        }
        if (z == b(!z)) {
            return true;
        }
        b();
        SharedPreferences.Editor editorA = this.f309c.a();
        editorA.putBoolean(this.n, z);
        if (!this.f309c.f1372e) {
            editorA.apply();
        }
        return true;
    }

    public void e(boolean z) {
        if (this.r != z) {
            this.r = z;
            c(n());
            g();
        }
    }

    public boolean e() {
        return !TextUtils.isEmpty(this.n);
    }

    public void f(boolean z) {
        if (this.s != z) {
            this.s = z;
            g();
        }
    }

    public boolean f() {
        return this.r && this.x && this.y;
    }

    public void g() {
        c cVar = this.J;
        if (cVar != null) {
            c.r.g gVar = (c.r.g) cVar;
            int iIndexOf = gVar.f1359e.indexOf(this);
            if (iIndexOf != -1) {
                gVar.a.a(iIndexOf, 1, this);
            }
        }
    }

    public void h() {
        c cVar = this.J;
        if (cVar != null) {
            c.r.g gVar = (c.r.g) cVar;
            gVar.g.removeCallbacks(gVar.h);
            gVar.g.post(gVar.h);
        }
    }

    public void i() {
        m();
    }

    public void j() {
    }

    public void k() {
        p();
    }

    public Parcelable l() {
        this.M = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public final void m() {
        PreferenceScreen preferenceScreen;
        if (TextUtils.isEmpty(this.v)) {
            return;
        }
        String str = this.v;
        j jVar = this.f309c;
        Preference preferenceC = null;
        if (jVar != null && (preferenceScreen = jVar.i) != null) {
            preferenceC = preferenceScreen.c((CharSequence) str);
        }
        if (preferenceC == null) {
            StringBuilder sbA = d.a.a.a.a.a("Dependency \"");
            sbA.append(this.v);
            sbA.append("\" not found for preference \"");
            sbA.append(this.n);
            sbA.append("\" (title: \"");
            sbA.append((Object) this.j);
            sbA.append("\"");
            throw new IllegalStateException(sbA.toString());
        }
        if (preferenceC.K == null) {
            preferenceC.K = new ArrayList();
        }
        preferenceC.K.add(this);
        boolean zN = preferenceC.n();
        if (this.x == zN) {
            this.x = !zN;
            c(n());
            g();
        }
    }

    public boolean n() {
        return !f();
    }

    public boolean o() {
        return this.f309c != null && this.u && e();
    }

    public final void p() {
        List<Preference> list;
        PreferenceScreen preferenceScreen;
        String str = this.v;
        if (str != null) {
            j jVar = this.f309c;
            Preference preferenceC = null;
            if (jVar != null && (preferenceScreen = jVar.i) != null) {
                preferenceC = preferenceScreen.c((CharSequence) str);
            }
            if (preferenceC == null || (list = preferenceC.K) == null) {
                return;
            }
            list.remove(this);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.j;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence charSequenceD = d();
        if (!TextUtils.isEmpty(charSequenceD)) {
            sb.append(charSequenceD);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }
}
