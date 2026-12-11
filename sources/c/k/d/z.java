package c.k.d;

import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class z {
    public final ArrayList<Fragment> a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, x> f1250b = new HashMap<>();

    public void a() {
        this.f1250b.values().removeAll(Collections.singleton(null));
    }

    public void a(int i) {
        Iterator<Fragment> it = this.a.iterator();
        while (it.hasNext()) {
            x xVar = this.f1250b.get(it.next().f);
            if (xVar != null) {
                xVar.f1245c = i;
            }
        }
        for (x xVar2 : this.f1250b.values()) {
            if (xVar2 != null) {
                xVar2.f1245c = i;
            }
        }
    }

    public void a(Fragment fragment) {
        if (this.a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.a) {
            this.a.add(fragment);
        }
        fragment.l = true;
    }

    public boolean a(String str) {
        return this.f1250b.containsKey(str);
    }

    public Fragment b(String str) {
        x xVar = this.f1250b.get(str);
        if (xVar != null) {
            return xVar.f1244b;
        }
        return null;
    }

    public List<Fragment> b() {
        ArrayList arrayList = new ArrayList();
        Iterator<x> it = this.f1250b.values().iterator();
        while (it.hasNext()) {
            x next = it.next();
            arrayList.add(next != null ? next.f1244b : null);
        }
        return arrayList;
    }

    public void b(Fragment fragment) {
        synchronized (this.a) {
            this.a.remove(fragment);
        }
        fragment.l = false;
    }

    public List<Fragment> c() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public ArrayList<String> d() {
        synchronized (this.a) {
            if (this.a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.a.size());
            for (Fragment fragment : this.a) {
                arrayList.add(fragment.f);
                if (r.c(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.f + "): " + fragment);
                }
            }
            return arrayList;
        }
    }
}
