package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import d.a.a.a.a;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f181e;
    public int f;
    public ColorStateList g;
    public PorterDuff.Mode h;
    public String i;

    public IconCompat() {
        this.a = -1;
        this.f179c = null;
        this.f180d = null;
        this.f181e = 0;
        this.f = 0;
        this.g = null;
        this.h = j;
        this.i = null;
    }

    public IconCompat(int i) {
        this.a = -1;
        this.f179c = null;
        this.f180d = null;
        this.f181e = 0;
        this.f = 0;
        this.g = null;
        this.h = j;
        this.i = null;
        this.a = i;
    }

    public static Bitmap a(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2, (-(bitmap.getHeight() - iMin)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat a(Resources resources, String str, int i) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        }
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f181e = i;
        if (resources != null) {
            try {
                iconCompat.f178b = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f178b = str;
        }
        return iconCompat;
    }

    public int a() {
        int i;
        if (this.a != -1 || (i = Build.VERSION.SDK_INT) < 23) {
            if (this.a == 2) {
                return this.f181e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        Icon icon = (Icon) this.f178b;
        if (i >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        }
    }

    public String b() {
        int i;
        if (this.a != -1 || (i = Build.VERSION.SDK_INT) < 23) {
            if (this.a == 2) {
                return ((String) this.f178b).split(":", -1)[0];
            }
            throw new IllegalStateException("called getResPackage() on " + this);
        }
        Icon icon = (Icon) this.f178b;
        if (i >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        }
    }

    public Uri c() {
        int i;
        if (this.a == -1 && (i = Build.VERSION.SDK_INT) >= 23) {
            Icon icon = (Icon) this.f178b;
            if (i >= 28) {
                return icon.getUri();
            }
            try {
                return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                Log.e("IconCompat", "Unable to get icon uri", e2);
                return null;
            }
        }
        int i2 = this.a;
        if (i2 == 4 || i2 == 6) {
            return Uri.parse((String) this.f178b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    @Deprecated
    public Icon d() {
        Bitmap bitmapA;
        Icon iconCreateWithResource;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        switch (this.a) {
            case -1:
                return (Icon) this.f178b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                bitmapA = (Bitmap) this.f178b;
                iconCreateWithResource = Icon.createWithBitmap(bitmapA);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode == j) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case 2:
                iconCreateWithResource = Icon.createWithResource(b(), this.f181e);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode == j) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case 3:
                iconCreateWithResource = Icon.createWithData((byte[]) this.f178b, this.f181e, this.f);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode == j) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case 4:
                iconCreateWithResource = Icon.createWithContentUri((String) this.f178b);
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode == j) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case 5:
                if (Build.VERSION.SDK_INT >= 26) {
                    iconCreateWithResource = Icon.createWithAdaptiveBitmap((Bitmap) this.f178b);
                } else {
                    bitmapA = a((Bitmap) this.f178b, false);
                    iconCreateWithResource = Icon.createWithBitmap(bitmapA);
                }
                colorStateList = this.g;
                if (colorStateList != null) {
                    iconCreateWithResource.setTintList(colorStateList);
                }
                mode = this.h;
                if (mode == j) {
                    return iconCreateWithResource;
                }
                iconCreateWithResource.setTintMode(mode);
                return iconCreateWithResource;
            case 6:
                StringBuilder sbA = a.a("Context is required to resolve the file uri of the icon: ");
                sbA.append(c());
                throw new IllegalArgumentException(sbA.toString());
        }
    }

    public String toString() {
        String str;
        int height;
        if (this.a == -1) {
            return String.valueOf(this.f178b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f178b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f178b).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(b());
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(a())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f181e);
                if (this.f != 0) {
                    sb.append(" off=");
                    height = this.f;
                    sb.append(height);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f178b);
                break;
        }
        if (this.g != null) {
            sb.append(" tint=");
            sb.append(this.g);
        }
        if (this.h != j) {
            sb.append(" mode=");
            sb.append(this.h);
        }
        sb.append(")");
        return sb.toString();
    }
}
