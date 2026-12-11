package c.h.e.c;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final Shader a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f975c;

    public a(Shader shader, ColorStateList colorStateList, int i) {
        this.a = shader;
        this.f974b = colorStateList;
        this.f975c = i;
    }

    public static a a(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        float f2;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        byte b2 = -1;
        int iHashCode = name.hashCode();
        if (iHashCode != 89650992) {
            if (iHashCode == 1191572447 && name.equals("selector")) {
                b2 = 0;
            }
        } else if (name.equals("gradient")) {
            b2 = 1;
        }
        if (b2 == 0) {
            ColorStateList colorStateListA = b.a.a.a.a.a(resources, xml, attributeSetAsAttributeSet, theme);
            return new a(null, colorStateListA, colorStateListA.getDefaultColor());
        }
        if (b2 != 1) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayA = b.a.a.a.a.a(resources, theme, attributeSetAsAttributeSet, c.h.c.GradientColor);
        float fA = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "startX", c.h.c.GradientColor_android_startX, 0.0f);
        float fA2 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "startY", c.h.c.GradientColor_android_startY, 0.0f);
        float fA3 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "endX", c.h.c.GradientColor_android_endX, 0.0f);
        float fA4 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "endY", c.h.c.GradientColor_android_endY, 0.0f);
        float fA5 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "centerX", c.h.c.GradientColor_android_centerX, 0.0f);
        float fA6 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "centerY", c.h.c.GradientColor_android_centerY, 0.0f);
        int iB = b.a.a.a.a.b(typedArrayA, xml, TransferTable.COLUMN_TYPE, c.h.c.GradientColor_android_type, 0);
        int iA = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "startColor", c.h.c.GradientColor_android_startColor, 0);
        boolean zA = b.a.a.a.a.a((XmlPullParser) xml, "centerColor");
        int iA2 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "centerColor", c.h.c.GradientColor_android_centerColor, 0);
        int iA3 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "endColor", c.h.c.GradientColor_android_endColor, 0);
        int iB2 = b.a.a.a.a.b(typedArrayA, xml, "tileMode", c.h.c.GradientColor_android_tileMode, 0);
        float fA7 = b.a.a.a.a.a(typedArrayA, (XmlPullParser) xml, "gradientRadius", c.h.c.GradientColor_android_gradientRadius, 0.0f);
        typedArrayA.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        Resources resources2 = resources;
        while (true) {
            int next2 = xml.next();
            f = fA3;
            if (next2 == 1) {
                f2 = fA2;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = fA2;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2) {
                if (depth2 > depth) {
                    resources2 = resources;
                } else if (xml.getName().equals("item")) {
                    TypedArray typedArrayA2 = b.a.a.a.a.a(resources2, theme, attributeSetAsAttributeSet, c.h.c.GradientColorItem);
                    boolean zHasValue = typedArrayA2.hasValue(c.h.c.GradientColorItem_android_color);
                    boolean zHasValue2 = typedArrayA2.hasValue(c.h.c.GradientColorItem_android_offset);
                    if (!zHasValue || !zHasValue2) {
                        throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                    }
                    int color = typedArrayA2.getColor(c.h.c.GradientColorItem_android_color, 0);
                    float f3 = typedArrayA2.getFloat(c.h.c.GradientColorItem_android_offset, 0.0f);
                    typedArrayA2.recycle();
                    arrayList2.add(Integer.valueOf(color));
                    arrayList.add(Float.valueOf(f3));
                    resources2 = resources;
                } else {
                    continue;
                }
            }
            fA3 = f;
            fA2 = f2;
        }
        f fVar = arrayList2.size() > 0 ? new f(arrayList2, arrayList) : null;
        if (fVar == null) {
            fVar = zA ? new f(iA, iA2, iA3) : new f(iA, iA3);
        }
        if (iB != 1) {
            if (iB != 2) {
                int[] iArr = fVar.a;
                float[] fArr = fVar.f982b;
                if (iB2 != 1) {
                    tileMode2 = iB2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(fA, f2, f, fA4, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(fA5, fA6, fVar.a, fVar.f982b);
            }
        } else {
            if (fA7 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = fVar.a;
            float[] fArr2 = fVar.f982b;
            if (iB2 != 1) {
                tileMode = iB2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(fA5, fA6, fA7, iArr2, fArr2, tileMode);
        }
        return new a(radialGradient, null, 0);
    }

    public boolean a() {
        return this.a != null;
    }

    public boolean a(int[] iArr) {
        if (b()) {
            ColorStateList colorStateList = this.f974b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f975c) {
                this.f975c = colorForState;
                return true;
            }
        }
        return false;
    }

    public boolean b() {
        ColorStateList colorStateList;
        return this.a == null && (colorStateList = this.f974b) != null && colorStateList.isStateful();
    }
}
