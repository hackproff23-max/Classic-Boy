package c.b.k;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import c.b.q.b0;
import c.b.q.u0;
import c.b.q.z;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class t {
    public static final String LOG_TAG = "AppCompatViewInflater";
    public final Object[] mConstructorArgs = new Object[2];
    public static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    public static final int[] sOnClickAttrs = {R.attr.onClick};
    public static final String[] sClassPrefixList = {"android.widget.", "android.view.", "android.webkit."};
    public static final c.e.j<String, Constructor<? extends View>> sConstructorMap = new c.e.j<>();

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Method f485d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Context f486e;

        public a(View view, String str) {
            this.f483b = view;
            this.f484c = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string;
            Method method;
            if (this.f485d != null) {
                break;
            }
            Context context = this.f483b.getContext();
            while (true) {
                if (context == null) {
                    int id = this.f483b.getId();
                    if (id == -1) {
                        string = "";
                    } else {
                        StringBuilder sbA = d.a.a.a.a.a(" with id '");
                        sbA.append(this.f483b.getContext().getResources().getResourceEntryName(id));
                        sbA.append("'");
                        string = sbA.toString();
                    }
                    StringBuilder sbA2 = d.a.a.a.a.a("Could not find method ");
                    sbA2.append(this.f484c);
                    sbA2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sbA2.append(this.f483b.getClass());
                    sbA2.append(string);
                    throw new IllegalStateException(sbA2.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f484c, View.class)) != null) {
                        this.f485d = method;
                        this.f486e = context;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            try {
                this.f485d.invoke(this.f486e, view);
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
            } catch (InvocationTargetException e3) {
                throw new IllegalStateException("Could not execute method for android:onClick", e3);
            }
        }
    }

    private void checkOnClickListener(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && c.h.l.p.u(view)) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sOnClickAttrs);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private View createViewByPrefix(Context context, String str, String str2) {
        String str3;
        Constructor<? extends View> orDefault = sConstructorMap.getOrDefault(str, null);
        if (orDefault == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            orDefault = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(sConstructorSignature);
            sConstructorMap.put(str, orDefault);
        }
        orDefault.setAccessible(true);
        return orDefault.newInstance(this.mConstructorArgs);
    }

    private View createViewFromTag(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            this.mConstructorArgs[0] = context;
            this.mConstructorArgs[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return createViewByPrefix(context, str, null);
            }
            for (int i = 0; i < sClassPrefixList.length; i++) {
                View viewCreateViewByPrefix = createViewByPrefix(context, str, sClassPrefixList[i]);
                if (viewCreateViewByPrefix != null) {
                    return viewCreateViewByPrefix;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr = this.mConstructorArgs;
            objArr[0] = null;
            objArr[1] = null;
        }
    }

    public static Context themifyContext(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.b.j.View, 0, 0);
        int resourceId = z ? typedArrayObtainStyledAttributes.getResourceId(c.b.j.View_android_theme, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(c.b.j.View_theme, 0)) != 0) {
            Log.i(LOG_TAG, "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            return ((context instanceof c.b.p.c) && ((c.b.p.c) context).a == resourceId) ? context : new c.b.p.c(context, resourceId);
        }
        return context;
    }

    private void verifyNotNull(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    public c.b.q.d createAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new c.b.q.d(context, attributeSet);
    }

    public c.b.q.f createButton(Context context, AttributeSet attributeSet) {
        return new c.b.q.f(context, attributeSet);
    }

    public c.b.q.g createCheckBox(Context context, AttributeSet attributeSet) {
        return new c.b.q.g(context, attributeSet);
    }

    public c.b.q.h createCheckedTextView(Context context, AttributeSet attributeSet) {
        return new c.b.q.h(context, attributeSet);
    }

    public c.b.q.k createEditText(Context context, AttributeSet attributeSet) {
        return new c.b.q.k(context, attributeSet);
    }

    public c.b.q.l createImageButton(Context context, AttributeSet attributeSet) {
        return new c.b.q.l(context, attributeSet);
    }

    public c.b.q.n createImageView(Context context, AttributeSet attributeSet) {
        return new c.b.q.n(context, attributeSet, 0);
    }

    public c.b.q.o createMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new c.b.q.o(context, attributeSet);
    }

    public c.b.q.r createRadioButton(Context context, AttributeSet attributeSet) {
        return new c.b.q.r(context, attributeSet, c.b.a.radioButtonStyle);
    }

    public c.b.q.s createRatingBar(Context context, AttributeSet attributeSet) {
        return new c.b.q.s(context, attributeSet);
    }

    public c.b.q.t createSeekBar(Context context, AttributeSet attributeSet) {
        return new c.b.q.t(context, attributeSet);
    }

    public c.b.q.w createSpinner(Context context, AttributeSet attributeSet) {
        return new c.b.q.w(context, attributeSet, c.b.a.spinnerStyle);
    }

    public z createTextView(Context context, AttributeSet attributeSet) {
        return new z(context, attributeSet);
    }

    public b0 createToggleButton(Context context, AttributeSet attributeSet) {
        return new b0(context, attributeSet);
    }

    public View createView(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    public final View createView(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View viewCreateTextView;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = themifyContext(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = u0.a(context2);
        }
        switch (str) {
            case "TextView":
                viewCreateTextView = createTextView(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "ImageView":
                viewCreateTextView = createImageView(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "Button":
                viewCreateTextView = createButton(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "EditText":
                viewCreateTextView = createEditText(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "Spinner":
                viewCreateTextView = createSpinner(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "ImageButton":
                viewCreateTextView = createImageButton(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "CheckBox":
                viewCreateTextView = createCheckBox(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "RadioButton":
                viewCreateTextView = createRadioButton(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "CheckedTextView":
                viewCreateTextView = createCheckedTextView(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "AutoCompleteTextView":
                viewCreateTextView = createAutoCompleteTextView(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "MultiAutoCompleteTextView":
                viewCreateTextView = createMultiAutoCompleteTextView(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "RatingBar":
                viewCreateTextView = createRatingBar(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "SeekBar":
                viewCreateTextView = createSeekBar(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            case "ToggleButton":
                viewCreateTextView = createToggleButton(context2, attributeSet);
                verifyNotNull(viewCreateTextView, str);
                break;
            default:
                viewCreateTextView = createView(context2, str, attributeSet);
                break;
        }
        if (viewCreateTextView == null && context != context2) {
            viewCreateTextView = createViewFromTag(context2, str, attributeSet);
        }
        if (viewCreateTextView != null) {
            checkOnClickListener(viewCreateTextView, attributeSet);
        }
        return viewCreateTextView;
    }
}
