package com.portableandroid.classicboy.controllers;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import c.b.k.j;
import com.bda.controller.Controller;
import com.bda.controller.ControllerListener;
import com.bda.controller.StateEvent;
import com.portableandroid.classicboy.LogActivity;
import com.portableandroid.classicboy.R;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.b.a.a.b.l.o;
import d.c.a.l0.b;
import d.c.a.s0.a;
import d.c.a.v0.a0;
import d.c.a.v0.z;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class InputDebugActivity extends j implements ControllerListener {
    public a q;
    public TextView s;
    public TextView t;
    public StringBuilder u;
    public StringBuilder v;
    public AppData r = null;
    public int w = 0;
    public Controller x = null;

    public static String d(int i) {
        String strA = d.c.a.l0.m.a.a(i);
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(i));
        sb.append(strA == null ? "" : d.a.a.a.a.a(" (", strA, ")"));
        return sb.toString();
    }

    @TargetApi(16)
    public final void a(MotionEvent motionEvent) {
        StringBuilder sbA = d.a.a.a.a.a("MotionEvent:", "\nDevice: ");
        sbA.append(d(motionEvent.getDeviceId()));
        String string = sbA.toString();
        InputDevice device = motionEvent.getDevice();
        if (AppData.H && device != null) {
            StringBuilder sbA2 = d.a.a.a.a.a(string, "\nDes: ");
            sbA2.append(device.getDescriptor());
            string = sbA2.toString();
        }
        StringBuilder sbA3 = d.a.a.a.a.a(string, "\nAction: ");
        sbA3.append(o.a(motionEvent.getAction(), true));
        String string2 = sbA3.toString();
        if (AppData.C && device != null) {
            for (InputDevice.MotionRange motionRange : o.a(device)) {
                if (AppData.E) {
                    int axis = motionRange.getAxis();
                    String strAxisToString = MotionEvent.axisToString(axis);
                    String lowerCase = o.b(motionRange.getSource()).toLowerCase(Locale.US);
                    float axisValue = motionEvent.getAxisValue(axis);
                    StringBuilder sbA4 = d.a.a.a.a.a(string2);
                    sbA4.append(String.format("\n%s (%s): %+.2f", strAxisToString, lowerCase, Float.valueOf(axisValue)));
                    string2 = sbA4.toString();
                }
            }
        }
        this.v.append("\n\n" + string2);
        if (this.v.length() > 10000) {
            StringBuilder sb = this.v;
            sb.delete(0, sb.length() - 10000);
        }
        this.t.setText(string2);
    }

    @Override // c.b.k.j, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (z.a()) {
            context = z.a(context);
        }
        super.attachBaseContext(context);
    }

    @TargetApi(16)
    public final void b(KeyEvent keyEvent) {
        InputDevice device;
        int keyCode = keyEvent.getKeyCode();
        StringBuilder sbA = d.a.a.a.a.a("KeyEvent:", "\nDevice: ");
        sbA.append(d(keyEvent.getDeviceId()));
        String string = sbA.toString();
        if (AppData.H && (device = InputDevice.getDevice(keyEvent.getDeviceId())) != null) {
            StringBuilder sbA2 = d.a.a.a.a.a(string, "\nDes: ");
            sbA2.append(device.getDescriptor());
            StringBuilder sbA3 = d.a.a.a.a.a(sbA2.toString(), "\nVibrator: ");
            sbA3.append(device.getVibrator().hasVibrator());
            string = sbA3.toString();
        }
        StringBuilder sbA4 = d.a.a.a.a.a(string, "\nAction: ");
        sbA4.append(o.a(keyEvent.getAction(), false));
        String string2 = sbA4.toString() + "\nKeyCode: " + keyCode;
        if (AppData.E) {
            StringBuilder sbA5 = d.a.a.a.a.a(string2, "\n");
            sbA5.append(KeyEvent.keyCodeToString(keyCode));
            string2 = sbA5.toString();
        }
        this.u.append("\n\n" + string2);
        if (this.u.length() > 10000) {
            StringBuilder sb = this.u;
            sb.delete(0, sb.length() - 10000);
        }
        this.s.setText(string2);
    }

    @Override // c.b.k.j, c.h.d.d, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (b.f2414c && (keyEvent = b.a(keyEvent)) == null) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void onButtonClearClick(View view) {
        this.u.setLength(0);
        this.v.setLength(0);
        this.s.setText(getString(R.string.controllerDebug_keyText));
        this.t.setText(getString(R.string.controllerDebug_motionText));
    }

    public void onButtonExitClick(View view) {
        finish();
    }

    public void onButtonLogClick(View view) {
        String string = "";
        if (this.u.length() != 0) {
            StringBuilder sbA = d.a.a.a.a.a("", "====================\nKey events\n====================\n");
            sbA.append(this.u.toString());
            string = sbA.toString();
        }
        if (this.v.length() != 0) {
            if (this.u.length() != 0) {
                string = d.a.a.a.a.b(string, "\n\n");
            }
            StringBuilder sbA2 = d.a.a.a.a.a(string, "====================\nMotion events\n====================\n");
            sbA2.append(this.v.toString());
            string = sbA2.toString();
        }
        Intent intent = new Intent(this, (Class<?>) LogActivity.class);
        intent.putExtra("controllerLog", string);
        startActivity(intent);
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppData appData = new AppData(this);
        this.r = appData;
        new UserPrefs(this, appData);
        this.q = a.a();
        this.u = new StringBuilder();
        this.v = new StringBuilder();
        setContentView(R.layout.controller_debug_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            a(toolbar);
            c.b.k.a aVarI = i();
            aVarI.c(true);
            aVarI.d(true);
        }
        this.s = (TextView) findViewById(R.id.TextViewKeyEvents);
        this.t = (TextView) findViewById(R.id.TextViewMotionEvents);
        if (this.q.h) {
            Controller controller = Controller.getInstance(this);
            this.x = controller;
            o.a(controller, (Context) this);
            Controller controller2 = this.x;
            if (controller2 != null) {
                controller2.setListener(this, new Handler());
            }
        }
        b.a(this);
        if (bundle != null) {
            this.u.append(bundle.getString("keyEventMessage"));
            this.v.append(bundle.getString("motionEventMessage"));
        }
        getWindow().setFlags(128, 128);
    }

    @Override // c.b.k.j, c.k.d.e, android.app.Activity
    public void onDestroy() {
        Controller controller = this.x;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    @TargetApi(12)
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        a(motionEvent);
        return true;
    }

    @Override // c.b.k.j, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        b(keyEvent);
        return true;
    }

    @Override // com.bda.controller.ControllerListener
    @TargetApi(12)
    public void onKeyEvent(com.bda.controller.KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        StringBuilder sbA = d.a.a.a.a.a("KeyEvent:", "\nDevice: ");
        sbA.append(d(keyEvent.getControllerId() + 1000));
        StringBuilder sbA2 = d.a.a.a.a.a(sbA.toString(), "\nAction: ");
        sbA2.append(o.a(keyEvent.getAction(), false));
        String string = sbA2.toString() + "\nKeyCode: " + keyCode;
        if (AppData.E) {
            StringBuilder sbA3 = d.a.a.a.a.a(string, "\n");
            sbA3.append(KeyEvent.keyCodeToString(keyCode));
            string = sbA3.toString();
        }
        this.u.append("\n\n" + string);
        if (this.u.length() > 10000) {
            StringBuilder sb = this.u;
            sb.delete(0, sb.length() - 10000);
        }
        this.s.setText(string);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        b(keyEvent);
        if (i == 4) {
            int i2 = this.w;
            int i3 = i2 + 1;
            this.w = i3;
            if (i2 >= 2) {
                finish();
            } else {
                this.w = i3 + 1;
                a0.a(this, getString(R.string.toast_backExitPrompt, new Object[0]));
            }
        } else {
            this.w = 0;
        }
        return true;
    }

    @Override // com.bda.controller.ControllerListener
    public void onMotionEvent(com.bda.controller.MotionEvent motionEvent) {
        StringBuilder sbA = d.a.a.a.a.a("MotionEvent:", "\nDevice: ");
        sbA.append(d(motionEvent.getControllerId() + 1000));
        StringBuilder sbA2 = d.a.a.a.a.a(d.a.a.a.a.b(sbA.toString(), "\nAction: MOGA MOTION"));
        sbA2.append(String.format("\nAXIS_X: %+.2f", Float.valueOf(motionEvent.getAxisValue(0))));
        StringBuilder sbA3 = d.a.a.a.a.a(sbA2.toString());
        sbA3.append(String.format("\nAXIS_Y: %+.2f", Float.valueOf(motionEvent.getAxisValue(1))));
        StringBuilder sbA4 = d.a.a.a.a.a(sbA3.toString());
        sbA4.append(String.format("\nAXIS_Z: %+.2f", Float.valueOf(motionEvent.getAxisValue(11))));
        StringBuilder sbA5 = d.a.a.a.a.a(sbA4.toString());
        sbA5.append(String.format("\nAXIS_RZ: %+.2f", Float.valueOf(motionEvent.getAxisValue(14))));
        StringBuilder sbA6 = d.a.a.a.a.a(sbA5.toString());
        sbA6.append(String.format("\nAXIS_LTRIGGER: %+.2f", Float.valueOf(motionEvent.getAxisValue(17))));
        StringBuilder sbA7 = d.a.a.a.a.a(sbA6.toString());
        sbA7.append(String.format("\nAXIS_RTRIGGER: %+.2f", Float.valueOf(motionEvent.getAxisValue(18))));
        String string = sbA7.toString();
        this.v.append("\n\n" + string);
        if (this.v.length() > 10000) {
            StringBuilder sb = this.v;
            sb.delete(0, sb.length() - 10000);
        }
        this.t.setText(string);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        this.f.a();
        return true;
    }

    @Override // c.k.d.e, android.app.Activity
    public void onPause() {
        super.onPause();
        Controller controller = this.x;
        if (controller != null) {
            controller.onPause();
        }
    }

    @Override // c.k.d.e, android.app.Activity
    public void onResume() {
        super.onResume();
        Controller controller = this.x;
        if (controller != null) {
            controller.onResume();
        }
    }

    @Override // c.b.k.j, c.k.d.e, androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("keyEventMessage", this.u.toString());
        bundle.putString("motionEventMessage", this.v.toString());
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bda.controller.ControllerListener
    public void onStateEvent(StateEvent stateEvent) {
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a(motionEvent);
        return true;
    }
}
