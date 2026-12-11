package d.c.a.i0;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2378b;

    public h(String str, String str2) {
        this.f2378b = str2;
        JSONObject jSONObject = new JSONObject(this.f2378b);
        this.a = jSONObject.optString("productId");
        jSONObject.optString(TransferTable.COLUMN_TYPE);
        jSONObject.optString("price");
        jSONObject.optString("title");
        jSONObject.optString("description");
    }

    public String toString() {
        StringBuilder sbA = d.a.a.a.a.a("SkuDetails:");
        sbA.append(this.f2378b);
        return sbA.toString();
    }
}
