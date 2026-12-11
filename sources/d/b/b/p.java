package d.b.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f2252b = new a("DEFAULT", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f2253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p[] f2254d;

    public static enum a extends p {
        public a(String str, int i) {
            super(str, i, null);
        }
    }

    static {
        p pVar = new p("STRING", 1) { // from class: d.b.b.p.b
            {
                a aVar = null;
            }
        };
        f2253c = pVar;
        f2254d = new p[]{f2252b, pVar};
    }

    public /* synthetic */ p(String str, int i, a aVar) {
        super(str, i);
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f2254d.clone();
    }
}
