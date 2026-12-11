package d.c.a.u0;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import c.r.j;
import com.portableandroid.classicboy.AppClassicboy;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.g;
import d.c.a.v0.m1;
import d.c.a.v0.o;
import d.c.a.v0.w;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends AsyncTask<Void, String, List<o>> {
    public WeakReference<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<String, Long> f2650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AssetManager f2651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2653e;
    public final String f;
    public String g;
    public final InterfaceC0100a h;
    public final SharedPreferences i;
    public int j = 0;
    public int k = 0;
    public boolean l = false;

    /* JADX INFO: renamed from: d.c.a.u0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0100a {
        void a(String str);

        void a(List<o> list);

        void b(List<o> list);
    }

    public a(Context context, AssetManager assetManager, Map<String, Long> map, String str, String str2, String str3, InterfaceC0100a interfaceC0100a) {
        if (assetManager == null) {
            throw new IllegalArgumentException("Asset manager cannot be null");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("Destination path cannot be null or empty");
        }
        this.a = new WeakReference<>(context);
        this.f2651c = assetManager;
        this.f2650b = map;
        this.f2652d = str;
        this.f2653e = str2;
        this.f = str3;
        this.h = interfaceC0100a;
        this.g = str;
        if (TextUtils.isEmpty(str) && map != null) {
            for (String str4 : map.keySet()) {
                int iIndexOf = str4.indexOf("/");
                if (iIndexOf > 0) {
                    this.g = str4.substring(0, iIndexOf);
                    break;
                }
            }
        }
        this.i = j.a(context);
    }

    public static List<String> a(AssetManager assetManager, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        try {
            String[] list = assetManager.list(str);
            if (list != null) {
                if (list.length > 0) {
                    for (String str2 : list) {
                        if (cVar != null && cVar.a(a.class.getName())) {
                            break;
                        }
                        arrayList.addAll(a(assetManager, str + "/" + str2, cVar));
                    }
                } else {
                    arrayList.add(str);
                }
            }
        } catch (IOException unused) {
        }
        return arrayList;
    }

    public static Map<String, Long> a(String[] strArr, long[] jArr) {
        HashMap map = null;
        if (strArr != null && jArr != null) {
            if (strArr.length != jArr.length) {
                return null;
            }
            map = new HashMap();
            for (int i = 0; i < strArr.length; i++) {
                map.put(strArr[i], Long.valueOf(jArr[i]));
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v42 */
    public final List<o> a(String str, String str2, long j) throws Throwable {
        ?? r13;
        o oVar;
        ArrayList arrayList = new ArrayList();
        this.k++;
        if (this.j == 0) {
            this.j = 1;
        }
        publishProgress(AppClassicboy.f1693b.getResources().getString(R.string.assetExtractor_progress_message, Float.valueOf((this.k * 100.0f) / this.j)));
        Object obj = null;
        inputStreamOpen = null;
        inputStreamOpen = null;
        InputStream inputStreamOpen = null;
        FileOutputStream fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        ?? r2 = 0;
        try {
            try {
                FileOutputStream fileOutputStream3 = new FileOutputStream(str2);
                try {
                    inputStreamOpen = this.f2651c.open(str);
                    byte[] bArr = new byte[4096];
                    try {
                        while (true) {
                            int i = inputStreamOpen.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream3.write(bArr, 0, i);
                            Log.e("AssetsExtractTask", oVar.toString());
                            arrayList.add(oVar);
                            return arrayList;
                        }
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                        oVar = new o(str, str2, o.a.ASSET_UNCLOSABLE);
                        Log.e("AssetsExtractTask", oVar.toString());
                        arrayList.add(oVar);
                    }
                    fileOutputStream3.flush();
                    if (j != 0) {
                        a(str, (long) j);
                    }
                    try {
                        fileOutputStream3.close();
                    } catch (IOException unused2) {
                        o oVar2 = new o(str, str2, o.a.FILE_UNCLOSABLE);
                        Log.e("AssetsExtractTask", oVar2.toString());
                        arrayList.add(oVar2);
                    }
                } catch (FileNotFoundException unused3) {
                    j = inputStreamOpen;
                    fileOutputStream = fileOutputStream3;
                    o oVar3 = new o(str, str2, o.a.FILE_UNWRITABLE);
                    Log.e("AssetsExtractTask", oVar3.toString());
                    arrayList.add(oVar3);
                    obj = fileOutputStream;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            obj = fileOutputStream;
                        } catch (IOException unused4) {
                            o oVar4 = new o(str, str2, o.a.FILE_UNCLOSABLE);
                            String string = oVar4.toString();
                            Log.e("AssetsExtractTask", string);
                            arrayList.add(oVar4);
                            obj = string;
                        }
                    }
                    if (j != 0) {
                        try {
                            j.close();
                        } catch (IOException unused5) {
                            oVar = new o(str, str2, o.a.ASSET_UNCLOSABLE);
                            Log.e("AssetsExtractTask", oVar.toString());
                            arrayList.add(oVar);
                        }
                    }
                    return arrayList;
                } catch (IOException unused6) {
                    j = inputStreamOpen;
                    fileOutputStream2 = fileOutputStream3;
                    o oVar5 = new o(str, str2, o.a.ASSET_IO_EXCEPTION);
                    Log.e("AssetsExtractTask", oVar5.toString());
                    arrayList.add(oVar5);
                    obj = fileOutputStream2;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                            obj = fileOutputStream2;
                        } catch (IOException unused7) {
                            o oVar6 = new o(str, str2, o.a.FILE_UNCLOSABLE);
                            String string2 = oVar6.toString();
                            Log.e("AssetsExtractTask", string2);
                            arrayList.add(oVar6);
                            obj = string2;
                        }
                    }
                    if (j != 0) {
                        try {
                            j.close();
                        } catch (IOException unused8) {
                            oVar = new o(str, str2, o.a.ASSET_UNCLOSABLE);
                            Log.e("AssetsExtractTask", oVar.toString());
                            arrayList.add(oVar);
                        }
                    }
                    return arrayList;
                } catch (Throwable th) {
                    th = th;
                    r13 = inputStreamOpen;
                    r2 = fileOutputStream3;
                    if (r2 != 0) {
                        try {
                            r2.close();
                        } catch (IOException unused9) {
                            o oVar7 = new o(str, str2, o.a.FILE_UNCLOSABLE);
                            Log.e("AssetsExtractTask", oVar7.toString());
                            arrayList.add(oVar7);
                        }
                    }
                    if (r13 == 0) {
                        throw th;
                    }
                    try {
                        r13.close();
                        throw th;
                    } catch (IOException unused10) {
                        o oVar8 = new o(str, str2, o.a.ASSET_UNCLOSABLE);
                        Log.e("AssetsExtractTask", oVar8.toString());
                        arrayList.add(oVar8);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                r13 = j;
                th = th2;
                r2 = obj;
            }
        } catch (FileNotFoundException unused11) {
            j = 0;
        } catch (IOException unused12) {
            j = 0;
        } catch (Throwable th3) {
            th = th3;
            r13 = 0;
        }
        return arrayList;
    }

    public final void a(String str, long j) {
        this.i.edit().putLong(d.b.a.a.b.l.o.a(UserPrefs.a.Asset) + str, j).apply();
    }

    @Override // android.os.AsyncTask
    public List<o> doInBackground(Void[] voidArr) throws Throwable {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str;
        boolean z;
        if (this.a.get() == null) {
            Context context = AppClassicboy.f1693b;
        }
        d.c.a.o0.c cVarS = d.c.a.o0.c.s();
        if (cVarS.n && cVarS.l) {
            String str2 = this.f + "/" + cVarS.m;
            StringBuilder sbA = d.a.a.a.a.a("rom/");
            sbA.append(cVarS.m);
            String string = sbA.toString();
            File file = new File(str2);
            if (file.exists()) {
                g.b();
            } else {
                file.getParentFile().mkdirs();
                g.b();
                if (!((ArrayList) a(string, str2, 0L)).isEmpty()) {
                    g.a("CBLOG_ERROR", "Copy auto-run rom failed!");
                }
            }
        }
        g.b();
        String strSubstring = this.f2652d;
        String str3 = this.f2653e;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (strSubstring != null && strSubstring.startsWith("/")) {
            strSubstring = strSubstring.substring(1);
        }
        c.e.a aVar = new c.e.a();
        File file2 = new File(str3);
        if (!file2.exists() && !file2.mkdirs()) {
            StringBuilder sbA2 = d.a.a.a.a.a("Unable to make dir ");
            sbA2.append(file2.getPath());
            Log.w("makeDirs", sbA2.toString());
        }
        boolean zIsEmpty = TextUtils.isEmpty(strSubstring);
        this.j = 0;
        Map<String, Long> map = this.f2650b;
        if (map != null) {
            if (this.l && (str = this.g) != null) {
                for (File file3 : (ArrayList) c.h.e.b.a.a(new File(d.a.a.a.a.a(str3, "/", str)), true, true, 0, (w) null)) {
                    String strA = m1.a(file3.getAbsolutePath(), str3 + "/", "");
                    Iterator<String> it = map.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (it.next().startsWith(strA)) {
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        file3.getAbsolutePath();
                        g.b();
                        if (file3.exists()) {
                            if (!file3.isDirectory()) {
                                String str4 = d.b.a.a.b.l.o.a(UserPrefs.a.Asset) + strA;
                                if (this.i.getLong(str4, 0L) != 0) {
                                    file3.getAbsolutePath();
                                    if (file3.delete()) {
                                        this.i.edit().remove(str4).apply();
                                    }
                                }
                            }
                            file3.getAbsolutePath();
                        }
                    }
                }
            }
            Iterator<Map.Entry<String, Long>> it2 = this.f2650b.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, Long> next = it2.next();
                String key = next.getKey();
                Long value = next.getValue();
                if (zIsEmpty || key.startsWith(strSubstring)) {
                    StringBuilder sbA3 = d.a.a.a.a.a(str3, "/");
                    if (zIsEmpty) {
                        sbA3.append(key);
                    } else {
                        sbA3.append(m1.a(key, strSubstring + "/", ""));
                    }
                    String string2 = sbA3.toString();
                    SharedPreferences sharedPreferences = this.i;
                    StringBuilder sb = new StringBuilder();
                    Iterator<Map.Entry<String, Long>> it3 = it2;
                    sb.append(d.b.a.a.b.l.o.a(UserPrefs.a.Asset));
                    sb.append(key);
                    String string3 = sb.toString();
                    ArrayList arrayList6 = arrayList4;
                    ArrayList arrayList7 = arrayList5;
                    if (sharedPreferences.getLong(string3, 0L) != value.longValue() || !d.a.a.a.a.b(string2)) {
                        aVar.put(next, string2);
                        this.j++;
                    }
                    it2 = it3;
                    arrayList4 = arrayList6;
                    arrayList5 = arrayList7;
                }
            }
            arrayList = arrayList4;
            arrayList2 = arrayList5;
        } else {
            arrayList = arrayList4;
            arrayList2 = arrayList5;
            Iterator it4 = ((ArrayList) a(this.f2651c, strSubstring, (c) null)).iterator();
            while (it4.hasNext()) {
                aVar.put(new AbstractMap.SimpleEntry((String) it4.next(), 0L), d.a.a.a.a.a(str3, "/", strSubstring));
                this.j++;
            }
        }
        this.k = 0;
        for (Map.Entry entry : aVar.keySet()) {
            String str5 = (String) aVar.get(entry);
            File parentFile = new File(str5).getParentFile();
            if (!parentFile.exists() && !parentFile.mkdirs()) {
                Log.e("AssetsExtractTask", "Unable to create folder");
            }
            List<o> listA = a((String) entry.getKey(), str5, ((Long) entry.getValue()).longValue());
            if (((ArrayList) listA).isEmpty()) {
                arrayList3 = arrayList2;
                arrayList3.add(str5);
            } else {
                arrayList3 = arrayList2;
            }
            arrayList.addAll(listA);
            arrayList2 = arrayList3;
        }
        return arrayList;
    }

    @Override // android.os.AsyncTask
    public void onCancelled(List<o> list) {
        List<o> list2 = list;
        InterfaceC0100a interfaceC0100a = this.h;
        if (interfaceC0100a != null) {
            interfaceC0100a.a(list2);
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(List<o> list) {
        List<o> list2 = list;
        InterfaceC0100a interfaceC0100a = this.h;
        if (interfaceC0100a != null) {
            interfaceC0100a.b(list2);
        }
        this.a.clear();
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(String[] strArr) {
        String[] strArr2 = strArr;
        InterfaceC0100a interfaceC0100a = this.h;
        if (interfaceC0100a != null) {
            interfaceC0100a.a(strArr2[0]);
        }
    }
}
