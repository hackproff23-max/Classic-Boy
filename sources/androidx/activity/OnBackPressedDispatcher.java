package androidx.activity;

import c.a.b;
import c.k.d.r;
import c.n.f;
import c.n.h;
import c.n.j;
import c.n.k;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public final Runnable a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<b> f66b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements h, c.a.a {
        public final f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f67b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c.a.a f68c;

        public LifecycleOnBackPressedCancellable(f fVar, b bVar) {
            this.a = fVar;
            this.f67b = bVar;
            fVar.a(this);
        }

        @Override // c.n.h
        public void a(j jVar, f.a aVar) {
            if (aVar == f.a.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                b bVar = this.f67b;
                onBackPressedDispatcher.f66b.add(bVar);
                a aVar2 = onBackPressedDispatcher.new a(bVar);
                bVar.f443b.add(aVar2);
                this.f68c = aVar2;
                return;
            }
            if (aVar != f.a.ON_STOP) {
                if (aVar == f.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                c.a.a aVar3 = this.f68c;
                if (aVar3 != null) {
                    aVar3.cancel();
                }
            }
        }

        @Override // c.a.a
        public void cancel() {
            ((k) this.a).a.remove(this);
            this.f67b.f443b.remove(this);
            c.a.a aVar = this.f68c;
            if (aVar != null) {
                aVar.cancel();
                this.f68c = null;
            }
        }
    }

    public class a implements c.a.a {
        public final b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // c.a.a
        public void cancel() {
            OnBackPressedDispatcher.this.f66b.remove(this.a);
            this.a.f443b.remove(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.a = runnable;
    }

    public void a() {
        Iterator<b> itDescendingIterator = this.f66b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.a) {
                r rVar = r.this;
                rVar.d(true);
                if (rVar.h.a) {
                    rVar.j();
                    return;
                } else {
                    rVar.g.a();
                    return;
                }
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
