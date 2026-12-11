package d.b.b;

import com.amazonaws.util.RuntimeHttpUtils;
import java.lang.reflect.Field;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d.b.b.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f2246b = new a("IDENTITY", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f2247c = new c("UPPER_CAMEL_CASE", 1) { // from class: d.b.b.c.b
        {
            a aVar = null;
        }

        @Override // d.b.b.d
        public String a(Field field) {
            return c.a(field.getName());
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f2248d = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: d.b.b.c.c
        {
            a aVar = null;
        }

        @Override // d.b.b.d
        public String a(Field field) {
            return c.a(c.a(field.getName(), RuntimeHttpUtils.SPACE));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f2249e = new c("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: d.b.b.c.d
        {
            a aVar = null;
        }

        @Override // d.b.b.d
        public String a(Field field) {
            return c.a(field.getName(), "_").toLowerCase();
        }
    };
    public static final c f;
    public static final /* synthetic */ c[] g;

    public static enum a extends c {
        public a(String str, int i) {
            super(str, i, null);
        }

        @Override // d.b.b.d
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        c cVar = new c("LOWER_CASE_WITH_DASHES", 4) { // from class: d.b.b.c.e
            {
                a aVar = null;
            }

            @Override // d.b.b.d
            public String a(Field field) {
                return c.a(field.getName(), "-").toLowerCase();
            }
        };
        f = cVar;
        g = new c[]{f2246b, f2247c, f2248d, f2249e, cVar};
    }

    public /* synthetic */ c(String str, int i, a aVar) {
        super(str, i);
    }

    public static /* synthetic */ String a(String str) {
        char cCharAt;
        String strValueOf;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            cCharAt = str.charAt(i);
            if (i >= str.length() - 1 || Character.isLetter(cCharAt)) {
                break;
            }
            sb.append(cCharAt);
            i++;
        }
        if (i != str.length()) {
            if (Character.isUpperCase(cCharAt)) {
                return str;
            }
            char upperCase = Character.toUpperCase(cCharAt);
            int i2 = i + 1;
            if (i2 < str.length()) {
                strValueOf = upperCase + str.substring(i2);
            } else {
                strValueOf = String.valueOf(upperCase);
            }
            sb.append(strValueOf);
        }
        return sb.toString();
    }

    public static /* synthetic */ String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) g.clone();
    }
}
