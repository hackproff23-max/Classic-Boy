package c.b.q;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.portableandroid.classicboy.EmuFunction;

/* JADX INFO: loaded from: classes.dex */
public class b1 {
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowManager.LayoutParams f641d = new WindowManager.LayoutParams();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f642e = new Rect();
    public final int[] f = new int[2];
    public final int[] g = new int[2];

    public b1(Context context) {
        this.a = context;
        View viewInflate = LayoutInflater.from(context).inflate(c.b.g.abc_tooltip, (ViewGroup) null);
        this.f639b = viewInflate;
        this.f640c = (TextView) viewInflate.findViewById(c.b.f.message);
        this.f641d.setTitle(b1.class.getSimpleName());
        this.f641d.packageName = this.a.getPackageName();
        WindowManager.LayoutParams layoutParams = this.f641d;
        layoutParams.type = EmuFunction.CB_SIGNAL_GROUP_COMMAND;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = c.b.i.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public void a() {
        if (this.f639b.getParent() != null) {
            ((WindowManager) this.a.getSystemService("window")).removeView(this.f639b);
        }
    }
}
