package androidx.core.e;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: compiled from: BidiFormatter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    static final e d = f.c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f1224e = Character.toString(8206);
    private static final String f = Character.toString(8207);
    static final a g = new a(false, 2, d);
    static final a h = new a(true, 2, d);
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1225b;
    private final e c;

    /* JADX INFO: renamed from: androidx.core.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BidiFormatter.java */
    public static final class C0037a {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1226b;
        private e c;

        public C0037a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z) {
            return z ? a.h : a.g;
        }

        private void c(boolean z) {
            this.a = z;
            this.c = a.d;
            this.f1226b = 2;
        }

        public a a() {
            return (this.f1226b == 2 && this.c == a.d) ? b(this.a) : new a(this.a, this.f1226b, this.c);
        }
    }

    /* JADX INFO: compiled from: BidiFormatter.java */
    private static class b {
        private static final byte[] f = new byte[1792];
        private final CharSequence a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f1227b;
        private final int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f1228e;

        static {
            for (int i = 0; i < 1792; i++) {
                f[i] = Character.getDirectionality(i);
            }
        }

        b(CharSequence charSequence, boolean z) {
            this.a = charSequence;
            this.f1227b = z;
            this.c = charSequence.length();
        }

        private static byte c(char c) {
            return c < 1792 ? f[c] : Character.getDirectionality(c);
        }

        private byte f() {
            char cCharAt;
            int i = this.d;
            do {
                int i2 = this.d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.a;
                int i3 = i2 - 1;
                this.d = i3;
                cCharAt = charSequence.charAt(i3);
                this.f1228e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.d = i;
            this.f1228e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i = this.d;
                if (i >= this.c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.a;
                this.d = i + 1;
                cCharAt = charSequence.charAt(i);
                this.f1228e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i = this.d;
            while (true) {
                int i2 = this.d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.a;
                int i3 = i2 - 1;
                this.d = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.f1228e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    char c = this.f1228e;
                    do {
                        int i4 = this.d;
                        if (i4 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.a;
                        int i5 = i4 - 1;
                        this.d = i5;
                        cCharAt = charSequence2.charAt(i5);
                        this.f1228e = cCharAt;
                    } while (cCharAt != c);
                }
            }
            this.d = i;
            this.f1228e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i = this.d;
            while (true) {
                int i2 = this.d;
                if (i2 >= this.c) {
                    this.d = i;
                    this.f1228e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.a;
                this.d = i2 + 1;
                char cCharAt2 = charSequence.charAt(i2);
                this.f1228e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    char c = this.f1228e;
                    do {
                        int i3 = this.d;
                        if (i3 >= this.c) {
                            break;
                        }
                        CharSequence charSequence2 = this.a;
                        this.d = i3 + 1;
                        cCharAt = charSequence2.charAt(i3);
                        this.f1228e = cCharAt;
                    } while (cCharAt != c);
                }
            }
        }

        byte a() {
            char cCharAt = this.a.charAt(this.d - 1);
            this.f1228e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.a, this.d);
                this.d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.d--;
            byte bC = c(this.f1228e);
            if (!this.f1227b) {
                return bC;
            }
            char c = this.f1228e;
            if (c == '>') {
                return h();
            }
            return c == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.a.charAt(this.d);
            this.f1228e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.a, this.d);
                this.d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.d++;
            byte bC = c(this.f1228e);
            if (!this.f1227b) {
                return bC;
            }
            char c = this.f1228e;
            if (c == '<') {
                return i();
            }
            return c == '&' ? g() : bC;
        }

        int d() {
            this.d = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.d < this.c && i == 0) {
                byte b2 = b();
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (b2 != 9) {
                        switch (b2) {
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
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                    default:
                        continue;
                }
                i3--;
            }
            return 0;
        }

        int e() {
            this.d = this.c;
            int i = 0;
            int i2 = 0;
            while (this.d > 0) {
                byte bA = a();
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

    a(boolean z, int i, e eVar) {
        this.a = z;
        this.f1225b = i;
        this.c = eVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0037a().a();
    }

    static boolean e(Locale locale) {
        return g.b(locale) == 1;
    }

    private String f(CharSequence charSequence, e eVar) {
        boolean zA = eVar.a(charSequence, 0, charSequence.length());
        if (!this.a && (zA || b(charSequence) == 1)) {
            return f1224e;
        }
        if (this.a) {
            return (!zA || b(charSequence) == -1) ? f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, e eVar) {
        boolean zA = eVar.a(charSequence, 0, charSequence.length());
        if (!this.a && (zA || a(charSequence) == 1)) {
            return f1224e;
        }
        if (this.a) {
            return (!zA || a(charSequence) == -1) ? f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f1225b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.c, true);
    }

    public CharSequence i(CharSequence charSequence, e eVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = eVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zA ? f.f1233b : f.a));
        }
        if (zA != this.a) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zA ? f.f1233b : f.a));
        }
        return spannableStringBuilder;
    }
}
