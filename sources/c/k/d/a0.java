package c.k.d;

import androidx.fragment.app.Fragment;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1145e;
    public int f;
    public boolean g;
    public String i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList<String> n;
    public ArrayList<String> o;
    public ArrayList<Runnable> q;
    public ArrayList<a> a = new ArrayList<>();
    public boolean h = true;
    public boolean p = false;

    public static final class a {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fragment f1146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1149e;
        public int f;
        public c.n.f.b g;
        public c.n.f.b h;

        public a() {
        }

        public a(int i, Fragment fragment) {
            this.a = i;
            this.f1146b = fragment;
            c.n.f.b bVar = c.n.f.b.RESUMED;
            this.g = bVar;
            this.h = bVar;
        }

        public a(int i, Fragment fragment, c.n.f.b bVar) {
            this.a = i;
            this.f1146b = fragment;
            this.g = fragment.Q;
            this.h = bVar;
        }
    }

    public a0(n nVar, ClassLoader classLoader) {
    }

    public abstract int a();

    public a0 a(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        a(i, fragment, str, 2);
        return this;
    }

    public a0 a(Fragment fragment) {
        a(new a(3, fragment));
        return this;
    }

    public a0 a(Fragment fragment, c.n.f.b bVar) {
        a(new a(10, fragment, bVar));
        return this;
    }

    public void a(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder sbA = d.a.a.a.a.a("Fragment ");
            sbA.append(cls.getCanonicalName());
            sbA.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(sbA.toString());
        }
        if (str != null) {
            String str2 = fragment.y;
            if (str2 != null && !str.equals(str2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Can't change tag of fragment ");
                sb.append(fragment);
                sb.append(": was ");
                throw new IllegalStateException(d.a.a.a.a.a(sb, fragment.y, " now ", str));
            }
            fragment.y = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.w;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.w + " now " + i);
            }
            fragment.w = i;
            fragment.x = i;
        }
        a(new a(i2, fragment));
    }

    public void a(a aVar) {
        this.a.add(aVar);
        aVar.f1147c = this.f1142b;
        aVar.f1148d = this.f1143c;
        aVar.f1149e = this.f1144d;
        aVar.f = this.f1145e;
    }

    public abstract void b();
}
