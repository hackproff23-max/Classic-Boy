package c.o.a;

import c.e.k;
import c.n.j;
import c.n.o;
import c.n.p;
import c.n.u;
import c.n.v;
import c.n.w;
import c.n.x;
import c.n.y;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class b extends c.o.a.a {
    public final j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1337b;

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<D>] */
    public static class a<D> extends o<D> {
        public j j;
        public C0039b<D> k;

        @Override // androidx.lifecycle.LiveData
        public void a() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void a(p<? super D> pVar) {
            super.a((p) pVar);
            this.j = null;
            this.k = null;
        }

        @Override // c.n.o
        public void a(D d2) {
            super.a(d2);
        }

        @Override // androidx.lifecycle.LiveData
        public void b() {
            throw null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            b.a.a.a.a.a((Object) null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: c.o.a.b$b, reason: collision with other inner class name */
    public static class C0039b<D> implements p<D> {
    }

    public static class c extends u {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final v f1338c = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k<a> f1339b = new k<>(10);

        public static class a implements v {
            @Override // c.n.v
            public <T extends u> T a(Class<T> cls) {
                return new c();
            }
        }

        @Override // c.n.u
        public void b() {
            if (this.f1339b.b() > 0) {
                this.f1339b.d(0);
                throw null;
            }
            k<a> kVar = this.f1339b;
            int i = kVar.f858e;
            Object[] objArr = kVar.f857d;
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = null;
            }
            kVar.f858e = 0;
            kVar.f855b = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(j jVar, y yVar) {
        this.a = jVar;
        v vVar = c.f1338c;
        String canonicalName = c.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strB = d.a.a.a.a.b("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        u uVarA = yVar.a.get(strB);
        if (!c.class.isInstance(uVarA)) {
            uVarA = vVar instanceof w ? ((w) vVar).a(strB, c.class) : vVar.a(c.class);
            u uVarPut = yVar.a.put(strB, uVarA);
            if (uVarPut != null) {
                uVarPut.b();
            }
        } else if (vVar instanceof x) {
        }
        this.f1337b = (c) uVarA;
    }

    @Override // c.o.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        c cVar = this.f1337b;
        if (cVar.f1339b.b() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (cVar.f1339b.b() <= 0) {
                return;
            }
            a aVarD = cVar.f1339b.d(0);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(cVar.f1339b.b(0));
            printWriter.print(": ");
            printWriter.println(aVarD.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        b.a.a.a.a.a((Object) this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
