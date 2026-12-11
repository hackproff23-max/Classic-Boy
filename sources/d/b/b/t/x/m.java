package d.b.b.t.x;

import com.amazonaws.services.s3.internal.Constants;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final d.b.b.q<StringBuffer> A;
    public static final d.b.b.r B;
    public static final d.b.b.q<URL> C;
    public static final d.b.b.r D;
    public static final d.b.b.q<URI> E;
    public static final d.b.b.r F;
    public static final d.b.b.q<InetAddress> G;
    public static final d.b.b.r H;
    public static final d.b.b.q<UUID> I;
    public static final d.b.b.r J;
    public static final d.b.b.r K;
    public static final d.b.b.q<Calendar> L;
    public static final d.b.b.r M;
    public static final d.b.b.q<Locale> N;
    public static final d.b.b.r O;
    public static final d.b.b.q<JsonElement> P;
    public static final d.b.b.r Q;
    public static final d.b.b.r R;
    public static final d.b.b.q<Class> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d.b.b.r f2315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d.b.b.q<BitSet> f2316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d.b.b.r f2317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d.b.b.q<Boolean> f2318e;
    public static final d.b.b.q<Boolean> f;
    public static final d.b.b.r g;
    public static final d.b.b.q<Number> h;
    public static final d.b.b.r i;
    public static final d.b.b.q<Number> j;
    public static final d.b.b.r k;
    public static final d.b.b.q<Number> l;
    public static final d.b.b.r m;
    public static final d.b.b.q<Number> n;
    public static final d.b.b.q<Number> o;
    public static final d.b.b.q<Number> p;
    public static final d.b.b.q<Number> q;
    public static final d.b.b.r r;
    public static final d.b.b.q<Character> s;
    public static final d.b.b.r t;
    public static final d.b.b.q<String> u;
    public static final d.b.b.q<BigDecimal> v;
    public static final d.b.b.q<BigInteger> w;
    public static final d.b.b.r x;
    public static final d.b.b.q<StringBuilder> y;
    public static final d.b.b.r z;

    public static class a extends d.b.b.q<Number> {
        @Override // d.b.b.q
        public Number a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return Double.valueOf(jsonReader.j());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.a(number);
        }
    }

    public static class b extends d.b.b.q<Number> {
        @Override // d.b.b.q
        public Number a(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenQ = jsonReader.q();
            int iOrdinal = jsonTokenQ.ordinal();
            if (iOrdinal == 6) {
                return new d.b.b.t.o(jsonReader.o());
            }
            if (iOrdinal == 8) {
                jsonReader.n();
                return null;
            }
            throw new d.b.b.o("Expecting number, got: " + jsonTokenQ);
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.a(number);
        }
    }

    public static class c extends d.b.b.q<Character> {
        @Override // d.b.b.q
        public Character a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            String strO = jsonReader.o();
            if (strO.length() == 1) {
                return Character.valueOf(strO.charAt(0));
            }
            throw new d.b.b.o(d.a.a.a.a.b("Expecting character, got: ", strO));
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Character ch) throws IOException {
            Character ch2 = ch;
            jsonWriter.c(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    public static class d extends d.b.b.q<String> {
        @Override // d.b.b.q
        public String a(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenQ = jsonReader.q();
            if (jsonTokenQ != JsonToken.NULL) {
                return jsonTokenQ == JsonToken.BOOLEAN ? Boolean.toString(jsonReader.i()) : jsonReader.o();
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, String str) throws IOException {
            jsonWriter.c(str);
        }
    }

    public static class e extends d.b.b.q<BigDecimal> {
        @Override // d.b.b.q
        public BigDecimal a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            try {
                return new BigDecimal(jsonReader.o());
            } catch (NumberFormatException e2) {
                throw new d.b.b.o(e2);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
            jsonWriter.a(bigDecimal);
        }
    }

    public static class f extends d.b.b.q<BigInteger> {
        @Override // d.b.b.q
        public BigInteger a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            try {
                return new BigInteger(jsonReader.o());
            } catch (NumberFormatException e2) {
                throw new d.b.b.o(e2);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
            jsonWriter.a(bigInteger);
        }
    }

    public static class g extends d.b.b.q<StringBuilder> {
        @Override // d.b.b.q
        public StringBuilder a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return new StringBuilder(jsonReader.o());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, StringBuilder sb) throws IOException {
            StringBuilder sb2 = sb;
            jsonWriter.c(sb2 == null ? null : sb2.toString());
        }
    }

    public static class h extends d.b.b.q<StringBuffer> {
        @Override // d.b.b.q
        public StringBuffer a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return new StringBuffer(jsonReader.o());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
            StringBuffer stringBuffer2 = stringBuffer;
            jsonWriter.c(stringBuffer2 == null ? null : stringBuffer2.toString());
        }
    }

    public static class i extends d.b.b.q<URL> {
        @Override // d.b.b.q
        public URL a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            String strO = jsonReader.o();
            if (Constants.NULL_VERSION_ID.equals(strO)) {
                return null;
            }
            return new URL(strO);
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, URL url) throws IOException {
            URL url2 = url;
            jsonWriter.c(url2 == null ? null : url2.toExternalForm());
        }
    }

    public static class j extends d.b.b.q<URI> {
        @Override // d.b.b.q
        public URI a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            try {
                String strO = jsonReader.o();
                if (Constants.NULL_VERSION_ID.equals(strO)) {
                    return null;
                }
                return new URI(strO);
            } catch (URISyntaxException e2) {
                throw new d.b.b.j(e2);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, URI uri) throws IOException {
            URI uri2 = uri;
            jsonWriter.c(uri2 == null ? null : uri2.toASCIIString());
        }
    }

    public static class k extends d.b.b.q<Class> {
        @Override // d.b.b.q
        public Class a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Class cls) throws IOException {
            Class cls2 = cls;
            if (cls2 == null) {
                jsonWriter.f();
                return;
            }
            StringBuilder sbA = d.a.a.a.a.a("Attempted to serialize java.lang.Class: ");
            sbA.append(cls2.getName());
            sbA.append(". Forgot to register a type adapter?");
            throw new UnsupportedOperationException(sbA.toString());
        }
    }

    public static class l extends d.b.b.q<InetAddress> {
        @Override // d.b.b.q
        public InetAddress a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return InetAddress.getByName(jsonReader.o());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
            InetAddress inetAddress2 = inetAddress;
            jsonWriter.c(inetAddress2 == null ? null : inetAddress2.getHostAddress());
        }
    }

    /* JADX INFO: renamed from: d.b.b.t.x.m$m, reason: collision with other inner class name */
    public static class C0087m extends d.b.b.q<UUID> {
        @Override // d.b.b.q
        public UUID a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return UUID.fromString(jsonReader.o());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, UUID uuid) throws IOException {
            UUID uuid2 = uuid;
            jsonWriter.c(uuid2 == null ? null : uuid2.toString());
        }
    }

    public static class n implements d.b.b.r {

        public class a extends d.b.b.q<Timestamp> {
            public final /* synthetic */ d.b.b.q a;

            public a(n nVar, d.b.b.q qVar) {
                this.a = qVar;
            }

            @Override // d.b.b.q
            public Timestamp a(JsonReader jsonReader) {
                Date date = (Date) this.a.a(jsonReader);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // d.b.b.q
            public void a(JsonWriter jsonWriter, Timestamp timestamp) {
                this.a.a(jsonWriter, timestamp);
            }
        }

        @Override // d.b.b.r
        public <T> d.b.b.q<T> a(Gson gson, d.b.b.u.a<T> aVar) {
            if (aVar.a != Timestamp.class) {
                return null;
            }
            if (gson != null) {
                return new a(this, gson.a((d.b.b.u.a) new d.b.b.u.a<>(Date.class)));
            }
            throw null;
        }
    }

    public static class o extends d.b.b.q<Calendar> {
        @Override // d.b.b.q
        public Calendar a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            jsonReader.b();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (jsonReader.q() != JsonToken.END_OBJECT) {
                String strM = jsonReader.m();
                int iK = jsonReader.k();
                if ("year".equals(strM)) {
                    i = iK;
                } else if ("month".equals(strM)) {
                    i2 = iK;
                } else if ("dayOfMonth".equals(strM)) {
                    i3 = iK;
                } else if ("hourOfDay".equals(strM)) {
                    i4 = iK;
                } else if ("minute".equals(strM)) {
                    i5 = iK;
                } else if ("second".equals(strM)) {
                    i6 = iK;
                }
            }
            jsonReader.f();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Calendar calendar) throws IOException {
            Calendar calendar2 = calendar;
            if (calendar2 == null) {
                jsonWriter.f();
                return;
            }
            jsonWriter.b();
            jsonWriter.a("year");
            jsonWriter.a(calendar2.get(1));
            jsonWriter.a("month");
            jsonWriter.a(calendar2.get(2));
            jsonWriter.a("dayOfMonth");
            jsonWriter.a(calendar2.get(5));
            jsonWriter.a("hourOfDay");
            jsonWriter.a(calendar2.get(11));
            jsonWriter.a("minute");
            jsonWriter.a(calendar2.get(12));
            jsonWriter.a("second");
            jsonWriter.a(calendar2.get(13));
            jsonWriter.d();
        }
    }

    public static class p extends d.b.b.q<Locale> {
        @Override // d.b.b.q
        public Locale a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.o(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Locale locale) throws IOException {
            Locale locale2 = locale;
            jsonWriter.c(locale2 == null ? null : locale2.toString());
        }
    }

    public static class q extends d.b.b.q<JsonElement> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.b.b.q
        public JsonElement a(JsonReader jsonReader) throws IOException {
            int iOrdinal = jsonReader.q().ordinal();
            if (iOrdinal == 0) {
                d.b.b.i iVar = new d.b.b.i();
                jsonReader.a();
                while (jsonReader.h()) {
                    JsonElement jsonElementA = a(jsonReader);
                    if (jsonElementA == null) {
                        jsonElementA = d.b.b.k.a;
                    }
                    iVar.f2250b.add(jsonElementA);
                }
                jsonReader.e();
                return iVar;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 5) {
                    return new d.b.b.n(jsonReader.o());
                }
                if (iOrdinal == 6) {
                    return new d.b.b.n(new d.b.b.t.o(jsonReader.o()));
                }
                if (iOrdinal == 7) {
                    return new d.b.b.n(Boolean.valueOf(jsonReader.i()));
                }
                if (iOrdinal != 8) {
                    throw new IllegalArgumentException();
                }
                jsonReader.n();
                return d.b.b.k.a;
            }
            d.b.b.l lVar = new d.b.b.l();
            jsonReader.b();
            while (jsonReader.h()) {
                String strM = jsonReader.m();
                JsonElement jsonElementA2 = a(jsonReader);
                if (jsonElementA2 == null) {
                    jsonElementA2 = d.b.b.k.a;
                }
                lVar.a.put(strM, jsonElementA2);
            }
            jsonReader.f();
            return lVar;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, JsonElement jsonElement) throws IOException {
            if (jsonElement == null || (jsonElement instanceof d.b.b.k)) {
                jsonWriter.f();
                return;
            }
            boolean z = jsonElement instanceof d.b.b.n;
            if (z) {
                if (!z) {
                    throw new IllegalStateException("This is not a JSON Primitive.");
                }
                d.b.b.n nVar = (d.b.b.n) jsonElement;
                Object obj = nVar.a;
                if (obj instanceof Number) {
                    jsonWriter.a(nVar.c());
                    return;
                } else if (obj instanceof Boolean) {
                    jsonWriter.b(nVar.b());
                    return;
                } else {
                    jsonWriter.c(nVar.a());
                    return;
                }
            }
            boolean z2 = jsonElement instanceof d.b.b.i;
            if (z2) {
                jsonWriter.a();
                if (!z2) {
                    throw new IllegalStateException("This is not a JSON Array.");
                }
                Iterator<JsonElement> it = ((d.b.b.i) jsonElement).iterator();
                while (it.hasNext()) {
                    a(jsonWriter, it.next());
                }
                jsonWriter.c();
                return;
            }
            boolean z3 = jsonElement instanceof d.b.b.l;
            if (!z3) {
                StringBuilder sbA = d.a.a.a.a.a("Couldn't write ");
                sbA.append(jsonElement.getClass());
                throw new IllegalArgumentException(sbA.toString());
            }
            jsonWriter.b();
            if (!z3) {
                throw new IllegalStateException("Not a JSON Object: " + jsonElement);
            }
            for (Map.Entry<String, JsonElement> entry : ((d.b.b.l) jsonElement).a.entrySet()) {
                jsonWriter.a(entry.getKey());
                a(jsonWriter, entry.getValue());
            }
            jsonWriter.d();
        }
    }

    public static class r extends d.b.b.q<BitSet> {
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:24:0x005a  */
        @Override // d.b.b.q
        public BitSet a(JsonReader jsonReader) throws IOException {
            boolean zI;
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            BitSet bitSet = new BitSet();
            jsonReader.a();
            JsonToken jsonTokenQ = jsonReader.q();
            int i = 0;
            while (jsonTokenQ != JsonToken.END_ARRAY) {
                int iOrdinal = jsonTokenQ.ordinal();
                if (iOrdinal == 5) {
                    String strO = jsonReader.o();
                    try {
                        if (Integer.parseInt(strO) != 0) {
                            zI = true;
                        } else {
                            zI = false;
                        }
                    } catch (NumberFormatException unused) {
                        throw new d.b.b.o(d.a.a.a.a.b("Error: Expecting: bitset number value (1, 0), Found: ", strO));
                    }
                } else if (iOrdinal != 6) {
                    if (iOrdinal != 7) {
                        throw new d.b.b.o("Invalid bitset value type: " + jsonTokenQ);
                    }
                    zI = jsonReader.i();
                } else if (jsonReader.k() != 0) {
                    zI = true;
                } else {
                    zI = false;
                }
                if (zI) {
                    bitSet.set(i);
                }
                i++;
                jsonTokenQ = jsonReader.q();
            }
            jsonReader.e();
            return bitSet;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
            BitSet bitSet2 = bitSet;
            if (bitSet2 == null) {
                jsonWriter.f();
                return;
            }
            jsonWriter.a();
            for (int i = 0; i < bitSet2.length(); i++) {
                jsonWriter.a(bitSet2.get(i) ? 1L : 0L);
            }
            jsonWriter.c();
        }
    }

    public static class s extends d.b.b.q<Boolean> {
        @Override // d.b.b.q
        public Boolean a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return Boolean.valueOf(jsonReader.q() == JsonToken.STRING ? Boolean.parseBoolean(jsonReader.o()) : jsonReader.i());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Boolean bool) throws IOException {
            Boolean bool2 = bool;
            if (bool2 == null) {
                jsonWriter.f();
            } else {
                jsonWriter.b(bool2.booleanValue());
            }
        }
    }

    public static class t extends d.b.b.q<Boolean> {
        @Override // d.b.b.q
        public Boolean a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return Boolean.valueOf(jsonReader.o());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Boolean bool) throws IOException {
            Boolean bool2 = bool;
            jsonWriter.c(bool2 == null ? Constants.NULL_VERSION_ID : bool2.toString());
        }
    }

    public static class u extends d.b.b.q<Number> {
        @Override // d.b.b.q
        public Number a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            try {
                return Byte.valueOf((byte) jsonReader.k());
            } catch (NumberFormatException e2) {
                throw new d.b.b.o(e2);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.a(number);
        }
    }

    public static class v extends d.b.b.q<Number> {
        @Override // d.b.b.q
        public Number a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            try {
                return Short.valueOf((short) jsonReader.k());
            } catch (NumberFormatException e2) {
                throw new d.b.b.o(e2);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.a(number);
        }
    }

    public static class w extends d.b.b.q<Number> {
        @Override // d.b.b.q
        public Number a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            try {
                return Integer.valueOf(jsonReader.k());
            } catch (NumberFormatException e2) {
                throw new d.b.b.o(e2);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.a(number);
        }
    }

    public static class x extends d.b.b.q<Number> {
        @Override // d.b.b.q
        public Number a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() == JsonToken.NULL) {
                jsonReader.n();
                return null;
            }
            try {
                return Long.valueOf(jsonReader.l());
            } catch (NumberFormatException e2) {
                throw new d.b.b.o(e2);
            }
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.a(number);
        }
    }

    public static class y extends d.b.b.q<Number> {
        @Override // d.b.b.q
        public Number a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return Float.valueOf((float) jsonReader.j());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.a(number);
        }
    }

    public static final class z<T extends Enum<T>> extends d.b.b.q<T> {
        public final Map<String, T> a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<T, String> f2319b = new HashMap();

        public z(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    d.b.b.s.a aVar = (d.b.b.s.a) cls.getField(strName).getAnnotation(d.b.b.s.a.class);
                    strName = aVar != null ? aVar.value() : strName;
                    this.a.put(strName, t);
                    this.f2319b.put(t, strName);
                }
            } catch (NoSuchFieldException unused) {
                throw new AssertionError();
            }
        }

        @Override // d.b.b.q
        public Object a(JsonReader jsonReader) throws IOException {
            if (jsonReader.q() != JsonToken.NULL) {
                return this.a.get(jsonReader.o());
            }
            jsonReader.n();
            return null;
        }

        @Override // d.b.b.q
        public void a(JsonWriter jsonWriter, Object obj) throws IOException {
            Enum r3 = (Enum) obj;
            jsonWriter.c(r3 == null ? null : this.f2319b.get(r3));
        }
    }

    static {
        k kVar = new k();
        a = kVar;
        f2315b = new d.b.b.t.x.o(Class.class, kVar);
        r rVar = new r();
        f2316c = rVar;
        f2317d = new d.b.b.t.x.o(BitSet.class, rVar);
        f2318e = new s();
        f = new t();
        g = new d.b.b.t.x.p(Boolean.TYPE, Boolean.class, f2318e);
        h = new u();
        i = new d.b.b.t.x.p(Byte.TYPE, Byte.class, h);
        j = new v();
        k = new d.b.b.t.x.p(Short.TYPE, Short.class, j);
        l = new w();
        m = new d.b.b.t.x.p(Integer.TYPE, Integer.class, l);
        n = new x();
        o = new y();
        p = new a();
        b bVar = new b();
        q = bVar;
        r = new d.b.b.t.x.o(Number.class, bVar);
        s = new c();
        t = new d.b.b.t.x.p(Character.TYPE, Character.class, s);
        u = new d();
        v = new e();
        w = new f();
        x = new d.b.b.t.x.o(String.class, u);
        g gVar = new g();
        y = gVar;
        z = new d.b.b.t.x.o(StringBuilder.class, gVar);
        h hVar = new h();
        A = hVar;
        B = new d.b.b.t.x.o(StringBuffer.class, hVar);
        i iVar = new i();
        C = iVar;
        D = new d.b.b.t.x.o(URL.class, iVar);
        j jVar = new j();
        E = jVar;
        F = new d.b.b.t.x.o(URI.class, jVar);
        l lVar = new l();
        G = lVar;
        H = new d.b.b.t.x.r(InetAddress.class, lVar);
        C0087m c0087m = new C0087m();
        I = c0087m;
        J = new d.b.b.t.x.o(UUID.class, c0087m);
        K = new n();
        o oVar = new o();
        L = oVar;
        M = new d.b.b.t.x.q(Calendar.class, GregorianCalendar.class, oVar);
        p pVar = new p();
        N = pVar;
        O = new d.b.b.t.x.o(Locale.class, pVar);
        q qVar = new q();
        P = qVar;
        Q = new d.b.b.t.x.r(JsonElement.class, qVar);
        R = new d.b.b.t.x.n();
    }
}
