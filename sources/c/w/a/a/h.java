package c.w.a.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class h extends c.w.a.a.g {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0051h f1542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffColorFilter f1543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorFilter f1544e;
    public boolean f;
    public boolean g;
    public final float[] h;
    public final Matrix i;
    public final Rect j;

    public static class b extends f {
        public b() {
        }

        public b(b bVar) {
            super(bVar);
        }

        @Override // c.w.a.a.h.f
        public boolean b() {
            return true;
        }
    }

    public static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f1545e;
        public c.h.e.c.a f;
        public float g;
        public c.h.e.c.a h;
        public float i;
        public float j;
        public float k;
        public float l;
        public float m;
        public Paint.Cap n;
        public Paint.Join o;
        public float p;

        public c() {
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
        }

        public c(c cVar) {
            super(cVar);
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
            this.f1545e = cVar.f1545e;
            this.f = cVar.f;
            this.g = cVar.g;
            this.i = cVar.i;
            this.h = cVar.h;
            this.f1551c = cVar.f1551c;
            this.j = cVar.j;
            this.k = cVar.k;
            this.l = cVar.l;
            this.m = cVar.m;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
        }

        @Override // c.w.a.a.h.e
        public boolean a() {
            return this.h.b() || this.f.b();
        }

        @Override // c.w.a.a.h.e
        public boolean a(int[] iArr) {
            return this.f.a(iArr) | this.h.a(iArr);
        }

        public float getFillAlpha() {
            return this.j;
        }

        public int getFillColor() {
            return this.h.f975c;
        }

        public float getStrokeAlpha() {
            return this.i;
        }

        public int getStrokeColor() {
            return this.f.f975c;
        }

        public float getStrokeWidth() {
            return this.g;
        }

        public float getTrimPathEnd() {
            return this.l;
        }

        public float getTrimPathOffset() {
            return this.m;
        }

        public float getTrimPathStart() {
            return this.k;
        }

        public void setFillAlpha(float f) {
            this.j = f;
        }

        public void setFillColor(int i) {
            this.h.f975c = i;
        }

        public void setStrokeAlpha(float f) {
            this.i = f;
        }

        public void setStrokeColor(int i) {
            this.f.f975c = i;
        }

        public void setStrokeWidth(float f) {
            this.g = f;
        }

        public void setTrimPathEnd(float f) {
            this.l = f;
        }

        public void setTrimPathOffset(float f) {
            this.m = f;
        }

        public void setTrimPathStart(float f) {
            this.k = f;
        }
    }

    public static class d extends e {
        public final Matrix a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<e> f1546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1549e;
        public float f;
        public float g;
        public float h;
        public float i;
        public final Matrix j;
        public int k;
        public int[] l;
        public String m;

        public d() {
            super(null);
            this.a = new Matrix();
            this.f1546b = new ArrayList<>();
            this.f1547c = 0.0f;
            this.f1548d = 0.0f;
            this.f1549e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
        }

        public d(d dVar, c.e.a<String, Object> aVar) {
            f bVar;
            super(null);
            this.a = new Matrix();
            this.f1546b = new ArrayList<>();
            this.f1547c = 0.0f;
            this.f1548d = 0.0f;
            this.f1549e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
            this.f1547c = dVar.f1547c;
            this.f1548d = dVar.f1548d;
            this.f1549e = dVar.f1549e;
            this.f = dVar.f;
            this.g = dVar.g;
            this.h = dVar.h;
            this.i = dVar.i;
            this.l = dVar.l;
            String str = dVar.m;
            this.m = str;
            this.k = dVar.k;
            if (str != null) {
                aVar.put(str, this);
            }
            this.j.set(dVar.j);
            ArrayList<e> arrayList = dVar.f1546b;
            for (int i = 0; i < arrayList.size(); i++) {
                e eVar = arrayList.get(i);
                if (eVar instanceof d) {
                    this.f1546b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f1546b.add(bVar);
                    String str2 = bVar.f1550b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        @Override // c.w.a.a.h.e
        public boolean a() {
            for (int i = 0; i < this.f1546b.size(); i++) {
                if (this.f1546b.get(i).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // c.w.a.a.h.e
        public boolean a(int[] iArr) {
            boolean zA = false;
            for (int i = 0; i < this.f1546b.size(); i++) {
                zA |= this.f1546b.get(i).a(iArr);
            }
            return zA;
        }

        public final void b() {
            this.j.reset();
            this.j.postTranslate(-this.f1548d, -this.f1549e);
            this.j.postScale(this.f, this.g);
            this.j.postRotate(this.f1547c, 0.0f, 0.0f);
            this.j.postTranslate(this.h + this.f1548d, this.i + this.f1549e);
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.f1548d;
        }

        public float getPivotY() {
            return this.f1549e;
        }

        public float getRotation() {
            return this.f1547c;
        }

        public float getScaleX() {
            return this.f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float f) {
            if (f != this.f1548d) {
                this.f1548d = f;
                b();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f1549e) {
                this.f1549e = f;
                b();
            }
        }

        public void setRotation(float f) {
            if (f != this.f1547c) {
                this.f1547c = f;
                b();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f) {
                this.f = f;
                b();
            }
        }

        public void setScaleY(float f) {
            if (f != this.g) {
                this.g = f;
                b();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.h) {
                this.h = f;
                b();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.i) {
                this.i = f;
                b();
            }
        }
    }

    public static abstract class e {
        public e() {
        }

        public /* synthetic */ e(a aVar) {
        }

        public boolean a() {
            return false;
        }

        public boolean a(int[] iArr) {
            return false;
        }
    }

    public static abstract class f extends e {
        public c.h.f.c[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f1550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1552d;

        public f() {
            super(null);
            this.a = null;
            this.f1551c = 0;
        }

        public f(f fVar) {
            super(null);
            this.a = null;
            this.f1551c = 0;
            this.f1550b = fVar.f1550b;
            this.f1552d = fVar.f1552d;
            this.a = b.a.a.a.a.a(fVar.a);
        }

        public boolean b() {
            return false;
        }

        public c.h.f.c[] getPathData() {
            return this.a;
        }

        public String getPathName() {
            return this.f1550b;
        }

        public void setPathData(c.h.f.c[] cVarArr) {
            if (!b.a.a.a.a.a(this.a, cVarArr)) {
                this.a = b.a.a.a.a.a(cVarArr);
                return;
            }
            c.h.f.c[] cVarArr2 = this.a;
            for (int i = 0; i < cVarArr.length; i++) {
                cVarArr2[i].a = cVarArr[i].a;
                for (int i2 = 0; i2 < cVarArr[i].f993b.length; i2++) {
                    cVarArr2[i].f993b[i2] = cVarArr[i].f993b[i2];
                }
            }
        }
    }

    public static class g {
        public static final Matrix q = new Matrix();
        public final Path a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f1553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f1554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f1555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f1556e;
        public PathMeasure f;
        public int g;
        public final d h;
        public float i;
        public float j;
        public float k;
        public float l;
        public int m;
        public String n;
        public Boolean o;
        public final c.e.a<String, Object> p;

        public g() {
            this.f1554c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new c.e.a<>();
            this.h = new d();
            this.a = new Path();
            this.f1553b = new Path();
        }

        public g(g gVar) {
            this.f1554c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            c.e.a<String, Object> aVar = new c.e.a<>();
            this.p = aVar;
            this.h = new d(gVar.h, aVar);
            this.a = new Path(gVar.a);
            this.f1553b = new Path(gVar.f1553b);
            this.i = gVar.i;
            this.j = gVar.j;
            this.k = gVar.k;
            this.l = gVar.l;
            this.g = gVar.g;
            this.m = gVar.m;
            this.n = gVar.n;
            String str = gVar.n;
            if (str != null) {
                this.p.put(str, this);
            }
            this.o = gVar.o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r11v11 */
        public final void a(d dVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            g gVar;
            g gVar2 = this;
            dVar.a.set(matrix);
            dVar.a.preConcat(dVar.j);
            canvas.save();
            ?? r11 = 0;
            int i3 = 0;
            while (i3 < dVar.f1546b.size()) {
                e eVar = dVar.f1546b.get(i3);
                if (eVar instanceof d) {
                    a((d) eVar, dVar.a, canvas, i, i2, colorFilter);
                } else {
                    if (eVar instanceof f) {
                        f fVar = (f) eVar;
                        float f = i / gVar2.k;
                        float f2 = i2 / gVar2.l;
                        float fMin = Math.min(f, f2);
                        Matrix matrix2 = dVar.a;
                        gVar2.f1554c.set(matrix2);
                        gVar2.f1554c.postScale(f, f2);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix2.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[r11], fArr[1]);
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f3 = (fArr[r11] * fArr[3]) - (fArr[1] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f3) / fMax : 0.0f;
                        if (fAbs == 0.0f) {
                            gVar = this;
                        } else {
                            gVar = this;
                            Path path = gVar.a;
                            if (fVar == null) {
                                throw null;
                            }
                            path.reset();
                            c.h.f.c[] cVarArr = fVar.a;
                            if (cVarArr != null) {
                                c.h.f.c.a(cVarArr, path);
                            }
                            Path path2 = gVar.a;
                            gVar.f1553b.reset();
                            if (fVar.b()) {
                                gVar.f1553b.setFillType(fVar.f1551c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                gVar.f1553b.addPath(path2, gVar.f1554c);
                                canvas.clipPath(gVar.f1553b);
                            } else {
                                c cVar = (c) fVar;
                                if (cVar.k != 0.0f || cVar.l != 1.0f) {
                                    float f4 = cVar.k;
                                    float f5 = cVar.m;
                                    float f6 = (f4 + f5) % 1.0f;
                                    float f7 = (cVar.l + f5) % 1.0f;
                                    if (gVar.f == null) {
                                        gVar.f = new PathMeasure();
                                    }
                                    gVar.f.setPath(gVar.a, r11);
                                    float length = gVar.f.getLength();
                                    float f8 = f6 * length;
                                    float f9 = f7 * length;
                                    path2.reset();
                                    if (f8 > f9) {
                                        gVar.f.getSegment(f8, length, path2, true);
                                        gVar.f.getSegment(0.0f, f9, path2, true);
                                    } else {
                                        gVar.f.getSegment(f8, f9, path2, true);
                                    }
                                    path2.rLineTo(0.0f, 0.0f);
                                }
                                gVar.f1553b.addPath(path2, gVar.f1554c);
                                c.h.e.c.a aVar = cVar.h;
                                if (aVar.a() || aVar.f975c != 0) {
                                    c.h.e.c.a aVar2 = cVar.h;
                                    if (gVar.f1556e == null) {
                                        Paint paint = new Paint(1);
                                        gVar.f1556e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    }
                                    Paint paint2 = gVar.f1556e;
                                    if (aVar2.a()) {
                                        Shader shader = aVar2.a;
                                        shader.setLocalMatrix(gVar.f1554c);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(cVar.j * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        paint2.setColor(h.a(aVar2.f975c, cVar.j));
                                    }
                                    paint2.setColorFilter(colorFilter);
                                    gVar.f1553b.setFillType(cVar.f1551c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(gVar.f1553b, paint2);
                                }
                                c.h.e.c.a aVar3 = cVar.f;
                                if (aVar3.a() || aVar3.f975c != 0) {
                                    c.h.e.c.a aVar4 = cVar.f;
                                    if (gVar.f1555d == null) {
                                        Paint paint3 = new Paint(1);
                                        gVar.f1555d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    }
                                    Paint paint4 = gVar.f1555d;
                                    Paint.Join join = cVar.o;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = cVar.n;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(cVar.p);
                                    if (aVar4.a()) {
                                        Shader shader2 = aVar4.a;
                                        shader2.setLocalMatrix(gVar.f1554c);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(cVar.i * 255.0f));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        paint4.setColor(h.a(aVar4.f975c, cVar.i));
                                    }
                                    paint4.setColorFilter(colorFilter);
                                    paint4.setStrokeWidth(cVar.g * fAbs * fMin);
                                    canvas.drawPath(gVar.f1553b, paint4);
                                }
                            }
                        }
                    }
                    i3++;
                    gVar2 = gVar;
                    r11 = 0;
                }
                gVar = gVar2;
                i3++;
                gVar2 = gVar;
                r11 = 0;
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.m;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.m = i;
        }
    }

    /* JADX INFO: renamed from: c.w.a.a.h$h, reason: collision with other inner class name */
    public static class C0051h extends Drawable.ConstantState {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f1557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f1558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f1559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1560e;
        public Bitmap f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public int i;
        public boolean j;
        public boolean k;
        public Paint l;

        public C0051h() {
            this.f1558c = null;
            this.f1559d = h.k;
            this.f1557b = new g();
        }

        public C0051h(C0051h c0051h) {
            this.f1558c = null;
            this.f1559d = h.k;
            if (c0051h != null) {
                this.a = c0051h.a;
                g gVar = new g(c0051h.f1557b);
                this.f1557b = gVar;
                if (c0051h.f1557b.f1556e != null) {
                    gVar.f1556e = new Paint(c0051h.f1557b.f1556e);
                }
                if (c0051h.f1557b.f1555d != null) {
                    this.f1557b.f1555d = new Paint(c0051h.f1557b.f1555d);
                }
                this.f1558c = c0051h.f1558c;
                this.f1559d = c0051h.f1559d;
                this.f1560e = c0051h.f1560e;
            }
        }

        public void a(int i, int i2) {
            this.f.eraseColor(0);
            Canvas canvas = new Canvas(this.f);
            g gVar = this.f1557b;
            gVar.a(gVar.h, g.q, canvas, i, i2, null);
        }

        public boolean a() {
            g gVar = this.f1557b;
            if (gVar.o == null) {
                gVar.o = Boolean.valueOf(gVar.h.a());
            }
            return gVar.o.booleanValue();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new h(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new h(this);
        }
    }

    public static class i extends Drawable.ConstantState {
        public final Drawable.ConstantState a;

        public i(Drawable.ConstantState constantState) {
            this.a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVar = new h();
            hVar.f1541b = (VectorDrawable) this.a.newDrawable();
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            h hVar = new h();
            hVar.f1541b = (VectorDrawable) this.a.newDrawable(resources);
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            h hVar = new h();
            hVar.f1541b = (VectorDrawable) this.a.newDrawable(resources, theme);
            return hVar;
        }
    }

    public h() {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f1542c = new C0051h();
    }

    public h(C0051h c0051h) {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f1542c = c0051h;
        this.f1543d = a(c0051h.f1558c, c0051h.f1559d);
    }

    public static int a(int i2, float f2) {
        return (i2 & 16777215) | (((int) (Color.alpha(i2) * f2)) << 24);
    }

    public static h a(Resources resources, int i2, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            h hVar = new h();
            hVar.f1541b = Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i2, theme) : resources.getDrawable(i2);
            new i(hVar.f1541b.getConstantState());
            return hVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i2);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return createFromXmlInner(resources, (XmlPullParser) xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    public static h createFromXmlInner(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        h hVar = new h();
        hVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return hVar;
    }

    public PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f1541b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.j);
        if (this.j.width() <= 0 || this.j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f1544e;
        if (colorFilter == null) {
            colorFilter = this.f1543d;
        }
        canvas.getMatrix(this.i);
        this.i.getValues(this.h);
        float fAbs = Math.abs(this.h[0]);
        float fAbs2 = Math.abs(this.h[4]);
        float fAbs3 = Math.abs(this.h[1]);
        float fAbs4 = Math.abs(this.h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.j.width() * fAbs);
        int iHeight = (int) (this.j.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.j;
        canvas.translate(rect.left, rect.top);
        if (Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && b.a.a.a.a.b((Drawable) this) == 1) {
            canvas.translate(this.j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.j.offsetTo(0, 0);
        C0051h c0051h = this.f1542c;
        Bitmap bitmap = c0051h.f;
        if (bitmap == null) {
            c0051h.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            c0051h.k = true;
        } else {
            if (!(iMin == bitmap.getWidth() && iMin2 == c0051h.f.getHeight())) {
                c0051h.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
                c0051h.k = true;
            }
        }
        if (this.g) {
            C0051h c0051h2 = this.f1542c;
            if (!(!c0051h2.k && c0051h2.g == c0051h2.f1558c && c0051h2.h == c0051h2.f1559d && c0051h2.j == c0051h2.f1560e && c0051h2.i == c0051h2.f1557b.getRootAlpha())) {
                this.f1542c.a(iMin, iMin2);
                C0051h c0051h3 = this.f1542c;
                c0051h3.g = c0051h3.f1558c;
                c0051h3.h = c0051h3.f1559d;
                c0051h3.i = c0051h3.f1557b.getRootAlpha();
                c0051h3.j = c0051h3.f1560e;
                c0051h3.k = false;
            }
        } else {
            this.f1542c.a(iMin, iMin2);
        }
        C0051h c0051h4 = this.f1542c;
        Rect rect2 = this.j;
        if ((c0051h4.f1557b.getRootAlpha() < 255) || colorFilter != null) {
            if (c0051h4.l == null) {
                Paint paint2 = new Paint();
                c0051h4.l = paint2;
                paint2.setFilterBitmap(true);
            }
            c0051h4.l.setAlpha(c0051h4.f1557b.getRootAlpha());
            c0051h4.l.setColorFilter(colorFilter);
            paint = c0051h4.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(c0051h4.f, (Rect) null, rect2, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f1541b;
        if (drawable == null) {
            return this.f1542c.f1557b.getRootAlpha();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f1542c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f1541b;
        if (drawable == null) {
            return this.f1544e;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f1541b != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f1541b.getConstantState());
        }
        this.f1542c.a = getChangingConfigurations();
        return this.f1542c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f1542c.f1557b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f1542c.f1557b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        ColorStateList colorStateListA;
        ArrayDeque arrayDeque;
        g gVar;
        c cVar;
        TypedArray typedArray;
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                drawable.inflate(resources, xmlPullParser, attributeSet, theme);
                return;
            } else {
                drawable.inflate(resources, xmlPullParser, attributeSet);
                return;
            }
        }
        C0051h c0051h = this.f1542c;
        c0051h.f1557b = new g();
        TypedArray typedArrayA = b.a.a.a.a.a(resources, theme, attributeSet, c.w.a.a.a.a);
        C0051h c0051h2 = this.f1542c;
        g gVar2 = c0051h2.f1557b;
        int iB = b.a.a.a.a.b(typedArrayA, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i2 = 3;
        if (iB == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (iB != 5) {
            if (iB != 9) {
                switch (iB) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c0051h2.f1559d = mode;
        if (b.a.a.a.a.a(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayA.getValue(1, typedValue);
            int i3 = typedValue.type;
            if (i3 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i3 < 28 || i3 > 31) {
                Resources resources2 = typedArrayA.getResources();
                try {
                    colorStateListA = b.a.a.a.a.a(resources2, resources2.getXml(typedArrayA.getResourceId(1, 0)), theme);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                    colorStateListA = null;
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        } else {
            colorStateListA = null;
        }
        if (colorStateListA != null) {
            c0051h2.f1558c = colorStateListA;
        }
        boolean z = c0051h2.f1560e;
        if (b.a.a.a.a.a(xmlPullParser, "autoMirrored")) {
            z = typedArrayA.getBoolean(5, z);
        }
        c0051h2.f1560e = z;
        gVar2.k = b.a.a.a.a.a(typedArrayA, xmlPullParser, "viewportWidth", 7, gVar2.k);
        float fA = b.a.a.a.a.a(typedArrayA, xmlPullParser, "viewportHeight", 8, gVar2.l);
        gVar2.l = fA;
        if (gVar2.k <= 0.0f) {
            throw new XmlPullParserException(typedArrayA.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fA <= 0.0f) {
            throw new XmlPullParserException(typedArrayA.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar2.i = typedArrayA.getDimension(3, gVar2.i);
        float dimension = typedArrayA.getDimension(2, gVar2.j);
        gVar2.j = dimension;
        if (gVar2.i <= 0.0f) {
            throw new XmlPullParserException(typedArrayA.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayA.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar2.setAlpha(b.a.a.a.a.a(typedArrayA, xmlPullParser, "alpha", 4, gVar2.getAlpha()));
        String string = typedArrayA.getString(0);
        if (string != null) {
            gVar2.n = string;
            gVar2.p.put(string, gVar2);
        }
        typedArrayA.recycle();
        c0051h.a = getChangingConfigurations();
        c0051h.k = true;
        C0051h c0051h3 = this.f1542c;
        g gVar3 = c0051h3.f1557b;
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.push(gVar3.h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        for (int i4 = 1; eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != i2); i4 = 1) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque2.peek();
                if ("path".equals(name)) {
                    c cVar2 = new c();
                    TypedArray typedArrayA2 = b.a.a.a.a.a(resources, theme, attributeSet, c.w.a.a.a.f1529c);
                    cVar2.f1545e = null;
                    if (b.a.a.a.a.a(xmlPullParser, "pathData")) {
                        String string2 = typedArrayA2.getString(0);
                        if (string2 != null) {
                            cVar2.f1550b = string2;
                        }
                        String string3 = typedArrayA2.getString(2);
                        if (string3 != null) {
                            cVar2.a = b.a.a.a.a.a(string3);
                        }
                        cVar = cVar2;
                        cVar.h = b.a.a.a.a.a(typedArrayA2, xmlPullParser, theme, "fillColor", 1, 0);
                        cVar.j = b.a.a.a.a.a(typedArrayA2, xmlPullParser, "fillAlpha", 12, cVar.j);
                        int iB2 = b.a.a.a.a.b(typedArrayA2, xmlPullParser, "strokeLineCap", 8, -1);
                        Paint.Cap cap = cVar.n;
                        if (iB2 == 0) {
                            cap = Paint.Cap.BUTT;
                        } else if (iB2 == 1) {
                            cap = Paint.Cap.ROUND;
                        } else if (iB2 == 2) {
                            cap = Paint.Cap.SQUARE;
                        }
                        cVar.n = cap;
                        int iB3 = b.a.a.a.a.b(typedArrayA2, xmlPullParser, "strokeLineJoin", 9, -1);
                        Paint.Join join = cVar.o;
                        if (iB3 == 0) {
                            join = Paint.Join.MITER;
                        } else if (iB3 == 1) {
                            join = Paint.Join.ROUND;
                        } else if (iB3 == 2) {
                            join = Paint.Join.BEVEL;
                        }
                        cVar.o = join;
                        cVar.p = b.a.a.a.a.a(typedArrayA2, xmlPullParser, "strokeMiterLimit", 10, cVar.p);
                        typedArray = typedArrayA2;
                        cVar.f = b.a.a.a.a.a(typedArrayA2, xmlPullParser, theme, "strokeColor", 3, 0);
                        cVar.i = b.a.a.a.a.a(typedArray, xmlPullParser, "strokeAlpha", 11, cVar.i);
                        cVar.g = b.a.a.a.a.a(typedArray, xmlPullParser, "strokeWidth", 4, cVar.g);
                        cVar.l = b.a.a.a.a.a(typedArray, xmlPullParser, "trimPathEnd", 6, cVar.l);
                        cVar.m = b.a.a.a.a.a(typedArray, xmlPullParser, "trimPathOffset", 7, cVar.m);
                        cVar.k = b.a.a.a.a.a(typedArray, xmlPullParser, "trimPathStart", 5, cVar.k);
                        cVar.f1551c = b.a.a.a.a.b(typedArray, xmlPullParser, "fillType", 13, cVar.f1551c);
                    } else {
                        typedArray = typedArrayA2;
                        cVar = cVar2;
                    }
                    typedArray.recycle();
                    dVar.f1546b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar = gVar3;
                        gVar.p.put(cVar.getPathName(), cVar);
                    } else {
                        gVar = gVar3;
                    }
                    c0051h3.a |= cVar.f1552d;
                    arrayDeque = arrayDeque2;
                    z2 = false;
                } else {
                    ArrayDeque arrayDeque3 = arrayDeque2;
                    gVar = gVar3;
                    depth = depth;
                    if ("clip-path".equals(name)) {
                        b bVar = new b();
                        if (b.a.a.a.a.a(xmlPullParser, "pathData")) {
                            TypedArray typedArrayA3 = b.a.a.a.a.a(resources, theme, attributeSet, c.w.a.a.a.f1530d);
                            String string4 = typedArrayA3.getString(0);
                            if (string4 != null) {
                                bVar.f1550b = string4;
                            }
                            String string5 = typedArrayA3.getString(1);
                            if (string5 != null) {
                                bVar.a = b.a.a.a.a.a(string5);
                            }
                            bVar.f1551c = b.a.a.a.a.b(typedArrayA3, xmlPullParser, "fillType", 2, 0);
                            typedArrayA3.recycle();
                        }
                        dVar.f1546b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.p.put(bVar.getPathName(), bVar);
                        }
                        c0051h3.a = bVar.f1552d | c0051h3.a;
                    } else if ("group".equals(name)) {
                        d dVar2 = new d();
                        TypedArray typedArrayA4 = b.a.a.a.a.a(resources, theme, attributeSet, c.w.a.a.a.f1528b);
                        dVar2.l = null;
                        dVar2.f1547c = b.a.a.a.a.a(typedArrayA4, xmlPullParser, "rotation", 5, dVar2.f1547c);
                        dVar2.f1548d = typedArrayA4.getFloat(1, dVar2.f1548d);
                        dVar2.f1549e = typedArrayA4.getFloat(2, dVar2.f1549e);
                        dVar2.f = b.a.a.a.a.a(typedArrayA4, xmlPullParser, "scaleX", 3, dVar2.f);
                        dVar2.g = b.a.a.a.a.a(typedArrayA4, xmlPullParser, "scaleY", 4, dVar2.g);
                        dVar2.h = b.a.a.a.a.a(typedArrayA4, xmlPullParser, "translateX", 6, dVar2.h);
                        dVar2.i = b.a.a.a.a.a(typedArrayA4, xmlPullParser, "translateY", 7, dVar2.i);
                        String string6 = typedArrayA4.getString(0);
                        if (string6 != null) {
                            dVar2.m = string6;
                        }
                        dVar2.b();
                        typedArrayA4.recycle();
                        dVar.f1546b.add(dVar2);
                        arrayDeque = arrayDeque3;
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            gVar.p.put(dVar2.getGroupName(), dVar2);
                        }
                        c0051h3.a = dVar2.k | c0051h3.a;
                    }
                    arrayDeque = arrayDeque3;
                }
            } else {
                arrayDeque = arrayDeque2;
                gVar = gVar3;
                depth = depth;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            gVar3 = gVar;
            arrayDeque2 = arrayDeque;
            depth = depth;
            i2 = 3;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.f1543d = a(c0051h.f1558c, c0051h.f1559d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f1541b;
        return drawable != null ? b.a.a.a.a.c(drawable) : this.f1542c.f1560e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0051h c0051h;
        ColorStateList colorStateList;
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((c0051h = this.f1542c) != null && (c0051h.a() || ((colorStateList = this.f1542c.f1558c) != null && colorStateList.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            this.f1542c = new C0051h(this.f1542c);
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        C0051h c0051h = this.f1542c;
        ColorStateList colorStateList = c0051h.f1558c;
        if (colorStateList != null && (mode = c0051h.f1559d) != null) {
            this.f1543d = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (c0051h.a()) {
            boolean zA = c0051h.f1557b.h.a(iArr);
            c0051h.k |= zA;
            if (zA) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f1542c.f1557b.getRootAlpha() != i2) {
            this.f1542c.f1557b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.a(drawable, z);
        } else {
            this.f1542c.f1560e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f1544e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTint(int i2) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.b(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.a(drawable, colorStateList);
            return;
        }
        C0051h c0051h = this.f1542c;
        if (c0051h.f1558c != colorStateList) {
            c0051h.f1558c = colorStateList;
            this.f1543d = a(colorStateList, c0051h.f1559d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, c.h.f.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            b.a.a.a.a.a(drawable, mode);
            return;
        }
        C0051h c0051h = this.f1542c;
        if (c0051h.f1559d != mode) {
            c0051h.f1559d = mode;
            this.f1543d = a(c0051h.f1558c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f1541b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f1541b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
