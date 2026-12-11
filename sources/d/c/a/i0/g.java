package d.c.a.i0;

import com.portableandroid.classicboy.action.Purchase;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public Map<String, h> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<String, Purchase> f2377b = new HashMap();

    public Purchase a(String str) {
        return this.f2377b.get(str);
    }
}
