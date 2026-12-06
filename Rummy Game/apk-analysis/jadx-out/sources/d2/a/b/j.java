package d2.a.b;

import java.io.IOException;

/* JADX INFO: compiled from: JStylerObj.java */
/* JADX INFO: loaded from: classes4.dex */
class j {
    public static final d a = new d(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f5593b = new e(0 == true ? 1 : 0);
    public static final c c = new c(0 == true ? 1 : 0);
    public static final b d = new b(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5594e = new a(0 == true ? 1 : 0);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class a implements g {
        private a() {
        }

        @Override // d2.a.b.j.g
        public void a(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt == '/') {
                        appendable.append("\\/");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 0) & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Error");
            }
        }

        /* synthetic */ a(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class b implements g {
        private b() {
        }

        @Override // d2.a.b.j.g
        public void a(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 0) & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Exeption");
            }
        }

        /* synthetic */ b(b bVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class c implements f {
        private c() {
        }

        @Override // d2.a.b.j.f
        public boolean a(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if (!j.c(cCharAt) && !j.f(cCharAt)) {
                for (int i = 1; i < length; i++) {
                    char cCharAt2 = str.charAt(i);
                    if (!j.e(cCharAt2) && !j.f(cCharAt2)) {
                    }
                }
                if (j.a(str)) {
                    return true;
                }
                char cCharAt3 = str.charAt(0);
                if ((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '-') {
                    int i2 = 1;
                    while (i2 < length) {
                        cCharAt3 = str.charAt(i2);
                        if (cCharAt3 < '0' || cCharAt3 > '9') {
                            break;
                        }
                        i2++;
                    }
                    if (i2 == length) {
                        return true;
                    }
                    if (cCharAt3 == '.') {
                        i2++;
                    }
                    while (i2 < length) {
                        cCharAt3 = str.charAt(i2);
                        if (cCharAt3 < '0' || cCharAt3 > '9') {
                            break;
                        }
                        i2++;
                    }
                    if (i2 == length) {
                        return true;
                    }
                    if (cCharAt3 == 'E' || cCharAt3 == 'e') {
                        i2++;
                        if (i2 == length) {
                            return false;
                        }
                        char cCharAt4 = str.charAt(i2);
                        if (cCharAt4 == '+' || cCharAt4 == '-') {
                            i2++;
                            str.charAt(i2);
                        }
                    }
                    if (i2 == length) {
                        return false;
                    }
                    while (i2 < length) {
                        char cCharAt5 = str.charAt(i2);
                        if (cCharAt5 < '0' || cCharAt5 > '9') {
                            break;
                        }
                        i2++;
                    }
                    if (i2 == length) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }

        /* synthetic */ c(c cVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class d implements f {
        private d() {
        }

        @Override // d2.a.b.j.f
        public boolean a(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-') {
                return true;
            }
            for (int i = 0; i < length; i++) {
                char cCharAt2 = str.charAt(i);
                if (j.b(cCharAt2) || j.c(cCharAt2) || j.d(cCharAt2) || j.f(cCharAt2)) {
                    return true;
                }
            }
            return j.a(str);
        }

        /* synthetic */ d(d dVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class e implements f {
        private e() {
        }

        @Override // d2.a.b.j.f
        public boolean a(String str) {
            return true;
        }

        /* synthetic */ e(e eVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: JStylerObj.java */
    public interface f {
        boolean a(String str);
    }

    /* JADX INFO: compiled from: JStylerObj.java */
    public interface g {
        void a(String str, Appendable appendable);
    }

    public static boolean a(String str) {
        if (str.length() < 3) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'n') {
            return str.equals("null");
        }
        if (cCharAt == 't') {
            return str.equals("true");
        }
        if (cCharAt == 'f') {
            return str.equals("false");
        }
        if (cCharAt == 'N') {
            return str.equals("NaN");
        }
        return false;
    }

    public static boolean b(char c2) {
        return c2 == '\r' || c2 == '\n' || c2 == '\t' || c2 == ' ';
    }

    public static boolean c(char c2) {
        return c2 == '{' || c2 == '[' || c2 == ',' || c2 == '}' || c2 == ']' || c2 == ':' || c2 == '\'' || c2 == '\"';
    }

    public static boolean d(char c2) {
        return c2 == '\b' || c2 == '\f' || c2 == '\n';
    }

    public static boolean e(char c2) {
        return c2 == '}' || c2 == ']' || c2 == ',' || c2 == ':';
    }

    public static boolean f(char c2) {
        if (c2 >= 0 && c2 <= 31) {
            return true;
        }
        if (c2 < 127 || c2 > 159) {
            return c2 >= 8192 && c2 <= 8447;
        }
        return true;
    }
}
