package c.h.j;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f1043d = e.f1056c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f1044e = Character.toString(8206);
    public static final String f = Character.toString(8207);
    public static final a g = new a(false, 2, f1043d);
    public static final a h = new a(true, 2, f1043d);
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f1046c;

    /* JADX INFO: renamed from: c.h.j.a$a, reason: collision with other inner class name */
    public static class C0025a {
        public static final byte[] f = new byte[1792];
        public final CharSequence a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public char f1050e;

        static {
            for (int i = 0; i < 1792; i++) {
                f[i] = Character.getDirectionality(i);
            }
        }

        public C0025a(CharSequence charSequence, boolean z) {
            this.a = charSequence;
            this.f1047b = z;
            this.f1048c = charSequence.length();
        }

        public byte a() {
            char cCharAt;
            char cCharAt2;
            char cCharAt3 = this.a.charAt(this.f1049d - 1);
            this.f1050e = cCharAt3;
            if (Character.isLowSurrogate(cCharAt3)) {
                int iCodePointBefore = Character.codePointBefore(this.a, this.f1049d);
                this.f1049d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f1049d--;
            char c2 = this.f1050e;
            byte directionality = c2 < 1792 ? f[c2] : Character.getDirectionality(c2);
            if (!this.f1047b) {
                return directionality;
            }
            char c3 = this.f1050e;
            if (c3 != '>') {
                if (c3 != ';') {
                    return directionality;
                }
                int i = this.f1049d;
                do {
                    int i2 = this.f1049d;
                    if (i2 <= 0) {
                        break;
                    }
                    CharSequence charSequence = this.a;
                    int i3 = i2 - 1;
                    this.f1049d = i3;
                    cCharAt = charSequence.charAt(i3);
                    this.f1050e = cCharAt;
                    if (cCharAt == '&') {
                        return (byte) 12;
                    }
                } while (cCharAt != ';');
                this.f1049d = i;
                this.f1050e = ';';
                return (byte) 13;
            }
            int i4 = this.f1049d;
            while (true) {
                int i5 = this.f1049d;
                if (i5 <= 0) {
                    break;
                }
                CharSequence charSequence2 = this.a;
                int i6 = i5 - 1;
                this.f1049d = i6;
                char cCharAt4 = charSequence2.charAt(i6);
                this.f1050e = cCharAt4;
                if (cCharAt4 == '<') {
                    return (byte) 12;
                }
                if (cCharAt4 == '>') {
                    break;
                }
                if (cCharAt4 == '\"' || cCharAt4 == '\'') {
                    char c4 = this.f1050e;
                    do {
                        int i7 = this.f1049d;
                        if (i7 <= 0) {
                            break;
                        }
                        CharSequence charSequence3 = this.a;
                        int i8 = i7 - 1;
                        this.f1049d = i8;
                        cCharAt2 = charSequence3.charAt(i8);
                        this.f1050e = cCharAt2;
                    } while (cCharAt2 != c4);
                }
            }
            this.f1049d = i4;
            this.f1050e = '>';
            return (byte) 13;
        }
    }

    public a(boolean z, int i, d dVar) {
        this.a = z;
        this.f1045b = i;
        this.f1046c = dVar;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        char cCharAt;
        char cCharAt2;
        C0025a c0025a = new C0025a(charSequence, false);
        c0025a.f1049d = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = c0025a.f1049d;
            if (i4 < c0025a.f1048c && i == 0) {
                char cCharAt3 = c0025a.a.charAt(i4);
                c0025a.f1050e = cCharAt3;
                if (Character.isHighSurrogate(cCharAt3)) {
                    int iCodePointAt = Character.codePointAt(c0025a.a, c0025a.f1049d);
                    c0025a.f1049d = Character.charCount(iCodePointAt) + c0025a.f1049d;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0025a.f1049d++;
                    char c2 = c0025a.f1050e;
                    directionality = c2 < 1792 ? C0025a.f[c2] : Character.getDirectionality(c2);
                    if (c0025a.f1047b) {
                        char c3 = c0025a.f1050e;
                        if (c3 == '<') {
                            int i5 = c0025a.f1049d;
                            while (true) {
                                int i6 = c0025a.f1049d;
                                if (i6 < c0025a.f1048c) {
                                    CharSequence charSequence2 = c0025a.a;
                                    c0025a.f1049d = i6 + 1;
                                    char cCharAt4 = charSequence2.charAt(i6);
                                    c0025a.f1050e = cCharAt4;
                                    if (cCharAt4 == '>') {
                                        directionality = 12;
                                    } else if (cCharAt4 == '\"' || cCharAt4 == '\'') {
                                        char c4 = c0025a.f1050e;
                                        do {
                                            int i7 = c0025a.f1049d;
                                            if (i7 >= c0025a.f1048c) {
                                                break;
                                            }
                                            CharSequence charSequence3 = c0025a.a;
                                            c0025a.f1049d = i7 + 1;
                                            cCharAt2 = charSequence3.charAt(i7);
                                            c0025a.f1050e = cCharAt2;
                                        } while (cCharAt2 != c4);
                                    }
                                } else {
                                    c0025a.f1049d = i5;
                                    c0025a.f1050e = '<';
                                    directionality = 13;
                                }
                            }
                        } else if (c3 == '&') {
                            do {
                                int i8 = c0025a.f1049d;
                                if (i8 < c0025a.f1048c) {
                                    CharSequence charSequence4 = c0025a.a;
                                    c0025a.f1049d = i8 + 1;
                                    cCharAt = charSequence4.charAt(i8);
                                    c0025a.f1050e = cCharAt;
                                }
                                directionality = 12;
                            } while (cCharAt != ';');
                            directionality = 12;
                        }
                    }
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i2 != 0) {
            return i2;
        }
        while (c0025a.f1049d > 0) {
            switch (c0025a.a()) {
                case 14:
                case 15:
                    if (i == i3) {
                        return -1;
                    }
                    i3--;
                    break;
                case 16:
                case 17:
                    if (i == i3) {
                        return 1;
                    }
                    i3--;
                    break;
                case 18:
                    i3++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static a a() {
        boolean z = f.a(Locale.getDefault()) == 1;
        d dVar = f1043d;
        if (dVar == f1043d) {
            return z ? h : g;
        }
        return new a(z, 2, dVar);
    }

    public static int b(CharSequence charSequence) {
        C0025a c0025a = new C0025a(charSequence, false);
        c0025a.f1049d = c0025a.f1048c;
        int i = 0;
        int i2 = 0;
        while (c0025a.f1049d > 0) {
            byte bA = c0025a.a();
            if (bA == 0) {
                if (i == 0) {
                    return -1;
                }
                if (i2 == 0) {
                    i2 = i;
                }
            } else if (bA == 1 || bA == 2) {
                if (i == 0) {
                    return 1;
                }
                if (i2 == 0) {
                    i2 = i;
                }
            } else if (bA != 9) {
                switch (bA) {
                    case 14:
                    case 15:
                        if (i2 == i) {
                            return -1;
                        }
                        i--;
                        break;
                    case 16:
                    case 17:
                        if (i2 == i) {
                            return 1;
                        }
                        i--;
                        break;
                    case 18:
                        i++;
                        break;
                    default:
                        if (i2 == 0) {
                            i2 = i;
                        }
                        break;
                }
            } else {
                continue;
            }
        }
        return 0;
    }
}
