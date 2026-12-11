package d.b.a.a.b.k;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import d.b.a.a.b.k.a.c;
import d.b.a.a.b.l.j;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a<O extends c> {

    /* JADX INFO: renamed from: d.b.a.a.b.k.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0066a<T extends e, O> extends d<T, O> {
        @Deprecated
        public T a(Context context, Looper looper, d.b.a.a.b.l.c cVar, O o, d.b.a.a.b.k.d dVar, d.b.a.a.b.k.e eVar) {
            throw null;
        }
    }

    public static class b<C> {
    }

    public interface c {

        /* JADX INFO: renamed from: d.b.a.a.b.k.a$c$a, reason: collision with other inner class name */
        public interface InterfaceC0067a extends c {
        }

        public interface b extends c {
        }

        /* JADX INFO: renamed from: d.b.a.a.b.k.a$c$c, reason: collision with other inner class name */
        public interface InterfaceC0068c extends InterfaceC0067a, b {
        }
    }

    public static abstract class d<T, O> {
    }

    public interface e {
        void a(d.b.a.a.b.l.b.c cVar);

        void a(d.b.a.a.b.l.b.e eVar);

        void a(j jVar, Set<Scope> set);

        boolean a();

        d.b.a.a.b.c[] b();

        boolean c();

        String d();

        Set<Scope> e();

        void f();

        boolean h();

        boolean i();

        int j();
    }

    public static final class f<C extends e> extends b<C> {
    }
}
