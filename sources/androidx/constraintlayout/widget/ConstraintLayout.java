package androidx.constraintlayout.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import c.f.a.h.d;
import c.f.a.h.e;
import c.f.a.h.g;
import c.f.a.h.j;
import c.f.a.h.k;
import c.f.a.h.n;
import c.f.b.b;
import c.f.b.c;
import c.f.b.f;
import c.f.b.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray<View> f150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<b> f151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<d> f152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f153e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public int k;
    public c l;
    public int m;
    public HashMap<String, Integer> n;
    public int o;
    public int p;

    public static class a extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        public int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public boolean U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;
        public boolean Z;
        public int a;
        public int a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f154b;
        public int b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f155c;
        public int c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f156d;
        public int d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f157e;
        public int e0;
        public int f;
        public int f0;
        public int g;
        public float g0;
        public int h;
        public int h0;
        public int i;
        public int i0;
        public int j;
        public float j0;
        public int k;
        public d k0;
        public int l;
        public boolean l0;
        public int m;
        public int n;
        public float o;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public int w;
        public int x;
        public int y;
        public float z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a, reason: collision with other inner class name */
        public static class C0000a {
            public static final SparseIntArray a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                a = sparseIntArray;
                sparseIntArray.append(h.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                a.append(h.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                a.append(h.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                a.append(h.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                a.append(h.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                a.append(h.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                a.append(h.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                a.append(h.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                a.append(h.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                a.append(h.ConstraintLayout_Layout_layout_constraintCircle, 2);
                a.append(h.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                a.append(h.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                a.append(h.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                a.append(h.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                a.append(h.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                a.append(h.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                a.append(h.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                a.append(h.ConstraintLayout_Layout_android_orientation, 1);
                a.append(h.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                a.append(h.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                a.append(h.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                a.append(h.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                a.append(h.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                a.append(h.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                a.append(h.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                a.append(h.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                a.append(h.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                a.append(h.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                a.append(h.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                a.append(h.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                a.append(h.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                a.append(h.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                a.append(h.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                a.append(h.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                a.append(h.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                a.append(h.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                a.append(h.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                a.append(h.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                a.append(h.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                a.append(h.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                a.append(h.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                a.append(h.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                a.append(h.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                a.append(h.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                a.append(h.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                a.append(h.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                a.append(h.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                a.append(h.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                a.append(h.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                a.append(h.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            }
        }

        public a(int i, int i2) {
            super(i, i2);
            this.a = -1;
            this.f154b = -1;
            this.f155c = -1.0f;
            this.f156d = -1;
            this.f157e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = true;
            this.V = true;
            this.W = false;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.a0 = -1;
            this.b0 = -1;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = 0.5f;
            this.k0 = new d();
            this.l0 = false;
        }

        public a(Context context, AttributeSet attributeSet) {
            String str;
            int i;
            super(context, attributeSet);
            this.a = -1;
            this.f154b = -1;
            this.f155c = -1.0f;
            this.f156d = -1;
            this.f157e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = true;
            this.V = true;
            this.W = false;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.a0 = -1;
            this.b0 = -1;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = 0.5f;
            this.k0 = new d();
            this.l0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int i3 = C0000a.a.get(index);
                switch (i3) {
                    case 1:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        continue;
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.m);
                        this.m = resourceId;
                        if (resourceId == -1) {
                            this.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 3:
                        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.n);
                        continue;
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.o) % 360.0f;
                        this.o = f;
                        if (f < 0.0f) {
                            this.o = (360.0f - f) % 360.0f;
                        } else {
                            continue;
                        }
                        break;
                    case 5:
                        this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.a);
                        continue;
                        break;
                    case 6:
                        this.f154b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f154b);
                        continue;
                        break;
                    case 7:
                        this.f155c = typedArrayObtainStyledAttributes.getFloat(index, this.f155c);
                        continue;
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f156d);
                        this.f156d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f156d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f157e);
                        this.f157e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f157e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
                        this.f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.g);
                        this.g = resourceId5;
                        if (resourceId5 == -1) {
                            this.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.h);
                        this.h = resourceId6;
                        if (resourceId6 == -1) {
                            this.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.i);
                        this.i = resourceId7;
                        if (resourceId7 == -1) {
                            this.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                        this.j = resourceId8;
                        if (resourceId8 == -1) {
                            this.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.k);
                        this.k = resourceId9;
                        if (resourceId9 == -1) {
                            this.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.l);
                        this.l = resourceId10;
                        if (resourceId10 == -1) {
                            this.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
                        this.p = resourceId11;
                        if (resourceId11 == -1) {
                            this.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.q);
                        this.q = resourceId12;
                        if (resourceId12 == -1) {
                            this.q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.r);
                        this.r = resourceId13;
                        if (resourceId13 == -1) {
                            this.r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
                        this.s = resourceId14;
                        if (resourceId14 == -1) {
                            this.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 21:
                        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        continue;
                        break;
                    case 22:
                        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.u);
                        continue;
                        break;
                    case 23:
                        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.v);
                        continue;
                        break;
                    case 24:
                        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.w);
                        continue;
                        break;
                    case 25:
                        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.x);
                        continue;
                        break;
                    case 26:
                        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.y);
                        continue;
                        break;
                    case 27:
                        this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                        continue;
                        break;
                    case 28:
                        this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                        break;
                    case 29:
                        this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
                        continue;
                        break;
                    case 30:
                        this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                        continue;
                        break;
                    case 31:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.H = i4;
                        if (i4 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        }
                        break;
                    case 32:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.I = i5;
                        if (i5 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        }
                        break;
                    case 33:
                        try {
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            continue;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                        break;
                    case 35:
                        this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                        continue;
                        break;
                    case 36:
                        try {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                        break;
                    case 38:
                        this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                        continue;
                        break;
                    default:
                        switch (i3) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String strSubstring = this.B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.B.substring(i);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                        }
                                    } else {
                                        String strSubstring3 = this.B.substring(i, iIndexOf2);
                                        String strSubstring4 = this.B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f2 = Float.parseFloat(strSubstring3);
                                                float f3 = Float.parseFloat(strSubstring4);
                                                if (f2 > 0.0f && f3 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(f3 / f2);
                                                    } else {
                                                        Math.abs(f2 / f3);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case 47:
                                this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case 50:
                                this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                continue;
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = -1;
            this.f154b = -1;
            this.f155c = -1.0f;
            this.f156d = -1;
            this.f157e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = true;
            this.V = true;
            this.W = false;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.a0 = -1;
            this.b0 = -1;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = 0.5f;
            this.k0 = new d();
            this.l0 = false;
        }

        public void a() {
            this.X = false;
            this.U = true;
            this.V = true;
            if (((ViewGroup.MarginLayoutParams) this).width == -2 && this.S) {
                this.U = false;
                this.H = 1;
            }
            if (((ViewGroup.MarginLayoutParams) this).height == -2 && this.T) {
                this.V = false;
                this.I = 1;
            }
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == 0 || i == -1) {
                this.U = false;
                if (((ViewGroup.MarginLayoutParams) this).width == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == 0 || i2 == -1) {
                this.V = false;
                if (((ViewGroup.MarginLayoutParams) this).height == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.f155c == -1.0f && this.a == -1 && this.f154b == -1) {
                return;
            }
            this.X = true;
            this.U = true;
            this.V = true;
            if (!(this.k0 instanceof g)) {
                this.k0 = new g();
            }
            ((g) this.k0).g(this.R);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004c  */
        /* JADX WARN: Code duplicated, block: B:19:0x0053  */
        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Code duplicated, block: B:25:0x0060  */
        /* JADX WARN: Code duplicated, block: B:28:0x0066  */
        /* JADX WARN: Code duplicated, block: B:35:0x007c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0084  */
        /* JADX WARN: Code duplicated, block: B:38:0x0088  */
        /* JADX WARN: Code duplicated, block: B:40:0x008f  */
        /* JADX WARN: Code duplicated, block: B:42:0x0093  */
        /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            float f;
            int i6;
            int i7;
            int i8 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i9 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i);
            this.c0 = -1;
            this.d0 = -1;
            this.a0 = -1;
            this.b0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.e0 = this.t;
            this.f0 = this.v;
            this.g0 = this.z;
            this.h0 = this.a;
            this.i0 = this.f154b;
            this.j0 = this.f155c;
            boolean z = false;
            if (1 == getLayoutDirection()) {
                int i10 = this.p;
                if (i10 != -1) {
                    this.c0 = i10;
                } else {
                    int i11 = this.q;
                    if (i11 != -1) {
                        this.d0 = i11;
                    } else {
                        i2 = this.r;
                        if (i2 != -1) {
                            this.b0 = i2;
                            z = true;
                        }
                        i3 = this.s;
                        if (i3 != -1) {
                            this.a0 = i3;
                            z = true;
                        }
                        i4 = this.x;
                        if (i4 != -1) {
                            this.f0 = i4;
                        }
                        i5 = this.y;
                        if (i5 != -1) {
                            this.e0 = i5;
                        }
                        if (z) {
                            this.g0 = 1.0f - this.z;
                        }
                        if (this.X && this.R == 1) {
                            f = this.f155c;
                            if (f != -1.0f) {
                                this.j0 = 1.0f - f;
                                this.h0 = -1;
                                this.i0 = -1;
                            } else {
                                i6 = this.a;
                                if (i6 != -1) {
                                    this.i0 = i6;
                                    this.h0 = -1;
                                } else {
                                    i7 = this.f154b;
                                    if (i7 != -1) {
                                        this.h0 = i7;
                                        this.i0 = -1;
                                    }
                                }
                                this.j0 = -1.0f;
                            }
                        }
                    }
                }
                z = true;
                i2 = this.r;
                if (i2 != -1) {
                    this.b0 = i2;
                    z = true;
                }
                i3 = this.s;
                if (i3 != -1) {
                    this.a0 = i3;
                    z = true;
                }
                i4 = this.x;
                if (i4 != -1) {
                    this.f0 = i4;
                }
                i5 = this.y;
                if (i5 != -1) {
                    this.e0 = i5;
                }
                if (z) {
                    this.g0 = 1.0f - this.z;
                }
                if (this.X) {
                    f = this.f155c;
                    if (f != -1.0f) {
                        this.j0 = 1.0f - f;
                        this.h0 = -1;
                        this.i0 = -1;
                    } else {
                        i6 = this.a;
                        if (i6 != -1) {
                            this.i0 = i6;
                            this.h0 = -1;
                        } else {
                            i7 = this.f154b;
                            if (i7 != -1) {
                                this.h0 = i7;
                                this.i0 = -1;
                            }
                        }
                        this.j0 = -1.0f;
                    }
                }
            } else {
                int i12 = this.p;
                if (i12 != -1) {
                    this.b0 = i12;
                }
                int i13 = this.q;
                if (i13 != -1) {
                    this.a0 = i13;
                }
                int i14 = this.r;
                if (i14 != -1) {
                    this.c0 = i14;
                }
                int i15 = this.s;
                if (i15 != -1) {
                    this.d0 = i15;
                }
                int i16 = this.x;
                if (i16 != -1) {
                    this.e0 = i16;
                }
                int i17 = this.y;
                if (i17 != -1) {
                    this.f0 = i17;
                }
            }
            if (this.r == -1 && this.s == -1 && this.q == -1 && this.p == -1) {
                int i18 = this.f;
                if (i18 != -1) {
                    this.c0 = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                    }
                } else {
                    int i19 = this.g;
                    if (i19 != -1) {
                        this.d0 = i19;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i9 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i9;
                        }
                    }
                }
                int i20 = this.f156d;
                if (i20 != -1) {
                    this.a0 = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                } else {
                    int i21 = this.f157e;
                    if (i21 == -1) {
                        return;
                    }
                    this.b0 = i21;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
            }
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.f150b = new SparseArray<>();
        this.f151c = new ArrayList<>(4);
        this.f152d = new ArrayList<>(100);
        this.f153e = new e();
        this.f = 0;
        this.g = 0;
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.j = true;
        this.k = 7;
        this.l = null;
        this.m = -1;
        this.n = new HashMap<>();
        this.o = -1;
        this.p = -1;
        a((AttributeSet) null);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f150b = new SparseArray<>();
        this.f151c = new ArrayList<>(4);
        this.f152d = new ArrayList<>(100);
        this.f153e = new e();
        this.f = 0;
        this.g = 0;
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.j = true;
        this.k = 7;
        this.l = null;
        this.m = -1;
        this.n = new HashMap<>();
        this.o = -1;
        this.p = -1;
        a(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f150b = new SparseArray<>();
        this.f151c = new ArrayList<>(4);
        this.f152d = new ArrayList<>(100);
        this.f153e = new e();
        this.f = 0;
        this.g = 0;
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.j = true;
        this.k = 7;
        this.l = null;
        this.m = -1;
        this.n = new HashMap<>();
        this.o = -1;
        this.p = -1;
        a(attributeSet);
    }

    public final d a(int i) {
        if (i == 0) {
            return this.f153e;
        }
        View viewFindViewById = this.f150b.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f153e;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((a) viewFindViewById.getLayoutParams()).k0;
    }

    public final d a(View view) {
        if (view == this) {
            return this.f153e;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).k0;
    }

    public Object a(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.n;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.n.get(str);
    }

    public final void a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof f) {
                f fVar = (f) childAt;
                if (fVar.f938c != null) {
                    a aVar = (a) fVar.getLayoutParams();
                    a aVar2 = (a) fVar.f938c.getLayoutParams();
                    d dVar = aVar2.k0;
                    dVar.Y = 0;
                    aVar.k0.f(dVar.j());
                    aVar.k0.e(aVar2.k0.d());
                    aVar2.k0.Y = 8;
                }
            }
        }
        int size = this.f151c.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                if (this.f151c.get(i2) == null) {
                    throw null;
                }
            }
        }
    }

    public final void a(int i, int i2) {
        boolean z;
        int baseline;
        int childMeasureSpec;
        int childMeasureSpec2;
        int childMeasureSpec3;
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                d dVar = aVar.k0;
                if (!aVar.X && !aVar.Y) {
                    dVar.Y = childAt.getVisibility();
                    int measuredWidth = ((ViewGroup.MarginLayoutParams) aVar).width;
                    int measuredHeight = ((ViewGroup.MarginLayoutParams) aVar).height;
                    boolean z2 = aVar.U;
                    boolean z3 = true;
                    if (z2 || aVar.V || (!z2 && aVar.H == 1) || ((ViewGroup.MarginLayoutParams) aVar).width == -1 || (!aVar.V && (aVar.I == 1 || ((ViewGroup.MarginLayoutParams) aVar).height == -1))) {
                        if (measuredWidth == 0) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingRight, -2);
                            z = true;
                        } else if (measuredWidth == -1) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingRight, -1);
                            z = false;
                        } else {
                            z = measuredWidth == -2;
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingRight, measuredWidth);
                        }
                        if (measuredHeight == 0) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
                        } else {
                            if (measuredHeight == -1) {
                                childMeasureSpec3 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -1);
                                z3 = false;
                            } else {
                                z3 = measuredHeight == -2;
                                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, measuredHeight);
                            }
                            childAt.measure(childMeasureSpec, childMeasureSpec3);
                            measuredWidth = childAt.getMeasuredWidth();
                            measuredHeight = childAt.getMeasuredHeight();
                        }
                        childMeasureSpec3 = childMeasureSpec2;
                        childAt.measure(childMeasureSpec, childMeasureSpec3);
                        measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                    } else {
                        z3 = false;
                        z = false;
                    }
                    dVar.f(measuredWidth);
                    dVar.e(measuredHeight);
                    if (z) {
                        dVar.T = measuredWidth;
                    }
                    if (z3) {
                        dVar.U = measuredHeight;
                    }
                    if (aVar.W && (baseline = childAt.getBaseline()) != -1) {
                        dVar.Q = baseline;
                    }
                }
            }
        }
    }

    public void a(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.n == null) {
                this.n = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.n.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public final void a(AttributeSet attributeSet) {
        this.f153e.X = this;
        this.f150b.put(getId(), this);
        this.l = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == h.ConstraintLayout_Layout_android_minWidth) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == h.ConstraintLayout_Layout_android_minHeight) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == h.ConstraintLayout_Layout_android_maxWidth) {
                    this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.h);
                } else if (index == h.ConstraintLayout_Layout_android_maxHeight) {
                    this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.i);
                } else if (index == h.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.k = typedArrayObtainStyledAttributes.getInt(index, this.k);
                } else if (index == h.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        c cVar = new c();
                        this.l = cVar;
                        cVar.a(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.l = null;
                    }
                    this.m = resourceId;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f153e.C0 = this.k;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:167:0x029d  */
    public final void b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int childMeasureSpec;
        int childMeasureSpec2;
        boolean z2;
        int childMeasureSpec3;
        boolean z3;
        int childMeasureSpec4;
        int baseline;
        boolean z4;
        boolean z5;
        int baseline2;
        ConstraintLayout constraintLayout = this;
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            i3 = 8;
            if (i6 >= childCount) {
                break;
            }
            View childAt = constraintLayout.getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                a aVar = (a) childAt.getLayoutParams();
                d dVar = aVar.k0;
                if (!aVar.X && !aVar.Y) {
                    dVar.Y = childAt.getVisibility();
                    int i7 = ((ViewGroup.MarginLayoutParams) aVar).width;
                    int i8 = ((ViewGroup.MarginLayoutParams) aVar).height;
                    if (i7 == 0 || i8 == 0) {
                        dVar.g().b();
                        dVar.f().b();
                    } else {
                        boolean z6 = i7 == -2;
                        int childMeasureSpec5 = ViewGroup.getChildMeasureSpec(i, paddingRight, i7);
                        boolean z7 = i8 == -2;
                        childAt.measure(childMeasureSpec5, ViewGroup.getChildMeasureSpec(i2, paddingBottom, i8));
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        dVar.f(measuredWidth);
                        dVar.e(measuredHeight);
                        if (z6) {
                            dVar.T = measuredWidth;
                        }
                        if (z7) {
                            dVar.U = measuredHeight;
                        }
                        if (aVar.W && (baseline2 = childAt.getBaseline()) != -1) {
                            dVar.Q = baseline2;
                        }
                        if (aVar.U && aVar.V) {
                            dVar.g().a(measuredWidth);
                            dVar.f().a(measuredHeight);
                        }
                    }
                }
            }
            i6++;
        }
        constraintLayout.f153e.s();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt2 = constraintLayout.getChildAt(i9);
            if (childAt2.getVisibility() == i3) {
                i4 = childCount;
                i5 = i9;
            } else {
                a aVar2 = (a) childAt2.getLayoutParams();
                d dVar2 = aVar2.k0;
                if (aVar2.X || aVar2.Y) {
                    i4 = childCount;
                    i5 = i9;
                } else {
                    dVar2.Y = childAt2.getVisibility();
                    int i10 = ((ViewGroup.MarginLayoutParams) aVar2).width;
                    int i11 = ((ViewGroup.MarginLayoutParams) aVar2).height;
                    if (i10 == 0 || i11 == 0) {
                        j jVar = dVar2.a(c.f.a.h.c.EnumC0019c.LEFT).a;
                        j jVar2 = dVar2.a(c.f.a.h.c.EnumC0019c.RIGHT).a;
                        boolean z8 = (dVar2.a(c.f.a.h.c.EnumC0019c.LEFT).f888d == null || dVar2.a(c.f.a.h.c.EnumC0019c.RIGHT).f888d == null) ? false : true;
                        j jVar3 = dVar2.a(c.f.a.h.c.EnumC0019c.TOP).a;
                        i4 = childCount;
                        j jVar4 = dVar2.a(c.f.a.h.c.EnumC0019c.BOTTOM).a;
                        i5 = i9;
                        boolean z9 = (dVar2.a(c.f.a.h.c.EnumC0019c.TOP).f888d == null || dVar2.a(c.f.a.h.c.EnumC0019c.BOTTOM).f888d == null) ? false : true;
                        if (i10 != 0 || i11 != 0 || !z8 || !z9) {
                            boolean z10 = constraintLayout.f153e.e() != d.a.WRAP_CONTENT;
                            boolean z11 = constraintLayout.f153e.i() != d.a.WRAP_CONTENT;
                            if (!z10) {
                                dVar2.g().b();
                            }
                            if (!z11) {
                                dVar2.f().b();
                            }
                            if (i10 == 0) {
                                if (z10) {
                                    if (dVar2.f904e == 0 && dVar2.G == 0.0f && dVar2.h == 0 && dVar2.i == 0) {
                                        z5 = dVar2.C[0] == d.a.MATCH_CONSTRAINT;
                                        if (!z5 && z8 && jVar.c() && jVar2.c()) {
                                            int i12 = (int) (jVar2.g - jVar.g);
                                            dVar2.g().a(i12);
                                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, paddingRight, i12);
                                            childMeasureSpec = childMeasureSpec2;
                                            z = false;
                                        }
                                    }
                                    if (!z5) {
                                    }
                                }
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingRight, -2);
                                z = true;
                                z10 = false;
                            } else if (i10 == -1) {
                                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, paddingRight, -1);
                                childMeasureSpec = childMeasureSpec2;
                                z = false;
                            } else {
                                z = i10 == -2;
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingRight, i10);
                            }
                            if (i11 == 0) {
                                if (z11) {
                                    if (dVar2.f == 0 && dVar2.G == 0.0f && dVar2.k == 0 && dVar2.l == 0) {
                                        z4 = dVar2.C[1] == d.a.MATCH_CONSTRAINT;
                                        if (!z4 && z9 && jVar3.c() && jVar4.c()) {
                                            int i13 = (int) (jVar4.g - jVar3.g);
                                            dVar2.f().a(i13);
                                            childMeasureSpec4 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, i13);
                                            z2 = z11;
                                            childMeasureSpec3 = childMeasureSpec4;
                                            z3 = false;
                                        }
                                    }
                                    if (!z4) {
                                    }
                                }
                                childMeasureSpec3 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
                                z2 = false;
                                z3 = true;
                            } else if (i11 == -1) {
                                childMeasureSpec4 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -1);
                                z2 = z11;
                                childMeasureSpec3 = childMeasureSpec4;
                                z3 = false;
                            } else {
                                boolean z12 = i11 == -2;
                                z2 = z11;
                                childMeasureSpec3 = ViewGroup.getChildMeasureSpec(i2, paddingBottom, i11);
                                z3 = z12;
                            }
                            r21.measure(childMeasureSpec, childMeasureSpec3);
                            int measuredWidth2 = r21.getMeasuredWidth();
                            int measuredHeight2 = r21.getMeasuredHeight();
                            dVar2.f(measuredWidth2);
                            dVar2.e(measuredHeight2);
                            if (z) {
                                dVar2.T = measuredWidth2;
                            }
                            if (z3) {
                                dVar2.U = measuredHeight2;
                            }
                            if (z10) {
                                dVar2.g().a(measuredWidth2);
                            } else {
                                dVar2.g().f917b = 2;
                            }
                            if (z2) {
                                dVar2.f().a(measuredHeight2);
                            } else {
                                dVar2.f().f917b = 2;
                            }
                            if (aVar2.W && (baseline = childAt2.getBaseline()) != -1) {
                                dVar2.Q = baseline;
                            }
                        }
                    } else {
                        i4 = childCount;
                        i5 = i9;
                    }
                }
            }
            i9 = i5 + 1;
            childCount = i4;
            i3 = 8;
            constraintLayout = this;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        int i4 = Integer.parseInt(strArrSplit[2]);
                        int i5 = (int) ((i2 / 1080.0f) * width);
                        int i6 = (int) ((i3 / 1920.0f) * height);
                        int i7 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i5;
                        float f2 = i6;
                        float f3 = i5 + ((int) ((i4 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i6 + i7;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public int getMaxHeight() {
        return this.i;
    }

    public int getMaxWidth() {
        return this.h;
    }

    public int getMinHeight() {
        return this.g;
    }

    public int getMinWidth() {
        return this.f;
    }

    public int getOptimizationLevel() {
        return this.f153e.C0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            d dVar = aVar.k0;
            if ((childAt.getVisibility() != 8 || aVar.X || aVar.Y || zIsInEditMode) && !aVar.Z) {
                int i6 = dVar.M + dVar.O;
                int i7 = dVar.N + dVar.P;
                int iJ = dVar.j() + i6;
                int iD = dVar.d() + i7;
                childAt.layout(i6, i7, iJ, iD);
                if ((childAt instanceof f) && (content = ((f) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(i6, i7, iJ, iD);
                }
            }
        }
        int size = this.f151c.size();
        if (size > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                if (this.f151c.get(i8) == null) {
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0271  */
    /* JADX WARN: Code duplicated, block: B:104:0x027a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0280  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:120:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:127:0x031b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0332  */
    /* JADX WARN: Code duplicated, block: B:132:0x0335 A[LOOP:6: B:131:0x0333->B:132:0x0335, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x0346  */
    /* JADX WARN: Code duplicated, block: B:137:0x034e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0355  */
    /* JADX WARN: Code duplicated, block: B:144:0x036a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0383  */
    /* JADX WARN: Code duplicated, block: B:152:0x038f  */
    /* JADX WARN: Code duplicated, block: B:154:0x039c  */
    /* JADX WARN: Code duplicated, block: B:155:0x03a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:167:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x0400  */
    /* JADX WARN: Code duplicated, block: B:172:0x0409  */
    /* JADX WARN: Code duplicated, block: B:174:0x0417  */
    /* JADX WARN: Code duplicated, block: B:177:0x0423  */
    /* JADX WARN: Code duplicated, block: B:179:0x0427  */
    /* JADX WARN: Code duplicated, block: B:180:0x0430  */
    /* JADX WARN: Code duplicated, block: B:182:0x0433 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0435  */
    /* JADX WARN: Code duplicated, block: B:184:0x043c  */
    /* JADX WARN: Code duplicated, block: B:185:0x043e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x0447  */
    /* JADX WARN: Code duplicated, block: B:189:0x044c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0491  */
    /* JADX WARN: Code duplicated, block: B:227:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:229:0x04c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:236:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:239:0x04db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:246:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:248:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:252:0x0516  */
    /* JADX WARN: Code duplicated, block: B:254:0x051c  */
    /* JADX WARN: Code duplicated, block: B:255:0x0531 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x0533  */
    /* JADX WARN: Code duplicated, block: B:258:0x0539  */
    /* JADX WARN: Code duplicated, block: B:260:0x0546  */
    /* JADX WARN: Code duplicated, block: B:261:0x0548  */
    /* JADX WARN: Code duplicated, block: B:267:0x0563  */
    /* JADX WARN: Code duplicated, block: B:269:0x0569  */
    /* JADX WARN: Code duplicated, block: B:270:0x0578  */
    /* JADX WARN: Code duplicated, block: B:271:0x057a  */
    /* JADX WARN: Code duplicated, block: B:277:0x0598  */
    /* JADX WARN: Code duplicated, block: B:279:0x059e  */
    /* JADX WARN: Code duplicated, block: B:281:0x05af  */
    /* JADX WARN: Code duplicated, block: B:283:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:289:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:291:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:292:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:294:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:300:0x060f  */
    /* JADX WARN: Code duplicated, block: B:302:0x061f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:308:0x0666  */
    /* JADX WARN: Code duplicated, block: B:313:0x0672  */
    /* JADX WARN: Code duplicated, block: B:317:0x067a  */
    /* JADX WARN: Code duplicated, block: B:324:0x068f  */
    /* JADX WARN: Code duplicated, block: B:326:0x0694  */
    /* JADX WARN: Code duplicated, block: B:327:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:328:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:332:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:334:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:335:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:336:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:340:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:342:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:343:0x0702  */
    /* JADX WARN: Code duplicated, block: B:345:0x070e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0730  */
    /* JADX WARN: Code duplicated, block: B:358:0x073a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:373:0x0774  */
    /* JADX WARN: Code duplicated, block: B:375:0x077e A[Catch: NumberFormatException -> 0x0784, TRY_ENTER, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x0784, blocks: (B:364:0x0754, B:370:0x0768, B:371:0x076e, B:375:0x077e), top: B:582:0x0754 }] */
    /* JADX WARN: Code duplicated, block: B:377:0x0784  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:380:0x078a  */
    /* JADX WARN: Code duplicated, block: B:383:0x07b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:387:0x07d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:391:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:393:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:396:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:397:0x0800  */
    /* JADX WARN: Code duplicated, block: B:399:0x0803  */
    /* JADX WARN: Code duplicated, block: B:401:0x0818  */
    /* JADX WARN: Code duplicated, block: B:406:0x0828  */
    /* JADX WARN: Code duplicated, block: B:40:0x0108 A[LOOP:0: B:36:0x00fa->B:40:0x0108, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:410:0x0833  */
    /* JADX WARN: Code duplicated, block: B:413:0x083f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:417:0x084c  */
    /* JADX WARN: Code duplicated, block: B:419:0x0850  */
    /* JADX WARN: Code duplicated, block: B:425:0x0865  */
    /* JADX WARN: Code duplicated, block: B:428:0x086d  */
    /* JADX WARN: Code duplicated, block: B:430:0x0873  */
    /* JADX WARN: Code duplicated, block: B:432:0x0879  */
    /* JADX WARN: Code duplicated, block: B:434:0x0884  */
    /* JADX WARN: Code duplicated, block: B:435:0x0887  */
    /* JADX WARN: Code duplicated, block: B:436:0x088c  */
    /* JADX WARN: Code duplicated, block: B:439:0x0899  */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:441:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:443:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:444:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:447:0x08bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:451:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:454:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:457:0x08de  */
    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    /* JADX WARN: Code duplicated, block: B:460:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:464:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:467:0x090a  */
    /* JADX WARN: Code duplicated, block: B:469:0x0914  */
    /* JADX WARN: Code duplicated, block: B:470:0x0916  */
    /* JADX WARN: Code duplicated, block: B:473:0x0921  */
    /* JADX WARN: Code duplicated, block: B:474:0x0923  */
    /* JADX WARN: Code duplicated, block: B:477:0x0943  */
    /* JADX WARN: Code duplicated, block: B:479:0x0951  */
    /* JADX WARN: Code duplicated, block: B:47:0x0120  */
    /* JADX WARN: Code duplicated, block: B:480:0x095b  */
    /* JADX WARN: Code duplicated, block: B:482:0x096b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0145 A[Catch: NotFoundException -> 0x0155, TryCatch #0 {NotFoundException -> 0x0155, blocks: (B:48:0x0124, B:50:0x0145, B:51:0x014b), top: B:580:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:535:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:540:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:542:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:545:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:546:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:549:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:551:0x0aae  */
    /* JADX WARN: Code duplicated, block: B:554:0x0ab8  */
    /* JADX WARN: Code duplicated, block: B:557:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:55:0x015e  */
    /* JADX WARN: Code duplicated, block: B:562:0x0adc  */
    /* JADX WARN: Code duplicated, block: B:563:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:566:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:569:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:572:0x0b3a  */
    /* JADX WARN: Code duplicated, block: B:575:0x0b41  */
    /* JADX WARN: Code duplicated, block: B:584:0x03a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:592:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x018f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x07d5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0174  */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x0196  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x0201  */
    /* JADX WARN: Code duplicated, block: B:89:0x0205  */
    /* JADX WARN: Code duplicated, block: B:91:0x0209  */
    /* JADX WARN: Code duplicated, block: B:94:0x0229  */
    /* JADX WARN: Code duplicated, block: B:96:0x024f  */
    /* JADX WARN: Code duplicated, block: B:99:0x025c  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        d.a aVar;
        d.a aVar2;
        int paddingLeft;
        int paddingTop;
        int iJ;
        int iD;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        e eVar;
        int i8;
        int i9;
        int i10;
        int size;
        int paddingRight;
        int i11;
        int i12;
        int iMin;
        int iMin2;
        boolean z3;
        boolean z4;
        int iMax;
        int iMax2;
        int i13;
        boolean z5;
        int i14;
        int i15;
        int i16;
        int i17;
        d dVar;
        View view;
        boolean z6;
        View view2;
        int i18;
        a aVar3;
        int i19;
        int i20;
        int baseline;
        int iJ2;
        int iD2;
        int i21;
        e eVar2;
        e eVar3;
        e eVar4;
        int i22;
        e eVar5;
        k kVar;
        k kVar2;
        int childCount;
        int i23;
        boolean z7;
        boolean zIsInEditMode;
        int childCount2;
        int i24;
        c cVar;
        int size2;
        int i25;
        int i26;
        View childAt;
        d dVarA;
        int i27;
        a aVar4;
        d dVar2;
        int i28;
        int i29;
        int i30;
        float f;
        float f2;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        float f3;
        int i37;
        int i38;
        d dVarA2;
        int i39;
        d dVar3;
        c.f.a.h.c.EnumC0019c enumC0019c;
        c.f.a.h.c.EnumC0019c enumC0019c2;
        d dVarA3;
        d dVar4;
        c.f.a.h.c.EnumC0019c enumC0019c3;
        c.f.a.h.c.EnumC0019c enumC0019c4;
        int i40;
        int i41;
        int i42;
        d dVarA4;
        int i43;
        int i44;
        d dVar5;
        c.f.a.h.c.EnumC0019c enumC0019c5;
        c.f.a.h.c.EnumC0019c enumC0019c6;
        int i45;
        int i46;
        d dVarA5;
        d dVar6;
        c.f.a.h.c.EnumC0019c enumC0019c7;
        c.f.a.h.c.EnumC0019c enumC0019c8;
        int i47;
        int i48;
        int i49;
        float f4;
        View view3;
        d dVarA6;
        d dVarA7;
        d dVarA8;
        d dVarA9;
        d dVarA10;
        int i50;
        int i51;
        String str;
        float f5;
        float f6;
        int iIndexOf;
        int i52;
        int i53;
        int iIndexOf2;
        String strSubstring;
        float fAbs;
        float f7;
        d dVarA11;
        int i54;
        int i55;
        int i56;
        g gVar;
        int i57;
        int i58;
        float f8;
        View childAt2;
        f fVar;
        View viewFindViewById;
        int i59;
        int childCount3;
        HashSet<Integer> hashSet;
        int i60;
        c.a aVar5;
        int i61;
        c.f.b.a aVar6;
        int[] iArr;
        String str2;
        int i62;
        View childAt3;
        int id;
        int i63;
        int i64;
        int i65;
        c.a aVar7;
        int i66;
        int i67;
        c.f.b.a aVar8;
        int[] iArr2;
        String str3;
        int i68;
        View childAt4;
        d dVarA12;
        int i69;
        String resourceName;
        int iIndexOf3;
        System.currentTimeMillis();
        int mode = View.MeasureSpec.getMode(i);
        int size3 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size4 = View.MeasureSpec.getSize(i2);
        int paddingLeft2 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        e eVar6 = this.f153e;
        eVar6.I = paddingLeft2;
        eVar6.J = paddingTop2;
        int i70 = this.h;
        int[] iArr3 = eVar6.q;
        iArr3[0] = i70;
        iArr3[1] = this.i;
        if (Build.VERSION.SDK_INT >= 17) {
            eVar6.l0 = getLayoutDirection() == 1;
        }
        int mode3 = View.MeasureSpec.getMode(i);
        int size5 = View.MeasureSpec.getSize(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        int size6 = View.MeasureSpec.getSize(i2);
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingRight2 = getPaddingRight() + getPaddingLeft();
        d.a aVar9 = d.a.FIXED;
        getLayoutParams();
        if (mode3 != Integer.MIN_VALUE) {
            if (mode3 == 0) {
                aVar = d.a.WRAP_CONTENT;
            } else if (mode3 != 1073741824) {
                aVar = aVar9;
            } else {
                size5 = Math.min(this.h, size5) - paddingRight2;
                aVar = aVar9;
            }
            size5 = 0;
        } else {
            aVar = d.a.WRAP_CONTENT;
        }
        if (mode4 != Integer.MIN_VALUE) {
            if (mode4 != 0) {
                if (mode4 == 1073741824) {
                    size6 = Math.min(this.i, size6) - paddingBottom;
                }
                e eVar7 = this.f153e;
                eVar7.R = 0;
                eVar7.S = 0;
                eVar7.a(aVar);
                this.f153e.f(size5);
                this.f153e.b(aVar2);
                this.f153e.e(size6);
                e eVar8 = this.f153e;
                paddingLeft = (this.f - getPaddingLeft()) - getPaddingRight();
                if (paddingLeft < 0) {
                    paddingLeft = 0;
                }
                eVar8.R = paddingLeft;
                e eVar9 = this.f153e;
                paddingTop = (this.g - getPaddingTop()) - getPaddingBottom();
                if (paddingTop < 0) {
                    paddingTop = 0;
                }
                eVar9.S = paddingTop;
                iJ = this.f153e.j();
                iD = this.f153e.d();
                if (this.j) {
                    this.j = false;
                    childCount = getChildCount();
                    i23 = 0;
                    while (true) {
                        if (i23 >= childCount) {
                            z7 = false;
                            break;
                        } else {
                            if (getChildAt(i23).isLayoutRequested()) {
                                z7 = true;
                                break;
                            }
                            i23++;
                        }
                    }
                    if (z7) {
                        this.f152d.clear();
                        zIsInEditMode = isInEditMode();
                        childCount2 = getChildCount();
                        if (zIsInEditMode) {
                            for (i69 = 0; i69 < childCount2; i69++) {
                                View childAt5 = getChildAt(i69);
                                try {
                                    resourceName = getResources().getResourceName(childAt5.getId());
                                    a(0, resourceName, Integer.valueOf(childAt5.getId()));
                                    iIndexOf3 = resourceName.indexOf(47);
                                    if (iIndexOf3 != -1) {
                                        resourceName = resourceName.substring(iIndexOf3 + 1);
                                    }
                                    a(childAt5.getId()).Z = resourceName;
                                } catch (Resources.NotFoundException unused) {
                                }
                            }
                        }
                        for (i24 = 0; i24 < childCount2; i24++) {
                            dVarA12 = a(getChildAt(i24));
                            if (dVarA12 != null) {
                                dVarA12.l();
                            }
                        }
                        if (this.m != -1) {
                            for (i68 = 0; i68 < childCount2; i68++) {
                                childAt4 = getChildAt(i68);
                                if (childAt4.getId() != this.m && (childAt4 instanceof c.f.b.d)) {
                                    this.l = ((c.f.b.d) childAt4).getConstraintSet();
                                }
                            }
                        }
                        cVar = this.l;
                        if (cVar != null) {
                            childCount3 = getChildCount();
                            hashSet = new HashSet(cVar.a.keySet());
                            i60 = 0;
                            while (i60 < childCount3) {
                                i62 = childCount3;
                                childAt3 = getChildAt(i60);
                                id = childAt3.getId();
                                i63 = paddingLeft2;
                                if (id == -1) {
                                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                                }
                                int i71 = paddingTop2;
                                if (cVar.a.containsKey(Integer.valueOf(id))) {
                                    hashSet.remove(Integer.valueOf(id));
                                    aVar7 = cVar.a.get(Integer.valueOf(id));
                                    if (childAt3 instanceof c.f.b.a) {
                                        i66 = 1;
                                        aVar7.t0 = 1;
                                    } else {
                                        i66 = 1;
                                    }
                                    i65 = size4;
                                    i67 = aVar7.t0;
                                    i64 = mode2;
                                    if (i67 != -1 && i67 == i66) {
                                        aVar8 = (c.f.b.a) childAt3;
                                        aVar8.setId(id);
                                        aVar8.setType(aVar7.s0);
                                        aVar8.setAllowsGoneWidget(aVar7.r0);
                                        iArr2 = aVar7.u0;
                                        if (iArr2 != null) {
                                            aVar8.setReferencedIds(iArr2);
                                        } else {
                                            str3 = aVar7.v0;
                                            if (str3 != null) {
                                                int[] iArrA = cVar.a(aVar8, str3);
                                                aVar7.u0 = iArrA;
                                                aVar8.setReferencedIds(iArrA);
                                            }
                                        }
                                    }
                                    a aVar10 = (a) childAt3.getLayoutParams();
                                    aVar7.a(aVar10);
                                    childAt3.setLayoutParams(aVar10);
                                    childAt3.setVisibility(aVar7.J);
                                    if (Build.VERSION.SDK_INT >= 17) {
                                        childAt3.setAlpha(aVar7.U);
                                        childAt3.setRotation(aVar7.X);
                                        childAt3.setRotationX(aVar7.Y);
                                        childAt3.setRotationY(aVar7.Z);
                                        childAt3.setScaleX(aVar7.a0);
                                        childAt3.setScaleY(aVar7.b0);
                                        if (!Float.isNaN(aVar7.c0)) {
                                            childAt3.setPivotX(aVar7.c0);
                                        }
                                        if (!Float.isNaN(aVar7.d0)) {
                                            childAt3.setPivotY(aVar7.d0);
                                        }
                                        childAt3.setTranslationX(aVar7.e0);
                                        childAt3.setTranslationY(aVar7.f0);
                                        if (Build.VERSION.SDK_INT >= 21) {
                                            childAt3.setTranslationZ(aVar7.g0);
                                            if (aVar7.V) {
                                                childAt3.setElevation(aVar7.W);
                                            }
                                        }
                                    }
                                } else {
                                    i64 = mode2;
                                    i65 = size4;
                                }
                                i60++;
                                childCount3 = i62;
                                paddingLeft2 = i63;
                                paddingTop2 = i71;
                                size4 = i65;
                                mode2 = i64;
                            }
                            i4 = mode2;
                            i5 = size4;
                            i6 = paddingLeft2;
                            i7 = paddingTop2;
                            for (Integer num : hashSet) {
                                aVar5 = cVar.a.get(num);
                                i61 = aVar5.t0;
                                if (i61 != -1 && i61 == 1) {
                                    aVar6 = new c.f.b.a(getContext());
                                    aVar6.setId(num.intValue());
                                    iArr = aVar5.u0;
                                    if (iArr != null) {
                                        aVar6.setReferencedIds(iArr);
                                    } else {
                                        str2 = aVar5.v0;
                                        if (str2 != null) {
                                            int[] iArrA2 = cVar.a(aVar6, str2);
                                            aVar5.u0 = iArrA2;
                                            aVar6.setReferencedIds(iArrA2);
                                        }
                                    }
                                    aVar6.setType(aVar5.s0);
                                    a aVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                                    aVar6.a();
                                    aVar5.a(aVarGenerateDefaultLayoutParams);
                                    addView(aVar6, aVarGenerateDefaultLayoutParams);
                                }
                                if (aVar5.a) {
                                    View eVar10 = new c.f.b.e(getContext());
                                    eVar10.setId(num.intValue());
                                    a aVarGenerateDefaultLayoutParams2 = generateDefaultLayoutParams();
                                    aVar5.a(aVarGenerateDefaultLayoutParams2);
                                    addView(eVar10, aVarGenerateDefaultLayoutParams2);
                                }
                            }
                        } else {
                            i4 = mode2;
                            i5 = size4;
                            i6 = paddingLeft2;
                            i7 = paddingTop2;
                        }
                        this.f153e.k0.clear();
                        size2 = this.f151c.size();
                        if (size2 > 0) {
                            for (i59 = 0; i59 < size2; i59++) {
                                this.f151c.get(i59).a(this);
                            }
                        }
                        for (i25 = 0; i25 < childCount2; i25++) {
                            childAt2 = getChildAt(i25);
                            if (childAt2 instanceof f) {
                                fVar = (f) childAt2;
                                if (fVar.f937b == -1 && !fVar.isInEditMode()) {
                                    fVar.setVisibility(fVar.f939d);
                                }
                                viewFindViewById = findViewById(fVar.f937b);
                                fVar.f938c = viewFindViewById;
                                if (viewFindViewById != null) {
                                    ((a) viewFindViewById.getLayoutParams()).Z = true;
                                    fVar.f938c.setVisibility(0);
                                    fVar.setVisibility(0);
                                }
                            }
                        }
                        i26 = 0;
                        while (i26 < childCount2) {
                            childAt = getChildAt(i26);
                            dVarA = a(childAt);
                            if (dVarA == null) {
                                i27 = size3;
                                childCount2 = childCount2;
                            } else {
                                aVar4 = (a) childAt.getLayoutParams();
                                aVar4.a();
                                if (aVar4.l0) {
                                    aVar4.l0 = false;
                                } else if (zIsInEditMode) {
                                    try {
                                        String resourceName2 = getResources().getResourceName(childAt.getId());
                                        a(0, resourceName2, Integer.valueOf(childAt.getId()));
                                        a(childAt.getId()).Z = resourceName2.substring(resourceName2.indexOf("id/") + 3);
                                    } catch (Resources.NotFoundException unused2) {
                                    }
                                }
                                dVarA.Y = childAt.getVisibility();
                                if (aVar4.Z) {
                                    dVarA.Y = 8;
                                }
                                dVarA.X = childAt;
                                e eVar11 = this.f153e;
                                eVar11.k0.add(dVarA);
                                dVar2 = dVarA.D;
                                if (dVar2 != null) {
                                    ((n) dVar2).k0.remove(dVarA);
                                    dVarA.D = null;
                                }
                                dVarA.D = eVar11;
                                if (aVar4.V || !aVar4.U) {
                                    this.f152d.add(dVarA);
                                }
                                if (aVar4.X) {
                                    gVar = (g) dVarA;
                                    i57 = aVar4.h0;
                                    i58 = aVar4.i0;
                                    f8 = aVar4.j0;
                                    if (Build.VERSION.SDK_INT < 17) {
                                        i57 = aVar4.a;
                                        i58 = aVar4.f154b;
                                        f8 = aVar4.f155c;
                                    }
                                    if (f8 != -1.0f) {
                                        if (f8 > -1.0f) {
                                            gVar.k0 = f8;
                                            gVar.l0 = -1;
                                            gVar.m0 = -1;
                                        }
                                    } else if (i57 != -1) {
                                        if (i57 > -1) {
                                            gVar.k0 = -1.0f;
                                            gVar.l0 = i57;
                                            gVar.m0 = -1;
                                        }
                                    } else if (i58 != -1 && i58 > -1) {
                                        gVar.k0 = -1.0f;
                                        gVar.l0 = -1;
                                        gVar.m0 = i58;
                                    }
                                } else if (aVar4.f156d == -1 || aVar4.f157e != -1 || aVar4.f != -1 || aVar4.g != -1 || aVar4.q != -1 || aVar4.p != -1 || aVar4.r != -1 || aVar4.s != -1 || aVar4.h != -1 || aVar4.i != -1 || aVar4.j != -1 || aVar4.k != -1 || aVar4.l != -1 || aVar4.P != -1 || aVar4.Q != -1 || aVar4.m != -1 || ((ViewGroup.MarginLayoutParams) aVar4).width == -1 || ((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                    i28 = aVar4.a0;
                                    i29 = aVar4.b0;
                                    int i72 = aVar4.c0;
                                    int i73 = aVar4.d0;
                                    int i74 = aVar4.e0;
                                    i30 = aVar4.f0;
                                    f = aVar4.g0;
                                    if (Build.VERSION.SDK_INT < 17) {
                                        i54 = aVar4.f156d;
                                        i36 = aVar4.f157e;
                                        i35 = aVar4.f;
                                        i34 = aVar4.g;
                                        int i75 = aVar4.t;
                                        int i76 = aVar4.v;
                                        float f9 = aVar4.z;
                                        if (i54 == -1 || i36 != -1) {
                                            i55 = i54;
                                        } else {
                                            i55 = i54;
                                            i56 = aVar4.q;
                                            if (i56 == -1) {
                                                int i77 = aVar4.p;
                                                if (i77 != -1) {
                                                    i36 = i77;
                                                }
                                            } else {
                                                if (i35 == -1 || i34 != -1) {
                                                    i32 = i56;
                                                } else {
                                                    i32 = i56;
                                                    int i78 = aVar4.r;
                                                    if (i78 != -1) {
                                                        i31 = i36;
                                                        i73 = i34;
                                                        i74 = i75;
                                                        i30 = i76;
                                                        i72 = i78;
                                                        f2 = f9;
                                                    } else {
                                                        int i79 = aVar4.s;
                                                        if (i79 != -1) {
                                                            i34 = i79;
                                                        }
                                                    }
                                                }
                                                i33 = i75;
                                                i30 = i76;
                                                f3 = f9;
                                                i37 = i32;
                                            }
                                            i38 = aVar4.m;
                                            i27 = size3;
                                            if (i38 != -1) {
                                                dVarA11 = a(i38);
                                                if (dVarA11 != null) {
                                                    float f10 = aVar4.o;
                                                    int i80 = aVar4.n;
                                                    c.f.a.h.c.EnumC0019c enumC0019c9 = c.f.a.h.c.EnumC0019c.CENTER;
                                                    dVarA.a(enumC0019c9, dVarA11, enumC0019c9, i80, 0);
                                                    dVarA.r = f10;
                                                }
                                            } else {
                                                if (i37 != -1) {
                                                    dVarA10 = a(i37);
                                                    if (dVarA10 != null) {
                                                        c.f.a.h.c.EnumC0019c enumC0019c10 = c.f.a.h.c.EnumC0019c.LEFT;
                                                        i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                                        dVar3 = dVarA10;
                                                        enumC0019c = enumC0019c10;
                                                        enumC0019c2 = enumC0019c;
                                                        dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                                    }
                                                } else if (i36 == -1 && (dVarA2 = a(i36)) != null) {
                                                    c.f.a.h.c.EnumC0019c enumC0019c11 = c.f.a.h.c.EnumC0019c.LEFT;
                                                    c.f.a.h.c.EnumC0019c enumC0019c12 = c.f.a.h.c.EnumC0019c.RIGHT;
                                                    i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                                    dVar3 = dVarA2;
                                                    enumC0019c = enumC0019c11;
                                                    enumC0019c2 = enumC0019c12;
                                                    dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                                }
                                                if (i35 != -1) {
                                                    dVarA9 = a(i35);
                                                    if (dVarA9 != null) {
                                                        dVar4 = dVarA9;
                                                        enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                                        enumC0019c4 = c.f.a.h.c.EnumC0019c.LEFT;
                                                        i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                                        dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                                    }
                                                } else if (i34 == -1 && (dVarA3 = a(i34)) != null) {
                                                    dVar4 = dVarA3;
                                                    enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                                    enumC0019c4 = enumC0019c3;
                                                    i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                                    dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                                }
                                                i41 = aVar4.h;
                                                if (i41 != -1) {
                                                    dVarA8 = a(i41);
                                                    if (dVarA8 != null) {
                                                        c.f.a.h.c.EnumC0019c enumC0019c13 = c.f.a.h.c.EnumC0019c.TOP;
                                                        i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                        i44 = aVar4.u;
                                                        dVar5 = dVarA8;
                                                        enumC0019c5 = enumC0019c13;
                                                        enumC0019c6 = enumC0019c5;
                                                        dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                                    }
                                                } else {
                                                    i42 = aVar4.i;
                                                    if (i42 == -1 && (dVarA4 = a(i42)) != null) {
                                                        c.f.a.h.c.EnumC0019c enumC0019c14 = c.f.a.h.c.EnumC0019c.TOP;
                                                        c.f.a.h.c.EnumC0019c enumC0019c15 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                                        i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                        i44 = aVar4.u;
                                                        dVar5 = dVarA4;
                                                        enumC0019c5 = enumC0019c14;
                                                        enumC0019c6 = enumC0019c15;
                                                        dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                                    }
                                                }
                                                i45 = aVar4.j;
                                                if (i45 != -1) {
                                                    dVarA7 = a(i45);
                                                    if (dVarA7 != null) {
                                                        dVar6 = dVarA7;
                                                        enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                                        enumC0019c8 = c.f.a.h.c.EnumC0019c.TOP;
                                                        i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                        i48 = aVar4.w;
                                                        dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                                    }
                                                } else {
                                                    i46 = aVar4.k;
                                                    if (i46 == -1 && (dVarA5 = a(i46)) != null) {
                                                        dVar6 = dVarA5;
                                                        enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                                        enumC0019c8 = enumC0019c7;
                                                        i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                        i48 = aVar4.w;
                                                        dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                                    }
                                                }
                                                i49 = aVar4.l;
                                                if (i49 != -1) {
                                                    view3 = this.f150b.get(i49);
                                                    dVarA6 = a(aVar4.l);
                                                    if (dVarA6 != null && view3 != null && (view3.getLayoutParams() instanceof a)) {
                                                        a aVar11 = (a) view3.getLayoutParams();
                                                        aVar4.W = true;
                                                        aVar11.W = true;
                                                        dVarA.a(c.f.a.h.c.EnumC0019c.BASELINE).a(dVarA6.a(c.f.a.h.c.EnumC0019c.BASELINE), 0, -1, c.f.a.h.c.b.STRONG, 0, true);
                                                        dVarA.a(c.f.a.h.c.EnumC0019c.TOP).c();
                                                        dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).c();
                                                    }
                                                }
                                                if (f3 >= 0.0f && f3 != 0.5f) {
                                                    dVarA.V = f3;
                                                }
                                                f4 = aVar4.A;
                                                if (f4 >= 0.0f && f4 != 0.5f) {
                                                    dVarA.W = f4;
                                                }
                                            }
                                            if (zIsInEditMode && (aVar4.P != -1 || aVar4.Q != -1)) {
                                                int i81 = aVar4.P;
                                                int i82 = aVar4.Q;
                                                dVarA.I = i81;
                                                dVarA.J = i82;
                                            }
                                            if (aVar4.U) {
                                                dVarA.a(d.a.FIXED);
                                                i50 = ((ViewGroup.MarginLayoutParams) aVar4).width;
                                            } else {
                                                if (((ViewGroup.MarginLayoutParams) aVar4).width == -1) {
                                                    dVarA.a(d.a.MATCH_PARENT);
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.LEFT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.RIGHT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                                } else {
                                                    dVarA.a(d.a.MATCH_CONSTRAINT);
                                                    i50 = 0;
                                                }
                                                if (aVar4.V) {
                                                    dVarA.b(d.a.FIXED);
                                                    i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                                } else {
                                                    if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                                        dVarA.b(d.a.MATCH_PARENT);
                                                        dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                        dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                    } else {
                                                        dVarA.b(d.a.MATCH_CONSTRAINT);
                                                        i51 = 0;
                                                    }
                                                    str = aVar4.B;
                                                    if (str != null) {
                                                        if (str.length() == 0) {
                                                            dVarA.G = 0.0f;
                                                        } else {
                                                            int length = str.length();
                                                            iIndexOf = str.indexOf(44);
                                                            if (iIndexOf > 0 || iIndexOf >= length - 1) {
                                                                i52 = 0;
                                                                i53 = -1;
                                                            } else {
                                                                String strSubstring2 = str.substring(0, iIndexOf);
                                                                i52 = iIndexOf + 1;
                                                                i53 = strSubstring2.equalsIgnoreCase("W") ? 0 : strSubstring2.equalsIgnoreCase("H") ? 1 : -1;
                                                            }
                                                            iIndexOf2 = str.indexOf(58);
                                                            if (iIndexOf2 >= 0 || iIndexOf2 >= length - 1) {
                                                                strSubstring = str.substring(i52);
                                                                if (strSubstring.length() > 0) {
                                                                    fAbs = Float.parseFloat(strSubstring);
                                                                    f7 = 0.0f;
                                                                } else {
                                                                    f7 = 0.0f;
                                                                    fAbs = 0.0f;
                                                                }
                                                            } else {
                                                                String strSubstring3 = str.substring(i52, iIndexOf2);
                                                                String strSubstring4 = str.substring(iIndexOf2 + 1);
                                                                if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                                                    try {
                                                                        float f11 = Float.parseFloat(strSubstring3);
                                                                        float f12 = Float.parseFloat(strSubstring4);
                                                                        if (f11 > 0.0f && f12 > 0.0f) {
                                                                            fAbs = i53 == 1 ? Math.abs(f12 / f11) : Math.abs(f11 / f12);
                                                                            f7 = 0.0f;
                                                                        }
                                                                    } catch (NumberFormatException unused3) {
                                                                    }
                                                                }
                                                                f7 = 0.0f;
                                                                fAbs = 0.0f;
                                                            }
                                                            if (fAbs > f7) {
                                                                dVarA.G = fAbs;
                                                                dVarA.H = i53;
                                                            }
                                                        }
                                                    }
                                                    float f13 = aVar4.D;
                                                    float[] fArr = dVarA.g0;
                                                    fArr[0] = f13;
                                                    fArr[1] = aVar4.E;
                                                    dVarA.e0 = aVar4.F;
                                                    dVarA.f0 = aVar4.G;
                                                    int i83 = aVar4.H;
                                                    int i84 = aVar4.J;
                                                    int i85 = aVar4.L;
                                                    f5 = aVar4.N;
                                                    dVarA.f904e = i83;
                                                    dVarA.h = i84;
                                                    dVarA.i = i85;
                                                    dVarA.j = f5;
                                                    if (f5 < 1.0f && i83 == 0) {
                                                        dVarA.f904e = 2;
                                                    }
                                                    int i86 = aVar4.I;
                                                    int i87 = aVar4.K;
                                                    int i88 = aVar4.M;
                                                    f6 = aVar4.O;
                                                    dVarA.f = i86;
                                                    dVarA.k = i87;
                                                    dVarA.l = i88;
                                                    dVarA.m = f6;
                                                    if (f6 >= 1.0f && i86 == 0) {
                                                        dVarA.f = 2;
                                                    }
                                                }
                                                dVarA.e(i51);
                                                str = aVar4.B;
                                                if (str != null) {
                                                    if (str.length() == 0) {
                                                        dVarA.G = 0.0f;
                                                    } else {
                                                        int length2 = str.length();
                                                        iIndexOf = str.indexOf(44);
                                                        if (iIndexOf > 0) {
                                                            i52 = 0;
                                                            i53 = -1;
                                                        } else {
                                                            i52 = 0;
                                                            i53 = -1;
                                                        }
                                                        iIndexOf2 = str.indexOf(58);
                                                        if (iIndexOf2 >= 0) {
                                                            strSubstring = str.substring(i52);
                                                            if (strSubstring.length() > 0) {
                                                                fAbs = Float.parseFloat(strSubstring);
                                                                f7 = 0.0f;
                                                            } else {
                                                                f7 = 0.0f;
                                                                fAbs = 0.0f;
                                                            }
                                                            if (fAbs > f7) {
                                                                dVarA.G = fAbs;
                                                                dVarA.H = i53;
                                                            }
                                                        } else {
                                                            strSubstring = str.substring(i52);
                                                            if (strSubstring.length() > 0) {
                                                                fAbs = Float.parseFloat(strSubstring);
                                                                f7 = 0.0f;
                                                            } else {
                                                                f7 = 0.0f;
                                                                fAbs = 0.0f;
                                                            }
                                                            if (fAbs > f7) {
                                                                dVarA.G = fAbs;
                                                                dVarA.H = i53;
                                                            }
                                                        }
                                                    }
                                                }
                                                float f14 = aVar4.D;
                                                float[] fArr2 = dVarA.g0;
                                                fArr2[0] = f14;
                                                fArr2[1] = aVar4.E;
                                                dVarA.e0 = aVar4.F;
                                                dVarA.f0 = aVar4.G;
                                                int i89 = aVar4.H;
                                                int i810 = aVar4.J;
                                                int i811 = aVar4.L;
                                                f5 = aVar4.N;
                                                dVarA.f904e = i89;
                                                dVarA.h = i810;
                                                dVarA.i = i811;
                                                dVarA.j = f5;
                                                if (f5 < 1.0f) {
                                                    dVarA.f904e = 2;
                                                }
                                                int i812 = aVar4.I;
                                                int i813 = aVar4.K;
                                                int i814 = aVar4.M;
                                                f6 = aVar4.O;
                                                dVarA.f = i812;
                                                dVarA.k = i813;
                                                dVarA.l = i814;
                                                dVarA.m = f6;
                                                if (f6 >= 1.0f) {
                                                }
                                            }
                                            dVarA.f(i50);
                                            if (aVar4.V) {
                                                if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                                    dVarA.b(d.a.MATCH_PARENT);
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                } else {
                                                    dVarA.b(d.a.MATCH_CONSTRAINT);
                                                    i51 = 0;
                                                }
                                                str = aVar4.B;
                                                if (str != null) {
                                                    if (str.length() == 0) {
                                                        dVarA.G = 0.0f;
                                                    } else {
                                                        int length3 = str.length();
                                                        iIndexOf = str.indexOf(44);
                                                        if (iIndexOf > 0) {
                                                            i52 = 0;
                                                            i53 = -1;
                                                        } else {
                                                            i52 = 0;
                                                            i53 = -1;
                                                        }
                                                        iIndexOf2 = str.indexOf(58);
                                                        if (iIndexOf2 >= 0) {
                                                            strSubstring = str.substring(i52);
                                                            if (strSubstring.length() > 0) {
                                                                fAbs = Float.parseFloat(strSubstring);
                                                                f7 = 0.0f;
                                                            } else {
                                                                f7 = 0.0f;
                                                                fAbs = 0.0f;
                                                            }
                                                            if (fAbs > f7) {
                                                                dVarA.G = fAbs;
                                                                dVarA.H = i53;
                                                            }
                                                        } else {
                                                            strSubstring = str.substring(i52);
                                                            if (strSubstring.length() > 0) {
                                                                fAbs = Float.parseFloat(strSubstring);
                                                                f7 = 0.0f;
                                                            } else {
                                                                f7 = 0.0f;
                                                                fAbs = 0.0f;
                                                            }
                                                            if (fAbs > f7) {
                                                                dVarA.G = fAbs;
                                                                dVarA.H = i53;
                                                            }
                                                        }
                                                    }
                                                }
                                                float f15 = aVar4.D;
                                                float[] fArr3 = dVarA.g0;
                                                fArr3[0] = f15;
                                                fArr3[1] = aVar4.E;
                                                dVarA.e0 = aVar4.F;
                                                dVarA.f0 = aVar4.G;
                                                int i815 = aVar4.H;
                                                int i816 = aVar4.J;
                                                int i817 = aVar4.L;
                                                f5 = aVar4.N;
                                                dVarA.f904e = i815;
                                                dVarA.h = i816;
                                                dVarA.i = i817;
                                                dVarA.j = f5;
                                                if (f5 < 1.0f) {
                                                    dVarA.f904e = 2;
                                                }
                                                int i818 = aVar4.I;
                                                int i819 = aVar4.K;
                                                int i8110 = aVar4.M;
                                                f6 = aVar4.O;
                                                dVarA.f = i818;
                                                dVarA.k = i819;
                                                dVarA.l = i8110;
                                                dVarA.m = f6;
                                                if (f6 >= 1.0f) {
                                                }
                                            } else {
                                                dVarA.b(d.a.FIXED);
                                                i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                            }
                                            dVarA.e(i51);
                                            str = aVar4.B;
                                            if (str != null) {
                                                if (str.length() == 0) {
                                                    dVarA.G = 0.0f;
                                                } else {
                                                    int length4 = str.length();
                                                    iIndexOf = str.indexOf(44);
                                                    if (iIndexOf > 0) {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    } else {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    }
                                                    iIndexOf2 = str.indexOf(58);
                                                    if (iIndexOf2 >= 0) {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    } else {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    }
                                                }
                                            }
                                            float f16 = aVar4.D;
                                            float[] fArr4 = dVarA.g0;
                                            fArr4[0] = f16;
                                            fArr4[1] = aVar4.E;
                                            dVarA.e0 = aVar4.F;
                                            dVarA.f0 = aVar4.G;
                                            int i8111 = aVar4.H;
                                            int i8112 = aVar4.J;
                                            int i8113 = aVar4.L;
                                            f5 = aVar4.N;
                                            dVarA.f904e = i8111;
                                            dVarA.h = i8112;
                                            dVarA.i = i8113;
                                            dVarA.j = f5;
                                            if (f5 < 1.0f) {
                                                dVarA.f904e = 2;
                                            }
                                            int i8114 = aVar4.I;
                                            int i8115 = aVar4.K;
                                            int i8116 = aVar4.M;
                                            f6 = aVar4.O;
                                            dVarA.f = i8114;
                                            dVarA.k = i8115;
                                            dVarA.l = i8116;
                                            dVarA.m = f6;
                                            if (f6 >= 1.0f) {
                                            }
                                        }
                                        i56 = i55;
                                        if (i35 == -1) {
                                            i32 = i56;
                                        } else {
                                            i32 = i56;
                                        }
                                        i33 = i75;
                                        i30 = i76;
                                        f3 = f9;
                                        i37 = i32;
                                        i38 = aVar4.m;
                                        i27 = size3;
                                        if (i38 != -1) {
                                            dVarA11 = a(i38);
                                            if (dVarA11 != null) {
                                                float f17 = aVar4.o;
                                                int i820 = aVar4.n;
                                                c.f.a.h.c.EnumC0019c enumC0019c16 = c.f.a.h.c.EnumC0019c.CENTER;
                                                dVarA.a(enumC0019c16, dVarA11, enumC0019c16, i820, 0);
                                                dVarA.r = f17;
                                            }
                                        } else {
                                            if (i37 != -1) {
                                                dVarA10 = a(i37);
                                                if (dVarA10 != null) {
                                                    c.f.a.h.c.EnumC0019c enumC0019c17 = c.f.a.h.c.EnumC0019c.LEFT;
                                                    i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                                    dVar3 = dVarA10;
                                                    enumC0019c = enumC0019c17;
                                                    enumC0019c2 = enumC0019c;
                                                    dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                                }
                                            } else if (i36 == -1) {
                                            }
                                            if (i35 != -1) {
                                                dVarA9 = a(i35);
                                                if (dVarA9 != null) {
                                                    dVar4 = dVarA9;
                                                    enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                                    enumC0019c4 = c.f.a.h.c.EnumC0019c.LEFT;
                                                    i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                                    dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                                }
                                            } else if (i34 == -1) {
                                            }
                                            i41 = aVar4.h;
                                            if (i41 != -1) {
                                                dVarA8 = a(i41);
                                                if (dVarA8 != null) {
                                                    c.f.a.h.c.EnumC0019c enumC0019c18 = c.f.a.h.c.EnumC0019c.TOP;
                                                    i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                    i44 = aVar4.u;
                                                    dVar5 = dVarA8;
                                                    enumC0019c5 = enumC0019c18;
                                                    enumC0019c6 = enumC0019c5;
                                                    dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                                }
                                            } else {
                                                i42 = aVar4.i;
                                                if (i42 == -1) {
                                                }
                                            }
                                            i45 = aVar4.j;
                                            if (i45 != -1) {
                                                dVarA7 = a(i45);
                                                if (dVarA7 != null) {
                                                    dVar6 = dVarA7;
                                                    enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                                    enumC0019c8 = c.f.a.h.c.EnumC0019c.TOP;
                                                    i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                    i48 = aVar4.w;
                                                    dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                                }
                                            } else {
                                                i46 = aVar4.k;
                                                if (i46 == -1) {
                                                }
                                            }
                                            i49 = aVar4.l;
                                            if (i49 != -1) {
                                                view3 = this.f150b.get(i49);
                                                dVarA6 = a(aVar4.l);
                                                if (dVarA6 != null) {
                                                    a aVar12 = (a) view3.getLayoutParams();
                                                    aVar4.W = true;
                                                    aVar12.W = true;
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.BASELINE).a(dVarA6.a(c.f.a.h.c.EnumC0019c.BASELINE), 0, -1, c.f.a.h.c.b.STRONG, 0, true);
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.TOP).c();
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).c();
                                                }
                                            }
                                            if (f3 >= 0.0f) {
                                                dVarA.V = f3;
                                            }
                                            f4 = aVar4.A;
                                            if (f4 >= 0.0f) {
                                                dVarA.W = f4;
                                            }
                                        }
                                        if (zIsInEditMode) {
                                            int i821 = aVar4.P;
                                            int i822 = aVar4.Q;
                                            dVarA.I = i821;
                                            dVarA.J = i822;
                                        }
                                        if (aVar4.U) {
                                            if (((ViewGroup.MarginLayoutParams) aVar4).width == -1) {
                                                dVarA.a(d.a.MATCH_PARENT);
                                                dVarA.a(c.f.a.h.c.EnumC0019c.LEFT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                                dVarA.a(c.f.a.h.c.EnumC0019c.RIGHT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                            } else {
                                                dVarA.a(d.a.MATCH_CONSTRAINT);
                                                i50 = 0;
                                            }
                                            if (aVar4.V) {
                                                if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                                    dVarA.b(d.a.MATCH_PARENT);
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                    dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                } else {
                                                    dVarA.b(d.a.MATCH_CONSTRAINT);
                                                    i51 = 0;
                                                }
                                                str = aVar4.B;
                                                if (str != null) {
                                                    if (str.length() == 0) {
                                                        dVarA.G = 0.0f;
                                                    } else {
                                                        int length5 = str.length();
                                                        iIndexOf = str.indexOf(44);
                                                        if (iIndexOf > 0) {
                                                            i52 = 0;
                                                            i53 = -1;
                                                        } else {
                                                            i52 = 0;
                                                            i53 = -1;
                                                        }
                                                        iIndexOf2 = str.indexOf(58);
                                                        if (iIndexOf2 >= 0) {
                                                            strSubstring = str.substring(i52);
                                                            if (strSubstring.length() > 0) {
                                                                fAbs = Float.parseFloat(strSubstring);
                                                                f7 = 0.0f;
                                                            } else {
                                                                f7 = 0.0f;
                                                                fAbs = 0.0f;
                                                            }
                                                            if (fAbs > f7) {
                                                                dVarA.G = fAbs;
                                                                dVarA.H = i53;
                                                            }
                                                        } else {
                                                            strSubstring = str.substring(i52);
                                                            if (strSubstring.length() > 0) {
                                                                fAbs = Float.parseFloat(strSubstring);
                                                                f7 = 0.0f;
                                                            } else {
                                                                f7 = 0.0f;
                                                                fAbs = 0.0f;
                                                            }
                                                            if (fAbs > f7) {
                                                                dVarA.G = fAbs;
                                                                dVarA.H = i53;
                                                            }
                                                        }
                                                    }
                                                }
                                                float f18 = aVar4.D;
                                                float[] fArr5 = dVarA.g0;
                                                fArr5[0] = f18;
                                                fArr5[1] = aVar4.E;
                                                dVarA.e0 = aVar4.F;
                                                dVarA.f0 = aVar4.G;
                                                int i8117 = aVar4.H;
                                                int i8118 = aVar4.J;
                                                int i8119 = aVar4.L;
                                                f5 = aVar4.N;
                                                dVarA.f904e = i8117;
                                                dVarA.h = i8118;
                                                dVarA.i = i8119;
                                                dVarA.j = f5;
                                                if (f5 < 1.0f) {
                                                    dVarA.f904e = 2;
                                                }
                                                int i81110 = aVar4.I;
                                                int i81111 = aVar4.K;
                                                int i81112 = aVar4.M;
                                                f6 = aVar4.O;
                                                dVarA.f = i81110;
                                                dVarA.k = i81111;
                                                dVarA.l = i81112;
                                                dVarA.m = f6;
                                                if (f6 >= 1.0f) {
                                                }
                                            } else {
                                                dVarA.b(d.a.FIXED);
                                                i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                            }
                                            dVarA.e(i51);
                                            str = aVar4.B;
                                            if (str != null) {
                                                if (str.length() == 0) {
                                                    dVarA.G = 0.0f;
                                                } else {
                                                    int length6 = str.length();
                                                    iIndexOf = str.indexOf(44);
                                                    if (iIndexOf > 0) {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    } else {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    }
                                                    iIndexOf2 = str.indexOf(58);
                                                    if (iIndexOf2 >= 0) {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    } else {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    }
                                                }
                                            }
                                            float f19 = aVar4.D;
                                            float[] fArr6 = dVarA.g0;
                                            fArr6[0] = f19;
                                            fArr6[1] = aVar4.E;
                                            dVarA.e0 = aVar4.F;
                                            dVarA.f0 = aVar4.G;
                                            int i81113 = aVar4.H;
                                            int i81114 = aVar4.J;
                                            int i81115 = aVar4.L;
                                            f5 = aVar4.N;
                                            dVarA.f904e = i81113;
                                            dVarA.h = i81114;
                                            dVarA.i = i81115;
                                            dVarA.j = f5;
                                            if (f5 < 1.0f) {
                                                dVarA.f904e = 2;
                                            }
                                            int i81116 = aVar4.I;
                                            int i81117 = aVar4.K;
                                            int i81118 = aVar4.M;
                                            f6 = aVar4.O;
                                            dVarA.f = i81116;
                                            dVarA.k = i81117;
                                            dVarA.l = i81118;
                                            dVarA.m = f6;
                                            if (f6 >= 1.0f) {
                                            }
                                        } else {
                                            dVarA.a(d.a.FIXED);
                                            i50 = ((ViewGroup.MarginLayoutParams) aVar4).width;
                                        }
                                        dVarA.f(i50);
                                        if (aVar4.V) {
                                            if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                                dVarA.b(d.a.MATCH_PARENT);
                                                dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                            } else {
                                                dVarA.b(d.a.MATCH_CONSTRAINT);
                                                i51 = 0;
                                            }
                                            str = aVar4.B;
                                            if (str != null) {
                                                if (str.length() == 0) {
                                                    dVarA.G = 0.0f;
                                                } else {
                                                    int length7 = str.length();
                                                    iIndexOf = str.indexOf(44);
                                                    if (iIndexOf > 0) {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    } else {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    }
                                                    iIndexOf2 = str.indexOf(58);
                                                    if (iIndexOf2 >= 0) {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    } else {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    }
                                                }
                                            }
                                            float f110 = aVar4.D;
                                            float[] fArr7 = dVarA.g0;
                                            fArr7[0] = f110;
                                            fArr7[1] = aVar4.E;
                                            dVarA.e0 = aVar4.F;
                                            dVarA.f0 = aVar4.G;
                                            int i81119 = aVar4.H;
                                            int i811110 = aVar4.J;
                                            int i811111 = aVar4.L;
                                            f5 = aVar4.N;
                                            dVarA.f904e = i81119;
                                            dVarA.h = i811110;
                                            dVarA.i = i811111;
                                            dVarA.j = f5;
                                            if (f5 < 1.0f) {
                                                dVarA.f904e = 2;
                                            }
                                            int i811112 = aVar4.I;
                                            int i811113 = aVar4.K;
                                            int i811114 = aVar4.M;
                                            f6 = aVar4.O;
                                            dVarA.f = i811112;
                                            dVarA.k = i811113;
                                            dVarA.l = i811114;
                                            dVarA.m = f6;
                                            if (f6 >= 1.0f) {
                                            }
                                        } else {
                                            dVarA.b(d.a.FIXED);
                                            i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                        }
                                        dVarA.e(i51);
                                        str = aVar4.B;
                                        if (str != null) {
                                            if (str.length() == 0) {
                                                dVarA.G = 0.0f;
                                            } else {
                                                int length8 = str.length();
                                                iIndexOf = str.indexOf(44);
                                                if (iIndexOf > 0) {
                                                    i52 = 0;
                                                    i53 = -1;
                                                } else {
                                                    i52 = 0;
                                                    i53 = -1;
                                                }
                                                iIndexOf2 = str.indexOf(58);
                                                if (iIndexOf2 >= 0) {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                } else {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                }
                                            }
                                        }
                                        float f111 = aVar4.D;
                                        float[] fArr8 = dVarA.g0;
                                        fArr8[0] = f111;
                                        fArr8[1] = aVar4.E;
                                        dVarA.e0 = aVar4.F;
                                        dVarA.f0 = aVar4.G;
                                        int i811115 = aVar4.H;
                                        int i811116 = aVar4.J;
                                        int i811117 = aVar4.L;
                                        f5 = aVar4.N;
                                        dVarA.f904e = i811115;
                                        dVarA.h = i811116;
                                        dVarA.i = i811117;
                                        dVarA.j = f5;
                                        if (f5 < 1.0f) {
                                            dVarA.f904e = 2;
                                        }
                                        int i811118 = aVar4.I;
                                        int i811119 = aVar4.K;
                                        int i8111110 = aVar4.M;
                                        f6 = aVar4.O;
                                        dVarA.f = i811118;
                                        dVarA.k = i811119;
                                        dVarA.l = i8111110;
                                        dVarA.m = f6;
                                        if (f6 >= 1.0f) {
                                        }
                                    } else {
                                        f2 = f;
                                        i31 = i29;
                                        i32 = i28;
                                    }
                                    i33 = i74;
                                    i34 = i73;
                                    i35 = i72;
                                    i36 = i31;
                                    f3 = f2;
                                    i37 = i32;
                                    i38 = aVar4.m;
                                    i27 = size3;
                                    if (i38 != -1) {
                                        dVarA11 = a(i38);
                                        if (dVarA11 != null) {
                                            float f112 = aVar4.o;
                                            int i823 = aVar4.n;
                                            c.f.a.h.c.EnumC0019c enumC0019c19 = c.f.a.h.c.EnumC0019c.CENTER;
                                            dVarA.a(enumC0019c19, dVarA11, enumC0019c19, i823, 0);
                                            dVarA.r = f112;
                                        }
                                    } else {
                                        if (i37 != -1) {
                                            dVarA10 = a(i37);
                                            if (dVarA10 != null) {
                                                c.f.a.h.c.EnumC0019c enumC0019c110 = c.f.a.h.c.EnumC0019c.LEFT;
                                                i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                                dVar3 = dVarA10;
                                                enumC0019c = enumC0019c110;
                                                enumC0019c2 = enumC0019c;
                                                dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                            }
                                        } else if (i36 == -1) {
                                        }
                                        if (i35 != -1) {
                                            dVarA9 = a(i35);
                                            if (dVarA9 != null) {
                                                dVar4 = dVarA9;
                                                enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                                enumC0019c4 = c.f.a.h.c.EnumC0019c.LEFT;
                                                i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                                dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                            }
                                        } else if (i34 == -1) {
                                        }
                                        i41 = aVar4.h;
                                        if (i41 != -1) {
                                            dVarA8 = a(i41);
                                            if (dVarA8 != null) {
                                                c.f.a.h.c.EnumC0019c enumC0019c111 = c.f.a.h.c.EnumC0019c.TOP;
                                                i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                i44 = aVar4.u;
                                                dVar5 = dVarA8;
                                                enumC0019c5 = enumC0019c111;
                                                enumC0019c6 = enumC0019c5;
                                                dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                            }
                                        } else {
                                            i42 = aVar4.i;
                                            if (i42 == -1) {
                                            }
                                        }
                                        i45 = aVar4.j;
                                        if (i45 != -1) {
                                            dVarA7 = a(i45);
                                            if (dVarA7 != null) {
                                                dVar6 = dVarA7;
                                                enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                                enumC0019c8 = c.f.a.h.c.EnumC0019c.TOP;
                                                i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                i48 = aVar4.w;
                                                dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                            }
                                        } else {
                                            i46 = aVar4.k;
                                            if (i46 == -1) {
                                            }
                                        }
                                        i49 = aVar4.l;
                                        if (i49 != -1) {
                                            view3 = this.f150b.get(i49);
                                            dVarA6 = a(aVar4.l);
                                            if (dVarA6 != null) {
                                                a aVar13 = (a) view3.getLayoutParams();
                                                aVar4.W = true;
                                                aVar13.W = true;
                                                dVarA.a(c.f.a.h.c.EnumC0019c.BASELINE).a(dVarA6.a(c.f.a.h.c.EnumC0019c.BASELINE), 0, -1, c.f.a.h.c.b.STRONG, 0, true);
                                                dVarA.a(c.f.a.h.c.EnumC0019c.TOP).c();
                                                dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).c();
                                            }
                                        }
                                        if (f3 >= 0.0f) {
                                            dVarA.V = f3;
                                        }
                                        f4 = aVar4.A;
                                        if (f4 >= 0.0f) {
                                            dVarA.W = f4;
                                        }
                                    }
                                    if (zIsInEditMode) {
                                        int i824 = aVar4.P;
                                        int i825 = aVar4.Q;
                                        dVarA.I = i824;
                                        dVarA.J = i825;
                                    }
                                    if (aVar4.U) {
                                        if (((ViewGroup.MarginLayoutParams) aVar4).width == -1) {
                                            dVarA.a(d.a.MATCH_PARENT);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.LEFT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.RIGHT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                        } else {
                                            dVarA.a(d.a.MATCH_CONSTRAINT);
                                            i50 = 0;
                                        }
                                        if (aVar4.V) {
                                            if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                                dVarA.b(d.a.MATCH_PARENT);
                                                dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                            } else {
                                                dVarA.b(d.a.MATCH_CONSTRAINT);
                                                i51 = 0;
                                            }
                                            str = aVar4.B;
                                            if (str != null) {
                                                if (str.length() == 0) {
                                                    dVarA.G = 0.0f;
                                                } else {
                                                    int length9 = str.length();
                                                    iIndexOf = str.indexOf(44);
                                                    if (iIndexOf > 0) {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    } else {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    }
                                                    iIndexOf2 = str.indexOf(58);
                                                    if (iIndexOf2 >= 0) {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    } else {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    }
                                                }
                                            }
                                            float f113 = aVar4.D;
                                            float[] fArr9 = dVarA.g0;
                                            fArr9[0] = f113;
                                            fArr9[1] = aVar4.E;
                                            dVarA.e0 = aVar4.F;
                                            dVarA.f0 = aVar4.G;
                                            int i8111111 = aVar4.H;
                                            int i8111112 = aVar4.J;
                                            int i8111113 = aVar4.L;
                                            f5 = aVar4.N;
                                            dVarA.f904e = i8111111;
                                            dVarA.h = i8111112;
                                            dVarA.i = i8111113;
                                            dVarA.j = f5;
                                            if (f5 < 1.0f) {
                                                dVarA.f904e = 2;
                                            }
                                            int i8111114 = aVar4.I;
                                            int i8111115 = aVar4.K;
                                            int i8111116 = aVar4.M;
                                            f6 = aVar4.O;
                                            dVarA.f = i8111114;
                                            dVarA.k = i8111115;
                                            dVarA.l = i8111116;
                                            dVarA.m = f6;
                                            if (f6 >= 1.0f) {
                                            }
                                        } else {
                                            dVarA.b(d.a.FIXED);
                                            i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                        }
                                        dVarA.e(i51);
                                        str = aVar4.B;
                                        if (str != null) {
                                            if (str.length() == 0) {
                                                dVarA.G = 0.0f;
                                            } else {
                                                int length10 = str.length();
                                                iIndexOf = str.indexOf(44);
                                                if (iIndexOf > 0) {
                                                    i52 = 0;
                                                    i53 = -1;
                                                } else {
                                                    i52 = 0;
                                                    i53 = -1;
                                                }
                                                iIndexOf2 = str.indexOf(58);
                                                if (iIndexOf2 >= 0) {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                } else {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                }
                                            }
                                        }
                                        float f114 = aVar4.D;
                                        float[] fArr10 = dVarA.g0;
                                        fArr10[0] = f114;
                                        fArr10[1] = aVar4.E;
                                        dVarA.e0 = aVar4.F;
                                        dVarA.f0 = aVar4.G;
                                        int i8111117 = aVar4.H;
                                        int i8111118 = aVar4.J;
                                        int i8111119 = aVar4.L;
                                        f5 = aVar4.N;
                                        dVarA.f904e = i8111117;
                                        dVarA.h = i8111118;
                                        dVarA.i = i8111119;
                                        dVarA.j = f5;
                                        if (f5 < 1.0f) {
                                            dVarA.f904e = 2;
                                        }
                                        int i81111110 = aVar4.I;
                                        int i81111111 = aVar4.K;
                                        int i81111112 = aVar4.M;
                                        f6 = aVar4.O;
                                        dVarA.f = i81111110;
                                        dVarA.k = i81111111;
                                        dVarA.l = i81111112;
                                        dVarA.m = f6;
                                        if (f6 >= 1.0f) {
                                        }
                                    } else {
                                        dVarA.a(d.a.FIXED);
                                        i50 = ((ViewGroup.MarginLayoutParams) aVar4).width;
                                    }
                                    dVarA.f(i50);
                                    if (aVar4.V) {
                                        if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                            dVarA.b(d.a.MATCH_PARENT);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                        } else {
                                            dVarA.b(d.a.MATCH_CONSTRAINT);
                                            i51 = 0;
                                        }
                                        str = aVar4.B;
                                        if (str != null) {
                                            if (str.length() == 0) {
                                                dVarA.G = 0.0f;
                                            } else {
                                                int length11 = str.length();
                                                iIndexOf = str.indexOf(44);
                                                if (iIndexOf > 0) {
                                                    i52 = 0;
                                                    i53 = -1;
                                                } else {
                                                    i52 = 0;
                                                    i53 = -1;
                                                }
                                                iIndexOf2 = str.indexOf(58);
                                                if (iIndexOf2 >= 0) {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                } else {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                }
                                            }
                                        }
                                        float f115 = aVar4.D;
                                        float[] fArr11 = dVarA.g0;
                                        fArr11[0] = f115;
                                        fArr11[1] = aVar4.E;
                                        dVarA.e0 = aVar4.F;
                                        dVarA.f0 = aVar4.G;
                                        int i81111113 = aVar4.H;
                                        int i81111114 = aVar4.J;
                                        int i81111115 = aVar4.L;
                                        f5 = aVar4.N;
                                        dVarA.f904e = i81111113;
                                        dVarA.h = i81111114;
                                        dVarA.i = i81111115;
                                        dVarA.j = f5;
                                        if (f5 < 1.0f) {
                                            dVarA.f904e = 2;
                                        }
                                        int i81111116 = aVar4.I;
                                        int i81111117 = aVar4.K;
                                        int i81111118 = aVar4.M;
                                        f6 = aVar4.O;
                                        dVarA.f = i81111116;
                                        dVarA.k = i81111117;
                                        dVarA.l = i81111118;
                                        dVarA.m = f6;
                                        if (f6 >= 1.0f) {
                                        }
                                    } else {
                                        dVarA.b(d.a.FIXED);
                                        i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                    }
                                    dVarA.e(i51);
                                    str = aVar4.B;
                                    if (str != null) {
                                        if (str.length() == 0) {
                                            dVarA.G = 0.0f;
                                        } else {
                                            int length12 = str.length();
                                            iIndexOf = str.indexOf(44);
                                            if (iIndexOf > 0) {
                                                i52 = 0;
                                                i53 = -1;
                                            } else {
                                                i52 = 0;
                                                i53 = -1;
                                            }
                                            iIndexOf2 = str.indexOf(58);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            } else {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            }
                                        }
                                    }
                                    float f116 = aVar4.D;
                                    float[] fArr12 = dVarA.g0;
                                    fArr12[0] = f116;
                                    fArr12[1] = aVar4.E;
                                    dVarA.e0 = aVar4.F;
                                    dVarA.f0 = aVar4.G;
                                    int i81111119 = aVar4.H;
                                    int i811111110 = aVar4.J;
                                    int i811111111 = aVar4.L;
                                    f5 = aVar4.N;
                                    dVarA.f904e = i81111119;
                                    dVarA.h = i811111110;
                                    dVarA.i = i811111111;
                                    dVarA.j = f5;
                                    if (f5 < 1.0f) {
                                        dVarA.f904e = 2;
                                    }
                                    int i811111112 = aVar4.I;
                                    int i811111113 = aVar4.K;
                                    int i811111114 = aVar4.M;
                                    f6 = aVar4.O;
                                    dVarA.f = i811111112;
                                    dVarA.k = i811111113;
                                    dVarA.l = i811111114;
                                    dVarA.m = f6;
                                    if (f6 >= 1.0f) {
                                    }
                                }
                                i27 = size3;
                                childCount2 = childCount2;
                            }
                            i26++;
                            childCount2 = childCount2;
                            size3 = i27;
                        }
                        i3 = size3;
                    } else {
                        i3 = size3;
                        i4 = mode2;
                        i5 = size4;
                        i6 = paddingLeft2;
                        i7 = paddingTop2;
                    }
                    z = true;
                } else {
                    i3 = size3;
                    i4 = mode2;
                    i5 = size4;
                    i6 = paddingLeft2;
                    i7 = paddingTop2;
                    z = false;
                }
                if ((this.k & 8) == 8) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    e eVar12 = this.f153e;
                    eVar12.q();
                    eVar12.a(eVar12.C0);
                    eVar5 = this.f153e;
                    if (eVar5.C[0] != d.a.WRAP_CONTENT && (kVar2 = eVar5.f902c) != null) {
                        kVar2.a(iJ);
                    }
                    if (eVar5.C[1] != d.a.WRAP_CONTENT && (kVar = eVar5.f903d) != null) {
                        kVar.a(iD);
                    }
                    b(i, i2);
                } else {
                    a(i, i2);
                }
                a();
                if (getChildCount() > 0 && z) {
                    b.a.a.a.a.a(this.f153e);
                }
                eVar = this.f153e;
                if (eVar.x0) {
                    if (eVar.y0 || mode != Integer.MIN_VALUE) {
                        i10 = i3;
                    } else {
                        int i90 = eVar.A0;
                        i10 = i3;
                        if (i90 < i10) {
                            eVar.f(i90);
                        }
                        this.f153e.a(d.a.FIXED);
                    }
                    eVar4 = this.f153e;
                    if (eVar4.z0) {
                        i9 = i4;
                        if (i9 == Integer.MIN_VALUE) {
                            i22 = eVar4.B0;
                            i8 = i5;
                            if (i22 < i8) {
                                eVar4.e(i22);
                            }
                            this.f153e.b(d.a.FIXED);
                        } else {
                            i8 = i5;
                        }
                    } else {
                        i8 = i5;
                        i9 = i4;
                    }
                } else {
                    i8 = i5;
                    i9 = i4;
                    i10 = i3;
                }
                if ((this.k & 32) == 32) {
                    iJ2 = this.f153e.j();
                    iD2 = this.f153e.d();
                    if (this.o != iJ2) {
                        i21 = 1073741824;
                        if (mode == 1073741824) {
                            b.a.a.a.a.a(this.f153e.w0, 0, iJ2);
                        }
                    } else {
                        i21 = 1073741824;
                    }
                    if (this.p != iD2 && i9 == i21) {
                        b.a.a.a.a.a(this.f153e.w0, 1, iD2);
                    }
                    eVar2 = this.f153e;
                    if (!eVar2.y0 && eVar2.A0 > i10) {
                        b.a.a.a.a.a(eVar2.w0, 0, i10);
                    }
                    eVar3 = this.f153e;
                    if (!eVar3.z0 && eVar3.B0 > i8) {
                        b.a.a.a.a.a(eVar3.w0, 1, i8);
                    }
                    if (getChildCount() > 0) {
                        this.f153e.p();
                    }
                    size = this.f152d.size();
                    int paddingBottom2 = getPaddingBottom() + i7;
                    paddingRight = getPaddingRight() + i6;
                    if (size > 0) {
                        if (this.f153e.e() == d.a.WRAP_CONTENT) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (this.f153e.i() == d.a.WRAP_CONTENT) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        iMax = Math.max(this.f153e.j(), this.f);
                        iMax2 = Math.max(this.f153e.d(), this.g);
                        i13 = 0;
                        z5 = false;
                        int iCombineMeasuredStates = 0;
                        while (i13 < size) {
                            d dVar7 = this.f152d.get(i13);
                            view2 = (View) dVar7.X;
                            if (view2 == null) {
                                i18 = size;
                                i20 = iJ;
                                i19 = iD;
                            } else {
                                i18 = size;
                                aVar3 = (a) view2.getLayoutParams();
                                i19 = iD;
                                if (!aVar3.Y || aVar3.X) {
                                    i20 = iJ;
                                } else {
                                    i20 = iJ;
                                    if (view2.getVisibility() != 8 && (!z2 || !dVar7.g().c() || !dVar7.f().c())) {
                                        int i91 = ((ViewGroup.MarginLayoutParams) aVar3).width;
                                        int childMeasureSpec = (i91 == -2 && aVar3.U) ? ViewGroup.getChildMeasureSpec(i, paddingRight, i91) : View.MeasureSpec.makeMeasureSpec(dVar7.j(), 1073741824);
                                        int i92 = ((ViewGroup.MarginLayoutParams) aVar3).height;
                                        paddingRight = paddingRight;
                                        view2.measure(childMeasureSpec, (i92 == -2 && aVar3.V) ? ViewGroup.getChildMeasureSpec(i2, paddingBottom2, i92) : View.MeasureSpec.makeMeasureSpec(dVar7.d(), 1073741824));
                                        int measuredWidth = view2.getMeasuredWidth();
                                        int measuredHeight = view2.getMeasuredHeight();
                                        if (measuredWidth != dVar7.j()) {
                                            dVar7.f(measuredWidth);
                                            if (z2) {
                                                dVar7.g().a(measuredWidth);
                                            }
                                            if (z3 && dVar7.I + dVar7.E > iMax) {
                                                iMax = Math.max(iMax, dVar7.a(c.f.a.h.c.EnumC0019c.RIGHT).a() + dVar7.h());
                                            }
                                            z5 = true;
                                        }
                                        if (measuredHeight != dVar7.d()) {
                                            dVar7.e(measuredHeight);
                                            if (z2) {
                                                dVar7.f().a(measuredHeight);
                                            }
                                            if (z4 && dVar7.c() > iMax2) {
                                                iMax2 = Math.max(iMax2, dVar7.a(c.f.a.h.c.EnumC0019c.BOTTOM).a() + dVar7.c());
                                            }
                                            z5 = true;
                                        }
                                        if (aVar3.W && (baseline = view2.getBaseline()) != -1 && baseline != dVar7.Q) {
                                            dVar7.Q = baseline;
                                            z5 = true;
                                        }
                                        iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
                                    }
                                    i13++;
                                    iD = i19;
                                    size = i18;
                                    iJ = i20;
                                    paddingRight = paddingRight;
                                }
                            }
                            i13++;
                            iD = i19;
                            size = i18;
                            iJ = i20;
                            paddingRight = paddingRight;
                        }
                        i14 = size;
                        i11 = paddingRight;
                        i15 = iJ;
                        i16 = iD;
                        if (z5) {
                            this.f153e.f(i15);
                            this.f153e.e(i16);
                            if (z2) {
                                this.f153e.s();
                            }
                            this.f153e.p();
                            if (this.f153e.j() < iMax) {
                                this.f153e.f(iMax);
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (this.f153e.d() < iMax2) {
                                this.f153e.e(iMax2);
                                z6 = true;
                            }
                            if (z6) {
                                this.f153e.p();
                            }
                        }
                        for (i17 = 0; i17 < i14; i17++) {
                            dVar = this.f152d.get(i17);
                            view = (View) dVar.X;
                            if (view != null && (view.getMeasuredWidth() != dVar.j() || view.getMeasuredHeight() != dVar.d())) {
                                if (dVar.Y != 8) {
                                    view.measure(View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824), View.MeasureSpec.makeMeasureSpec(dVar.d(), 1073741824));
                                }
                            }
                        }
                        i12 = iCombineMeasuredStates;
                    } else {
                        i11 = paddingRight;
                        i12 = 0;
                    }
                    int iJ3 = this.f153e.j() + i11;
                    int iD3 = this.f153e.d() + paddingBottom2;
                    int iResolveSizeAndState = ViewGroup.resolveSizeAndState(iJ3, i, i12);
                    int iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(iD3, i2, i12 << 16) & 16777215;
                    iMin = Math.min(this.h, iResolveSizeAndState & 16777215);
                    iMin2 = Math.min(this.i, iResolveSizeAndState2);
                    if (this.f153e.E0) {
                        iMin |= 16777216;
                    }
                    if (this.f153e.F0) {
                        iMin2 |= 16777216;
                    }
                    setMeasuredDimension(iMin, iMin2);
                    this.o = iMin;
                    this.p = iMin2;
                }
                if (getChildCount() > 0) {
                    this.f153e.p();
                }
                size = this.f152d.size();
                int paddingBottom3 = getPaddingBottom() + i7;
                paddingRight = getPaddingRight() + i6;
                if (size > 0) {
                    if (this.f153e.e() == d.a.WRAP_CONTENT) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.f153e.i() == d.a.WRAP_CONTENT) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    iMax = Math.max(this.f153e.j(), this.f);
                    iMax2 = Math.max(this.f153e.d(), this.g);
                    i13 = 0;
                    z5 = false;
                    int iCombineMeasuredStates2 = 0;
                    while (i13 < size) {
                        d dVar8 = this.f152d.get(i13);
                        view2 = (View) dVar8.X;
                        if (view2 == null) {
                            i18 = size;
                            i20 = iJ;
                            i19 = iD;
                        } else {
                            i18 = size;
                            aVar3 = (a) view2.getLayoutParams();
                            i19 = iD;
                            if (aVar3.Y) {
                                i20 = iJ;
                            } else {
                                i20 = iJ;
                            }
                            i13++;
                            iD = i19;
                            size = i18;
                            iJ = i20;
                            paddingRight = paddingRight;
                        }
                        i13++;
                        iD = i19;
                        size = i18;
                        iJ = i20;
                        paddingRight = paddingRight;
                    }
                    i14 = size;
                    i11 = paddingRight;
                    i15 = iJ;
                    i16 = iD;
                    if (z5) {
                        this.f153e.f(i15);
                        this.f153e.e(i16);
                        if (z2) {
                            this.f153e.s();
                        }
                        this.f153e.p();
                        if (this.f153e.j() < iMax) {
                            this.f153e.f(iMax);
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (this.f153e.d() < iMax2) {
                            this.f153e.e(iMax2);
                            z6 = true;
                        }
                        if (z6) {
                            this.f153e.p();
                        }
                    }
                    while (i17 < i14) {
                        dVar = this.f152d.get(i17);
                        view = (View) dVar.X;
                        if (view != null) {
                            if (dVar.Y != 8) {
                                view.measure(View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824), View.MeasureSpec.makeMeasureSpec(dVar.d(), 1073741824));
                            }
                        }
                    }
                    i12 = iCombineMeasuredStates2;
                } else {
                    i11 = paddingRight;
                    i12 = 0;
                }
                int iJ4 = this.f153e.j() + i11;
                int iD4 = this.f153e.d() + paddingBottom3;
                int iResolveSizeAndState3 = ViewGroup.resolveSizeAndState(iJ4, i, i12);
                int iResolveSizeAndState4 = ViewGroup.resolveSizeAndState(iD4, i2, i12 << 16) & 16777215;
                iMin = Math.min(this.h, iResolveSizeAndState3 & 16777215);
                iMin2 = Math.min(this.i, iResolveSizeAndState4);
                if (this.f153e.E0) {
                    iMin |= 16777216;
                }
                if (this.f153e.F0) {
                    iMin2 |= 16777216;
                }
                setMeasuredDimension(iMin, iMin2);
                this.o = iMin;
                this.p = iMin2;
            }
            aVar9 = d.a.WRAP_CONTENT;
            aVar2 = aVar9;
            size6 = 0;
            e eVar13 = this.f153e;
            eVar13.R = 0;
            eVar13.S = 0;
            eVar13.a(aVar);
            this.f153e.f(size5);
            this.f153e.b(aVar2);
            this.f153e.e(size6);
            e eVar14 = this.f153e;
            paddingLeft = (this.f - getPaddingLeft()) - getPaddingRight();
            if (paddingLeft < 0) {
                paddingLeft = 0;
            }
            eVar14.R = paddingLeft;
            e eVar15 = this.f153e;
            paddingTop = (this.g - getPaddingTop()) - getPaddingBottom();
            if (paddingTop < 0) {
                paddingTop = 0;
            }
            eVar15.S = paddingTop;
            iJ = this.f153e.j();
            iD = this.f153e.d();
            if (this.j) {
                this.j = false;
                childCount = getChildCount();
                i23 = 0;
                while (true) {
                    if (i23 >= childCount) {
                        z7 = false;
                        break;
                    } else {
                        if (getChildAt(i23).isLayoutRequested()) {
                            z7 = true;
                            break;
                        }
                        i23++;
                    }
                }
                if (z7) {
                    this.f152d.clear();
                    zIsInEditMode = isInEditMode();
                    childCount2 = getChildCount();
                    if (zIsInEditMode) {
                        while (i69 < childCount2) {
                            View childAt6 = getChildAt(i69);
                            resourceName = getResources().getResourceName(childAt6.getId());
                            a(0, resourceName, Integer.valueOf(childAt6.getId()));
                            iIndexOf3 = resourceName.indexOf(47);
                            if (iIndexOf3 != -1) {
                                resourceName = resourceName.substring(iIndexOf3 + 1);
                            }
                            a(childAt6.getId()).Z = resourceName;
                        }
                    }
                    while (i24 < childCount2) {
                        dVarA12 = a(getChildAt(i24));
                        if (dVarA12 != null) {
                            dVarA12.l();
                        }
                    }
                    if (this.m != -1) {
                        while (i68 < childCount2) {
                            childAt4 = getChildAt(i68);
                            if (childAt4.getId() != this.m) {
                            }
                        }
                    }
                    cVar = this.l;
                    if (cVar != null) {
                        childCount3 = getChildCount();
                        hashSet = new HashSet(cVar.a.keySet());
                        i60 = 0;
                        while (i60 < childCount3) {
                            i62 = childCount3;
                            childAt3 = getChildAt(i60);
                            id = childAt3.getId();
                            i63 = paddingLeft2;
                            if (id == -1) {
                                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                            }
                            int i710 = paddingTop2;
                            if (cVar.a.containsKey(Integer.valueOf(id))) {
                                hashSet.remove(Integer.valueOf(id));
                                aVar7 = cVar.a.get(Integer.valueOf(id));
                                if (childAt3 instanceof c.f.b.a) {
                                    i66 = 1;
                                    aVar7.t0 = 1;
                                } else {
                                    i66 = 1;
                                }
                                i65 = size4;
                                i67 = aVar7.t0;
                                i64 = mode2;
                                if (i67 != -1) {
                                    aVar8 = (c.f.b.a) childAt3;
                                    aVar8.setId(id);
                                    aVar8.setType(aVar7.s0);
                                    aVar8.setAllowsGoneWidget(aVar7.r0);
                                    iArr2 = aVar7.u0;
                                    if (iArr2 != null) {
                                        aVar8.setReferencedIds(iArr2);
                                    } else {
                                        str3 = aVar7.v0;
                                        if (str3 != null) {
                                            int[] iArrA3 = cVar.a(aVar8, str3);
                                            aVar7.u0 = iArrA3;
                                            aVar8.setReferencedIds(iArrA3);
                                        }
                                    }
                                }
                                a aVar14 = (a) childAt3.getLayoutParams();
                                aVar7.a(aVar14);
                                childAt3.setLayoutParams(aVar14);
                                childAt3.setVisibility(aVar7.J);
                                if (Build.VERSION.SDK_INT >= 17) {
                                    childAt3.setAlpha(aVar7.U);
                                    childAt3.setRotation(aVar7.X);
                                    childAt3.setRotationX(aVar7.Y);
                                    childAt3.setRotationY(aVar7.Z);
                                    childAt3.setScaleX(aVar7.a0);
                                    childAt3.setScaleY(aVar7.b0);
                                    if (!Float.isNaN(aVar7.c0)) {
                                        childAt3.setPivotX(aVar7.c0);
                                    }
                                    if (!Float.isNaN(aVar7.d0)) {
                                        childAt3.setPivotY(aVar7.d0);
                                    }
                                    childAt3.setTranslationX(aVar7.e0);
                                    childAt3.setTranslationY(aVar7.f0);
                                    if (Build.VERSION.SDK_INT >= 21) {
                                        childAt3.setTranslationZ(aVar7.g0);
                                        if (aVar7.V) {
                                            childAt3.setElevation(aVar7.W);
                                        }
                                    }
                                }
                            } else {
                                i64 = mode2;
                                i65 = size4;
                            }
                            i60++;
                            childCount3 = i62;
                            paddingLeft2 = i63;
                            paddingTop2 = i710;
                            size4 = i65;
                            mode2 = i64;
                        }
                        i4 = mode2;
                        i5 = size4;
                        i6 = paddingLeft2;
                        i7 = paddingTop2;
                        while (r1.hasNext()) {
                            aVar5 = cVar.a.get(num);
                            i61 = aVar5.t0;
                            if (i61 != -1) {
                                aVar6 = new c.f.b.a(getContext());
                                aVar6.setId(num.intValue());
                                iArr = aVar5.u0;
                                if (iArr != null) {
                                    aVar6.setReferencedIds(iArr);
                                } else {
                                    str2 = aVar5.v0;
                                    if (str2 != null) {
                                        int[] iArrA4 = cVar.a(aVar6, str2);
                                        aVar5.u0 = iArrA4;
                                        aVar6.setReferencedIds(iArrA4);
                                    }
                                }
                                aVar6.setType(aVar5.s0);
                                a aVarGenerateDefaultLayoutParams3 = generateDefaultLayoutParams();
                                aVar6.a();
                                aVar5.a(aVarGenerateDefaultLayoutParams3);
                                addView(aVar6, aVarGenerateDefaultLayoutParams3);
                            }
                            if (aVar5.a) {
                                View eVar16 = new c.f.b.e(getContext());
                                eVar16.setId(num.intValue());
                                a aVarGenerateDefaultLayoutParams4 = generateDefaultLayoutParams();
                                aVar5.a(aVarGenerateDefaultLayoutParams4);
                                addView(eVar16, aVarGenerateDefaultLayoutParams4);
                            }
                        }
                    } else {
                        i4 = mode2;
                        i5 = size4;
                        i6 = paddingLeft2;
                        i7 = paddingTop2;
                    }
                    this.f153e.k0.clear();
                    size2 = this.f151c.size();
                    if (size2 > 0) {
                        while (i59 < size2) {
                            this.f151c.get(i59).a(this);
                        }
                    }
                    while (i25 < childCount2) {
                        childAt2 = getChildAt(i25);
                        if (childAt2 instanceof f) {
                            fVar = (f) childAt2;
                            if (fVar.f937b == -1) {
                                fVar.setVisibility(fVar.f939d);
                            }
                            viewFindViewById = findViewById(fVar.f937b);
                            fVar.f938c = viewFindViewById;
                            if (viewFindViewById != null) {
                                ((a) viewFindViewById.getLayoutParams()).Z = true;
                                fVar.f938c.setVisibility(0);
                                fVar.setVisibility(0);
                            }
                        }
                    }
                    i26 = 0;
                    while (i26 < childCount2) {
                        childAt = getChildAt(i26);
                        dVarA = a(childAt);
                        if (dVarA == null) {
                            i27 = size3;
                            childCount2 = childCount2;
                        } else {
                            aVar4 = (a) childAt.getLayoutParams();
                            aVar4.a();
                            if (aVar4.l0) {
                                aVar4.l0 = false;
                            } else if (zIsInEditMode) {
                                String resourceName3 = getResources().getResourceName(childAt.getId());
                                a(0, resourceName3, Integer.valueOf(childAt.getId()));
                                a(childAt.getId()).Z = resourceName3.substring(resourceName3.indexOf("id/") + 3);
                            }
                            dVarA.Y = childAt.getVisibility();
                            if (aVar4.Z) {
                                dVarA.Y = 8;
                            }
                            dVarA.X = childAt;
                            e eVar17 = this.f153e;
                            eVar17.k0.add(dVarA);
                            dVar2 = dVarA.D;
                            if (dVar2 != null) {
                                ((n) dVar2).k0.remove(dVarA);
                                dVarA.D = null;
                            }
                            dVarA.D = eVar17;
                            if (aVar4.V) {
                                this.f152d.add(dVarA);
                            } else {
                                this.f152d.add(dVarA);
                            }
                            if (aVar4.X) {
                                gVar = (g) dVarA;
                                i57 = aVar4.h0;
                                i58 = aVar4.i0;
                                f8 = aVar4.j0;
                                if (Build.VERSION.SDK_INT < 17) {
                                    i57 = aVar4.a;
                                    i58 = aVar4.f154b;
                                    f8 = aVar4.f155c;
                                }
                                if (f8 != -1.0f) {
                                    if (f8 > -1.0f) {
                                        gVar.k0 = f8;
                                        gVar.l0 = -1;
                                        gVar.m0 = -1;
                                    }
                                } else if (i57 != -1) {
                                    if (i57 > -1) {
                                        gVar.k0 = -1.0f;
                                        gVar.l0 = i57;
                                        gVar.m0 = -1;
                                    }
                                } else if (i58 != -1) {
                                    gVar.k0 = -1.0f;
                                    gVar.l0 = -1;
                                    gVar.m0 = i58;
                                }
                            } else {
                                if (aVar4.f156d == -1) {
                                }
                                i28 = aVar4.a0;
                                i29 = aVar4.b0;
                                int i711 = aVar4.c0;
                                int i712 = aVar4.d0;
                                int i713 = aVar4.e0;
                                i30 = aVar4.f0;
                                f = aVar4.g0;
                                if (Build.VERSION.SDK_INT < 17) {
                                    i54 = aVar4.f156d;
                                    i36 = aVar4.f157e;
                                    i35 = aVar4.f;
                                    i34 = aVar4.g;
                                    int i714 = aVar4.t;
                                    int i715 = aVar4.v;
                                    float f20 = aVar4.z;
                                    if (i54 == -1) {
                                        i55 = i54;
                                        i56 = i55;
                                    } else {
                                        i55 = i54;
                                        i56 = i55;
                                    }
                                    if (i35 == -1) {
                                        i32 = i56;
                                    } else {
                                        i32 = i56;
                                    }
                                    i33 = i714;
                                    i30 = i715;
                                    f3 = f20;
                                    i37 = i32;
                                    i38 = aVar4.m;
                                    i27 = size3;
                                    if (i38 != -1) {
                                        dVarA11 = a(i38);
                                        if (dVarA11 != null) {
                                            float f117 = aVar4.o;
                                            int i826 = aVar4.n;
                                            c.f.a.h.c.EnumC0019c enumC0019c112 = c.f.a.h.c.EnumC0019c.CENTER;
                                            dVarA.a(enumC0019c112, dVarA11, enumC0019c112, i826, 0);
                                            dVarA.r = f117;
                                        }
                                    } else {
                                        if (i37 != -1) {
                                            dVarA10 = a(i37);
                                            if (dVarA10 != null) {
                                                c.f.a.h.c.EnumC0019c enumC0019c113 = c.f.a.h.c.EnumC0019c.LEFT;
                                                i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                                dVar3 = dVarA10;
                                                enumC0019c = enumC0019c113;
                                                enumC0019c2 = enumC0019c;
                                                dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                            }
                                        } else if (i36 == -1) {
                                        }
                                        if (i35 != -1) {
                                            dVarA9 = a(i35);
                                            if (dVarA9 != null) {
                                                dVar4 = dVarA9;
                                                enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                                enumC0019c4 = c.f.a.h.c.EnumC0019c.LEFT;
                                                i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                                dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                            }
                                        } else if (i34 == -1) {
                                        }
                                        i41 = aVar4.h;
                                        if (i41 != -1) {
                                            dVarA8 = a(i41);
                                            if (dVarA8 != null) {
                                                c.f.a.h.c.EnumC0019c enumC0019c114 = c.f.a.h.c.EnumC0019c.TOP;
                                                i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                i44 = aVar4.u;
                                                dVar5 = dVarA8;
                                                enumC0019c5 = enumC0019c114;
                                                enumC0019c6 = enumC0019c5;
                                                dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                            }
                                        } else {
                                            i42 = aVar4.i;
                                            if (i42 == -1) {
                                            }
                                        }
                                        i45 = aVar4.j;
                                        if (i45 != -1) {
                                            dVarA7 = a(i45);
                                            if (dVarA7 != null) {
                                                dVar6 = dVarA7;
                                                enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                                enumC0019c8 = c.f.a.h.c.EnumC0019c.TOP;
                                                i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                                i48 = aVar4.w;
                                                dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                            }
                                        } else {
                                            i46 = aVar4.k;
                                            if (i46 == -1) {
                                            }
                                        }
                                        i49 = aVar4.l;
                                        if (i49 != -1) {
                                            view3 = this.f150b.get(i49);
                                            dVarA6 = a(aVar4.l);
                                            if (dVarA6 != null) {
                                                a aVar15 = (a) view3.getLayoutParams();
                                                aVar4.W = true;
                                                aVar15.W = true;
                                                dVarA.a(c.f.a.h.c.EnumC0019c.BASELINE).a(dVarA6.a(c.f.a.h.c.EnumC0019c.BASELINE), 0, -1, c.f.a.h.c.b.STRONG, 0, true);
                                                dVarA.a(c.f.a.h.c.EnumC0019c.TOP).c();
                                                dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).c();
                                            }
                                        }
                                        if (f3 >= 0.0f) {
                                            dVarA.V = f3;
                                        }
                                        f4 = aVar4.A;
                                        if (f4 >= 0.0f) {
                                            dVarA.W = f4;
                                        }
                                    }
                                    if (zIsInEditMode) {
                                        int i827 = aVar4.P;
                                        int i828 = aVar4.Q;
                                        dVarA.I = i827;
                                        dVarA.J = i828;
                                    }
                                    if (aVar4.U) {
                                        if (((ViewGroup.MarginLayoutParams) aVar4).width == -1) {
                                            dVarA.a(d.a.MATCH_PARENT);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.LEFT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.RIGHT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                        } else {
                                            dVarA.a(d.a.MATCH_CONSTRAINT);
                                            i50 = 0;
                                        }
                                        if (aVar4.V) {
                                            if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                                dVarA.b(d.a.MATCH_PARENT);
                                                dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                                dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                            } else {
                                                dVarA.b(d.a.MATCH_CONSTRAINT);
                                                i51 = 0;
                                            }
                                            str = aVar4.B;
                                            if (str != null) {
                                                if (str.length() == 0) {
                                                    dVarA.G = 0.0f;
                                                } else {
                                                    int length13 = str.length();
                                                    iIndexOf = str.indexOf(44);
                                                    if (iIndexOf > 0) {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    } else {
                                                        i52 = 0;
                                                        i53 = -1;
                                                    }
                                                    iIndexOf2 = str.indexOf(58);
                                                    if (iIndexOf2 >= 0) {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    } else {
                                                        strSubstring = str.substring(i52);
                                                        if (strSubstring.length() > 0) {
                                                            fAbs = Float.parseFloat(strSubstring);
                                                            f7 = 0.0f;
                                                        } else {
                                                            f7 = 0.0f;
                                                            fAbs = 0.0f;
                                                        }
                                                        if (fAbs > f7) {
                                                            dVarA.G = fAbs;
                                                            dVarA.H = i53;
                                                        }
                                                    }
                                                }
                                            }
                                            float f118 = aVar4.D;
                                            float[] fArr13 = dVarA.g0;
                                            fArr13[0] = f118;
                                            fArr13[1] = aVar4.E;
                                            dVarA.e0 = aVar4.F;
                                            dVarA.f0 = aVar4.G;
                                            int i811111115 = aVar4.H;
                                            int i811111116 = aVar4.J;
                                            int i811111117 = aVar4.L;
                                            f5 = aVar4.N;
                                            dVarA.f904e = i811111115;
                                            dVarA.h = i811111116;
                                            dVarA.i = i811111117;
                                            dVarA.j = f5;
                                            if (f5 < 1.0f) {
                                                dVarA.f904e = 2;
                                            }
                                            int i811111118 = aVar4.I;
                                            int i811111119 = aVar4.K;
                                            int i8111111110 = aVar4.M;
                                            f6 = aVar4.O;
                                            dVarA.f = i811111118;
                                            dVarA.k = i811111119;
                                            dVarA.l = i8111111110;
                                            dVarA.m = f6;
                                            if (f6 >= 1.0f) {
                                            }
                                        } else {
                                            dVarA.b(d.a.FIXED);
                                            i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                        }
                                        dVarA.e(i51);
                                        str = aVar4.B;
                                        if (str != null) {
                                            if (str.length() == 0) {
                                                dVarA.G = 0.0f;
                                            } else {
                                                int length14 = str.length();
                                                iIndexOf = str.indexOf(44);
                                                if (iIndexOf > 0) {
                                                    i52 = 0;
                                                    i53 = -1;
                                                } else {
                                                    i52 = 0;
                                                    i53 = -1;
                                                }
                                                iIndexOf2 = str.indexOf(58);
                                                if (iIndexOf2 >= 0) {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                } else {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                }
                                            }
                                        }
                                        float f119 = aVar4.D;
                                        float[] fArr14 = dVarA.g0;
                                        fArr14[0] = f119;
                                        fArr14[1] = aVar4.E;
                                        dVarA.e0 = aVar4.F;
                                        dVarA.f0 = aVar4.G;
                                        int i8111111111 = aVar4.H;
                                        int i8111111112 = aVar4.J;
                                        int i8111111113 = aVar4.L;
                                        f5 = aVar4.N;
                                        dVarA.f904e = i8111111111;
                                        dVarA.h = i8111111112;
                                        dVarA.i = i8111111113;
                                        dVarA.j = f5;
                                        if (f5 < 1.0f) {
                                            dVarA.f904e = 2;
                                        }
                                        int i8111111114 = aVar4.I;
                                        int i8111111115 = aVar4.K;
                                        int i8111111116 = aVar4.M;
                                        f6 = aVar4.O;
                                        dVarA.f = i8111111114;
                                        dVarA.k = i8111111115;
                                        dVarA.l = i8111111116;
                                        dVarA.m = f6;
                                        if (f6 >= 1.0f) {
                                        }
                                    } else {
                                        dVarA.a(d.a.FIXED);
                                        i50 = ((ViewGroup.MarginLayoutParams) aVar4).width;
                                    }
                                    dVarA.f(i50);
                                    if (aVar4.V) {
                                        if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                            dVarA.b(d.a.MATCH_PARENT);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                        } else {
                                            dVarA.b(d.a.MATCH_CONSTRAINT);
                                            i51 = 0;
                                        }
                                        str = aVar4.B;
                                        if (str != null) {
                                            if (str.length() == 0) {
                                                dVarA.G = 0.0f;
                                            } else {
                                                int length15 = str.length();
                                                iIndexOf = str.indexOf(44);
                                                if (iIndexOf > 0) {
                                                    i52 = 0;
                                                    i53 = -1;
                                                } else {
                                                    i52 = 0;
                                                    i53 = -1;
                                                }
                                                iIndexOf2 = str.indexOf(58);
                                                if (iIndexOf2 >= 0) {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                } else {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                }
                                            }
                                        }
                                        float f1110 = aVar4.D;
                                        float[] fArr15 = dVarA.g0;
                                        fArr15[0] = f1110;
                                        fArr15[1] = aVar4.E;
                                        dVarA.e0 = aVar4.F;
                                        dVarA.f0 = aVar4.G;
                                        int i8111111117 = aVar4.H;
                                        int i8111111118 = aVar4.J;
                                        int i8111111119 = aVar4.L;
                                        f5 = aVar4.N;
                                        dVarA.f904e = i8111111117;
                                        dVarA.h = i8111111118;
                                        dVarA.i = i8111111119;
                                        dVarA.j = f5;
                                        if (f5 < 1.0f) {
                                            dVarA.f904e = 2;
                                        }
                                        int i81111111110 = aVar4.I;
                                        int i81111111111 = aVar4.K;
                                        int i81111111112 = aVar4.M;
                                        f6 = aVar4.O;
                                        dVarA.f = i81111111110;
                                        dVarA.k = i81111111111;
                                        dVarA.l = i81111111112;
                                        dVarA.m = f6;
                                        if (f6 >= 1.0f) {
                                        }
                                    } else {
                                        dVarA.b(d.a.FIXED);
                                        i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                    }
                                    dVarA.e(i51);
                                    str = aVar4.B;
                                    if (str != null) {
                                        if (str.length() == 0) {
                                            dVarA.G = 0.0f;
                                        } else {
                                            int length16 = str.length();
                                            iIndexOf = str.indexOf(44);
                                            if (iIndexOf > 0) {
                                                i52 = 0;
                                                i53 = -1;
                                            } else {
                                                i52 = 0;
                                                i53 = -1;
                                            }
                                            iIndexOf2 = str.indexOf(58);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            } else {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            }
                                        }
                                    }
                                    float f1111 = aVar4.D;
                                    float[] fArr16 = dVarA.g0;
                                    fArr16[0] = f1111;
                                    fArr16[1] = aVar4.E;
                                    dVarA.e0 = aVar4.F;
                                    dVarA.f0 = aVar4.G;
                                    int i81111111113 = aVar4.H;
                                    int i81111111114 = aVar4.J;
                                    int i81111111115 = aVar4.L;
                                    f5 = aVar4.N;
                                    dVarA.f904e = i81111111113;
                                    dVarA.h = i81111111114;
                                    dVarA.i = i81111111115;
                                    dVarA.j = f5;
                                    if (f5 < 1.0f) {
                                        dVarA.f904e = 2;
                                    }
                                    int i81111111116 = aVar4.I;
                                    int i81111111117 = aVar4.K;
                                    int i81111111118 = aVar4.M;
                                    f6 = aVar4.O;
                                    dVarA.f = i81111111116;
                                    dVarA.k = i81111111117;
                                    dVarA.l = i81111111118;
                                    dVarA.m = f6;
                                    if (f6 >= 1.0f) {
                                    }
                                } else {
                                    f2 = f;
                                    i31 = i29;
                                    i32 = i28;
                                }
                                i33 = i713;
                                i34 = i712;
                                i35 = i711;
                                i36 = i31;
                                f3 = f2;
                                i37 = i32;
                                i38 = aVar4.m;
                                i27 = size3;
                                if (i38 != -1) {
                                    dVarA11 = a(i38);
                                    if (dVarA11 != null) {
                                        float f1112 = aVar4.o;
                                        int i829 = aVar4.n;
                                        c.f.a.h.c.EnumC0019c enumC0019c115 = c.f.a.h.c.EnumC0019c.CENTER;
                                        dVarA.a(enumC0019c115, dVarA11, enumC0019c115, i829, 0);
                                        dVarA.r = f1112;
                                    }
                                } else {
                                    if (i37 != -1) {
                                        dVarA10 = a(i37);
                                        if (dVarA10 != null) {
                                            c.f.a.h.c.EnumC0019c enumC0019c116 = c.f.a.h.c.EnumC0019c.LEFT;
                                            i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                            dVar3 = dVarA10;
                                            enumC0019c = enumC0019c116;
                                            enumC0019c2 = enumC0019c;
                                            dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                        }
                                    } else if (i36 == -1) {
                                    }
                                    if (i35 != -1) {
                                        dVarA9 = a(i35);
                                        if (dVarA9 != null) {
                                            dVar4 = dVarA9;
                                            enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                            enumC0019c4 = c.f.a.h.c.EnumC0019c.LEFT;
                                            i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                            dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                        }
                                    } else if (i34 == -1) {
                                    }
                                    i41 = aVar4.h;
                                    if (i41 != -1) {
                                        dVarA8 = a(i41);
                                        if (dVarA8 != null) {
                                            c.f.a.h.c.EnumC0019c enumC0019c117 = c.f.a.h.c.EnumC0019c.TOP;
                                            i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                            i44 = aVar4.u;
                                            dVar5 = dVarA8;
                                            enumC0019c5 = enumC0019c117;
                                            enumC0019c6 = enumC0019c5;
                                            dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                        }
                                    } else {
                                        i42 = aVar4.i;
                                        if (i42 == -1) {
                                        }
                                    }
                                    i45 = aVar4.j;
                                    if (i45 != -1) {
                                        dVarA7 = a(i45);
                                        if (dVarA7 != null) {
                                            dVar6 = dVarA7;
                                            enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                            enumC0019c8 = c.f.a.h.c.EnumC0019c.TOP;
                                            i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                            i48 = aVar4.w;
                                            dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                        }
                                    } else {
                                        i46 = aVar4.k;
                                        if (i46 == -1) {
                                        }
                                    }
                                    i49 = aVar4.l;
                                    if (i49 != -1) {
                                        view3 = this.f150b.get(i49);
                                        dVarA6 = a(aVar4.l);
                                        if (dVarA6 != null) {
                                            a aVar16 = (a) view3.getLayoutParams();
                                            aVar4.W = true;
                                            aVar16.W = true;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BASELINE).a(dVarA6.a(c.f.a.h.c.EnumC0019c.BASELINE), 0, -1, c.f.a.h.c.b.STRONG, 0, true);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.TOP).c();
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).c();
                                        }
                                    }
                                    if (f3 >= 0.0f) {
                                        dVarA.V = f3;
                                    }
                                    f4 = aVar4.A;
                                    if (f4 >= 0.0f) {
                                        dVarA.W = f4;
                                    }
                                }
                                if (zIsInEditMode) {
                                    int i8210 = aVar4.P;
                                    int i8211 = aVar4.Q;
                                    dVarA.I = i8210;
                                    dVarA.J = i8211;
                                }
                                if (aVar4.U) {
                                    if (((ViewGroup.MarginLayoutParams) aVar4).width == -1) {
                                        dVarA.a(d.a.MATCH_PARENT);
                                        dVarA.a(c.f.a.h.c.EnumC0019c.LEFT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                        dVarA.a(c.f.a.h.c.EnumC0019c.RIGHT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                    } else {
                                        dVarA.a(d.a.MATCH_CONSTRAINT);
                                        i50 = 0;
                                    }
                                    if (aVar4.V) {
                                        if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                            dVarA.b(d.a.MATCH_PARENT);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                        } else {
                                            dVarA.b(d.a.MATCH_CONSTRAINT);
                                            i51 = 0;
                                        }
                                        str = aVar4.B;
                                        if (str != null) {
                                            if (str.length() == 0) {
                                                dVarA.G = 0.0f;
                                            } else {
                                                int length17 = str.length();
                                                iIndexOf = str.indexOf(44);
                                                if (iIndexOf > 0) {
                                                    i52 = 0;
                                                    i53 = -1;
                                                } else {
                                                    i52 = 0;
                                                    i53 = -1;
                                                }
                                                iIndexOf2 = str.indexOf(58);
                                                if (iIndexOf2 >= 0) {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                } else {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                }
                                            }
                                        }
                                        float f1113 = aVar4.D;
                                        float[] fArr17 = dVarA.g0;
                                        fArr17[0] = f1113;
                                        fArr17[1] = aVar4.E;
                                        dVarA.e0 = aVar4.F;
                                        dVarA.f0 = aVar4.G;
                                        int i81111111119 = aVar4.H;
                                        int i811111111110 = aVar4.J;
                                        int i811111111111 = aVar4.L;
                                        f5 = aVar4.N;
                                        dVarA.f904e = i81111111119;
                                        dVarA.h = i811111111110;
                                        dVarA.i = i811111111111;
                                        dVarA.j = f5;
                                        if (f5 < 1.0f) {
                                            dVarA.f904e = 2;
                                        }
                                        int i811111111112 = aVar4.I;
                                        int i811111111113 = aVar4.K;
                                        int i811111111114 = aVar4.M;
                                        f6 = aVar4.O;
                                        dVarA.f = i811111111112;
                                        dVarA.k = i811111111113;
                                        dVarA.l = i811111111114;
                                        dVarA.m = f6;
                                        if (f6 >= 1.0f) {
                                        }
                                    } else {
                                        dVarA.b(d.a.FIXED);
                                        i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                    }
                                    dVarA.e(i51);
                                    str = aVar4.B;
                                    if (str != null) {
                                        if (str.length() == 0) {
                                            dVarA.G = 0.0f;
                                        } else {
                                            int length18 = str.length();
                                            iIndexOf = str.indexOf(44);
                                            if (iIndexOf > 0) {
                                                i52 = 0;
                                                i53 = -1;
                                            } else {
                                                i52 = 0;
                                                i53 = -1;
                                            }
                                            iIndexOf2 = str.indexOf(58);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            } else {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            }
                                        }
                                    }
                                    float f1114 = aVar4.D;
                                    float[] fArr18 = dVarA.g0;
                                    fArr18[0] = f1114;
                                    fArr18[1] = aVar4.E;
                                    dVarA.e0 = aVar4.F;
                                    dVarA.f0 = aVar4.G;
                                    int i811111111115 = aVar4.H;
                                    int i811111111116 = aVar4.J;
                                    int i811111111117 = aVar4.L;
                                    f5 = aVar4.N;
                                    dVarA.f904e = i811111111115;
                                    dVarA.h = i811111111116;
                                    dVarA.i = i811111111117;
                                    dVarA.j = f5;
                                    if (f5 < 1.0f) {
                                        dVarA.f904e = 2;
                                    }
                                    int i811111111118 = aVar4.I;
                                    int i811111111119 = aVar4.K;
                                    int i8111111111110 = aVar4.M;
                                    f6 = aVar4.O;
                                    dVarA.f = i811111111118;
                                    dVarA.k = i811111111119;
                                    dVarA.l = i8111111111110;
                                    dVarA.m = f6;
                                    if (f6 >= 1.0f) {
                                    }
                                } else {
                                    dVarA.a(d.a.FIXED);
                                    i50 = ((ViewGroup.MarginLayoutParams) aVar4).width;
                                }
                                dVarA.f(i50);
                                if (aVar4.V) {
                                    if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                        dVarA.b(d.a.MATCH_PARENT);
                                        dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                        dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                    } else {
                                        dVarA.b(d.a.MATCH_CONSTRAINT);
                                        i51 = 0;
                                    }
                                    str = aVar4.B;
                                    if (str != null) {
                                        if (str.length() == 0) {
                                            dVarA.G = 0.0f;
                                        } else {
                                            int length19 = str.length();
                                            iIndexOf = str.indexOf(44);
                                            if (iIndexOf > 0) {
                                                i52 = 0;
                                                i53 = -1;
                                            } else {
                                                i52 = 0;
                                                i53 = -1;
                                            }
                                            iIndexOf2 = str.indexOf(58);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            } else {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            }
                                        }
                                    }
                                    float f1115 = aVar4.D;
                                    float[] fArr19 = dVarA.g0;
                                    fArr19[0] = f1115;
                                    fArr19[1] = aVar4.E;
                                    dVarA.e0 = aVar4.F;
                                    dVarA.f0 = aVar4.G;
                                    int i8111111111111 = aVar4.H;
                                    int i8111111111112 = aVar4.J;
                                    int i8111111111113 = aVar4.L;
                                    f5 = aVar4.N;
                                    dVarA.f904e = i8111111111111;
                                    dVarA.h = i8111111111112;
                                    dVarA.i = i8111111111113;
                                    dVarA.j = f5;
                                    if (f5 < 1.0f) {
                                        dVarA.f904e = 2;
                                    }
                                    int i8111111111114 = aVar4.I;
                                    int i8111111111115 = aVar4.K;
                                    int i8111111111116 = aVar4.M;
                                    f6 = aVar4.O;
                                    dVarA.f = i8111111111114;
                                    dVarA.k = i8111111111115;
                                    dVarA.l = i8111111111116;
                                    dVarA.m = f6;
                                    if (f6 >= 1.0f) {
                                    }
                                } else {
                                    dVarA.b(d.a.FIXED);
                                    i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                }
                                dVarA.e(i51);
                                str = aVar4.B;
                                if (str != null) {
                                    if (str.length() == 0) {
                                        dVarA.G = 0.0f;
                                    } else {
                                        int length110 = str.length();
                                        iIndexOf = str.indexOf(44);
                                        if (iIndexOf > 0) {
                                            i52 = 0;
                                            i53 = -1;
                                        } else {
                                            i52 = 0;
                                            i53 = -1;
                                        }
                                        iIndexOf2 = str.indexOf(58);
                                        if (iIndexOf2 >= 0) {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        } else {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        }
                                    }
                                }
                                float f1116 = aVar4.D;
                                float[] fArr110 = dVarA.g0;
                                fArr110[0] = f1116;
                                fArr110[1] = aVar4.E;
                                dVarA.e0 = aVar4.F;
                                dVarA.f0 = aVar4.G;
                                int i8111111111117 = aVar4.H;
                                int i8111111111118 = aVar4.J;
                                int i8111111111119 = aVar4.L;
                                f5 = aVar4.N;
                                dVarA.f904e = i8111111111117;
                                dVarA.h = i8111111111118;
                                dVarA.i = i8111111111119;
                                dVarA.j = f5;
                                if (f5 < 1.0f) {
                                    dVarA.f904e = 2;
                                }
                                int i81111111111110 = aVar4.I;
                                int i81111111111111 = aVar4.K;
                                int i81111111111112 = aVar4.M;
                                f6 = aVar4.O;
                                dVarA.f = i81111111111110;
                                dVarA.k = i81111111111111;
                                dVarA.l = i81111111111112;
                                dVarA.m = f6;
                                if (f6 >= 1.0f) {
                                }
                            }
                            i27 = size3;
                            childCount2 = childCount2;
                        }
                        i26++;
                        childCount2 = childCount2;
                        size3 = i27;
                    }
                    i3 = size3;
                } else {
                    i3 = size3;
                    i4 = mode2;
                    i5 = size4;
                    i6 = paddingLeft2;
                    i7 = paddingTop2;
                }
                z = true;
            } else {
                i3 = size3;
                i4 = mode2;
                i5 = size4;
                i6 = paddingLeft2;
                i7 = paddingTop2;
                z = false;
            }
            if ((this.k & 8) == 8) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                e eVar18 = this.f153e;
                eVar18.q();
                eVar18.a(eVar18.C0);
                eVar5 = this.f153e;
                if (eVar5.C[0] != d.a.WRAP_CONTENT) {
                    kVar2.a(iJ);
                }
                if (eVar5.C[1] != d.a.WRAP_CONTENT) {
                    kVar.a(iD);
                }
                b(i, i2);
            } else {
                a(i, i2);
            }
            a();
            if (getChildCount() > 0) {
                b.a.a.a.a.a(this.f153e);
            }
            eVar = this.f153e;
            if (eVar.x0) {
                if (eVar.y0) {
                    i10 = i3;
                } else {
                    i10 = i3;
                }
                eVar4 = this.f153e;
                if (eVar4.z0) {
                    i9 = i4;
                    if (i9 == Integer.MIN_VALUE) {
                        i22 = eVar4.B0;
                        i8 = i5;
                        if (i22 < i8) {
                            eVar4.e(i22);
                        }
                        this.f153e.b(d.a.FIXED);
                    } else {
                        i8 = i5;
                    }
                } else {
                    i8 = i5;
                    i9 = i4;
                }
            } else {
                i8 = i5;
                i9 = i4;
                i10 = i3;
            }
            if ((this.k & 32) == 32) {
                iJ2 = this.f153e.j();
                iD2 = this.f153e.d();
                if (this.o != iJ2) {
                    i21 = 1073741824;
                    if (mode == 1073741824) {
                        b.a.a.a.a.a(this.f153e.w0, 0, iJ2);
                    }
                } else {
                    i21 = 1073741824;
                }
                if (this.p != iD2) {
                    b.a.a.a.a.a(this.f153e.w0, 1, iD2);
                }
                eVar2 = this.f153e;
                if (!eVar2.y0) {
                }
                eVar3 = this.f153e;
                if (!eVar3.z0) {
                }
                if (getChildCount() > 0) {
                    this.f153e.p();
                }
                size = this.f152d.size();
                int paddingBottom4 = getPaddingBottom() + i7;
                paddingRight = getPaddingRight() + i6;
                if (size > 0) {
                    if (this.f153e.e() == d.a.WRAP_CONTENT) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.f153e.i() == d.a.WRAP_CONTENT) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    iMax = Math.max(this.f153e.j(), this.f);
                    iMax2 = Math.max(this.f153e.d(), this.g);
                    i13 = 0;
                    z5 = false;
                    int iCombineMeasuredStates3 = 0;
                    while (i13 < size) {
                        d dVar9 = this.f152d.get(i13);
                        view2 = (View) dVar9.X;
                        if (view2 == null) {
                            i18 = size;
                            i20 = iJ;
                            i19 = iD;
                        } else {
                            i18 = size;
                            aVar3 = (a) view2.getLayoutParams();
                            i19 = iD;
                            if (aVar3.Y) {
                                i20 = iJ;
                            } else {
                                i20 = iJ;
                            }
                            i13++;
                            iD = i19;
                            size = i18;
                            iJ = i20;
                            paddingRight = paddingRight;
                        }
                        i13++;
                        iD = i19;
                        size = i18;
                        iJ = i20;
                        paddingRight = paddingRight;
                    }
                    i14 = size;
                    i11 = paddingRight;
                    i15 = iJ;
                    i16 = iD;
                    if (z5) {
                        this.f153e.f(i15);
                        this.f153e.e(i16);
                        if (z2) {
                            this.f153e.s();
                        }
                        this.f153e.p();
                        if (this.f153e.j() < iMax) {
                            this.f153e.f(iMax);
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (this.f153e.d() < iMax2) {
                            this.f153e.e(iMax2);
                            z6 = true;
                        }
                        if (z6) {
                            this.f153e.p();
                        }
                    }
                    while (i17 < i14) {
                        dVar = this.f152d.get(i17);
                        view = (View) dVar.X;
                        if (view != null) {
                            if (dVar.Y != 8) {
                                view.measure(View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824), View.MeasureSpec.makeMeasureSpec(dVar.d(), 1073741824));
                            }
                        }
                    }
                    i12 = iCombineMeasuredStates3;
                } else {
                    i11 = paddingRight;
                    i12 = 0;
                }
                int iJ5 = this.f153e.j() + i11;
                int iD5 = this.f153e.d() + paddingBottom4;
                int iResolveSizeAndState5 = ViewGroup.resolveSizeAndState(iJ5, i, i12);
                int iResolveSizeAndState6 = ViewGroup.resolveSizeAndState(iD5, i2, i12 << 16) & 16777215;
                iMin = Math.min(this.h, iResolveSizeAndState5 & 16777215);
                iMin2 = Math.min(this.i, iResolveSizeAndState6);
                if (this.f153e.E0) {
                    iMin |= 16777216;
                }
                if (this.f153e.F0) {
                    iMin2 |= 16777216;
                }
                setMeasuredDimension(iMin, iMin2);
                this.o = iMin;
                this.p = iMin2;
            }
            if (getChildCount() > 0) {
                this.f153e.p();
            }
            size = this.f152d.size();
            int paddingBottom5 = getPaddingBottom() + i7;
            paddingRight = getPaddingRight() + i6;
            if (size > 0) {
                if (this.f153e.e() == d.a.WRAP_CONTENT) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (this.f153e.i() == d.a.WRAP_CONTENT) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                iMax = Math.max(this.f153e.j(), this.f);
                iMax2 = Math.max(this.f153e.d(), this.g);
                i13 = 0;
                z5 = false;
                int iCombineMeasuredStates4 = 0;
                while (i13 < size) {
                    d dVar10 = this.f152d.get(i13);
                    view2 = (View) dVar10.X;
                    if (view2 == null) {
                        i18 = size;
                        i20 = iJ;
                        i19 = iD;
                    } else {
                        i18 = size;
                        aVar3 = (a) view2.getLayoutParams();
                        i19 = iD;
                        if (aVar3.Y) {
                            i20 = iJ;
                        } else {
                            i20 = iJ;
                        }
                        i13++;
                        iD = i19;
                        size = i18;
                        iJ = i20;
                        paddingRight = paddingRight;
                    }
                    i13++;
                    iD = i19;
                    size = i18;
                    iJ = i20;
                    paddingRight = paddingRight;
                }
                i14 = size;
                i11 = paddingRight;
                i15 = iJ;
                i16 = iD;
                if (z5) {
                    this.f153e.f(i15);
                    this.f153e.e(i16);
                    if (z2) {
                        this.f153e.s();
                    }
                    this.f153e.p();
                    if (this.f153e.j() < iMax) {
                        this.f153e.f(iMax);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (this.f153e.d() < iMax2) {
                        this.f153e.e(iMax2);
                        z6 = true;
                    }
                    if (z6) {
                        this.f153e.p();
                    }
                }
                while (i17 < i14) {
                    dVar = this.f152d.get(i17);
                    view = (View) dVar.X;
                    if (view != null) {
                        if (dVar.Y != 8) {
                            view.measure(View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824), View.MeasureSpec.makeMeasureSpec(dVar.d(), 1073741824));
                        }
                    }
                }
                i12 = iCombineMeasuredStates4;
            } else {
                i11 = paddingRight;
                i12 = 0;
            }
            int iJ6 = this.f153e.j() + i11;
            int iD6 = this.f153e.d() + paddingBottom5;
            int iResolveSizeAndState7 = ViewGroup.resolveSizeAndState(iJ6, i, i12);
            int iResolveSizeAndState8 = ViewGroup.resolveSizeAndState(iD6, i2, i12 << 16) & 16777215;
            iMin = Math.min(this.h, iResolveSizeAndState7 & 16777215);
            iMin2 = Math.min(this.i, iResolveSizeAndState8);
            if (this.f153e.E0) {
                iMin |= 16777216;
            }
            if (this.f153e.F0) {
                iMin2 |= 16777216;
            }
            setMeasuredDimension(iMin, iMin2);
            this.o = iMin;
            this.p = iMin2;
        }
        aVar9 = d.a.WRAP_CONTENT;
        aVar2 = aVar9;
        e eVar19 = this.f153e;
        eVar19.R = 0;
        eVar19.S = 0;
        eVar19.a(aVar);
        this.f153e.f(size5);
        this.f153e.b(aVar2);
        this.f153e.e(size6);
        e eVar110 = this.f153e;
        paddingLeft = (this.f - getPaddingLeft()) - getPaddingRight();
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        eVar110.R = paddingLeft;
        e eVar111 = this.f153e;
        paddingTop = (this.g - getPaddingTop()) - getPaddingBottom();
        if (paddingTop < 0) {
            paddingTop = 0;
        }
        eVar111.S = paddingTop;
        iJ = this.f153e.j();
        iD = this.f153e.d();
        if (this.j) {
            this.j = false;
            childCount = getChildCount();
            i23 = 0;
            while (true) {
                if (i23 >= childCount) {
                    z7 = false;
                    break;
                } else {
                    if (getChildAt(i23).isLayoutRequested()) {
                        z7 = true;
                        break;
                    }
                    i23++;
                }
            }
            if (z7) {
                this.f152d.clear();
                zIsInEditMode = isInEditMode();
                childCount2 = getChildCount();
                if (zIsInEditMode) {
                    while (i69 < childCount2) {
                        View childAt7 = getChildAt(i69);
                        resourceName = getResources().getResourceName(childAt7.getId());
                        a(0, resourceName, Integer.valueOf(childAt7.getId()));
                        iIndexOf3 = resourceName.indexOf(47);
                        if (iIndexOf3 != -1) {
                            resourceName = resourceName.substring(iIndexOf3 + 1);
                        }
                        a(childAt7.getId()).Z = resourceName;
                    }
                }
                while (i24 < childCount2) {
                    dVarA12 = a(getChildAt(i24));
                    if (dVarA12 != null) {
                        dVarA12.l();
                    }
                }
                if (this.m != -1) {
                    while (i68 < childCount2) {
                        childAt4 = getChildAt(i68);
                        if (childAt4.getId() != this.m) {
                        }
                    }
                }
                cVar = this.l;
                if (cVar != null) {
                    childCount3 = getChildCount();
                    hashSet = new HashSet(cVar.a.keySet());
                    i60 = 0;
                    while (i60 < childCount3) {
                        i62 = childCount3;
                        childAt3 = getChildAt(i60);
                        id = childAt3.getId();
                        i63 = paddingLeft2;
                        if (id == -1) {
                            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                        }
                        int i716 = paddingTop2;
                        if (cVar.a.containsKey(Integer.valueOf(id))) {
                            hashSet.remove(Integer.valueOf(id));
                            aVar7 = cVar.a.get(Integer.valueOf(id));
                            if (childAt3 instanceof c.f.b.a) {
                                i66 = 1;
                                aVar7.t0 = 1;
                            } else {
                                i66 = 1;
                            }
                            i65 = size4;
                            i67 = aVar7.t0;
                            i64 = mode2;
                            if (i67 != -1) {
                                aVar8 = (c.f.b.a) childAt3;
                                aVar8.setId(id);
                                aVar8.setType(aVar7.s0);
                                aVar8.setAllowsGoneWidget(aVar7.r0);
                                iArr2 = aVar7.u0;
                                if (iArr2 != null) {
                                    aVar8.setReferencedIds(iArr2);
                                } else {
                                    str3 = aVar7.v0;
                                    if (str3 != null) {
                                        int[] iArrA5 = cVar.a(aVar8, str3);
                                        aVar7.u0 = iArrA5;
                                        aVar8.setReferencedIds(iArrA5);
                                    }
                                }
                            }
                            a aVar17 = (a) childAt3.getLayoutParams();
                            aVar7.a(aVar17);
                            childAt3.setLayoutParams(aVar17);
                            childAt3.setVisibility(aVar7.J);
                            if (Build.VERSION.SDK_INT >= 17) {
                                childAt3.setAlpha(aVar7.U);
                                childAt3.setRotation(aVar7.X);
                                childAt3.setRotationX(aVar7.Y);
                                childAt3.setRotationY(aVar7.Z);
                                childAt3.setScaleX(aVar7.a0);
                                childAt3.setScaleY(aVar7.b0);
                                if (!Float.isNaN(aVar7.c0)) {
                                    childAt3.setPivotX(aVar7.c0);
                                }
                                if (!Float.isNaN(aVar7.d0)) {
                                    childAt3.setPivotY(aVar7.d0);
                                }
                                childAt3.setTranslationX(aVar7.e0);
                                childAt3.setTranslationY(aVar7.f0);
                                if (Build.VERSION.SDK_INT >= 21) {
                                    childAt3.setTranslationZ(aVar7.g0);
                                    if (aVar7.V) {
                                        childAt3.setElevation(aVar7.W);
                                    }
                                }
                            }
                        } else {
                            i64 = mode2;
                            i65 = size4;
                        }
                        i60++;
                        childCount3 = i62;
                        paddingLeft2 = i63;
                        paddingTop2 = i716;
                        size4 = i65;
                        mode2 = i64;
                    }
                    i4 = mode2;
                    i5 = size4;
                    i6 = paddingLeft2;
                    i7 = paddingTop2;
                    while (r1.hasNext()) {
                        aVar5 = cVar.a.get(num);
                        i61 = aVar5.t0;
                        if (i61 != -1) {
                            aVar6 = new c.f.b.a(getContext());
                            aVar6.setId(num.intValue());
                            iArr = aVar5.u0;
                            if (iArr != null) {
                                aVar6.setReferencedIds(iArr);
                            } else {
                                str2 = aVar5.v0;
                                if (str2 != null) {
                                    int[] iArrA6 = cVar.a(aVar6, str2);
                                    aVar5.u0 = iArrA6;
                                    aVar6.setReferencedIds(iArrA6);
                                }
                            }
                            aVar6.setType(aVar5.s0);
                            a aVarGenerateDefaultLayoutParams5 = generateDefaultLayoutParams();
                            aVar6.a();
                            aVar5.a(aVarGenerateDefaultLayoutParams5);
                            addView(aVar6, aVarGenerateDefaultLayoutParams5);
                        }
                        if (aVar5.a) {
                            View eVar112 = new c.f.b.e(getContext());
                            eVar112.setId(num.intValue());
                            a aVarGenerateDefaultLayoutParams6 = generateDefaultLayoutParams();
                            aVar5.a(aVarGenerateDefaultLayoutParams6);
                            addView(eVar112, aVarGenerateDefaultLayoutParams6);
                        }
                    }
                } else {
                    i4 = mode2;
                    i5 = size4;
                    i6 = paddingLeft2;
                    i7 = paddingTop2;
                }
                this.f153e.k0.clear();
                size2 = this.f151c.size();
                if (size2 > 0) {
                    while (i59 < size2) {
                        this.f151c.get(i59).a(this);
                    }
                }
                while (i25 < childCount2) {
                    childAt2 = getChildAt(i25);
                    if (childAt2 instanceof f) {
                        fVar = (f) childAt2;
                        if (fVar.f937b == -1) {
                            fVar.setVisibility(fVar.f939d);
                        }
                        viewFindViewById = findViewById(fVar.f937b);
                        fVar.f938c = viewFindViewById;
                        if (viewFindViewById != null) {
                            ((a) viewFindViewById.getLayoutParams()).Z = true;
                            fVar.f938c.setVisibility(0);
                            fVar.setVisibility(0);
                        }
                    }
                }
                i26 = 0;
                while (i26 < childCount2) {
                    childAt = getChildAt(i26);
                    dVarA = a(childAt);
                    if (dVarA == null) {
                        i27 = size3;
                        childCount2 = childCount2;
                    } else {
                        aVar4 = (a) childAt.getLayoutParams();
                        aVar4.a();
                        if (aVar4.l0) {
                            aVar4.l0 = false;
                        } else if (zIsInEditMode) {
                            String resourceName4 = getResources().getResourceName(childAt.getId());
                            a(0, resourceName4, Integer.valueOf(childAt.getId()));
                            a(childAt.getId()).Z = resourceName4.substring(resourceName4.indexOf("id/") + 3);
                        }
                        dVarA.Y = childAt.getVisibility();
                        if (aVar4.Z) {
                            dVarA.Y = 8;
                        }
                        dVarA.X = childAt;
                        e eVar113 = this.f153e;
                        eVar113.k0.add(dVarA);
                        dVar2 = dVarA.D;
                        if (dVar2 != null) {
                            ((n) dVar2).k0.remove(dVarA);
                            dVarA.D = null;
                        }
                        dVarA.D = eVar113;
                        if (aVar4.V) {
                            this.f152d.add(dVarA);
                        } else {
                            this.f152d.add(dVarA);
                        }
                        if (aVar4.X) {
                            gVar = (g) dVarA;
                            i57 = aVar4.h0;
                            i58 = aVar4.i0;
                            f8 = aVar4.j0;
                            if (Build.VERSION.SDK_INT < 17) {
                                i57 = aVar4.a;
                                i58 = aVar4.f154b;
                                f8 = aVar4.f155c;
                            }
                            if (f8 != -1.0f) {
                                if (f8 > -1.0f) {
                                    gVar.k0 = f8;
                                    gVar.l0 = -1;
                                    gVar.m0 = -1;
                                }
                            } else if (i57 != -1) {
                                if (i57 > -1) {
                                    gVar.k0 = -1.0f;
                                    gVar.l0 = i57;
                                    gVar.m0 = -1;
                                }
                            } else if (i58 != -1) {
                                gVar.k0 = -1.0f;
                                gVar.l0 = -1;
                                gVar.m0 = i58;
                            }
                        } else {
                            if (aVar4.f156d == -1) {
                            }
                            i28 = aVar4.a0;
                            i29 = aVar4.b0;
                            int i717 = aVar4.c0;
                            int i718 = aVar4.d0;
                            int i719 = aVar4.e0;
                            i30 = aVar4.f0;
                            f = aVar4.g0;
                            if (Build.VERSION.SDK_INT < 17) {
                                i54 = aVar4.f156d;
                                i36 = aVar4.f157e;
                                i35 = aVar4.f;
                                i34 = aVar4.g;
                                int i7110 = aVar4.t;
                                int i7111 = aVar4.v;
                                float f21 = aVar4.z;
                                if (i54 == -1) {
                                    i55 = i54;
                                    i56 = i55;
                                } else {
                                    i55 = i54;
                                    i56 = i55;
                                }
                                if (i35 == -1) {
                                    i32 = i56;
                                } else {
                                    i32 = i56;
                                }
                                i33 = i7110;
                                i30 = i7111;
                                f3 = f21;
                                i37 = i32;
                                i38 = aVar4.m;
                                i27 = size3;
                                if (i38 != -1) {
                                    dVarA11 = a(i38);
                                    if (dVarA11 != null) {
                                        float f1117 = aVar4.o;
                                        int i8212 = aVar4.n;
                                        c.f.a.h.c.EnumC0019c enumC0019c118 = c.f.a.h.c.EnumC0019c.CENTER;
                                        dVarA.a(enumC0019c118, dVarA11, enumC0019c118, i8212, 0);
                                        dVarA.r = f1117;
                                    }
                                } else {
                                    if (i37 != -1) {
                                        dVarA10 = a(i37);
                                        if (dVarA10 != null) {
                                            c.f.a.h.c.EnumC0019c enumC0019c119 = c.f.a.h.c.EnumC0019c.LEFT;
                                            i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                            dVar3 = dVarA10;
                                            enumC0019c = enumC0019c119;
                                            enumC0019c2 = enumC0019c;
                                            dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                        }
                                    } else if (i36 == -1) {
                                    }
                                    if (i35 != -1) {
                                        dVarA9 = a(i35);
                                        if (dVarA9 != null) {
                                            dVar4 = dVarA9;
                                            enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                            enumC0019c4 = c.f.a.h.c.EnumC0019c.LEFT;
                                            i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                            dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                        }
                                    } else if (i34 == -1) {
                                    }
                                    i41 = aVar4.h;
                                    if (i41 != -1) {
                                        dVarA8 = a(i41);
                                        if (dVarA8 != null) {
                                            c.f.a.h.c.EnumC0019c enumC0019c1110 = c.f.a.h.c.EnumC0019c.TOP;
                                            i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                            i44 = aVar4.u;
                                            dVar5 = dVarA8;
                                            enumC0019c5 = enumC0019c1110;
                                            enumC0019c6 = enumC0019c5;
                                            dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                        }
                                    } else {
                                        i42 = aVar4.i;
                                        if (i42 == -1) {
                                        }
                                    }
                                    i45 = aVar4.j;
                                    if (i45 != -1) {
                                        dVarA7 = a(i45);
                                        if (dVarA7 != null) {
                                            dVar6 = dVarA7;
                                            enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                            enumC0019c8 = c.f.a.h.c.EnumC0019c.TOP;
                                            i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                            i48 = aVar4.w;
                                            dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                        }
                                    } else {
                                        i46 = aVar4.k;
                                        if (i46 == -1) {
                                        }
                                    }
                                    i49 = aVar4.l;
                                    if (i49 != -1) {
                                        view3 = this.f150b.get(i49);
                                        dVarA6 = a(aVar4.l);
                                        if (dVarA6 != null) {
                                            a aVar18 = (a) view3.getLayoutParams();
                                            aVar4.W = true;
                                            aVar18.W = true;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BASELINE).a(dVarA6.a(c.f.a.h.c.EnumC0019c.BASELINE), 0, -1, c.f.a.h.c.b.STRONG, 0, true);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.TOP).c();
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).c();
                                        }
                                    }
                                    if (f3 >= 0.0f) {
                                        dVarA.V = f3;
                                    }
                                    f4 = aVar4.A;
                                    if (f4 >= 0.0f) {
                                        dVarA.W = f4;
                                    }
                                }
                                if (zIsInEditMode) {
                                    int i8213 = aVar4.P;
                                    int i8214 = aVar4.Q;
                                    dVarA.I = i8213;
                                    dVarA.J = i8214;
                                }
                                if (aVar4.U) {
                                    if (((ViewGroup.MarginLayoutParams) aVar4).width == -1) {
                                        dVarA.a(d.a.MATCH_PARENT);
                                        dVarA.a(c.f.a.h.c.EnumC0019c.LEFT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                        dVarA.a(c.f.a.h.c.EnumC0019c.RIGHT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                    } else {
                                        dVarA.a(d.a.MATCH_CONSTRAINT);
                                        i50 = 0;
                                    }
                                    if (aVar4.V) {
                                        if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                            dVarA.b(d.a.MATCH_PARENT);
                                            dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                            dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                        } else {
                                            dVarA.b(d.a.MATCH_CONSTRAINT);
                                            i51 = 0;
                                        }
                                        str = aVar4.B;
                                        if (str != null) {
                                            if (str.length() == 0) {
                                                dVarA.G = 0.0f;
                                            } else {
                                                int length111 = str.length();
                                                iIndexOf = str.indexOf(44);
                                                if (iIndexOf > 0) {
                                                    i52 = 0;
                                                    i53 = -1;
                                                } else {
                                                    i52 = 0;
                                                    i53 = -1;
                                                }
                                                iIndexOf2 = str.indexOf(58);
                                                if (iIndexOf2 >= 0) {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                } else {
                                                    strSubstring = str.substring(i52);
                                                    if (strSubstring.length() > 0) {
                                                        fAbs = Float.parseFloat(strSubstring);
                                                        f7 = 0.0f;
                                                    } else {
                                                        f7 = 0.0f;
                                                        fAbs = 0.0f;
                                                    }
                                                    if (fAbs > f7) {
                                                        dVarA.G = fAbs;
                                                        dVarA.H = i53;
                                                    }
                                                }
                                            }
                                        }
                                        float f1118 = aVar4.D;
                                        float[] fArr111 = dVarA.g0;
                                        fArr111[0] = f1118;
                                        fArr111[1] = aVar4.E;
                                        dVarA.e0 = aVar4.F;
                                        dVarA.f0 = aVar4.G;
                                        int i81111111111113 = aVar4.H;
                                        int i81111111111114 = aVar4.J;
                                        int i81111111111115 = aVar4.L;
                                        f5 = aVar4.N;
                                        dVarA.f904e = i81111111111113;
                                        dVarA.h = i81111111111114;
                                        dVarA.i = i81111111111115;
                                        dVarA.j = f5;
                                        if (f5 < 1.0f) {
                                            dVarA.f904e = 2;
                                        }
                                        int i81111111111116 = aVar4.I;
                                        int i81111111111117 = aVar4.K;
                                        int i81111111111118 = aVar4.M;
                                        f6 = aVar4.O;
                                        dVarA.f = i81111111111116;
                                        dVarA.k = i81111111111117;
                                        dVarA.l = i81111111111118;
                                        dVarA.m = f6;
                                        if (f6 >= 1.0f) {
                                        }
                                    } else {
                                        dVarA.b(d.a.FIXED);
                                        i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                    }
                                    dVarA.e(i51);
                                    str = aVar4.B;
                                    if (str != null) {
                                        if (str.length() == 0) {
                                            dVarA.G = 0.0f;
                                        } else {
                                            int length112 = str.length();
                                            iIndexOf = str.indexOf(44);
                                            if (iIndexOf > 0) {
                                                i52 = 0;
                                                i53 = -1;
                                            } else {
                                                i52 = 0;
                                                i53 = -1;
                                            }
                                            iIndexOf2 = str.indexOf(58);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            } else {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            }
                                        }
                                    }
                                    float f1119 = aVar4.D;
                                    float[] fArr112 = dVarA.g0;
                                    fArr112[0] = f1119;
                                    fArr112[1] = aVar4.E;
                                    dVarA.e0 = aVar4.F;
                                    dVarA.f0 = aVar4.G;
                                    int i81111111111119 = aVar4.H;
                                    int i811111111111110 = aVar4.J;
                                    int i811111111111111 = aVar4.L;
                                    f5 = aVar4.N;
                                    dVarA.f904e = i81111111111119;
                                    dVarA.h = i811111111111110;
                                    dVarA.i = i811111111111111;
                                    dVarA.j = f5;
                                    if (f5 < 1.0f) {
                                        dVarA.f904e = 2;
                                    }
                                    int i811111111111112 = aVar4.I;
                                    int i811111111111113 = aVar4.K;
                                    int i811111111111114 = aVar4.M;
                                    f6 = aVar4.O;
                                    dVarA.f = i811111111111112;
                                    dVarA.k = i811111111111113;
                                    dVarA.l = i811111111111114;
                                    dVarA.m = f6;
                                    if (f6 >= 1.0f) {
                                    }
                                } else {
                                    dVarA.a(d.a.FIXED);
                                    i50 = ((ViewGroup.MarginLayoutParams) aVar4).width;
                                }
                                dVarA.f(i50);
                                if (aVar4.V) {
                                    if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                        dVarA.b(d.a.MATCH_PARENT);
                                        dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                        dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                    } else {
                                        dVarA.b(d.a.MATCH_CONSTRAINT);
                                        i51 = 0;
                                    }
                                    str = aVar4.B;
                                    if (str != null) {
                                        if (str.length() == 0) {
                                            dVarA.G = 0.0f;
                                        } else {
                                            int length113 = str.length();
                                            iIndexOf = str.indexOf(44);
                                            if (iIndexOf > 0) {
                                                i52 = 0;
                                                i53 = -1;
                                            } else {
                                                i52 = 0;
                                                i53 = -1;
                                            }
                                            iIndexOf2 = str.indexOf(58);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            } else {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            }
                                        }
                                    }
                                    float f11110 = aVar4.D;
                                    float[] fArr113 = dVarA.g0;
                                    fArr113[0] = f11110;
                                    fArr113[1] = aVar4.E;
                                    dVarA.e0 = aVar4.F;
                                    dVarA.f0 = aVar4.G;
                                    int i811111111111115 = aVar4.H;
                                    int i811111111111116 = aVar4.J;
                                    int i811111111111117 = aVar4.L;
                                    f5 = aVar4.N;
                                    dVarA.f904e = i811111111111115;
                                    dVarA.h = i811111111111116;
                                    dVarA.i = i811111111111117;
                                    dVarA.j = f5;
                                    if (f5 < 1.0f) {
                                        dVarA.f904e = 2;
                                    }
                                    int i811111111111118 = aVar4.I;
                                    int i811111111111119 = aVar4.K;
                                    int i8111111111111110 = aVar4.M;
                                    f6 = aVar4.O;
                                    dVarA.f = i811111111111118;
                                    dVarA.k = i811111111111119;
                                    dVarA.l = i8111111111111110;
                                    dVarA.m = f6;
                                    if (f6 >= 1.0f) {
                                    }
                                } else {
                                    dVarA.b(d.a.FIXED);
                                    i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                }
                                dVarA.e(i51);
                                str = aVar4.B;
                                if (str != null) {
                                    if (str.length() == 0) {
                                        dVarA.G = 0.0f;
                                    } else {
                                        int length114 = str.length();
                                        iIndexOf = str.indexOf(44);
                                        if (iIndexOf > 0) {
                                            i52 = 0;
                                            i53 = -1;
                                        } else {
                                            i52 = 0;
                                            i53 = -1;
                                        }
                                        iIndexOf2 = str.indexOf(58);
                                        if (iIndexOf2 >= 0) {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        } else {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        }
                                    }
                                }
                                float f11111 = aVar4.D;
                                float[] fArr114 = dVarA.g0;
                                fArr114[0] = f11111;
                                fArr114[1] = aVar4.E;
                                dVarA.e0 = aVar4.F;
                                dVarA.f0 = aVar4.G;
                                int i8111111111111111 = aVar4.H;
                                int i8111111111111112 = aVar4.J;
                                int i8111111111111113 = aVar4.L;
                                f5 = aVar4.N;
                                dVarA.f904e = i8111111111111111;
                                dVarA.h = i8111111111111112;
                                dVarA.i = i8111111111111113;
                                dVarA.j = f5;
                                if (f5 < 1.0f) {
                                    dVarA.f904e = 2;
                                }
                                int i8111111111111114 = aVar4.I;
                                int i8111111111111115 = aVar4.K;
                                int i8111111111111116 = aVar4.M;
                                f6 = aVar4.O;
                                dVarA.f = i8111111111111114;
                                dVarA.k = i8111111111111115;
                                dVarA.l = i8111111111111116;
                                dVarA.m = f6;
                                if (f6 >= 1.0f) {
                                }
                            } else {
                                f2 = f;
                                i31 = i29;
                                i32 = i28;
                            }
                            i33 = i719;
                            i34 = i718;
                            i35 = i717;
                            i36 = i31;
                            f3 = f2;
                            i37 = i32;
                            i38 = aVar4.m;
                            i27 = size3;
                            if (i38 != -1) {
                                dVarA11 = a(i38);
                                if (dVarA11 != null) {
                                    float f11112 = aVar4.o;
                                    int i8215 = aVar4.n;
                                    c.f.a.h.c.EnumC0019c enumC0019c1111 = c.f.a.h.c.EnumC0019c.CENTER;
                                    dVarA.a(enumC0019c1111, dVarA11, enumC0019c1111, i8215, 0);
                                    dVarA.r = f11112;
                                }
                            } else {
                                if (i37 != -1) {
                                    dVarA10 = a(i37);
                                    if (dVarA10 != null) {
                                        c.f.a.h.c.EnumC0019c enumC0019c1112 = c.f.a.h.c.EnumC0019c.LEFT;
                                        i39 = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                        dVar3 = dVarA10;
                                        enumC0019c = enumC0019c1112;
                                        enumC0019c2 = enumC0019c;
                                        dVarA.a(enumC0019c, dVar3, enumC0019c2, i39, i33);
                                    }
                                } else if (i36 == -1) {
                                }
                                if (i35 != -1) {
                                    dVarA9 = a(i35);
                                    if (dVarA9 != null) {
                                        dVar4 = dVarA9;
                                        enumC0019c3 = c.f.a.h.c.EnumC0019c.RIGHT;
                                        enumC0019c4 = c.f.a.h.c.EnumC0019c.LEFT;
                                        i40 = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                        dVarA.a(enumC0019c3, dVar4, enumC0019c4, i40, i30);
                                    }
                                } else if (i34 == -1) {
                                }
                                i41 = aVar4.h;
                                if (i41 != -1) {
                                    dVarA8 = a(i41);
                                    if (dVarA8 != null) {
                                        c.f.a.h.c.EnumC0019c enumC0019c1113 = c.f.a.h.c.EnumC0019c.TOP;
                                        i43 = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                        i44 = aVar4.u;
                                        dVar5 = dVarA8;
                                        enumC0019c5 = enumC0019c1113;
                                        enumC0019c6 = enumC0019c5;
                                        dVarA.a(enumC0019c5, dVar5, enumC0019c6, i43, i44);
                                    }
                                } else {
                                    i42 = aVar4.i;
                                    if (i42 == -1) {
                                    }
                                }
                                i45 = aVar4.j;
                                if (i45 != -1) {
                                    dVarA7 = a(i45);
                                    if (dVarA7 != null) {
                                        dVar6 = dVarA7;
                                        enumC0019c7 = c.f.a.h.c.EnumC0019c.BOTTOM;
                                        enumC0019c8 = c.f.a.h.c.EnumC0019c.TOP;
                                        i47 = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                        i48 = aVar4.w;
                                        dVarA.a(enumC0019c7, dVar6, enumC0019c8, i47, i48);
                                    }
                                } else {
                                    i46 = aVar4.k;
                                    if (i46 == -1) {
                                    }
                                }
                                i49 = aVar4.l;
                                if (i49 != -1) {
                                    view3 = this.f150b.get(i49);
                                    dVarA6 = a(aVar4.l);
                                    if (dVarA6 != null) {
                                        a aVar19 = (a) view3.getLayoutParams();
                                        aVar4.W = true;
                                        aVar19.W = true;
                                        dVarA.a(c.f.a.h.c.EnumC0019c.BASELINE).a(dVarA6.a(c.f.a.h.c.EnumC0019c.BASELINE), 0, -1, c.f.a.h.c.b.STRONG, 0, true);
                                        dVarA.a(c.f.a.h.c.EnumC0019c.TOP).c();
                                        dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).c();
                                    }
                                }
                                if (f3 >= 0.0f) {
                                    dVarA.V = f3;
                                }
                                f4 = aVar4.A;
                                if (f4 >= 0.0f) {
                                    dVarA.W = f4;
                                }
                            }
                            if (zIsInEditMode) {
                                int i8216 = aVar4.P;
                                int i8217 = aVar4.Q;
                                dVarA.I = i8216;
                                dVarA.J = i8217;
                            }
                            if (aVar4.U) {
                                if (((ViewGroup.MarginLayoutParams) aVar4).width == -1) {
                                    dVarA.a(d.a.MATCH_PARENT);
                                    dVarA.a(c.f.a.h.c.EnumC0019c.LEFT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).leftMargin;
                                    dVarA.a(c.f.a.h.c.EnumC0019c.RIGHT).f889e = ((ViewGroup.MarginLayoutParams) aVar4).rightMargin;
                                } else {
                                    dVarA.a(d.a.MATCH_CONSTRAINT);
                                    i50 = 0;
                                }
                                if (aVar4.V) {
                                    if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                        dVarA.b(d.a.MATCH_PARENT);
                                        dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                        dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                    } else {
                                        dVarA.b(d.a.MATCH_CONSTRAINT);
                                        i51 = 0;
                                    }
                                    str = aVar4.B;
                                    if (str != null) {
                                        if (str.length() == 0) {
                                            dVarA.G = 0.0f;
                                        } else {
                                            int length115 = str.length();
                                            iIndexOf = str.indexOf(44);
                                            if (iIndexOf > 0) {
                                                i52 = 0;
                                                i53 = -1;
                                            } else {
                                                i52 = 0;
                                                i53 = -1;
                                            }
                                            iIndexOf2 = str.indexOf(58);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            } else {
                                                strSubstring = str.substring(i52);
                                                if (strSubstring.length() > 0) {
                                                    fAbs = Float.parseFloat(strSubstring);
                                                    f7 = 0.0f;
                                                } else {
                                                    f7 = 0.0f;
                                                    fAbs = 0.0f;
                                                }
                                                if (fAbs > f7) {
                                                    dVarA.G = fAbs;
                                                    dVarA.H = i53;
                                                }
                                            }
                                        }
                                    }
                                    float f11113 = aVar4.D;
                                    float[] fArr115 = dVarA.g0;
                                    fArr115[0] = f11113;
                                    fArr115[1] = aVar4.E;
                                    dVarA.e0 = aVar4.F;
                                    dVarA.f0 = aVar4.G;
                                    int i8111111111111117 = aVar4.H;
                                    int i8111111111111118 = aVar4.J;
                                    int i8111111111111119 = aVar4.L;
                                    f5 = aVar4.N;
                                    dVarA.f904e = i8111111111111117;
                                    dVarA.h = i8111111111111118;
                                    dVarA.i = i8111111111111119;
                                    dVarA.j = f5;
                                    if (f5 < 1.0f) {
                                        dVarA.f904e = 2;
                                    }
                                    int i81111111111111110 = aVar4.I;
                                    int i81111111111111111 = aVar4.K;
                                    int i81111111111111112 = aVar4.M;
                                    f6 = aVar4.O;
                                    dVarA.f = i81111111111111110;
                                    dVarA.k = i81111111111111111;
                                    dVarA.l = i81111111111111112;
                                    dVarA.m = f6;
                                    if (f6 >= 1.0f) {
                                    }
                                } else {
                                    dVarA.b(d.a.FIXED);
                                    i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                                }
                                dVarA.e(i51);
                                str = aVar4.B;
                                if (str != null) {
                                    if (str.length() == 0) {
                                        dVarA.G = 0.0f;
                                    } else {
                                        int length116 = str.length();
                                        iIndexOf = str.indexOf(44);
                                        if (iIndexOf > 0) {
                                            i52 = 0;
                                            i53 = -1;
                                        } else {
                                            i52 = 0;
                                            i53 = -1;
                                        }
                                        iIndexOf2 = str.indexOf(58);
                                        if (iIndexOf2 >= 0) {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        } else {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        }
                                    }
                                }
                                float f11114 = aVar4.D;
                                float[] fArr116 = dVarA.g0;
                                fArr116[0] = f11114;
                                fArr116[1] = aVar4.E;
                                dVarA.e0 = aVar4.F;
                                dVarA.f0 = aVar4.G;
                                int i81111111111111113 = aVar4.H;
                                int i81111111111111114 = aVar4.J;
                                int i81111111111111115 = aVar4.L;
                                f5 = aVar4.N;
                                dVarA.f904e = i81111111111111113;
                                dVarA.h = i81111111111111114;
                                dVarA.i = i81111111111111115;
                                dVarA.j = f5;
                                if (f5 < 1.0f) {
                                    dVarA.f904e = 2;
                                }
                                int i81111111111111116 = aVar4.I;
                                int i81111111111111117 = aVar4.K;
                                int i81111111111111118 = aVar4.M;
                                f6 = aVar4.O;
                                dVarA.f = i81111111111111116;
                                dVarA.k = i81111111111111117;
                                dVarA.l = i81111111111111118;
                                dVarA.m = f6;
                                if (f6 >= 1.0f) {
                                }
                            } else {
                                dVarA.a(d.a.FIXED);
                                i50 = ((ViewGroup.MarginLayoutParams) aVar4).width;
                            }
                            dVarA.f(i50);
                            if (aVar4.V) {
                                if (((ViewGroup.MarginLayoutParams) aVar4).height == -1) {
                                    dVarA.b(d.a.MATCH_PARENT);
                                    dVarA.a(c.f.a.h.c.EnumC0019c.TOP).f889e = ((ViewGroup.MarginLayoutParams) aVar4).topMargin;
                                    dVarA.a(c.f.a.h.c.EnumC0019c.BOTTOM).f889e = ((ViewGroup.MarginLayoutParams) aVar4).bottomMargin;
                                } else {
                                    dVarA.b(d.a.MATCH_CONSTRAINT);
                                    i51 = 0;
                                }
                                str = aVar4.B;
                                if (str != null) {
                                    if (str.length() == 0) {
                                        dVarA.G = 0.0f;
                                    } else {
                                        int length117 = str.length();
                                        iIndexOf = str.indexOf(44);
                                        if (iIndexOf > 0) {
                                            i52 = 0;
                                            i53 = -1;
                                        } else {
                                            i52 = 0;
                                            i53 = -1;
                                        }
                                        iIndexOf2 = str.indexOf(58);
                                        if (iIndexOf2 >= 0) {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        } else {
                                            strSubstring = str.substring(i52);
                                            if (strSubstring.length() > 0) {
                                                fAbs = Float.parseFloat(strSubstring);
                                                f7 = 0.0f;
                                            } else {
                                                f7 = 0.0f;
                                                fAbs = 0.0f;
                                            }
                                            if (fAbs > f7) {
                                                dVarA.G = fAbs;
                                                dVarA.H = i53;
                                            }
                                        }
                                    }
                                }
                                float f11115 = aVar4.D;
                                float[] fArr117 = dVarA.g0;
                                fArr117[0] = f11115;
                                fArr117[1] = aVar4.E;
                                dVarA.e0 = aVar4.F;
                                dVarA.f0 = aVar4.G;
                                int i81111111111111119 = aVar4.H;
                                int i811111111111111110 = aVar4.J;
                                int i811111111111111111 = aVar4.L;
                                f5 = aVar4.N;
                                dVarA.f904e = i81111111111111119;
                                dVarA.h = i811111111111111110;
                                dVarA.i = i811111111111111111;
                                dVarA.j = f5;
                                if (f5 < 1.0f) {
                                    dVarA.f904e = 2;
                                }
                                int i811111111111111112 = aVar4.I;
                                int i811111111111111113 = aVar4.K;
                                int i811111111111111114 = aVar4.M;
                                f6 = aVar4.O;
                                dVarA.f = i811111111111111112;
                                dVarA.k = i811111111111111113;
                                dVarA.l = i811111111111111114;
                                dVarA.m = f6;
                                if (f6 >= 1.0f) {
                                }
                            } else {
                                dVarA.b(d.a.FIXED);
                                i51 = ((ViewGroup.MarginLayoutParams) aVar4).height;
                            }
                            dVarA.e(i51);
                            str = aVar4.B;
                            if (str != null) {
                                if (str.length() == 0) {
                                    dVarA.G = 0.0f;
                                } else {
                                    int length118 = str.length();
                                    iIndexOf = str.indexOf(44);
                                    if (iIndexOf > 0) {
                                        i52 = 0;
                                        i53 = -1;
                                    } else {
                                        i52 = 0;
                                        i53 = -1;
                                    }
                                    iIndexOf2 = str.indexOf(58);
                                    if (iIndexOf2 >= 0) {
                                        strSubstring = str.substring(i52);
                                        if (strSubstring.length() > 0) {
                                            fAbs = Float.parseFloat(strSubstring);
                                            f7 = 0.0f;
                                        } else {
                                            f7 = 0.0f;
                                            fAbs = 0.0f;
                                        }
                                        if (fAbs > f7) {
                                            dVarA.G = fAbs;
                                            dVarA.H = i53;
                                        }
                                    } else {
                                        strSubstring = str.substring(i52);
                                        if (strSubstring.length() > 0) {
                                            fAbs = Float.parseFloat(strSubstring);
                                            f7 = 0.0f;
                                        } else {
                                            f7 = 0.0f;
                                            fAbs = 0.0f;
                                        }
                                        if (fAbs > f7) {
                                            dVarA.G = fAbs;
                                            dVarA.H = i53;
                                        }
                                    }
                                }
                            }
                            float f11116 = aVar4.D;
                            float[] fArr118 = dVarA.g0;
                            fArr118[0] = f11116;
                            fArr118[1] = aVar4.E;
                            dVarA.e0 = aVar4.F;
                            dVarA.f0 = aVar4.G;
                            int i811111111111111115 = aVar4.H;
                            int i811111111111111116 = aVar4.J;
                            int i811111111111111117 = aVar4.L;
                            f5 = aVar4.N;
                            dVarA.f904e = i811111111111111115;
                            dVarA.h = i811111111111111116;
                            dVarA.i = i811111111111111117;
                            dVarA.j = f5;
                            if (f5 < 1.0f) {
                                dVarA.f904e = 2;
                            }
                            int i811111111111111118 = aVar4.I;
                            int i811111111111111119 = aVar4.K;
                            int i8111111111111111110 = aVar4.M;
                            f6 = aVar4.O;
                            dVarA.f = i811111111111111118;
                            dVarA.k = i811111111111111119;
                            dVarA.l = i8111111111111111110;
                            dVarA.m = f6;
                            if (f6 >= 1.0f) {
                            }
                        }
                        i27 = size3;
                        childCount2 = childCount2;
                    }
                    i26++;
                    childCount2 = childCount2;
                    size3 = i27;
                }
                i3 = size3;
            } else {
                i3 = size3;
                i4 = mode2;
                i5 = size4;
                i6 = paddingLeft2;
                i7 = paddingTop2;
            }
            z = true;
        } else {
            i3 = size3;
            i4 = mode2;
            i5 = size4;
            i6 = paddingLeft2;
            i7 = paddingTop2;
            z = false;
        }
        if ((this.k & 8) == 8) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            e eVar114 = this.f153e;
            eVar114.q();
            eVar114.a(eVar114.C0);
            eVar5 = this.f153e;
            if (eVar5.C[0] != d.a.WRAP_CONTENT) {
                kVar2.a(iJ);
            }
            if (eVar5.C[1] != d.a.WRAP_CONTENT) {
                kVar.a(iD);
            }
            b(i, i2);
        } else {
            a(i, i2);
        }
        a();
        if (getChildCount() > 0) {
            b.a.a.a.a.a(this.f153e);
        }
        eVar = this.f153e;
        if (eVar.x0) {
            if (eVar.y0) {
                i10 = i3;
            } else {
                i10 = i3;
            }
            eVar4 = this.f153e;
            if (eVar4.z0) {
                i9 = i4;
                if (i9 == Integer.MIN_VALUE) {
                    i22 = eVar4.B0;
                    i8 = i5;
                    if (i22 < i8) {
                        eVar4.e(i22);
                    }
                    this.f153e.b(d.a.FIXED);
                } else {
                    i8 = i5;
                }
            } else {
                i8 = i5;
                i9 = i4;
            }
        } else {
            i8 = i5;
            i9 = i4;
            i10 = i3;
        }
        if ((this.k & 32) == 32) {
            iJ2 = this.f153e.j();
            iD2 = this.f153e.d();
            if (this.o != iJ2) {
                i21 = 1073741824;
                if (mode == 1073741824) {
                    b.a.a.a.a.a(this.f153e.w0, 0, iJ2);
                }
            } else {
                i21 = 1073741824;
            }
            if (this.p != iD2) {
                b.a.a.a.a.a(this.f153e.w0, 1, iD2);
            }
            eVar2 = this.f153e;
            if (!eVar2.y0) {
            }
            eVar3 = this.f153e;
            if (!eVar3.z0) {
            }
            if (getChildCount() > 0) {
                this.f153e.p();
            }
            size = this.f152d.size();
            int paddingBottom6 = getPaddingBottom() + i7;
            paddingRight = getPaddingRight() + i6;
            if (size > 0) {
                if (this.f153e.e() == d.a.WRAP_CONTENT) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (this.f153e.i() == d.a.WRAP_CONTENT) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                iMax = Math.max(this.f153e.j(), this.f);
                iMax2 = Math.max(this.f153e.d(), this.g);
                i13 = 0;
                z5 = false;
                int iCombineMeasuredStates5 = 0;
                while (i13 < size) {
                    d dVar11 = this.f152d.get(i13);
                    view2 = (View) dVar11.X;
                    if (view2 == null) {
                        i18 = size;
                        i20 = iJ;
                        i19 = iD;
                    } else {
                        i18 = size;
                        aVar3 = (a) view2.getLayoutParams();
                        i19 = iD;
                        if (aVar3.Y) {
                            i20 = iJ;
                        } else {
                            i20 = iJ;
                        }
                        i13++;
                        iD = i19;
                        size = i18;
                        iJ = i20;
                        paddingRight = paddingRight;
                    }
                    i13++;
                    iD = i19;
                    size = i18;
                    iJ = i20;
                    paddingRight = paddingRight;
                }
                i14 = size;
                i11 = paddingRight;
                i15 = iJ;
                i16 = iD;
                if (z5) {
                    this.f153e.f(i15);
                    this.f153e.e(i16);
                    if (z2) {
                        this.f153e.s();
                    }
                    this.f153e.p();
                    if (this.f153e.j() < iMax) {
                        this.f153e.f(iMax);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (this.f153e.d() < iMax2) {
                        this.f153e.e(iMax2);
                        z6 = true;
                    }
                    if (z6) {
                        this.f153e.p();
                    }
                }
                while (i17 < i14) {
                    dVar = this.f152d.get(i17);
                    view = (View) dVar.X;
                    if (view != null) {
                        if (dVar.Y != 8) {
                            view.measure(View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824), View.MeasureSpec.makeMeasureSpec(dVar.d(), 1073741824));
                        }
                    }
                }
                i12 = iCombineMeasuredStates5;
            } else {
                i11 = paddingRight;
                i12 = 0;
            }
            int iJ7 = this.f153e.j() + i11;
            int iD7 = this.f153e.d() + paddingBottom6;
            int iResolveSizeAndState9 = ViewGroup.resolveSizeAndState(iJ7, i, i12);
            int iResolveSizeAndState10 = ViewGroup.resolveSizeAndState(iD7, i2, i12 << 16) & 16777215;
            iMin = Math.min(this.h, iResolveSizeAndState9 & 16777215);
            iMin2 = Math.min(this.i, iResolveSizeAndState10);
            if (this.f153e.E0) {
                iMin |= 16777216;
            }
            if (this.f153e.F0) {
                iMin2 |= 16777216;
            }
            setMeasuredDimension(iMin, iMin2);
            this.o = iMin;
            this.p = iMin2;
        }
        if (getChildCount() > 0) {
            this.f153e.p();
        }
        size = this.f152d.size();
        int paddingBottom7 = getPaddingBottom() + i7;
        paddingRight = getPaddingRight() + i6;
        if (size > 0) {
            if (this.f153e.e() == d.a.WRAP_CONTENT) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.f153e.i() == d.a.WRAP_CONTENT) {
                z4 = true;
            } else {
                z4 = false;
            }
            iMax = Math.max(this.f153e.j(), this.f);
            iMax2 = Math.max(this.f153e.d(), this.g);
            i13 = 0;
            z5 = false;
            int iCombineMeasuredStates6 = 0;
            while (i13 < size) {
                d dVar12 = this.f152d.get(i13);
                view2 = (View) dVar12.X;
                if (view2 == null) {
                    i18 = size;
                    i20 = iJ;
                    i19 = iD;
                } else {
                    i18 = size;
                    aVar3 = (a) view2.getLayoutParams();
                    i19 = iD;
                    if (aVar3.Y) {
                        i20 = iJ;
                    } else {
                        i20 = iJ;
                    }
                    i13++;
                    iD = i19;
                    size = i18;
                    iJ = i20;
                    paddingRight = paddingRight;
                }
                i13++;
                iD = i19;
                size = i18;
                iJ = i20;
                paddingRight = paddingRight;
            }
            i14 = size;
            i11 = paddingRight;
            i15 = iJ;
            i16 = iD;
            if (z5) {
                this.f153e.f(i15);
                this.f153e.e(i16);
                if (z2) {
                    this.f153e.s();
                }
                this.f153e.p();
                if (this.f153e.j() < iMax) {
                    this.f153e.f(iMax);
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (this.f153e.d() < iMax2) {
                    this.f153e.e(iMax2);
                    z6 = true;
                }
                if (z6) {
                    this.f153e.p();
                }
            }
            while (i17 < i14) {
                dVar = this.f152d.get(i17);
                view = (View) dVar.X;
                if (view != null) {
                    if (dVar.Y != 8) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(dVar.j(), 1073741824), View.MeasureSpec.makeMeasureSpec(dVar.d(), 1073741824));
                    }
                }
            }
            i12 = iCombineMeasuredStates6;
        } else {
            i11 = paddingRight;
            i12 = 0;
        }
        int iJ8 = this.f153e.j() + i11;
        int iD8 = this.f153e.d() + paddingBottom7;
        int iResolveSizeAndState11 = ViewGroup.resolveSizeAndState(iJ8, i, i12);
        int iResolveSizeAndState12 = ViewGroup.resolveSizeAndState(iD8, i2, i12 << 16) & 16777215;
        iMin = Math.min(this.h, iResolveSizeAndState11 & 16777215);
        iMin2 = Math.min(this.i, iResolveSizeAndState12);
        if (this.f153e.E0) {
            iMin |= 16777216;
        }
        if (this.f153e.F0) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.o = iMin;
        this.p = iMin2;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        d dVarA = a(view);
        if ((view instanceof c.f.b.e) && !(dVarA instanceof g)) {
            a aVar = (a) view.getLayoutParams();
            g gVar = new g();
            aVar.k0 = gVar;
            aVar.X = true;
            gVar.g(aVar.R);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.a();
            ((a) view.getLayoutParams()).Y = true;
            if (!this.f151c.contains(bVar)) {
                this.f151c.add(bVar);
            }
        }
        this.f150b.put(view.getId(), view);
        this.j = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f150b.remove(view.getId());
        d dVarA = a(view);
        this.f153e.k0.remove(dVarA);
        dVarA.D = null;
        this.f151c.remove(view);
        this.f152d.remove(dVarA);
        this.j = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.j = true;
        this.o = -1;
        this.p = -1;
    }

    public void setConstraintSet(c cVar) {
        this.l = cVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f150b.remove(getId());
        super.setId(i);
        this.f150b.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setOptimizationLevel(int i) {
        this.f153e.C0 = i;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
