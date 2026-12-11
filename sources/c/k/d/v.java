package c.k.d;

import android.util.Log;
import androidx.fragment.app.Fragment;
import com.amazonaws.util.RuntimeHttpUtils;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class v extends c.n.u {
    public static final c.n.v h = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1239e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, Fragment> f1236b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, v> f1237c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, c.n.y> f1238d = new HashMap<>();
    public boolean f = false;
    public boolean g = false;

    public static class a implements c.n.v {
        @Override // c.n.v
        public <T extends c.n.u> T a(Class<T> cls) {
            return new v(true);
        }
    }

    public v(boolean z) {
        this.f1239e = z;
    }

    public boolean a(Fragment fragment) {
        if (this.f1236b.containsKey(fragment.f)) {
            return this.f1239e ? this.f : !this.g;
        }
        return true;
    }

    @Override // c.n.u
    public void b() {
        if (r.c(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        return this.f1236b.equals(vVar.f1236b) && this.f1237c.equals(vVar.f1237c) && this.f1238d.equals(vVar.f1238d);
    }

    public int hashCode() {
        return this.f1238d.hashCode() + ((this.f1237c.hashCode() + (this.f1236b.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f1236b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(RuntimeHttpUtils.COMMA);
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f1237c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(RuntimeHttpUtils.COMMA);
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1238d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(RuntimeHttpUtils.COMMA);
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
