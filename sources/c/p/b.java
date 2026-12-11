package c.p;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class b implements a {
    public AudioAttributes a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1340b = -1;

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.a.equals(((b) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("AudioAttributesCompat: audioattributes=");
        sbA.append(this.a);
        return sbA.toString();
    }
}
