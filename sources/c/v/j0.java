package c.v;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public class j0 implements k0 {
    public final WindowId a;

    public j0(View view) {
        this.a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof j0) && ((j0) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
