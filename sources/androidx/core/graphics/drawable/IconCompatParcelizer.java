package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import c.x.a;
import c.x.b;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = aVar.a(iconCompat.a, 1);
        byte[] bArr = iconCompat.f179c;
        if (aVar.a(2)) {
            b bVar = (b) aVar;
            int i = bVar.f1564e.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                bVar.f1564e.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f179c = bArr;
        iconCompat.f180d = aVar.a(iconCompat.f180d, 3);
        iconCompat.f181e = aVar.a(iconCompat.f181e, 4);
        iconCompat.f = aVar.a(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) aVar.a(iconCompat.g, 6);
        String string = iconCompat.i;
        if (aVar.a(7)) {
            string = ((b) aVar).f1564e.readString();
        }
        iconCompat.i = string;
        iconCompat.h = PorterDuff.Mode.valueOf(string);
        switch (iconCompat.a) {
            case -1:
                parcelable = iconCompat.f180d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f178b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f180d;
                if (parcelable != null) {
                    iconCompat.f178b = parcelable;
                } else {
                    byte[] bArr3 = iconCompat.f179c;
                    iconCompat.f178b = bArr3;
                    iconCompat.a = 3;
                    iconCompat.f181e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                iconCompat.f178b = new String(iconCompat.f179c, Charset.forName("UTF-16"));
                return iconCompat;
            case 3:
                iconCompat.f178b = iconCompat.f179c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        if (aVar == null) {
            throw null;
        }
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
            case 1:
            case 5:
                iconCompat.f180d = (Parcelable) iconCompat.f178b;
                break;
            case 2:
                iconCompat.f179c = ((String) iconCompat.f178b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f179c = (byte[]) iconCompat.f178b;
                break;
            case 4:
            case 6:
                iconCompat.f179c = iconCompat.f178b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            aVar.b(i, 1);
        }
        byte[] bArr = iconCompat.f179c;
        if (bArr != null) {
            aVar.b(2);
            b bVar = (b) aVar;
            if (bArr != null) {
                bVar.f1564e.writeInt(bArr.length);
                bVar.f1564e.writeByteArray(bArr);
            } else {
                bVar.f1564e.writeInt(-1);
            }
        }
        Parcelable parcelable = iconCompat.f180d;
        if (parcelable != null) {
            aVar.b(parcelable, 3);
        }
        int i2 = iconCompat.f181e;
        if (i2 != 0) {
            aVar.b(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            aVar.b(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            aVar.b(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            aVar.b(7);
            ((b) aVar).f1564e.writeString(str);
        }
    }
}
