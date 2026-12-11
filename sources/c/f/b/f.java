package c.f.b;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class f extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f939d;

    public View getContent() {
        return this.f938c;
    }

    public int getEmptyVisibility() {
        return this.f939d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.f937b == i) {
            return;
        }
        View view = this.f938c;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.a) this.f938c.getLayoutParams()).Z = false;
            this.f938c = null;
        }
        this.f937b = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.f939d = i;
    }
}
