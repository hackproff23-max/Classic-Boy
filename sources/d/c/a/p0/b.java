package d.c.a.p0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.amazonaws.util.RuntimeHttpUtils;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.v0.a0;
import d.c.a.v0.b1;
import d.c.a.v0.q1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UserPrefs f2545b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppData f2548e;
    public boolean f;
    public final boolean g;
    public e h;
    public File i;
    public File j;
    public File k;
    public File l;
    public File m;
    public File n;
    public File o;
    public boolean p;
    public ResourceBundle q;
    public d r;
    public d.c.a.m0.b s;
    public int x;
    public ArrayList<h> t = new ArrayList<>();
    public ArrayList<h> u = new ArrayList<>();
    public ArrayList<String> v = new ArrayList<>();
    public ArrayList<String> w = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d.c.a.o0.c f2546c = d.c.a.o0.c.s();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d.c.a.s0.a f2547d = d.c.a.s0.a.a();

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2549b;

        public a(String str) {
            this.f2549b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = b.this.a;
            o.b((Activity) context, context.getString(R.string.title_failure), b.this.a.getString(R.string.confirmPluginAppVerError, this.f2549b), null);
        }
    }

    /* JADX INFO: renamed from: d.c.a.p0.b$b, reason: collision with other inner class name */
    public class RunnableC0097b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ File f2552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f2553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f2554e;

        /* JADX INFO: renamed from: d.c.a.p0.b$b$a */
        public class a implements b1 {
            public a() {
            }

            @Override // d.c.a.v0.b1
            public void a(int i) {
                Context context;
                Activity activity;
                int i2;
                if (i == -1) {
                    RunnableC0097b runnableC0097b = RunnableC0097b.this;
                    b bVar = b.this;
                    File file = runnableC0097b.f2552c;
                    String str = runnableC0097b.f2551b;
                    int i3 = runnableC0097b.f2553d;
                    if (bVar.a(file, str, true, RunnableC0097b.this.f2554e) != 0) {
                        RunnableC0097b runnableC0097b2 = RunnableC0097b.this;
                        Context context2 = b.this.a;
                        a0.a((Activity) context2, context2.getString(R.string.toast_pluginInstallOneFail, runnableC0097b2.f2552c.getName()));
                        return;
                    } else {
                        context = b.this.a;
                        activity = (Activity) context;
                        i2 = R.string.toast_pluginInstallSuccess;
                    }
                } else {
                    context = b.this.a;
                    activity = (Activity) context;
                    i2 = R.string.toast_operationCancelled;
                }
                a0.a(activity, context.getString(i2));
            }
        }

        public RunnableC0097b(String str, File file, int i, boolean z) {
            this.f2551b = str;
            this.f2552c = file;
            this.f2553d = i;
            this.f2554e = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.a(b.this.a, b.this.a.getString(R.string.confirm_title), b.this.a.getString(R.string.cloudVerFail_message, this.f2551b), new a());
        }
    }

    public interface c {
    }

    public static class d {
        public File a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public File f2555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d.c.a.s0.b f2556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList<String> f2557d = new ArrayList<>();

        /* JADX WARN: Code duplicated, block: B:23:0x0063  */
        /* JADX WARN: Code duplicated, block: B:25:0x006d A[LOOP:0: B:24:0x006b->B:25:0x006d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:26:0x0077  */
        /* JADX WARN: Instruction removed from duplicated block: B:23:0x0063, please report this as an issue */
        public d(File file, AppData appData) {
            String strA;
            int i;
            if (file.exists() && file.isFile()) {
                try {
                    File file2 = new File(appData.f1839e);
                    this.f2555b = file2;
                    file2.createNewFile();
                } catch (IOException unused) {
                    this.f2555b = null;
                }
                File file3 = this.f2555b;
                if (file3 != null && file3.exists() && !c.h.e.b.a.a(file, this.f2555b)) {
                    this.f2555b.delete();
                }
                this.a = file;
                d.c.a.s0.b bVar = new d.c.a.s0.b(file.getAbsolutePath());
                this.f2556c = bVar;
                strA = bVar.a("INFO", "emu");
                if (strA != null) {
                    this.f2557d.clear();
                    return;
                }
                for (String str : strA.split(",")) {
                    this.f2557d.add(str);
                }
            }
            try {
                file.createNewFile();
            } catch (IOException unused2) {
                d.c.a.v0.g.a("CBLOG_ERROR", " IOException !");
            }
            this.f2555b = null;
            this.a = file;
            d.c.a.s0.b bVar2 = new d.c.a.s0.b(file.getAbsolutePath());
            this.f2556c = bVar2;
            strA = bVar2.a("INFO", "emu");
            if (strA != null) {
                this.f2557d.clear();
                return;
            }
            while (i < r5) {
                this.f2557d.add(str);
            }
        }

        public boolean a() {
            ArrayList<String> arrayList = this.f2557d;
            this.f2556c.a("INFO", "emu", TextUtils.join(",", (String[]) arrayList.toArray(new String[arrayList.size()])));
            return this.f2556c.b();
        }

        public boolean a(d.c.a.s0.b.c cVar) {
            if (cVar == null) {
                return false;
            }
            String str = cVar.a;
            if (this.f2557d.contains(str)) {
                this.f2556c.b(str);
            } else {
                this.f2557d.add(str);
            }
            return this.f2556c.a(cVar);
        }
    }

    public interface e {
        void a(String str);
    }

    public b(Context context, UserPrefs userPrefs, AppData appData, boolean z) {
        this.a = context;
        this.f2545b = userPrefs;
        this.f2548e = appData;
        this.f = z;
        this.g = this.f2545b.B();
        File file = new File(this.f2548e.f1838d);
        this.f2545b.a(this.g);
        d.c.a.v0.g.b();
        file.getAbsolutePath();
        file.getParentFile().mkdirs();
        this.r = new d(file, this.f2548e);
        this.s = d.c.a.m0.b.c(context);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0284 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TRY_ENTER, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0292 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b0 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02e2 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02f0 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02fa A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0309 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x031b A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x032a  */
    /* JADX WARN: Code duplicated, block: B:125:0x032b A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0333 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0341 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0349 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0364 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x036e A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0390 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x03ab A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x03c7 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03cf A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x03e1 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03ed A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, LOOP:3: B:142:0x03df->B:146:0x03ed, LOOP_END, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x03f5 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0419  */
    /* JADX WARN: Code duplicated, block: B:154:0x0423  */
    /* JADX WARN: Code duplicated, block: B:155:0x0426 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0433  */
    /* JADX WARN: Code duplicated, block: B:158:0x0436  */
    /* JADX WARN: Code duplicated, block: B:162:0x0446  */
    /* JADX WARN: Code duplicated, block: B:163:0x0449  */
    /* JADX WARN: Code duplicated, block: B:166:0x0469 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x046f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0482 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00dc A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fa A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0115  */
    /* JADX WARN: Code duplicated, block: B:48:0x0124 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x013a A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0155 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x017b A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x018b A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x019e A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01b2 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d1 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01dc A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f9 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01fe A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x020a A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0211 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0222 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0229 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x023c A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0243 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x024c A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0256 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0262 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0269 A[Catch: Exception -> 0x04a4, AmazonClientException -> 0x04b1, AmazonServiceException -> 0x04d8, TRY_LEAVE, TryCatch #2 {AmazonServiceException -> 0x04d8, AmazonClientException -> 0x04b1, Exception -> 0x04a4, blocks: (B:3:0x0013, B:6:0x001a, B:9:0x0028, B:11:0x0030, B:13:0x0034, B:16:0x0056, B:18:0x007b, B:20:0x007f, B:27:0x00b8, B:28:0x00bb, B:30:0x00cc, B:32:0x00d5, B:34:0x00dc, B:36:0x00f4, B:38:0x00fa, B:40:0x00fe, B:46:0x0116, B:48:0x0124, B:50:0x0132, B:72:0x01ee, B:74:0x01f9, B:76:0x01fe, B:78:0x020a, B:80:0x0211, B:82:0x0222, B:84:0x0229, B:86:0x023c, B:88:0x0243, B:90:0x024c, B:92:0x0256, B:93:0x0259, B:94:0x025c, B:96:0x0262, B:98:0x0269, B:102:0x0284, B:104:0x028c, B:106:0x0292, B:108:0x02b0, B:109:0x02c7, B:110:0x02cc, B:112:0x02e2, B:114:0x02ea, B:116:0x02f0, B:118:0x02fa, B:120:0x0309, B:121:0x0316, B:131:0x0357, B:170:0x0482, B:122:0x031b, B:125:0x032b, B:127:0x0333, B:128:0x0341, B:130:0x0349, B:133:0x0364, B:135:0x036e, B:136:0x0390, B:138:0x03ab, B:139:0x03c7, B:141:0x03cf, B:143:0x03e1, B:149:0x03f5, B:152:0x041f, B:160:0x043a, B:164:0x044b, B:166:0x0469, B:155:0x0426, B:146:0x03ed, B:171:0x0497, B:52:0x013a, B:54:0x0155, B:56:0x017b, B:57:0x0183, B:59:0x018b, B:60:0x019b, B:62:0x01af, B:63:0x01b2, B:65:0x01ba, B:67:0x01d1, B:69:0x01dc, B:70:0x01e1, B:61:0x019e, B:71:0x01e7, B:21:0x0082, B:23:0x008d, B:25:0x00b4), top: B:183:0x0013 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x02b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:135:0x036e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x03ab, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:149:0x03f5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0155, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0243, please report this as an issue */
    public int a(AsyncTask<Integer, String, Integer> asyncTask) {
        d.c.a.s0.b bVar;
        String strA;
        int iB;
        boolean z;
        String strA2;
        File fileA;
        d.c.a.s0.b bVar2;
        String strA3;
        String[] strArrSplit;
        ArrayList arrayList;
        int i;
        String[] strArr;
        String[] strArrSplit2;
        int length;
        int i2;
        String str;
        String str2;
        String str3;
        int iCbInterfaceVersionGet;
        int length2;
        int i3;
        String str4;
        d.c.a.s0.b.c cVarA;
        int i4;
        String str5;
        int i5;
        int iB2;
        String strA4;
        String strA5;
        int i6;
        String strA6;
        int i7;
        String string;
        String strA7;
        String str6;
        int i8;
        boolean z2;
        boolean z3;
        boolean z4;
        h hVarA;
        String[] strArrSplit3;
        String strD;
        int length3;
        int i9;
        boolean z5;
        int i10;
        StringBuilder sb;
        String str7;
        String string2;
        int iB3;
        GetObjectRequest getObjectRequest;
        File file;
        String str8 = "ver";
        String str9 = ",";
        Log.i(EmuFunctionJni.LOG_TAG, "==================AWS LIST SYNCH=====================");
        try {
            int iC = c();
            if (iC != 0) {
                return iC;
            }
            Log.i(EmuFunctionJni.LOG_TAG, "==================AWS LIST BEGIN=====================");
            AmazonS3Client amazonS3ClientA = f.a(this.f);
            if (amazonS3ClientA == null) {
                return 256;
            }
            if (asyncTask.isCancelled()) {
                d.c.a.v0.g.b();
                return 32;
            }
            this.m = new File(this.j.getAbsoluteFile(), AppData.a("XF1TKm8mUFc", EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B()));
            String str10 = "CBLOG_ERROR";
            if (this.f2545b.y()) {
                d.c.a.v0.g.b();
                amazonS3ClientA.getObject(new GetObjectRequest(this.f2545b.a(this.g), AppData.a("XF1TKm8mUFc", EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B())), this.m);
                if (!this.m.exists()) {
                    d.c.a.v0.g.a("CBLOG_ERROR", "Read info error!");
                    return 2;
                }
            } else {
                d.c.a.v0.g.b();
                if (!this.m.exists()) {
                    d.c.a.v0.g.a(EmuFunctionJni.LOG_TAG, "AWS info not hit, force update...");
                    amazonS3ClientA.getObject(new GetObjectRequest(this.f2545b.a(this.g), AppData.a("XF1TKm8mUFc", EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B())), this.m);
                    if (!this.m.exists()) {
                        d.c.a.v0.g.a("CBLOG_ERROR", "Read info error!");
                        return 2;
                    }
                }
                bVar = new d.c.a.s0.b(this.m.getAbsolutePath());
                strA = bVar.a("INFO", "ver");
                if (strA == null) {
                    d.c.a.v0.g.a("CBLOG_ERROR", "AWS ver not found!");
                    bVar.a();
                    return 2;
                }
                iB = c.h.e.b.a.b(strA, -1);
                if (iB < 0) {
                    d.c.a.v0.g.a("CBLOG_ERROR", "AWS ver error, value=" + iB);
                    bVar.a();
                    return 2;
                }
                if (asyncTask.isCancelled()) {
                    d.c.a.v0.g.b();
                    return 32;
                }
                int iG = this.f2545b.g();
                d.c.a.v0.g.b();
                if (this.f2547d.g && iG == iB) {
                    z = false;
                } else {
                    z = true;
                }
                this.p = z;
                strA2 = bVar.a("INFO", "ctrl");
                if (TextUtils.isEmpty(strA2)) {
                    this.s.a(this.a);
                } else {
                    iB3 = c.h.e.b.a.b(bVar.a("INFO", "ctrlVer"), 0);
                    if (this.g || iB3 != this.f2545b.f()) {
                        this.o = new File(this.j.getAbsoluteFile(), AppData.a("Vl5RayIjUQ", EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B()));
                        if (this.g) {
                            d.c.a.v0.g.b();
                            file = new File(this.f2545b.O0 + "/" + strA2);
                            if (file.exists()) {
                                d.c.a.v0.g.b();
                                c.h.e.b.a.a(file, this.o);
                            }
                            if (!this.o.exists()) {
                                d.c.a.v0.g.b();
                                getObjectRequest = new GetObjectRequest(this.f2545b.a(this.g), strA2);
                            } else if (this.o.exists()) {
                                this.s.a(this.a);
                                if (this.s.a(this.a, this.o.getAbsolutePath())) {
                                    this.s.b(this.a);
                                    if (!this.g) {
                                        this.f2545b.l(iB3);
                                    }
                                }
                                this.o.delete();
                            }
                        } else {
                            d.c.a.v0.g.b();
                            getObjectRequest = new GetObjectRequest(this.f2545b.a(this.g), strA2);
                        }
                        amazonS3ClientA.getObject(getObjectRequest, this.o);
                        if (this.o.exists()) {
                            this.s.a(this.a);
                            if (this.s.a(this.a, this.o.getAbsolutePath())) {
                                this.s.b(this.a);
                                if (!this.g) {
                                    this.f2545b.l(iB3);
                                }
                            }
                            this.o.delete();
                        }
                    }
                }
                bVar.a();
                if (this.s.c() != null) {
                    d.c.a.v0.g.b();
                    return 2;
                }
                fileA = a(b());
                this.n = fileA;
                if (fileA == null) {
                    d.c.a.v0.g.a("CBLOG_ERROR", "update config file error!");
                    return 2;
                }
                bVar2 = new d.c.a.s0.b(fileA.getAbsolutePath());
                if (bVar2.a("END") == null) {
                    this.n.delete();
                    return 2;
                }
                String strA8 = bVar2.a("INFO", "emu");
                strA3 = bVar2.a("INFO", "lang");
                strArrSplit = strA8.split(",");
                if (strArrSplit.length == 0) {
                    this.n.delete();
                    return 2;
                }
                arrayList = new ArrayList();
                for (String str11 : strArrSplit) {
                    if (!this.f2546c.c(str11)) {
                        arrayList.add(str11);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.n.delete();
                    return 0;
                }
                strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                strArrSplit2 = strA3.split(",");
                length = strArrSplit2.length;
                i2 = 0;
                while (true) {
                    str = " failed!";
                    str2 = "[background] cancel operation detected!";
                    str3 = "CBLOG_WARNING";
                    if (i2 < length) {
                        this.q = a(this.f2545b.y0, this.f2545b.z0);
                        iCbInterfaceVersionGet = EmuFunctionJni.cbInterfaceVersionGet();
                        length2 = strArr.length;
                        i3 = 0;
                        while (i3 < length2) {
                            str4 = strArr[i3];
                            if (asyncTask.isCancelled()) {
                                d.c.a.v0.g.a(str10, str2);
                                return 32;
                            }
                            int i11 = i3;
                            cVarA = bVar2.a(str4);
                            if (cVarA != null) {
                                i4 = length2;
                                str5 = str10;
                                iB2 = c.h.e.b.a.b(cVarA.a(str8), -1);
                                if (iB2 == -1) {
                                    sb = new StringBuilder();
                                    sb.append(str4);
                                    sb.append(": version failed, skip!");
                                } else {
                                    if (c.h.e.b.a.a(cVarA.a("if_hex_ver"), 0) <= iCbInterfaceVersionGet) {
                                        strA4 = cVarA.a("title");
                                        if (strA4 == null) {
                                            sb = new StringBuilder();
                                            sb.append(str4);
                                            sb.append(": title failed, skip!");
                                        } else {
                                            strA5 = cVarA.a("summary");
                                            if (strA5 == null) {
                                                sb = new StringBuilder();
                                                sb.append(str4);
                                                sb.append(": summary failed, skip!");
                                            } else {
                                                i6 = iCbInterfaceVersionGet;
                                                strA6 = cVarA.a("icon");
                                                if (strA6 == null) {
                                                    d.c.a.v0.g.a(str3, str4 + ": icon failed, skip!");
                                                    str3 = str3;
                                                    str2 = str2;
                                                    str = str;
                                                    iCbInterfaceVersionGet = i6;
                                                    i5 = iB;
                                                } else {
                                                    str2 = str2;
                                                    StringBuilder sb2 = new StringBuilder();
                                                    i7 = iB;
                                                    sb2.append("list/res/");
                                                    sb2.append(strA6);
                                                    string = sb2.toString();
                                                    if (a(string) == null) {
                                                        d.c.a.v0.g.a(str3, "Read icon " + string + str);
                                                        str6 = str;
                                                        str8 = str8;
                                                    } else {
                                                        strA7 = cVarA.a("abi");
                                                        if (strA7 != null) {
                                                            strArrSplit3 = strA7.split(str9);
                                                            strD = AppData.d();
                                                            str6 = str;
                                                            length3 = strArrSplit3.length;
                                                            str8 = str8;
                                                            i9 = 0;
                                                            while (true) {
                                                                if (i9 < length3) {
                                                                    z5 = false;
                                                                    break;
                                                                }
                                                                i10 = length3;
                                                                if (strArrSplit3[i9].equals(strD)) {
                                                                    z5 = true;
                                                                    break;
                                                                }
                                                                i9++;
                                                                length3 = i10;
                                                            }
                                                            if (!z5) {
                                                                d.c.a.v0.g.a(str3, str4 + ": API not supported, skip!");
                                                            }
                                                        } else {
                                                            str6 = str;
                                                            str8 = str8;
                                                        }
                                                        if (this.f) {
                                                            i8 = 0;
                                                            z3 = false;
                                                        } else {
                                                            i8 = 0;
                                                            if (c.h.e.b.a.b(cVarA.a("locked"), 0) != 0) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            z3 = z2;
                                                        }
                                                        if (c.h.e.b.a.b(cVarA.a("arm_neon"), i8) != 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        iCbInterfaceVersionGet = i6;
                                                        str3 = str3;
                                                        str = str6;
                                                        str9 = str9;
                                                        i5 = i7;
                                                        hVarA = a(str4, strA4, strA5, strA7, strA6, iB2, z3, z4);
                                                        if (hVarA != null) {
                                                            this.t.add(hVarA);
                                                        }
                                                    }
                                                    str3 = str3;
                                                    iCbInterfaceVersionGet = i6;
                                                    str = str6;
                                                    str9 = str9;
                                                    i5 = i7;
                                                }
                                            }
                                        }
                                    }
                                    i3 = i11 + 1;
                                    iB = i5;
                                    str = str;
                                    length2 = i4;
                                    str10 = str5;
                                    iCbInterfaceVersionGet = iCbInterfaceVersionGet;
                                    str2 = str2;
                                    str9 = str9;
                                    str3 = str3;
                                    str8 = str8;
                                }
                                d.c.a.v0.g.a(str3, sb.toString());
                            } else {
                                i4 = length2;
                                str5 = str10;
                            }
                            i5 = iB;
                            i3 = i11 + 1;
                            iB = i5;
                            str = str;
                            length2 = i4;
                            str10 = str5;
                            iCbInterfaceVersionGet = iCbInterfaceVersionGet;
                            str2 = str2;
                            str9 = str9;
                            str3 = str3;
                            str8 = str8;
                        }
                        this.f2545b.m(iB);
                        Log.i(EmuFunctionJni.LOG_TAG, "==================AWS TEST END=====================");
                        return 0;
                    }
                    str7 = strArrSplit2[i2];
                    if (asyncTask.isCancelled()) {
                        d.c.a.v0.g.a("CBLOG_ERROR", "[background] cancel operation detected!");
                        return 32;
                    }
                    StringBuilder sb3 = new StringBuilder();
                    String[] strArr2 = strArrSplit2;
                    sb3.append("list/lang/strings_");
                    sb3.append(str7);
                    sb3.append(".properties");
                    string2 = sb3.toString();
                    if (a(string2) == null) {
                        d.c.a.v0.g.a("CBLOG_WARNING", "Read lang " + string2 + " failed!");
                    }
                    i2++;
                    strArrSplit2 = strArr2;
                }
            }
            this.f2545b.a();
            bVar = new d.c.a.s0.b(this.m.getAbsolutePath());
            strA = bVar.a("INFO", "ver");
            if (strA == null) {
                d.c.a.v0.g.a("CBLOG_ERROR", "AWS ver not found!");
                bVar.a();
                return 2;
            }
            iB = c.h.e.b.a.b(strA, -1);
            if (iB < 0) {
                d.c.a.v0.g.a("CBLOG_ERROR", "AWS ver error, value=" + iB);
                bVar.a();
                return 2;
            }
            if (asyncTask.isCancelled()) {
                d.c.a.v0.g.b();
                return 32;
            }
            int iG2 = this.f2545b.g();
            d.c.a.v0.g.b();
            if (this.f2547d.g) {
                z = true;
            } else {
                z = true;
            }
            this.p = z;
            strA2 = bVar.a("INFO", "ctrl");
            if (TextUtils.isEmpty(strA2)) {
                iB3 = c.h.e.b.a.b(bVar.a("INFO", "ctrlVer"), 0);
                if (this.g) {
                    this.o = new File(this.j.getAbsoluteFile(), AppData.a("Vl5RayIjUQ", EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B()));
                    if (this.g) {
                        d.c.a.v0.g.b();
                        file = new File(this.f2545b.O0 + "/" + strA2);
                        if (file.exists()) {
                            d.c.a.v0.g.b();
                            c.h.e.b.a.a(file, this.o);
                        }
                        if (!this.o.exists()) {
                            d.c.a.v0.g.b();
                            getObjectRequest = new GetObjectRequest(this.f2545b.a(this.g), strA2);
                        } else if (this.o.exists()) {
                            this.s.a(this.a);
                            if (this.s.a(this.a, this.o.getAbsolutePath())) {
                                this.s.b(this.a);
                                if (!this.g) {
                                    this.f2545b.l(iB3);
                                }
                            }
                            this.o.delete();
                        }
                    } else {
                        d.c.a.v0.g.b();
                        getObjectRequest = new GetObjectRequest(this.f2545b.a(this.g), strA2);
                    }
                    amazonS3ClientA.getObject(getObjectRequest, this.o);
                    if (this.o.exists()) {
                        this.s.a(this.a);
                        if (this.s.a(this.a, this.o.getAbsolutePath())) {
                            this.s.b(this.a);
                            if (!this.g) {
                                this.f2545b.l(iB3);
                            }
                        }
                        this.o.delete();
                    }
                } else {
                    this.o = new File(this.j.getAbsoluteFile(), AppData.a("Vl5RayIjUQ", EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B()));
                    if (this.g) {
                        d.c.a.v0.g.b();
                        file = new File(this.f2545b.O0 + "/" + strA2);
                        if (file.exists()) {
                            d.c.a.v0.g.b();
                            c.h.e.b.a.a(file, this.o);
                        }
                        if (!this.o.exists()) {
                            d.c.a.v0.g.b();
                            getObjectRequest = new GetObjectRequest(this.f2545b.a(this.g), strA2);
                        } else if (this.o.exists()) {
                            this.s.a(this.a);
                            if (this.s.a(this.a, this.o.getAbsolutePath())) {
                                this.s.b(this.a);
                                if (!this.g) {
                                    this.f2545b.l(iB3);
                                }
                            }
                            this.o.delete();
                        }
                    } else {
                        d.c.a.v0.g.b();
                        getObjectRequest = new GetObjectRequest(this.f2545b.a(this.g), strA2);
                    }
                    amazonS3ClientA.getObject(getObjectRequest, this.o);
                    if (this.o.exists()) {
                        this.s.a(this.a);
                        if (this.s.a(this.a, this.o.getAbsolutePath())) {
                            this.s.b(this.a);
                            if (!this.g) {
                                this.f2545b.l(iB3);
                            }
                        }
                        this.o.delete();
                    }
                }
            } else {
                this.s.a(this.a);
            }
            bVar.a();
            if (this.s.c() != null) {
                d.c.a.v0.g.b();
                return 2;
            }
            fileA = a(b());
            this.n = fileA;
            if (fileA == null) {
                d.c.a.v0.g.a("CBLOG_ERROR", "update config file error!");
                return 2;
            }
            bVar2 = new d.c.a.s0.b(fileA.getAbsolutePath());
            if (bVar2.a("END") == null) {
                this.n.delete();
                return 2;
            }
            String strA9 = bVar2.a("INFO", "emu");
            strA3 = bVar2.a("INFO", "lang");
            strArrSplit = strA9.split(",");
            if (strArrSplit.length == 0) {
                this.n.delete();
                return 2;
            }
            arrayList = new ArrayList();
            while (i < r4) {
                if (!this.f2546c.c(str11)) {
                    arrayList.add(str11);
                }
            }
            if (arrayList.isEmpty()) {
                this.n.delete();
                return 0;
            }
            strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            strArrSplit2 = strA3.split(",");
            length = strArrSplit2.length;
            i2 = 0;
            while (true) {
                str = " failed!";
                str2 = "[background] cancel operation detected!";
                str3 = "CBLOG_WARNING";
                if (i2 < length) {
                    this.q = a(this.f2545b.y0, this.f2545b.z0);
                    iCbInterfaceVersionGet = EmuFunctionJni.cbInterfaceVersionGet();
                    length2 = strArr.length;
                    i3 = 0;
                    while (i3 < length2) {
                        str4 = strArr[i3];
                        if (asyncTask.isCancelled()) {
                            d.c.a.v0.g.a(str10, str2);
                            return 32;
                        }
                        int i12 = i3;
                        cVarA = bVar2.a(str4);
                        if (cVarA != null) {
                            i4 = length2;
                            str5 = str10;
                            iB2 = c.h.e.b.a.b(cVarA.a(str8), -1);
                            if (iB2 == -1) {
                                sb = new StringBuilder();
                                sb.append(str4);
                                sb.append(": version failed, skip!");
                            } else {
                                if (c.h.e.b.a.a(cVarA.a("if_hex_ver"), 0) <= iCbInterfaceVersionGet) {
                                    strA4 = cVarA.a("title");
                                    if (strA4 == null) {
                                        sb = new StringBuilder();
                                        sb.append(str4);
                                        sb.append(": title failed, skip!");
                                    } else {
                                        strA5 = cVarA.a("summary");
                                        if (strA5 == null) {
                                            sb = new StringBuilder();
                                            sb.append(str4);
                                            sb.append(": summary failed, skip!");
                                        } else {
                                            i6 = iCbInterfaceVersionGet;
                                            strA6 = cVarA.a("icon");
                                            if (strA6 == null) {
                                                d.c.a.v0.g.a(str3, str4 + ": icon failed, skip!");
                                                str3 = str3;
                                                str2 = str2;
                                                str = str;
                                                iCbInterfaceVersionGet = i6;
                                                i5 = iB;
                                            } else {
                                                str2 = str2;
                                                StringBuilder sb4 = new StringBuilder();
                                                i7 = iB;
                                                sb4.append("list/res/");
                                                sb4.append(strA6);
                                                string = sb4.toString();
                                                if (a(string) == null) {
                                                    d.c.a.v0.g.a(str3, "Read icon " + string + str);
                                                    str6 = str;
                                                    str8 = str8;
                                                } else {
                                                    strA7 = cVarA.a("abi");
                                                    if (strA7 != null) {
                                                        strArrSplit3 = strA7.split(str9);
                                                        strD = AppData.d();
                                                        str6 = str;
                                                        length3 = strArrSplit3.length;
                                                        str8 = str8;
                                                        i9 = 0;
                                                        while (true) {
                                                            if (i9 < length3) {
                                                                z5 = false;
                                                                break;
                                                            }
                                                            i10 = length3;
                                                            if (strArrSplit3[i9].equals(strD)) {
                                                                z5 = true;
                                                                break;
                                                            }
                                                            i9++;
                                                            length3 = i10;
                                                        }
                                                        if (!z5) {
                                                            d.c.a.v0.g.a(str3, str4 + ": API not supported, skip!");
                                                        }
                                                    } else {
                                                        str6 = str;
                                                        str8 = str8;
                                                    }
                                                    if (this.f) {
                                                        i8 = 0;
                                                        z3 = false;
                                                    } else {
                                                        i8 = 0;
                                                        if (c.h.e.b.a.b(cVarA.a("locked"), 0) != 0) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        z3 = z2;
                                                    }
                                                    if (c.h.e.b.a.b(cVarA.a("arm_neon"), i8) != 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    iCbInterfaceVersionGet = i6;
                                                    str3 = str3;
                                                    str = str6;
                                                    str9 = str9;
                                                    i5 = i7;
                                                    hVarA = a(str4, strA4, strA5, strA7, strA6, iB2, z3, z4);
                                                    if (hVarA != null) {
                                                        this.t.add(hVarA);
                                                    }
                                                }
                                                str3 = str3;
                                                iCbInterfaceVersionGet = i6;
                                                str = str6;
                                                str9 = str9;
                                                i5 = i7;
                                            }
                                        }
                                    }
                                }
                                i3 = i12 + 1;
                                iB = i5;
                                str = str;
                                length2 = i4;
                                str10 = str5;
                                iCbInterfaceVersionGet = iCbInterfaceVersionGet;
                                str2 = str2;
                                str9 = str9;
                                str3 = str3;
                                str8 = str8;
                            }
                            d.c.a.v0.g.a(str3, sb.toString());
                        } else {
                            i4 = length2;
                            str5 = str10;
                        }
                        i5 = iB;
                        i3 = i12 + 1;
                        iB = i5;
                        str = str;
                        length2 = i4;
                        str10 = str5;
                        iCbInterfaceVersionGet = iCbInterfaceVersionGet;
                        str2 = str2;
                        str9 = str9;
                        str3 = str3;
                        str8 = str8;
                    }
                    this.f2545b.m(iB);
                    Log.i(EmuFunctionJni.LOG_TAG, "==================AWS TEST END=====================");
                    return 0;
                }
                str7 = strArrSplit2[i2];
                if (asyncTask.isCancelled()) {
                    d.c.a.v0.g.a("CBLOG_ERROR", "[background] cancel operation detected!");
                    return 32;
                }
                StringBuilder sb5 = new StringBuilder();
                String[] strArr3 = strArrSplit2;
                sb5.append("list/lang/strings_");
                sb5.append(str7);
                sb5.append(".properties");
                string2 = sb5.toString();
                if (a(string2) == null) {
                    d.c.a.v0.g.a("CBLOG_WARNING", "Read lang " + string2 + " failed!");
                }
                i2++;
                strArrSplit2 = strArr3;
            }
        } catch (AmazonServiceException e2) {
            Log.e(EmuFunctionJni.LOG_TAG, "AmazonServiceException!");
            Log.e(EmuFunctionJni.LOG_TAG, "Caught Exception: " + e2.getMessage());
            Log.e(EmuFunctionJni.LOG_TAG, "Response Status Code: " + e2.getStatusCode());
            Log.e(EmuFunctionJni.LOG_TAG, "Error Code: " + e2.getErrorCode());
            Log.e(EmuFunctionJni.LOG_TAG, "Request ID: " + e2.getRequestId());
            return 257;
        } catch (AmazonClientException e3) {
            Log.e(EmuFunctionJni.LOG_TAG, "AmazonClientException!");
            Log.e(EmuFunctionJni.LOG_TAG, "Caught an AmazonClientException, which means the client encountered an internal error while trying to communicate with S3, such as not being able to access the network.");
            Log.e(EmuFunctionJni.LOG_TAG, "Error Message: " + e3.getMessage());
            return 256;
        } catch (Exception e4) {
            Log.e(EmuFunctionJni.LOG_TAG, "AWS IOException!");
            e4.printStackTrace();
            return 258;
        }
    }

    public int a(File file, String str, boolean z, boolean z2) {
        int i;
        IOException iOException;
        int i2;
        ZipException zipException;
        String str2;
        Enumeration<? extends ZipEntry> enumeration;
        String str3;
        String strC;
        String str4 = "Utility";
        try {
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    String str5 = this.f2548e.p;
                    String strA = AppData.a(this.a, true);
                    String strD = AppData.d();
                    ZipFile zipFile = new ZipFile(file);
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    int size = 0;
                    while (true) {
                        String strSubstring = "";
                        if (!enumerationEntries.hasMoreElements()) {
                            File file2 = new File(str5 + "/config.cfg");
                            File file3 = new File(str5 + "/config/" + str + "/config.cfg");
                            file3.getParentFile().mkdirs();
                            if (file2.exists() && file2.isFile()) {
                                file2.renameTo(file3);
                            }
                            if (!file3.exists()) {
                                d.c.a.v0.g.a("CBLOG_ERROR", "Backup config file failed!");
                                return 1;
                            }
                            d.c.a.s0.b.c cVarA = new d.c.a.s0.b(file3.getAbsolutePath()).a(str);
                            if (cVarA == null) {
                                d.c.a.v0.g.a("CBLOG_ERROR", "Read config file failed!");
                                return 16;
                            }
                            if (!arrayList.isEmpty()) {
                                cVarA.a("lib_list", TextUtils.join(",", (String[]) arrayList.toArray(new String[arrayList.size()])));
                            }
                            cVarA.a("size", "" + size);
                            if (!this.r.a(cVarA)) {
                                d.c.a.v0.g.a("CBLOG_ERROR", "Modified config file failed!");
                                return 16;
                            }
                            if (z) {
                                if (!this.r.a()) {
                                    d dVar = this.r;
                                    File file4 = dVar.f2555b;
                                    if (file4 != null) {
                                        c.h.e.b.a.a(file4, dVar.a);
                                    }
                                    d.c.a.v0.g.a("CBLOG_ERROR", "Recover config file failed!");
                                    return 16;
                                }
                                if (this.f2546c.b(this.a, "classicboy.cfg") == 0) {
                                    d.c.a.v0.g.a("CBLOG_ERROR", "EMU core initial failed!");
                                    return 16;
                                }
                                AppData appData = new AppData(this.a);
                                this.f2548e = appData;
                                this.f2545b = new UserPrefs(this.a, appData);
                            }
                            if (!z2) {
                                return 0;
                            }
                            file.delete();
                            return 0;
                        }
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement == null || zipEntryNextElement.isDirectory()) {
                            str2 = str4;
                            enumeration = enumerationEntries;
                        } else {
                            String strE = q1.e(zipEntryNextElement.toString());
                            enumeration = enumerationEntries;
                            try {
                                int iIndexOf = strE.indexOf("/");
                                if (iIndexOf >= 0) {
                                    str2 = str4;
                                    try {
                                        try {
                                            strSubstring = strE.substring(0, iIndexOf);
                                        } catch (IndexOutOfBoundsException | NullPointerException unused) {
                                        }
                                    } catch (ZipException e2) {
                                        e = e2;
                                    } catch (IOException e3) {
                                        e = e3;
                                        iOException = e;
                                        str4 = str2;
                                        i = 8;
                                        Log.e(str4, "IOException in method unzipAll", iOException);
                                        return i;
                                    } catch (Exception e4) {
                                        e = e4;
                                        Log.e(str2, "Unzip error", e);
                                        return 8;
                                    }
                                } else {
                                    str2 = str4;
                                }
                            } catch (IndexOutOfBoundsException | NullPointerException unused2) {
                            }
                            String strD2 = q1.d(strE);
                            if (!strSubstring.equalsIgnoreCase("lib")) {
                                if (TextUtils.isEmpty(strSubstring)) {
                                    str3 = str5;
                                } else {
                                    str3 = str5 + "/" + strSubstring;
                                    strE = str + "/" + q1.e(strE);
                                }
                                File parentFile = new File(str3 + "/" + strE).getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    q1.a(zipFile, zipEntryNextElement, str3, strE);
                                    size = (int) (((long) size) + zipEntryNextElement.getSize());
                                }
                            } else if (strSubstring.equals(strD2)) {
                                strC = q1.c(strE);
                                File parentFile2 = new File(strA + "/" + strC).getParentFile();
                                if (parentFile2 != null) {
                                    parentFile2.mkdirs();
                                    if (parentFile2.getFreeSpace() <= zipEntryNextElement.getSize() + 3145728) {
                                        a0.a((Activity) this.a, this.a.getString(R.string.error_storage_lack));
                                        return 1;
                                    }
                                    q1.a(zipFile, zipEntryNextElement, strA, strC);
                                    arrayList.add(strC);
                                    size = (int) (((long) size) + zipEntryNextElement.getSize());
                                } else {
                                    continue;
                                }
                            } else if (strD.equalsIgnoreCase(strD2)) {
                                strC = q1.c(strE);
                                File parentFile3 = new File(strA + "/" + strC).getParentFile();
                                if (parentFile3 != null) {
                                    parentFile3.mkdirs();
                                    if (parentFile3.getFreeSpace() <= zipEntryNextElement.getSize() + 3145728) {
                                        a0.a((Activity) this.a, this.a.getString(R.string.error_storage_lack));
                                        return 1;
                                    }
                                    q1.a(zipFile, zipEntryNextElement, strA, strC);
                                    arrayList.add(strC);
                                    size = (int) (((long) size) + zipEntryNextElement.getSize());
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                        enumerationEntries = enumeration;
                        str4 = str2;
                        zipException = e;
                        str4 = str2;
                        i2 = 8;
                        Log.e(str4, "ZipException in method unzipAll", zipException);
                        return i2;
                    }
                } catch (ZipException e5) {
                    e = e5;
                    str2 = str4;
                } catch (IOException e6) {
                    e = e6;
                    str2 = str4;
                }
            } catch (Exception e7) {
                e = e7;
                str2 = str4;
            }
        } catch (ZipException e8) {
            i2 = 8;
            zipException = e8;
        } catch (IOException e9) {
            i = 8;
            iOException = e9;
        }
    }

    public int a(File file, boolean z) {
        String str;
        String strA;
        int i;
        Activity activity;
        String string;
        try {
            try {
                try {
                    File fileCreateTempFile = File.createTempFile("config", ".tmp");
                    ZipFile zipFile = new ZipFile(file);
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (true) {
                        if (!enumerationEntries.hasMoreElements()) {
                            strA = null;
                            break;
                        }
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement != null && !zipEntryNextElement.isDirectory() && q1.e(zipEntryNextElement.toString()).equals("config.cfg")) {
                            strA = q1.a(zipFile, zipEntryNextElement, fileCreateTempFile);
                            break;
                        }
                    }
                } catch (IOException unused) {
                    d.c.a.v0.g.a("CBLOG_ERROR", "Installing plugin failed!");
                    a0.a((Activity) this.a, this.a.getString(R.string.toast_pluginInstallOneFail, file.getName()));
                    return 1;
                }
            } catch (Exception e2) {
                e = e2;
                str = "Unzip error";
                Log.e("Utility", str, e);
            }
        } catch (ZipException e3) {
            e = e3;
            str = "ZipException in method unzipAll";
        } catch (IOException e4) {
            e = e4;
            str = "IOException in method unzipAll";
        }
        if (strA == null) {
            d.c.a.v0.g.a("CBLOG_ERROR", "Installing plugin failed!");
            Context context = this.a;
            a0.a((Activity) context, context.getString(R.string.toast_pluginInstallOneFail, file.getName()));
            return 8;
        }
        d.c.a.s0.b bVar = new d.c.a.s0.b(strA);
        String strA2 = bVar.a("INFO", "emu");
        if (strA2 == null) {
            d.c.a.v0.g.a("CBLOG_ERROR", "Installing plugin failed!");
            Context context2 = this.a;
            a0.a((Activity) context2, context2.getString(R.string.toast_pluginInstallOneFail, file.getName()));
            return 16;
        }
        if (this.f2546c.c(strA2)) {
            d.c.a.v0.g.a("CBLOG_ERROR", "Installing plugin failed!");
            Context context3 = this.a;
            a0.a((Activity) context3, context3.getString(R.string.toast_pluginInstallBuiltinOneFail, file.getName()));
            return 16;
        }
        int iB = c.h.e.b.a.b(bVar.a(strA2, "ver"), 0);
        int iCbInterfaceVersionGet = EmuFunctionJni.cbInterfaceVersionGet();
        String strA3 = bVar.a(strA2, "if_hex_ver");
        if (TextUtils.isEmpty(strA3)) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(strA3, 16);
            } catch (NumberFormatException unused2) {
                i = 0;
            }
        }
        if (i > iCbInterfaceVersionGet) {
            ((Activity) this.a).runOnUiThread(new a(strA2));
            return 16;
        }
        int iB2 = c.h.e.b.a.b(bVar.a(strA2, "neon"), 0);
        if (this.f2546c.b(strA2) > iB) {
            ((Activity) this.a).runOnUiThread(new RunnableC0097b(strA2, file, iB2, z));
        } else {
            if (a(file, strA2, true, z) != 0) {
                Context context4 = this.a;
                activity = (Activity) context4;
                string = context4.getString(R.string.toast_pluginInstallOneFail, file.getName());
            } else {
                Context context5 = this.a;
                activity = (Activity) context5;
                string = context5.getString(R.string.toast_pluginInstallSuccess);
            }
            a0.a(activity, string);
        }
        return 0;
    }

    public int a(String str, String str2, boolean z) throws Throwable {
        d.c.a.o0.a next;
        if (str2 == null) {
            str2 = str;
        }
        Iterator<d.c.a.o0.a> it = this.f2546c.f2513c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.a.equals(str));
        if (next == null) {
            d.c.a.v0.g.a("CBLOG_ERROR", "Uninstalling plugin failed!");
            Context context = this.a;
            a0.a((Activity) context, context.getString(R.string.toast_pluginUninstallOneFail, str2));
            return 16;
        }
        d dVar = this.r;
        if (dVar.f2557d.remove(str)) {
            dVar.f2556c.b(str);
        }
        this.r.a();
        for (String str3 : AppData.a(this.a, this.f2548e.p)) {
            c.h.e.b.a.a(new File(d.a.a.a.a.a(str3, "/", str)));
        }
        String str4 = next.y;
        String strA = AppData.a(this.a, true);
        if (str4 != null) {
            for (String str5 : str4.split(",")) {
                File file = new File(strA, str5);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        }
        if (z) {
            this.f2546c.b(this.a, "classicboy.cfg");
            AppData appData = new AppData(this.a);
            this.f2548e = appData;
            this.f2545b = new UserPrefs(this.a, appData);
            Context context2 = this.a;
            a0.a((Activity) context2, context2.getString(R.string.toast_pluginUninstallFail));
        }
        return 0;
    }

    public final h a(String str, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2) {
        int i2;
        String strB = b(str2);
        String strB2 = b(str3);
        String str6 = "";
        String strA = d.a.a.a.a.a("", i);
        Bitmap bitmapA = q1.a(this.a, new File(this.j.getAbsolutePath() + "/list/res", str5).getAbsolutePath(), 320);
        if (bitmapA == null) {
            d.c.a.v0.g.a("CBLOG_ERROR", "get icon bitmap failed! icon = " + str5);
            return null;
        }
        String str7 = "plugins/" + str + "/" + strA + "/";
        File fileA = a(str7 + "changelog.txt");
        if (fileA != null) {
            try {
                FileInputStream fileInputStream = new FileInputStream(fileA);
                String strA2 = q1.a(fileInputStream);
                fileInputStream.close();
                str6 = strA2;
            } catch (FileNotFoundException | IOException unused) {
            }
        }
        String str8 = str7 + AppData.d() + "/" + str + ".zip";
        int iB = this.f2546c.b(str);
        if (iB < 0) {
            i2 = 0;
        } else {
            i2 = iB < i ? 1 : 2;
        }
        h hVar = new h();
        hVar.f2569b = bitmapA;
        hVar.f2570c = str;
        hVar.f2571d = strB;
        hVar.f2572e = strB2;
        hVar.f = str4;
        hVar.g = str6;
        hVar.h = str8;
        hVar.i = i;
        hVar.j = i2;
        hVar.l = z;
        hVar.n = z2;
        hVar.k = -1;
        hVar.m = false;
        return hVar;
    }

    public final File a(AsyncTask<Integer, String, Integer> asyncTask, AmazonS3Client amazonS3Client, String str, File file, c cVar) throws IOException {
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        S3ObjectInputStream objectContent = amazonS3Client.getObject(this.f2545b.a(this.g), str).getObjectContent();
        byte[] bArr = new byte[32768];
        long contentLength = amazonS3Client.getObjectMetadata(this.f2545b.a(this.g), str).getContentLength();
        boolean z = false;
        int i = 0;
        while (true) {
            int i2 = objectContent.read(bArr);
            if (i2 != -1) {
                if (asyncTask != null && asyncTask.isCancelled()) {
                    z = true;
                    break;
                }
                fileOutputStream.write(bArr, 0, i2);
                i += i2;
                if (cVar != null) {
                    int i3 = (int) contentLength;
                    d.c.a.p0.a aVar = (d.c.a.p0.a) cVar;
                    double d2 = i;
                    double d3 = i3;
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    aVar.f2544b.h.a(aVar.a + RuntimeHttpUtils.SPACE + ((int) ((d2 / d3) * 100.0d)) + "% (" + i + "/" + i3 + ")");
                }
            } else {
                break;
            }
        }
        fileOutputStream.close();
        objectContent.close();
        boolean zExists = file.exists();
        if (z) {
            if (zExists) {
                file.delete();
            }
            return null;
        }
        if (zExists && file.isFile()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0106  */
    public File a(AsyncTask<Integer, String, Integer> asyncTask, String str, String str2, c cVar) {
        StringBuilder sb;
        String message;
        int[] iArrA;
        d.c.a.v0.g.b();
        AmazonS3Client amazonS3ClientA = f.a(this.f);
        if (amazonS3ClientA == null) {
            return null;
        }
        File file = new File(this.j.getAbsolutePath(), str2);
        try {
            if (this.p) {
                file.delete();
                return a(asyncTask, amazonS3ClientA, str, file, cVar);
            }
            if (!file.exists() || !file.isFile() || file.length() == 0) {
                return a(asyncTask, amazonS3ClientA, str, file, cVar);
            }
            if (!file.getName().toLowerCase().endsWith(".zip") || ((iArrA = q1.a(file, false)) != null && iArrA[0] != 0)) {
                return file;
            }
            file.getAbsolutePath();
            return a(asyncTask, amazonS3ClientA, str, file, cVar);
        } catch (AmazonServiceException e2) {
            Log.e(EmuFunctionJni.LOG_TAG, "AmazonServiceException!");
            Log.e(EmuFunctionJni.LOG_TAG, "Caught Exception: " + e2.getMessage());
            Log.e(EmuFunctionJni.LOG_TAG, "Response Status Code: " + e2.getStatusCode());
            Log.e(EmuFunctionJni.LOG_TAG, "Error Code: " + e2.getErrorCode());
            sb = new StringBuilder();
            sb.append("Request ID: ");
            message = e2.getRequestId();
            sb.append(message);
            Log.e(EmuFunctionJni.LOG_TAG, sb.toString());
            if (file.exists()) {
                file.delete();
            }
            return null;
        } catch (AmazonClientException e3) {
            Log.e(EmuFunctionJni.LOG_TAG, "AmazonClientException!");
            Log.e(EmuFunctionJni.LOG_TAG, "Caught an AmazonClientException, which means the client encountered an internal error while trying to communicate with S3, such as not being able to access the network.");
            sb = new StringBuilder();
            sb.append("Error Message: ");
            message = e3.getMessage();
            sb.append(message);
            Log.e(EmuFunctionJni.LOG_TAG, sb.toString());
            if (file.exists()) {
                file.delete();
            }
            return null;
        } catch (Exception e4) {
            Log.e(EmuFunctionJni.LOG_TAG, "AWS IOException!");
            e4.printStackTrace();
            if (file.exists()) {
                file.delete();
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x014b  */
    public final File a(String str) {
        StringBuilder sb;
        String message;
        int[] iArrA;
        d.c.a.v0.g.b();
        AmazonS3Client amazonS3ClientA = f.a(this.f);
        if (amazonS3ClientA == null) {
            return null;
        }
        File file = new File(this.j.getAbsolutePath(), str);
        try {
            if (this.p) {
                file.delete();
                if (amazonS3ClientA.getObject(new GetObjectRequest(this.f2545b.a(this.g), str), file) != null && file.exists() && file.isFile()) {
                    return file;
                }
                return null;
            }
            if (!file.exists() || !file.isFile() || file.length() == 0) {
                if (amazonS3ClientA.getObject(new GetObjectRequest(this.f2545b.a(this.g), str), file) != null && file.exists() && file.isFile()) {
                    return file;
                }
                return null;
            }
            if (!file.getName().toLowerCase().endsWith(".zip") || ((iArrA = q1.a(file, false)) != null && iArrA[0] != 0)) {
                return file;
            }
            file.getAbsolutePath();
            if (amazonS3ClientA.getObject(new GetObjectRequest(this.f2545b.a(this.g), str), file) != null && file.exists() && file.isFile()) {
                return file;
            }
            return null;
        } catch (AmazonServiceException e2) {
            Log.e(EmuFunctionJni.LOG_TAG, "AmazonServiceException!");
            Log.e(EmuFunctionJni.LOG_TAG, "Caught Exception: " + e2.getMessage());
            Log.e(EmuFunctionJni.LOG_TAG, "Response Status Code: " + e2.getStatusCode());
            Log.e(EmuFunctionJni.LOG_TAG, "Error Code: " + e2.getErrorCode());
            sb = new StringBuilder();
            sb.append("Request ID: ");
            message = e2.getRequestId();
            sb.append(message);
            Log.e(EmuFunctionJni.LOG_TAG, sb.toString());
            if (file.exists()) {
                file.delete();
            }
            return null;
        } catch (AmazonClientException e3) {
            Log.e(EmuFunctionJni.LOG_TAG, "AmazonClientException!");
            Log.e(EmuFunctionJni.LOG_TAG, "Caught an AmazonClientException, which means the client encountered an internal error while trying to communicate with S3, such as not being able to access the network.");
            sb = new StringBuilder();
            sb.append("Error Message: ");
            message = e3.getMessage();
            sb.append(message);
            Log.e(EmuFunctionJni.LOG_TAG, sb.toString());
            if (file.exists()) {
                file.delete();
            }
            return null;
        } catch (Exception e4) {
            Log.e(EmuFunctionJni.LOG_TAG, "AWS IOException!");
            e4.printStackTrace();
            if (file.exists()) {
                file.delete();
            }
            return null;
        }
    }

    public ArrayList<h> a() {
        this.u.clear();
        for (h hVar : this.t) {
            if (hVar.m) {
                this.u.add(hVar);
            }
        }
        return this.u;
    }

    public final ResourceBundle a(Locale locale, Locale locale2) {
        ResourceBundle bundle;
        try {
            URLClassLoader uRLClassLoader = new URLClassLoader(new URL[]{new File(this.j.getAbsolutePath(), "list/lang").toURI().toURL()});
            try {
                bundle = ResourceBundle.getBundle("strings", locale, uRLClassLoader);
            } catch (MissingResourceException unused) {
                bundle = null;
            }
            if (bundle != null) {
                return bundle;
            }
            try {
                return ResourceBundle.getBundle("strings", locale2, uRLClassLoader);
            } catch (MissingResourceException unused2) {
                return null;
            }
        } catch (MalformedURLException e2) {
            Log.e(EmuFunctionJni.LOG_TAG, "[getLocaleBundle] MalformedURLException");
            e2.printStackTrace();
            return null;
        }
    }

    public final String b() {
        return AppData.a(this.f ? AppData.Z[0] : AppData.Y[0], EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B());
    }

    public final String b(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strA = d.c.a.o0.f.a(this.a, str);
        if (strA != null) {
            return strA;
        }
        ResourceBundle resourceBundle = this.q;
        if (resourceBundle == null) {
            Log.e(EmuFunctionJni.LOG_TAG, "[LIST]locale bundle initial error!");
            return str;
        }
        try {
            return resourceBundle.getString(str);
        } catch (ClassCastException unused) {
            str2 = "[toLocale] ClassCastException!";
            Log.e(EmuFunctionJni.LOG_TAG, str2);
            return "";
        } catch (MissingResourceException unused2) {
            str2 = "[toLocale] MissingResourceException!";
            Log.e(EmuFunctionJni.LOG_TAG, str2);
            return "";
        } catch (Exception unused3) {
            str2 = "[toLocale] Exception!";
            Log.e(EmuFunctionJni.LOG_TAG, str2);
            return "";
        }
    }

    public final int c() {
        File externalCacheDir = this.a.getExternalCacheDir();
        this.i = externalCacheDir;
        if (externalCacheDir == null) {
            this.i = this.a.getCacheDir();
        }
        this.j = new File(this.i.getAbsolutePath(), this.f2545b.a(this.g));
        this.k = new File(this.j.getAbsolutePath(), "list");
        this.l = new File(this.j.getAbsolutePath(), "plugins");
        this.j.mkdirs();
        this.k.mkdirs();
        this.l.mkdirs();
        if (this.j.isDirectory() && this.k.isDirectory() && this.l.isDirectory()) {
            return 0;
        }
        Log.e(EmuFunctionJni.LOG_TAG, "cache dir error!");
        return 1;
    }
}
