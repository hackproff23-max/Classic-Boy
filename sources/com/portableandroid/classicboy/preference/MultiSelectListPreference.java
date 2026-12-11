package com.portableandroid.classicboy.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.ListPreference;
import c.b.k.i;
import c.k.d.e;
import com.amazonaws.util.RuntimeHttpUtils;
import d.c.a.b0;
import d.c.a.k0.a;
import d.c.a.k0.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends ListPreference implements DialogInterface.OnMultiChoiceClickListener, b.a {
    public final String b0;
    public final String c0;
    public boolean[] d0;

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b0.MultiSelectListPreference);
        String string = typedArrayObtainStyledAttributes.getString(2);
        String string2 = typedArrayObtainStyledAttributes.getString(5);
        typedArrayObtainStyledAttributes.recycle();
        this.b0 = TextUtils.isEmpty(string) ? "~" : string;
        this.c0 = TextUtils.isEmpty(string2) ? RuntimeHttpUtils.COMMA : string2;
        this.f = null;
    }

    @Override // d.c.a.k0.b.a
    public /* synthetic */ void a(Dialog dialog, e eVar) {
        a.a(this, dialog, eVar);
    }

    @Override // d.c.a.k0.b.a
    public void a(Context context, i.a aVar) {
        f(this.Y);
        aVar.a(this.W, this.d0, this);
    }

    @Override // d.c.a.k0.b.a
    public void a(View view, e eVar) {
    }

    @Override // d.c.a.k0.b.a
    public void a(boolean z) {
        ArrayList arrayList = new ArrayList();
        CharSequence[] charSequenceArr = this.X;
        for (int i = 0; i < charSequenceArr.length; i++) {
            if (this.d0[i]) {
                arrayList.add(charSequenceArr[i].toString());
            }
        }
        String strJoin = TextUtils.join(this.b0, arrayList);
        if (z && a((Object) strJoin)) {
            e(strJoin);
        }
    }

    @Override // androidx.preference.ListPreference
    public void e(String str) {
        super.e(str);
        f(this.Y);
    }

    public final void f(String str) {
        List listAsList = Arrays.asList(str.split(this.b0));
        CharSequence[] charSequenceArr = this.X;
        this.d0 = new boolean[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            this.d0[i] = listAsList.contains(charSequenceArr[i].toString());
        }
        if (TextUtils.isEmpty(d())) {
            String str2 = this.c0;
            ArrayList arrayList = new ArrayList();
            CharSequence[] charSequenceArr2 = this.W;
            for (int i2 = 0; i2 < charSequenceArr2.length; i2++) {
                if (this.d0[i2]) {
                    arrayList.add(charSequenceArr2[i2]);
                }
            }
            a((CharSequence) TextUtils.join(str2, arrayList));
        }
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public void onClick(DialogInterface dialogInterface, int i, boolean z) {
        this.d0[i] = z;
    }
}
