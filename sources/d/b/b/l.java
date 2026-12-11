package d.b.b;

import com.google.gson.JsonElement;

/* JADX INFO: loaded from: classes.dex */
public final class l extends JsonElement {
    public final d.b.b.t.p<String, JsonElement> a = new d.b.b.t.p<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof l) && ((l) obj).a.equals(this.a));
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
