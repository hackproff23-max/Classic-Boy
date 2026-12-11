package com.portableandroid.classicboy;

import android.os.Bundle;
import d.c.a.v0.g;

/* JADX INFO: loaded from: classes.dex */
public class GameProActivity extends GameActivity {
    @Override // com.portableandroid.classicboy.GameActivity, c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        g.a();
        this.K = true;
        super.onCreate(bundle);
    }

    @Override // com.portableandroid.classicboy.GameActivity, c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        g.a();
        super.onDestroy();
    }

    @Override // com.portableandroid.classicboy.GameActivity, c.k.d.e, android.app.Activity
    public void onPause() {
        g.a();
        super.onPause();
    }

    @Override // com.portableandroid.classicboy.GameActivity, c.k.d.e, android.app.Activity
    public void onResume() {
        g.a();
        super.onResume();
    }

    @Override // com.portableandroid.classicboy.GameActivity, c.b.k.j, c.k.d.e, android.app.Activity
    public void onStop() {
        g.a();
        super.onStop();
    }
}
