package androidx.media;

import android.media.AudioAttributes;
import c.p.b;
import c.x.a;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static b read(a aVar) {
        b bVar = new b();
        bVar.a = (AudioAttributes) aVar.a(bVar.a, 1);
        bVar.f1340b = aVar.a(bVar.f1340b, 2);
        return bVar;
    }

    public static void write(b bVar, a aVar) {
        if (aVar == null) {
            throw null;
        }
        aVar.b(bVar.a, 1);
        aVar.b(bVar.f1340b, 2);
    }
}
