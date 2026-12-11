package androidx.media;

import c.p.c;
import c.x.a;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static c read(a aVar) {
        c cVar = new c();
        cVar.a = aVar.a(cVar.a, 1);
        cVar.f1341b = aVar.a(cVar.f1341b, 2);
        cVar.f1342c = aVar.a(cVar.f1342c, 3);
        cVar.f1343d = aVar.a(cVar.f1343d, 4);
        return cVar;
    }

    public static void write(c cVar, a aVar) {
        if (aVar == null) {
            throw null;
        }
        aVar.b(cVar.a, 1);
        aVar.b(cVar.f1341b, 2);
        aVar.b(cVar.f1342c, 3);
        aVar.b(cVar.f1343d, 4);
    }
}
