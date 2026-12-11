package d.b.a.b.q;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnLayoutChangeListener {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.a.h.getVisibility() == 0) {
            b bVar = this.a;
            ImageView imageView = bVar.h;
            if (bVar.a()) {
                d.b.a.b.o.b.b(bVar.p, imageView, bVar.a(imageView));
            }
        }
    }
}
