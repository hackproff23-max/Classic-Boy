package d.b.b;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends JsonElement implements Iterable<JsonElement> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<JsonElement> f2250b = new ArrayList();

    @Override // com.google.gson.JsonElement
    public String a() {
        if (this.f2250b.size() == 1) {
            return this.f2250b.get(0).a();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof i) && ((i) obj).f2250b.equals(this.f2250b));
    }

    public int hashCode() {
        return this.f2250b.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.f2250b.iterator();
    }
}
