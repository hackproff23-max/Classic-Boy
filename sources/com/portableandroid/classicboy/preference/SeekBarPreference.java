package com.portableandroid.classicboy.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.DialogPreference;
import c.b.k.i;
import c.k.d.e;
import com.portableandroid.classicboy.R;
import d.c.a.b0;
import d.c.a.k0.a;
import d.c.a.k0.b;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends DialogPreference implements SeekBar.OnSeekBarChangeListener, b.a {
    public int W;
    public int X;
    public int Y;
    public int Z;
    public String a0;
    public String b0;
    public TextView c0;
    public SeekBar d0;

    public SeekBarPreference(Context context) {
        this(context, null);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = 50;
        this.X = 0;
        this.Y = 100;
        this.Z = 10;
        this.a0 = "%";
        this.b0 = "int";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b0.SeekBarPreference);
        this.X = typedArrayObtainStyledAttributes.getInteger(5, 0);
        this.Y = typedArrayObtainStyledAttributes.getInteger(3, 100);
        this.Z = typedArrayObtainStyledAttributes.getInteger(9, 10);
        this.a0 = typedArrayObtainStyledAttributes.getString(10);
        String string = typedArrayObtainStyledAttributes.getString(6);
        if (string != null) {
            this.b0 = string;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.V = R.layout.seek_bar_preference;
        this.f = null;
    }

    @Override // androidx.preference.Preference
    public Object a(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInteger(i, 50));
    }

    @Override // d.c.a.k0.b.a
    public /* synthetic */ void a(Dialog dialog, e eVar) {
        a.a(this, dialog, eVar);
    }

    @Override // d.c.a.k0.b.a
    public void a(Context context, i.a aVar) {
    }

    @Override // androidx.preference.Preference
    public void a(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(d.c.a.r0.a.class)) {
            super.a(parcelable);
            return;
        }
        d.c.a.r0.a aVar = (d.c.a.r0.a) parcelable;
        super.a(aVar.getSuperState());
        SeekBar seekBar = this.d0;
        if (seekBar != null) {
            seekBar.setProgress(aVar.f2594b - this.X);
        }
    }

    @Override // d.c.a.k0.b.a
    public void a(View view, e eVar) {
        this.c0 = (TextView) view.findViewById(R.id.textFeedback);
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.seekbar);
        this.d0 = seekBar;
        seekBar.setMax(this.Y - this.X);
        this.d0.setOnSeekBarChangeListener(this);
        this.d0.setProgress(this.W - this.X);
        this.c0.setText(d(this.W));
    }

    @Override // d.c.a.k0.b.a
    public void a(boolean z) {
        if (z) {
            int progress = this.d0.getProgress() + this.X;
            if (a(Integer.valueOf(progress))) {
                e(progress);
            }
        }
    }

    @Override // androidx.preference.Preference
    public void b(Object obj) {
        int iIntValue = this.W;
        if (!c().contains(this.n)) {
            iIntValue = ((Integer) obj).intValue();
        } else if (this.b0.equals("int")) {
            iIntValue = a(this.W);
        } else if (this.b0.equals("string")) {
            try {
                iIntValue = Integer.parseInt(a(Integer.toString(this.W)));
            } catch (NumberFormatException unused) {
                iIntValue = this.W;
            }
        }
        e(iIntValue);
    }

    public String d(int i) {
        return this.f308b.getString(R.string.seekBarPreference_summary, Integer.valueOf(i), this.a0);
    }

    public void e(int i) {
        int iF = f(i);
        this.W = iF;
        a((CharSequence) d(iF));
        if (o()) {
            if (this.b0.equals("int")) {
                b(this.W);
            } else if (this.b0.equals("string")) {
                b(Integer.toString(this.W));
            }
        }
        g();
    }

    public final int f(int i) {
        int iRound = Math.round(i / this.Z) * this.Z;
        int i2 = this.X;
        if (i == i2 || iRound < i2) {
            iRound = this.X;
        }
        int i3 = this.Y;
        return (i == i3 || iRound > i3) ? this.Y : iRound;
    }

    @Override // androidx.preference.Preference
    public Parcelable l() {
        d.c.a.r0.a aVar = new d.c.a.r0.a(super.l());
        SeekBar seekBar = this.d0;
        if (seekBar != null) {
            aVar.f2594b = seekBar.getProgress() + this.X;
        }
        return aVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int iF = f(this.X + i);
        int i2 = this.X;
        if (iF != i + i2) {
            seekBar.setProgress(iF - i2);
        }
        this.c0.setText(d(iF));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
