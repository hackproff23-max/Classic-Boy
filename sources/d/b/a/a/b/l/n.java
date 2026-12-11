package d.b.a.a.b.l;

import com.amazonaws.mobileconnectors.s3.transferutility.UploadTask;
import com.amazonaws.util.RuntimeHttpUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final List<String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1944b;

    public /* synthetic */ n(Object obj, c0 c0Var) {
        o.a(obj);
        this.f1944b = obj;
        this.a = new ArrayList();
    }

    public final n a(String str, Object obj) {
        List<String> list = this.a;
        o.a(str);
        String str2 = str;
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(strValueOf.length() + String.valueOf(str2).length() + 1);
        sb.append(str2);
        sb.append(UploadTask.OBJECT_TAG_KEY_VALUE_SEPARATOR);
        sb.append(strValueOf);
        list.add(sb.toString());
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(this.f1944b.getClass().getSimpleName());
        sb.append('{');
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.a.get(i));
            if (i < size - 1) {
                sb.append(RuntimeHttpUtils.COMMA);
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
