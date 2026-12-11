package c.h.i;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f1014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1015e;
    public final String f;

    public a(String str, String str2, String str3, List<List<byte[]>> list) {
        if (str == null) {
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            throw null;
        }
        this.f1012b = str2;
        if (str3 == null) {
            throw null;
        }
        this.f1013c = str3;
        if (list == null) {
            throw null;
        }
        this.f1014d = list;
        this.f1015e = 0;
        this.f = str + "-" + this.f1012b + "-" + this.f1013c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sbA = d.a.a.a.a.a("FontRequest {mProviderAuthority: ");
        sbA.append(this.a);
        sbA.append(", mProviderPackage: ");
        sbA.append(this.f1012b);
        sbA.append(", mQuery: ");
        sbA.append(this.f1013c);
        sbA.append(", mCertificates:");
        sb.append(sbA.toString());
        for (int i = 0; i < this.f1014d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f1014d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f1015e);
        return sb.toString();
    }
}
