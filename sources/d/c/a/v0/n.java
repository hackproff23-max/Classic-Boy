package d.c.a.v0;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.RuntimeHttpUtils;
import com.portableandroid.classicboy.EmuFunction;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import com.portableandroid.classicboy.util.ArchiveInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class n {
    public static final ArrayList<String> w;
    public Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UserPrefs f2727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f2728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f2729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2730e;
    public ArchiveInfo f;
    public long g;
    public long h;
    public long i;
    public long j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public String p;
    public String q;
    public boolean r;
    public boolean s;
    public AlertDialog t;
    public int u;
    public String v;

    public class a implements d1 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public void a(String str, int i) {
            if (i == -1) {
                n nVar = n.this;
                if (nVar.f2730e) {
                    str = d.a.a.a.a.a(new StringBuilder(), this.a, "/", str);
                }
                nVar.p = str;
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2732b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ((Activity) n.this.a).getWindow().setFlags(128, 128);
            }
        }

        /* JADX INFO: renamed from: d.c.a.v0.n$b$b, reason: collision with other inner class name */
        public class RunnableC0101b implements Runnable {
            public RunnableC0101b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ((Activity) n.this.a).getWindow().clearFlags(128);
            }
        }

        public class c implements Runnable {

            public class a implements c1 {
                public a() {
                }

                @Override // d.c.a.v0.c1
                public void a() {
                    n.this.t.dismiss();
                    EmuFunction.setOnExtractorCallbackListener(null);
                    n nVar = n.this;
                    if (nVar.k != 1 || nVar.p == null || !new File(n.this.p).exists()) {
                        n nVar2 = n.this;
                        d dVar = nVar2.f2729d;
                        if (dVar != null) {
                            dVar.a(nVar2.v, true);
                        }
                        Log.i(EmuFunctionJni.LOG_TAG, "Extractor success!");
                        return;
                    }
                    boolean zIsDirectory = new File(n.this.p).isDirectory();
                    n nVar3 = n.this;
                    d dVar2 = nVar3.f2729d;
                    if (dVar2 != null) {
                        dVar2.a(nVar3.p, zIsDirectory);
                    }
                }
            }

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                n nVar = n.this;
                if (nVar.p != null && nVar.s && nVar.f2727b != null) {
                    n.this.t.setMessage(nVar.a.getString(R.string.fileExtractor_associate));
                    String name = n.this.f2728c.getName();
                    String name2 = new File(n.this.p).getName();
                    StringBuilder sb = new StringBuilder();
                    d.a.a.a.a.a(sb, n.this.f2727b.K0, "/", name, InstructionFileId.DOT);
                    String strA = d.a.a.a.a.a(sb, n.this.f2727b.R0, ".sta");
                    File file = new File(strA);
                    File file2 = new File(d.a.a.a.a.b(strA, ".png"));
                    if (file.isFile() && file.exists()) {
                        StringBuilder sb2 = new StringBuilder();
                        d.a.a.a.a.a(sb2, n.this.f2727b.K0, "/", name2, InstructionFileId.DOT);
                        String strA2 = d.a.a.a.a.a(sb2, n.this.f2727b.R0, ".sta");
                        File file3 = new File(strA2);
                        File file4 = new File(d.a.a.a.a.b(strA2, ".png"));
                        if (!file3.exists()) {
                            c.h.e.b.a.a(file, file3);
                            c.h.e.b.a.a(file2, file4);
                        }
                    }
                    String str = n.this.f2727b.J0;
                    for (int i = 0; i < 10; i++) {
                        String str2 = str + "/" + name + InstructionFileId.DOT + n.this.f2727b.R0 + ".sta" + i;
                        File file5 = new File(str2);
                        File file6 = new File(d.a.a.a.a.b(str2, ".png"));
                        if (file5.isFile() && file5.exists()) {
                            String str3 = str + "/" + name2 + InstructionFileId.DOT + n.this.f2727b.R0 + ".sta" + i;
                            File file7 = new File(str3);
                            File file8 = new File(d.a.a.a.a.b(str3, ".png"));
                            if (!file7.exists()) {
                                c.h.e.b.a.a(file5, file7);
                                c.h.e.b.a.a(file6, file8);
                            }
                        }
                    }
                }
                n nVar2 = n.this;
                if (nVar2.u == 65536) {
                    d.b.a.a.b.l.o.b(n.this.a, nVar2.a.getString(R.string.warning_title), n.this.a.getString(R.string.fileExtractor_warnMessage), new a());
                    return;
                }
                nVar2.t.dismiss();
                EmuFunction.setOnExtractorCallbackListener(null);
                n nVar3 = n.this;
                if (nVar3.k != 1 || nVar3.p == null || !new File(n.this.p).exists()) {
                    n nVar4 = n.this;
                    d dVar = nVar4.f2729d;
                    if (dVar != null) {
                        dVar.a(nVar4.v, true);
                    }
                    g.b();
                    return;
                }
                boolean zIsDirectory = new File(n.this.p).isDirectory();
                n nVar5 = n.this;
                d dVar2 = nVar5.f2729d;
                if (dVar2 != null) {
                    dVar2.a(nVar5.p, zIsDirectory);
                }
            }
        }

        public b(String str) {
            this.f2732b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            n nVar;
            String str;
            n nVar2 = n.this;
            nVar2.r = true;
            ((Activity) nVar2.a).runOnUiThread(new a());
            n nVar3 = n.this;
            if (nVar3.f2730e) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                n nVar4 = n.this;
                nVar4.u = n.a(nVar4.a, nVar4.f2728c.getAbsolutePath(), this.f2732b, null, true, 0);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sbA = d.a.a.a.a.a("Extracting Time = ");
                sbA.append(jCurrentTimeMillis2 / 1000);
                sbA.append(" seconds");
                Log.i(EmuFunctionJni.LOG_TAG, sbA.toString());
                n nVar5 = n.this;
                if (nVar5.u == 0) {
                    if (TextUtils.isEmpty(nVar5.f.getTopDir())) {
                        nVar = n.this;
                        str = this.f2732b;
                    } else {
                        nVar = n.this;
                        str = this.f2732b + "/" + n.this.f.getTopDir();
                    }
                    nVar.v = str;
                }
            } else {
                int[] iArr = new int[2];
                nVar3.v = EmuFunctionJni.CB4FECC207EAA50F8AD5823AD1DFEF61EE(nVar3.f2728c.getAbsolutePath(), this.f2732b, n.this.k, iArr);
                n.this.u = iArr[0];
                g.b();
            }
            ((Activity) n.this.a).runOnUiThread(new RunnableC0101b());
            n nVar6 = n.this;
            nVar6.r = false;
            q1.c((Activity) nVar6.a);
            int i = n.this.u;
            if (i == 0 || i == 65536) {
                ((Activity) n.this.a).runOnUiThread(new c());
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Runnable f2737b;

        public c(n nVar, Runnable runnable) {
            this.f2737b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            new Thread(this.f2737b, "ExtractorThread").start();
        }
    }

    public interface d {
        void a(String str, boolean z);
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        w = arrayList;
        arrayList.add(".7z");
        w.add(".arc");
        w.add(".arj");
        w.add(".bz2");
        w.add(".cab");
        w.add(".dmg");
        w.add(".gz");
        w.add(".lha");
        w.add(".lz");
        w.add(".lzh");
        w.add(".lzma");
        w.add(".lzo");
        w.add(".lzx");
        w.add(".pea");
        w.add(".rar");
        w.add(".sit");
        w.add(".sitx");
        w.add(".tgz");
        w.add(".tlz");
        w.add(".z");
        w.add(".zip");
        w.add(".zoo");
        w.add(".jar");
        w.add(".xpi");
        w.add(".r00");
        w.add(".bzip2");
        w.add(".tbz2");
        w.add(".tbz");
    }

    public n(Context context, UserPrefs userPrefs, File file, boolean z) {
        int iLastIndexOf;
        this.a = context;
        this.f2727b = userPrefs;
        this.f2728c = file;
        this.s = z;
        String name = file.getName();
        this.i = 0L;
        this.h = -1L;
        this.g = file.length();
        this.k = 0;
        this.l = 0;
        this.m = false;
        this.u = 0;
        this.n = false;
        this.o = true;
        this.v = null;
        this.f2730e = true;
        int iLastIndexOf2 = name.lastIndexOf(46);
        if (iLastIndexOf2 > 0) {
            String strSubstring = name.toLowerCase(Locale.US).substring(iLastIndexOf2);
            Iterator<String> it = w.iterator();
            while (it.hasNext()) {
                if (it.next().equals(strSubstring)) {
                    if (!strSubstring.equals(".zip")) {
                        if (strSubstring.equals(".rar")) {
                        }
                        this.m = true;
                        break;
                    }
                    this.n = true;
                    this.o = false;
                    this.m = true;
                    break;
                }
            }
        }
        if (this.m) {
            if (this.f2730e) {
                ArchiveInfo archiveInfoA = a(context, this.f2728c.getAbsolutePath());
                this.f = archiveInfoA;
                int result = archiveInfoA.getResult();
                if (result == 0) {
                    String firstTarget = this.f.getFirstTarget();
                    if (!TextUtils.isEmpty(firstTarget) && (iLastIndexOf = firstTarget.lastIndexOf(InstructionFileId.DOT)) > 0) {
                        this.q = firstTarget.substring(iLastIndexOf).toLowerCase(Locale.US);
                    }
                    this.k = this.f.getFileNumber();
                    this.i = this.f.getTotalSize();
                    this.l = this.f.getTargetNumber();
                    this.j = 0L;
                    return;
                }
                this.u = result;
                g.a("CBLOG_ERROR", "p7z command error! ret = " + result);
                g.a("CBLOG_ERROR", "Error message: " + this.f.getResultMessage());
            } else {
                int[] iArr = new int[4];
                this.q = EmuFunctionJni.CB916AB11B2C2CD2B5A9D1B5BD330C54A1(this.f2728c.getAbsolutePath(), iArr, true);
                int i = iArr[3];
                g.b();
                if (i == 0 && iArr[0] != 0 && iArr[1] != 0) {
                    this.k = iArr[0];
                    long j = iArr[1];
                    this.i = j;
                    this.j = j;
                    this.l = iArr[2];
                    return;
                }
            }
            this.m = false;
        }
    }

    public static int a(Context context, String str, String str2) {
        String strH = AppData.h(context);
        if (strH == null) {
            return -2;
        }
        String strB = d.a.a.a.a.b(strH, "/7z");
        new File(strB).mkdirs();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strB);
        arrayList.add("a");
        arrayList.add("-tzip");
        arrayList.add("-ba");
        arrayList.add("-bso0");
        arrayList.add("-bse0");
        arrayList.add("-bsp0");
        arrayList.add(str2);
        arrayList.add(str + "/");
        TextUtils.join(RuntimeHttpUtils.SPACE, arrayList.toArray());
        g.b();
        return EmuFunctionJni.CBDF4D2E4D3353F4C59B158F74255EBAA8(arrayList.toArray()).getResult();
    }

    public static int a(Context context, String str, String str2, ArchiveInfo archiveInfo, boolean z, int i) {
        String strH = AppData.h(context);
        if (strH == null) {
            return -2;
        }
        String strB = d.a.a.a.a.b(strH, "/7z");
        new File(strB).mkdirs();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strB);
        arrayList.add(z ? "x" : "e");
        arrayList.add("-ba");
        arrayList.add("-bso0");
        arrayList.add("-bse0");
        arrayList.add("-bsp0");
        if (i != 0) {
            arrayList.add("-bks" + i);
        }
        arrayList.add(str);
        arrayList.add("-o" + str2);
        if (archiveInfo != null) {
            Log.i(EmuFunctionJni.LOG_TAG, "------------- Extractor List ---------------");
            for (ArchiveInfo.a aVar : archiveInfo.itemList) {
                if (aVar.f1860d) {
                    arrayList.add(aVar.a);
                    Log.i(EmuFunctionJni.LOG_TAG, ">> " + aVar.a);
                }
            }
            Log.i(EmuFunctionJni.LOG_TAG, "---------------------------------------");
            Log.i(EmuFunctionJni.LOG_TAG, "7z CMMD:" + TextUtils.join(RuntimeHttpUtils.SPACE, arrayList.toArray()));
        }
        return EmuFunctionJni.CBDF4D2E4D3353F4C59B158F74255EBAA8(arrayList.toArray()).getResult();
    }

    public static ArchiveInfo a(Context context, String str) {
        String strH = AppData.h(context);
        if (strH == null) {
            return null;
        }
        String strB = d.a.a.a.a.b(strH, "/7z");
        new File(strB).mkdirs();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strB);
        arrayList.add("l");
        arrayList.add("-ba");
        arrayList.add("-bso0");
        arrayList.add("-bse0");
        arrayList.add("-bsp0");
        arrayList.add(str);
        return EmuFunctionJni.CBDF4D2E4D3353F4C59B158F74255EBAA8(arrayList.toArray());
    }

    public static boolean a(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return false;
        }
        String strSubstring = str.toLowerCase(Locale.US).substring(iLastIndexOf);
        Iterator<String> it = w.iterator();
        while (it.hasNext()) {
            if (it.next().equals(strSubstring)) {
                return true;
            }
        }
        return false;
    }

    public static int e() {
        return EmuFunctionJni.CBBC3B02F2FC402ACD32C85CE3F0A9F9D6(2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public int a(d dVar) {
        String parent;
        if (!this.m) {
            this.u = 2;
            return 2;
        }
        q1.b((Activity) this.a);
        this.f2729d = dVar;
        if (this.k != 1) {
            if (this.f2730e ? !this.f.ifHasTopDir() : this.f2727b.h0) {
                String name = this.f2728c.getName();
                int iLastIndexOf = name.lastIndexOf(InstructionFileId.DOT);
                if (iLastIndexOf > 0) {
                    parent = this.f2728c.getParent() + "/" + name.substring(0, iLastIndexOf);
                } else {
                    parent = this.f2728c.getParent() + "/" + name;
                }
                File file = new File(parent);
                if (!file.exists() || !file.isDirectory()) {
                    boolean zMkdirs = file.mkdirs();
                    if (!this.f2730e && !zMkdirs) {
                        return 1;
                    }
                }
            } else {
                parent = this.f2728c.getParent();
            }
        } else {
            parent = this.f2728c.getParent();
        }
        String str = parent;
        Context context = this.a;
        if (context != null) {
            String string = context.getString(R.string.fileExtractor_title);
            String string2 = this.a.getString(R.string.fileExtractor_message);
            Context context2 = this.a;
            int i = this.k;
            a aVar = new a(str);
            View viewInflate = ((LayoutInflater) context2.getSystemService("layout_inflater")).inflate(R.layout.extractor_progress, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.textFileName);
            ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.progressFile);
            ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(R.id.progressTotal);
            y0 y0Var = new y0(5, null);
            if (this.f2730e) {
                progressBar.setVisibility(8);
                progressBar2.setMax(100);
            } else {
                if (i == 1) {
                    progressBar2.setVisibility(8);
                }
                if (i > 1) {
                    progressBar2.setMax(i);
                }
            }
            d.b.a.a.b.l.o.f1947d = null;
            AlertDialog alertDialogCreate = new AlertDialog.Builder(context2).setTitle(string).setMessage(string2).setCancelable(false).setNegativeButton(context2.getString(android.R.string.cancel), new f0(aVar, context2)).setView(viewInflate).create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            EmuFunction.setOnExtractorCallbackListener(new g0(context2, textView, this, progressBar, i, progressBar2, aVar, alertDialogCreate, y0Var));
            alertDialogCreate.show();
            this.t = alertDialogCreate;
        }
        new Handler().postDelayed(new c(this, new b(str)), 500L);
        return 0;
    }

    public final long a() {
        if (this.h <= 0) {
            this.h = this.f2728c.getFreeSpace();
        }
        return this.h;
    }

    public String a(String str, ArrayList<String> arrayList, boolean z) {
        String str2;
        File file;
        if (this.f.getItemList() == null || str == null || this.f.getFileNumber() == 0) {
            str2 = "runAsRom: empty archive or parameters error!";
        } else {
            String strGuessFirstTarget = this.f.guessFirstTarget(arrayList);
            if (strGuessFirstTarget == null) {
                str2 = "runAsRom: error! target not found";
            } else if (this.f.selectItem(strGuessFirstTarget, true) == -1) {
                str2 = "runAsRom: error! target index not found";
            } else if (a(this.a, this.f2728c.getAbsolutePath(), str, this.f, z, 0) != 0) {
                str2 = "runAsRom: new7z command error!";
            } else {
                if (z) {
                    file = new File(d.a.a.a.a.a(str, "/", strGuessFirstTarget));
                } else {
                    StringBuilder sbA = d.a.a.a.a.a(str, "/");
                    sbA.append(new File(strGuessFirstTarget).getName());
                    file = new File(sbA.toString());
                }
                if (file.exists()) {
                    return file.getAbsolutePath();
                }
                str2 = "runAsRom: new7z command fail!";
            }
        }
        Log.e(EmuFunctionJni.LOG_TAG, str2);
        return null;
    }

    public String b() {
        long jA = a();
        int i = (int) (jA / 1000000);
        int i2 = (int) ((jA % 1000000) / 1000);
        int i3 = (int) (jA % 1000);
        if (i != 0) {
            return "" + i + "M ";
        }
        if (i2 != 0) {
            return "" + i2 + "K ";
        }
        if (i3 == 0) {
            return TextUtils.isEmpty("") ? "0 " : "";
        }
        return "" + i3 + RuntimeHttpUtils.SPACE;
    }

    public String c() {
        long j = this.i;
        long j2 = j / 1000000;
        long j3 = (j % 1000000) / 1000;
        long j4 = j % 1000;
        if (j2 != 0) {
            return "" + j2 + "M ";
        }
        if (j3 != 0) {
            return "" + j3 + "K ";
        }
        if (j4 == 0) {
            return TextUtils.isEmpty("") ? "0 " : "";
        }
        return "" + j4 + RuntimeHttpUtils.SPACE;
    }

    public boolean d() {
        boolean z;
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        long jA = a();
        if (jA < 3145728) {
            cVarS.a(this.a);
            jA = a();
            if (jA < 3145728) {
                return false;
            }
            z = true;
        } else {
            z = false;
        }
        if (jA - 3145728 >= this.j) {
            return true;
        }
        if (z) {
            return false;
        }
        cVarS.a(this.a);
        return a() - 3145728 >= this.j;
    }
}
