package c.h.i;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import c.e.h;
import c.e.j;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final h<String, Typeface> a = new h<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.h.i.c f1016b = new c.h.i.c("fonts", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f1017c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j<String, ArrayList<c.h.i.c.InterfaceC0024c<g>>> f1018d = new j<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator<byte[]> f1019e = new d();

    public class a implements Callable<g> {
        public final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c.h.i.a f1020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f1022d;

        public a(Context context, c.h.i.a aVar, int i, String str) {
            this.a = context;
            this.f1020b = aVar;
            this.f1021c = i;
            this.f1022d = str;
        }

        @Override // java.util.concurrent.Callable
        public g call() throws Throwable {
            g gVarA = b.a(this.a, this.f1020b, this.f1021c);
            Typeface typeface = gVarA.a;
            if (typeface != null) {
                b.a.a(this.f1022d, typeface);
            }
            return gVarA;
        }
    }

    /* JADX INFO: renamed from: c.h.i.b$b, reason: collision with other inner class name */
    public class C0023b implements c.h.i.c.InterfaceC0024c<g> {
        public final /* synthetic */ c.h.e.c.g a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Handler f1023b;

        public C0023b(c.h.e.c.g gVar, Handler handler) {
            this.a = gVar;
            this.f1023b = handler;
        }

        @Override // c.h.i.c.InterfaceC0024c
        public void a(g gVar) {
            int i;
            c.h.e.c.g gVar2;
            g gVar3 = gVar;
            if (gVar3 == null) {
                gVar2 = this.a;
                i = 1;
            } else {
                i = gVar3.f1029b;
                if (i == 0) {
                    this.a.a(gVar3.a, this.f1023b);
                    return;
                }
                gVar2 = this.a;
            }
            gVar2.a(i, this.f1023b);
        }
    }

    public class c implements c.h.i.c.InterfaceC0024c<g> {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // c.h.i.c.InterfaceC0024c
        public void a(g gVar) {
            synchronized (b.f1017c) {
                ArrayList<c.h.i.c.InterfaceC0024c<g>> arrayList = b.f1018d.get(this.a);
                if (arrayList == null) {
                    return;
                }
                b.f1018d.remove(this.a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).a(gVar);
                }
            }
        }
    }

    public class d implements Comparator<byte[]> {
        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int length;
            int length2;
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            if (bArr3.length == bArr4.length) {
                for (int i = 0; i < bArr3.length; i++) {
                    if (bArr3[i] != bArr4[i]) {
                        length = bArr3[i];
                        length2 = bArr4[i];
                    }
                }
                return 0;
            }
            length = bArr3.length;
            length2 = bArr4.length;
            return length - length2;
        }
    }

    public static class e {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f[] f1024b;

        public e(int i, f[] fVarArr) {
            this.a = i;
            this.f1024b = fVarArr;
        }
    }

    public static class f {
        public final Uri a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f1027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1028e;

        public f(Uri uri, int i, int i2, boolean z, int i3) {
            if (uri == null) {
                throw null;
            }
            this.a = uri;
            this.f1025b = i;
            this.f1026c = i2;
            this.f1027d = z;
            this.f1028e = i3;
        }
    }

    public static final class g {
        public final Typeface a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1029b;

        public g(Typeface typeface, int i) {
            this.a = typeface;
            this.f1029b = i;
        }
    }

    public static Typeface a(Context context, c.h.i.a aVar, c.h.e.c.g gVar, Handler handler, boolean z, int i, int i2) throws Throwable {
        String str = aVar.f + "-" + i2;
        Typeface typefaceA = a.a(str);
        if (typefaceA != null) {
            if (gVar != null) {
                gVar.a(typefaceA);
            }
            return typefaceA;
        }
        if (z && i == -1) {
            g gVarA = a(context, aVar, i2);
            if (gVar != null) {
                int i3 = gVarA.f1029b;
                if (i3 == 0) {
                    gVar.a(gVarA.a, handler);
                } else {
                    gVar.a(i3, handler);
                }
            }
            return gVarA.a;
        }
        a aVar2 = new a(context, aVar, i2, str);
        if (z) {
            try {
                return ((g) f1016b.a(aVar2, i)).a;
            } catch (InterruptedException unused) {
                return null;
            }
        }
        C0023b c0023b = gVar == null ? null : new C0023b(gVar, handler);
        synchronized (f1017c) {
            ArrayList<c.h.i.c.InterfaceC0024c<g>> orDefault = f1018d.getOrDefault(str, null);
            if (orDefault != null) {
                if (c0023b != null) {
                    orDefault.add(c0023b);
                }
                return null;
            }
            if (c0023b != null) {
                ArrayList<c.h.i.c.InterfaceC0024c<g>> arrayList = new ArrayList<>();
                arrayList.add(c0023b);
                f1018d.put(str, arrayList);
            }
            c.h.i.c cVar = f1016b;
            c cVar2 = new c(str);
            if (cVar == null) {
                throw null;
            }
            cVar.b(new c.h.i.d(cVar, aVar2, new Handler(), cVar2));
            return null;
        }
    }

    public static e a(Context context, CancellationSignal cancellationSignal, c.h.i.a aVar) throws Throwable {
        Cursor cursorQuery;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str6 = aVar.a;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str6, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(d.a.a.a.a.b("No package found for authority: ", str6));
        }
        if (!providerInfoResolveContentProvider.packageName.equals(aVar.f1012b)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + str6 + ", but package was not " + aVar.f1012b);
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        Collections.sort(arrayList, f1019e);
        List<List<byte[]>> listA = aVar.f1014d;
        if (listA == null) {
            listA = b.a.a.a.a.a(resources, aVar.f1015e);
        }
        int i = 0;
        while (true) {
            if (i >= listA.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList(listA.get(i));
            Collections.sort(arrayList2, f1019e);
            if (arrayList.size() != arrayList2.size()) {
                z = false;
                break;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    z = true;
                    break;
                }
                if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                break;
            }
            i++;
        }
        if (providerInfoResolveContentProvider == null) {
            return new e(1, null);
        }
        String str7 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str7).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str7).appendPath(TransferTable.COLUMN_FILE).build();
        try {
            String str8 = "result_code";
            if (Build.VERSION.SDK_INT > 16) {
                ContentResolver contentResolver = context.getContentResolver();
                String[] strArr = {TransferTable.COLUMN_ID, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                String[] strArr2 = {aVar.f1013c};
                str = TransferTable.COLUMN_ID;
                str4 = "file_id";
                str2 = "font_ttc_index";
                str5 = "font_weight";
                str3 = "font_italic";
                cursorQuery = contentResolver.query(uriBuild, strArr, "query = ?", strArr2, null, cancellationSignal);
                str8 = "result_code";
            } else {
                str = TransferTable.COLUMN_ID;
                str2 = "font_ttc_index";
                str3 = "font_italic";
                str4 = "file_id";
                str5 = "font_weight";
                cursorQuery = context.getContentResolver().query(uriBuild, new String[]{str, "file_id", str2, "font_variation_settings", "font_weight", str3, "result_code"}, "query = ?", new String[]{aVar.f1013c}, null);
            }
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        int columnIndex = cursorQuery.getColumnIndex(str8);
                        arrayList3 = new ArrayList();
                        int columnIndex2 = cursorQuery.getColumnIndex(str);
                        int columnIndex3 = cursorQuery.getColumnIndex(str4);
                        int columnIndex4 = cursorQuery.getColumnIndex(str2);
                        int columnIndex5 = cursorQuery.getColumnIndex(str5);
                        int columnIndex6 = cursorQuery.getColumnIndex(str3);
                        while (cursorQuery.moveToNext()) {
                            arrayList3.add(new f(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0));
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return new e(0, (f[]) arrayList3.toArray(new f[0]));
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
    }

    public static g a(Context context, c.h.i.a aVar, int i) throws Throwable {
        try {
            e eVarA = a(context, (CancellationSignal) null, aVar);
            int i2 = eVarA.a;
            if (i2 != 0) {
                return new g(null, i2 == 1 ? -2 : -3);
            }
            Typeface typefaceA = c.h.f.d.a.a(context, (CancellationSignal) null, eVarA.f1024b, i);
            return new g(typefaceA, typefaceA != null ? 0 : -3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new g(null, -1);
        }
    }

    public static Map<Uri, ByteBuffer> a(Context context, f[] fVarArr, CancellationSignal cancellationSignal) {
        HashMap map = new HashMap();
        for (f fVar : fVarArr) {
            if (fVar.f1028e == 0) {
                Uri uri = fVar.a;
                if (!map.containsKey(uri)) {
                    map.put(uri, b.a.a.a.a.a(context, cancellationSignal, uri));
                }
            }
        }
        return Collections.unmodifiableMap(map);
    }
}
