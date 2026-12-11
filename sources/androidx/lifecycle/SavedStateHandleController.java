package androidx.lifecycle;

import c.n.f;
import c.n.h;
import c.n.j;
import c.n.k;
import c.n.u;
import c.n.y;
import c.n.z;
import c.u.c;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements h {
    public boolean a;

    /* JADX INFO: renamed from: androidx.lifecycle.SavedStateHandleController$1, reason: invalid class name */
    public final class AnonymousClass1 implements h {
        public final /* synthetic */ f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c.u.a f301b;

        @Override // c.n.h
        public void a(j jVar, f.a aVar) {
            if (aVar == f.a.ON_START) {
                ((k) this.a).a.remove(this);
                this.f301b.a(a.class);
            }
        }
    }

    public static final class a implements c.u.a.InterfaceC0047a {
        @Override // c.u.a.InterfaceC0047a
        public void a(c cVar) {
            boolean z;
            if (!(cVar instanceof z)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            y yVarE = ((z) cVar).e();
            c.u.a aVarC = cVar.c();
            if (yVarE == null) {
                throw null;
            }
            Iterator it = new HashSet(yVarE.a.keySet()).iterator();
            while (it.hasNext()) {
                u uVar = yVarE.a.get((String) it.next());
                f fVarA = cVar.a();
                SavedStateHandleController savedStateHandleController = (SavedStateHandleController) uVar.a("androidx.lifecycle.savedstate.vm.tag");
                if (savedStateHandleController != null && !(z = savedStateHandleController.a)) {
                    if (z) {
                        throw new IllegalStateException("Already attached to lifecycleOwner");
                    }
                    savedStateHandleController.a = true;
                    fVarA.a(savedStateHandleController);
                    throw null;
                }
            }
            if (new HashSet(yVarE.a.keySet()).isEmpty()) {
                return;
            }
            aVarC.a(a.class);
        }
    }

    @Override // c.n.h
    public void a(j jVar, f.a aVar) {
        if (aVar == f.a.ON_DESTROY) {
            this.a = false;
            ((k) jVar.a()).a.remove(this);
        }
    }
}
