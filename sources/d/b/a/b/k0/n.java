package d.b.a.b.k0;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public TextInputLayout a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CheckableImageButton f2102c;

    public n(TextInputLayout textInputLayout) {
        this.a = textInputLayout;
        this.f2101b = textInputLayout.getContext();
        this.f2102c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean a(int i) {
        return true;
    }

    public boolean b() {
        return false;
    }
}
