package d.c.a.s0;

import com.portableandroid.classicboy.AppClassicboy;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static a l;
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2600e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public a() {
        b bVar = new b(AppClassicboy.f1693b.getAssets(), "AppConfig.cfg");
        this.a = bVar.a("App", "AppScopedStorageEnabled", true);
        this.f2597b = bVar.a("Theme", "ThemeMainBottomBarEnabled", true);
        this.f2598c = bVar.a("Theme", "ThemeSettingsSwitchEnabled", true);
        this.h = bVar.a("Controller", "ControllerMogaAModeEnabled", true);
        this.i = bVar.a("Controller", "TouchMapTypeCustomEnabled", true);
        this.j = bVar.a("Controller", "TouchMapAutoLayoutEnabled", true);
        this.f2599d = bVar.a("Emulation", "EmuGameProcessEnabled", true);
        this.f2600e = bVar.a("Emulation", "EmuHighThreadPriorityEnabled", false);
        this.f = bVar.a("NET", "NetTestChannelEnabled", false);
        this.g = bVar.a("NET", "NetDebugEnabled", false);
        this.k = bVar.a("Misc", "MiscIntentRomMoveEnabled", false);
    }

    public static a a() {
        if (l == null) {
            l = new a();
        }
        return l;
    }
}
