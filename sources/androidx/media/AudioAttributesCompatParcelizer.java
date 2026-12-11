package androidx.media;

import c.x.a;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Object objC = audioAttributesCompat.a;
        if (aVar.a(1)) {
            objC = aVar.c();
        }
        audioAttributesCompat.a = (c.p.a) objC;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        if (aVar == null) {
            throw null;
        }
        c.p.a aVar2 = audioAttributesCompat.a;
        aVar.b(1);
        aVar.a(aVar2);
    }
}
