package f2.e0;

import f2.f;
import f2.i;
import f2.z;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:138:0x012f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0135  */
    /* JADX WARN: Code duplicated, block: B:143:0x0139  */
    /* JADX WARN: Code duplicated, block: B:144:0x013b  */
    /* JADX WARN: Code duplicated, block: B:209:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:212:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:214:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:215:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:228:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x006b  */
    /* JADX WARN: Code duplicated, block: B:46:0x006d  */
    /* JADX WARN: Code duplicated, block: B:81:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:86:0x00bc  */
    public static final int c(byte[] bArr, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int length = bArr.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            byte b2 = bArr[i7];
            if (b2 >= 0) {
                int i10 = i9 + 1;
                if (i9 == i) {
                    return i8;
                }
                if (b2 != 10 && b2 != 13) {
                    if (!((b2 >= 0 && 31 >= b2) || (127 <= b2 && 159 >= b2))) {
                    }
                    return -1;
                }
                if (b2 == 65533) {
                    return -1;
                }
                i8 += b2 < 65536 ? 1 : 2;
                i7++;
                while (true) {
                    i9 = i10;
                    if (i7 >= length || bArr[i7] < 0) {
                        break;
                    }
                    int i11 = i7 + 1;
                    byte b3 = bArr[i7];
                    i10 = i9 + 1;
                    if (i9 == i) {
                        return i8;
                    }
                    if (b3 != 10 && b3 != 13) {
                        if (!((b3 >= 0 && 31 >= b3) || (127 <= b3 && 159 >= b3))) {
                            if (b3 == 65533) {
                                if (b3 < 65536) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                i8 += i2;
                                i7 = i11;
                            }
                        }
                    } else if (b3 == 65533) {
                        if (b3 < 65536) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        i8 += i2;
                        i7 = i11;
                    }
                    return -1;
                }
            }
            if ((b2 >> 5) == -2) {
                int i12 = i7 + 1;
                if (length <= i12) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                byte b4 = bArr[i7];
                byte b5 = bArr[i12];
                if (!((b5 & 192) == 128)) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                int i13 = (b5 ^ 3968) ^ (b4 << 6);
                if (i13 < 128) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                i3 = i9 + 1;
                if (i9 == i) {
                    return i8;
                }
                if (i13 != 10 && i13 != 13) {
                    if (!((i13 >= 0 && 31 >= i13) || (127 <= i13 && 159 >= i13))) {
                        if (i13 == 65533) {
                            if (i13 < 65536) {
                                i6 = 1;
                            } else {
                                i6 = 2;
                            }
                            i8 += i6;
                            q qVar = q.a;
                            i7 += 2;
                        }
                    }
                } else if (i13 == 65533) {
                    if (i13 < 65536) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    i8 += i6;
                    q qVar2 = q.a;
                    i7 += 2;
                }
                return -1;
            }
            if ((b2 >> 4) == -2) {
                int i14 = i7 + 2;
                if (length <= i14) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                byte b6 = bArr[i7];
                byte b7 = bArr[i7 + 1];
                if (!((b7 & 192) == 128)) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                byte b8 = bArr[i14];
                if (!((b8 & 192) == 128)) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                int i15 = ((b8 ^ (-123008)) ^ (b7 << 6)) ^ (b6 << 12);
                if (i15 < 2048) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                if (55296 <= i15 && 57343 >= i15) {
                    if (i9 == i) {
                        return i8;
                    }
                    return -1;
                }
                i3 = i9 + 1;
                if (i9 == i) {
                    return i8;
                }
                if (i15 != 10 && i15 != 13) {
                    if (!((i15 >= 0 && 31 >= i15) || (127 <= i15 && 159 >= i15))) {
                        if (i15 == 65533) {
                            if (i15 < 65536) {
                                i5 = 1;
                            } else {
                                i5 = 2;
                            }
                            i8 += i5;
                            q qVar3 = q.a;
                            i7 += 3;
                        }
                    }
                } else if (i15 == 65533) {
                    if (i15 < 65536) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    i8 += i5;
                    q qVar4 = q.a;
                    i7 += 3;
                }
                return -1;
            }
            if ((b2 >> 3) != -2) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            int i16 = i7 + 3;
            if (length <= i16) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            byte b9 = bArr[i7];
            byte b10 = bArr[i7 + 1];
            if (!((b10 & 192) == 128)) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            byte b11 = bArr[i7 + 2];
            if (!((b11 & 192) == 128)) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            byte b12 = bArr[i16];
            if (!((b12 & 192) == 128)) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            int i17 = (((b12 ^ 3678080) ^ (b11 << 6)) ^ (b10 << 12)) ^ (b9 << 18);
            if (i17 > 1114111) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            if (55296 <= i17 && 57343 >= i17) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            if (i17 < 65536) {
                if (i9 == i) {
                    return i8;
                }
                return -1;
            }
            i3 = i9 + 1;
            if (i9 == i) {
                return i8;
            }
            if (i17 != 10 && i17 != 13) {
                if (!((i17 >= 0 && 31 >= i17) || (127 <= i17 && 159 >= i17))) {
                    if (i17 == 65533) {
                        if (i17 < 65536) {
                            i4 = 1;
                        } else {
                            i4 = 2;
                        }
                        i8 += i4;
                        q qVar5 = q.a;
                        i7 += 4;
                    }
                }
            } else if (i17 == 65533) {
                if (i17 < 65536) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
                i8 += i4;
                q qVar6 = q.a;
                i7 += 4;
            }
            return -1;
            i9 = i3;
        }
        return i8;
    }

    public static final i d(i iVar, String str) {
        l.e(iVar, "$this$commonDigest");
        l.e(str, "algorithm");
        c cVarA = d.a(str);
        cVarA.b(iVar.g(), 0, iVar.v());
        return new i(cVarA.a());
    }

    public static final i e(z zVar, String str) {
        l.e(zVar, "$this$commonSegmentDigest");
        l.e(str, "algorithm");
        c cVarA = d.a(str);
        int length = zVar.C().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = zVar.B()[length + i];
            int i4 = zVar.B()[i];
            cVarA.b(zVar.C()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        return new i(cVarA.a());
    }

    public static final void f(i iVar, f fVar, int i, int i2) {
        l.e(iVar, "$this$commonWrite");
        l.e(fVar, "buffer");
        fVar.P0(iVar.g(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(char c) {
        if ('0' <= c && '9' >= c) {
            return c - '0';
        }
        char c2 = 'a';
        if ('a' > c || 'f' < c) {
            c2 = 'A';
            if ('A' > c || 'F' < c) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c2) + 10;
    }

    public static final char[] h() {
        return a;
    }
}
