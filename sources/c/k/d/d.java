package c.k.d;

import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public class d extends k {
    public final /* synthetic */ Fragment a;

    public d(Fragment fragment) {
        this.a = fragment;
    }

    @Override // c.k.d.k
    public View a(int i) {
        View view = this.a.H;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + this + " does not have a view");
    }

    @Override // c.k.d.k
    public boolean d() {
        return this.a.H != null;
    }
}
