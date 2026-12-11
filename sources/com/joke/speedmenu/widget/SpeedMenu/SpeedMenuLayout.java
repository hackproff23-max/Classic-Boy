package com.joke.speedmenu.widget.SpeedMenu;

import OooO00o.OooO00o;
import OooO0OO.OooO0O0;
import android.content.Context;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import p000OooO0Oo.OooOO0;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedMenuLayout extends LinearLayout {

    /* JADX INFO: renamed from: OooO00o, reason: collision with root package name */
    public final int f1689OooO00o;

    /* JADX INFO: renamed from: OooO0O0, reason: collision with root package name */
    public final int f1690OooO0O0;

    /* JADX INFO: renamed from: OooO0OO, reason: collision with root package name */
    public final int f1691OooO0OO;

    /* JADX INFO: renamed from: OooO0Oo, reason: collision with root package name */
    public TextView f1692OooO0Oo;

    public SpeedMenuLayout(Context context) {
        super(context);
        OooO00o.OooO0Oo(context, 2.0f);
        OooO00o.OooO0Oo(context, 4.0f);
        OooO00o.OooO0Oo(context, 5.0f);
        OooO00o.OooO0Oo(context, 8.0f);
        OooO00o.OooO0Oo(context, 14.0f);
        OooO00o.OooO0Oo(context, 26.0f);
        this.f1690OooO0O0 = OooO00o.OooO0Oo(context, 48.0f);
        this.f1689OooO00o = OooO00o.OooO0Oo(context, 40.0f);
        OooO00o.OooO0Oo(context, 33.0f);
        OooO00o.OooO0Oo(context, 35.0f);
        this.f1691OooO0OO = OooO00o.OooO0Oo(context, 50.0f);
        OooO00o.OooO0Oo(context, 52.0f);
        OooO00o.OooO0Oo(context, 120.0f);
        OooO00o.OooO0Oo(context, 143.0f);
        setOrientation(1);
        String strOooO0OO = OooO00o.OooO0OO("GahdZyXQ3A==\n", "OphtVxXg7F0=\n");
        float[] fArr = new float[8];
        float[] fArr2 = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = OooO00o.OooO0Oo(context, 8.0f);
            fArr2[i] = OooO00o.OooO0Oo(context, 8.0f);
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f), fArr2));
        shapeDrawable.getPaint().setColor(Color.parseColor(strOooO0OO));
        setBackground(shapeDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setId(View.generateViewId());
        textView.setTextColor(Color.parseColor(OooO0O0.OooO00o().f5OooO0OO));
        textView.setText(OooO0O0.OooO00o().f7OooO0o0);
        textView.setGravity(17);
        textView.setTypeface(null, 1);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, this.f1691OooO0OO));
        textView.setOnClickListener(new OooOO0(context, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(Color.parseColor(OooO00o.OooO0OO("Hc5kt/Jy/ZkO\n", "Pv5Uh8JCzak=\n")));
        textView2.setText(OooO00o.OooO0OO("Naq2WMhm\n", "BJuHaflXNwQ=\n"));
        textView2.setTextSize(18.0f);
        TextView textView3 = new TextView(context);
        textView3.setTextColor(Color.parseColor(OooO00o.OooO0OO("Pina/8/dBfct\n", "HRnqz//tNcc=\n")));
        textView3.setText(OooO00o.OooO0OO("CXQSIDU4\n", "OEUjEQQJeSs=\n"));
        textView3.setTextSize(18.0f);
        linearLayout.addView(textView2);
        linearLayout.addView(textView);
        linearLayout.addView(textView3);
        addView(linearLayout);
        String strOooO0OO2 = OooO00o.OooO0OO("CbDZoezaFDA=\n", "X/mK6Lj6QWM=\n");
        TextView textView4 = new TextView(context);
        textView4.setTextSize(13.0f);
        textView4.setTextColor(-16777216);
        textView4.setGravity(17);
        textView4.setText(strOooO0OO2);
        textView4.setBackgroundColor(-1);
        textView4.setTypeface(null, 1);
        addView(textView4);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(16.0f);
        textView5.setId(View.generateViewId());
        textView5.setTextColor(Color.parseColor(OooO0O0.OooO00o().f5OooO0OO));
        textView5.setText(OooO00o.OooO0OO("9ff1Nw==\n", "BWhkvoleHyE=\n") + OooO0O0.OooO00o().OooO0oO + OooO00o.OooO0OO("Dm8lpw==\n", "/vC0L78io8Q=\n"));
        textView5.setGravity(17);
        textView5.setTypeface(null, 1);
        int i2 = this.f1690OooO0O0;
        textView5.setLayoutParams(new LinearLayout.LayoutParams(-1, i2));
        textView5.setOnClickListener(new OooOO0(context, 1));
        addView(textView5);
        TextView textView6 = new TextView(context);
        textView6.setTextSize(16.0f);
        textView6.setId(View.generateViewId());
        textView6.setTextColor(Color.parseColor(OooO0O0.OooO00o().f5OooO0OO));
        textView6.setText(OooO00o.OooO0OO("xrBswQ==\n", "Ni/9SDbJDGs=\n") + OooO0O0.OooO00o().OooO + OooO00o.OooO0OO("2aLOxw==\n", "KT1fT4eeQD4=\n"));
        textView6.setGravity(17);
        textView6.setTypeface(null, 1);
        textView6.setLayoutParams(new LinearLayout.LayoutParams(-1, i2));
        textView6.setOnClickListener(new OooOO0(context, 2));
        addView(textView6);
        TextView textView7 = new TextView(context);
        textView7.setTextSize(13.0f);
        textView7.setTextColor(-1);
        textView7.setGravity(17);
        textView7.setBackgroundColor(-1);
        textView7.setTypeface(null, 1);
        addView(textView7);
        TextView textView8 = new TextView(context);
        textView8.setTextSize(14.0f);
        textView8.setId(View.generateViewId());
        textView8.setTextColor(-1);
        textView8.setText(OooO00o.OooO0OO("NnXd2mv+EYY7bA==\n", "dTmSiS7eXMM=\n"));
        textView8.setGravity(17);
        textView8.setTypeface(null, 1);
        textView8.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f1689OooO00o));
        this.f1692OooO0Oo = textView8;
        addView(textView8);
    }

    public void setOnBackClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.f1692OooO0Oo;
        if (textView == null || onClickListener == null) {
            return;
        }
        textView.setOnClickListener(onClickListener);
    }
}
