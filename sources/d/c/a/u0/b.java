package d.c.a.u0;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.portableandroid.classicboy.AppClassicboy;
import d.c.a.v0.g;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b extends Fragment {
    public a.InterfaceC0100a W;
    public a X;

    @Override // androidx.fragment.app.Fragment
    public void a(Context context) {
        super.a(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void b(Bundle bundle) {
        super.b(bundle);
        c(true);
        Bundle bundle2 = this.g;
        g.a(bundle2 != null);
        String string = bundle2.getString("srcPath", "");
        String string2 = bundle2.getString("destPath", "");
        String string3 = bundle2.getString("autoRomDir", "");
        String[] stringArray = bundle2.getStringArray("assetsArray");
        g.a(stringArray != null);
        long[] longArray = bundle2.getLongArray("timestampArray");
        g.a(longArray != null);
        g.a(stringArray.length == longArray.length);
        Map<String, Long> mapA = a.a(stringArray, longArray);
        g.a(mapA != null);
        Context context = AppClassicboy.f1693b;
        this.X = new a(context, context.getAssets(), mapA, string, string2, string3, this.W);
    }

    @Override // androidx.fragment.app.Fragment
    public void y() {
        this.F = true;
        this.W = null;
    }
}
