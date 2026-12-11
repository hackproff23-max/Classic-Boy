package c.v;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class r {
    public static final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f1517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f1518c;

    static {
        a = Build.VERSION.SDK_INT >= 19;
        f1517b = Build.VERSION.SDK_INT >= 18;
        f1518c = Build.VERSION.SDK_INT >= 28;
    }

    public static Animator a(Animator animator, Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008d  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x0107  */
    public static View a(ViewGroup viewGroup, View view, View view2) {
        boolean z;
        boolean zIsAttachedToWindow;
        Bitmap bitmapCreateBitmap;
        ViewGroup viewGroup2;
        int iIndexOfChild;
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        Matrix matrix = new Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        b0.a.a(view, matrix);
        b0.a.b(viewGroup, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int iRound5 = Math.round(rectF.left);
        int iRound6 = Math.round(rectF.top);
        int iRound7 = Math.round(rectF.right);
        int iRound8 = Math.round(rectF.bottom);
        ImageView imageView = new ImageView(view.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (a) {
            z = !view.isAttachedToWindow();
            if (viewGroup != null) {
                zIsAttachedToWindow = viewGroup.isAttachedToWindow();
            }
            bitmapCreateBitmap = null;
            if (!f1517b && z) {
                if (zIsAttachedToWindow) {
                    viewGroup2 = (ViewGroup) view.getParent();
                    iIndexOfChild = viewGroup2.indexOfChild(view);
                    viewGroup.getOverlay().add(view);
                }
                if (bitmapCreateBitmap != null) {
                    imageView.setImageBitmap(bitmapCreateBitmap);
                }
                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound7 - iRound5, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound8 - iRound6, 1073741824));
                imageView.layout(iRound5, iRound6, iRound7, iRound8);
                return imageView;
            }
            viewGroup2 = null;
            iIndexOfChild = 0;
            iRound = Math.round(rectF.width());
            iRound2 = Math.round(rectF.height());
            if (iRound > 0 && iRound2 > 0) {
                float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound2));
                iRound3 = Math.round(iRound * fMin);
                iRound4 = Math.round(iRound2 * fMin);
                matrix.postTranslate(-rectF.left, -rectF.top);
                matrix.postScale(fMin, fMin);
                if (f1518c) {
                    Picture picture = new Picture();
                    Canvas canvasBeginRecording = picture.beginRecording(iRound3, iRound4);
                    canvasBeginRecording.concat(matrix);
                    view.draw(canvasBeginRecording);
                    picture.endRecording();
                    bitmapCreateBitmap = Bitmap.createBitmap(picture);
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(iRound3, iRound4, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.concat(matrix);
                    view.draw(canvas);
                }
            }
            if (f1517b && z) {
                viewGroup.getOverlay().remove(view);
                viewGroup2.addView(view, iIndexOfChild);
            }
            if (bitmapCreateBitmap != null) {
                imageView.setImageBitmap(bitmapCreateBitmap);
            }
            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound7 - iRound5, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound8 - iRound6, 1073741824));
            imageView.layout(iRound5, iRound6, iRound7, iRound8);
            return imageView;
        }
        z = false;
        zIsAttachedToWindow = false;
        bitmapCreateBitmap = null;
        if (!f1517b) {
            viewGroup2 = null;
            iIndexOfChild = 0;
            iRound = Math.round(rectF.width());
            iRound2 = Math.round(rectF.height());
            if (iRound > 0) {
                float fMin2 = Math.min(1.0f, 1048576.0f / (iRound * iRound2));
                iRound3 = Math.round(iRound * fMin2);
                iRound4 = Math.round(iRound2 * fMin2);
                matrix.postTranslate(-rectF.left, -rectF.top);
                matrix.postScale(fMin2, fMin2);
                if (f1518c) {
                    Picture picture2 = new Picture();
                    Canvas canvasBeginRecording2 = picture2.beginRecording(iRound3, iRound4);
                    canvasBeginRecording2.concat(matrix);
                    view.draw(canvasBeginRecording2);
                    picture2.endRecording();
                    bitmapCreateBitmap = Bitmap.createBitmap(picture2);
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(iRound3, iRound4, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    canvas2.concat(matrix);
                    view.draw(canvas2);
                }
            }
            if (f1517b) {
                viewGroup.getOverlay().remove(view);
                viewGroup2.addView(view, iIndexOfChild);
            }
        } else {
            viewGroup2 = null;
            iIndexOfChild = 0;
            iRound = Math.round(rectF.width());
            iRound2 = Math.round(rectF.height());
            if (iRound > 0) {
                float fMin3 = Math.min(1.0f, 1048576.0f / (iRound * iRound2));
                iRound3 = Math.round(iRound * fMin3);
                iRound4 = Math.round(iRound2 * fMin3);
                matrix.postTranslate(-rectF.left, -rectF.top);
                matrix.postScale(fMin3, fMin3);
                if (f1518c) {
                    Picture picture3 = new Picture();
                    Canvas canvasBeginRecording3 = picture3.beginRecording(iRound3, iRound4);
                    canvasBeginRecording3.concat(matrix);
                    view.draw(canvasBeginRecording3);
                    picture3.endRecording();
                    bitmapCreateBitmap = Bitmap.createBitmap(picture3);
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(iRound3, iRound4, Bitmap.Config.ARGB_8888);
                    Canvas canvas3 = new Canvas(bitmapCreateBitmap);
                    canvas3.concat(matrix);
                    view.draw(canvas3);
                }
            }
            if (f1517b) {
                viewGroup.getOverlay().remove(view);
                viewGroup2.addView(view, iIndexOfChild);
            }
        }
        if (bitmapCreateBitmap != null) {
            imageView.setImageBitmap(bitmapCreateBitmap);
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound7 - iRound5, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound8 - iRound6, 1073741824));
        imageView.layout(iRound5, iRound6, iRound7, iRound8);
        return imageView;
    }
}
