package com.portableandroid.classicboy.action;

import d.a.a.a.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Purchase {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f1798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1799e;

    public Purchase(String str, String str2, String str3) {
        this.a = str;
        this.f1799e = str2;
        JSONObject jSONObject = new JSONObject(this.f1799e);
        jSONObject.optString("orderId");
        jSONObject.optString("packageName");
        this.f1796b = jSONObject.optString("productId");
        jSONObject.optLong("purchaseTime");
        jSONObject.optInt("purchaseState");
        this.f1797c = jSONObject.optString("developerPayload");
        this.f1798d = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public String a() {
        return this.f1797c;
    }

    public String b() {
        return this.f1796b;
    }

    public String toString() {
        StringBuilder sbA = a.a("PurchaseInfo(type:");
        sbA.append(this.a);
        sbA.append("):");
        sbA.append(this.f1799e);
        return sbA.toString();
    }
}
