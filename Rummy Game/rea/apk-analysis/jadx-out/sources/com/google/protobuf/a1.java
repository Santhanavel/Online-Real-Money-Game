package com.google.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes2.dex */
final class a1 implements l0 {
    private final n0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4920b;
    private final Object[] c;
    private final int d;

    a1(n0 n0Var, String str, Object[] objArr) {
        String str2;
        Throwable e2;
        char cCharAt;
        this.a = n0Var;
        this.f4920b = str;
        this.c = objArr;
        int i = 1;
        try {
            cCharAt = str.charAt(0);
        } catch (StringIndexOutOfBoundsException unused) {
            char[] charArray = str.toCharArray();
            String str3 = new String(charArray);
            try {
                try {
                    cCharAt = str3.charAt(0);
                    str = str3;
                } catch (StringIndexOutOfBoundsException unused2) {
                    char[] cArr = new char[str3.length()];
                    str3.getChars(0, str3.length(), cArr, 0);
                    str2 = new String(cArr);
                    try {
                        cCharAt = str2.charAt(0);
                        str = str2;
                    } catch (ArrayIndexOutOfBoundsException e3) {
                        e2 = e3;
                        throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e2);
                    } catch (StringIndexOutOfBoundsException e4) {
                        e2 = e4;
                        throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e2);
                    }
                }
            } catch (ArrayIndexOutOfBoundsException | StringIndexOutOfBoundsException e5) {
                str2 = str3;
                e2 = e5;
                throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e2);
            }
        }
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        while (true) {
            int i4 = i + 1;
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 55296) {
                this.d = (cCharAt2 << i3) | i2;
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i = i4;
            }
        }
    }

    @Override // com.google.protobuf.l0
    public boolean a() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.protobuf.l0
    public n0 b() {
        return this.a;
    }

    @Override // com.google.protobuf.l0
    public ProtoSyntax c() {
        return (this.d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    Object[] d() {
        return this.c;
    }

    String e() {
        return this.f4920b;
    }
}
