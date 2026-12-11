package d.b.a.a.b.m;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f1962b;

    public a() {
        List list = Collections.EMPTY_LIST;
    }

    public static a a() {
        if (f1962b == null) {
            synchronized (a) {
                if (f1962b == null) {
                    f1962b = new a();
                }
            }
        }
        return f1962b;
    }
}
