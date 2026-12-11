package c.k.d;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public class p implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f1216b;

    public p(r rVar) {
        this.f1216b = rVar;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (l.class.getName().equals(str)) {
            return new l(context, attributeSet, this.f1216b);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.k.c.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(c.k.c.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(c.k.c.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(c.k.c.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !n.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentB = resourceId != -1 ? this.f1216b.b(resourceId) : null;
        if (fragmentB == null && string != null) {
            fragmentB = this.f1216b.b(string);
        }
        if (fragmentB == null && id != -1) {
            fragmentB = this.f1216b.b(id);
        }
        if (r.c(2)) {
            StringBuilder sbA = d.a.a.a.a.a("onCreateView: id=0x");
            sbA.append(Integer.toHexString(resourceId));
            sbA.append(" fname=");
            sbA.append(attributeValue);
            sbA.append(" existing=");
            sbA.append(fragmentB);
            Log.v("FragmentManager", sbA.toString());
        }
        if (fragmentB == null) {
            fragmentB = this.f1216b.g().a(context.getClassLoader(), attributeValue);
            fragmentB.n = true;
            fragmentB.w = resourceId != 0 ? resourceId : id;
            fragmentB.x = id;
            fragmentB.y = string;
            fragmentB.o = true;
            r rVar = this.f1216b;
            fragmentB.s = rVar;
            o<?> oVar = rVar.n;
            fragmentB.t = oVar;
            Context context2 = oVar.f1213c;
            fragmentB.a(attributeSet, fragmentB.f188c);
            this.f1216b.a(fragmentB);
            r rVar2 = this.f1216b;
            rVar2.a(fragmentB, rVar2.m);
        } else {
            if (fragmentB.o) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentB.o = true;
            o<?> oVar2 = this.f1216b.n;
            fragmentB.t = oVar2;
            Context context3 = oVar2.f1213c;
            fragmentB.a(attributeSet, fragmentB.f188c);
        }
        r rVar3 = this.f1216b;
        if (rVar3.m >= 1 || !fragmentB.n) {
            r rVar4 = this.f1216b;
            rVar4.a(fragmentB, rVar4.m);
        } else {
            rVar3.a(fragmentB, 1);
        }
        View view2 = fragmentB.H;
        if (view2 == null) {
            throw new IllegalStateException(d.a.a.a.a.a("Fragment ", attributeValue, " did not create a view."));
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentB.H.getTag() == null) {
            fragmentB.H.setTag(string);
        }
        return fragmentB.H;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
