package b.a.a.a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.TypeConverter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AppOpsManager;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Property;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.ActionMode;
import android.view.Gravity;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CompoundButton;
import android.widget.EdgeEffect;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import c.b.q.a1;
import c.b.q.e1;
import c.f.a.h.c;
import c.f.a.h.d;
import c.f.a.h.f;
import c.f.a.h.i;
import c.f.a.h.j;
import c.f.a.h.l;
import c.h.e.c.b;
import c.k.d.k;
import c.s.d.t;
import c.v.g;
import c.v.h;
import c.v.x;
import c.w.a.a.e;
import com.amazonaws.services.s3.internal.Constants;
import d.b.a.a.b.l.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean A;
    public static Field a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class<?> f435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f437e;
    public static boolean f;
    public static Field g;
    public static boolean h;
    public static Method i;
    public static boolean j;
    public static Method k;
    public static boolean l;
    public static Field m;
    public static boolean n;
    public static Field o;
    public static boolean p;
    public static Method q;
    public static boolean r;
    public static Field s;
    public static boolean t;
    public static LayoutTransition u;
    public static Field v;
    public static boolean w;
    public static Method x;
    public static boolean y;
    public static Method z;

    public static float a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i2, float f2) {
        return !a(xmlPullParser, str) ? f2 : typedArray.getFloat(i2, f2);
    }

    public static int a(int i2) {
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalArgumentException();
    }

    public static int a(int i2, int i3) {
        return Build.VERSION.SDK_INT >= 17 ? Gravity.getAbsoluteGravity(i2, i3) : i2 & (-8388609);
    }

    public static int a(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static int a(Context context, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId != 0 ? i2 : i3;
    }

    public static int a(Context context, String str) {
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        String strPermissionToOp = Build.VERSION.SDK_INT >= 23 ? AppOpsManager.permissionToOp(str) : null;
        if (strPermissionToOp != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            if ((Build.VERSION.SDK_INT >= 23 ? ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName) : 1) != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static int a(TypedArray typedArray, int i2, int i3, int i4) {
        return typedArray.getResourceId(i2, typedArray.getResourceId(i3, i4));
    }

    public static int a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i2, int i3) {
        return !a(xmlPullParser, str) ? i3 : typedArray.getColor(i2, i3);
    }

    public static int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return Build.VERSION.SDK_INT >= 17 ? marginLayoutParams.getMarginEnd() : marginLayoutParams.rightMargin;
    }

    public static int a(RecyclerView.a0 a0Var, t tVar, View view, View view2, RecyclerView.o oVar, boolean z2) {
        if (oVar.d() == 0 || a0Var.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return Math.abs(oVar.j(view) - oVar.j(view2)) + 1;
        }
        return Math.min(tVar.g(), tVar.a(view2) - tVar.d(view));
    }

    public static int a(RecyclerView.a0 a0Var, t tVar, View view, View view2, RecyclerView.o oVar, boolean z2, boolean z3) {
        if (oVar.d() == 0 || a0Var.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z3 ? Math.max(0, (a0Var.a() - Math.max(oVar.j(view), oVar.j(view2))) - 1) : Math.max(0, Math.min(oVar.j(view), oVar.j(view2)));
        if (z2) {
            return Math.round((iMax * (Math.abs(tVar.a(view2) - tVar.d(view)) / (Math.abs(oVar.j(view) - oVar.j(view2)) + 1))) + (tVar.f() - tVar.d(view)));
        }
        return iMax;
    }

    public static int a(d dVar) {
        if (dVar.e() == d.a.MATCH_CONSTRAINT) {
            int iD = (int) (dVar.H == 0 ? dVar.d() * dVar.G : dVar.d() / dVar.G);
            dVar.f(iD);
            return iD;
        }
        if (dVar.i() != d.a.MATCH_CONSTRAINT) {
            return -1;
        }
        int iJ = (int) (dVar.H == 1 ? dVar.j() * dVar.G : dVar.j() / dVar.G);
        dVar.e(iJ);
        return iJ;
    }

    public static int a(d dVar, int i2) {
        c cVar;
        int i3 = i2 * 2;
        c[] cVarArr = dVar.A;
        c cVar2 = cVarArr[i3];
        c cVar3 = cVarArr[i3 + 1];
        c cVar4 = cVar2.f888d;
        if (cVar4 == null) {
            return 0;
        }
        d dVar2 = cVar4.f886b;
        d dVar3 = dVar.D;
        if (dVar2 != dVar3 || (cVar = cVar3.f888d) == null || cVar.f886b != dVar3) {
            return 0;
        }
        return (int) ((((dVar3.c(i2) - cVar2.a()) - cVar3.a()) - dVar.c(i2)) * (i2 == 0 ? dVar.V : dVar.W));
    }

    public static int a(d dVar, int i2, boolean z2, int i3) {
        int iD;
        int i4;
        int i5;
        int i6;
        int i7;
        int iJ;
        int i8;
        int i9;
        d dVar2;
        int iMax = 0;
        if (!dVar.b0) {
            return 0;
        }
        boolean z3 = dVar.w.f888d != null && i2 == 1;
        if (z2) {
            i4 = dVar.Q;
            iD = dVar.d() - dVar.Q;
            i6 = i2 * 2;
            i5 = i6 + 1;
        } else {
            int iD2 = dVar.d();
            iD = dVar.Q;
            i4 = iD2 - iD;
            i5 = i2 * 2;
            i6 = i5 + 1;
        }
        c[] cVarArr = dVar.A;
        if (cVarArr[i5].f888d == null || cVarArr[i6].f888d != null) {
            i7 = 1;
        } else {
            i7 = -1;
            int i10 = i5;
            i5 = i6;
            i6 = i10;
        }
        int i11 = z3 ? i3 - i4 : i3;
        int iA = a(dVar, i2) + (dVar.A[i6].a() * i7);
        int i12 = i11 + iA;
        int iJ2 = (i2 == 0 ? dVar.j() : dVar.d()) * i7;
        Iterator<l> it = dVar.A[i6].a.a.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, a(((j) it.next()).f913c.f886b, i2, z2, i12));
        }
        int iMax2 = 0;
        for (Iterator<l> it2 = dVar.A[i5].a.a.iterator(); it2.hasNext(); it2 = it2) {
            iMax2 = Math.max(iMax2, a(((j) it2.next()).f913c.f886b, i2, z2, iJ2 + i12));
        }
        if (z3) {
            iMax -= i4;
            iJ = iMax2 + iD;
        } else {
            iJ = iMax2 + ((i2 == 0 ? dVar.j() : dVar.d()) * i7);
        }
        if (i2 == 1) {
            Iterator<l> it3 = dVar.w.a.a.iterator();
            int iMax3 = 0;
            while (it3.hasNext()) {
                Iterator<l> it4 = it3;
                int i13 = i5;
                iMax3 = Math.max(iMax3, a(((j) it3.next()).f913c.f886b, i2, z2, i7 == 1 ? i4 + i12 : (iD * i7) + i12));
                it3 = it4;
                i5 = i13;
            }
            i8 = i5;
            i9 = (dVar.w.a.a.size() <= 0 || z3) ? iMax3 : i7 == 1 ? iMax3 + i4 : iMax3 - iD;
        } else {
            i8 = i5;
            i9 = 0;
        }
        int iMax4 = Math.max(iMax, Math.max(iJ, i9)) + iA;
        int i14 = iJ2 + i12;
        if (i7 == -1) {
            i14 = i12;
            i12 = i14;
        }
        if (z2) {
            i.a(dVar, i2, i12);
            dVar.a(i12, i14, i2);
        } else {
            dVar.p.a(dVar, i2);
            if (i2 == 0) {
                dVar.K = i12;
            } else if (i2 == 1) {
                dVar.L = i12;
            }
        }
        if (dVar.b(i2) == d.a.MATCH_CONSTRAINT && dVar.G != 0.0f) {
            dVar.p.a(dVar, i2);
        }
        c[] cVarArr2 = dVar.A;
        if (cVarArr2[i6].f888d != null && cVarArr2[i8].f888d != null && cVarArr2[i6].f888d.f886b == (dVar2 = dVar.D) && cVarArr2[i8].f888d.f886b == dVar2) {
            dVar.p.a(dVar, i2);
        }
        return iMax4;
    }

    public static int a(f fVar, int i2) {
        int i3 = i2 * 2;
        List<d> list = null;
        if (fVar == null) {
            throw null;
        }
        if (i2 == 0) {
            list = fVar.f;
        } else if (i2 == 1) {
            list = fVar.g;
        }
        int size = list.size();
        int iMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            d dVar = list.get(i4);
            c[] cVarArr = dVar.A;
            int i5 = i3 + 1;
            iMax = Math.max(iMax, a(dVar, i2, cVarArr[i5].f888d == null || !(cVarArr[i3].f888d == null || cVarArr[i5].f888d == null), 0));
        }
        fVar.f912e[i2] = iMax;
        return iMax;
    }

    public static int a(Object... objArr) {
        int i2 = Build.VERSION.SDK_INT;
        return Arrays.hashCode(objArr);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x023f A[PHI: r14
      0x023f: PHI (r14v6 float) = (r14v5 float), (r14v7 float) binds: [B:115:0x0236, B:118:0x023d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0303  */
    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i2, float f2) throws XmlPullParserException, IOException {
        int i3;
        PropertyValuesHolder[] propertyValuesHolderArr;
        String str;
        int i4;
        PropertyValuesHolder propertyValuesHolderA;
        int size;
        Keyframe keyframeOfFloat;
        ValueAnimator valueAnimatorA;
        resources = resources;
        theme = theme;
        int depth = xmlPullParser.getDepth();
        Animator animator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            int i5 = 3;
            boolean z2 = false;
            if (next == 3 && xmlPullParser.getDepth() <= depth) {
                break;
            }
            int i6 = 1;
            if (next == 1) {
                break;
            }
            int i7 = 2;
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    valueAnimatorA = new ObjectAnimator();
                    a(context, resources, theme, attributeSet, valueAnimatorA, f2, xmlPullParser);
                } else {
                    if (name.equals("animator")) {
                        valueAnimatorA = a(context, resources, theme, attributeSet, (ValueAnimator) null, f2, xmlPullParser);
                    } else if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray typedArrayA = a(resources, theme, attributeSet, c.w.a.a.a.h);
                        a(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, b(typedArrayA, xmlPullParser, "ordering", 0, 0), f2);
                        typedArrayA.recycle();
                        i3 = depth;
                        animator = animatorSet2;
                    } else {
                        String str2 = "propertyValuesHolder";
                        if (!name.equals("propertyValuesHolder")) {
                            StringBuilder sbA = d.a.a.a.a.a("Unknown animator name: ");
                            sbA.append(xmlPullParser.getName());
                            throw new RuntimeException(sbA.toString());
                        }
                        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
                        ArrayList arrayList2 = null;
                        while (true) {
                            int eventType = xmlPullParser.getEventType();
                            if (eventType == i5 || eventType == i6) {
                                break;
                            }
                            if (eventType != i7) {
                                xmlPullParser.next();
                            } else {
                                if (xmlPullParser.getName().equals(str2)) {
                                    TypedArray typedArrayA2 = a(resources, theme, attributeSetAsAttributeSet, c.w.a.a.a.i);
                                    String strA = a(typedArrayA2, xmlPullParser, "propertyName", i5);
                                    int iB = b(typedArrayA2, xmlPullParser, "valueType", i7, 4);
                                    ArrayList arrayList3 = null;
                                    int i8 = iB;
                                    while (true) {
                                        int next2 = xmlPullParser.next();
                                        if (next2 == i5) {
                                            break;
                                        }
                                        int i9 = i5;
                                        if (next2 == 1) {
                                            break;
                                        }
                                        if (xmlPullParser.getName().equals("keyframe")) {
                                            if (i8 == 4) {
                                                TypedArray typedArrayA3 = a(resources, theme, Xml.asAttributeSet(xmlPullParser), c.w.a.a.a.j);
                                                TypedValue typedValuePeekValue = !a(xmlPullParser, "value") ? null : typedArrayA3.peekValue(0);
                                                i8 = ((typedValuePeekValue != null) && b(typedValuePeekValue.type)) ? 3 : 0;
                                                typedArrayA3.recycle();
                                            }
                                            String str3 = str2;
                                            TypedArray typedArrayA4 = a(resources, theme, Xml.asAttributeSet(xmlPullParser), c.w.a.a.a.j);
                                            float fA = a(typedArrayA4, xmlPullParser, "fraction", 3, -1.0f);
                                            TypedValue typedValuePeekValue2 = !a(xmlPullParser, "value") ? null : typedArrayA4.peekValue(0);
                                            boolean z3 = typedValuePeekValue2 != null;
                                            int i10 = depth;
                                            int i11 = i8 == 4 ? (z3 && b(typedValuePeekValue2.type)) ? 3 : 0 : i8;
                                            if (!z3) {
                                                keyframeOfFloat = i11 == 0 ? Keyframe.ofFloat(fA) : Keyframe.ofInt(fA);
                                            } else if (i11 != 0) {
                                                keyframeOfFloat = (i11 == 1 || i11 == 3) ? Keyframe.ofInt(fA, b(typedArrayA4, xmlPullParser, "value", 0, 0)) : null;
                                            } else {
                                                keyframeOfFloat = Keyframe.ofFloat(fA, a(typedArrayA4, xmlPullParser, "value", 0, 0.0f));
                                            }
                                            int resourceId = !a(xmlPullParser, "interpolator") ? 0 : typedArrayA4.getResourceId(1, 0);
                                            if (resourceId > 0) {
                                                keyframeOfFloat.setInterpolator(a(context, resourceId));
                                            }
                                            typedArrayA4.recycle();
                                            if (keyframeOfFloat != null) {
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                arrayList3.add(keyframeOfFloat);
                                            }
                                            xmlPullParser.next();
                                            i5 = 3;
                                            str2 = str3;
                                            depth = i10;
                                        } else {
                                            i5 = i9;
                                        }
                                    }
                                    str = str2;
                                    i4 = depth;
                                    if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                        i5 = 3;
                                        propertyValuesHolderA = null;
                                    } else {
                                        Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                        Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                        float fraction = keyframe2.getFraction();
                                        if (fraction < 1.0f) {
                                            if (fraction < 0.0f) {
                                                keyframe2.setFraction(1.0f);
                                            } else {
                                                arrayList3.add(arrayList3.size(), a(keyframe2, 1.0f));
                                                size++;
                                            }
                                        }
                                        float fraction2 = keyframe.getFraction();
                                        if (fraction2 != 0.0f) {
                                            if (fraction2 < 0.0f) {
                                                keyframe.setFraction(0.0f);
                                            } else {
                                                arrayList3.add(0, a(keyframe, 0.0f));
                                                size++;
                                            }
                                        }
                                        Keyframe[] keyframeArr = new Keyframe[size];
                                        arrayList3.toArray(keyframeArr);
                                        int i12 = 0;
                                        while (i12 < size) {
                                            Keyframe keyframe3 = keyframeArr[i12];
                                            float f3 = 0.0f;
                                            if (keyframe3.getFraction() < 0.0f) {
                                                if (i12 == 0) {
                                                    keyframe3.setFraction(f3);
                                                } else {
                                                    int i13 = size - 1;
                                                    f3 = 1.0f;
                                                    if (i12 == i13) {
                                                        keyframe3.setFraction(f3);
                                                    } else {
                                                        int i14 = i12;
                                                        for (int i15 = i12 + 1; i15 < i13 && keyframeArr[i15].getFraction() < 0.0f; i15++) {
                                                            i14 = i15;
                                                        }
                                                        float fraction3 = (keyframeArr[i14 + 1].getFraction() - keyframeArr[i12 - 1].getFraction()) / ((i14 - i12) + 2);
                                                        int i16 = i12;
                                                        while (i16 <= i14) {
                                                            keyframeArr[i16].setFraction(keyframeArr[i16 - 1].getFraction() + fraction3);
                                                            i16++;
                                                            size = size;
                                                        }
                                                    }
                                                }
                                            }
                                            i12++;
                                            size = size;
                                        }
                                        propertyValuesHolderA = PropertyValuesHolder.ofKeyframe(strA, keyframeArr);
                                        i5 = 3;
                                        if (i8 == 3) {
                                            propertyValuesHolderA.setEvaluator(e.a);
                                        }
                                    }
                                    if (propertyValuesHolderA == null) {
                                        propertyValuesHolderA = a(typedArrayA2, iB, 0, 1, strA);
                                    }
                                    if (propertyValuesHolderA != null) {
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(propertyValuesHolderA);
                                    }
                                    typedArrayA2.recycle();
                                } else {
                                    str = str2;
                                    i4 = depth;
                                }
                                xmlPullParser.next();
                                i6 = 1;
                                i7 = 2;
                                resources = resources;
                                theme = theme;
                                attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                                str2 = str;
                                depth = i4;
                            }
                        }
                        i3 = depth;
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            propertyValuesHolderArr = new PropertyValuesHolder[size2];
                            for (int i17 = 0; i17 < size2; i17++) {
                                propertyValuesHolderArr[i17] = (PropertyValuesHolder) arrayList2.get(i17);
                            }
                        } else {
                            propertyValuesHolderArr = null;
                        }
                        if (propertyValuesHolderArr != null && (animator instanceof ValueAnimator)) {
                            ((ValueAnimator) animator).setValues(propertyValuesHolderArr);
                        }
                        z2 = true;
                    }
                    if (animatorSet != null && !z2) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(animator);
                    }
                    resources = resources;
                    theme = theme;
                    depth = i3;
                }
                animator = valueAnimatorA;
                i3 = depth;
                if (animatorSet != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animator);
                }
                resources = resources;
                theme = theme;
                depth = i3;
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                animatorArr[i18] = (Animator) it.next();
                i18++;
            }
            if (i2 == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animator;
    }

    public static Animator a(View view, TransitionValues transitionValues, int i2, int i3, float f2, float f3, float f4, float f5, TimeInterpolator timeInterpolator, Transition transition) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.view.getTag(c.m.f.transitionPosition);
        if (iArr != null) {
            f2 = (iArr[0] - i2) + translationX;
            f3 = (iArr[1] - i3) + translationY;
        }
        int iRound = Math.round(f2 - translationX) + i2;
        int iRound2 = Math.round(f3 - translationY) + i3;
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        Path path = new Path();
        path.moveTo(f2, f3);
        path.lineTo(f4, f5);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, (Property<View, Float>) View.TRANSLATION_Y, path);
        c.m.m.a aVar = new c.m.m.a(view, transitionValues.view, iRound, iRound2, translationX, translationY);
        transition.addListener(aVar);
        objectAnimatorOfFloat.addListener(aVar);
        objectAnimatorOfFloat.addPauseListener(aVar);
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        return objectAnimatorOfFloat;
    }

    public static Keyframe a(Keyframe keyframe, float f2) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f2);
        }
        return keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f2) : Keyframe.ofObject(f2);
    }

    public static <T> ObjectAnimator a(T t2, Property<T, PointF> property, Path path) {
        return Build.VERSION.SDK_INT >= 21 ? ObjectAnimator.ofObject(t2, property, (TypeConverter) null, path) : ObjectAnimator.ofFloat(t2, new g(property, path), 0.0f, 1.0f);
    }

    public static PropertyValuesHolder a(TypedArray typedArray, int i2, int i3, int i4, String str) {
        int color;
        PropertyValuesHolder propertyValuesHolderOfInt;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue != null;
        int i5 = z2 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i4);
        boolean z3 = typedValuePeekValue2 != null;
        int i6 = z3 ? typedValuePeekValue2.type : 0;
        if (i2 == 4) {
            i2 = ((z2 && b(i5)) || (z3 && b(i6))) ? 3 : 0;
        }
        boolean z4 = i2 == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i2 == 2) {
            String string = typedArray.getString(i3);
            String string2 = typedArray.getString(i4);
            c.h.f.c[] cVarArrA = a(string);
            c.h.f.c[] cVarArrA2 = a(string2);
            if (cVarArrA == null && cVarArrA2 == null) {
                return null;
            }
            if (cVarArrA == null) {
                if (cVarArrA2 != null) {
                    return PropertyValuesHolder.ofObject(str, new c.w.a.a.d(), cVarArrA2);
                }
                return null;
            }
            c.w.a.a.d dVar = new c.w.a.a.d();
            if (cVarArrA2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, dVar, cVarArrA);
            } else {
                if (!a(cVarArrA, cVarArrA2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, dVar, cVarArrA, cVarArrA2);
            }
            return propertyValuesHolderOfObject;
        }
        e eVar = i2 == 3 ? e.a : null;
        if (z4) {
            if (z2) {
                float dimension = i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f);
                if (z3) {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension, i6 == 5 ? typedArray.getDimension(i4, 0.0f) : typedArray.getFloat(i4, 0.0f));
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, i6 == 5 ? typedArray.getDimension(i4, 0.0f) : typedArray.getFloat(i4, 0.0f));
            }
        } else {
            if (!z2) {
                if (z3) {
                    if (i6 == 5) {
                        color = (int) typedArray.getDimension(i4, 0.0f);
                    } else {
                        color = b(i6) ? typedArray.getColor(i4, 0) : typedArray.getInt(i4, 0);
                    }
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
                }
                if (propertyValuesHolder == null && eVar != null) {
                    propertyValuesHolder.setEvaluator(eVar);
                    return propertyValuesHolder;
                }
            }
            if (i5 == 5) {
                color2 = (int) typedArray.getDimension(i3, 0.0f);
            } else {
                color2 = b(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
            }
            if (z3) {
                if (i6 == 5) {
                    color3 = (int) typedArray.getDimension(i4, 0.0f);
                } else {
                    color3 = b(i6) ? typedArray.getColor(i4, 0) : typedArray.getInt(i4, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        }
        propertyValuesHolder = propertyValuesHolderOfInt;
        return propertyValuesHolder == null ? propertyValuesHolder : propertyValuesHolder;
    }

    public static ValueAnimator a(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f2, XmlPullParser xmlPullParser) {
        ValueAnimator valueAnimator2;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        TypedArray typedArrayA = a(resources, theme, attributeSet, c.w.a.a.a.g);
        TypedArray typedArrayA2 = a(resources, theme, attributeSet, c.w.a.a.a.k);
        ValueAnimator valueAnimator4 = valueAnimator == null ? new ValueAnimator() : valueAnimator;
        long jB = b(typedArrayA, xmlPullParser, "duration", 1, 300);
        int resourceId = 0;
        long jB2 = b(typedArrayA, xmlPullParser, "startOffset", 2, 0);
        int iB = b(typedArrayA, xmlPullParser, "valueType", 7, 4);
        if (a(xmlPullParser, "valueFrom") && a(xmlPullParser, "valueTo")) {
            if (iB == 4) {
                TypedValue typedValuePeekValue = typedArrayA.peekValue(5);
                boolean z2 = typedValuePeekValue != null;
                int i2 = z2 ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayA.peekValue(6);
                boolean z3 = typedValuePeekValue2 != null;
                iB = ((z2 && b(i2)) || (z3 && b(z3 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderA = a(typedArrayA, iB, 5, 6, "");
            if (propertyValuesHolderA != null) {
                valueAnimator4.setValues(propertyValuesHolderA);
            }
        }
        valueAnimator4.setDuration(jB);
        valueAnimator4.setStartDelay(jB2);
        valueAnimator4.setRepeatCount(b(typedArrayA, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator4.setRepeatMode(b(typedArrayA, xmlPullParser, "repeatMode", 4, 1));
        if (typedArrayA2 != null) {
            ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator4;
            String strA = a(typedArrayA2, xmlPullParser, "pathData", 1);
            if (strA != null) {
                String strA2 = a(typedArrayA2, xmlPullParser, "propertyXName", 2);
                String strA3 = a(typedArrayA2, xmlPullParser, "propertyYName", 3);
                if (strA2 == null && strA3 == null) {
                    throw new InflateException(typedArrayA2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathB = b(strA);
                float f3 = 0.5f * f2;
                PathMeasure pathMeasure = new PathMeasure(pathB, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathB, false);
                int iMin = Math.min(100, ((int) (length / f3)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f4 = length / (iMin - 1);
                valueAnimator2 = valueAnimator4;
                typedArray = typedArrayA;
                int i3 = 0;
                float f5 = 0.0f;
                while (true) {
                    if (resourceId >= iMin) {
                        break;
                    }
                    int i4 = iMin;
                    pathMeasure2.getPosTan(f5 - ((Float) arrayList.get(i3)).floatValue(), fArr3, null);
                    fArr[resourceId] = fArr3[0];
                    fArr2[resourceId] = fArr3[1];
                    f5 += f4;
                    int i5 = i3 + 1;
                    if (i5 < arrayList.size() && f5 > ((Float) arrayList.get(i5)).floatValue()) {
                        pathMeasure2.nextContour();
                        i3 = i5;
                    }
                    resourceId++;
                    iMin = i4;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strA2 != null ? PropertyValuesHolder.ofFloat(strA2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strA3 != null ? PropertyValuesHolder.ofFloat(strA3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator2 = valueAnimator4;
                typedArray = typedArrayA;
                objectAnimator.setPropertyName(a(typedArrayA2, xmlPullParser, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator4;
            typedArray = typedArrayA;
        }
        if (a(xmlPullParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(a(context, resourceId));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (typedArrayA2 != null) {
            typedArrayA2.recycle();
        }
        return valueAnimator3;
    }

    public static Intent a(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strB = b((Context) activity, activity.getComponentName());
            if (strB == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activity, strB);
            try {
                return b((Context) activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strB + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static Intent a(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strB = b(context, componentName);
        if (strB == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strB);
        return b(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return a(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int i2;
        int attributeCount;
        int i3;
        int i4;
        int i5;
        int attributeNameResource;
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        int i6 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr = new int[20];
        int i7 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i6 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                int[] iArr2 = c.h.c.ColorStateListItem;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr2) : theme.obtainStyledAttributes(attributeSet, iArr2, 0, 0);
                int color = typedArrayObtainAttributes.getColor(c.h.c.ColorStateListItem_android_color, -65281);
                float f2 = 1.0f;
                if (typedArrayObtainAttributes.hasValue(c.h.c.ColorStateListItem_android_alpha)) {
                    i2 = c.h.c.ColorStateListItem_android_alpha;
                } else {
                    if (typedArrayObtainAttributes.hasValue(c.h.c.ColorStateListItem_alpha)) {
                        i2 = c.h.c.ColorStateListItem_alpha;
                    }
                    typedArrayObtainAttributes.recycle();
                    attributeCount = attributeSet.getAttributeCount();
                    int[] iArr3 = new int[attributeCount];
                    int i8 = 0;
                    for (i3 = 0; i3 < attributeCount; i3++) {
                        attributeNameResource = attributeSet.getAttributeNameResource(i3);
                        if (attributeNameResource == 16843173 && attributeNameResource != 16843551 && attributeNameResource != c.h.a.alpha) {
                            int i9 = i8 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i3, false)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr3[i8] = attributeNameResource;
                            i8 = i9;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr3, i8);
                    int iRound = (Math.round(Color.alpha(color) * f2) << 24) | (color & 16777215);
                    i4 = i7 + 1;
                    if (i4 > iArr.length) {
                        if (i7 <= 4) {
                            i5 = 8;
                        } else {
                            i5 = i7 * 2;
                        }
                        int[] iArr4 = new int[i5];
                        System.arraycopy(iArr, 0, iArr4, 0, i7);
                        iArr = iArr4;
                    }
                    iArr[i7] = iRound;
                    if (i4 > objArr.length) {
                        Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i7 > 4 ? i7 * 2 : 8);
                        System.arraycopy(objArr, 0, objArr2, 0, i7);
                        objArr = objArr2;
                    }
                    objArr[i7] = iArrTrimStateSet;
                    objArr = (int[][]) objArr;
                    i7 = i4;
                }
                f2 = typedArrayObtainAttributes.getFloat(i2, 1.0f);
                typedArrayObtainAttributes.recycle();
                attributeCount = attributeSet.getAttributeCount();
                int[] iArr5 = new int[attributeCount];
                int i10 = 0;
                while (i3 < attributeCount) {
                    attributeNameResource = attributeSet.getAttributeNameResource(i3);
                    if (attributeNameResource == 16843173) {
                    }
                }
                int[] iArrTrimStateSet2 = StateSet.trimStateSet(iArr5, i10);
                int iRound2 = (Math.round(Color.alpha(color) * f2) << 24) | (color & 16777215);
                i4 = i7 + 1;
                if (i4 > iArr.length) {
                    if (i7 <= 4) {
                        i5 = 8;
                    } else {
                        i5 = i7 * 2;
                    }
                    int[] iArr6 = new int[i5];
                    System.arraycopy(iArr, 0, iArr6, 0, i7);
                    iArr = iArr6;
                }
                iArr[i7] = iRound2;
                if (i4 > objArr.length) {
                    Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i7 > 4 ? i7 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr3, 0, i7);
                    objArr = objArr3;
                }
                objArr[i7] = iArrTrimStateSet2;
                objArr = (int[][]) objArr;
                i7 = i4;
            }
            i6 = 1;
        }
        int[] iArr7 = new int[i7];
        int[][] iArr8 = new int[i7][];
        System.arraycopy(iArr, 0, iArr7, 0, i7);
        System.arraycopy(objArr, 0, iArr8, 0, i7);
        return new ColorStateList(iArr8, iArr7);
    }

    public static TypedArray a(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    public static Typeface a(Context context, int i2, TypedValue typedValue, int i3, c.h.e.c.g gVar, Handler handler, boolean z2) {
        StringBuilder sb;
        String str;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            StringBuilder sbA = d.a.a.a.a.a("Resource \"");
            sbA.append(resources.getResourceName(i2));
            sbA.append("\" (");
            sbA.append(Integer.toHexString(i2));
            sbA.append(") is not a Font: ");
            sbA.append(typedValue);
            throw new Resources.NotFoundException(sbA.toString());
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            Typeface typefaceA2 = c.h.f.d.f994b.a(c.h.f.d.a(resources, i2, i3));
            if (typefaceA2 == null) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        b bVarA = a((XmlPullParser) resources.getXml(i2), resources);
                        if (bVarA == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (gVar != null) {
                                gVar.a(-3, handler);
                            }
                        } else {
                            typefaceA = c.h.f.d.a(context, bVarA, resources, i2, i3, gVar, handler, z2);
                        }
                    } else {
                        typefaceA2 = c.h.f.d.a(context, resources, i2, string, i3);
                        if (gVar != null) {
                            if (typefaceA2 != null) {
                                gVar.a(typefaceA2, handler);
                            } else {
                                gVar.a(-3, handler);
                            }
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    sb = new StringBuilder();
                    str = "Failed to read xml resource ";
                    sb.append(str);
                    sb.append(string);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    if (gVar != null) {
                        gVar.a(-3, handler);
                    }
                } catch (XmlPullParserException e3) {
                    e = e3;
                    sb = new StringBuilder();
                    str = "Failed to parse xml resource ";
                    sb.append(str);
                    sb.append(string);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    if (gVar != null) {
                        gVar.a(-3, handler);
                    }
                }
            } else if (gVar != null) {
                gVar.a(typefaceA2, handler);
            }
            typefaceA = typefaceA2;
        } else if (gVar != null) {
            gVar.a(-3, handler);
        }
        if (typefaceA != null || gVar != null) {
            return typefaceA;
        }
        StringBuilder sbA2 = d.a.a.a.a.a("Font resource ID #0x");
        sbA2.append(Integer.toHexString(i2));
        sbA2.append(" could not be retrieved.");
        throw new Resources.NotFoundException(sbA2.toString());
    }

    public static Drawable a(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return compoundButton.getButtonDrawable();
        }
        if (!p) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                o = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e2);
            }
            p = true;
        }
        Field field = o;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e3) {
                Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e3);
                o = null;
            }
        }
        return null;
    }

    public static Bundle a(Notification notification) {
        return Build.VERSION.SDK_INT >= 19 ? notification.extras : c.h.d.i.a(notification);
    }

    public static ActionMode.Callback a(TextView textView, ActionMode.Callback callback) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof c.h.m.d)) ? callback : new c.h.m.d(callback, textView);
    }

    public static Interpolator a(Context context, int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return AnimationUtils.loadInterpolator(context, i2);
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                if (i2 == 17563663) {
                    return new c.l.a.a.a();
                }
                if (i2 == 17563661) {
                    return new c.l.a.a.b();
                }
                if (i2 == 17563662) {
                    return new c.l.a.a.c();
                }
                XmlResourceParser animation = context.getResources().getAnimation(i2);
                context.getResources();
                context.getTheme();
                Interpolator interpolatorA = a(context, (XmlPullParser) animation);
                animation.close();
                return interpolatorA;
            } catch (IOException e2) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i2));
                notFoundException.initCause(e2);
                throw notFoundException;
            } catch (XmlPullParserException e3) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i2));
                notFoundException2.initCause(e3);
                throw notFoundException2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }

    public static Interpolator a(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Interpolator accelerateInterpolator;
        int depth = xmlPullParser.getDepth();
        Interpolator linearInterpolator = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
                String name = xmlPullParser.getName();
                if (name.equals("linearInterpolator")) {
                    linearInterpolator = new LinearInterpolator();
                } else {
                    if (name.equals("accelerateInterpolator")) {
                        accelerateInterpolator = new AccelerateInterpolator(context, attributeSetAsAttributeSet);
                    } else if (name.equals("decelerateInterpolator")) {
                        accelerateInterpolator = new DecelerateInterpolator(context, attributeSetAsAttributeSet);
                    } else if (name.equals("accelerateDecelerateInterpolator")) {
                        linearInterpolator = new AccelerateDecelerateInterpolator();
                    } else if (name.equals("cycleInterpolator")) {
                        accelerateInterpolator = new CycleInterpolator(context, attributeSetAsAttributeSet);
                    } else if (name.equals("anticipateInterpolator")) {
                        accelerateInterpolator = new AnticipateInterpolator(context, attributeSetAsAttributeSet);
                    } else if (name.equals("overshootInterpolator")) {
                        accelerateInterpolator = new OvershootInterpolator(context, attributeSetAsAttributeSet);
                    } else if (name.equals("anticipateOvershootInterpolator")) {
                        accelerateInterpolator = new AnticipateOvershootInterpolator(context, attributeSetAsAttributeSet);
                    } else if (name.equals("bounceInterpolator")) {
                        linearInterpolator = new BounceInterpolator();
                    } else {
                        if (!name.equals("pathInterpolator")) {
                            StringBuilder sbA = d.a.a.a.a.a("Unknown interpolator name: ");
                            sbA.append(xmlPullParser.getName());
                            throw new RuntimeException(sbA.toString());
                        }
                        accelerateInterpolator = new c.w.a.a.f(context, attributeSetAsAttributeSet, xmlPullParser);
                    }
                    linearInterpolator = accelerateInterpolator;
                }
            }
        }
        return linearInterpolator;
    }

    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof e1) {
                    editorInfo.hintText = ((e1) parent).a();
                    break;
                }
            }
        }
        return inputConnection;
    }

    public static c.h.e.c.a a(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2, int i3) {
        c.h.e.c.a aVarA;
        if (a(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i4 = typedValue.type;
            if (i4 >= 28 && i4 <= 31) {
                return new c.h.e.c.a(null, null, typedValue.data);
            }
            try {
                aVarA = c.h.e.c.a.a(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                aVarA = null;
            }
            if (aVarA != null) {
                return aVarA;
            }
        }
        return new c.h.e.c.a(null, null, i3);
    }

    public static b a(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlPullParser.require(2, null, "font-family");
        if (!xmlPullParser.getName().equals("font-family")) {
            a(xmlPullParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), c.h.c.FontFamily);
        String string = typedArrayObtainAttributes.getString(c.h.c.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(c.h.c.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(c.h.c.FontFamily_fontProviderQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(c.h.c.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(c.h.c.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(c.h.c.FontFamily_fontProviderFetchTimeout, 500);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                a(xmlPullParser);
            }
            return new c.h.e.c.e(new c.h.i.a(string, string2, string3, a(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), c.h.c.FontFamilyFont);
                    int i2 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(c.h.c.FontFamilyFont_fontWeight) ? c.h.c.FontFamilyFont_fontWeight : c.h.c.FontFamilyFont_android_fontWeight, 400);
                    boolean z2 = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(c.h.c.FontFamilyFont_fontStyle) ? c.h.c.FontFamilyFont_fontStyle : c.h.c.FontFamilyFont_android_fontStyle, 0);
                    int i3 = typedArrayObtainAttributes2.hasValue(c.h.c.FontFamilyFont_ttcIndex) ? c.h.c.FontFamilyFont_ttcIndex : c.h.c.FontFamilyFont_android_ttcIndex;
                    String string4 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(c.h.c.FontFamilyFont_fontVariationSettings) ? c.h.c.FontFamilyFont_fontVariationSettings : c.h.c.FontFamilyFont_android_fontVariationSettings);
                    int i4 = typedArrayObtainAttributes2.getInt(i3, 0);
                    int i5 = typedArrayObtainAttributes2.hasValue(c.h.c.FontFamilyFont_font) ? c.h.c.FontFamilyFont_font : c.h.c.FontFamilyFont_android_font;
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(i5, 0);
                    String string5 = typedArrayObtainAttributes2.getString(i5);
                    typedArrayObtainAttributes2.recycle();
                    while (xmlPullParser.next() != 3) {
                        a(xmlPullParser);
                    }
                    arrayList.add(new c.h.e.c.d(string5, i2, z2, string4, i4, resourceId2));
                } else {
                    a(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c.h.e.c.c((c.h.e.c.d[]) arrayList.toArray(new c.h.e.c.d[arrayList.size()]));
    }

    public static c.k.d.i a(Context context, k kVar, Fragment fragment, boolean z2) {
        int i2;
        Fragment.b bVar = fragment.K;
        boolean z3 = false;
        int i3 = bVar == null ? 0 : bVar.f195e;
        int iM = fragment.m();
        fragment.b(0);
        View viewA = kVar.a(fragment.x);
        if (viewA != null && viewA.getTag(c.k.b.visible_removing_fragment_view_tag) != null) {
            viewA.setTag(c.k.b.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup = fragment.G;
        if (viewGroup != null && viewGroup.getLayoutTransition() != null) {
            return null;
        }
        if (iM != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM);
                    if (animationLoadAnimation != null) {
                        return new c.k.d.i(animationLoadAnimation);
                    }
                    z3 = true;
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            }
            if (!z3) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM);
                    if (animatorLoadAnimator != null) {
                        return new c.k.d.i(animatorLoadAnimator);
                    }
                } catch (RuntimeException e3) {
                    if (zEquals) {
                        throw e3;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM);
                    if (animationLoadAnimation2 != null) {
                        return new c.k.d.i(animationLoadAnimation2);
                    }
                }
            }
        }
        if (i3 == 0) {
            return null;
        }
        if (i3 == 4097) {
            i2 = z2 ? c.k.a.fragment_open_enter : c.k.a.fragment_open_exit;
        } else if (i3 == 4099) {
            i2 = z2 ? c.k.a.fragment_fade_enter : c.k.a.fragment_fade_exit;
        } else if (i3 != 8194) {
            i2 = -1;
        } else {
            i2 = z2 ? c.k.a.fragment_close_enter : c.k.a.fragment_close_exit;
        }
        if (i2 < 0) {
            return null;
        }
        return new c.k.d.i(AnimationUtils.loadAnimation(context, i2));
    }

    public static File a(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        StringBuilder sbA = d.a.a.a.a.a(".font");
        sbA.append(Process.myPid());
        sbA.append("-");
        sbA.append(Process.myTid());
        sbA.append("-");
        String string = sbA.toString();
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, d.a.a.a.a.a(string, i2));
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static <T> T a(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw null;
    }

    public static <T> T a(T t2, Object obj) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static String a(TypedArray typedArray, int i2, int i3) {
        String string = typedArray.getString(i2);
        return string == null ? typedArray.getString(i3) : string;
    }

    public static String a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i2) {
        if (a(xmlPullParser, str)) {
            return typedArray.getString(i2);
        }
        return null;
    }

    public static ByteBuffer a(Context context, CancellationSignal cancellationSignal, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable unused2) {
                }
                throw th2;
            }
        } catch (IOException unused3) {
            return null;
        }
    }

    public static List<List<byte[]>> a(Resources resources, int i2) {
        int type;
        if (i2 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (Build.VERSION.SDK_INT >= 21) {
                type = typedArrayObtainTypedArray.getType(0);
            } else {
                TypedValue typedValue = new TypedValue();
                typedArrayObtainTypedArray.getValue(0, typedValue);
                type = typedValue.type;
            }
            if (type == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        arrayList.add(a(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(a(resources.getStringArray(i2)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static List<byte[]> a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        Drawable drawableA;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23 || i2 < 21) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            drawableA = ((InsetDrawable) drawable).getDrawable();
        } else {
            if (!(drawable instanceof c.h.f.k.b)) {
                if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
                    return;
                }
                int childCount = drawableContainerState.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    Drawable child = drawableContainerState.getChild(i3);
                    if (child != null) {
                        a(child);
                    }
                }
                return;
            }
            drawableA = ((c.h.f.k.b) drawable).a();
        }
        a(drawableA);
    }

    public static void a(Drawable drawable, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspot(f2, f3);
        }
    }

    public static void a(Drawable drawable, int i2, int i3, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspotBounds(i2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Drawable drawable, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintList(colorStateList);
        } else if (drawable instanceof c.h.f.k.a) {
            ((c.h.f.k.a) drawable).setTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Drawable drawable, PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintMode(mode);
        } else if (drawable instanceof c.h.f.k.a) {
            ((c.h.f.k.a) drawable).setTintMode(mode);
        }
    }

    public static void a(Drawable drawable, boolean z2) {
        if (Build.VERSION.SDK_INT >= 19) {
            drawable.setAutoMirrored(z2);
        }
    }

    public static void a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!n) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                m = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                StringBuilder sbA = d.a.a.a.a.a("forceSetFactory2 Could not find field 'mFactory2' on class ");
                sbA.append(LayoutInflater.class.getName());
                sbA.append("; inflation may have unexpected results.");
                Log.e("LayoutInflaterCompatHC", sbA.toString(), e2);
            }
            n = true;
        }
        Field field = m;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e3) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e3);
            }
        }
    }

    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
            return;
        }
        a1 a1Var = a1.k;
        if (a1Var != null && a1Var.f632b == view) {
            a1.a((a1) null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new a1(view, charSequence);
            return;
        }
        a1 a1Var2 = a1.l;
        if (a1Var2 != null && a1Var2.f632b == view) {
            a1Var2.b();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static void a(ViewGroup viewGroup, boolean z2) {
        LayoutTransition layoutTransition;
        String str;
        boolean z3 = false;
        if (Build.VERSION.SDK_INT >= 18) {
            if (!A) {
                try {
                    Method declaredMethod = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
                    z = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i("ViewUtilsApi18", "Failed to retrieve suppressLayout method", e2);
                }
                A = true;
            }
            Method method = z;
            if (method != null) {
                try {
                    method.invoke(viewGroup, Boolean.valueOf(z2));
                    return;
                } catch (IllegalAccessException e3) {
                    e = e3;
                    str = "Failed to invoke suppressLayout method";
                    Log.i("ViewUtilsApi18", str, e);
                    return;
                } catch (InvocationTargetException e4) {
                    e = e4;
                    str = "Error invoking suppressLayout method";
                    Log.i("ViewUtilsApi18", str, e);
                    return;
                }
            }
            return;
        }
        if (u == null) {
            x xVar = new x();
            u = xVar;
            xVar.setAnimator(2, null);
            u.setAnimator(0, null);
            u.setAnimator(1, null);
            u.setAnimator(3, null);
            u.setAnimator(4, null);
        }
        if (z2) {
            LayoutTransition layoutTransition2 = viewGroup.getLayoutTransition();
            if (layoutTransition2 != null) {
                if (layoutTransition2.isRunning()) {
                    if (!y) {
                        try {
                            Method declaredMethod2 = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                            x = declaredMethod2;
                            declaredMethod2.setAccessible(true);
                        } catch (NoSuchMethodException unused) {
                            Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
                        }
                        y = true;
                    }
                    Method method2 = x;
                    if (method2 != null) {
                        try {
                            method2.invoke(layoutTransition2, new Object[0]);
                        } catch (IllegalAccessException unused2) {
                            Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
                        } catch (InvocationTargetException unused3) {
                            Log.i("ViewGroupUtilsApi14", "Failed to invoke cancel method by reflection");
                        }
                    }
                }
                if (layoutTransition2 != u) {
                    viewGroup.setTag(h.transition_layout_save, layoutTransition2);
                }
            }
            layoutTransition = u;
        } else {
            viewGroup.setLayoutTransition(null);
            if (!w) {
                try {
                    Field declaredField = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
                    v = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused4) {
                    Log.i("ViewGroupUtilsApi14", "Failed to access mLayoutSuppressed field by reflection");
                }
                w = true;
            }
            Field field = v;
            if (field != null) {
                try {
                    boolean z4 = field.getBoolean(viewGroup);
                    if (z4) {
                        try {
                            v.setBoolean(viewGroup, false);
                        } catch (IllegalAccessException unused5) {
                            z3 = z4;
                            Log.i("ViewGroupUtilsApi14", "Failed to get mLayoutSuppressed field by reflection");
                        }
                    }
                    z3 = z4;
                } catch (IllegalAccessException unused6) {
                }
            }
            if (z3) {
                viewGroup.requestLayout();
            }
            layoutTransition = (LayoutTransition) viewGroup.getTag(h.transition_layout_save);
            if (layoutTransition == null) {
                return;
            } else {
                viewGroup.setTag(h.transition_layout_save, null);
            }
        }
        viewGroup.setLayoutTransition(layoutTransition);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(CompoundButton compoundButton, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            compoundButton.setButtonTintList(colorStateList);
        } else if (compoundButton instanceof c.h.m.e) {
            ((c.h.m.e) compoundButton).setSupportButtonTintList(colorStateList);
        }
    }

    public static void a(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f2, f3);
        } else {
            edgeEffect.onPull(f2);
        }
    }

    public static void a(PopupWindow popupWindow, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            popupWindow.setWindowLayoutType(i2);
            return;
        }
        if (!r) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                q = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            r = true;
        }
        Method method = q;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i2));
            } catch (Exception unused2) {
            }
        }
    }

    public static void a(PopupWindow popupWindow, boolean z2) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            popupWindow.setOverlapAnchor(z2);
            return;
        }
        if (i2 >= 21) {
            if (!t) {
                try {
                    Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                    s = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e2);
                }
                t = true;
            }
            Field field = s;
            if (field != null) {
                try {
                    field.set(popupWindow, Boolean.valueOf(z2));
                } catch (IllegalAccessException e3) {
                    Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e3);
                }
            }
        }
    }

    public static void a(TextView textView, int i2) {
        a(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setFirstBaselineToTopHeight(i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void a(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 18) {
            textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
            return;
        }
        if (i2 < 17) {
            textView.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
            return;
        }
        boolean z2 = textView.getLayoutDirection() == 1;
        Drawable drawable5 = z2 ? drawable3 : drawable;
        if (!z2) {
            drawable = drawable3;
        }
        textView.setCompoundDrawables(drawable5, drawable2, drawable, drawable4);
    }

    public static void a(TextView textView, c.h.j.c cVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (cVar == null) {
                throw null;
            }
            textView.setText((CharSequence) null);
        } else {
            c.h.j.c.a aVarB = b(textView);
            if (cVar == null) {
                throw null;
            }
            if (!aVarB.a(null)) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
            textView.setText(cVar);
        }
    }

    public static void a(c.f.a.h.e eVar) {
        if ((eVar.C0 & 32) != 32) {
            eVar.w0.clear();
            eVar.w0.add(0, new f(eVar.k0));
            return;
        }
        eVar.D0 = true;
        eVar.x0 = false;
        eVar.y0 = false;
        eVar.z0 = false;
        ArrayList<d> arrayList = eVar.k0;
        List<f> list = eVar.w0;
        boolean z2 = eVar.e() == d.a.WRAP_CONTENT;
        boolean z3 = eVar.i() == d.a.WRAP_CONTENT;
        boolean z4 = z2 || z3;
        list.clear();
        for (d dVar : arrayList) {
            dVar.p = null;
            dVar.d0 = false;
            dVar.m();
        }
        for (d dVar2 : arrayList) {
            if (dVar2.p == null) {
                f fVar = new f(new ArrayList(), true);
                list.add(fVar);
                if (!a(dVar2, fVar, list, z4)) {
                    eVar.w0.clear();
                    eVar.w0.add(0, new f(eVar.k0));
                    eVar.D0 = false;
                    return;
                }
            }
        }
        int iMax = 0;
        int iMax2 = 0;
        for (f fVar2 : list) {
            iMax = Math.max(iMax, a(fVar2, 0));
            iMax2 = Math.max(iMax2, a(fVar2, 1));
        }
        if (z2) {
            eVar.a(d.a.FIXED);
            eVar.f(iMax);
            eVar.x0 = true;
            eVar.y0 = true;
            eVar.A0 = iMax;
        }
        if (z3) {
            eVar.b(d.a.FIXED);
            eVar.e(iMax2);
            eVar.x0 = true;
            eVar.z0 = true;
            eVar.B0 = iMax2;
        }
        a(list, 0, eVar.j());
        a(list, 1, eVar.d());
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0168 A[PHI: r5 r14 r16
      0x0168: PHI (r5v9 boolean) = (r5v7 boolean), (r5v32 boolean) binds: [B:104:0x0166, B:93:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r14v9 boolean) = (r14v7 boolean), (r14v20 boolean) binds: [B:104:0x0166, B:93:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r16v4 int) = (r16v3 int), (r16v7 int) binds: [B:104:0x0166, B:93:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x016a A[PHI: r5 r14 r16
      0x016a: PHI (r5v29 boolean) = (r5v7 boolean), (r5v32 boolean) binds: [B:104:0x0166, B:93:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x016a: PHI (r14v17 boolean) = (r14v7 boolean), (r14v20 boolean) binds: [B:104:0x0166, B:93:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x016a: PHI (r16v6 int) = (r16v3 int), (r16v7 int) binds: [B:104:0x0166, B:93:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:143:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:154:0x0224  */
    /* JADX WARN: Code duplicated, block: B:267:0x03f1 A[PHI: r9
      0x03f1: PHI (r9v23 float) = (r9v19 float), (r9v17 float) binds: [B:275:0x0441, B:265:0x03ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:283:0x0451  */
    /* JADX WARN: Code duplicated, block: B:290:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    public static void a(c.f.a.h.e eVar, c.f.a.e eVar2, int i2) {
        int i3;
        c.f.a.h.b[] bVarArr;
        int i4;
        c.f.a.e eVar3;
        int i5;
        c.f.a.h.b[] bVarArr2;
        int i6;
        c.f.a.h.b bVar;
        boolean z2;
        boolean z3;
        boolean z4;
        float fA;
        d dVar;
        boolean z5;
        d dVar2;
        d dVar3;
        boolean z6;
        c.f.a.h.e eVar4 = eVar;
        c.f.a.e eVar5 = eVar2;
        int i7 = 2;
        if (i2 == 0) {
            i3 = eVar4.s0;
            bVarArr = eVar4.v0;
            i4 = 0;
        } else {
            i3 = eVar4.t0;
            bVarArr = eVar4.u0;
            i4 = 2;
        }
        int i8 = 0;
        while (i8 < i3) {
            c.f.a.h.b bVar2 = bVarArr[i8];
            d dVar4 = null;
            int i9 = 8;
            int i10 = 1;
            if (!bVar2.q) {
                int i11 = bVar2.l * 2;
                d dVar5 = bVar2.a;
                d dVar6 = dVar5;
                boolean z7 = false;
                while (!z7) {
                    bVar2.i += i10;
                    d[] dVarArr = dVar5.i0;
                    int i12 = bVar2.l;
                    dVarArr[i12] = dVar4;
                    dVar5.h0[i12] = dVar4;
                    if (dVar5.Y != i9) {
                        if (bVar2.f882b == null) {
                            bVar2.f882b = dVar5;
                        }
                        bVar2.f884d = dVar5;
                        d.a[] aVarArr = dVar5.C;
                        int i13 = bVar2.l;
                        if (aVarArr[i13] == d.a.MATCH_CONSTRAINT) {
                            int[] iArr = dVar5.g;
                            if (iArr[i13] == 0 || iArr[i13] == 3 || iArr[i13] == i7) {
                                bVar2.j++;
                                float[] fArr = dVar5.g0;
                                int i14 = bVar2.l;
                                float f2 = fArr[i14];
                                if (f2 > 0.0f) {
                                    bVar2.k += fArr[i14];
                                }
                                int i15 = bVar2.l;
                                if (dVar5.Y == 8 || dVar5.C[i15] != d.a.MATCH_CONSTRAINT) {
                                    z6 = false;
                                } else {
                                    int[] iArr2 = dVar5.g;
                                    if (iArr2[i15] == 0 || iArr2[i15] == 3) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                }
                                if (z6) {
                                    if (f2 < 0.0f) {
                                        bVar2.n = true;
                                    } else {
                                        bVar2.o = true;
                                    }
                                    if (bVar2.h == null) {
                                        bVar2.h = new ArrayList<>();
                                    }
                                    bVar2.h.add(dVar5);
                                }
                                if (bVar2.f == null) {
                                    bVar2.f = dVar5;
                                }
                                d dVar7 = bVar2.g;
                                if (dVar7 != null) {
                                    dVar7.h0[bVar2.l] = dVar5;
                                }
                                bVar2.g = dVar5;
                            }
                        }
                    }
                    if (dVar6 != dVar5) {
                        dVar6.i0[bVar2.l] = dVar5;
                    }
                    c cVar = dVar5.A[i11 + 1].f888d;
                    if (cVar != null) {
                        dVar3 = cVar.f886b;
                        c[] cVarArr = dVar3.A;
                        if (cVarArr[i11].f888d == null || cVarArr[i11].f888d.f886b != dVar5) {
                            dVar3 = null;
                        }
                    } else {
                        dVar3 = null;
                    }
                    if (dVar3 == null) {
                        dVar3 = dVar5;
                        z7 = true;
                    }
                    dVar6 = dVar5;
                    dVar4 = null;
                    i9 = 8;
                    i10 = 1;
                    dVar5 = dVar3;
                    i7 = 2;
                }
                bVar2.f883c = dVar5;
                if (bVar2.l == 0 && bVar2.m) {
                    bVar2.f885e = dVar5;
                } else {
                    bVar2.f885e = bVar2.a;
                }
                bVar2.p = bVar2.o && bVar2.n;
            }
            bVar2.q = true;
            if (eVar4.g(4)) {
                d dVar8 = bVar2.a;
                d dVar9 = bVar2.f883c;
                d dVar10 = bVar2.f882b;
                d dVar11 = bVar2.f884d;
                d dVar12 = bVar2.f885e;
                float f3 = bVar2.k;
                d.a aVar = eVar4.C[i2];
                d.a aVar2 = d.a.WRAP_CONTENT;
                if (i2 == 0) {
                    z2 = dVar12.e0 == 0;
                    i5 = i3;
                    z3 = dVar12.e0 == 1;
                    if (dVar12.e0 == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    i5 = i3;
                    z2 = dVar12.f0 == 0;
                    z3 = dVar12.f0 == 1;
                    if (dVar12.f0 == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                d dVar13 = dVar8;
                bVarArr2 = bVarArr;
                i6 = i8;
                int i16 = 0;
                int i17 = 0;
                float fJ = 0.0f;
                float fA2 = 0.0f;
                boolean z8 = false;
                while (true) {
                    if (z8) {
                        bVar2 = bVar2;
                        j jVar = dVar8.A[i4].a;
                        int i18 = i4 + 1;
                        j jVar2 = dVar9.A[i18].a;
                        j jVar3 = jVar.f914d;
                        if (jVar3 != null) {
                            j jVar4 = jVar2.f914d;
                            if (jVar4 != null && jVar3.f917b == 1 && jVar4.f917b == 1 && (i17 <= 0 || i17 == i16)) {
                                if (z4 || z2 || z3) {
                                    fA = dVar10 != null ? dVar10.A[i4].a() : 0.0f;
                                    if (dVar11 != null) {
                                        fA += dVar11.A[i18].a();
                                    }
                                } else {
                                    fA = 0.0f;
                                }
                                float f4 = jVar.f914d.g;
                                float f5 = jVar2.f914d.g;
                                float f6 = (f4 < f5 ? f5 - f4 : f4 - f5) - fJ;
                                float f7 = -1.0f;
                                if (i17 <= 0 || i17 != i16) {
                                    eVar3 = eVar2;
                                    if (f6 < 0.0f) {
                                        z3 = false;
                                        z4 = true;
                                        z2 = false;
                                    }
                                    if (z4) {
                                        float f8 = f6 - fA;
                                        if (i2 == 0) {
                                            dVar = dVar8;
                                            f7 = dVar.V;
                                        } else {
                                            dVar = dVar8;
                                            if (i2 == 1) {
                                                f7 = dVar.W;
                                            }
                                        }
                                        float fA3 = (f8 * f7) + f4;
                                        d dVar14 = dVar;
                                        while (dVar14 != null) {
                                            d dVar15 = dVar14.i0[i2];
                                            if (dVar15 != null || dVar14 == dVar9) {
                                                int iJ = i2 == 0 ? dVar14.j() : dVar14.d();
                                                float fA4 = fA3 + dVar14.A[i4].a();
                                                dVar14.A[i4].a.a(jVar.f, fA4);
                                                float f9 = fA4 + iJ;
                                                dVar14.A[i18].a.a(jVar.f, f9);
                                                dVar14.A[i4].a.a(eVar3);
                                                dVar14.A[i18].a.a(eVar3);
                                                fA3 = f9 + dVar14.A[i18].a();
                                            }
                                            dVar14 = dVar15;
                                        }
                                    } else if (z2 || z3) {
                                        if (z2 || z3) {
                                            f6 -= fA;
                                        }
                                        float f10 = f6 / (i16 + 1);
                                        if (z3) {
                                            f10 = f6 / (i16 > 1 ? i16 - 1 : 2.0f);
                                        }
                                        float fA5 = dVar8.Y != 8 ? f4 + f10 : f4;
                                        if (z3 && i16 > 1) {
                                            fA5 = dVar10.A[i4].a() + f4;
                                        }
                                        if (z2 && dVar10 != null) {
                                            fA5 += dVar10.A[i4].a();
                                        }
                                        d dVar16 = dVar8;
                                        while (dVar16 != null) {
                                            d dVar17 = dVar16.i0[i2];
                                            if (dVar17 != null || dVar16 == dVar9) {
                                                float fJ2 = i2 == 0 ? dVar16.j() : dVar16.d();
                                                if (dVar16 != dVar10) {
                                                    fA5 += dVar16.A[i4].a();
                                                }
                                                dVar16.A[i4].a.a(jVar.f, fA5);
                                                dVar16.A[i18].a.a(jVar.f, fA5 + fJ2);
                                                dVar16.A[i4].a.a(eVar3);
                                                dVar16.A[i18].a.a(eVar3);
                                                fA5 += fJ2 + dVar16.A[i18].a();
                                                if (dVar17 != null) {
                                                    if (dVar17.Y != 8) {
                                                        fA5 += f10;
                                                    }
                                                }
                                            }
                                            dVar16 = dVar17;
                                        }
                                    }
                                } else {
                                    d dVar18 = dVar13.D;
                                    if (dVar18 == null || dVar18.C[i2] != d.a.WRAP_CONTENT) {
                                        float f11 = (f6 + fJ) - fA2;
                                        float fA6 = f4;
                                        d dVar19 = dVar8;
                                        while (dVar19 != null) {
                                            d dVar20 = dVar19.i0[i2];
                                            if (dVar20 != null || dVar19 == dVar9) {
                                                float f12 = f11 / i17;
                                                if (f3 > 0.0f) {
                                                    float[] fArr2 = dVar19.g0;
                                                    f12 = fArr2[i2] == -1.0f ? 0.0f : (fArr2[i2] * f11) / f3;
                                                }
                                                if (dVar19.Y == 8) {
                                                    f12 = 0.0f;
                                                }
                                                float fA7 = fA6 + dVar19.A[i4].a();
                                                dVar19.A[i4].a.a(jVar.f, fA7);
                                                float f13 = fA7 + f12;
                                                dVar19.A[i18].a.a(jVar.f, f13);
                                                dVar19.A[i4].a.a(eVar2);
                                                dVar19.A[i18].a.a(eVar2);
                                                fA6 = f13 + dVar19.A[i18].a();
                                            }
                                            dVar19 = dVar20;
                                        }
                                        eVar3 = eVar2;
                                    }
                                }
                                z5 = true;
                                eVar4 = eVar;
                                if (!z5) {
                                    bVar = bVar2;
                                }
                                i8 = i6 + 1;
                                eVar5 = eVar3;
                                i3 = i5;
                                bVarArr = bVarArr2;
                                i7 = 2;
                            }
                            eVar3 = eVar2;
                        }
                        z5 = false;
                        eVar4 = eVar;
                        if (!z5) {
                            bVar = bVar2;
                        }
                        i8 = i6 + 1;
                        eVar5 = eVar3;
                        i3 = i5;
                        bVarArr = bVarArr2;
                        i7 = 2;
                    } else {
                        bVar2 = bVar2;
                        if (dVar13.Y != 8) {
                            i16++;
                            fJ += i2 == 0 ? dVar13.j() : dVar13.d();
                            if (dVar13 != dVar10) {
                                fJ += dVar13.A[i4].a();
                            }
                            if (dVar13 != dVar11) {
                                fJ += dVar13.A[i4 + 1].a();
                            }
                            fA2 = fA2 + dVar13.A[i4].a() + dVar13.A[i4 + 1].a();
                        }
                        c cVar2 = dVar13.A[i4];
                        if (dVar13.Y != 8 && dVar13.C[i2] == d.a.MATCH_CONSTRAINT) {
                            i17++;
                            if (i2 == 0) {
                                if (dVar13.f904e == 0 && dVar13.h == 0 && dVar13.i == 0) {
                                    if (dVar13.G != 0.0f) {
                                    }
                                }
                            } else if (dVar13.f == 0 && dVar13.k == 0 && dVar13.l == 0) {
                                if (dVar13.G != 0.0f) {
                                }
                            }
                        }
                        c cVar3 = dVar13.A[i4 + 1].f888d;
                        if (cVar3 != null) {
                            d dVar21 = cVar3.f886b;
                            c[] cVarArr2 = dVar21.A;
                            if (cVarArr2[i4].f888d == null || cVarArr2[i4].f888d.f886b != dVar13) {
                                dVar2 = null;
                            } else {
                                dVar2 = dVar21;
                            }
                        } else {
                            dVar2 = null;
                        }
                        if (dVar2 != null) {
                            dVar13 = dVar2;
                        } else {
                            z8 = true;
                        }
                    }
                    eVar3 = eVar5;
                    z5 = false;
                    eVar4 = eVar;
                    if (!z5) {
                        bVar = bVar2;
                    }
                    i8 = i6 + 1;
                    eVar5 = eVar3;
                    i3 = i5;
                    bVarArr = bVarArr2;
                    i7 = 2;
                }
            } else {
                eVar3 = eVar5;
                i5 = i3;
                bVarArr2 = bVarArr;
                i6 = i8;
                bVar = bVar2;
            }
            a(eVar4, eVar3, i2, i4, bVar);
            i8 = i6 + 1;
            eVar5 = eVar3;
            i3 = i5;
            bVarArr = bVarArr2;
            i7 = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:124:0x0243  */
    /* JADX WARN: Code duplicated, block: B:127:0x025f  */
    /* JADX WARN: Code duplicated, block: B:171:0x030f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0354  */
    /* JADX WARN: Code duplicated, block: B:188:0x0366  */
    /* JADX WARN: Code duplicated, block: B:190:0x036e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0371  */
    /* JADX WARN: Code duplicated, block: B:194:0x037b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0382  */
    /* JADX WARN: Code duplicated, block: B:253:0x0452  */
    /* JADX WARN: Code duplicated, block: B:254:0x045a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0467  */
    /* JADX WARN: Code duplicated, block: B:258:0x046a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0488  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046 A[PHI: r8 r14
      0x0046: PHI (r8v4 boolean) = (r8v2 boolean), (r8v46 boolean) binds: [B:28:0x0044, B:17:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r14v4 boolean) = (r14v2 boolean), (r14v30 boolean) binds: [B:28:0x0044, B:17:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0048 A[PHI: r8 r14
      0x0048: PHI (r8v43 boolean) = (r8v2 boolean), (r8v46 boolean) binds: [B:28:0x0044, B:17:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r14v27 boolean) = (r14v2 boolean), (r14v30 boolean) binds: [B:28:0x0044, B:17:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x014a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v0, types: [c.f.a.e] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [c.f.a.g] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [c.f.a.h.d] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    public static void a(c.f.a.h.e eVar, c.f.a.e eVar2, int i2, int i3, c.f.a.h.b bVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        d dVar;
        int i4;
        int i5;
        c cVar;
        c.f.a.g gVar;
        c cVar2;
        c.f.a.g gVar2;
        int iA;
        int i6;
        c cVar3;
        int iA2;
        int i7;
        int iA3;
        c cVar4;
        c.f.a.g gVar3;
        c.f.a.g gVar4;
        ?? r5;
        int size;
        c.f.a.g gVar5;
        c.f.a.g gVar6;
        c.f.a.g gVar7;
        c.f.a.b bVarB;
        float f2;
        c.f.a.a aVar;
        int i8;
        int i9;
        c.f.a.h.b bVar2 = bVar;
        d dVar2 = bVar2.a;
        d dVar3 = bVar2.f883c;
        d dVar4 = bVar2.f882b;
        d dVar5 = bVar2.f884d;
        d dVar6 = bVar2.f885e;
        float f3 = bVar2.k;
        boolean z5 = eVar.C[i2] == d.a.WRAP_CONTENT;
        if (i2 == 0) {
            z2 = dVar6.e0 == 0;
            z3 = dVar6.e0 == 1;
            if (dVar6.e0 == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z2 = dVar6.f0 == 0;
            z3 = dVar6.f0 == 1;
            if (dVar6.f0 == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        ?? r7 = dVar2;
        boolean z6 = z3;
        boolean z7 = z2;
        boolean z8 = false;
        while (true) {
            Object obj = null;
            if (z8) {
                break;
            }
            c cVar5 = r7.A[i3];
            int i10 = (z5 || z4) ? 1 : 4;
            int iA4 = cVar5.a();
            float f4 = f3;
            c cVar6 = cVar5.f888d;
            if (cVar6 != null && r7 != dVar2) {
                iA4 = cVar6.a() + iA4;
            }
            int i11 = iA4;
            if (!z4 || r7 == dVar2 || r7 == dVar4) {
                i8 = (z7 && z5) ? 4 : i10;
            } else {
                i8 = 6;
            }
            c cVar7 = cVar5.f888d;
            if (cVar7 != null) {
                if (r7 == dVar4) {
                    eVar2.b(cVar5.i, cVar7.i, i11, 5);
                } else {
                    eVar2.b(cVar5.i, cVar7.i, i11, 6);
                }
                eVar2.a(cVar5.i, cVar5.f888d.i, i11, i8);
            } else {
                dVar6 = dVar6;
                z7 = z7;
            }
            if (z5) {
                if (r7.Y == 8 || r7.C[i2] != d.a.MATCH_CONSTRAINT) {
                    i9 = 0;
                } else {
                    c[] cVarArr = r7.A;
                    i9 = 0;
                    eVar2.b(cVarArr[i3 + 1].i, cVarArr[i3].i, 0, 5);
                }
                eVar2.b(r7.A[i3].i, eVar.A[i3].i, i9, 6);
            }
            c cVar8 = r7.A[i3 + 1].f888d;
            if (cVar8 != null) {
                d dVar7 = cVar8.f886b;
                c[] cVarArr2 = dVar7.A;
                if (cVarArr2[i3].f888d != null && cVarArr2[i3].f888d.f886b == r7) {
                    obj = dVar7;
                }
            }
            if (obj != null) {
                r7 = obj;
                z8 = z8;
            } else {
                z8 = true;
            }
            z6 = z6;
            f3 = f4;
            z7 = z7;
            dVar6 = dVar6;
            r7 = r7;
        }
        d dVar8 = dVar6;
        float f5 = f3;
        boolean z9 = z7;
        boolean z10 = z6;
        if (dVar5 != null) {
            c[] cVarArr3 = dVar3.A;
            int i12 = i3 + 1;
            if (cVarArr3[i12].f888d != null) {
                c cVar9 = dVar5.A[i12];
                eVar2.c(cVar9.i, cVarArr3[i12].f888d.i, -cVar9.a(), 5);
            }
        }
        if (z5) {
            int i13 = i3 + 1;
            c.f.a.g gVar8 = eVar.A[i13].i;
            c[] cVarArr4 = dVar3.A;
            eVar2.b(gVar8, cVarArr4[i13].i, cVarArr4[i13].a(), 6);
        }
        ArrayList<d> arrayList = bVar2.h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f6 = (!bVar2.n || bVar2.p) ? f5 : bVar2.j;
            float f7 = 0.0f;
            d dVar9 = null;
            int i14 = 0;
            float f8 = 0.0f;
            while (i14 < size) {
                d dVar10 = arrayList.get(i14);
                float f9 = dVar10.g0[i2];
                ArrayList<d> arrayList2 = arrayList;
                if (f9 < f7) {
                    if (bVar2.p) {
                        c[] cVarArr5 = dVar10.A;
                        eVar2.a(cVarArr5[i3 + 1].i, cVarArr5[i3].i, 0, 4);
                    } else {
                        f9 = 1.0f;
                        if (f9 == 0.0f) {
                            c[] cVarArr6 = dVar10.A;
                            eVar2.a(cVarArr6[i3 + 1].i, cVarArr6[i3].i, 0, 6);
                        } else {
                            if (dVar9 != null) {
                                c[] cVarArr7 = dVar9.A;
                                gVar5 = cVarArr7[i3].i;
                                int i15 = i3 + 1;
                                gVar6 = cVarArr7[i15].i;
                                c[] cVarArr8 = dVar10.A;
                                c.f.a.g gVar9 = cVarArr8[i3].i;
                                gVar7 = cVarArr8[i15].i;
                                bVarB = eVar2.b();
                                bVarB.f863b = 0.0f;
                                if (f6 != 0.0f) {
                                    f2 = -1.0f;
                                    bVarB.f865d.a(gVar5, 1.0f);
                                    bVarB.f865d.a(gVar6, -1.0f);
                                    bVarB.f865d.a(gVar7, 1.0f);
                                    aVar = bVarB.f865d;
                                    aVar.a(gVar9, f2);
                                } else {
                                    f2 = -1.0f;
                                    bVarB.f865d.a(gVar5, 1.0f);
                                    bVarB.f865d.a(gVar6, -1.0f);
                                    bVarB.f865d.a(gVar7, 1.0f);
                                    aVar = bVarB.f865d;
                                    aVar.a(gVar9, f2);
                                }
                                eVar2.a(bVarB);
                            }
                            f8 = f9;
                            dVar9 = dVar10;
                        }
                    }
                    size = size;
                    dVar3 = dVar3;
                } else if (f9 == 0.0f) {
                    c[] cVarArr9 = dVar10.A;
                    eVar2.a(cVarArr9[i3 + 1].i, cVarArr9[i3].i, 0, 6);
                    size = size;
                    dVar3 = dVar3;
                } else {
                    if (dVar9 != null) {
                        c[] cVarArr10 = dVar9.A;
                        gVar5 = cVarArr10[i3].i;
                        int i16 = i3 + 1;
                        gVar6 = cVarArr10[i16].i;
                        c[] cVarArr11 = dVar10.A;
                        c.f.a.g gVar10 = cVarArr11[i3].i;
                        gVar7 = cVarArr11[i16].i;
                        bVarB = eVar2.b();
                        bVarB.f863b = 0.0f;
                        if (f6 != 0.0f || f8 == f9) {
                            f2 = -1.0f;
                            bVarB.f865d.a(gVar5, 1.0f);
                            bVarB.f865d.a(gVar6, -1.0f);
                            bVarB.f865d.a(gVar7, 1.0f);
                            aVar = bVarB.f865d;
                        } else {
                            if (f8 == 0.0f) {
                                bVarB.f865d.a(gVar5, 1.0f);
                                bVarB.f865d.a(gVar6, -1.0f);
                            } else if (f9 == 0.0f) {
                                bVarB.f865d.a(gVar10, 1.0f);
                                bVarB.f865d.a(gVar7, -1.0f);
                            } else {
                                float f10 = (f8 / f6) / (f9 / f6);
                                bVarB.f865d.a(gVar5, 1.0f);
                                bVarB.f865d.a(gVar6, -1.0f);
                                bVarB.f865d.a(gVar7, f10);
                                aVar = bVarB.f865d;
                                f2 = -f10;
                            }
                            eVar2.a(bVarB);
                        }
                        aVar.a(gVar10, f2);
                        eVar2.a(bVarB);
                    }
                    f8 = f9;
                    dVar9 = dVar10;
                }
                i14++;
                bVar2 = bVar;
                arrayList = arrayList2;
                size = size;
                dVar3 = dVar3;
                f7 = 0.0f;
            }
        }
        d dVar11 = dVar3;
        if (dVar4 == null || !(dVar4 == dVar5 || z4)) {
            dVar = dVar11;
            if (!z9 || dVar4 == null) {
                int i17 = 8;
                if (z10 && dVar4 != null) {
                    int i18 = bVar.j;
                    boolean z11 = i18 > 0 && bVar.i == i18;
                    d dVar12 = dVar4;
                    d dVar13 = dVar12;
                    while (dVar12 != null) {
                        d dVar14 = dVar12.i0[i2];
                        while (dVar14 != null && dVar14.Y == i17) {
                            dVar14 = dVar14.i0[i2];
                        }
                        if (dVar12 == dVar4 || dVar12 == dVar5 || dVar14 == null) {
                            dVar13 = dVar13;
                            i5 = 8;
                        } else {
                            d dVar15 = dVar14 == dVar5 ? null : dVar14;
                            c cVar10 = dVar12.A[i3];
                            c.f.a.g gVar11 = cVar10.i;
                            c cVar11 = cVar10.f888d;
                            if (cVar11 != null) {
                                c.f.a.g gVar12 = cVar11.i;
                            }
                            int i19 = i3 + 1;
                            c.f.a.g gVar13 = dVar13.A[i19].i;
                            int iA5 = cVar10.a();
                            int iA6 = dVar12.A[i19].a();
                            if (dVar15 != null) {
                                cVar = dVar15.A[i3];
                                gVar = cVar.i;
                                cVar2 = cVar.f888d;
                                if (cVar2 == null) {
                                    gVar2 = null;
                                }
                                if (cVar != null) {
                                    iA = cVar.a() + iA6;
                                } else {
                                    iA = iA6;
                                }
                                int iA7 = dVar13.A[i19].a() + iA5;
                                if (z11) {
                                    i6 = 6;
                                } else {
                                    i6 = 4;
                                }
                                if (gVar11 != null || gVar13 == null || gVar == null || gVar2 == null) {
                                    i5 = 8;
                                } else {
                                    i5 = 8;
                                    eVar2.a(gVar11, gVar13, iA7, 0.5f, gVar, gVar2, iA, i6);
                                }
                                dVar14 = dVar15;
                            } else {
                                cVar = dVar12.A[i19].f888d;
                                gVar = cVar != null ? cVar.i : null;
                                cVar2 = dVar12.A[i19];
                            }
                            gVar2 = cVar2.i;
                            if (cVar != null) {
                                iA = cVar.a() + iA6;
                            } else {
                                iA = iA6;
                            }
                            int iA8 = dVar13.A[i19].a() + iA5;
                            if (z11) {
                                i6 = 6;
                            } else {
                                i6 = 4;
                            }
                            if (gVar11 != null) {
                                i5 = 8;
                            } else {
                                i5 = 8;
                            }
                            dVar14 = dVar15;
                        }
                        if (dVar12.Y == i5) {
                            dVar12 = dVar13;
                        }
                        dVar13 = dVar12;
                        i17 = 8;
                        dVar12 = dVar14;
                    }
                    c cVar12 = dVar4.A[i3];
                    c cVar13 = dVar2.A[i3].f888d;
                    int i20 = i3 + 1;
                    c cVar14 = dVar5.A[i20];
                    c cVar15 = dVar.A[i20].f888d;
                    if (cVar13 == null) {
                        i4 = 5;
                    } else if (dVar4 != dVar5) {
                        i4 = 5;
                        eVar2.a(cVar12.i, cVar13.i, cVar12.a(), 5);
                    } else {
                        i4 = 5;
                        if (cVar15 != null) {
                            eVar2.a(cVar12.i, cVar13.i, cVar12.a(), 0.5f, cVar14.i, cVar15.i, cVar14.a(), 5);
                        }
                    }
                    if (cVar15 != null && dVar4 != dVar5) {
                        eVar2.a(cVar14.i, cVar15.i, -cVar14.a(), i4);
                    }
                }
            } else {
                int i21 = bVar.j;
                boolean z12 = i21 > 0 && bVar.i == i21;
                d dVar16 = dVar4;
                d dVar17 = dVar16;
                while (dVar16 != null) {
                    d dVar18 = dVar16.i0[i2];
                    while (dVar18 != null && dVar18.Y == 8) {
                        dVar18 = dVar18.i0[i2];
                    }
                    if (dVar18 != null || dVar16 == dVar5) {
                        c cVar16 = dVar16.A[i3];
                        c.f.a.g gVar14 = cVar16.i;
                        c cVar17 = cVar16.f888d;
                        c.f.a.g gVar15 = cVar17 != null ? cVar17.i : null;
                        if (dVar17 != dVar16) {
                            cVar3 = dVar17.A[i3 + 1];
                        } else {
                            if (dVar16 == dVar4 && dVar17 == dVar16) {
                                c[] cVarArr12 = dVar2.A;
                                if (cVarArr12[i3].f888d != null) {
                                    cVar3 = cVarArr12[i3].f888d;
                                } else {
                                    gVar15 = null;
                                }
                            }
                            iA2 = cVar16.a();
                            i7 = i3 + 1;
                            iA3 = dVar16.A[i7].a();
                            if (dVar18 != null) {
                                cVar4 = dVar18.A[i3];
                                c.f.a.g gVar16 = cVar4.i;
                                gVar4 = dVar16.A[i7].i;
                                gVar3 = gVar16;
                            } else {
                                cVar4 = dVar.A[i7].f888d;
                                if (cVar4 != null) {
                                    gVar3 = cVar4.i;
                                } else {
                                    gVar3 = null;
                                }
                                gVar4 = dVar16.A[i7].i;
                            }
                            if (cVar4 != null) {
                                iA3 += cVar4.a();
                            }
                            if (dVar17 != null) {
                                iA2 += dVar17.A[i7].a();
                            }
                            if (gVar14 == null && gVar15 != null && gVar3 != null && gVar4 != null) {
                                if (dVar16 == dVar4) {
                                    iA2 = dVar4.A[i3].a();
                                }
                                eVar2.a(gVar14, gVar15, iA2, 0.5f, gVar3, gVar4, dVar16 == dVar5 ? dVar5.A[i7].a() : iA3, z12 ? 6 : 4);
                            }
                        }
                        gVar15 = cVar3.i;
                        iA2 = cVar16.a();
                        i7 = i3 + 1;
                        iA3 = dVar16.A[i7].a();
                        if (dVar18 != null) {
                            cVar4 = dVar18.A[i3];
                            c.f.a.g gVar17 = cVar4.i;
                            gVar4 = dVar16.A[i7].i;
                            gVar3 = gVar17;
                        } else {
                            cVar4 = dVar.A[i7].f888d;
                            if (cVar4 != null) {
                                gVar3 = cVar4.i;
                            } else {
                                gVar3 = null;
                            }
                            gVar4 = dVar16.A[i7].i;
                        }
                        if (cVar4 != null) {
                            iA3 += cVar4.a();
                        }
                        if (dVar17 != null) {
                            iA2 += dVar17.A[i7].a();
                        }
                        if (gVar14 == null) {
                        }
                    }
                    if (dVar16.Y != 8) {
                        dVar17 = dVar16;
                    }
                    dVar16 = dVar18;
                }
            }
        } else {
            c[] cVarArr13 = dVar2.A;
            c cVar18 = cVarArr13[i3];
            dVar = dVar11;
            int i22 = i3 + 1;
            c cVar19 = dVar.A[i22];
            c.f.a.g gVar18 = cVarArr13[i3].f888d != null ? cVarArr13[i3].f888d.i : null;
            c[] cVarArr14 = dVar.A;
            c.f.a.g gVar19 = cVarArr14[i22].f888d != null ? cVarArr14[i22].f888d.i : null;
            if (dVar4 == dVar5) {
                c[] cVarArr15 = dVar4.A;
                cVar18 = cVarArr15[i3];
                cVar19 = cVarArr15[i22];
            }
            if (gVar18 != null && gVar19 != null) {
                eVar2.a(cVar18.i, gVar18, cVar18.a(), i2 == 0 ? dVar8.V : dVar8.W, gVar19, cVar19.i, cVar19.a(), 5);
            }
        }
        if ((z9 || z10) && dVar4 != null) {
            c cVar20 = dVar4.A[i3];
            int i23 = i3 + 1;
            c cVar21 = dVar5.A[i23];
            c cVar22 = cVar20.f888d;
            c.f.a.g gVar20 = cVar22 != null ? cVar22.i : null;
            c cVar23 = cVar21.f888d;
            c.f.a.g gVar21 = cVar23 != null ? cVar23.i : null;
            if (dVar != dVar5) {
                c cVar24 = dVar.A[i23].f888d;
                r5 = cVar24 != null ? cVar24.i : null;
            } else {
                r5 = gVar21;
            }
            if (dVar4 == dVar5) {
                c[] cVarArr16 = dVar4.A;
                c cVar25 = cVarArr16[i3];
                cVar21 = cVarArr16[i23];
                cVar20 = cVar25;
            }
            if (gVar20 == null || r5 == 0) {
                return;
            }
            eVar2.a(cVar20.i, gVar20, cVar20.a(), 0.5f, r5, cVar21.i, dVar5.A[i23].a(), 5);
        }
    }

    public static void a(Object obj, StringBuilder sb) {
        String hexString;
        int iLastIndexOf;
        if (obj == null) {
            hexString = Constants.NULL_VERSION_ID;
        } else {
            String simpleName = obj.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            hexString = Integer.toHexString(System.identityHashCode(obj));
        }
        sb.append(hexString);
    }

    public static void a(List<f> list, int i2, int i3) {
        int iA;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            f fVar = list.get(i4);
            HashSet<d> hashSet = null;
            if (fVar == null) {
                throw null;
            }
            if (i2 == 0) {
                hashSet = fVar.h;
            } else if (i2 == 1) {
                hashSet = fVar.i;
            }
            for (d dVar : hashSet) {
                if (dVar.b0) {
                    int i5 = i2 * 2;
                    c[] cVarArr = dVar.A;
                    c cVar = cVarArr[i5];
                    c cVar2 = cVarArr[i5 + 1];
                    if ((cVar.f888d == null || cVar2.f888d == null) ? false : true) {
                        iA = cVar.a() + a(dVar, i2);
                    } else if (dVar.G == 0.0f || dVar.b(i2) != d.a.MATCH_CONSTRAINT) {
                        int i6 = i3 - (i2 == 0 ? dVar.K : i2 == 1 ? dVar.L : 0);
                        iA = i6 - dVar.c(i2);
                        dVar.a(iA, i6, i2);
                    } else {
                        int iA2 = a(dVar);
                        int i7 = (int) dVar.A[i5].a.g;
                        j jVar = cVar2.a;
                        jVar.f = cVar.a;
                        jVar.g = iA2;
                        jVar.f917b = 1;
                        dVar.a(i7, i7 + iA2, i2);
                    }
                    i.a(dVar, i2, iA);
                }
            }
        }
    }

    public static void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static boolean a(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    public static boolean a(int i2, Rect rect, Rect rect2, Rect rect3) {
        boolean z2;
        int i3;
        int i4;
        boolean zA = a(i2, rect, rect2);
        if (a(i2, rect, rect3) || !zA) {
            return false;
        }
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else if (rect.right <= rect3.left) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else if (rect.top >= rect3.bottom) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else if (rect.left >= rect3.right) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || i2 == 17 || i2 == 66) {
            return true;
        }
        int iB = b(i2, rect, rect2);
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect3.left;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect3.top;
        } else if (i2 == 66) {
            i3 = rect3.right;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i3 = rect3.bottom;
            i4 = rect.bottom;
        }
        return iB < Math.max(1, i3 - i4);
    }

    public static boolean a(TypedArray typedArray, int i2, int i3, boolean z2) {
        return typedArray.getBoolean(i2, typedArray.getBoolean(i3, z2));
    }

    public static boolean a(Rect rect, Rect rect2, int i2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            return (i3 > i4 || rect.left >= i4) && rect.left > rect2.left;
        }
        if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            return (i5 > i6 || rect.top >= i6) && rect.top > rect2.top;
        }
        if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            return (i7 < i8 || rect.right <= i8) && rect.right < rect2.right;
        }
        if (i2 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        return (i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom;
    }

    public static boolean a(Drawable drawable, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            return drawable.setLayoutDirection(i2);
        }
        if (i3 >= 17) {
            if (!j) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                    i = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e2);
                }
                j = true;
            }
            Method method = i;
            if (method != null) {
                try {
                    method.invoke(drawable, Integer.valueOf(i2));
                    return true;
                } catch (Exception e3) {
                    Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e3);
                    i = null;
                }
            }
        }
        return false;
    }

    public static boolean a(ViewGroup viewGroup, View view) {
        while (view != null) {
            if (view == viewGroup) {
                return true;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return false;
            }
            view = (View) parent;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0187  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    public static boolean a(d dVar, f fVar, List<f> list, boolean z2) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        c cVar5;
        c cVar6;
        if (dVar == null) {
            return true;
        }
        dVar.c0 = false;
        c.f.a.h.e eVar = (c.f.a.h.e) dVar.D;
        f fVar2 = dVar.p;
        if (fVar2 != null) {
            if (fVar2 != fVar) {
                fVar.a.addAll(fVar2.a);
                fVar.f.addAll(dVar.p.f);
                fVar.g.addAll(dVar.p.g);
                if (!dVar.p.f911d) {
                    fVar.f911d = false;
                }
                list.remove(dVar.p);
                Iterator<d> it = dVar.p.a.iterator();
                while (it.hasNext()) {
                    it.next().p = fVar;
                }
            }
            return true;
        }
        dVar.b0 = true;
        fVar.a.add(dVar);
        dVar.p = fVar;
        if (dVar.s.f888d == null && dVar.u.f888d == null && dVar.t.f888d == null && dVar.v.f888d == null && dVar.w.f888d == null && dVar.z.f888d == null) {
            fVar.f911d = false;
            eVar.D0 = false;
            dVar.b0 = false;
            if (z2) {
                return false;
            }
        }
        if (dVar.t.f888d != null && dVar.v.f888d != null) {
            eVar.i();
            d.a aVar = d.a.WRAP_CONTENT;
            if (z2) {
                fVar.f911d = false;
                eVar.D0 = false;
                dVar.b0 = false;
                return false;
            }
            d dVar2 = dVar.t.f888d.f886b;
            d dVar3 = dVar.D;
            if (dVar2 != dVar3 || dVar.v.f888d.f886b != dVar3) {
                fVar.f911d = false;
                eVar.D0 = false;
                dVar.b0 = false;
            }
        }
        if (dVar.s.f888d != null && dVar.u.f888d != null) {
            eVar.e();
            d.a aVar2 = d.a.WRAP_CONTENT;
            if (z2) {
                fVar.f911d = false;
                eVar.D0 = false;
                dVar.b0 = false;
                return false;
            }
            d dVar4 = dVar.s.f888d.f886b;
            d dVar5 = dVar.D;
            if (dVar4 != dVar5 || dVar.u.f888d.f886b != dVar5) {
                fVar.f911d = false;
                eVar.D0 = false;
                dVar.b0 = false;
            }
        }
        if (((dVar.e() == d.a.MATCH_CONSTRAINT) ^ (dVar.i() == d.a.MATCH_CONSTRAINT)) && dVar.G != 0.0f) {
            a(dVar);
        } else if (dVar.e() == d.a.MATCH_CONSTRAINT || dVar.i() == d.a.MATCH_CONSTRAINT) {
            fVar.f911d = false;
            eVar.D0 = false;
            dVar.b0 = false;
            if (z2) {
                return false;
            }
        }
        if ((dVar.s.f888d != null || dVar.u.f888d != null) && (((cVar = dVar.s.f888d) == null || cVar.f886b != dVar.D || dVar.u.f888d != null) && ((cVar2 = dVar.u.f888d) == null || cVar2.f886b != dVar.D || dVar.s.f888d != null))) {
            c cVar7 = dVar.s.f888d;
            if (cVar7 != null) {
                d dVar6 = cVar7.f886b;
                d dVar7 = dVar.D;
                if (dVar6 == dVar7 && (cVar3 = dVar.u.f888d) != null && cVar3.f886b == dVar7) {
                    if (dVar.z.f888d == null && !(dVar instanceof c.f.a.h.g) && !(dVar instanceof c.f.a.h.h)) {
                        fVar.f.add(dVar);
                    }
                }
            }
        } else if (dVar.z.f888d == null) {
            fVar.f.add(dVar);
        }
        if ((dVar.t.f888d != null || dVar.v.f888d != null) && (((cVar4 = dVar.t.f888d) == null || cVar4.f886b != dVar.D || dVar.v.f888d != null) && ((cVar5 = dVar.v.f888d) == null || cVar5.f886b != dVar.D || dVar.t.f888d != null))) {
            c cVar8 = dVar.t.f888d;
            if (cVar8 != null) {
                d dVar8 = cVar8.f886b;
                d dVar9 = dVar.D;
                if (dVar8 == dVar9 && (cVar6 = dVar.v.f888d) != null && cVar6.f886b == dVar9) {
                    if (dVar.z.f888d == null && dVar.w.f888d == null && !(dVar instanceof c.f.a.h.g) && !(dVar instanceof c.f.a.h.h)) {
                        fVar.g.add(dVar);
                    }
                }
            }
        } else if (dVar.z.f888d == null) {
            fVar.g.add(dVar);
        }
        if (dVar instanceof c.f.a.h.h) {
            fVar.f911d = false;
            eVar.D0 = false;
            dVar.b0 = false;
            if (z2) {
                return false;
            }
            c.f.a.h.h hVar = (c.f.a.h.h) dVar;
            for (int i2 = 0; i2 < hVar.l0; i2++) {
                if (!a(hVar.k0[i2], fVar, list, z2)) {
                    return false;
                }
            }
        }
        int length = dVar.A.length;
        for (int i3 = 0; i3 < length; i3++) {
            c cVar9 = dVar.A[i3];
            c cVar10 = cVar9.f888d;
            if (cVar10 != null && cVar10.f886b != dVar.D) {
                if (cVar9.f887c == c.EnumC0019c.CENTER) {
                    fVar.f911d = false;
                    eVar.D0 = false;
                    dVar.b0 = false;
                    if (z2) {
                        return false;
                    }
                } else {
                    j jVar = cVar9.a;
                    if (cVar10 != null && cVar10.f888d != cVar9) {
                        cVar10.a.a.add(jVar);
                    }
                }
                if (!a(cVar9.f888d.f886b, fVar, list, z2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean a(File file, Resources resources, int i2) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
            try {
                boolean zA = a(file, inputStreamOpenRawResource);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused) {
                    }
                }
                return zA;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static boolean a(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i2);
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean a(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static boolean a(c.h.f.c[] cVarArr, c.h.f.c[] cVarArr2) {
        if (cVarArr == null || cVarArr2 == null || cVarArr.length != cVarArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < cVarArr.length; i2++) {
            if (cVarArr[i2].a != cVarArr2[i2].a || cVarArr[i2].f993b.length != cVarArr2[i2].f993b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] a(float[] fArr, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i2 < 0 || i2 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i4 = i3 - i2;
        int iMin = Math.min(i4, length - i2);
        float[] fArr2 = new float[i4];
        System.arraycopy(fArr, i2, fArr2, 0, iMin);
        return fArr2;
    }

    public static Drawable[] a(TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 18) {
            return textView.getCompoundDrawablesRelative();
        }
        if (i2 < 17) {
            return textView.getCompoundDrawables();
        }
        boolean z2 = textView.getLayoutDirection() == 1;
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        if (z2) {
            Drawable drawable = compoundDrawables[2];
            Drawable drawable2 = compoundDrawables[0];
            compoundDrawables[0] = drawable;
            compoundDrawables[2] = drawable2;
        }
        return compoundDrawables;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098 A[Catch: NumberFormatException -> 0x00ba, LOOP:3: B:29:0x006d->B:49:0x0098, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00ba, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b2), top: B:71:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[Catch: NumberFormatException -> 0x00ba, TryCatch #0 {NumberFormatException -> 0x00ba, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b2), top: B:71:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad A[Catch: NumberFormatException -> 0x00ba, TryCatch #0 {NumberFormatException -> 0x00ba, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b2), top: B:71:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        if (r13 == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static c.h.f.c[] a(java.lang.String r16) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.a.a.a.a.a(java.lang.String):c.h.f.c[]");
    }

    public static c.h.f.c[] a(c.h.f.c[] cVarArr) {
        if (cVarArr == null) {
            return null;
        }
        c.h.f.c[] cVarArr2 = new c.h.f.c[cVarArr.length];
        for (int i2 = 0; i2 < cVarArr.length; i2++) {
            cVarArr2[i2] = new c.h.f.c(cVarArr[i2]);
        }
        return cVarArr2;
    }

    public static int b(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    public static int b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i2, int i3) {
        return !a(xmlPullParser, str) ? i3 : typedArray.getInt(i2, i3);
    }

    public static int b(Drawable drawable) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return drawable.getLayoutDirection();
        }
        if (i2 >= 17) {
            if (!l) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                    k = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e2) {
                    Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e2);
                }
                l = true;
            }
            Method method = k;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(drawable, new Object[0])).intValue();
                } catch (Exception e3) {
                    Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e3);
                    k = null;
                }
            }
        }
        return 0;
    }

    public static int b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return Build.VERSION.SDK_INT >= 17 ? marginLayoutParams.getMarginStart() : marginLayoutParams.leftMargin;
    }

    public static int b(RecyclerView.a0 a0Var, t tVar, View view, View view2, RecyclerView.o oVar, boolean z2) {
        if (oVar.d() == 0 || a0Var.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return a0Var.a();
        }
        return (int) (((tVar.a(view2) - tVar.d(view)) / (Math.abs(oVar.j(view) - oVar.j(view2)) + 1)) * a0Var.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ColorStateList b(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 21) {
            return compoundButton.getButtonTintList();
        }
        if (compoundButton instanceof c.h.m.e) {
            return ((c.h.m.e) compoundButton).getSupportButtonTintList();
        }
        return null;
    }

    public static Path b(String str) {
        Path path = new Path();
        c.h.f.c[] cVarArrA = a(str);
        if (cVarArrA == null) {
            return null;
        }
        try {
            c.h.f.c.a(cVarArrA, path);
            return path;
        } catch (RuntimeException e2) {
            throw new RuntimeException(d.a.a.a.a.b("Error in parsing ", str), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    public static c.h.j.c.a b(TextView textView) {
        int breakStrategy;
        int hyphenationFrequency;
        TextDirectionHeuristic textDirectionHeuristic;
        if (Build.VERSION.SDK_INT >= 28) {
            return new c.h.j.c.a(textView.getTextMetricsParams());
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        if (Build.VERSION.SDK_INT >= 23) {
            breakStrategy = 1;
            hyphenationFrequency = 1;
        } else {
            breakStrategy = 0;
            hyphenationFrequency = 0;
        }
        TextDirectionHeuristic textDirectionHeuristic2 = Build.VERSION.SDK_INT >= 18 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : null;
        if (Build.VERSION.SDK_INT >= 23) {
            breakStrategy = textView.getBreakStrategy();
            hyphenationFrequency = textView.getHyphenationFrequency();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
                textDirectionHeuristic = TextDirectionHeuristics.LTR;
            } else if (Build.VERSION.SDK_INT < 28 || (textView.getInputType() & 15) != 3) {
                boolean z2 = textView.getLayoutDirection() == 1;
                switch (textView.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (!z2) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                        } else {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(DecimalFormatSymbols.getInstance(textView.getTextLocale()).getDigitStrings()[0].codePointAt(0));
                if (directionality == 1 || directionality == 2) {
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                } else {
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                }
            }
            textDirectionHeuristic2 = textDirectionHeuristic;
        }
        return new c.h.j.c.a(textPaint, textDirectionHeuristic2, breakStrategy, hyphenationFrequency);
    }

    public static String b(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 640;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            i3 = 269222528;
        } else if (i4 >= 24) {
            i3 = 787072;
        }
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i3);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Drawable drawable, int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i2);
        } else if (drawable instanceof c.h.f.k.a) {
            ((c.h.f.k.a) drawable).setTint(i2);
        }
    }

    public static void b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                a(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                a(layoutInflater, factory2);
            }
        }
    }

    public static void b(TextView textView, int i2) {
        a(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void b(Object obj) {
        if (!f436d) {
            try {
                f435c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e2) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e2);
            }
            f436d = true;
        }
        Class<?> cls = f435c;
        if (cls == null) {
            return;
        }
        if (!f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f437e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e3);
            }
            f = true;
        }
        Field field = f437e;
        if (field == null) {
            return;
        }
        LongSparseArray longSparseArray = null;
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e4) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e4);
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }

    public static boolean b(int i2) {
        return i2 >= 28 && i2 <= 31;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static CharSequence[] b(TypedArray typedArray, int i2, int i3) {
        CharSequence[] textArray = typedArray.getTextArray(i2);
        return textArray == null ? typedArray.getTextArray(i3) : textArray;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public static int c(int i2, Rect rect, Rect rect2) {
        int iHeight;
        int i3;
        int iHeight2;
        if (i2 == 17) {
            iHeight = (rect.height() / 2) + rect.top;
            i3 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i2 != 33) {
                if (i2 == 66) {
                    iHeight = (rect.height() / 2) + rect.top;
                    i3 = rect2.top;
                    iHeight2 = rect2.height();
                } else if (i2 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
            }
            iHeight = (rect.width() / 2) + rect.left;
            i3 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - ((iHeight2 / 2) + i3));
    }

    public static n c(Object obj) {
        return new n(obj, null);
    }

    public static void c(TextView textView, int i2) {
        a(i2);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i2 != fontMetricsInt) {
            textView.setLineSpacing(i2 - fontMetricsInt, 1.0f);
        }
    }

    public static boolean c(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.isAutoMirrored();
        }
        return false;
    }

    public static boolean c(Object obj, Object obj2) {
        if (Build.VERSION.SDK_INT >= 19) {
            return defpackage.a.a(obj, obj2);
        }
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T d(Drawable drawable) {
        return drawable instanceof c.h.f.k.b ? (T) ((c.h.f.k.b) drawable).a() : drawable;
    }

    public static void d(TextView textView, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i2);
        } else {
            textView.setTextAppearance(textView.getContext(), i2);
        }
    }

    public static Drawable e(Drawable drawable) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return drawable;
        }
        if (i2 >= 21) {
            return !(drawable instanceof c.h.f.k.a) ? new c.h.f.k.d(drawable) : drawable;
        }
        return !(drawable instanceof c.h.f.k.a) ? new c.h.f.k.c(drawable) : drawable;
    }
}
