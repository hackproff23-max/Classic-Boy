package com.portableandroid.classicboy;

import android.content.Context;
import c.q.b;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.o0.c;
import d.c.a.s0.a;
import d.c.a.v0.g;
import d.c.a.v0.z;

/* JADX INFO: loaded from: classes.dex */
public class AppClassicboy extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f1693b;

    static {
        EmuFunctionJni.loadNativeLibName("classicboy");
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f1693b = getApplicationContext();
        g.a();
        a.a();
        EmuFunctionJni.CB17BB399E99C60C668149343F9076C278();
        c.s();
        d.c.a.m0.c.a().a(f1693b);
        if (a.a().f2599d) {
            z.a(UserPrefs.a(this));
        }
        EmuFunctionJni.sendBuildInfo(this, 0);
    }
}
