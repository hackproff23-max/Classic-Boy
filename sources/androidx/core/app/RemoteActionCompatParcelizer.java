package androidx.core.app;

import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import c.x.a;
import c.x.b;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object objC = remoteActionCompat.a;
        if (aVar.a(1)) {
            objC = aVar.c();
        }
        remoteActionCompat.a = (IconCompat) objC;
        remoteActionCompat.f169b = aVar.a(remoteActionCompat.f169b, 2);
        remoteActionCompat.f170c = aVar.a(remoteActionCompat.f170c, 3);
        remoteActionCompat.f171d = (PendingIntent) aVar.a(remoteActionCompat.f171d, 4);
        remoteActionCompat.f172e = aVar.a(remoteActionCompat.f172e, 5);
        remoteActionCompat.f = aVar.a(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        if (aVar == null) {
            throw null;
        }
        IconCompat iconCompat = remoteActionCompat.a;
        aVar.b(1);
        aVar.a(iconCompat);
        CharSequence charSequence = remoteActionCompat.f169b;
        aVar.b(2);
        b bVar = (b) aVar;
        TextUtils.writeToParcel(charSequence, bVar.f1564e, 0);
        CharSequence charSequence2 = remoteActionCompat.f170c;
        aVar.b(3);
        TextUtils.writeToParcel(charSequence2, bVar.f1564e, 0);
        aVar.b(remoteActionCompat.f171d, 4);
        boolean z = remoteActionCompat.f172e;
        aVar.b(5);
        bVar.f1564e.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        aVar.b(6);
        bVar.f1564e.writeInt(z2 ? 1 : 0);
    }
}
