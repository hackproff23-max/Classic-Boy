package d.b.a.a.b.l;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import c.b.q.x0;
import c.h.l.p;
import com.amazonaws.util.RuntimeHttpUtils;
import com.bda.controller.Controller;
import com.bda.controller.IControllerService;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.UserPrefs;
import d.c.a.v0.b1;
import d.c.a.v0.c1;
import d.c.a.v0.e1;
import d.c.a.v0.g1;
import d.c.a.v0.i1;
import d.c.a.v0.j0;
import d.c.a.v0.j1;
import d.c.a.v0.k0;
import d.c.a.v0.l0;
import d.c.a.v0.o0;
import d.c.a.v0.p0;
import d.c.a.v0.q0;
import d.c.a.v0.q1;
import d.c.a.v0.r0;
import d.c.a.v0.s0;
import d.c.a.v0.t0;
import d.c.a.v0.u0;
import d.c.a.v0.w0;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Field;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f1945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f1946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f1947d;

    public static float a(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static float a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    public static int a(int i, int i2, float f) {
        return c.h.f.a.a(c.h.f.a.b(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    public static int a(Context context, int i, int i2) {
        TypedValue typedValueA = a(context, i);
        return typedValueA != null ? typedValueA.data : i2;
    }

    public static int a(Context context, int i, String str) {
        TypedValue typedValueA = a(context, i);
        if (typedValueA != null) {
            return typedValueA.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    public static int a(Parcel parcel) {
        return i(parcel, 20293);
    }

    public static int a(View view, int i) {
        return a(view.getContext(), i, view.getClass().getCanonicalName());
    }

    public static long a(long j) {
        Calendar calendarB = b();
        calendarB.setTimeInMillis(j);
        return a(calendarB).getTimeInMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Animator a(d.b.a.b.w.d dVar, float f, float f2, float f3) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(dVar, (Property<d.b.a.b.w.d, V>) d.b.a.b.w.d.c.a, (TypeEvaluator) d.b.a.b.w.d.b.f2183b, (Object[]) new d.b.a.b.w.d.e[]{new d.b.a.b.w.d.e(f, f2, f3)});
        if (Build.VERSION.SDK_INT < 21) {
            return objectAnimatorOfObject;
        }
        d.b.a.b.w.d.e revealInfo = dVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) dVar, (int) f, (int) f2, revealInfo.f2185c, f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    public static AlertDialog.Builder a(Context context, CharSequence charSequence, CharSequence charSequence2, DialogInterface.OnClickListener onClickListener) {
        return new AlertDialog.Builder(context).setTitle(charSequence).setMessage(charSequence2).setCancelable(false).setNegativeButton(context.getString(R.string.cancel), onClickListener).setPositiveButton(context.getString(R.string.ok), onClickListener);
    }

    public static AlertDialog.Builder a(Context context, CharSequence charSequence, CharSequence charSequence2, boolean z, DialogInterface.OnClickListener onClickListener) {
        return new AlertDialog.Builder(context).setTitle(charSequence).setMessage(charSequence2).setCancelable(z).setPositiveButton(context.getString(R.string.ok), onClickListener);
    }

    public static ColorStateList a(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListB = c.b.l.a.a.b(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListB;
    }

    public static ColorStateList a(Context context, x0 x0Var, int i) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!x0Var.f768b.hasValue(i) || (resourceId = x0Var.f768b.getResourceId(i, 0)) == 0 || (colorStateListB = c.b.l.a.a.b(context, resourceId)) == null) ? x0Var.a(i) : colorStateListB;
    }

    public static PorterDuff.Mode a(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static PorterDuffColorFilter a(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }

    public static Bundle a(Parcel parcel, int i) {
        int iG = g(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iG);
        return bundle;
    }

    public static <T extends Parcelable> T a(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iG = g(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iG);
        return tCreateFromParcel;
    }

    public static TypedValue a(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static ArrayAdapter<String> a(Context context, List<String> list, List<CharSequence> list2) {
        return new l0(context, com.portableandroid.classicboy.R.layout.list_item_two_text_icon, com.portableandroid.classicboy.R.id.text1, list, com.portableandroid.classicboy.R.layout.list_item_two_text_icon, new q0(new r0(list2)));
    }

    public static d.b.a.b.h0.d a(int i) {
        if (i != 0 && i == 1) {
            return new d.b.a.b.h0.e();
        }
        return new d.b.a.b.h0.i();
    }

    public static <T> T a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null reference");
    }

    public static <T> T a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    @TargetApi(12)
    public static String a() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (AppData.E) {
            for (int i : InputDevice.getDeviceIds()) {
                InputDevice device = InputDevice.getDevice(i);
                d.c.a.l0.n.a aVarA = d.c.a.l0.n.a.a(device);
                if (!TextUtils.isEmpty(aVarA.f2436b)) {
                    StringBuilder sbA = d.a.a.a.a.a("Device: ");
                    sbA.append(device.getName());
                    sbA.append("\n");
                    sb.append(sbA.toString());
                    sb.append("Type: " + aVarA.f2437c + "\n");
                    sb.append("Signature: " + aVarA.f2436b + "\n");
                    sb.append("Hash: " + aVarA.f2436b.hashCode() + "\n");
                    for (InputDevice.MotionRange motionRange : a(device)) {
                        if (motionRange.getSource() == 16777232) {
                            int axis = motionRange.getAxis();
                            String strAxisToString = MotionEvent.axisToString(axis);
                            int i2 = aVarA.a.get(axis);
                            if (i2 == 0) {
                                str = "Unknown";
                            } else if (i2 == 1) {
                                str = "Ignored";
                            } else if (i2 != 2) {
                                str = i2 != 3 ? "" : "Trigger";
                            } else {
                                str = "Stick";
                            }
                            sb.append("  " + strAxisToString + ": " + str + "\n");
                        }
                    }
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }

    public static String a(int i, boolean z) {
        switch (i) {
            case 0:
                return "DOWN";
            case 1:
                return "UP";
            case 2:
                return z ? "MOVE" : "MULTIPLE";
            case 3:
                return "CANCEL";
            case 4:
                return "OUTSIDE";
            case 5:
                return "POINTER_DOWN";
            case 6:
                return "POINTER_UP";
            case 7:
                return "HOVER_MOVE";
            case 8:
                return "SCROLL";
            case 9:
                return "HOVER_ENTER";
            case 10:
                return "HOVER_EXIT";
            default:
                StringBuilder sbA = d.a.a.a.a.a("ACTION_");
                sbA.append(Integer.toString(i));
                return sbA.toString();
        }
    }

    public static String a(UserPrefs.a aVar) {
        return "app:" + aVar;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        return str;
    }

    public static Calendar a(Calendar calendar) {
        Calendar calendarB = b();
        calendarB.set(calendar.get(1), calendar.get(2), calendar.get(5));
        return calendarB;
    }

    @TargetApi(12)
    public static List<InputDevice.MotionRange> a(InputDevice inputDevice) {
        if (AppData.E) {
            return inputDevice.getMotionRanges();
        }
        if (!AppData.C) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 0; i < 256 && !z; i++) {
            try {
                if (inputDevice.getMotionRange(i) != null) {
                    arrayList.add(inputDevice.getMotionRange(i));
                }
            } catch (Exception unused) {
                z = true;
            }
        }
        return arrayList;
    }

    public static void a(int i, int i2, List<String> list) {
        if ((i & i2) > 0) {
            list.add(b(i2));
        }
    }

    public static void a(AnimatorSet animatorSet, List<Animator> list) {
        int size = list.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = list.get(i);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        list.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(list);
    }

    public static void a(Activity activity, CharSequence charSequence, CharSequence charSequence2, boolean z, i1 i1Var) {
        LinearLayout linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(com.portableandroid.classicboy.R.layout.rom_remove_dialog, (ViewGroup) null);
        ((TextView) linearLayout.findViewById(com.portableandroid.classicboy.R.id.textViewMessage)).setText(charSequence2);
        CheckBox checkBox = (CheckBox) linearLayout.findViewById(com.portableandroid.classicboy.R.id.checkBoxAss);
        checkBox.setChecked(z);
        o0 o0Var = new o0(checkBox, i1Var);
        new AlertDialog.Builder(activity).setTitle(charSequence).setCancelable(false).setNegativeButton(activity.getString(R.string.cancel), o0Var).setPositiveButton(activity.getString(R.string.ok), o0Var).setView(linearLayout).create().show();
    }

    @TargetApi(11)
    public static void a(Context context, int i, Controller controller, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, List<Integer> list, List<Drawable> list2, int i2, g1 g1Var) {
        LinearLayout.LayoutParams layoutParams;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        ArrayList arrayList = new ArrayList();
        boolean z = i >= 16 && i < 26;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(context);
        Point pointB = AppData.b(context, false);
        pointB.toString();
        d.c.a.v0.g.b();
        if (pointB.y < 600) {
            layoutParams = new LinearLayout.LayoutParams(q1.a(context, 30), q1.a(context, 30));
            iA = q1.a(context, 8);
            iA2 = q1.a(context, 0);
            iA3 = q1.a(context, 8);
            iA4 = q1.a(context, 0);
        } else {
            layoutParams = new LinearLayout.LayoutParams(q1.a(context, 50), q1.a(context, 50));
            iA = q1.a(context, 8);
            iA2 = q1.a(context, 4);
            iA3 = q1.a(context, 8);
            iA4 = q1.a(context, 4);
        }
        layoutParams.setMargins(iA, iA2, iA3, iA4);
        linearLayout2.setGravity(17);
        if (list2 != null) {
            for (Drawable drawable : list2) {
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(drawable);
                imageView.setAdjustViewBounds(true);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                linearLayout2.addView(imageView, layoutParams);
            }
        } else if (i2 > 0) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(i2);
            imageView2.setAdjustViewBounds(true);
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView2, layoutParams);
        }
        linearLayout.addView(linearLayout2);
        if (charSequence3 != null) {
            LinearLayout linearLayout3 = new LinearLayout(context);
            TextView textView = new TextView(context);
            textView.setText(charSequence3);
            if (AppData.M) {
                textView.setTextAppearance(R.style.TextAppearance.Medium);
            } else {
                textView.setTextAppearance(context, R.style.TextAppearance.Medium);
            }
            linearLayout3.addView(textView);
            textView.setPadding(q1.a(context, 24), 0, q1.a(context, 24), 0);
            linearLayout.addView(linearLayout3);
        }
        EditText editText = new EditText(context);
        editText.setVisibility(4);
        editText.setHeight(0);
        linearLayout.addView(editText);
        linearLayout.setFocusable(true);
        linearLayout.setFocusableInTouchMode(true);
        linearLayout.requestFocus();
        arrayList.add(new d.c.a.l0.m.c(linearLayout, d.c.a.l0.m.c.a.DEFAULT, list));
        arrayList.add(new d.c.a.l0.m.d(linearLayout, controller));
        if (AppData.E) {
            arrayList.add(new d.c.a.l0.m.b(linearLayout));
        }
        j0 j0Var = new j0(arrayList, g1Var);
        AlertDialog alertDialogCreate = a(context, charSequence, charSequence2, j0Var).setNeutralButton(charSequence4, j0Var).setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null).setView(linearLayout).create();
        k0 k0Var = new k0(z, arrayList, g1Var, alertDialogCreate);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d.c.a.l0.m.a) it.next()).a(k0Var);
        }
        alertDialogCreate.show();
    }

    public static void a(Context context, AppData appData, UserPrefs userPrefs) {
        CharSequence text = context.getText(com.portableandroid.classicboy.R.string.actionHelp_title);
        CharSequence text2 = context.getText(com.portableandroid.classicboy.R.string.actionHelp_message);
        String string = context.getString(com.portableandroid.classicboy.R.string.actionHelp_web);
        String string2 = context.getString(com.portableandroid.classicboy.R.string.actionHelp_reportbug);
        p0 p0Var = new p0(context, appData);
        (userPrefs.i0 ? new AlertDialog.Builder(context).setTitle(text).setMessage(text2) : new AlertDialog.Builder(context).setTitle(text).setMessage(text2).setNeutralButton(string, p0Var).setNegativeButton((CharSequence) null, (DialogInterface.OnClickListener) null).setPositiveButton(string2, p0Var)).create().show();
    }

    public static void a(Context context, CharSequence charSequence, CharSequence charSequence2, b1 b1Var) {
        a(context, charSequence, charSequence2, new s0(b1Var)).create().show();
    }

    public static void a(Context context, CharSequence charSequence, CharSequence charSequence2, c1 c1Var) {
        a(context, charSequence, charSequence2, new t0(c1Var)).create().show();
    }

    public static void a(Context context, CharSequence charSequence, CharSequence charSequence2, File file, FileFilter fileFilter, e1 e1Var) {
        a(context, charSequence, charSequence2, file, false, false, true, false, fileFilter, e1Var);
    }

    public static void a(Context context, CharSequence charSequence, CharSequence charSequence2, File file, boolean z, boolean z2, boolean z3, boolean z4, FileFilter fileFilter, e1 e1Var) {
        File parentFile;
        if (file.exists()) {
            parentFile = file;
        } else {
            parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c.h.e.b.a.a(parentFile, z, z2, z3, arrayList, arrayList2, fileFilter);
        w0 w0Var = new w0(arrayList, e1Var, arrayList2, parentFile);
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(context).setTitle(charSequence).setMessage(charSequence2).setCancelable(true).setNegativeButton(context.getString(R.string.cancel), w0Var).setPositiveButton(context.getString(R.string.ok), w0Var);
        if (!z4) {
            positiveButton.setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null);
        }
        if (AppData.D) {
            positiveButton.setAdapter(a(context, arrayList2, arrayList), w0Var);
        } else {
            positiveButton.setItems((CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]), w0Var);
        }
        positiveButton.create().show();
    }

    public static void a(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, boolean z, j1 j1Var) {
        EditText editText = new EditText(context);
        if (z) {
            editText.setText(charSequence3);
        } else {
            editText.setHint(charSequence3);
        }
        editText.setRawInputType(i);
        a(context, charSequence, charSequence2, new d.c.a.v0.x0(j1Var, editText)).setView(editText).create().show();
    }

    public static void a(Context context, CharSequence charSequence, String str, int i, int i2, int i3, i1 i1Var) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(com.portableandroid.classicboy.R.layout.seek_bar_preference, (ViewGroup) null);
        SeekBar seekBar = (SeekBar) viewInflate.findViewById(com.portableandroid.classicboy.R.id.seekbar);
        TextView textView = (TextView) viewInflate.findViewById(com.portableandroid.classicboy.R.id.textFeedback);
        if (TextUtils.isEmpty(str)) {
            str = "%1$d";
        }
        textView.setText(String.format(str, Integer.valueOf(i)));
        seekBar.setMax(i3 - i2);
        seekBar.setProgress(i - i2);
        seekBar.setOnSeekBarChangeListener(new d.c.a.v0.b0(textView, str, i2, i1Var));
        a(context, charSequence, (CharSequence) null, new d.c.a.v0.c0(i1Var, seekBar, i2)).setView(viewInflate).create().show();
    }

    public static void a(Resources resources, SharedPreferences sharedPreferences, String str, int i, int i2) {
        int i3;
        String string = sharedPreferences.getString(str, null);
        String string2 = resources.getString(i);
        String[] stringArray = resources.getStringArray(i2);
        if (stringArray == null) {
            i3 = -1;
            break;
        }
        if (string != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= stringArray.length) {
                    i3 = -1;
                    break;
                } else {
                    if (string.equals(stringArray[i4])) {
                        i3 = i4;
                        break;
                    }
                    i4++;
                }
            }
        } else {
            i3 = 0;
            while (true) {
                if (i3 >= stringArray.length) {
                    i3 = -1;
                    break;
                } else if (stringArray[i3] == null) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (i3 != -1) {
            return;
        }
        d.a.a.a.a.a(sharedPreferences, str, string2);
    }

    public static void a(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    public static void a(Parcel parcel, int i, int i2) {
        c(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void a(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                c(parcel, i, 0);
            }
        } else {
            int i3 = i(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            j(parcel, i3);
        }
    }

    public static void a(Parcel parcel, int i, String str, boolean z) {
        if (str == null) {
            if (z) {
                c(parcel, i, 0);
            }
        } else {
            int i2 = i(parcel, i);
            parcel.writeString(str);
            j(parcel, i2);
        }
    }

    public static void a(Parcel parcel, int i, boolean z) {
        c(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static <T extends Parcelable> void a(Parcel parcel, int i, T[] tArr, int i2, boolean z) {
        if (tArr == null) {
            if (z) {
                c(parcel, i, 0);
                return;
            }
            return;
        }
        int i3 = i(parcel, i);
        parcel.writeInt(tArr.length);
        for (T t : tArr) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                a(parcel, t, i2);
            }
        }
        j(parcel, i3);
    }

    public static <T extends Parcelable> void a(Parcel parcel, T t, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        t.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static void a(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof d.b.a.b.h0.g) {
            d.b.a.b.h0.g gVar = (d.b.a.b.h0.g) background;
            d.b.a.b.h0.g.b bVar = gVar.f2044b;
            if (bVar.o != f) {
                bVar.o = f;
                gVar.j();
            }
        }
    }

    public static void a(View view, d.b.a.b.h0.g gVar) {
        d.b.a.b.z.a aVar = gVar.f2044b.f2048b;
        if (aVar != null && aVar.a) {
            float fH = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                fH += p.h((View) parent);
            }
            d.b.a.b.h0.g.b bVar = gVar.f2044b;
            if (bVar.n != fH) {
                bVar.n = fH;
                gVar.j();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x004f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public static void a(Controller controller, Context context) {
        String str;
        Field declaredField;
        boolean z;
        String str2;
        if (!AppData.L || controller == null) {
            try {
                controller.init();
                return;
            } catch (SecurityException e2) {
                e = e2;
                str = "MOGA Security exception (set)";
            }
        } else {
            ServiceConnection serviceConnection = null;
            try {
                Class<?> cls = controller.getClass();
                declaredField = cls.getDeclaredField("mIsBound");
                try {
                    declaredField.setAccessible(true);
                    z = declaredField.getBoolean(controller);
                    try {
                        Field declaredField2 = cls.getDeclaredField("mServiceConnection");
                        declaredField2.setAccessible(true);
                        serviceConnection = (ServiceConnection) declaredField2.get(controller);
                    } catch (IllegalAccessException e3) {
                        e = e3;
                        str2 = "MOGA Lollipop Hack IllegalAccessException (get)";
                        Log.e("MogaHack", str2, e);
                    } catch (IllegalArgumentException e4) {
                        e = e4;
                        str2 = "MOGA Lollipop Hack IllegalArgumentException (get)";
                        Log.e("MogaHack", str2, e);
                    } catch (NoSuchFieldException e5) {
                        e = e5;
                        str2 = "MOGA Lollipop Hack NoSuchFieldException (get)";
                        Log.e("MogaHack", str2, e);
                    }
                } catch (IllegalAccessException e6) {
                    e = e6;
                    z = false;
                    str2 = "MOGA Lollipop Hack IllegalAccessException (get)";
                    Log.e("MogaHack", str2, e);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } catch (IllegalArgumentException e7) {
                    e = e7;
                    z = false;
                    str2 = "MOGA Lollipop Hack IllegalArgumentException (get)";
                    Log.e("MogaHack", str2, e);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } catch (NoSuchFieldException e8) {
                    e = e8;
                    z = false;
                    str2 = "MOGA Lollipop Hack NoSuchFieldException (get)";
                    Log.e("MogaHack", str2, e);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                }
            } catch (IllegalAccessException e9) {
                e = e9;
                declaredField = null;
            } catch (IllegalArgumentException e10) {
                e = e10;
                declaredField = null;
            } catch (NoSuchFieldException e11) {
                e = e11;
                declaredField = null;
            }
            if (z || serviceConnection == null) {
                return;
            }
            Intent intent = new Intent(IControllerService.class.getName());
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
                Log.e("MogaHack", "Somebody is trying to intercept our intent. Disabling MOGA controller for security.");
                return;
            }
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
            try {
                context.startService(intent);
                context.bindService(intent, serviceConnection, 1);
            } catch (SecurityException e12) {
                Log.e("MogaHack", "MOGA Lollipop SecurityException (set)", e12);
            }
            try {
                declaredField.setBoolean(controller, true);
                return;
            } catch (IllegalAccessException e13) {
                e = e13;
                str = "MOGA Lollipop Hack IllegalAccessException (set)";
            } catch (IllegalArgumentException e14) {
                e = e14;
                str = "MOGA Lollipop Hack IllegalArgumentException (set)";
            }
        }
        Log.e("MogaHack", str, e);
    }

    public static void a(JsonElement jsonElement, JsonWriter jsonWriter) {
        d.b.b.t.x.m.P.a(jsonWriter, jsonElement);
    }

    public static void a(d.c.a.k0.b bVar, String str, String str2) {
        Preference preferenceA = bVar.u.a(str);
        Preference preferenceA2 = bVar.u.a(str2);
        if (!(preferenceA instanceof PreferenceGroup) || preferenceA2 == null) {
            return;
        }
        PreferenceGroup preferenceGroup = (PreferenceGroup) preferenceA;
        preferenceGroup.b(preferenceA2);
        preferenceGroup.h();
    }

    public static void a(d.c.a.k0.b bVar, String str, String str2, boolean z) {
        Preference preferenceA;
        try {
            Preference preferenceA2 = bVar.u.a(str);
            if (preferenceA2 != null) {
                preferenceA2.e(z);
            } else if (str2 != null && (preferenceA = bVar.u.a(str2)) != null) {
                preferenceA.e(z);
            }
        } catch (Exception e2) {
            d.c.a.v0.g.a("CBLOG_ERROR", "Background thread exception!");
            e2.printStackTrace();
        }
    }

    public static void a(d.c.a.k0.b bVar, String str, boolean z) {
        try {
            Preference preferenceA = bVar.u.a(str);
            if (preferenceA != null) {
                preferenceA.e(z);
            }
        } catch (Exception e2) {
            d.c.a.v0.g.a("CBLOG_ERROR", "Background thread exception!");
            e2.printStackTrace();
        }
    }

    public static void a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    @TargetApi(20)
    public static boolean a(Context context) {
        if (a == null) {
            boolean z = false;
            if ((Build.VERSION.SDK_INT >= 20) && context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            a = Boolean.valueOf(z);
        }
        return a.booleanValue();
    }

    public static boolean a(Context context, int i, boolean z) {
        TypedValue typedValueA = a(context, i);
        if (typedValueA == null || typedValueA.type != 18) {
            return z;
        }
        return typedValueA.data != 0;
    }

    public static boolean a(String str, String str2, String str3) {
        String str4 = "Base64 decoding failed.";
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            Log.e("IABUtil/Security", "Purchase verification failed: missing data.");
            return false;
        }
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(d.c.a.i0.a.a(str)));
            try {
                Signature signature = Signature.getInstance("SHA1withRSA");
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(str2.getBytes());
                if (signature.verify(d.c.a.i0.a.a(str3))) {
                    return true;
                }
                Log.e("IABUtil/Security", "Signature verification failed.");
                return false;
            } catch (d.c.a.i0.b unused) {
                Log.e("IABUtil/Security", str4);
                return false;
            } catch (InvalidKeyException unused2) {
                str4 = "Invalid key specification.";
                Log.e("IABUtil/Security", str4);
                return false;
            } catch (NoSuchAlgorithmException unused3) {
                str4 = "NoSuchAlgorithmException.";
                Log.e("IABUtil/Security", str4);
                return false;
            } catch (SignatureException unused4) {
                str4 = "Signature exception.";
                Log.e("IABUtil/Security", str4);
                return false;
            }
        } catch (d.c.a.i0.b e2) {
            Log.e("IABUtil/Security", "Base64 decoding failed.");
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException(e3);
        } catch (InvalidKeySpecException e4) {
            Log.e("IABUtil/Security", "Invalid key specification.");
            throw new IllegalArgumentException(e4);
        }
    }

    public static int b(Parcel parcel) {
        int i = parcel.readInt();
        int iG = g(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if ((65535 & i) != 20293) {
            String strValueOf = String.valueOf(Integer.toHexString(i));
            throw new d.b.a.a.b.l.p.b(strValueOf.length() != 0 ? "Expected object header. Got 0x".concat(strValueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i2 = iG + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new d.b.a.a.b.l.p.b(sb.toString(), parcel);
    }

    public static Drawable b(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawableC;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableC = c.b.l.a.a.c(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableC;
    }

    public static <T> T b(T t) {
        if (t != null) {
            return t;
        }
        throw null;
    }

    public static String b(int i) {
        if (i == 0) {
            return "unknown";
        }
        if (i == 1) {
            return "BUTTON";
        }
        if (i == 2) {
            return "POINTER";
        }
        switch (i) {
            case 4:
                return "TRACKBALL";
            case 8:
                return "POSITION";
            case 16:
                return "JOYSTICK";
            case 257:
                return "keyboard";
            case 513:
                return "dpad";
            case 1025:
                return "gamepad";
            case 4098:
                return "touchscreen";
            case 8194:
                return "mouse";
            case 16386:
                return "stylus";
            case 65540:
                return "trackball";
            case 1048584:
                return "touchpad";
            case 16777232:
                return "joystick";
            default:
                return d.a.a.a.a.a("source_", i);
        }
    }

    public static String b(Parcel parcel, int i) {
        int iG = g(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iG);
        return string;
    }

    public static Calendar b() {
        Calendar calendar = Calendar.getInstance(e());
        calendar.clear();
        return calendar;
    }

    public static void b(Context context, CharSequence charSequence, CharSequence charSequence2, c1 c1Var) {
        a(context, charSequence, charSequence2, false, (DialogInterface.OnClickListener) new u0(c1Var)).create().show();
    }

    public static void b(Parcel parcel, int i, int i2) {
        int iG = g(parcel, i);
        if (iG == i2) {
            return;
        }
        String hexString = Integer.toHexString(iG);
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iG);
        throw new d.b.a.a.b.l.p.b(d.a.a.a.a.a(sb, " (0x", hexString, ")"), parcel);
    }

    public static void b(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    @TargetApi(26)
    public static boolean b(Context context) {
        if (a(context)) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (f1945b == null) {
                    f1945b = Boolean.valueOf((Build.VERSION.SDK_INT >= 21) && context.getPackageManager().hasSystemFeature("cn.google"));
                }
                if (!f1945b.booleanValue() || g()) {
                }
            }
            return true;
        }
        return false;
    }

    public static <T> T[] b(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int iG = g(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iG);
        return tArr;
    }

    public static String c() {
        return d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.a(d.a.a.a.a.b(Pattern.compile("^serial\\s*?:.*?$", 10).matcher(q1.a("/system/bin/cat", "/proc/cpuinfo")).replaceAll("Serial : XXXX"), "\n"), "Board: "), Build.BOARD, "\n"), "Brand: "), Build.BRAND, "\n"), "Device: "), Build.DEVICE, "\n"), "Display: "), Build.DISPLAY, "\n"), "Host: "), Build.HOST, "\n"), "ID: "), Build.ID, "\n"), "Manufacturer: "), Build.MANUFACTURER, "\n"), "Model: "), Build.MODEL, "\n"), "Product: "), Build.PRODUCT, "\n");
    }

    public static void c(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(i);
        throw new d.b.a.a.b.l.p.b(sb.toString(), parcel);
    }

    public static void c(Parcel parcel, int i, int i2) {
        if (i2 < 65535) {
            parcel.writeInt(i | (i2 << 16));
        } else {
            parcel.writeInt(i | (-65536));
            parcel.writeInt(i2);
        }
    }

    @TargetApi(16)
    public static String d() {
        StringBuilder sb = new StringBuilder();
        if (AppData.C) {
            for (int i : InputDevice.getDeviceIds()) {
                InputDevice device = InputDevice.getDevice(i);
                if (device != null) {
                    StringBuilder sbA = d.a.a.a.a.a("Device: ");
                    sbA.append(device.getName());
                    sbA.append("\n");
                    sb.append(sbA.toString());
                    sb.append("Id: " + device.getId() + "\n");
                    if (AppData.H) {
                        StringBuilder sbA2 = d.a.a.a.a.a("Descriptor: ");
                        sbA2.append(device.getDescriptor());
                        sbA2.append("\n");
                        sb.append(sbA2.toString());
                        if (device.getVibrator().hasVibrator()) {
                            sb.append("Vibrator: true\n");
                        }
                    }
                    StringBuilder sbA3 = d.a.a.a.a.a("Class: ");
                    int sources = device.getSources();
                    ArrayList arrayList = new ArrayList();
                    a(sources, 1, arrayList);
                    a(sources, 2, arrayList);
                    a(sources, 4, arrayList);
                    a(sources, 8, arrayList);
                    a(sources, 16, arrayList);
                    sbA3.append(TextUtils.join(RuntimeHttpUtils.COMMA, arrayList));
                    sbA3.append("\n");
                    sb.append(sbA3.toString());
                    List<InputDevice.MotionRange> listA = a(device);
                    if (listA.size() > 0) {
                        StringBuilder sbA4 = d.a.a.a.a.a("Axes: ");
                        sbA4.append(listA.size());
                        sbA4.append("\n");
                        sb.append(sbA4.toString());
                        for (InputDevice.MotionRange motionRange : listA) {
                            sb.append(AppData.E ? "  " + MotionEvent.axisToString(motionRange.getAxis()) + " (" + b(motionRange.getSource()) + ")" : "  Axis");
                            sb.append(": ( " + motionRange.getMin() + " , " + motionRange.getMax() + " )\n");
                        }
                    }
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }

    public static boolean d(Parcel parcel, int i) {
        b(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder e(Parcel parcel, int i) {
        int iG = g(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iG == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iG);
        return strongBinder;
    }

    public static TimeZone e() {
        return TimeZone.getTimeZone("UTC");
    }

    public static int f(Parcel parcel, int i) {
        b(parcel, i, 4);
        return parcel.readInt();
    }

    public static Calendar f() {
        return a(Calendar.getInstance());
    }

    public static int g(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    public static boolean g() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static void h(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + g(parcel, i));
    }

    public static int i(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void j(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }
}
