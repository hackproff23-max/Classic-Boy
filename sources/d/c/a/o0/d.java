package d.c.a.o0;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.GameActivity;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.v0.e1;
import d.c.a.v0.h1;
import d.c.a.v0.i1;
import d.c.a.v0.j1;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f2516b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Context f2518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static AppData f2519e;
    public static UserPrefs f;
    public static Menu g;
    public static final SparseArray<String> h = new SparseArray<>();
    public static final SparseArray<String> i = new SparseArray<>();
    public static final HashMap<String, e> j = new HashMap<>();
    public static final HashMap<String, C0096d> k = new HashMap<>();
    public static final HashMap<String, g> l = new HashMap<>();
    public static final HashMap<String, f> m = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f2517c = {R.id.emuCustomMenuId0, R.id.emuCustomMenuId1, R.id.emuCustomMenuId2, R.id.emuCustomMenuId3, R.id.emuCustomMenuId4, R.id.emuCustomMenuId5, R.id.emuCustomMenuId6, R.id.emuCustomMenuId7, R.id.emuCustomMenuId8, R.id.emuCustomMenuId9, R.id.emuCustomMenuId10, R.id.emuCustomMenuId11, R.id.emuCustomMenuId12, R.id.emuCustomMenuId13, R.id.emuCustomMenuId14, R.id.emuCustomMenuId15, R.id.emuCustomMenuId16, R.id.emuCustomMenuId17, R.id.emuCustomMenuId18, R.id.emuCustomMenuId19, R.id.emuCustomMenuId20, R.id.emuCustomMenuId21, R.id.emuCustomMenuId22, R.id.emuCustomMenuId23, R.id.emuCustomMenuId24, R.id.emuCustomMenuId25, R.id.emuCustomMenuId26, R.id.emuCustomMenuId27, R.id.emuCustomMenuId28, R.id.emuCustomMenuId29, R.id.emuCustomMenuId30, R.id.emuCustomMenuId31, R.id.emuCustomMenuId32, R.id.emuCustomMenuId33, R.id.emuCustomMenuId34, R.id.emuCustomMenuId35, R.id.emuCustomMenuId36, R.id.emuCustomMenuId37, R.id.emuCustomMenuId38, R.id.emuCustomMenuId39, R.id.emuCustomMenuId40, R.id.emuCustomMenuId41, R.id.emuCustomMenuId42, R.id.emuCustomMenuId43, R.id.emuCustomMenuId44, R.id.emuCustomMenuId45, R.id.emuCustomMenuId46, R.id.emuCustomMenuId47, R.id.emuCustomMenuId48, R.id.emuCustomMenuId49, R.id.emuCustomMenuId50, R.id.emuCustomMenuId51, R.id.emuCustomMenuId52, R.id.emuCustomMenuId53, R.id.emuCustomMenuId54, R.id.emuCustomMenuId55, R.id.emuCustomMenuId56, R.id.emuCustomMenuId57, R.id.emuCustomMenuId58, R.id.emuCustomMenuId59};

    public static class a implements j1 {
        public final /* synthetic */ g a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f2521c;

        public a(g gVar, String str, String str2) {
            this.a = gVar;
            this.f2520b = str;
            this.f2521c = str2;
        }

        @Override // d.c.a.v0.j1
        public void a(CharSequence charSequence, int i) {
            if (i == -1) {
                if (this.a.f2537c) {
                    d.f.c(this.f2520b, charSequence.toString());
                }
                this.a.a = charSequence.toString();
                if (charSequence.length() < 1024) {
                    EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(5, this.f2521c, 0, charSequence.toString(), null);
                }
            }
            Log.w(EmuFunctionJni.LOG_TAG, "[PromptTextListener->onDialogClosed] emuResume...");
            EmuFunction.resumeEmulator();
            EmuFunction.getGameActivity().N = false;
        }
    }

    public static class b implements i1 {
        public final /* synthetic */ f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f2523c;

        public b(f fVar, String str, String str2) {
            this.a = fVar;
            this.f2522b = str;
            this.f2523c = str2;
        }

        @Override // d.c.a.v0.i1
        public /* synthetic */ void a(int i) {
            h1.a(this, i);
        }

        @Override // d.c.a.v0.i1
        public void a(Integer num, int i) {
            if (i == -1) {
                if (this.a.f2534d) {
                    d.f.c(this.f2522b, num.intValue());
                }
                this.a.f2535e = num.intValue();
                EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(6, this.f2523c, num.intValue(), null, null);
            }
            Log.w(EmuFunctionJni.LOG_TAG, "[PromptIntegerListener->onDialogClosed] emuResume...");
            EmuFunction.resumeEmulator();
            EmuFunction.getGameActivity().N = false;
        }
    }

    public static class c implements e1 {
        public final /* synthetic */ C0096d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f2525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ GameActivity f2526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f2527e;

        public c(C0096d c0096d, String str, String str2, GameActivity gameActivity, String str3) {
            this.a = c0096d;
            this.f2524b = str;
            this.f2525c = str2;
            this.f2526d = gameActivity;
            this.f2527e = str3;
        }

        @Override // d.c.a.v0.e1
        public void a(File file, int i) {
            if (i >= 0) {
                if (!file.isFile()) {
                    d.a(file, this.f2526d, this.f2527e, this.a, this.f2525c, this.f2524b);
                    return;
                }
                String string = file.toString();
                if (this.a.f2529c) {
                    d.f.c(this.f2524b, string);
                }
                this.a.f2528b = string;
                if (string.length() < 1024) {
                    EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(4, this.f2525c, 0, string, null);
                    if (this.a.f2530d) {
                        d.f.d(string);
                    }
                }
            }
            Log.w(EmuFunctionJni.LOG_TAG, "[PromptFiltListener->onDialogClosed] emuResume...");
            EmuFunction.resumeEmulator();
            EmuFunction.getGameActivity().N = false;
        }
    }

    /* JADX INFO: renamed from: d.c.a.o0.d$d, reason: collision with other inner class name */
    public static class C0096d {
        public final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2530d;

        public C0096d(String str, int i, String str2, String str3, boolean z, boolean z2) {
            this.a = str2;
            this.f2529c = z;
            this.f2530d = z2;
        }
    }

    public static class e {
        public final SparseIntArray a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2531b;

        public e(String str, int i, boolean z, SparseIntArray sparseIntArray, int i2, String str2, boolean z2) {
            this.a = sparseIntArray;
            this.f2531b = z2;
        }
    }

    public static class f {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f2533c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2534d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2535e;

        public f(String str, int i, int i2, int i3, int i4, String str2, int i5, boolean z) {
            this.a = i2;
            this.f2532b = i3;
            this.f2533c = str2;
            this.f2534d = z;
            this.f2535e = i5;
        }
    }

    public static class g {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2537c;

        public g(String str, int i, String str2, String str3, boolean z) {
            this.f2536b = str2;
            this.f2537c = z;
        }
    }

    public static int a() {
        int i2 = a;
        if (i2 < 59) {
            int[] iArr = f2517c;
            a = i2 + 1;
            return iArr[i2];
        }
        int i3 = f2516b;
        f2516b = i3 + 1;
        return i3;
    }

    public static Drawable a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f2519e.s);
        sb.append("/images/");
        String strA = d.a.a.a.a.a(sb, f2519e.f1837c, "/", str);
        if (d.a.a.a.a.b(strA)) {
            return Drawable.createFromPath(strA);
        }
        return null;
    }

    public static void a(GameActivity gameActivity, MenuItem menuItem) {
        String str;
        String strB;
        String string;
        e eVar;
        SparseIntArray sparseIntArray;
        e eVar2;
        SparseIntArray sparseIntArray2;
        int iIndexOfKey;
        int itemId = menuItem.getItemId();
        String str2 = h.get(itemId, null);
        if (str2 == null) {
            return;
        }
        if (str2.equals("MenuItem")) {
            String str3 = i.get(itemId, null);
            if (b(str3) == null) {
                return;
            }
            EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(1, str3, 0, null, null);
            return;
        }
        if (str2.equals("MenuGroup")) {
            String str4 = i.get(itemId, null);
            String strB2 = b(str4);
            if (strB2 == null || (sparseIntArray2 = (eVar2 = j.get(strB2)).a) == null || (iIndexOfKey = sparseIntArray2.indexOfKey(itemId)) < 0) {
                return;
            }
            menuItem.setChecked(true);
            if (eVar2.f2531b) {
                d.a.a.a.a.a(f.x0, strB2, iIndexOfKey);
            }
            EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(2, str4, iIndexOfKey, null, null);
            return;
        }
        if (str2.equals("MenuGroupMultiSelect")) {
            String str5 = i.get(itemId, null);
            String strB3 = b(str5);
            if (strB3 == null || (sparseIntArray = (eVar = j.get(strB3)).a) == null) {
                return;
            }
            if (menuItem.isChecked()) {
                menuItem.setChecked(false);
            } else {
                menuItem.setChecked(true);
            }
            int size = sparseIntArray.size();
            if (size > 1024) {
                return;
            }
            boolean[] zArr = new boolean[size];
            ArrayList arrayList = new ArrayList();
            if (g == null) {
                return;
            }
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem menuItemFindItem = g.findItem(sparseIntArray.keyAt(i2));
                if (menuItemFindItem != null && menuItemFindItem.isChecked()) {
                    arrayList.add("" + i2);
                    zArr[i2] = true;
                }
            }
            String strJoin = TextUtils.join(",", arrayList);
            if (eVar.f2531b) {
                d.a.a.a.a.a(f.x0, strB3, strJoin);
            }
            EmuFunctionJni.CB015000AC099BCB5F4D4B943346E11458(3, str5, 0, null, zArr);
            return;
        }
        if (str2.equals("MenuFile")) {
            String str6 = i.get(itemId, null);
            String strB4 = b(str6);
            if (strB4 == null) {
                return;
            }
            C0096d c0096d = k.get(strB4);
            String str7 = c0096d.a;
            EmuFunction.getGameActivity().N = true;
            EmuFunction.pauseEmulator();
            a(new File(str7), gameActivity, menuItem.getTitle().toString(), c0096d, str6, strB4);
            return;
        }
        if (str2.equals("MenuText")) {
            String str8 = i.get(itemId, null);
            String strB5 = b(str8);
            if (strB5 == null) {
                return;
            }
            g gVar = l.get(strB5);
            EmuFunction.getGameActivity().N = true;
            EmuFunction.pauseEmulator();
            o.a(f2518d, menuItem.getTitle(), (CharSequence) null, (CharSequence) f.b(gVar.f2536b), 1, false, (j1) new a(gVar, strB5, str8));
            return;
        }
        if (!str2.equals("MenuSeekBar") || (strB = b((str = i.get(itemId, null)))) == null) {
            return;
        }
        f fVar = m.get(strB);
        EmuFunction.getGameActivity().N = true;
        EmuFunction.pauseEmulator();
        CharSequence title = menuItem.getTitle();
        String str9 = fVar.f2533c;
        if (str9 == null || str9.equals("%")) {
            string = "%1$d %%";
        } else {
            StringBuilder sbA = d.a.a.a.a.a("%1$d ");
            sbA.append(fVar.f2533c);
            string = sbA.toString();
        }
        o.a(f2518d, title, string, fVar.f2535e, fVar.a, fVar.f2532b, new b(fVar, strB, str));
    }

    public static void a(File file, GameActivity gameActivity, String str, C0096d c0096d, String str2, String str3) {
        o.a(f2518d, str, null, file, true, true, true, false, null, new c(c0096d, str3, str2, gameActivity, str));
    }

    public static boolean a(Context context, AppData appData, UserPrefs userPrefs, Menu menu) {
        String str;
        String str2;
        String str3;
        String str4;
        Menu menu2;
        HashMap map;
        String str5;
        String str6;
        String str7;
        HashMap map2;
        Menu menu3 = menu;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        h.clear();
        i.clear();
        j.clear();
        k.clear();
        l.clear();
        m.clear();
        a = 0;
        f2516b = f2517c[59] + 1000;
        f2518d = context;
        f2519e = appData;
        f = userPrefs;
        g = menu3;
        String str8 = "/";
        String strA = d.a.a.a.a.a(new StringBuilder(), appData.r, "/", "menu.cfg");
        File file = new File(strA);
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        HashMap map3 = new HashMap();
        map3.put("menuCheats", Integer.valueOf(R.drawable.ic_cheat));
        map3.put("menuReset", Integer.valueOf(R.drawable.ic_action_replay));
        map3.put("menuSelectCDImage", Integer.valueOf(R.drawable.ic_disk_select));
        map3.put("menuNextMultiDisk", Integer.valueOf(R.drawable.ic_disk_next));
        map3.put("menuPrevMultiDisk", Integer.valueOf(R.drawable.ic_disk_prev));
        map3.put("shared_solarSensorLevel", Integer.valueOf(R.drawable.ic_wb_sunny));
        Iterator<d.c.a.s0.b.c> it = new d.c.a.s0.b(strA).f2602c.iterator();
        while (it.hasNext()) {
            d.c.a.s0.b.c next = it.next();
            String str9 = next.a;
            if (str9.equals("MenuItem")) {
                String strA2 = next.a(TransferTable.COLUMN_KEY);
                b(strA2);
                String strB = f.b(next.a("title"));
                Drawable drawableA = a(next.a("icon"));
                int iC = c(next.a("showAsAction"));
                int iA = a();
                MenuItem menuItemAdd = menu3.add(0, iA, 0, strB);
                if (AppData.D) {
                    menuItemAdd.setShowAsAction(iC);
                }
                if (drawableA != null) {
                    menuItemAdd.setIcon(drawableA);
                } else if (map3.get(strA2) != null) {
                    menuItemAdd.setIcon(((Integer) map3.get(strA2)).intValue());
                }
                h.put(iA, "MenuItem");
                i.put(iA, strA2);
            }
            if (str9.equals("MenuGroup")) {
                String strA3 = next.a(TransferTable.COLUMN_KEY);
                String strB2 = b(strA3);
                String strB3 = f.b(next.a("title"));
                Drawable drawableA2 = a(next.a("icon"));
                c(next.a("showAsAction"));
                boolean zA = c.h.e.b.a.a(next.a("persistent"), true);
                SubMenu subMenuAddSubMenu = menu3.addSubMenu(strB3);
                subMenuAddSubMenu.setHeaderTitle(strB3);
                if (drawableA2 != null) {
                    subMenuAddSubMenu.setIcon(drawableA2);
                } else if (map3.get(strA3) != null) {
                    subMenuAddSubMenu.setIcon(((Integer) map3.get(strA3)).intValue());
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                String[] strArrSplit = next.a("entries").split(",");
                int length = strArrSplit.length;
                String[] strArr = new String[length];
                int iB = c.h.e.b.a.b(next.a("checked"), 0);
                if (zA) {
                    iB = f.a(strB2, iB);
                }
                if (iB > length) {
                    iB = 0;
                }
                int i2 = 0;
                while (i2 < length) {
                    int i3 = length;
                    String str10 = strB2;
                    strArr[i2] = f.b(strArrSplit[i2]);
                    int iA2 = a();
                    String[] strArr2 = strArr;
                    MenuItem menuItemAdd2 = subMenuAddSubMenu.add(0, iA2, 0, strArr[i2]);
                    menuItemAdd2.setCheckable(true);
                    if (iB == i2) {
                        menuItemAdd2.setChecked(true);
                    }
                    sparseIntArray.put(iA2, i2);
                    h.put(iA2, "MenuGroup");
                    i.put(iA2, strA3);
                    i2++;
                    length = i3;
                    strB2 = str10;
                    strArr = strArr2;
                }
                subMenuAddSubMenu.setGroupCheckable(0, true, true);
                j.put(strB2, new e(strA3, 0, true, sparseIntArray, iB, null, zA));
            }
            if (str9.equals("MenuGroupMultiSelect")) {
                str2 = TransferTable.COLUMN_KEY;
                String strA4 = next.a(str2);
                String strB4 = b(strA4);
                String strB5 = f.b(next.a("title"));
                Drawable drawableA3 = a(next.a("icon"));
                c(next.a("showAsAction"));
                str = "";
                boolean zA2 = c.h.e.b.a.a(next.a("persistent"), true);
                SubMenu subMenuAddSubMenu2 = menu3.addSubMenu(strB5);
                subMenuAddSubMenu2.setHeaderTitle(strB5);
                if (drawableA3 != null) {
                    subMenuAddSubMenu2.setIcon(drawableA3);
                } else if (map3.get(strA4) != null) {
                    subMenuAddSubMenu2.setIcon(((Integer) map3.get(strA4)).intValue());
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArrSplit2 = next.a("entries").split(",");
                int length2 = strArrSplit2.length;
                String[] strArr3 = new String[length2];
                String strA5 = next.a("checked");
                if (strA5 == null) {
                    strA5 = str;
                }
                str4 = "showAsAction";
                if (zA2) {
                    strA5 = f.b(strB4, strA5);
                }
                String[] strArrSplit3 = strA5.split(",");
                boolean[] zArr = new boolean[strArrSplit2.length];
                int length3 = strArrSplit3.length;
                int i4 = 0;
                while (i4 < length3) {
                    int i5 = length3;
                    String[] strArr4 = strArrSplit3;
                    int iB2 = c.h.e.b.a.b(strArrSplit3[i4], -1);
                    if (iB2 >= 0 && iB2 < strArrSplit2.length) {
                        zArr[iB2] = true;
                    }
                    i4++;
                    length3 = i5;
                    strArrSplit3 = strArr4;
                }
                int i6 = 0;
                while (i6 < length2) {
                    strArr3[i6] = f.b(strArrSplit2[i6]);
                    int iA3 = a();
                    String str11 = strArr3[i6];
                    String[] strArr5 = strArr3;
                    boolean z = false;
                    MenuItem menuItemAdd3 = subMenuAddSubMenu2.add(0, iA3, 0, str11);
                    if (zArr[i6]) {
                        z = true;
                    }
                    menuItemAdd3.setChecked(z);
                    sparseIntArray2.put(iA3, i6);
                    h.put(iA3, "MenuGroupMultiSelect");
                    i.put(iA3, strA4);
                    i6++;
                    strArr3 = strArr5;
                }
                subMenuAddSubMenu2.setGroupCheckable(0, true, false);
                str3 = "persistent";
                j.put(strB4, new e(strA4, 0, false, sparseIntArray2, 0, strA5, zA2));
            } else {
                str = "";
                str2 = r13;
                str3 = r14;
            }
            if (str9.equals("MenuFile")) {
                String strA6 = next.a(str2);
                String strB6 = b(strA6);
                str6 = "title";
                String strB7 = f.b(next.a(str6));
                Drawable drawableA4 = a(next.a("icon"));
                String str12 = str4;
                int iC2 = c(next.a(str12));
                boolean zA3 = c.h.e.b.a.a(next.a(str3), true);
                boolean zA4 = c.h.e.b.a.a(next.a("isRom"), false);
                next.a("parent");
                String strA7 = next.a("path");
                String strA8 = next.a(TransferTable.COLUMN_FILE);
                if (strA8 == null) {
                    strA8 = str;
                }
                String strK = f.k();
                str7 = "icon";
                d.c.a.o0.c cVar = cVarS;
                if (TextUtils.isEmpty(strK)) {
                    strK = cVar.d(context);
                }
                String strA9 = strK;
                cVarS = cVar;
                String str13 = str8;
                if (!TextUtils.isEmpty(strA7)) {
                    strA9 = d.a.a.a.a.a(strA9, str13, strA7);
                }
                String str14 = strA9;
                String strB8 = zA3 ? f.b(strB6, strA8) : str;
                int iA4 = a();
                str8 = str13;
                menu2 = menu;
                MenuItem menuItemAdd4 = menu2.add(0, iA4, 0, strB7);
                if (AppData.D) {
                    menuItemAdd4.setShowAsAction(iC2);
                }
                if (drawableA4 != null) {
                    menuItemAdd4.setIcon(drawableA4);
                    map2 = map3;
                } else {
                    map2 = map3;
                    if (map2.get(strA6) != null) {
                        menuItemAdd4.setIcon(((Integer) map2.get(strA6)).intValue());
                    }
                }
                h.put(iA4, "MenuFile");
                i.put(iA4, strA6);
                map = map2;
                str5 = str12;
                k.put(strB6, new C0096d(strA6, iA4, str14, strB8, zA3, zA4));
            } else {
                menu2 = menu;
                map = map3;
                str5 = str4;
                str6 = r12;
            }
            if (str9.equals("MenuText")) {
                String strA10 = next.a(str2);
                String strB9 = b(strA10);
                String strB10 = f.b(next.a(str6));
                String str15 = str7;
                Drawable drawableA5 = a(next.a(str15));
                int iC3 = c(next.a(str5));
                boolean zA5 = c.h.e.b.a.a(next.a(str3), true);
                String strA11 = next.a("hint");
                if (strA11 == null) {
                    strA11 = str;
                }
                String strB11 = zA5 ? f.b(strB9, strA11) : strA11;
                str7 = str15;
                int iA5 = a();
                MenuItem menuItemAdd5 = menu2.add(0, iA5, 0, strB10);
                if (AppData.D) {
                    menuItemAdd5.setShowAsAction(iC3);
                }
                if (drawableA5 != null) {
                    menuItemAdd5.setIcon(drawableA5);
                } else if (map.get(strA10) != null) {
                    menuItemAdd5.setIcon(((Integer) map.get(strA10)).intValue());
                }
                h.put(iA5, "MenuText");
                i.put(iA5, strA10);
                l.put(strB9, new g(strA10, iA5, strA11, strB11, zA5));
            }
            if (str9.equals("MenuSeekBar")) {
                String strA12 = next.a(str2);
                String strB12 = b(strA12);
                String strB13 = f.b(next.a(str6));
                Drawable drawableA6 = a(next.a(str7));
                int iC4 = c(next.a(str5));
                boolean zA6 = c.h.e.b.a.a(next.a(str3), true);
                String strA13 = next.a("unit");
                String str16 = strA13 == null ? str : strA13;
                int iB3 = c.h.e.b.a.b(next.a("min"), 0);
                int iB4 = c.h.e.b.a.b(next.a("max"), 100);
                int iB5 = c.h.e.b.a.b(next.a("step"), 1);
                int iB6 = c.h.e.b.a.b(next.a("value"), 0);
                if (zA6) {
                    iB6 = f.a(strB12, iB6);
                }
                int i7 = iB6;
                int iA6 = a();
                MenuItem menuItemAdd6 = menu2.add(0, iA6, 0, strB13);
                if (AppData.D) {
                    menuItemAdd6.setShowAsAction(iC4);
                }
                if (drawableA6 != null) {
                    menuItemAdd6.setIcon(drawableA6);
                } else if (map.get(strA12) != null) {
                    menuItemAdd6.setIcon(((Integer) map.get(strA12)).intValue());
                }
                h.put(iA6, "MenuSeekBar");
                i.put(iA6, strA12);
                m.put(strB12, new f(strA12, iA6, iB3, iB4, iB5, str16, i7, zA6));
            }
            it = it;
            str8 = str8;
            map3 = map;
            menu3 = menu2;
            cVarS = cVarS;
        }
        return true;
    }

    public static boolean a(MenuItem menuItem, String str, String str2) {
        int itemId;
        String str3;
        String str4;
        return (h == null || (str3 = h.get((itemId = menuItem.getItemId()), null)) == null || !str3.equals(str) || (str4 = i.get(itemId, null)) == null || !str4.equals(str2)) ? false : true;
    }

    public static String b(String str) {
        StringBuilder sb;
        String str2;
        if (str == null) {
            return null;
        }
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        if (str.startsWith("shared_")) {
            sb = new StringBuilder();
            sb.append(cVarS.f());
            str2 = "_";
        } else {
            sb = new StringBuilder();
            sb.append(cVarS.f());
            str2 = "_CustomMenu";
        }
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    @TargetApi(14)
    public static int c(String str) {
        if (str == null || !AppData.D) {
            return 0;
        }
        int i2 = 0;
        for (String str2 : str.split(",")) {
            if (str2 != null && str2.equals("ifRom")) {
                i2 |= 1;
            }
            if (str2 != null && str2.equals("withText")) {
                i2 |= 4;
            }
            if (str2 != null && str2.equals("always")) {
                i2 |= 2;
            }
            if (str2 != null && str2.equals("collapse") && AppData.G) {
                i2 |= 8;
            }
        }
        return i2;
    }
}
