package c.m.n;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class k {
    public static Rect a = new Rect();

    public static int a(View view, j.a aVar, int i) {
        View viewFindViewById;
        int height;
        e.d dVar = (e.d) view.getLayoutParams();
        int i2 = aVar.a;
        if (i2 == 0 || (viewFindViewById = view.findViewById(i2)) == null) {
            viewFindViewById = view;
        }
        int paddingBottom = aVar.f1295c;
        if (i != 0) {
            if (aVar.f1297e) {
                float f = aVar.f1296d;
                if (f == 0.0f) {
                    paddingBottom += viewFindViewById.getPaddingTop();
                } else if (f == 100.0f) {
                    paddingBottom -= viewFindViewById.getPaddingBottom();
                }
            }
            if (aVar.f1296d != -1.0f) {
                if (viewFindViewById != view) {
                    height = viewFindViewById.getHeight();
                } else {
                    if (dVar == null) {
                        throw null;
                    }
                    height = (viewFindViewById.getHeight() - dVar.f) - dVar.h;
                }
                paddingBottom += (int) ((height * aVar.f1296d) / 100.0f);
            }
            if (view == viewFindViewById) {
                return paddingBottom;
            }
            Rect rect = a;
            rect.top = paddingBottom;
            ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect);
            return a.top - dVar.f;
        }
        if (view.getLayoutDirection() == 1) {
            int iA = (viewFindViewById == view ? dVar.a(viewFindViewById) : viewFindViewById.getWidth()) - paddingBottom;
            if (aVar.f1297e) {
                float f2 = aVar.f1296d;
                if (f2 == 0.0f) {
                    iA -= viewFindViewById.getPaddingRight();
                } else if (f2 == 100.0f) {
                    iA += viewFindViewById.getPaddingLeft();
                }
            }
            if (aVar.f1296d != -1.0f) {
                iA -= (int) (((viewFindViewById == view ? dVar.a(viewFindViewById) : viewFindViewById.getWidth()) * aVar.f1296d) / 100.0f);
            }
            if (view == viewFindViewById) {
                return iA;
            }
            Rect rect2 = a;
            rect2.right = iA;
            ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect2);
            return a.right + dVar.g;
        }
        if (aVar.f1297e) {
            float f3 = aVar.f1296d;
            if (f3 == 0.0f) {
                paddingBottom += viewFindViewById.getPaddingLeft();
            } else if (f3 == 100.0f) {
                paddingBottom -= viewFindViewById.getPaddingRight();
            }
        }
        if (aVar.f1296d != -1.0f) {
            paddingBottom += (int) (((viewFindViewById == view ? dVar.a(viewFindViewById) : viewFindViewById.getWidth()) * aVar.f1296d) / 100.0f);
        }
        int i3 = paddingBottom;
        if (view == viewFindViewById) {
            return i3;
        }
        Rect rect3 = a;
        rect3.left = i3;
        ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect3);
        return a.left - dVar.f1288e;
    }
}
