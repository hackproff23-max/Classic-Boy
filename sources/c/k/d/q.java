package c.k.d;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class q {
    public final CopyOnWriteArrayList<a> a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f1217b;

    public static final class a {
        public final boolean a;
    }

    public q(r rVar) {
        this.f1217b = rVar;
    }

    public void a(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.a(fragment, context, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void a(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.a(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void a(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.a(fragment, view, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void a(Fragment fragment, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.a(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void b(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.b(fragment, context, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void b(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.b(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void b(Fragment fragment, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.b(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void c(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.c(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void c(Fragment fragment, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.c(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void d(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.d(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void d(Fragment fragment, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.d(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void e(Fragment fragment, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.e(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void f(Fragment fragment, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.f(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }

    public void g(Fragment fragment, boolean z) {
        Fragment fragment2 = this.f1217b.p;
        if (fragment2 != null) {
            fragment2.n().l.g(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.a) {
                throw null;
            }
        }
    }
}
