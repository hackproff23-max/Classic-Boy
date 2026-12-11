package c.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends x implements v {
    @Override // c.n.v
    public <T extends u> T a(Class<T> cls) {
        throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
    }

    public abstract <T extends u> T a(String str, Class<T> cls);
}
