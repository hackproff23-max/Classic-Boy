package d.b.a.b.c0;

import android.annotation.SuppressLint;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class o extends ImageButton {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2022b;

    public final void a(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f2022b = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f2022b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f2022b = i;
    }
}
