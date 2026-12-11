package com.hm.speedremoveads;

import OooO00o.OooO00o;
import OooO0OO.OooO0o;
import android.os.Handler;
import android.os.HandlerThread;
import com.portableandroid.classicboy.AppClassicboy;

/* JADX INFO: loaded from: classes2.dex */
public class RMApplication extends AppClassicboy {
    @Override // com.portableandroid.classicboy.AppClassicboy, android.app.Application
    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread(OooO00o.OooO0OO("lWeOr2U=\n", "9g/rzA7EICo=\n"));
        handlerThread.start();
        new Handler(handlerThread.getLooper()).postDelayed(new OooO0o(this, 0), 1000L);
        registerActivityLifecycleCallbacks(new OooO0OO.OooO00o());
    }
}
