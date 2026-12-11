package com.portableandroid.classicboy;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import c.b.k.j;
import c.k.d.e;
import c.k.d.r;
import c.k.d.y;
import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.m.d;
import d.c.a.o0.c;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.g;
import d.c.a.v0.h;
import d.c.a.v0.h1;
import d.c.a.v0.i;
import d.c.a.v0.i1;
import d.c.a.v0.j1;
import d.c.a.v0.n;
import d.c.a.v0.p;
import d.c.a.v0.q1;
import d.c.a.v0.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class BrowserActivity extends j {
    public b q;
    public ViewPager r;
    public d.c.a.s0.a s;
    public c t;
    public Fragment[] v;
    public AppData u = null;
    public Controller w = null;
    public UserPrefs x = null;
    public int y = -1;
    public String z = null;

    public static class a extends Fragment {
        public String W;
        public File X;
        public i Y;
        public d.c.a.o0.c Z;
        public UserPrefs a0;
        public String b0;
        public String c0;
        public String d0;
        public Stack<String> e0;
        public ListView f0;
        public View g0;
        public int h0;

        /* JADX INFO: renamed from: com.portableandroid.classicboy.BrowserActivity$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0055a implements View.OnClickListener {
            public ViewOnClickListenerC0055a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String strPeek = a.this.e0.peek();
                Toast.makeText(a.this.g(), "Selected: " + strPeek, 0).show();
                Intent intent = new Intent();
                intent.putExtra("DirSelected", strPeek);
                a.this.g().setResult(-1, intent);
                a.this.g().finish();
            }
        }

        public class b implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BrowserActivity f1695b;

            /* JADX INFO: renamed from: com.portableandroid.classicboy.BrowserActivity$a$b$a, reason: collision with other inner class name */
            public class C0056a implements b1 {
                public final /* synthetic */ n a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f1697b;

                /* JADX INFO: renamed from: com.portableandroid.classicboy.BrowserActivity$a$b$a$a, reason: collision with other inner class name */
                public class C0057a implements n.d {
                    public C0057a() {
                    }

                    @Override // d.c.a.v0.n.d
                    public void a(String str, boolean z) {
                        g.b();
                        if (z) {
                            a.this.X = new File(str);
                            a aVar = a.this;
                            aVar.a(aVar.X);
                            a.this.e0.push(str);
                            return;
                        }
                        File file = new File(str);
                        String name = file.getName();
                        StringBuilder sbA = d.a.a.a.a.a(RuntimeHttpUtils.SPACE);
                        sbA.append(file.length());
                        a.a(a.this, new d.c.a.v0.j(name, sbA.toString(), file.getAbsolutePath()));
                    }
                }

                public C0056a(n nVar, String str) {
                    this.a = nVar;
                    this.f1697b = str;
                }

                @Override // d.c.a.v0.b1
                public void a(int i) {
                    d.c.a.v0.j jVar;
                    if (i != -1) {
                        File file = new File(this.f1697b);
                        String name = file.getName();
                        StringBuilder sbA = d.a.a.a.a.a(RuntimeHttpUtils.SPACE);
                        sbA.append(file.length());
                        jVar = new d.c.a.v0.j(name, sbA.toString(), file.getAbsolutePath());
                    } else {
                        if (this.a.d()) {
                            this.a.a(new C0057a());
                            return;
                        }
                        a0.a(a.this.g(), a.this.a(R.string.toast_extractorMemoryFail));
                        File file2 = new File(this.f1697b);
                        String name2 = file2.getName();
                        StringBuilder sbA2 = d.a.a.a.a.a(RuntimeHttpUtils.SPACE);
                        sbA2.append(file2.length());
                        jVar = new d.c.a.v0.j(name2, sbA2.toString(), file2.getAbsolutePath());
                    }
                    a.a(a.this, jVar);
                }
            }

            public b(BrowserActivity browserActivity) {
                this.f1695b = browserActivity;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
            
                if (r7.Z.a(r7.h0, 0) == 0) goto L21;
             */
            @Override // android.widget.AdapterView.OnItemClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onItemClick(android.widget.AdapterView<?> r5, android.view.View r6, int r7, long r8) {
                /*
                    Method dump skipped, instruction units count: 325
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.portableandroid.classicboy.BrowserActivity.a.b.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
            }
        }

        public class c implements AdapterView.OnItemLongClickListener {

            /* JADX INFO: renamed from: com.portableandroid.classicboy.BrowserActivity$a$c$a, reason: collision with other inner class name */
            public class DialogInterfaceOnClickListenerC0058a implements DialogInterface.OnClickListener {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ File f1700b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f1701c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f1702d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String[] f1703e;

                /* JADX INFO: renamed from: com.portableandroid.classicboy.BrowserActivity$a$c$a$a, reason: collision with other inner class name */
                public class C0059a implements i1 {
                    public C0059a() {
                    }

                    @Override // d.c.a.v0.i1
                    public /* synthetic */ void a(int i) {
                        h1.a(this, i);
                    }

                    @Override // d.c.a.v0.i1
                    public void a(Integer num, int i) {
                        if (i == -1) {
                            a.this.a0.x0.edit().putBoolean("removeAssKey", num.intValue() == 1).apply();
                            p pVar = new p(1, DialogInterfaceOnClickListenerC0058a.this.f1700b, null);
                            if (num.intValue() == 1) {
                                a aVar = a.this;
                                pVar.a(aVar.a0, aVar.Z.k);
                            }
                            if (!pVar.a()) {
                                a0.a(a.this.g(), a.this.a(R.string.toast_operationFailed));
                                return;
                            }
                            DialogInterfaceOnClickListenerC0058a dialogInterfaceOnClickListenerC0058a = DialogInterfaceOnClickListenerC0058a.this;
                            a.this.X = dialogInterfaceOnClickListenerC0058a.f1700b.getParentFile();
                            DialogInterfaceOnClickListenerC0058a dialogInterfaceOnClickListenerC0058a2 = DialogInterfaceOnClickListenerC0058a.this;
                            if (!dialogInterfaceOnClickListenerC0058a2.f1701c) {
                                if (dialogInterfaceOnClickListenerC0058a2.f1702d) {
                                    a aVar2 = a.this;
                                    UserPrefs userPrefs = aVar2.a0;
                                    aVar2.g();
                                    userPrefs.e(a.this.X.getAbsolutePath());
                                }
                                a aVar3 = a.this;
                                aVar3.a(aVar3.X);
                                a aVar4 = a.this;
                                aVar4.e0.push(aVar4.X.getAbsolutePath());
                            }
                            a aVar5 = a.this;
                            UserPrefs userPrefs2 = aVar5.a0;
                            aVar5.g();
                            userPrefs2.d("");
                            g.b();
                            a aVar6 = a.this;
                            aVar6.a(aVar6.X);
                            a aVar7 = a.this;
                            aVar7.e0.push(aVar7.X.getAbsolutePath());
                        }
                    }
                }

                /* JADX INFO: renamed from: com.portableandroid.classicboy.BrowserActivity$a$c$a$b */
                public class b implements j1 {
                    public b() {
                    }

                    @Override // d.c.a.v0.j1
                    public void a(CharSequence charSequence, int i) {
                        if (i != -1 || TextUtils.isEmpty(charSequence)) {
                            return;
                        }
                        String string = charSequence.toString();
                        if (string.equals(DialogInterfaceOnClickListenerC0058a.this.f1700b.getName())) {
                            return;
                        }
                        File file = new File(DialogInterfaceOnClickListenerC0058a.this.f1700b.getParent(), string);
                        p pVar = new p(2, DialogInterfaceOnClickListenerC0058a.this.f1700b, file);
                        a aVar = a.this;
                        pVar.a(aVar.a0, aVar.Z.k);
                        if (!pVar.a()) {
                            a0.a(a.this.g(), a.this.a(R.string.toast_operationFailed));
                            return;
                        }
                        DialogInterfaceOnClickListenerC0058a dialogInterfaceOnClickListenerC0058a = DialogInterfaceOnClickListenerC0058a.this;
                        a.this.X = dialogInterfaceOnClickListenerC0058a.f1700b.getParentFile();
                        DialogInterfaceOnClickListenerC0058a dialogInterfaceOnClickListenerC0058a2 = DialogInterfaceOnClickListenerC0058a.this;
                        if (!dialogInterfaceOnClickListenerC0058a2.f1701c) {
                            if (dialogInterfaceOnClickListenerC0058a2.f1702d) {
                                a aVar2 = a.this;
                                UserPrefs userPrefs = aVar2.a0;
                                aVar2.g();
                                userPrefs.e(file.getAbsolutePath());
                            }
                            a aVar3 = a.this;
                            aVar3.a(aVar3.X);
                            a aVar4 = a.this;
                            aVar4.e0.push(aVar4.X.getAbsolutePath());
                        }
                        a aVar5 = a.this;
                        UserPrefs userPrefs2 = aVar5.a0;
                        aVar5.g();
                        userPrefs2.d(file.getAbsolutePath());
                        g.b();
                        a aVar6 = a.this;
                        aVar6.a(aVar6.X);
                        a aVar7 = a.this;
                        aVar7.e0.push(aVar7.X.getAbsolutePath());
                    }
                }

                public DialogInterfaceOnClickListenerC0058a(File file, boolean z, boolean z2, String[] strArr) {
                    this.f1700b = file;
                    this.f1701c = z;
                    this.f1702d = z2;
                    this.f1703e = strArr;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (i == 0) {
                        o.a(a.this.g(), a.this.o().getText(R.string.confirm_title), a.this.o().getString(R.string.fileOperator_confirmRemoveFile, this.f1700b.getName()), a.this.a0.a("removeAssKey", false), new C0059a());
                    } else if (i == 1) {
                        o.a((Context) a.this.g(), (CharSequence) this.f1703e[1], (CharSequence) null, (CharSequence) this.f1700b.getName(), 1, true, (j1) new b());
                    }
                }
            }

            public c() {
            }

            @Override // android.widget.AdapterView.OnItemLongClickListener
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
                boolean zEquals;
                boolean zEquals2;
                if (!AppData.D) {
                    return false;
                }
                File file = new File(a.this.Y.getItem(adapterView.getPositionForView(view)).f2708d);
                String[] strArr = {a.this.a(R.string.fileOperator_remove), a.this.a(R.string.fileOperator_rename)};
                String str = a.this.a0.f1848b;
                g.b();
                file.getAbsolutePath();
                if (file.exists() && file.isDirectory()) {
                    zEquals2 = a.this.a0.G0.equals(file.getAbsolutePath());
                    zEquals = false;
                } else {
                    zEquals = a.this.a0.f1848b.equals(file.getAbsolutePath());
                    zEquals2 = false;
                }
                new AlertDialog.Builder(a.this.g()).setTitle(file.getName()).setAdapter(new h(a.this.g(), strArr, new Integer[]{Integer.valueOf(R.drawable.ic_action_discard), Integer.valueOf(R.drawable.ic_action_edit)}), new DialogInterfaceOnClickListenerC0058a(file, zEquals, zEquals2, strArr)).create().show();
                return true;
            }
        }

        public static /* synthetic */ void a(a aVar, d.c.a.v0.j jVar) {
            UserPrefs userPrefs;
            BrowserActivity browserActivity = (BrowserActivity) aVar.g();
            if (browserActivity == null || (userPrefs = aVar.a0) == null) {
                return;
            }
            userPrefs.n(aVar.h0);
            UserPrefs userPrefs2 = aVar.a0;
            aVar.g();
            userPrefs2.D();
            UserPrefs userPrefs3 = aVar.a0;
            aVar.g();
            userPrefs3.e(new File(jVar.f2708d).getParent());
            UserPrefs userPrefs4 = aVar.a0;
            aVar.g();
            userPrefs4.d(jVar.f2708d);
            aVar.e0.clear();
            browserActivity.y = -1;
            browserActivity.z = null;
            Intent intent = new Intent(aVar.g(), (Class<?>) EmuMenuActivity.class);
            c.k.d.o<?> oVar = aVar.t;
            if (oVar == null) {
                throw new IllegalStateException("Fragment " + aVar + " not attached to Activity");
            }
            e eVar = e.this;
            eVar.l = true;
            try {
                c.h.d.a.a(eVar, intent, -1, null);
            } finally {
                eVar.l = false;
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            UserPrefs userPrefs;
            BrowserActivity browserActivity = (BrowserActivity) g();
            if (browserActivity != null) {
                this.a0 = browserActivity.x;
            }
            this.Z = d.c.a.o0.c.s();
            this.g0 = layoutInflater.inflate(R.layout.browser_fragment, viewGroup, false);
            this.h0 = this.g.getInt("object");
            g.b();
            this.f0 = (ListView) this.g0.findViewById(R.id.fileChooserView);
            this.b0 = null;
            this.d0 = null;
            if (this.W == null && (userPrefs = this.a0) != null) {
                this.W = userPrefs.e(this.h0);
            }
            if (this.W == null) {
                StringBuilder sbA = d.a.a.a.a.a("emuIndex=");
                sbA.append(this.h0);
                g.a("CBLOG_ERROR", sbA.toString());
                q1.j("start folder error!");
            }
            if (this.W.endsWith("/")) {
                String str = this.W;
                this.W = str.substring(0, str.length() - 1);
            }
            String strA = this.Z.a(browserActivity, this.h0);
            this.c0 = strA;
            if (strA == null) {
                q1.j("temp folder error!");
            }
            File file = new File(this.W);
            if (this.W == null || !file.exists()) {
                d.c.a.o0.c cVar = this.Z;
                int i = this.h0;
                if (cVar == null) {
                    throw null;
                }
                this.W = (!AppData.P || Environment.isExternalStorageLegacy()) ? Environment.getExternalStorageDirectory().getAbsolutePath() : cVar.a(browserActivity, i, "roms");
            }
            Stack<String> stack = new Stack<>();
            this.e0 = stack;
            stack.push(this.W);
            if (this.b0 == null) {
                this.b0 = ".*";
            }
            if (this.c0 == null) {
                this.c0 = AppData.o(g());
            }
            File file2 = new File(this.W);
            this.X = file2;
            a(file2);
            if (this.d0 == null) {
                ((Button) this.g0.findViewById(R.id.fileChooserSubmit)).setVisibility(8);
            } else {
                ((Button) this.g0.findViewById(R.id.fileChooserSubmit)).setOnClickListener(new ViewOnClickListenerC0055a());
            }
            return this.g0;
        }

        public final void a(File file) {
            BrowserActivity browserActivity = (BrowserActivity) g();
            if (browserActivity == null || this.a0 == null) {
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        arrayList.add(new d.c.a.v0.j(file2.getName() + "/", "Folder", file2.getAbsolutePath()));
                    } else {
                        int iLastIndexOf = file2.getName().lastIndexOf(46);
                        if (iLastIndexOf > 0 && file2.getName().substring(iLastIndexOf + 1).toLowerCase().matches(this.b0)) {
                            arrayList2.add(new d.c.a.v0.j(file2.getName(), RuntimeHttpUtils.SPACE + file2.length(), file2.getAbsolutePath()));
                        }
                    }
                }
            } catch (Exception unused) {
            }
            Collections.sort(arrayList);
            Collections.sort(arrayList2);
            arrayList.addAll(arrayList2);
            arrayList.add(0, new d.c.a.v0.j("..", "Parent Directory", file.getParent()));
            i iVar = new i(g(), R.layout.browser_view, arrayList, this.g.getInt("object"));
            this.Y = iVar;
            this.f0.setAdapter((ListAdapter) iVar);
            this.f0.setOnItemClickListener(new b(browserActivity));
            this.f0.setOnItemLongClickListener(new c());
        }
    }

    public class b extends y {
        public int i;

        public b(r rVar) {
            super(rVar);
            this.i = -1;
            this.i = -1;
        }

        @Override // c.y.a.a
        public int a() {
            return BrowserActivity.this.t.h;
        }

        @Override // c.y.a.a
        public CharSequence a(int i) {
            BrowserActivity browserActivity = BrowserActivity.this;
            return browserActivity.x.b(browserActivity.t.d(i), i);
        }

        @Override // c.k.d.y, c.y.a.a
        public void a(ViewGroup viewGroup) {
            super.a(viewGroup);
            try {
                int currentItem = BrowserActivity.this.r.getCurrentItem();
                if (currentItem != this.i) {
                    a aVar = (a) BrowserActivity.this.v[currentItem];
                    if (aVar != null && aVar.X != null) {
                        BrowserActivity.this.setTitle(aVar.X.getAbsolutePath());
                    }
                    this.i = currentItem;
                }
            } catch (Exception unused) {
                Log.e(EmuFunctionJni.LOG_TAG, "BrowserActivity exception, exit it!");
                BrowserActivity.this.finish();
            }
        }

        @Override // c.k.d.y
        public Fragment b(int i) {
            Fragment fragment = BrowserActivity.this.v[i];
            Log.d(EmuFunctionJni.LOG_TAG, "return fragment " + i + UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR + fragment.hashCode());
            return fragment;
        }
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        Log.d(EmuFunctionJni.LOG_TAG, "BrowserActivity: onCreate.");
        super.onCreate(bundle);
        this.s = d.c.a.s0.a.a();
        this.t = c.s();
        if (this.s.h) {
            Controller controller = Controller.getInstance(this);
            this.w = controller;
            o.a(controller, (Context) this);
            new d(null, this.w);
        }
        AppData appData = new AppData(this);
        this.u = appData;
        this.x = new UserPrefs(this, appData);
        setContentView(R.layout.browser_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        }
        this.v = new a[this.t.h];
        for (int i = 0; i < this.t.h; i++) {
            Fragment[] fragmentArr = this.v;
            a aVar = new a();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("object", i);
            aVar.f(bundle2);
            fragmentArr[i] = aVar;
        }
        this.q = new b(f());
        ViewPager viewPager = (ViewPager) findViewById(R.id.pager);
        this.r = viewPager;
        viewPager.setAdapter(this.q);
        if (bundle == null) {
            this.r.setCurrentItem(this.t.k);
            return;
        }
        this.y = bundle.getInt("pagerIndex");
        this.z = bundle.getString("pagerDir");
        this.r.setCurrentItem(this.y);
        int i2 = this.y;
        if (i2 < 0 || i2 >= this.t.h) {
            return;
        }
        a aVar2 = (a) this.v[i2];
        String str = this.z;
        if (str != null) {
            aVar2.W = str;
            setTitle(str);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_browser, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.w;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        a aVar = (a) this.q.b(this.r.getCurrentItem());
        BrowserActivity browserActivity = (BrowserActivity) aVar.g();
        if (i != 4) {
            return false;
        }
        StringBuilder sbA = d.a.a.a.a.a("_dirStack = ");
        sbA.append(aVar.e0);
        Log.d(EmuFunctionJni.LOG_TAG, sbA.toString());
        Stack<String> stack = aVar.e0;
        if (stack != null) {
            stack.size();
            g.b();
        }
        Stack<String> stack2 = aVar.e0;
        if (stack2 == null || stack2.size() <= 1) {
            g.b();
            if (browserActivity != null) {
                browserActivity.y = -1;
                browserActivity.z = null;
            }
            e eVarG = aVar.g();
            if (eVarG == null) {
                return true;
            }
            eVarG.finish();
            return true;
        }
        aVar.e0.pop();
        aVar.e0.peek();
        g.b();
        File file = new File(aVar.e0.peek());
        if (!file.exists() || !file.isDirectory()) {
            return true;
        }
        file.toString();
        aVar.X = file;
        aVar.a(file);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            this.f.a();
            return true;
        }
        if (itemId != R.id.menuItem_exit) {
            return false;
        }
        this.y = -1;
        this.z = null;
        finish();
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.w;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        Controller controller = this.w;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(Bundle bundle) {
        ViewPager viewPager = this.r;
        if (viewPager != null) {
            int currentItem = viewPager.getCurrentItem();
            this.y = currentItem;
            File file = ((a) this.v[currentItem]).X;
            if (file != null) {
                this.z = file.getAbsolutePath();
            }
            bundle.putInt("pagerIndex", this.y);
            bundle.putString("pagerDir", this.z);
        }
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
