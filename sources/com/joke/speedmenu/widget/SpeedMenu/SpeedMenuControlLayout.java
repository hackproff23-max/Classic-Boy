package com.joke.speedmenu.widget.SpeedMenu;

import OooO00o.OooO00o;
import OooO0OO.OooO0O0;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p000OooO0Oo.OooO;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedMenuControlLayout extends FrameLayout {

    /* JADX INFO: renamed from: OooO0Oo, reason: collision with root package name */
    public static volatile SpeedMenuControlLayout f1685OooO0Oo;

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public boolean f1686OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public ImageView f1687OooO0O0;

    /* JADX INFO: renamed from: OooO0OO, reason: collision with root package name */
    public SpeedMenuLayout f1688OooO0OO;

    public SpeedMenuControlLayout(Context context) {
        super(context);
        this.f1686OooO00o = false;
        OooO00o.OooO0Oo(context, 8.0f);
        OooO00o.OooO0Oo(context, 14.0f);
        OooO00o.OooO0Oo(context, 48.0f);
        int iOooO0Oo = OooO00o.OooO0Oo(context, 50.0f);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(iOooO0Oo, iOooO0Oo));
        byte[] bArrDecode = Base64.decode(OooO0O0.OooO00o().f6OooO0Oo, 0);
        imageView.setImageBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
        this.f1687OooO0O0 = imageView;
        imageView.setOnClickListener(new OooO(this, context, 0));
        addView(this.f1687OooO0O0);
        SpeedMenuLayout speedMenuLayout = new SpeedMenuLayout(context);
        this.f1688OooO0OO = speedMenuLayout;
        speedMenuLayout.setOnBackClickListener(new OooO(this, context, 1));
        addView(this.f1688OooO0OO);
        OooO00o(false);
    }

    public static SpeedMenuControlLayout getInstanceObj() {
        return f1685OooO0Oo;
    }

    public final void OooO00o(boolean z) {
        this.f1686OooO00o = z;
        int i = z ? 0 : 8;
        int i2 = z ? 8 : 0;
        SpeedMenuLayout speedMenuLayout = this.f1688OooO0OO;
        if (speedMenuLayout != null) {
            speedMenuLayout.setVisibility(i);
        }
        ImageView imageView = this.f1687OooO0O0;
        if (imageView != null) {
            imageView.setVisibility(i2);
        }
    }

    public ImageView getLogoView() {
        return this.f1687OooO0O0;
    }
}
