package c.h.d;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public Context a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f970e;
    public PendingIntent f;
    public int g;
    public h i;
    public Bundle k;
    public String n;
    public boolean q;
    public Notification r;

    @Deprecated
    public ArrayList<String> s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<e> f967b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<e> f968c = new ArrayList<>();
    public boolean h = true;
    public boolean j = false;
    public int l = 0;
    public int m = 0;
    public int o = 0;
    public int p = 0;

    @Deprecated
    public g(Context context) {
        Notification notification = new Notification();
        this.r = notification;
        this.a = context;
        this.n = null;
        notification.when = System.currentTimeMillis();
        this.r.audioStreamType = -1;
        this.g = 0;
        this.s = new ArrayList<>();
        this.q = true;
    }

    public static CharSequence a(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public g a(h hVar) {
        if (this.i != hVar) {
            this.i = hVar;
            if (hVar != null && hVar.a != this) {
                hVar.a = this;
                a(hVar);
            }
        }
        return this;
    }
}
