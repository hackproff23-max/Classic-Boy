package com.portableandroid.classicboy.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController;
import androidx.preference.DialogPreference;
import c.b.k.i;
import c.k.d.e;
import c.r.j;
import com.portableandroid.classicboy.AppClassicboy;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.b0;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.g;
import d.c.a.v0.h;
import d.c.a.v0.h1;
import d.c.a.v0.i1;
import d.c.a.v0.j1;
import d.c.a.v0.n;
import d.c.a.v0.p;
import d.c.a.v0.q1;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PathPreference extends DialogPreference implements d.c.a.k0.b.a, DialogInterface.OnClickListener, AdapterView.OnItemLongClickListener {
    public final boolean W;
    public int X;
    public boolean Y;
    public final List<CharSequence> Z;
    public final List<String> a0;
    public String b0;
    public String c0;
    public String d0;
    public Context e0;
    public UserPrefs f0;
    public Dialog g0;
    public e h0;
    public boolean i0;
    public boolean j0;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == -3) {
                String str = PathPreference.this.d0;
                g.b();
                PathPreference pathPreference = PathPreference.this;
                pathPreference.d(pathPreference.f(pathPreference.d0));
                PathPreference.this.Y = true;
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ File f1828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f1829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f1830d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f1831e;
        public final /* synthetic */ String[] f;

        public class a implements i1 {
            public a() {
            }

            @Override // d.c.a.v0.i1
            public /* synthetic */ void a(int i) {
                h1.a(this, i);
            }

            @Override // d.c.a.v0.i1
            public void a(Integer num, int i) {
                if (i == -1) {
                    d.c.a.o0.c cVarS = d.c.a.o0.c.s();
                    PathPreference.this.f0.x0.edit().putBoolean("removeAssKey", num.intValue() == 1).apply();
                    p pVar = new p(1, b.this.f1828b, null);
                    if (num.intValue() == 1) {
                        pVar.a(PathPreference.this.f0, cVarS.k);
                    }
                    if (!pVar.a()) {
                        PathPreference pathPreference = PathPreference.this;
                        a0.a(pathPreference.h0, pathPreference.e0.getString(R.string.toast_operationFailed));
                        return;
                    }
                    b bVar = b.this;
                    PathPreference.this.b0 = bVar.f1828b.getParent();
                    PathPreference pathPreference2 = PathPreference.this;
                    pathPreference2.d(pathPreference2.b0);
                    b bVar2 = b.this;
                    PathPreference pathPreference3 = PathPreference.this;
                    pathPreference3.Y = true;
                    if (bVar2.f1830d) {
                        UserPrefs userPrefs = pathPreference3.f0;
                        Context context = pathPreference3.e0;
                        userPrefs.d("");
                    } else if (bVar2.f1831e) {
                        UserPrefs userPrefs2 = pathPreference3.f0;
                        Context context2 = pathPreference3.e0;
                        userPrefs2.e(pathPreference3.b0);
                    }
                    Dialog dialog = PathPreference.this.g0;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.portableandroid.classicboy.preference.PathPreference$b$b, reason: collision with other inner class name */
        public class C0063b implements b1 {
            public C0063b() {
            }

            @Override // d.c.a.v0.b1
            public void a(int i) {
                if (i == -1) {
                    if (!new p(1, b.this.f1828b, null).a()) {
                        PathPreference pathPreference = PathPreference.this;
                        a0.a(pathPreference.h0, pathPreference.e0.getString(R.string.toast_operationFailed));
                        return;
                    }
                    b bVar = b.this;
                    PathPreference.this.b0 = bVar.f1828b.getParent();
                    PathPreference pathPreference2 = PathPreference.this;
                    pathPreference2.d(pathPreference2.b0);
                    b bVar2 = b.this;
                    PathPreference pathPreference3 = PathPreference.this;
                    pathPreference3.Y = true;
                    if (bVar2.f1830d) {
                        UserPrefs userPrefs = pathPreference3.f0;
                        Context context = pathPreference3.e0;
                        userPrefs.d("");
                    } else if (bVar2.f1831e) {
                        UserPrefs userPrefs2 = pathPreference3.f0;
                        Context context2 = pathPreference3.e0;
                        userPrefs2.e(pathPreference3.b0);
                    }
                    Dialog dialog = PathPreference.this.g0;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }
            }
        }

        public class c implements j1 {
            public c() {
            }

            @Override // d.c.a.v0.j1
            public void a(CharSequence charSequence, int i) {
                if (i == -1) {
                    d.c.a.o0.c cVarS = d.c.a.o0.c.s();
                    if (TextUtils.isEmpty(charSequence)) {
                        return;
                    }
                    String string = charSequence.toString();
                    if (string.equals(b.this.f1828b.getName())) {
                        return;
                    }
                    File file = new File(b.this.f1828b.getParent(), string);
                    p pVar = new p(2, b.this.f1828b, file);
                    b bVar = b.this;
                    if (bVar.f1829c) {
                        pVar.a(PathPreference.this.f0, cVarS.k);
                    }
                    if (!pVar.a()) {
                        PathPreference pathPreference = PathPreference.this;
                        a0.a(pathPreference.h0, pathPreference.e0.getString(R.string.toast_operationFailed));
                        return;
                    }
                    b bVar2 = b.this;
                    PathPreference.this.b0 = bVar2.f1828b.getParent();
                    PathPreference pathPreference2 = PathPreference.this;
                    pathPreference2.d(pathPreference2.b0);
                    b bVar3 = b.this;
                    PathPreference pathPreference3 = PathPreference.this;
                    pathPreference3.Y = true;
                    if (bVar3.f1830d) {
                        UserPrefs userPrefs = pathPreference3.f0;
                        Context context = pathPreference3.e0;
                        userPrefs.d(file.getAbsolutePath());
                    } else if (bVar3.f1831e) {
                        UserPrefs userPrefs2 = pathPreference3.f0;
                        Context context2 = pathPreference3.e0;
                        userPrefs2.e(file.getAbsolutePath());
                    }
                    Dialog dialog = PathPreference.this.g0;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }
            }
        }

        public class d implements j1 {
            public d() {
            }

            @Override // d.c.a.v0.j1
            public void a(CharSequence charSequence, int i) {
                PathPreference pathPreference;
                e eVar;
                if (i != -1 || TextUtils.isEmpty(charSequence)) {
                    return;
                }
                File file = new File(b.this.f1828b, charSequence.toString());
                if (file.exists()) {
                    pathPreference = PathPreference.this;
                    eVar = pathPreference.h0;
                } else {
                    if (file.mkdirs()) {
                        PathPreference.this.b0 = file.getAbsolutePath();
                        PathPreference pathPreference2 = PathPreference.this;
                        pathPreference2.d(pathPreference2.b0);
                        PathPreference pathPreference3 = PathPreference.this;
                        pathPreference3.Y = true;
                        Dialog dialog = pathPreference3.g0;
                        if (dialog != null) {
                            dialog.dismiss();
                            return;
                        }
                        return;
                    }
                    pathPreference = PathPreference.this;
                    eVar = pathPreference.h0;
                }
                a0.a(eVar, pathPreference.e0.getString(R.string.toast_operationFailed));
            }
        }

        public b(File file, boolean z, boolean z2, boolean z3, String[] strArr) {
            this.f1828b = file;
            this.f1829c = z;
            this.f1830d = z2;
            this.f1831e = z3;
            this.f = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            e eVar;
            String str;
            CharSequence charSequence;
            String name;
            int i2;
            boolean z;
            j1 dVar;
            if (i == 0) {
                CharSequence text = PathPreference.this.e0.getText(R.string.confirm_title);
                String string = PathPreference.this.e0.getString(R.string.fileOperator_confirmRemoveFile, this.f1828b.getName());
                if (this.f1829c) {
                    o.a(PathPreference.this.h0, text, string, PathPreference.this.f0.a("removeAssKey", false), new a());
                    return;
                } else {
                    o.a(PathPreference.this.h0, text, string, new C0063b());
                    return;
                }
            }
            if (i == 1) {
                name = this.f1828b.getName();
                i2 = 1;
                eVar = PathPreference.this.h0;
                str = this.f[1];
                charSequence = null;
                z = true;
                dVar = new c();
            } else {
                if (i != 2) {
                    return;
                }
                eVar = PathPreference.this.h0;
                str = this.f[2];
                charSequence = null;
                name = null;
                i2 = 1;
                z = false;
                dVar = new d();
            }
            o.a(eVar, str, charSequence, name, i2, z, dVar);
        }
    }

    public class c implements b1 {
        public final /* synthetic */ n a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ DialogInterface f1832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ File f1833c;

        public class a implements n.d {
            public a() {
            }

            @Override // d.c.a.v0.n.d
            public void a(String str, boolean z) {
                if (z) {
                    Log.i(EmuFunctionJni.LOG_TAG, "Extractor success!");
                    PathPreference pathPreference = PathPreference.this;
                    pathPreference.b0 = str;
                    pathPreference.d(str);
                    PathPreference pathPreference2 = PathPreference.this;
                    pathPreference2.Y = false;
                    pathPreference2.j();
                    return;
                }
                Log.i(EmuFunctionJni.LOG_TAG, "[JAVA]Extractor 1 file =" + str);
                PathPreference pathPreference3 = PathPreference.this;
                pathPreference3.b0 = str;
                pathPreference3.e(str);
                c cVar = c.this;
                PathPreference.this.onClick(cVar.f1832b, -1);
            }
        }

        public c(n nVar, DialogInterface dialogInterface, File file) {
            this.a = nVar;
            this.f1832b = dialogInterface;
            this.f1833c = file;
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            PathPreference pathPreference;
            if (i != -1) {
                PathPreference.this.b0 = this.f1833c.getAbsolutePath();
                pathPreference = PathPreference.this;
            } else {
                if (this.a.d()) {
                    this.a.a(new a());
                    return;
                }
                PathPreference pathPreference2 = PathPreference.this;
                a0.a(pathPreference2.h0, pathPreference2.e0.getString(R.string.toast_extractorMemoryFail));
                PathPreference.this.b0 = this.f1833c.getAbsolutePath();
                pathPreference = PathPreference.this;
            }
            pathPreference.e(pathPreference.b0);
            PathPreference.this.onClick(this.f1832b, -1);
        }
    }

    public interface d {
        void a(String str, String str2, boolean z);
    }

    public PathPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.X = 2;
        this.Y = false;
        this.Z = new ArrayList();
        this.a0 = new ArrayList();
        g.a();
        this.W = TextUtils.isEmpty(d());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b0.PathPreference);
        this.X = typedArrayObtainStyledAttributes.getInteger(1, 2);
        typedArrayObtainStyledAttributes.recycle();
        this.e0 = context;
        this.f = null;
    }

    @Override // androidx.preference.Preference
    public Object a(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // d.c.a.k0.b.a
    public void a(Dialog dialog, e eVar) {
        g.a();
        this.g0 = dialog;
        this.h0 = eVar;
        this.j0 = false;
        if (dialog instanceof i) {
            i iVar = (i) dialog;
            iVar.f459d.g.setOnItemLongClickListener(this);
            if (this.X == 3) {
                d.c.a.o0.c cVarS = d.c.a.o0.c.s();
                Drawable drawableA = cVarS.a(eVar, this.f0.x1, cVarS.k);
                if (drawableA != null) {
                    iVar.f459d.a(drawableA);
                }
            }
        }
    }

    @Override // d.c.a.k0.b.a
    public void a(Context context, i.a aVar) {
        g.a();
        if (AppData.D) {
            ArrayAdapter<String> arrayAdapterA = o.a(this.f308b, this.a0, this.Z);
            AlertController.b bVar = aVar.a;
            bVar.t = arrayAdapterA;
            bVar.u = this;
        } else {
            List<CharSequence> list = this.Z;
            CharSequence[] charSequenceArr = (CharSequence[]) list.toArray(new CharSequence[list.size()]);
            AlertController.b bVar2 = aVar.a;
            bVar2.s = charSequenceArr;
            bVar2.u = this;
        }
        if (this.X == 1) {
            aVar.b(null, null);
        }
        String string = context.getString(R.string.pathPreference_reset);
        a aVar2 = new a();
        AlertController.b bVar3 = aVar.a;
        bVar3.m = string;
        bVar3.n = aVar2;
    }

    public void a(Context context, UserPrefs userPrefs) {
        g.a();
        if (context == null) {
            context = AppClassicboy.f1693b;
        }
        this.e0 = context;
        this.f0 = userPrefs;
    }

    @Override // androidx.preference.Preference
    public void a(Parcelable parcelable) {
        g.a();
        if (parcelable == null || !parcelable.getClass().equals(d.c.a.r0.b.class)) {
            super.a(parcelable);
            return;
        }
        d.c.a.r0.b bVar = (d.c.a.r0.b) parcelable;
        super.a(bVar.getSuperState());
        d(bVar.f2595b);
    }

    @Override // d.c.a.k0.b.a
    public void a(View view, e eVar) {
        g.a();
    }

    @Override // d.c.a.k0.b.a
    public void a(boolean z) {
        g.b();
        if (z && a((Object) this.b0)) {
            e(this.b0);
            c.a.c cVar = this.h0;
            if (cVar instanceof d) {
                ((d) cVar).a(this.n, this.c0, z);
                return;
            }
            return;
        }
        if (this.Y) {
            this.Y = false;
            j();
            return;
        }
        d(this.c0);
        c.a.c cVar2 = this.h0;
        if (cVar2 instanceof d) {
            boolean z2 = this.j0;
            d dVar = (d) cVar2;
            if (z2) {
                dVar.a(this.n, this.c0, z2);
            } else {
                dVar.a(this.n, null, false);
            }
        }
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        g.a();
        e(c().contains(this.n) ? a(this.c0) : (String) obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        if (r9 != 3) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.String r9) {
        /*
            r8 = this;
            d.c.a.v0.g.b()
            r8.b0 = r9
            if (r9 != 0) goto L8
            return
        L8:
            java.io.File r0 = new java.io.File
            r0.<init>(r9)
            boolean r9 = r0.isFile()
            if (r9 == 0) goto L17
            java.io.File r0 = r0.getParentFile()
        L17:
            r1 = r0
            int r9 = r8.X
            r0 = 3
            r2 = 1
            if (r9 == 0) goto L2d
            if (r9 == r2) goto L26
            r3 = 2
            if (r9 == r3) goto L2d
            if (r9 == r0) goto L2d
            goto L40
        L26:
            java.lang.String r9 = r1.getPath()
        L2a:
            r8.Q = r9
            goto L40
        L2d:
            android.content.Context r9 = r8.f308b
            r3 = 2131821697(0x7f110481, float:1.9276145E38)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r4 = 0
            java.lang.String r5 = r1.getPath()
            r2[r4] = r5
            java.lang.String r9 = r9.getString(r3, r2)
            goto L2a
        L40:
            r9 = 0
            int r2 = r8.X
            if (r2 != r0) goto L54
            com.portableandroid.classicboy.settings.UserPrefs r0 = r8.f0
            if (r0 == 0) goto L54
            boolean r0 = r0.x()
            if (r0 == 0) goto L54
            d.c.a.v0.u r9 = new d.c.a.v0.u
            r9.<init>()
        L54:
            r7 = r9
            r2 = 1
            r3 = 1
            r4 = 1
            java.util.List<java.lang.CharSequence> r5 = r8.Z
            java.util.List<java.lang.String> r6 = r8.a0
            c.h.e.b.a.a(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.portableandroid.classicboy.preference.PathPreference.d(java.lang.String):void");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    public void e(String str) {
        String name;
        String parent;
        g.a();
        this.c0 = f(str);
        File file = new File(this.c0);
        if (o()) {
            if (this.X != 3 || file.isDirectory()) {
                parent = this.c0;
            } else {
                this.f0.d(this.c0);
                parent = file.getParent();
            }
            b(parent);
        }
        if (this.W) {
            int i = this.X;
            if (i == 3) {
                if (file.isFile()) {
                    name = file.getParent();
                } else {
                    name = this.c0;
                }
            } else if (i == 1) {
                name = new File(this.c0).getName();
            } else {
                name = this.c0;
            }
            a((CharSequence) name);
        }
        d(this.c0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r7.exists() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        return r0.d(r6.e0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        if (r6.X == 3) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String f(java.lang.String r7) {
        /*
            r6 = this;
            d.c.a.o0.c r0 = d.c.a.o0.c.s()
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            r2 = 3
            if (r1 == 0) goto L1e
            int r7 = r6.X
            if (r7 != r2) goto L17
        Lf:
            android.content.Context r7 = r6.e0
            java.lang.String r7 = r0.d(r7)
            goto L86
        L17:
            android.content.Context r7 = r6.e0
            java.lang.String r7 = com.portableandroid.classicboy.settings.AppData.j(r7)
            goto L86
        L1e:
            java.lang.String r1 = "!"
            boolean r3 = r7.startsWith(r1)
            r4 = 1
            if (r3 != 0) goto L32
            java.lang.String r3 = "~"
            boolean r3 = r7.startsWith(r3)
            if (r3 == 0) goto L30
            goto L32
        L30:
            r3 = 0
            goto L33
        L32:
            r3 = 1
        L33:
            boolean r1 = r7.startsWith(r1)
            if (r3 == 0) goto L57
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            android.content.Context r5 = r6.e0
            java.lang.String r5 = com.portableandroid.classicboy.settings.AppData.j(r5)
            r3.append(r5)
            java.lang.String r5 = "/"
            r3.append(r5)
            java.lang.String r7 = r7.substring(r4)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
        L57:
            java.io.File r3 = new java.io.File
            r3.<init>(r7)
            if (r1 == 0) goto L62
            r3.mkdirs()
            goto L86
        L62:
            boolean r1 = r3.exists()
            if (r1 != 0) goto L86
            int r7 = r6.X
            if (r7 != r2) goto L17
            java.io.File r7 = r3.getParentFile()
            boolean r1 = r7.exists()
            if (r1 == 0) goto L7b
        L76:
            java.lang.String r7 = r7.getAbsolutePath()
            goto L86
        L7b:
            java.io.File r7 = r7.getParentFile()
            boolean r1 = r7.exists()
            if (r1 == 0) goto Lf
            goto L76
        L86:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.portableandroid.classicboy.preference.PathPreference.f(java.lang.String):java.lang.String");
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void j() {
        g.a();
        j.a aVar = this.f309c.k;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // androidx.preference.Preference
    public Parcelable l() {
        g.a();
        d.c.a.r0.b bVar = new d.c.a.r0.b(super.l());
        bVar.f2595b = this.b0;
        return bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        StringBuilder sbA;
        Context context;
        int i2;
        g.b();
        if (i < 0 || i >= this.a0.size()) {
            return;
        }
        this.b0 = this.a0.get(i);
        File file = new File(this.b0);
        if (file.isDirectory()) {
            d(this.b0);
            this.Y = true;
            return;
        }
        int i3 = this.X;
        if (i3 == 0) {
            String parent = file.getParent();
            this.b0 = parent;
            d(parent);
            this.Y = true;
            return;
        }
        boolean z = i3 == 3;
        n nVar = new n(this.h0, this.f0, file, z);
        UserPrefs userPrefs = this.f0;
        boolean z2 = userPrefs.f0;
        boolean z3 = nVar.l == 1 && z && userPrefs.g0;
        if (!nVar.m || z3 || !z2 || this.i0 || (file.getName().toLowerCase(Locale.US).endsWith("zip") && d.c.a.o0.c.s().j() != 0)) {
            e(this.b0);
            this.j0 = true;
            return;
        }
        String string = this.e0.getString(R.string.confirm_title);
        String string2 = this.e0.getString(R.string.confirm_gameExtractor, Integer.valueOf(nVar.k), nVar.c(), nVar.b());
        q1.a(this.e0);
        if (!nVar.o || nVar.i < q1.a(this.e0)) {
            if (nVar.g >= 62914560) {
                sbA = d.a.a.a.a.a(string2);
                context = this.e0;
                i2 = R.string.confirm_extractorWarning1;
            }
            o.a(this.h0, string, string2, new c(nVar, dialogInterface, file));
            d(file.getAbsolutePath());
            this.Y = false;
        }
        sbA = d.a.a.a.a.a(string2);
        context = this.e0;
        i2 = R.string.confirm_extractorWarning2;
        sbA.append(context.getString(i2));
        string2 = sbA.toString();
        o.a(this.h0, string, string2, new c(nVar, dialogInterface, file));
        d(file.getAbsolutePath());
        this.Y = false;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        String[] strArr;
        Integer[] numArr;
        boolean zEquals;
        boolean zEquals2;
        g.b();
        if (i == 0) {
            return false;
        }
        boolean z = this.X == 3;
        this.b0 = this.a0.get(i);
        File file = new File(this.b0);
        if (file.isDirectory()) {
            strArr = new String[]{this.e0.getString(R.string.fileOperator_remove), this.e0.getString(R.string.fileOperator_rename), this.e0.getString(R.string.pathPreference_createFolder)};
            numArr = new Integer[]{Integer.valueOf(R.drawable.ic_action_discard), Integer.valueOf(R.drawable.ic_action_edit), Integer.valueOf(R.drawable.ic_create_folder)};
        } else {
            strArr = new String[]{this.e0.getString(R.string.fileOperator_remove), this.e0.getString(R.string.fileOperator_rename)};
            numArr = new Integer[]{Integer.valueOf(R.drawable.ic_action_discard), Integer.valueOf(R.drawable.ic_action_edit)};
        }
        String[] strArr2 = strArr;
        String str = this.f0.f1848b;
        file.getAbsolutePath();
        if (file.exists() && file.isDirectory()) {
            zEquals2 = this.f0.G0.equals(file.getAbsolutePath());
            zEquals = false;
        } else {
            zEquals = this.f0.f1848b.equals(file.getAbsolutePath());
            zEquals2 = false;
        }
        h hVar = new h(this.h0, strArr2, numArr);
        i.a aVar = new i.a(this.h0);
        aVar.a.f = file.getName();
        b bVar = new b(file, z, zEquals, zEquals2, strArr2);
        AlertController.b bVar2 = aVar.a;
        bVar2.t = hVar;
        bVar2.u = bVar;
        aVar.a().show();
        return true;
    }
}
