package d.b.a.b.y;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dialog f2239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2242e;

    public a(Dialog dialog, Rect rect) {
        this.f2239b = dialog;
        this.f2240c = rect.left;
        this.f2241d = rect.top;
        this.f2242e = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f2240c;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f2241d;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(4);
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i = this.f2242e;
            motionEventObtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.f2239b.onTouchEvent(motionEventObtain);
    }
}
