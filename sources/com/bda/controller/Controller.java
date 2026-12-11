package com.bda.controller;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class Controller {
    public static final int ACTION_CONNECTED = 1;
    public static final int ACTION_CONNECTING = 2;
    public static final int ACTION_DISCONNECTED = 0;
    public static final int ACTION_DOWN = 0;
    public static final int ACTION_FALSE = 0;
    public static final int ACTION_TRUE = 1;
    public static final int ACTION_UP = 1;
    public static final int ACTION_VERSION_MOGA = 0;
    public static final int ACTION_VERSION_MOGAPRO = 1;
    public static final int AXIS_LTRIGGER = 17;
    public static final int AXIS_RTRIGGER = 18;
    public static final int AXIS_RZ = 14;
    public static final int AXIS_X = 0;
    public static final int AXIS_Y = 1;
    public static final int AXIS_Z = 11;
    public static final int CONTROLLER_ID = 1;
    public static final int INFO_ACTIVE_DEVICE_COUNT = 2;
    public static final int INFO_KNOWN_DEVICE_COUNT = 1;
    public static final int INFO_UNKNOWN = 0;
    public static final int KEYCODE_BUTTON_A = 96;
    public static final int KEYCODE_BUTTON_B = 97;
    public static final int KEYCODE_BUTTON_L1 = 102;
    public static final int KEYCODE_BUTTON_L2 = 104;
    public static final int KEYCODE_BUTTON_R1 = 103;
    public static final int KEYCODE_BUTTON_R2 = 105;
    public static final int KEYCODE_BUTTON_SELECT = 109;
    public static final int KEYCODE_BUTTON_START = 108;
    public static final int KEYCODE_BUTTON_THUMBL = 106;
    public static final int KEYCODE_BUTTON_THUMBR = 107;
    public static final int KEYCODE_BUTTON_X = 99;
    public static final int KEYCODE_BUTTON_Y = 100;
    public static final int KEYCODE_DPAD_DOWN = 20;
    public static final int KEYCODE_DPAD_LEFT = 21;
    public static final int KEYCODE_DPAD_RIGHT = 22;
    public static final int KEYCODE_DPAD_UP = 19;
    public static final int KEYCODE_UNKNOWN = 0;
    public static final int LEGACY_KEYCODE_BUTTON_X = 98;
    public static final int LEGACY_KEYCODE_BUTTON_Y = 99;
    public static final int STATE_CONNECTION = 1;
    public static final int STATE_CURRENT_PRODUCT_VERSION = 4;
    public static final int STATE_POWER_LOW = 2;

    @Deprecated
    public static final int STATE_SELECTED_VERSION = 4;
    public static final int STATE_SUPPORTED_PRODUCT_VERSION = 3;

    @Deprecated
    public static final int STATE_SUPPORTED_VERSION = 3;
    public static final int STATE_UNKNOWN = 0;
    public final Context mContext;
    public boolean mIsBound = false;
    public IControllerService mService = null;
    public final IControllerListener.Stub mListenerStub = new IControllerListenerStub();
    public final IControllerMonitor.Stub mMonitorStub = new IControllerMonitorStub();
    public final ServiceConnection mServiceConnection = new ServiceConnection();
    public int mActivityEvent = 6;
    public Handler mHandler = null;
    public ControllerListener mListener = null;
    public ControllerMonitor mMonitor = null;

    public class IControllerListenerStub extends IControllerListener.Stub {
        public IControllerListenerStub() {
        }

        @Override // com.bda.controller.IControllerListener
        public void onKeyEvent(KeyEvent keyEvent) {
            if (keyEvent.getControllerId() == 1) {
                Controller controller = Controller.this;
                if (controller.mListener != null) {
                    KeyRunnable keyRunnable = controller.new KeyRunnable(keyEvent);
                    Handler handler = Controller.this.mHandler;
                    if (handler != null) {
                        handler.post(keyRunnable);
                    } else {
                        keyRunnable.run();
                    }
                }
            }
        }

        @Override // com.bda.controller.IControllerListener
        public void onMotionEvent(MotionEvent motionEvent) {
            if (motionEvent.getControllerId() == 1) {
                Controller controller = Controller.this;
                if (controller.mListener != null) {
                    MotionRunnable motionRunnable = controller.new MotionRunnable(motionEvent);
                    Handler handler = Controller.this.mHandler;
                    if (handler != null) {
                        handler.post(motionRunnable);
                    } else {
                        motionRunnable.run();
                    }
                }
            }
        }

        @Override // com.bda.controller.IControllerListener
        public void onStateEvent(StateEvent stateEvent) {
            if (stateEvent.getControllerId() == 1) {
                Controller controller = Controller.this;
                if (controller.mListener != null) {
                    StateRunnable stateRunnable = controller.new StateRunnable(stateEvent);
                    Handler handler = Controller.this.mHandler;
                    if (handler != null) {
                        handler.post(stateRunnable);
                    } else {
                        stateRunnable.run();
                    }
                }
            }
        }
    }

    public class IControllerMonitorStub extends IControllerMonitor.Stub {
        public IControllerMonitorStub() {
        }

        @Override // com.bda.controller.IControllerMonitor
        public void onLog(int i, int i2, String str) {
            ControllerMonitor controllerMonitor = Controller.this.mMonitor;
            if (controllerMonitor != null) {
                controllerMonitor.onLog(i, i2, str);
            }
        }
    }

    public class KeyRunnable implements Runnable {
        public final KeyEvent mEvent;

        public KeyRunnable(KeyEvent keyEvent) {
            this.mEvent = keyEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerListener controllerListener = Controller.this.mListener;
            if (controllerListener != null) {
                controllerListener.onKeyEvent(this.mEvent);
            }
        }
    }

    public class MotionRunnable implements Runnable {
        public final MotionEvent mEvent;

        public MotionRunnable(MotionEvent motionEvent) {
            this.mEvent = motionEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerListener controllerListener = Controller.this.mListener;
            if (controllerListener != null) {
                controllerListener.onMotionEvent(this.mEvent);
            }
        }
    }

    public class ServiceConnection implements android.content.ServiceConnection {
        public ServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Controller.this.mService = IControllerService.Stub.asInterface(iBinder);
            Controller.this.registerListener();
            Controller.this.registerMonitor();
            Controller controller = Controller.this;
            if (controller.mActivityEvent == 5) {
                controller.sendMessage(1, 5);
                Controller.this.sendMessage(1, 7);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Controller.this.mService = null;
        }
    }

    public class StateRunnable implements Runnable {
        public final StateEvent mEvent;

        public StateRunnable(StateEvent stateEvent) {
            this.mEvent = stateEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerListener controllerListener = Controller.this.mListener;
            if (controllerListener != null) {
                controllerListener.onStateEvent(this.mEvent);
            }
        }
    }

    public Controller(Context context) {
        this.mContext = context;
    }

    public static final Controller getInstance(Context context) {
        return new Controller(context);
    }

    public void allowNewConnections() {
        IControllerService iControllerService = this.mService;
        if (iControllerService != null) {
            try {
                iControllerService.allowNewConnections();
            } catch (RemoteException unused) {
            }
        }
    }

    public void disallowNewConnections() {
        IControllerService iControllerService = this.mService;
        if (iControllerService != null) {
            try {
                iControllerService.disallowNewConnections();
            } catch (RemoteException unused) {
            }
        }
    }

    public final void exit() {
        setListener(null, null);
        setMonitor(null);
        if (this.mIsBound) {
            this.mContext.unbindService(this.mServiceConnection);
            this.mIsBound = false;
        }
    }

    public final float getAxisValue(int i) {
        IControllerService iControllerService = this.mService;
        if (iControllerService == null) {
            return 0.0f;
        }
        try {
            return iControllerService.getAxisValue(1, i);
        } catch (RemoteException unused) {
            return 0.0f;
        }
    }

    public final int getInfo(int i) {
        IControllerService iControllerService = this.mService;
        if (iControllerService == null) {
            return 0;
        }
        try {
            return iControllerService.getInfo(i);
        } catch (RemoteException unused) {
            return 0;
        }
    }

    public final int getKeyCode(int i) {
        IControllerService iControllerService = this.mService;
        if (iControllerService != null) {
            try {
                return iControllerService.getKeyCode2(1, i);
            } catch (RemoteException unused) {
                if (i == 99) {
                    i = 98;
                } else if (i == 100) {
                    i = 99;
                }
                try {
                    return this.mService.getKeyCode(1, i);
                } catch (RemoteException unused2) {
                }
            }
        }
        return 1;
    }

    public final int getState(int i) {
        IControllerService iControllerService = this.mService;
        if (iControllerService == null) {
            return 0;
        }
        try {
            return iControllerService.getState(1, i);
        } catch (RemoteException unused) {
            return 0;
        }
    }

    public final boolean init() {
        if (!this.mIsBound) {
            Intent intent = new Intent(IControllerService.class.getName());
            this.mContext.startService(intent);
            this.mContext.bindService(intent, this.mServiceConnection, 1);
            this.mIsBound = true;
        }
        return this.mIsBound;
    }

    public void isAllowingNewConnections() {
        IControllerService iControllerService = this.mService;
        if (iControllerService != null) {
            try {
                iControllerService.isAllowingNewConnections();
            } catch (RemoteException unused) {
            }
        }
    }

    public final void onPause() {
        this.mActivityEvent = 6;
        sendMessage(1, 6);
        registerListener();
    }

    public final void onResume() {
        this.mActivityEvent = 5;
        sendMessage(1, 5);
        registerListener();
    }

    public void registerListener() {
        IControllerService iControllerService;
        if (this.mListener == null || (iControllerService = this.mService) == null) {
            return;
        }
        try {
            try {
                iControllerService.registerListener2(this.mListenerStub, this.mActivityEvent);
            } catch (RemoteException unused) {
                this.mService.registerListener(this.mListenerStub, this.mActivityEvent);
            }
        } catch (RemoteException unused2) {
        }
    }

    public void registerMonitor() {
        IControllerService iControllerService;
        if (this.mMonitor == null || (iControllerService = this.mService) == null) {
            return;
        }
        try {
            iControllerService.registerMonitor(this.mMonitorStub, this.mActivityEvent);
        } catch (RemoteException unused) {
        }
    }

    public void sendMessage(int i, int i2) {
        IControllerService iControllerService = this.mService;
        if (iControllerService != null) {
            try {
                iControllerService.sendMessage(i, i2);
            } catch (RemoteException unused) {
            }
        }
    }

    public final void setListener(ControllerListener controllerListener, Handler handler) {
        unregisterListener();
        this.mListener = controllerListener;
        this.mHandler = handler;
        registerListener();
    }

    public final void setMonitor(ControllerMonitor controllerMonitor) {
        unregisterMonitor();
        this.mMonitor = controllerMonitor;
        registerMonitor();
    }

    public void unregisterListener() {
        IControllerService iControllerService = this.mService;
        if (iControllerService != null) {
            try {
                iControllerService.unregisterListener(this.mListenerStub, this.mActivityEvent);
            } catch (RemoteException unused) {
            }
        }
    }

    public void unregisterMonitor() {
        IControllerService iControllerService = this.mService;
        if (iControllerService != null) {
            try {
                iControllerService.unregisterMonitor(this.mMonitorStub, this.mActivityEvent);
            } catch (RemoteException unused) {
            }
        }
    }
}
