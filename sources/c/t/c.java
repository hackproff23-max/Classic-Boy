package c.t;

import android.annotation.SuppressLint;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public final HashMap<String, Integer> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f1455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f1456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicBoolean f1457d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f1458e = false;

    @SuppressLint({"RestrictedApi"})
    public final c.c.a.b.b<Object, Object> f = new c.c.a.b.b<>();

    public c(d dVar, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f1456c = dVar;
        int length = strArr.length;
        long[] jArr = new long[length];
        boolean[] zArr = new boolean[length];
        int[] iArr = new int[length];
        Arrays.fill(jArr, 0L);
        Arrays.fill(zArr, false);
        this.a = new HashMap<>();
        Collections.newSetFromMap(new IdentityHashMap());
        int length2 = strArr.length;
        this.f1455b = new String[length2];
        for (int i = 0; i < length2; i++) {
            String lowerCase = strArr[i].toLowerCase(Locale.US);
            this.a.put(lowerCase, Integer.valueOf(i));
            String str = map.get(strArr[i]);
            if (str != null) {
                this.f1455b[i] = str.toLowerCase(Locale.US);
            } else {
                this.f1455b[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String lowerCase2 = entry.getValue().toLowerCase(Locale.US);
            if (this.a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(Locale.US);
                HashMap<String, Integer> map3 = this.a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }
}
