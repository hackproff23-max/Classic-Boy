package c.k.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class e extends ComponentActivity implements c.h.d.a.b, c.h.d.a.d {
    public final m g;
    public final c.n.k h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public c.e.k<String> n;

    public class a extends o<e> implements c.n.z, c.a.c {
        public a() {
            super(e.this);
        }

        @Override // c.k.d.k
        public View a(int i) {
            return e.this.findViewById(i);
        }

        @Override // c.n.j
        public c.n.f a() {
            return e.this.h;
        }

        @Override // c.a.c
        public OnBackPressedDispatcher b() {
            return e.this.f;
        }

        @Override // c.k.d.k
        public boolean d() {
            Window window = e.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // c.n.z
        public c.n.y e() {
            return e.this.e();
        }
    }

    public e() {
        a aVar = new a();
        b.a.a.a.a.a(aVar, "callbacks == null");
        this.g = new m(aVar);
        this.h = new c.n.k(this);
        this.k = true;
    }

    public static boolean a(r rVar, c.n.f.b bVar) {
        boolean zA = false;
        for (Fragment fragment : rVar.f1219c.c()) {
            if (fragment != null) {
                o<?> oVar = fragment.t;
                if ((oVar == null ? null : e.this) != null) {
                    zA |= a(fragment.i(), bVar);
                }
                if (fragment.R.f1325b.a(c.n.f.b.STARTED)) {
                    fragment.R.a(bVar);
                    zA = true;
                }
            }
        }
        return zA;
    }

    public static void c(int i) {
        if ((i & (-65536)) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    @Override // c.h.d.a.d
    public final void a(int i) {
        if (i != -1) {
            c(i);
        }
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.i);
        printWriter.print(" mResumed=");
        printWriter.print(this.j);
        printWriter.print(" mStopped=");
        printWriter.print(this.k);
        if (getApplication() != null) {
            c.o.a.a.a(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.g.a.f1215e.a(str, fileDescriptor, printWriter, strArr);
    }

    public r f() {
        return this.g.a.f1215e;
    }

    @Deprecated
    public void g() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.g.a();
        int i3 = i >> 16;
        if (i3 == 0) {
            c.h.d.a.a();
            super.onActivityResult(i, i2, intent);
            return;
        }
        int i4 = i3 - 1;
        String strA = this.n.a(i4);
        this.n.c(i4);
        if (strA == null) {
            Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
        } else if (this.g.a.f1215e.c(strA) == null) {
            Log.w("FragmentActivity", "Activity result no fragment exists for who: " + strA);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.g.a();
        this.g.a.f1215e.a(configuration);
    }

    @Override // androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        o<?> oVar = this.g.a;
        oVar.f1215e.a(oVar, oVar, null);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("android:support:fragments");
            o<?> oVar2 = this.g.a;
            if (!(oVar2 instanceof c.n.z)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            oVar2.f1215e.a(parcelable);
            if (bundle.containsKey("android:support:next_request_index")) {
                this.m = bundle.getInt("android:support:next_request_index");
                int[] intArray = bundle.getIntArray("android:support:request_indicies");
                String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.n = new c.e.k<>(intArray.length);
                    for (int i = 0; i < intArray.length; i++) {
                        this.n.c(intArray[i], stringArray[i]);
                    }
                }
            }
        }
        if (this.n == null) {
            this.n = new c.e.k<>(10);
            this.m = 0;
        }
        super.onCreate(bundle);
        this.h.a(c.n.f.a.ON_CREATE);
        this.g.a.f1215e.b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        m mVar = this.g;
        return zOnCreatePanelMenu | mVar.a.f1215e.a(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.g.a.f1215e.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.g.a.f1215e.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.g.a.f1215e.c();
        this.h.a(c.n.f.a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.g.a.f1215e.d();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.g.a.f1215e.b(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.g.a.f1215e.a(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.g.a.f1215e.a(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.g.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.g.a.f1215e.a(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.j = false;
        this.g.a.f1215e.a(3);
        this.h.a(c.n.f.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.g.a.f1215e.b(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.h.a(c.n.f.a.ON_RESUME);
        r rVar = this.g.a.f1215e;
        rVar.u = false;
        rVar.v = false;
        rVar.a(4);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? super.onPreparePanel(0, view, menu) | this.g.a.f1215e.b(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // android.app.Activity, c.h.d.a.b
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.g.a();
        int i2 = (i >> 16) & 65535;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String strA = this.n.a(i3);
            this.n.c(i3);
            if (strA == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            } else if (this.g.a.f1215e.c(strA) == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + strA);
            }
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.j = true;
        this.g.a();
        this.g.a.f1215e.d(true);
    }

    @Override // androidx.activity.ComponentActivity, c.h.d.d, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        while (a(f(), c.n.f.b.CREATED)) {
        }
        this.h.a(c.n.f.a.ON_STOP);
        Parcelable parcelableK = this.g.a.f1215e.k();
        if (parcelableK != null) {
            bundle.putParcelable("android:support:fragments", parcelableK);
        }
        if (this.n.b() > 0) {
            bundle.putInt("android:support:next_request_index", this.m);
            int[] iArr = new int[this.n.b()];
            String[] strArr = new String[this.n.b()];
            for (int i = 0; i < this.n.b(); i++) {
                iArr[i] = this.n.b(i);
                strArr[i] = this.n.d(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.k = false;
        if (!this.i) {
            this.i = true;
            r rVar = this.g.a.f1215e;
            rVar.u = false;
            rVar.v = false;
            rVar.a(2);
        }
        this.g.a();
        this.g.a.f1215e.d(true);
        this.h.a(c.n.f.a.ON_START);
        r rVar2 = this.g.a.f1215e;
        rVar2.u = false;
        rVar2.v = false;
        rVar2.a(3);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.g.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.k = true;
        while (a(f(), c.n.f.b.CREATED)) {
        }
        r rVar = this.g.a.f1215e;
        rVar.v = true;
        rVar.a(2);
        this.h.a(c.n.f.a.ON_STOP);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        if (!this.l && i != -1) {
            c(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (!this.l && i != -1) {
            c(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        if (i != -1) {
            c(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            c(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
