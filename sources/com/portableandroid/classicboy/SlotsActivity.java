package com.portableandroid.classicboy;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import c.b.k.j;
import com.bda.controller.Controller;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.h;
import d.c.a.v0.z;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SlotsActivity extends j implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, d.c.a.t0.d.b {
    public d.c.a.s0.d B;
    public d.c.a.s0.a q;
    public d.c.a.o0.c r;
    public AppData s = null;
    public UserPrefs t = null;
    public ListView u = null;
    public View v = null;
    public List<Map<String, Object>> w = new ArrayList();
    public d.c.a.t0.d x = null;
    public ArrayList<d.c.a.t0.a> y = new ArrayList<>();
    public int z = -1;
    public boolean A = false;
    public int C = 1;
    public Controller D = null;

    public class a implements b1 {
        public a() {
        }

        @Override // d.c.a.v0.b1
        public void a(int i) throws Throwable {
            if (i == -1) {
                SlotsActivity slotsActivity = SlotsActivity.this;
                slotsActivity.C = 0;
                slotsActivity.finish();
            }
        }
    }

    public class b implements b1 {
        public b() {
        }

        @Override // d.c.a.v0.b1
        public void a(int i) throws Throwable {
            if (i == -1) {
                SlotsActivity slotsActivity = SlotsActivity.this;
                slotsActivity.C = 0;
                slotsActivity.finish();
            }
        }
    }

    public class c implements b1 {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // d.c.a.v0.b1
        public void a(int i) {
            if (i == -1) {
                SlotsActivity slotsActivity = SlotsActivity.this;
                SlotsActivity.a(slotsActivity, this.a, !slotsActivity.A);
            }
        }
    }

    public class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.c.a.t0.a f1781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String[] f1783d;

        public class a implements b1 {
            public a() {
            }

            @Override // d.c.a.v0.b1
            public void a(int i) {
                if (i == -1) {
                    d dVar = d.this;
                    SlotsActivity slotsActivity = SlotsActivity.this;
                    SlotsActivity.a(slotsActivity, dVar.f1782c, !slotsActivity.A);
                }
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                d dVar = d.this;
                d.c.a.t0.a aVar = dVar.f1781b;
                aVar.f2637b = i;
                SlotsActivity slotsActivity = SlotsActivity.this;
                d.c.a.s0.d dVar2 = slotsActivity.B;
                dVar2.f2610d[aVar.a] = i;
                slotsActivity.d(dVar.f1782c);
                SlotsActivity.this.x.notifyDataSetChanged();
                dialogInterface.dismiss();
            }
        }

        public d(d.c.a.t0.a aVar, int i, String[] strArr) {
            this.f1781b = aVar;
            this.f1782c = i;
            this.f1783d = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != 0) {
                new AlertDialog.Builder(SlotsActivity.this).setTitle(this.f1783d[1]).setSingleChoiceItems(SlotsActivity.this.getResources().getStringArray(R.array.slotMark_entries), this.f1781b.f2637b, new b()).show();
                return;
            }
            CharSequence text = SlotsActivity.this.getText(R.string.confirm_title);
            SlotsActivity slotsActivity = SlotsActivity.this;
            o.a(SlotsActivity.this, text, slotsActivity.getString(R.string.confirm_removeSlot, new Object[]{slotsActivity.b(this.f1781b.a, true)}), new a());
        }
    }

    public class e implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.c.a.t0.a f1786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String[] f1788d;

        public class a implements b1 {
            public a() {
            }

            @Override // d.c.a.v0.b1
            public void a(int i) {
                if (i == -1) {
                    e eVar = e.this;
                    SlotsActivity slotsActivity = SlotsActivity.this;
                    SlotsActivity.a(slotsActivity, eVar.f1787c, !slotsActivity.A);
                }
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                e eVar = e.this;
                d.c.a.t0.a aVar = eVar.f1786b;
                aVar.f2637b = i;
                SlotsActivity slotsActivity = SlotsActivity.this;
                d.c.a.s0.d dVar = slotsActivity.B;
                dVar.f2610d[aVar.a] = i;
                slotsActivity.d(eVar.f1787c);
                SlotsActivity.this.x.notifyDataSetChanged();
                dialogInterface.dismiss();
            }
        }

        public e(d.c.a.t0.a aVar, int i, String[] strArr) {
            this.f1786b = aVar;
            this.f1787c = i;
            this.f1788d = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Log.d(EmuFunctionJni.LOG_TAG, "Click id = " + i);
            if (i != 0) {
                new AlertDialog.Builder(SlotsActivity.this).setTitle(this.f1788d[1]).setSingleChoiceItems(SlotsActivity.this.getResources().getStringArray(R.array.slotMark_entries), this.f1786b.f2637b, new b()).show();
                return;
            }
            CharSequence text = SlotsActivity.this.getText(R.string.confirm_title);
            SlotsActivity slotsActivity = SlotsActivity.this;
            o.a(SlotsActivity.this, text, slotsActivity.getString(R.string.confirm_removeSlot, new Object[]{slotsActivity.b(this.f1786b.a, true)}), new a());
        }
    }

    public static /* synthetic */ boolean a(SlotsActivity slotsActivity, int i, boolean z) {
        d.c.a.t0.a aVar = slotsActivity.y.get(i);
        if (!aVar.i) {
            File file = new File(aVar.f.getAbsolutePath() + ".png");
            if (file.exists()) {
                file.delete();
            }
            if (aVar.f.exists()) {
                aVar.f.delete();
            }
            Drawable drawableC = c.h.e.a.c(aVar.j, R.drawable.ic_screen_dummy);
            aVar.g = drawableC;
            drawableC.setAlpha(128);
            aVar.f2639d = aVar.j.getResources().getString(R.string.slot_empty);
            aVar.i = true;
        }
        if (z) {
            Iterator<d.c.a.t0.a> it = slotsActivity.y.iterator();
            int i2 = -1;
            int i3 = 0;
            while (i3 < slotsActivity.w.size() && it.hasNext()) {
                d.c.a.t0.a next = it.next();
                if (i3 == i) {
                    if (next.f2640e) {
                        i2 = i3 > 0 ? i3 - 1 : 0;
                    }
                    it.remove();
                }
                i3++;
            }
            if (i2 >= 0) {
                slotsActivity.d(i2);
            }
            if (slotsActivity.y.isEmpty()) {
                slotsActivity.v.setVisibility(0);
            }
        } else {
            slotsActivity.d(i);
        }
        slotsActivity.l();
        slotsActivity.x.notifyDataSetChanged();
        return true;
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    public final String b(int i, boolean z) {
        if (i != 0) {
            return z ? getString(R.string.slot_title, new Object[]{Integer.valueOf(i)}).toLowerCase() : getString(R.string.slot_title, new Object[]{Integer.valueOf(i)});
        }
        String string = getString(R.string.quick_save);
        return z ? string.toLowerCase() : string;
    }

    @Override // d.c.a.t0.d.b
    public void b(View view, int i) {
        Log.i(EmuFunctionJni.LOG_TAG, "onSlotCheck: position=" + i);
        d(i);
        this.x.notifyDataSetChanged();
    }

    @Override // d.c.a.t0.d.b
    public void d(View view, int i) {
        Log.i(EmuFunctionJni.LOG_TAG, "onSlotRate: position=" + i);
        d.c.a.t0.a aVar = this.y.get(i);
        int i2 = aVar.f2637b + 1;
        aVar.f2637b = i2;
        if (i2 > 2) {
            aVar.f2637b = 0;
        }
        this.B.f2610d[aVar.a] = aVar.f2637b;
        d(i);
        this.x.notifyDataSetChanged();
    }

    public final boolean d(int i) {
        d.c.a.t0.a aVar;
        if (this.y.isEmpty() || this.y.size() <= i || (aVar = this.y.get(i)) == null) {
            return false;
        }
        Iterator<d.c.a.t0.a> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().f2640e = false;
        }
        aVar.f2640e = true;
        l();
        if (this.A) {
            this.t.f(this.r.k, aVar.a);
        } else {
            this.t.e(this.r.k, aVar.a);
        }
        return true;
    }

    @Override // android.app.Activity
    public void finish() throws Throwable {
        boolean z;
        int i;
        Intent intent = new Intent();
        if (this.C == 0) {
            ArrayList<d.c.a.t0.a> arrayList = this.y;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<d.c.a.t0.a> it = this.y.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    d.c.a.t0.a next = it.next();
                    if (next.f2640e) {
                        i = next.a;
                        break;
                    }
                }
            } else {
                i = -1;
                break;
            }
            this.z = i;
            if (this.A && this.B.a(i) != 0) {
                d.c.a.s0.d dVar = this.B;
                dVar.f2610d[this.z] = 0;
            }
            intent.putExtra("slotIndex", this.z);
            setResult(-1, intent);
        } else {
            this.z = -1;
            intent.putExtra("slotIndex", -1);
            setResult(0, intent);
        }
        d.c.a.s0.d dVar2 = this.B;
        if (dVar2 == null) {
            throw null;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= 10) {
                z = false;
                break;
            } else {
                if (dVar2.f2609c[i2] != dVar2.f2610d[i2]) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < 10; i3++) {
            if (dVar2.f2610d[i3] != 0) {
                z2 = true;
            }
        }
        if (!z2) {
            File file = new File(dVar2.f2608b);
            if (file.exists()) {
                file.delete();
            }
        } else if (z && z2) {
            d.c.a.s0.b bVar = new d.c.a.s0.b(dVar2.f2608b);
            for (int i4 = 0; i4 < 10; i4++) {
                if (dVar2.f2610d[i4] != 0) {
                    String strA = d.a.a.a.a.a("slot", i4);
                    StringBuilder sbA = d.a.a.a.a.a("");
                    sbA.append(dVar2.f2610d[i4]);
                    bVar.a("SlotRate", strA, sbA.toString());
                }
            }
            bVar.b();
        }
        StringBuilder sbA2 = d.a.a.a.a.a("Exit slot activity, slot index=");
        sbA2.append(this.z);
        Log.i(EmuFunctionJni.LOG_TAG, sbA2.toString());
        super.finish();
    }

    public final d.c.a.t0.a k() {
        ArrayList<d.c.a.t0.a> arrayList = this.y;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (d.c.a.t0.a aVar : this.y) {
                if (aVar.f2640e) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public final void l() {
        this.w.clear();
        for (d.c.a.t0.a aVar : this.y) {
            HashMap map = new HashMap();
            map.put("selected", Boolean.valueOf(aVar.f2640e));
            map.put("rating", Integer.valueOf(aVar.f2637b));
            map.put("title", aVar.f2638c);
            map.put("timeStamp", aVar.f2639d);
            map.put("screen", aVar.g);
            this.w.add(map);
        }
    }

    public void onButtonCancelClick(View view) throws Throwable {
        Log.i(EmuFunctionJni.LOG_TAG, "CANCEL");
        this.C = 1;
        this.z = -1;
        finish();
    }

    public void onButtonOkClick(View view) throws Throwable {
        Log.i(EmuFunctionJni.LOG_TAG, "OK");
        if (this.A) {
            d.c.a.t0.a aVarK = k();
            if (aVarK == null) {
                return;
            }
            if (!aVarK.i) {
                o.a(this, getText(R.string.confirm_title), getString(R.string.confirmOverwriteSlot_message, new Object[]{b(aVarK.a, true)}), new a());
                return;
            }
        }
        this.C = 0;
        finish();
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        List<Map<String, Object>> list;
        super.onCreate(bundle);
        this.q = d.c.a.s0.a.a();
        this.r = d.c.a.o0.c.s();
        if (this.q.h) {
            Controller controller = Controller.getInstance(this);
            this.D = controller;
            o.a(controller, (Context) this);
            new d.c.a.l0.m.d(null, this.D);
        }
        this.A = getIntent().getExtras().getBoolean("isSlotSave", true);
        AppData appData = new AppData(this);
        this.s = appData;
        this.t = new UserPrefs(this, appData);
        StringBuilder sbA = d.a.a.a.a.a("SAVE MODE = ");
        sbA.append(this.A);
        Log.i(EmuFunctionJni.LOG_TAG, sbA.toString());
        setTitle(this.A ? R.string.menuItem_slotSave : R.string.menuItem_slotLoad);
        setContentView(R.layout.slots_activity);
        this.v = findViewById(R.id.slotInformation);
        this.u = (ListView) findViewById(R.id.slotsListView);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        UserPrefs userPrefs = this.t;
        int i2 = userPrefs.Q;
        if (i2 == 1 || i2 == 9) {
            attributes.height = -2;
            i = -1;
        } else {
            attributes.height = -2;
            boolean z = userPrefs.W;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (AppData.K && z) {
                getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            } else {
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            }
            i = (int) (displayMetrics.widthPixels * 0.8f);
        }
        attributes.width = i;
        getWindow().setAttributes(attributes);
        this.B = bundle == null ? new d.c.a.s0.d(this.t.E0) : (d.c.a.s0.d) bundle.getParcelable("game_config");
        if (this.y != null && (list = this.w) != null) {
            list.clear();
            this.y.clear();
            if (this.A) {
                UserPrefs userPrefs2 = this.t;
                int i3 = this.r.k;
                if (userPrefs2 == null) {
                    throw null;
                }
                int i4 = userPrefs2.x0.getInt(d.c.a.o0.c.s().b(i3) + "_SaveSlot", 0);
                for (int i5 = 0; i5 < 10; i5++) {
                    d.c.a.t0.a aVar = new d.c.a.t0.a(this.t, i5, this.B.a(i5));
                    if (i5 == i4) {
                        aVar.f2640e = true;
                    } else {
                        aVar.f2640e = false;
                    }
                    this.y.add(aVar);
                }
            } else {
                UserPrefs userPrefs3 = this.t;
                int i6 = this.r.k;
                if (userPrefs3 == null) {
                    throw null;
                }
                int i7 = userPrefs3.x0.getInt(d.c.a.o0.c.s().b(i6) + "_LoadSlot", 0);
                boolean z2 = false;
                for (int i8 = 0; i8 < 10; i8++) {
                    d.c.a.t0.a aVar2 = new d.c.a.t0.a(this.t, i8, this.B.a(i8));
                    if (!aVar2.i) {
                        this.y.add(aVar2);
                        if (i7 == i8) {
                            aVar2.f2640e = true;
                            z2 = true;
                        } else {
                            aVar2.f2640e = false;
                        }
                    }
                }
                if (!this.y.isEmpty() && !z2) {
                    d.c.a.t0.a aVar3 = this.y.get(0);
                    aVar3.f2640e = true;
                    this.t.e(this.r.k, aVar3.a);
                }
            }
            for (d.c.a.t0.a aVar4 : this.y) {
                HashMap map = new HashMap();
                map.put("selected", Boolean.valueOf(aVar4.f2640e));
                map.put("rating", Integer.valueOf(aVar4.f2637b));
                map.put("title", aVar4.f2638c);
                map.put("timeStamp", aVar4.f2639d);
                map.put("screen", aVar4.g);
                this.w.add(map);
            }
        }
        if (this.y.isEmpty()) {
            return;
        }
        this.v.setVisibility(8);
        d.c.a.t0.d dVar = new d.c.a.t0.d(this, this.w, R.layout.list_item_slot, new String[]{"selected", "rating", "title", "timeStamp", "screen"}, new int[]{R.id.slotSelected, R.id.slotRating, R.id.slotTitle, R.id.slotSummary, R.id.slotScreenshot}, this.y);
        this.x = dVar;
        this.u.setAdapter((ListAdapter) dVar);
        this.u.setOnItemClickListener(this);
        this.u.setOnItemLongClickListener(this);
        this.x.j = this;
        a0.a(this, getString(R.string.toast_longPressForOperation));
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.D;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
        Log.i(EmuFunctionJni.LOG_TAG, "onItemClick: position=" + i + ",id=" + j);
        d(i);
        this.z = i;
        this.x.notifyDataSetChanged();
        Log.i(EmuFunctionJni.LOG_TAG, "OK");
        if (this.A) {
            d.c.a.t0.a aVarK = k();
            if (aVarK == null) {
                return;
            }
            if (!aVarK.i && aVarK.a != 0) {
                o.a(this, getText(R.string.confirm_title), getString(R.string.confirmOverwriteSlot_message, new Object[]{b(aVarK.a, true)}), new b());
                return;
            }
        }
        this.C = 0;
        finish();
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        Log.i(EmuFunctionJni.LOG_TAG, "onItemLongClick: position=" + i + ",id=" + j);
        d.c.a.t0.a aVar = this.y.get(i);
        if (aVar.i) {
            a0.a(this, getString(R.string.toast_slotFail, new Object[]{b(aVar.a, true)}));
            return true;
        }
        if (aVar.a == 0) {
            o.a(this, getText(R.string.confirm_title), getString(R.string.confirm_removeSlot, new Object[]{b(aVar.a, true)}), new c(i));
        } else {
            String[] strArr = {getString(R.string.slot_remove), getString(R.string.slot_mark)};
            (AppData.D ? new AlertDialog.Builder(this).setTitle(b(aVar.a, false)).setAdapter(new h(this, strArr, new Integer[]{Integer.valueOf(R.drawable.ic_action_discard), Integer.valueOf(R.drawable.ic_action_half_important)}), new d(aVar, i, strArr)) : new AlertDialog.Builder(this).setTitle(b(aVar.a, false)).setItems(strArr, new e(aVar, i, strArr))).create().show();
        }
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.D;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        Controller controller = this.D;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("game_config", this.B);
        super.onSaveInstanceState(bundle);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
