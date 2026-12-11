package c.r;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public Context a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f1370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences.Editor f1371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1372e;
    public String f;
    public int g;
    public PreferenceScreen i;
    public c j;
    public a k;
    public b l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1369b = 0;
    public int h = 0;

    public interface a {
        void a(Preference preference);
    }

    public interface b {
        void a(PreferenceScreen preferenceScreen);
    }

    public interface c {
        boolean b(Preference preference);
    }

    public j(Context context) {
        this.a = context;
        a(b(context));
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences(b(context), 0);
    }

    public static void a(Context context, int i, boolean z) {
        String strB = b(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("_has_set_default_values", 0);
        if (z || !sharedPreferences.getBoolean("_has_set_default_values", false)) {
            j jVar = new j(context);
            jVar.f = strB;
            jVar.f1370c = null;
            jVar.g = 0;
            jVar.f1370c = null;
            jVar.a(context, i, (PreferenceScreen) null);
            d.a.a.a.a.a(sharedPreferences, "_has_set_default_values", true);
        }
    }

    public static String b(Context context) {
        return context.getPackageName() + "_preferences";
    }

    public SharedPreferences.Editor a() {
        if (!this.f1372e) {
            return c().edit();
        }
        if (this.f1371d == null) {
            this.f1371d = c().edit();
        }
        return this.f1371d;
    }

    public PreferenceScreen a(Context context, int i, PreferenceScreen preferenceScreen) {
        this.f1372e = true;
        i iVar = new i(context, this);
        XmlResourceParser xml = iVar.a.getResources().getXml(i);
        try {
            Preference preferenceA = iVar.a(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceA;
            preferenceScreen2.a(this);
            SharedPreferences.Editor editor = this.f1371d;
            if (editor != null) {
                editor.apply();
            }
            this.f1372e = false;
            return preferenceScreen2;
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public void a(String str) {
        this.f = str;
        this.f1370c = null;
    }

    public long b() {
        long j;
        synchronized (this) {
            j = this.f1369b;
            this.f1369b = 1 + j;
        }
        return j;
    }

    public SharedPreferences c() {
        if (this.f1370c == null) {
            this.f1370c = (this.h != 1 ? this.a : c.h.e.a.a(this.a)).getSharedPreferences(this.f, this.g);
        }
        return this.f1370c;
    }
}
