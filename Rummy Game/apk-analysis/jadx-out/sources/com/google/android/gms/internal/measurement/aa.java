package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class aa<T> implements ia<T> {
    private static final int[] o = new int[0];
    private static final Unsafe p = jb.l();
    private final int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f3658b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x9 f3659e;
    private final boolean f;
    private final boolean g;
    private final int[] h;
    private final int i;
    private final int j;
    private final k9 k;
    private final za l;
    private final j8 m;
    private final s9 n;

    private aa(int[] iArr, Object[] objArr, int i, int i2, x9 x9Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, ca caVar, k9 k9Var, za zaVar, j8 j8Var, s9 s9Var, byte[] bArr) {
        this.a = iArr;
        this.f3658b = objArr;
        this.c = i;
        this.d = i2;
        this.g = z;
        boolean z3 = false;
        if (j8Var != null && j8Var.c(x9Var)) {
            z3 = true;
        }
        this.f = z3;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = k9Var;
        this.l = zaVar;
        this.m = j8Var;
        this.f3659e = x9Var;
        this.n = s9Var;
    }

    private final boolean A(Object obj, int i, int i2) {
        return jb.h(obj, (long) (S(i2) & 1048575)) == i;
    }

    private static boolean B(Object obj, long j) {
        return ((Boolean) jb.k(obj, j)).booleanValue();
    }

    private static final void C(int i, Object obj, qb qbVar) throws IOException {
        if (obj instanceof String) {
            qbVar.i(i, (String) obj);
        } else {
            qbVar.g(i, (w7) obj);
        }
    }

    static ab E(Object obj) {
        v8 v8Var = (v8) obj;
        ab abVar = v8Var.zzc;
        if (abVar != ab.c()) {
            return abVar;
        }
        ab abVarE = ab.e();
        v8Var.zzc = abVarE;
        return abVarE;
    }

    static aa F(Class cls, u9 u9Var, ca caVar, k9 k9Var, za zaVar, j8 j8Var, s9 s9Var) {
        if (u9Var instanceof ha) {
            return G((ha) u9Var, caVar, k9Var, zaVar, j8Var, s9Var);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0260  */
    /* JADX WARN: Code duplicated, block: B:127:0x0278  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:162:0x032b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0378  */
    /* JADX WARN: Code duplicated, block: B:180:0x0385  */
    static aa G(ha haVar, ca caVar, k9 k9Var, za zaVar, j8 j8Var, s9 s9Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        char cCharAt5;
        int i11;
        char cCharAt6;
        int i12;
        char cCharAt7;
        int i13;
        char cCharAt8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        Field fieldP;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldP2;
        int i25;
        Object obj2;
        Field fieldP3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        boolean z = haVar.E() == 2;
        String strA = haVar.a();
        int length = strA.length();
        char c = 55296;
        if (strA.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (strA.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt4 = strA.charAt(i);
        if (iCharAt4 >= 55296) {
            int i32 = iCharAt4 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                cCharAt13 = strA.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            iCharAt4 = i32 | (cCharAt13 << i33);
            i31 = i29;
        }
        if (iCharAt4 == 0) {
            iArr = o;
            i3 = 0;
            iCharAt = 0;
            i5 = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
            i2 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt5 = strA.charAt(i31);
            if (iCharAt5 >= 55296) {
                int i35 = iCharAt5 & 8191;
                int i36 = 13;
                while (true) {
                    i13 = i34 + 1;
                    cCharAt8 = strA.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i13;
                }
                iCharAt5 = i35 | (cCharAt8 << i36);
                i34 = i13;
            }
            int i37 = i34 + 1;
            int iCharAt6 = strA.charAt(i34);
            if (iCharAt6 >= 55296) {
                int i38 = iCharAt6 & 8191;
                int i39 = 13;
                while (true) {
                    i12 = i37 + 1;
                    cCharAt7 = strA.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i12;
                }
                iCharAt6 = i38 | (cCharAt7 << i39);
                i37 = i12;
            }
            int i40 = i37 + 1;
            iCharAt = strA.charAt(i37);
            if (iCharAt >= 55296) {
                int i41 = iCharAt & 8191;
                int i42 = 13;
                while (true) {
                    i11 = i40 + 1;
                    cCharAt6 = strA.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i11;
                }
                iCharAt = i41 | (cCharAt6 << i42);
                i40 = i11;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strA.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i10 = i43 + 1;
                    cCharAt5 = strA.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i10;
                }
                iCharAt7 = i44 | (cCharAt5 << i45);
                i43 = i10;
            }
            int i46 = i43 + 1;
            iCharAt2 = strA.charAt(i43);
            if (iCharAt2 >= 55296) {
                int i47 = iCharAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i9 = i46 + 1;
                    cCharAt4 = strA.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i9;
                }
                iCharAt2 = i47 | (cCharAt4 << i48);
                i46 = i9;
            }
            int i49 = i46 + 1;
            int iCharAt8 = strA.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i8 = i49 + 1;
                    cCharAt3 = strA.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i8;
                }
                iCharAt8 = i50 | (cCharAt3 << i51);
                i49 = i8;
            }
            int i52 = i49 + 1;
            int iCharAt9 = strA.charAt(i49);
            if (iCharAt9 >= 55296) {
                int i53 = iCharAt9 & 8191;
                int i54 = 13;
                while (true) {
                    i7 = i52 + 1;
                    cCharAt2 = strA.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i7;
                }
                iCharAt9 = i53 | (cCharAt2 << i54);
                i52 = i7;
            }
            int i55 = i52 + 1;
            iCharAt3 = strA.charAt(i52);
            if (iCharAt3 >= 55296) {
                int i56 = iCharAt3 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    cCharAt = strA.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                iCharAt3 = i56 | (cCharAt << i57);
                i55 = i6;
            }
            iArr = new int[iCharAt3 + iCharAt8 + iCharAt9];
            i2 = iCharAt5 + iCharAt5 + iCharAt6;
            i3 = iCharAt5;
            i31 = i55;
            int i58 = iCharAt8;
            i4 = iCharAt7;
            i5 = i58;
        }
        Unsafe unsafe = p;
        Object[] objArrB = haVar.b();
        Class<?> cls = haVar.zza().getClass();
        int[] iArr2 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 + iCharAt2];
        int i59 = iCharAt3 + i5;
        int i60 = iCharAt3;
        int i61 = i59;
        int i62 = 0;
        int i63 = 0;
        while (i31 < length) {
            int i64 = i31 + 1;
            int iCharAt10 = strA.charAt(i31);
            if (iCharAt10 >= c) {
                int i65 = iCharAt10 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i28 = i66 + 1;
                    cCharAt12 = strA.charAt(i66);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i65 |= (cCharAt12 & 8191) << i67;
                    i67 += 13;
                    i66 = i28;
                }
                iCharAt10 = i65 | (cCharAt12 << i67);
                i14 = i28;
            } else {
                i14 = i64;
            }
            int i68 = i14 + 1;
            int iCharAt11 = strA.charAt(i14);
            if (iCharAt11 >= c) {
                int i69 = iCharAt11 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt11 = strA.charAt(i70);
                    i15 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i27;
                    length = i15;
                }
                iCharAt11 = i69 | (cCharAt11 << i71);
                i16 = i27;
            } else {
                i15 = length;
                i16 = i68;
            }
            int i72 = iCharAt11 & 255;
            int i73 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i62;
                i63++;
            }
            if (i72 >= 51) {
                int i74 = i16 + 1;
                int iCharAt12 = strA.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i75 = iCharAt12 & 8191;
                    int i76 = i74;
                    int i77 = 13;
                    while (true) {
                        i26 = i76 + 1;
                        cCharAt10 = strA.charAt(i76);
                        i17 = i4;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i76 = i26;
                        i4 = i17;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i77);
                    i22 = i26;
                } else {
                    i17 = i4;
                    i22 = i74;
                }
                int i78 = i72 - 51;
                i19 = i22;
                if (i78 == 9 || i78 == 17) {
                    int i79 = i62 / 3;
                    i23 = i2 + 1;
                    objArr[i79 + i79 + 1] = objArrB[i2];
                } else {
                    if (i78 == 12 && !z) {
                        int i80 = i62 / 3;
                        i23 = i2 + 1;
                        objArr[i80 + i80 + 1] = objArrB[i2];
                    }
                    i24 = iCharAt12 + iCharAt12;
                    obj = objArrB[i24];
                    if (obj instanceof Field) {
                        fieldP2 = (Field) obj;
                    } else {
                        fieldP2 = p(cls, (String) obj);
                        objArrB[i24] = fieldP2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                    i25 = i24 + 1;
                    obj2 = objArrB[i25];
                    if (obj2 instanceof Field) {
                        fieldP3 = (Field) obj2;
                    } else {
                        fieldP3 = p(cls, (String) obj2);
                        objArrB[i25] = fieldP3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP3);
                    strA = strA;
                    cls = cls;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = 0;
                }
                i2 = i23;
                i24 = iCharAt12 + iCharAt12;
                obj = objArrB[i24];
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = p(cls, (String) obj);
                    objArrB[i24] = fieldP2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldP2);
                i25 = i24 + 1;
                obj2 = objArrB[i25];
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = p(cls, (String) obj2);
                    objArrB[i25] = fieldP3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldP3);
                strA = strA;
                cls = cls;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                iObjectFieldOffset = iObjectFieldOffset5;
                i20 = 0;
            } else {
                i17 = i4;
                int i81 = i2 + 1;
                Field fieldP4 = p(cls, (String) objArrB[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i82 = i62 / 3;
                    objArr[i82 + i82 + 1] = fieldP4.getType();
                } else {
                    if (i72 == 27 || i72 == 49) {
                        int i83 = i62 / 3;
                        i21 = i81 + 1;
                        objArr[i83 + i83 + 1] = objArrB[i81];
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        if (!z) {
                            int i84 = i62 / 3;
                            i21 = i81 + 1;
                            objArr[i84 + i84 + 1] = objArrB[i81];
                        }
                    } else if (i72 == 50) {
                        int i85 = i60 + 1;
                        iArr[i60] = i62;
                        int i86 = i62 / 3;
                        int i87 = i86 + i86;
                        int i88 = i81 + 1;
                        objArr[i87] = objArrB[i81];
                        if ((iCharAt11 & 2048) != 0) {
                            i81 = i88 + 1;
                            objArr[i87 + 1] = objArrB[i88];
                            i60 = i85;
                        } else {
                            i60 = i85;
                            i18 = i88;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                        if ((iCharAt11 & 4096) == 4096 || i72 > 17) {
                            i19 = i16;
                            iObjectFieldOffset2 = 1048575;
                            i20 = 0;
                        } else {
                            int i89 = i16 + 1;
                            int iCharAt13 = strA.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i19 = i89 + 1;
                                    cCharAt9 = strA.charAt(i89);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i89 = i19;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                            } else {
                                i19 = i89;
                            }
                            int i92 = i3 + i3 + (iCharAt13 / 32);
                            Object obj3 = objArrB[i92];
                            if (obj3 instanceof Field) {
                                fieldP = (Field) obj3;
                            } else {
                                fieldP = p(cls, (String) obj3);
                                objArrB[i92] = fieldP;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP);
                            i20 = iCharAt13 % 32;
                        }
                        if (i72 >= 18 && i72 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        i2 = i18;
                    }
                    i18 = i21;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                    if ((iCharAt11 & 4096) == 4096) {
                        i19 = i16;
                        iObjectFieldOffset2 = 1048575;
                        i20 = 0;
                    } else {
                        i19 = i16;
                        iObjectFieldOffset2 = 1048575;
                        i20 = 0;
                    }
                    if (i72 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                    i2 = i18;
                }
                i18 = i81;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                if ((iCharAt11 & 4096) == 4096) {
                    i19 = i16;
                    iObjectFieldOffset2 = 1048575;
                    i20 = 0;
                } else {
                    i19 = i16;
                    iObjectFieldOffset2 = 1048575;
                    i20 = 0;
                }
                if (i72 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
                i2 = i18;
            }
            int i93 = i62 + 1;
            iArr2[i62] = iCharAt10;
            int i94 = i93 + 1;
            iArr2[i93] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i72 << 20) | iObjectFieldOffset;
            i62 = i94 + 1;
            iArr2[i94] = (i20 << 20) | iObjectFieldOffset2;
            cls = cls;
            iCharAt = iCharAt;
            iCharAt3 = i73;
            i31 = i19;
            length = i15;
            objArr = objArr;
            strA = strA;
            iArr2 = iArr2;
            i4 = i17;
            c = 55296;
        }
        return new aa(iArr2, objArr, iCharAt, i4, haVar.zza(), z, false, iArr, iCharAt3, i59, caVar, k9Var, zaVar, j8Var, s9Var, null);
    }

    private static double H(Object obj, long j) {
        return ((Double) jb.k(obj, j)).doubleValue();
    }

    private static float I(Object obj, long j) {
        return ((Float) jb.k(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int J(Object obj) {
        int i;
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iD;
        int iA7;
        int i2;
        int iW;
        int iK;
        int iD2;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        int iB2;
        int iA13;
        int iD3;
        int iA14;
        int i3;
        Unsafe unsafe = p;
        int i4 = 1048575;
        int i5 = 0;
        int iA15 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i5 < this.a.length) {
            int iK2 = k(i5);
            int[] iArr = this.a;
            int i8 = iArr[i5];
            int iJ = j(iK2);
            if (iJ <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & i4;
                i = 1 << (i9 >>> 20);
                if (i10 != i7) {
                    i6 = unsafe.getInt(obj, i10);
                    i7 = i10;
                }
            } else {
                i = 0;
            }
            long j = iK2 & i4;
            switch (iJ) {
                case 0:
                    if ((i6 & i) != 0) {
                        iA = d8.a(i8 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 1:
                    if ((i6 & i) != 0) {
                        iA2 = d8.a(i8 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 2:
                    if ((i6 & i) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iA3 = d8.a(i8 << 3);
                        iB = d8.b(j2);
                        iA15 += iA3 + iB;
                    }
                    break;
                case 3:
                    if ((i6 & i) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        iA3 = d8.a(i8 << 3);
                        iB = d8.b(j3);
                        iA15 += iA3 + iB;
                    }
                    break;
                case 4:
                    if ((i6 & i) != 0) {
                        int i11 = unsafe.getInt(obj, j);
                        iA4 = d8.a(i8 << 3);
                        iZ = d8.z(i11);
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 5:
                    if ((i6 & i) != 0) {
                        iA = d8.a(i8 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 6:
                    if ((i6 & i) != 0) {
                        iA2 = d8.a(i8 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 7:
                    if ((i6 & i) != 0) {
                        iA5 = d8.a(i8 << 3) + 1;
                        iA15 += iA5;
                    }
                    break;
                case 8:
                    if ((i6 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (!(object instanceof w7)) {
                            iA4 = d8.a(i8 << 3);
                            iZ = d8.C((String) object);
                            i2 = iA4 + iZ;
                            iA15 += i2;
                        } else {
                            iA6 = d8.a(i8 << 3);
                            iD = ((w7) object).d();
                            iA7 = d8.a(iD);
                            i2 = iA6 + iA7 + iD;
                            iA15 += i2;
                        }
                    }
                    break;
                case 9:
                    if ((i6 & i) != 0) {
                        iA5 = ka.Q(i8, unsafe.getObject(obj, j), n(i5));
                        iA15 += iA5;
                    }
                    break;
                case 10:
                    if ((i6 & i) != 0) {
                        w7 w7Var = (w7) unsafe.getObject(obj, j);
                        iA6 = d8.a(i8 << 3);
                        iD = w7Var.d();
                        iA7 = d8.a(iD);
                        i2 = iA6 + iA7 + iD;
                        iA15 += i2;
                    }
                    break;
                case 11:
                    if ((i6 & i) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        iA4 = d8.a(i8 << 3);
                        iZ = d8.a(i12);
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 12:
                    if ((i6 & i) != 0) {
                        int i13 = unsafe.getInt(obj, j);
                        iA4 = d8.a(i8 << 3);
                        iZ = d8.z(i13);
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 13:
                    if ((i6 & i) != 0) {
                        iA2 = d8.a(i8 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 14:
                    if ((i6 & i) != 0) {
                        iA = d8.a(i8 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 15:
                    if ((i6 & i) != 0) {
                        int i14 = unsafe.getInt(obj, j);
                        iA4 = d8.a(i8 << 3);
                        iZ = d8.a((i14 >> 31) ^ (i14 + i14));
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 16:
                    if ((i & i6) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        iA15 += d8.a(i8 << 3) + d8.b((j4 >> 63) ^ (j4 + j4));
                    }
                    break;
                case 17:
                    if ((i6 & i) != 0) {
                        iA5 = d8.y(i8, (x9) unsafe.getObject(obj, j), n(i5));
                        iA15 += iA5;
                    }
                    break;
                case 18:
                    iA5 = ka.J(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 19:
                    iA5 = ka.H(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 20:
                    iA5 = ka.O(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 21:
                    iA5 = ka.Z(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 22:
                    iA5 = ka.M(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 23:
                    iA5 = ka.J(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 24:
                    iA5 = ka.H(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 25:
                    iA5 = ka.A(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 26:
                    iW = ka.W(i8, (List) unsafe.getObject(obj, j));
                    iA15 += iW;
                    break;
                case 27:
                    iW = ka.R(i8, (List) unsafe.getObject(obj, j), n(i5));
                    iA15 += iW;
                    break;
                case 28:
                    iW = ka.E(i8, (List) unsafe.getObject(obj, j));
                    iA15 += iW;
                    break;
                case 29:
                    iW = ka.X(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 30:
                    iW = ka.F(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 31:
                    iW = ka.H(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 32:
                    iW = ka.J(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 33:
                    iW = ka.S(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 34:
                    iW = ka.U(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 35:
                    iK = ka.K((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 36:
                    iK = ka.I((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 37:
                    iK = ka.P((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 38:
                    iK = ka.a0((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 39:
                    iK = ka.N((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 40:
                    iK = ka.K((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 41:
                    iK = ka.I((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 42:
                    iK = ka.D((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 43:
                    iK = ka.Y((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 44:
                    iK = ka.G((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 45:
                    iK = ka.I((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 46:
                    iK = ka.K((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 47:
                    iK = ka.T((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 48:
                    iK = ka.V((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD2 = d8.D(i8);
                        iA8 = d8.a(iK);
                        iA9 = iD2 + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 49:
                    iW = ka.L(i8, (List) unsafe.getObject(obj, j), n(i5));
                    iA15 += iW;
                    break;
                case 50:
                    s9.a(i8, unsafe.getObject(obj, j), o(i5));
                    break;
                case 51:
                    if (A(obj, i8, i5)) {
                        iA10 = d8.a(i8 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 52:
                    if (A(obj, i8, i5)) {
                        iA11 = d8.a(i8 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 53:
                    if (A(obj, i8, i5)) {
                        long jL = l(obj, j);
                        iA12 = d8.a(i8 << 3);
                        iB2 = d8.b(jL);
                        iA15 += iA12 + iB2;
                    }
                    break;
                case 54:
                    if (A(obj, i8, i5)) {
                        long jL2 = l(obj, j);
                        iA12 = d8.a(i8 << 3);
                        iB2 = d8.b(jL2);
                        iA15 += iA12 + iB2;
                    }
                    break;
                case 55:
                    if (A(obj, i8, i5)) {
                        int iL = L(obj, j);
                        iA9 = d8.a(i8 << 3);
                        iK = d8.z(iL);
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 56:
                    if (A(obj, i8, i5)) {
                        iA10 = d8.a(i8 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 57:
                    if (A(obj, i8, i5)) {
                        iA11 = d8.a(i8 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 58:
                    if (A(obj, i8, i5)) {
                        iW = d8.a(i8 << 3) + 1;
                        iA15 += iW;
                    }
                    break;
                case 59:
                    if (A(obj, i8, i5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof w7) {
                            iA13 = d8.a(i8 << 3);
                            iD3 = ((w7) object2).d();
                            iA14 = d8.a(iD3);
                            i3 = iA13 + iA14 + iD3;
                            iA15 += i3;
                        } else {
                            iA9 = d8.a(i8 << 3);
                            iK = d8.C((String) object2);
                            i3 = iA9 + iK;
                            iA15 += i3;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i8, i5)) {
                        iW = ka.Q(i8, unsafe.getObject(obj, j), n(i5));
                        iA15 += iW;
                    }
                    break;
                case 61:
                    if (A(obj, i8, i5)) {
                        w7 w7Var2 = (w7) unsafe.getObject(obj, j);
                        iA13 = d8.a(i8 << 3);
                        iD3 = w7Var2.d();
                        iA14 = d8.a(iD3);
                        i3 = iA13 + iA14 + iD3;
                        iA15 += i3;
                    }
                    break;
                case 62:
                    if (A(obj, i8, i5)) {
                        int iL2 = L(obj, j);
                        iA9 = d8.a(i8 << 3);
                        iK = d8.a(iL2);
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 63:
                    if (A(obj, i8, i5)) {
                        int iL3 = L(obj, j);
                        iA9 = d8.a(i8 << 3);
                        iK = d8.z(iL3);
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 64:
                    if (A(obj, i8, i5)) {
                        iA11 = d8.a(i8 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 65:
                    if (A(obj, i8, i5)) {
                        iA10 = d8.a(i8 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 66:
                    if (A(obj, i8, i5)) {
                        int iL4 = L(obj, j);
                        iA9 = d8.a(i8 << 3);
                        iK = d8.a((iL4 >> 31) ^ (iL4 + iL4));
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 67:
                    if (A(obj, i8, i5)) {
                        long jL3 = l(obj, j);
                        iA15 += d8.a(i8 << 3) + d8.b((jL3 >> 63) ^ (jL3 + jL3));
                    }
                    break;
                case 68:
                    if (A(obj, i8, i5)) {
                        iW = d8.y(i8, (x9) unsafe.getObject(obj, j), n(i5));
                        iA15 += iW;
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i4 = 1048575;
        }
        za zaVar = this.l;
        int iA16 = iA15 + zaVar.a(zaVar.c(obj));
        if (!this.f) {
            return iA16;
        }
        this.m.a(obj);
        throw null;
    }

    private final int K(Object obj) {
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iD;
        int iA7;
        int iQ;
        int iD2;
        int iA8;
        int i;
        Unsafe unsafe = p;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.length; i3 += 3) {
            int iK = k(i3);
            int iJ = j(iK);
            int i4 = this.a[i3];
            long j = iK & 1048575;
            if (iJ >= zzju.DOUBLE_LIST_PACKED.zza() && iJ <= zzju.SINT64_LIST_PACKED.zza()) {
                int i5 = this.a[i3 + 2];
            }
            switch (iJ) {
                case 0:
                    if (x(obj, i3)) {
                        iA = d8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 1:
                    if (x(obj, i3)) {
                        iA2 = d8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 2:
                    if (x(obj, i3)) {
                        long jI = jb.i(obj, j);
                        iA3 = d8.a(i4 << 3);
                        iB = d8.b(jI);
                        i2 += iA3 + iB;
                    }
                    break;
                case 3:
                    if (x(obj, i3)) {
                        long jI2 = jb.i(obj, j);
                        iA3 = d8.a(i4 << 3);
                        iB = d8.b(jI2);
                        i2 += iA3 + iB;
                    }
                    break;
                case 4:
                    if (x(obj, i3)) {
                        int iH = jb.h(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.z(iH);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 5:
                    if (x(obj, i3)) {
                        iA = d8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 6:
                    if (x(obj, i3)) {
                        iA2 = d8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 7:
                    if (x(obj, i3)) {
                        iA5 = d8.a(i4 << 3);
                        iQ = iA5 + 1;
                        i2 += iQ;
                    }
                    break;
                case 8:
                    if (x(obj, i3)) {
                        Object objK = jb.k(obj, j);
                        if (objK instanceof w7) {
                            iA6 = d8.a(i4 << 3);
                            iD = ((w7) objK).d();
                            iA7 = d8.a(iD);
                            i = iA6 + iA7 + iD;
                            i2 += i;
                        } else {
                            iA4 = d8.a(i4 << 3);
                            iZ = d8.C((String) objK);
                            i = iA4 + iZ;
                            i2 += i;
                        }
                    }
                    break;
                case 9:
                    if (x(obj, i3)) {
                        iQ = ka.Q(i4, jb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 10:
                    if (x(obj, i3)) {
                        w7 w7Var = (w7) jb.k(obj, j);
                        iA6 = d8.a(i4 << 3);
                        iD = w7Var.d();
                        iA7 = d8.a(iD);
                        i = iA6 + iA7 + iD;
                        i2 += i;
                    }
                    break;
                case 11:
                    if (x(obj, i3)) {
                        int iH2 = jb.h(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.a(iH2);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 12:
                    if (x(obj, i3)) {
                        int iH3 = jb.h(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.z(iH3);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 13:
                    if (x(obj, i3)) {
                        iA2 = d8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 14:
                    if (x(obj, i3)) {
                        iA = d8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 15:
                    if (x(obj, i3)) {
                        int iH4 = jb.h(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.a((iH4 >> 31) ^ (iH4 + iH4));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 16:
                    if (x(obj, i3)) {
                        long jI3 = jb.i(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.b((jI3 >> 63) ^ (jI3 + jI3));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 17:
                    if (x(obj, i3)) {
                        iQ = d8.y(i4, (x9) jb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 18:
                    iQ = ka.J(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 19:
                    iQ = ka.H(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 20:
                    iQ = ka.O(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 21:
                    iQ = ka.Z(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 22:
                    iQ = ka.M(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 23:
                    iQ = ka.J(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 24:
                    iQ = ka.H(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 25:
                    iQ = ka.A(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 26:
                    iQ = ka.W(i4, (List) jb.k(obj, j));
                    i2 += iQ;
                    break;
                case 27:
                    iQ = ka.R(i4, (List) jb.k(obj, j), n(i3));
                    i2 += iQ;
                    break;
                case 28:
                    iQ = ka.E(i4, (List) jb.k(obj, j));
                    i2 += iQ;
                    break;
                case 29:
                    iQ = ka.X(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 30:
                    iQ = ka.F(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 31:
                    iQ = ka.H(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 32:
                    iQ = ka.J(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 33:
                    iQ = ka.S(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 34:
                    iQ = ka.U(i4, (List) jb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 35:
                    iZ = ka.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 36:
                    iZ = ka.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 37:
                    iZ = ka.P((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 38:
                    iZ = ka.a0((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 39:
                    iZ = ka.N((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 40:
                    iZ = ka.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 41:
                    iZ = ka.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 42:
                    iZ = ka.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 43:
                    iZ = ka.Y((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 44:
                    iZ = ka.G((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 45:
                    iZ = ka.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 46:
                    iZ = ka.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 47:
                    iZ = ka.T((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 48:
                    iZ = ka.V((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD2 = d8.D(i4);
                        iA8 = d8.a(iZ);
                        iA4 = iD2 + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 49:
                    iQ = ka.L(i4, (List) jb.k(obj, j), n(i3));
                    i2 += iQ;
                    break;
                case 50:
                    s9.a(i4, jb.k(obj, j), o(i3));
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        iA = d8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 52:
                    if (A(obj, i4, i3)) {
                        iA2 = d8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 53:
                    if (A(obj, i4, i3)) {
                        long jL = l(obj, j);
                        iA3 = d8.a(i4 << 3);
                        iB = d8.b(jL);
                        i2 += iA3 + iB;
                    }
                    break;
                case 54:
                    if (A(obj, i4, i3)) {
                        long jL2 = l(obj, j);
                        iA3 = d8.a(i4 << 3);
                        iB = d8.b(jL2);
                        i2 += iA3 + iB;
                    }
                    break;
                case 55:
                    if (A(obj, i4, i3)) {
                        int iL = L(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.z(iL);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 56:
                    if (A(obj, i4, i3)) {
                        iA = d8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 57:
                    if (A(obj, i4, i3)) {
                        iA2 = d8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 58:
                    if (A(obj, i4, i3)) {
                        iA5 = d8.a(i4 << 3);
                        iQ = iA5 + 1;
                        i2 += iQ;
                    }
                    break;
                case 59:
                    if (A(obj, i4, i3)) {
                        Object objK2 = jb.k(obj, j);
                        if (objK2 instanceof w7) {
                            iA6 = d8.a(i4 << 3);
                            iD = ((w7) objK2).d();
                            iA7 = d8.a(iD);
                            i = iA6 + iA7 + iD;
                            i2 += i;
                        } else {
                            iA4 = d8.a(i4 << 3);
                            iZ = d8.C((String) objK2);
                            i = iA4 + iZ;
                            i2 += i;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i4, i3)) {
                        iQ = ka.Q(i4, jb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 61:
                    if (A(obj, i4, i3)) {
                        w7 w7Var2 = (w7) jb.k(obj, j);
                        iA6 = d8.a(i4 << 3);
                        iD = w7Var2.d();
                        iA7 = d8.a(iD);
                        i = iA6 + iA7 + iD;
                        i2 += i;
                    }
                    break;
                case 62:
                    if (A(obj, i4, i3)) {
                        int iL2 = L(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.a(iL2);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 63:
                    if (A(obj, i4, i3)) {
                        int iL3 = L(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.z(iL3);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 64:
                    if (A(obj, i4, i3)) {
                        iA2 = d8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 65:
                    if (A(obj, i4, i3)) {
                        iA = d8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 66:
                    if (A(obj, i4, i3)) {
                        int iL4 = L(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.a((iL4 >> 31) ^ (iL4 + iL4));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 67:
                    if (A(obj, i4, i3)) {
                        long jL3 = l(obj, j);
                        iA4 = d8.a(i4 << 3);
                        iZ = d8.b((jL3 >> 63) ^ (jL3 + jL3));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 68:
                    if (A(obj, i4, i3)) {
                        iQ = d8.y(i4, (x9) jb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
            }
        }
        za zaVar = this.l;
        return i2 + zaVar.a(zaVar.c(obj));
    }

    private static int L(Object obj, long j) {
        return ((Integer) jb.k(obj, j)).intValue();
    }

    private final int M(Object obj, byte[] bArr, int i, int i2, int i3, long j, l7 l7Var) throws IOException {
        Unsafe unsafe = p;
        Object objO = o(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((r9) object).e()) {
            r9 r9VarB = r9.a().b();
            s9.b(r9VarB, object);
            unsafe.putObject(obj, j, r9VarB);
        }
        throw null;
    }

    private final int N(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, l7 l7Var) throws IOException {
        Unsafe unsafe = p;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(m7.n(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(m7.b(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM = m7.m(bArr, i, l7Var);
                unsafe.putObject(obj, j, Long.valueOf(l7Var.f3727b));
                unsafe.putInt(obj, j2, i4);
                return iM;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iJ = m7.j(bArr, i, l7Var);
                unsafe.putObject(obj, j, Integer.valueOf(l7Var.a));
                unsafe.putInt(obj, j2, i4);
                return iJ;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(m7.n(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(m7.b(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = m7.m(bArr, i, l7Var);
                unsafe.putObject(obj, j, Boolean.valueOf(l7Var.f3727b != 0));
                unsafe.putInt(obj, j2, i4);
                return iM2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iJ2 = m7.j(bArr, i, l7Var);
                int i9 = l7Var.a;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !pb.f(bArr, iJ2, iJ2 + i9)) {
                        throw zzkm.c();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iJ2, i9, b9.a));
                    iJ2 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return iJ2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iD = m7.d(n(i8), bArr, i, i2, l7Var);
                Object object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, l7Var.c);
                } else {
                    unsafe.putObject(obj, j, b9.g(object, l7Var.c));
                }
                unsafe.putInt(obj, j2, i4);
                return iD;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iA = m7.a(bArr, i, l7Var);
                unsafe.putObject(obj, j, l7Var.c);
                unsafe.putInt(obj, j2, i4);
                return iA;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iJ3 = m7.j(bArr, i, l7Var);
                int i10 = l7Var.a;
                x8 x8VarM = m(i8);
                if (x8VarM == null || x8VarM.l(i10)) {
                    unsafe.putObject(obj, j, Integer.valueOf(i10));
                    unsafe.putInt(obj, j2, i4);
                } else {
                    E(obj).h(i3, Long.valueOf(i10));
                }
                return iJ3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iJ4 = m7.j(bArr, i, l7Var);
                unsafe.putObject(obj, j, Integer.valueOf(a8.a(l7Var.a)));
                unsafe.putInt(obj, j2, i4);
                return iJ4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM3 = m7.m(bArr, i, l7Var);
                unsafe.putObject(obj, j, Long.valueOf(a8.b(l7Var.f3727b)));
                unsafe.putInt(obj, j2, i4);
                return iM3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iC = m7.c(n(i8), bArr, i, i2, (i3 & (-8)) | 4, l7Var);
                Object object2 = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object2 == null) {
                    unsafe.putObject(obj, j, l7Var.c);
                } else {
                    unsafe.putObject(obj, j, b9.g(object2, l7Var.c));
                }
                unsafe.putInt(obj, j2, i4);
                return iC;
            default:
                return i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e9 A[PHI: r0 r26 r27 r28
  0x02e9: PHI (r0v16 int) = (r0v11 int), (r0v18 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r26v3 int) = (r26v1 int), (r26v4 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r27v2 int) = (r27v0 int), (r27v3 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r28v3 sun.misc.Unsafe) = (r28v1 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x02fd A[PHI: r0 r26 r27 r28
  0x02fd: PHI (r0v15 int) = (r0v11 int), (r0v18 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
  0x02fd: PHI (r26v2 int) = (r26v1 int), (r26v4 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
  0x02fd: PHI (r27v1 int) = (r27v0 int), (r27v3 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
  0x02fd: PHI (r28v2 sun.misc.Unsafe) = (r28v1 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0090. Please report as an issue. */
    private final int O(Object obj, byte[] bArr, int i, int i2, l7 l7Var) throws IOException {
        int i3;
        int iK;
        int i4;
        int i5;
        int i6;
        int i7;
        Unsafe unsafe;
        int i8;
        int i9;
        Unsafe unsafe2;
        int i10;
        int i11;
        int i12;
        Unsafe unsafe3;
        Unsafe unsafe4;
        this = this;
        obj = obj;
        bArr = bArr;
        i2 = i2;
        l7Var = l7Var;
        Unsafe unsafe5 = p;
        int i13 = -1;
        int i14 = 1048575;
        int iN = i;
        int i15 = -1;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1048575;
        while (iN < i2) {
            int i19 = iN + 1;
            byte b2 = bArr[iN];
            if (b2 < 0) {
                iK = m7.k(b2, bArr, i19, l7Var);
                i3 = l7Var.a;
            } else {
                i3 = b2;
                iK = i19;
            }
            int i20 = i3 >>> 3;
            int i21 = i3 & 7;
            int iR = i20 > i15 ? this.R(i20, i16 / 3) : this.Q(i20);
            if (iR == i13) {
                i9 = iK;
                i4 = i20;
                unsafe = unsafe5;
                i5 = 0;
            } else {
                int[] iArr = this.a;
                int i22 = iArr[iR + 1];
                int iJ = j(i22);
                Unsafe unsafe6 = unsafe5;
                long j = i22 & i14;
                if (iJ <= 17) {
                    int i23 = iArr[iR + 2];
                    int i24 = 1 << (i23 >>> 20);
                    int i25 = i23 & 1048575;
                    if (i25 != i18) {
                        if (i18 != 1048575) {
                            long j2 = i18;
                            unsafe4 = unsafe6;
                            unsafe4.putInt(obj, j2, i17);
                        } else {
                            unsafe4 = unsafe6;
                        }
                        if (i25 != 1048575) {
                            i17 = unsafe4.getInt(obj, i25);
                        }
                        unsafe2 = unsafe4;
                        i18 = i25;
                    } else {
                        unsafe2 = unsafe6;
                    }
                    switch (iJ) {
                        case 0:
                            i10 = iK;
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 1) {
                                jb.t(obj, j, Double.longBitsToDouble(m7.n(bArr, i10)));
                                iN = i10 + 8;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 1:
                            i10 = iK;
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 5) {
                                jb.u(obj, j, Float.intBitsToFloat(m7.b(bArr, i10)));
                                iN = i10 + 4;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 2:
                        case 3:
                            i10 = iK;
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                int iM = m7.m(bArr, i10, l7Var);
                                unsafe3.putLong(obj, j, l7Var.f3727b);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                iN = iM;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 4:
                        case 11:
                            i10 = iK;
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iN = m7.j(bArr, i10, l7Var);
                                unsafe3.putInt(obj, j, l7Var.a);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 5:
                        case 14:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 1) {
                                unsafe3.putLong(obj, j, m7.n(bArr, iK));
                                iN = iK + 8;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 6:
                        case 13:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 5) {
                                unsafe3.putInt(obj, j, m7.b(bArr, iK));
                                iN = iK + 4;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 7:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iN = m7.m(bArr, iK, l7Var);
                                jb.r(obj, j, l7Var.f3727b != 0);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 8:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 2) {
                                iN = (i22 & 536870912) == 0 ? m7.g(bArr, iK, l7Var) : m7.h(bArr, iK, l7Var);
                                unsafe3.putObject(obj, j, l7Var.c);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 9:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 2) {
                                iN = m7.d(this.n(i12), bArr, iK, i2, l7Var);
                                Object object = unsafe3.getObject(obj, j);
                                if (object == null) {
                                    unsafe3.putObject(obj, j, l7Var.c);
                                } else {
                                    unsafe3.putObject(obj, j, b9.g(object, l7Var.c));
                                }
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 10:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 2) {
                                iN = m7.a(bArr, iK, l7Var);
                                unsafe3.putObject(obj, j, l7Var.c);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 12:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iN = m7.j(bArr, iK, l7Var);
                                unsafe3.putInt(obj, j, l7Var.a);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 15:
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iN = m7.j(bArr, iK, l7Var);
                                unsafe3.putInt(obj, j, a8.a(l7Var.a));
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 16:
                            if (i21 != 0) {
                                i11 = i18;
                                i4 = i20;
                                unsafe3 = unsafe2;
                                i10 = iK;
                                i12 = iR;
                                i9 = i10;
                                unsafe = unsafe3;
                                i5 = i12;
                                i18 = i11;
                            } else {
                                int iM2 = m7.m(bArr, iK, l7Var);
                                i11 = i18;
                                i4 = i20;
                                unsafe2.putLong(obj, j, a8.b(l7Var.f3727b));
                                i17 |= i24;
                                unsafe5 = unsafe2;
                                i16 = iR;
                                iN = iM2;
                                i18 = i11;
                                i15 = i4;
                            }
                            break;
                        default:
                            i10 = iK;
                            i11 = i18;
                            i12 = iR;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                    }
                } else {
                    i4 = i20;
                    int i26 = iK;
                    int i27 = i18;
                    if (iJ != 27) {
                        i5 = iR;
                        if (iJ <= 49) {
                            i7 = i17;
                            i8 = i27;
                            unsafe = unsafe6;
                            iN = P(obj, bArr, i26, i2, i3, i4, i21, i5, i22, iJ, j, l7Var);
                            if (iN != i26) {
                                i15 = i4;
                                i16 = i5;
                                i17 = i7;
                                i18 = i8;
                            } else {
                                i9 = iN;
                                i17 = i7;
                                i18 = i8;
                            }
                        } else {
                            i6 = i26;
                            i7 = i17;
                            unsafe = unsafe6;
                            i8 = i27;
                            if (iJ != 50) {
                                iN = N(obj, bArr, i6, i2, i3, i4, i21, i22, iJ, j, i5, l7Var);
                                if (iN != i6) {
                                    i15 = i4;
                                    i16 = i5;
                                    i17 = i7;
                                    i18 = i8;
                                } else {
                                    i9 = iN;
                                    i17 = i7;
                                    i18 = i8;
                                }
                            } else if (i21 == 2) {
                                M(obj, bArr, i6, i2, i5, j, l7Var);
                                throw null;
                            }
                        }
                        unsafe5 = unsafe;
                    } else if (i21 == 2) {
                        a9 a9VarM = (a9) unsafe6.getObject(obj, j);
                        if (!a9VarM.E()) {
                            int size = a9VarM.size();
                            a9VarM = a9VarM.m(size == 0 ? 10 : size + size);
                            unsafe6.putObject(obj, j, a9VarM);
                        }
                        iN = m7.e(this.n(iR), i3, bArr, i26, i2, a9VarM, l7Var);
                        unsafe5 = unsafe6;
                        i17 = i17;
                        i18 = i27;
                        i15 = i4;
                        i16 = iR;
                    } else {
                        i5 = iR;
                        i6 = i26;
                        i7 = i17;
                        unsafe = unsafe6;
                        i8 = i27;
                    }
                    i9 = i6;
                    i17 = i7;
                    i18 = i8;
                }
                i14 = 1048575;
                i13 = -1;
            }
            iN = m7.i(i3, bArr, i9, i2, E(obj), l7Var);
            i15 = i4;
            i16 = i5;
            unsafe5 = unsafe;
            i14 = 1048575;
            i13 = -1;
        }
        int i28 = i17;
        Unsafe unsafe7 = unsafe5;
        if (i18 != 1048575) {
            unsafe7.putInt(obj, i18, i28);
        }
        if (iN == i2) {
            return iN;
        }
        throw zzkm.e();
    }

    private final int P(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, l7 l7Var) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int iJ;
        int iJ2 = i;
        a9 a9VarM = (a9) p.getObject(obj, j2);
        if (!a9VarM.E()) {
            int size = a9VarM.size();
            a9VarM = a9VarM.m(size == 0 ? 10 : size + size);
            p.putObject(obj, j2, a9VarM);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    f8 f8Var = (f8) a9VarM;
                    int iJ3 = m7.j(bArr, iJ2, l7Var);
                    int i12 = l7Var.a + iJ3;
                    while (iJ3 < i12) {
                        f8Var.b(Double.longBitsToDouble(m7.n(bArr, iJ3)));
                        iJ3 += 8;
                    }
                    if (iJ3 == i12) {
                        return iJ3;
                    }
                    throw zzkm.f();
                }
                if (i5 == 1) {
                    f8 f8Var2 = (f8) a9VarM;
                    f8Var2.b(Double.longBitsToDouble(m7.n(bArr, i)));
                    while (true) {
                        i8 = iJ2 + 8;
                        if (i8 < i2) {
                            iJ2 = m7.j(bArr, i8, l7Var);
                            if (i3 == l7Var.a) {
                                f8Var2.b(Double.longBitsToDouble(m7.n(bArr, iJ2)));
                            }
                        }
                    }
                    return i8;
                }
                return iJ2;
            case 19:
            case 36:
                if (i5 == 2) {
                    o8 o8Var = (o8) a9VarM;
                    int iJ4 = m7.j(bArr, iJ2, l7Var);
                    int i13 = l7Var.a + iJ4;
                    while (iJ4 < i13) {
                        o8Var.b(Float.intBitsToFloat(m7.b(bArr, iJ4)));
                        iJ4 += 4;
                    }
                    if (iJ4 == i13) {
                        return iJ4;
                    }
                    throw zzkm.f();
                }
                if (i5 == 5) {
                    o8 o8Var2 = (o8) a9VarM;
                    o8Var2.b(Float.intBitsToFloat(m7.b(bArr, i)));
                    while (true) {
                        i9 = iJ2 + 4;
                        if (i9 < i2) {
                            iJ2 = m7.j(bArr, i9, l7Var);
                            if (i3 == l7Var.a) {
                                o8Var2.b(Float.intBitsToFloat(m7.b(bArr, iJ2)));
                            }
                        }
                    }
                    return i9;
                }
                return iJ2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    l9 l9Var = (l9) a9VarM;
                    int iJ5 = m7.j(bArr, iJ2, l7Var);
                    int i14 = l7Var.a + iJ5;
                    while (iJ5 < i14) {
                        iJ5 = m7.m(bArr, iJ5, l7Var);
                        l9Var.d(l7Var.f3727b);
                    }
                    if (iJ5 == i14) {
                        return iJ5;
                    }
                    throw zzkm.f();
                }
                if (i5 == 0) {
                    l9 l9Var2 = (l9) a9VarM;
                    int iM = m7.m(bArr, iJ2, l7Var);
                    l9Var2.d(l7Var.f3727b);
                    while (iM < i2) {
                        int iJ6 = m7.j(bArr, iM, l7Var);
                        if (i3 != l7Var.a) {
                            return iM;
                        }
                        iM = m7.m(bArr, iJ6, l7Var);
                        l9Var2.d(l7Var.f3727b);
                    }
                    return iM;
                }
                return iJ2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return m7.f(bArr, iJ2, a9VarM, l7Var);
                }
                if (i5 == 0) {
                    return m7.l(i3, bArr, i, i2, a9VarM, l7Var);
                }
                return iJ2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    l9 l9Var3 = (l9) a9VarM;
                    int iJ7 = m7.j(bArr, iJ2, l7Var);
                    int i15 = l7Var.a + iJ7;
                    while (iJ7 < i15) {
                        l9Var3.d(m7.n(bArr, iJ7));
                        iJ7 += 8;
                    }
                    if (iJ7 == i15) {
                        return iJ7;
                    }
                    throw zzkm.f();
                }
                if (i5 == 1) {
                    l9 l9Var4 = (l9) a9VarM;
                    l9Var4.d(m7.n(bArr, i));
                    while (true) {
                        i10 = iJ2 + 8;
                        if (i10 < i2) {
                            iJ2 = m7.j(bArr, i10, l7Var);
                            if (i3 == l7Var.a) {
                                l9Var4.d(m7.n(bArr, iJ2));
                            }
                        }
                    }
                    return i10;
                }
                return iJ2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    w8 w8Var = (w8) a9VarM;
                    int iJ8 = m7.j(bArr, iJ2, l7Var);
                    int i16 = l7Var.a + iJ8;
                    while (iJ8 < i16) {
                        w8Var.e(m7.b(bArr, iJ8));
                        iJ8 += 4;
                    }
                    if (iJ8 == i16) {
                        return iJ8;
                    }
                    throw zzkm.f();
                }
                if (i5 == 5) {
                    w8 w8Var2 = (w8) a9VarM;
                    w8Var2.e(m7.b(bArr, i));
                    while (true) {
                        i11 = iJ2 + 4;
                        if (i11 < i2) {
                            iJ2 = m7.j(bArr, i11, l7Var);
                            if (i3 == l7Var.a) {
                                w8Var2.e(m7.b(bArr, iJ2));
                            }
                        }
                    }
                    return i11;
                }
                return iJ2;
            case 25:
            case 42:
                if (i5 == 2) {
                    n7 n7Var = (n7) a9VarM;
                    iJ = m7.j(bArr, iJ2, l7Var);
                    int i17 = l7Var.a + iJ;
                    while (iJ < i17) {
                        iJ = m7.m(bArr, iJ, l7Var);
                        n7Var.b(l7Var.f3727b != 0);
                    }
                    if (iJ != i17) {
                        throw zzkm.f();
                    }
                    return iJ;
                }
                if (i5 == 0) {
                    n7 n7Var2 = (n7) a9VarM;
                    int iM2 = m7.m(bArr, iJ2, l7Var);
                    n7Var2.b(l7Var.f3727b != 0);
                    while (iM2 < i2) {
                        int iJ9 = m7.j(bArr, iM2, l7Var);
                        if (i3 != l7Var.a) {
                            return iM2;
                        }
                        iM2 = m7.m(bArr, iJ9, l7Var);
                        n7Var2.b(l7Var.f3727b != 0);
                    }
                    return iM2;
                }
                return iJ2;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iJ2 = m7.j(bArr, iJ2, l7Var);
                        int i18 = l7Var.a;
                        if (i18 < 0) {
                            throw zzkm.d();
                        }
                        if (i18 == 0) {
                            a9VarM.add("");
                        } else {
                            a9VarM.add(new String(bArr, iJ2, i18, b9.a));
                            iJ2 += i18;
                        }
                        while (iJ2 < i2) {
                            int iJ10 = m7.j(bArr, iJ2, l7Var);
                            if (i3 == l7Var.a) {
                                iJ2 = m7.j(bArr, iJ10, l7Var);
                                int i19 = l7Var.a;
                                if (i19 < 0) {
                                    throw zzkm.d();
                                }
                                if (i19 == 0) {
                                    a9VarM.add("");
                                } else {
                                    a9VarM.add(new String(bArr, iJ2, i19, b9.a));
                                    iJ2 += i19;
                                }
                            }
                        }
                    } else {
                        iJ2 = m7.j(bArr, iJ2, l7Var);
                        int i20 = l7Var.a;
                        if (i20 < 0) {
                            throw zzkm.d();
                        }
                        if (i20 == 0) {
                            a9VarM.add("");
                        } else {
                            int i21 = iJ2 + i20;
                            if (!pb.f(bArr, iJ2, i21)) {
                                throw zzkm.c();
                            }
                            a9VarM.add(new String(bArr, iJ2, i20, b9.a));
                            iJ2 = i21;
                        }
                        while (iJ2 < i2) {
                            int iJ11 = m7.j(bArr, iJ2, l7Var);
                            if (i3 == l7Var.a) {
                                iJ2 = m7.j(bArr, iJ11, l7Var);
                                int i22 = l7Var.a;
                                if (i22 < 0) {
                                    throw zzkm.d();
                                }
                                if (i22 == 0) {
                                    a9VarM.add("");
                                } else {
                                    int i23 = iJ2 + i22;
                                    if (!pb.f(bArr, iJ2, i23)) {
                                        throw zzkm.c();
                                    }
                                    a9VarM.add(new String(bArr, iJ2, i22, b9.a));
                                    iJ2 = i23;
                                }
                            }
                        }
                    }
                }
                return iJ2;
            case 27:
                if (i5 == 2) {
                    return m7.e(n(i6), i3, bArr, i, i2, a9VarM, l7Var);
                }
                return iJ2;
            case 28:
                if (i5 == 2) {
                    int iJ12 = m7.j(bArr, iJ2, l7Var);
                    int i24 = l7Var.a;
                    if (i24 < 0) {
                        throw zzkm.d();
                    }
                    if (i24 > bArr.length - iJ12) {
                        throw zzkm.f();
                    }
                    if (i24 == 0) {
                        a9VarM.add(w7.f3795b);
                    } else {
                        a9VarM.add(w7.q(bArr, iJ12, i24));
                        iJ12 += i24;
                    }
                    while (iJ12 < i2) {
                        int iJ13 = m7.j(bArr, iJ12, l7Var);
                        if (i3 != l7Var.a) {
                            return iJ12;
                        }
                        iJ12 = m7.j(bArr, iJ13, l7Var);
                        int i25 = l7Var.a;
                        if (i25 < 0) {
                            throw zzkm.d();
                        }
                        if (i25 > bArr.length - iJ12) {
                            throw zzkm.f();
                        }
                        if (i25 == 0) {
                            a9VarM.add(w7.f3795b);
                        } else {
                            a9VarM.add(w7.q(bArr, iJ12, i25));
                            iJ12 += i25;
                        }
                    }
                    return iJ12;
                }
                return iJ2;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iJ = m7.l(i3, bArr, i, i2, a9VarM, l7Var);
                    }
                    return iJ2;
                }
                iJ = m7.f(bArr, iJ2, a9VarM, l7Var);
                v8 v8Var = (v8) obj;
                ab abVar = v8Var.zzc;
                if (abVar == ab.c()) {
                    abVar = null;
                }
                Object objC = ka.c(i4, a9VarM, m(i6), abVar, this.l);
                if (objC != null) {
                    v8Var.zzc = (ab) objC;
                    return iJ;
                }
                return iJ;
            case 33:
            case 47:
                if (i5 == 2) {
                    w8 w8Var3 = (w8) a9VarM;
                    int iJ14 = m7.j(bArr, iJ2, l7Var);
                    int i26 = l7Var.a + iJ14;
                    while (iJ14 < i26) {
                        iJ14 = m7.j(bArr, iJ14, l7Var);
                        w8Var3.e(a8.a(l7Var.a));
                    }
                    if (iJ14 == i26) {
                        return iJ14;
                    }
                    throw zzkm.f();
                }
                if (i5 == 0) {
                    w8 w8Var4 = (w8) a9VarM;
                    int iJ15 = m7.j(bArr, iJ2, l7Var);
                    w8Var4.e(a8.a(l7Var.a));
                    while (iJ15 < i2) {
                        int iJ16 = m7.j(bArr, iJ15, l7Var);
                        if (i3 != l7Var.a) {
                            return iJ15;
                        }
                        iJ15 = m7.j(bArr, iJ16, l7Var);
                        w8Var4.e(a8.a(l7Var.a));
                    }
                    return iJ15;
                }
                return iJ2;
            case 34:
            case 48:
                if (i5 == 2) {
                    l9 l9Var5 = (l9) a9VarM;
                    int iJ17 = m7.j(bArr, iJ2, l7Var);
                    int i27 = l7Var.a + iJ17;
                    while (iJ17 < i27) {
                        iJ17 = m7.m(bArr, iJ17, l7Var);
                        l9Var5.d(a8.b(l7Var.f3727b));
                    }
                    if (iJ17 == i27) {
                        return iJ17;
                    }
                    throw zzkm.f();
                }
                if (i5 == 0) {
                    l9 l9Var6 = (l9) a9VarM;
                    int iM3 = m7.m(bArr, iJ2, l7Var);
                    l9Var6.d(a8.b(l7Var.f3727b));
                    while (iM3 < i2) {
                        int iJ18 = m7.j(bArr, iM3, l7Var);
                        if (i3 != l7Var.a) {
                            return iM3;
                        }
                        iM3 = m7.m(bArr, iJ18, l7Var);
                        l9Var6.d(a8.b(l7Var.f3727b));
                    }
                    return iM3;
                }
                return iJ2;
            default:
                if (i5 == 3) {
                    ia iaVarN = n(i6);
                    int i28 = (i3 & (-8)) | 4;
                    int iC = m7.c(iaVarN, bArr, i, i2, i28, l7Var);
                    a9VarM.add(l7Var.c);
                    while (iC < i2) {
                        int iJ19 = m7.j(bArr, iC, l7Var);
                        if (i3 != l7Var.a) {
                            return iC;
                        }
                        iC = m7.c(iaVarN, bArr, iJ19, i2, i28, l7Var);
                        a9VarM.add(l7Var.c);
                    }
                    return iC;
                }
                return iJ2;
        }
    }

    private final int Q(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, 0);
    }

    private final int R(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, i2);
    }

    private final int S(int i) {
        return this.a[i + 2];
    }

    private final int T(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int j(int i) {
        return (i >>> 20) & 255;
    }

    private final int k(int i) {
        return this.a[i + 1];
    }

    private static long l(Object obj, long j) {
        return ((Long) jb.k(obj, j)).longValue();
    }

    private final x8 m(int i) {
        int i2 = i / 3;
        return (x8) this.f3658b[i2 + i2 + 1];
    }

    private final ia n(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        ia iaVar = (ia) this.f3658b[i3];
        if (iaVar != null) {
            return iaVar;
        }
        ia iaVarB = fa.a().b((Class) this.f3658b[i3 + 1]);
        this.f3658b[i3] = iaVarB;
        return iaVarB;
    }

    private final Object o(int i) {
        int i2 = i / 3;
        return this.f3658b[i2 + i2];
    }

    private static Field p(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private final void q(Object obj, Object obj2, int i) {
        long jK = k(i) & 1048575;
        if (x(obj2, i)) {
            Object objK = jb.k(obj, jK);
            Object objK2 = jb.k(obj2, jK);
            if (objK != null && objK2 != null) {
                jb.x(obj, jK, b9.g(objK, objK2));
                s(obj, i);
            } else if (objK2 != null) {
                jb.x(obj, jK, objK2);
                s(obj, i);
            }
        }
    }

    private final void r(Object obj, Object obj2, int i) {
        int iK = k(i);
        int i2 = this.a[i];
        long j = iK & 1048575;
        if (A(obj2, i2, i)) {
            Object objK = A(obj, i2, i) ? jb.k(obj, j) : null;
            Object objK2 = jb.k(obj2, j);
            if (objK != null && objK2 != null) {
                jb.x(obj, j, b9.g(objK, objK2));
                t(obj, i2, i);
            } else if (objK2 != null) {
                jb.x(obj, j, objK2);
                t(obj, i2, i);
            }
        }
    }

    private final void s(Object obj, int i) {
        int iS = S(i);
        long j = 1048575 & iS;
        if (j == 1048575) {
            return;
        }
        jb.v(obj, j, (1 << (iS >>> 20)) | jb.h(obj, j));
    }

    private final void t(Object obj, int i, int i2) {
        jb.v(obj, S(i2) & 1048575, i);
    }

    private final void u(Object obj, qb qbVar) throws IOException {
        int i;
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        Unsafe unsafe = p;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < length) {
            int iK = k(i3);
            int[] iArr = this.a;
            int i6 = iArr[i3];
            int iJ = j(iK);
            if (iJ <= 17) {
                int i7 = iArr[i3 + 2];
                int i8 = i7 & i2;
                if (i8 != i5) {
                    i4 = unsafe.getInt(obj, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iK & i2;
            switch (iJ) {
                case 0:
                    if ((i4 & i) != 0) {
                        qbVar.t(i6, jb.f(obj, j));
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        qbVar.w(i6, jb.g(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        qbVar.j(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        qbVar.C(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        qbVar.r(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        qbVar.F(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        qbVar.e(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        qbVar.f(i6, jb.B(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        C(i6, unsafe.getObject(obj, j), qbVar);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        qbVar.d(i6, unsafe.getObject(obj, j), n(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        qbVar.g(i6, (w7) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        qbVar.a(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        qbVar.p(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        qbVar.v(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        qbVar.l(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        qbVar.h(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if ((i4 & i) != 0) {
                        qbVar.I(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        qbVar.H(i6, unsafe.getObject(obj, j), n(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    ka.j(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    ka.n(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    ka.q(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    ka.y(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    ka.p(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    ka.m(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    ka.l(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    ka.h(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    ka.w(this.a[i3], (List) unsafe.getObject(obj, j), qbVar);
                    break;
                case 27:
                    ka.r(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, n(i3));
                    break;
                case 28:
                    ka.i(this.a[i3], (List) unsafe.getObject(obj, j), qbVar);
                    break;
                case 29:
                    ka.x(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    break;
                case 30:
                    ka.k(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    break;
                case 31:
                    ka.s(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    break;
                case 32:
                    ka.t(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    break;
                case 33:
                    ka.u(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    break;
                case 34:
                    ka.v(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, false);
                    break;
                case 35:
                    ka.j(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 36:
                    ka.n(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 37:
                    ka.q(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 38:
                    ka.y(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 39:
                    ka.p(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 40:
                    ka.m(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 41:
                    ka.l(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 42:
                    ka.h(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 43:
                    ka.x(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 44:
                    ka.k(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 45:
                    ka.s(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 46:
                    ka.t(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 47:
                    ka.u(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 48:
                    ka.v(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, true);
                    break;
                case 49:
                    ka.o(this.a[i3], (List) unsafe.getObject(obj, j), qbVar, n(i3));
                    break;
                case 50:
                    v(qbVar, i6, unsafe.getObject(obj, j), i3);
                    break;
                case 51:
                    if (A(obj, i6, i3)) {
                        qbVar.t(i6, H(obj, j));
                    }
                    break;
                case 52:
                    if (A(obj, i6, i3)) {
                        qbVar.w(i6, I(obj, j));
                    }
                    break;
                case 53:
                    if (A(obj, i6, i3)) {
                        qbVar.j(i6, l(obj, j));
                    }
                    break;
                case 54:
                    if (A(obj, i6, i3)) {
                        qbVar.C(i6, l(obj, j));
                    }
                    break;
                case 55:
                    if (A(obj, i6, i3)) {
                        qbVar.r(i6, L(obj, j));
                    }
                    break;
                case 56:
                    if (A(obj, i6, i3)) {
                        qbVar.F(i6, l(obj, j));
                    }
                    break;
                case 57:
                    if (A(obj, i6, i3)) {
                        qbVar.e(i6, L(obj, j));
                    }
                    break;
                case 58:
                    if (A(obj, i6, i3)) {
                        qbVar.f(i6, B(obj, j));
                    }
                    break;
                case 59:
                    if (A(obj, i6, i3)) {
                        C(i6, unsafe.getObject(obj, j), qbVar);
                    }
                    break;
                case 60:
                    if (A(obj, i6, i3)) {
                        qbVar.d(i6, unsafe.getObject(obj, j), n(i3));
                    }
                    break;
                case 61:
                    if (A(obj, i6, i3)) {
                        qbVar.g(i6, (w7) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (A(obj, i6, i3)) {
                        qbVar.a(i6, L(obj, j));
                    }
                    break;
                case 63:
                    if (A(obj, i6, i3)) {
                        qbVar.p(i6, L(obj, j));
                    }
                    break;
                case 64:
                    if (A(obj, i6, i3)) {
                        qbVar.v(i6, L(obj, j));
                    }
                    break;
                case 65:
                    if (A(obj, i6, i3)) {
                        qbVar.l(i6, l(obj, j));
                    }
                    break;
                case 66:
                    if (A(obj, i6, i3)) {
                        qbVar.h(i6, L(obj, j));
                    }
                    break;
                case 67:
                    if (A(obj, i6, i3)) {
                        qbVar.I(i6, l(obj, j));
                    }
                    break;
                case 68:
                    if (A(obj, i6, i3)) {
                        qbVar.H(i6, unsafe.getObject(obj, j), n(i3));
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        za zaVar = this.l;
        zaVar.i(zaVar.c(obj), qbVar);
    }

    private final void v(qb qbVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean w(Object obj, Object obj2, int i) {
        return x(obj, i) == x(obj2, i);
    }

    private final boolean x(Object obj, int i) {
        int iS = S(i);
        long j = iS & 1048575;
        if (j != 1048575) {
            return (jb.h(obj, j) & (1 << (iS >>> 20))) != 0;
        }
        int iK = k(i);
        long j2 = iK & 1048575;
        switch (j(iK)) {
            case 0:
                return Double.doubleToRawLongBits(jb.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(jb.g(obj, j2)) != 0;
            case 2:
                return jb.i(obj, j2) != 0;
            case 3:
                return jb.i(obj, j2) != 0;
            case 4:
                return jb.h(obj, j2) != 0;
            case 5:
                return jb.i(obj, j2) != 0;
            case 6:
                return jb.h(obj, j2) != 0;
            case 7:
                return jb.B(obj, j2);
            case 8:
                Object objK = jb.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof w7) {
                    return !w7.f3795b.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return jb.k(obj, j2) != null;
            case 10:
                return !w7.f3795b.equals(jb.k(obj, j2));
            case 11:
                return jb.h(obj, j2) != 0;
            case 12:
                return jb.h(obj, j2) != 0;
            case 13:
                return jb.h(obj, j2) != 0;
            case 14:
                return jb.i(obj, j2) != 0;
            case 15:
                return jb.h(obj, j2) != 0;
            case 16:
                return jb.i(obj, j2) != 0;
            case 17:
                return jb.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean y(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return x(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean z(Object obj, int i, ia iaVar) {
        return iaVar.c(jb.k(obj, i & 1048575));
    }

    final int D(Object obj, byte[] bArr, int i, int i2, int i3, l7 l7Var) throws IOException {
        Unsafe unsafe;
        Object obj2;
        aa<T> aaVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        l7 l7Var2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        aa<T> aaVar2 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i18 = i2;
        i3 = i3;
        l7 l7Var3 = l7Var;
        Unsafe unsafe2 = p;
        int i19 = i;
        int i20 = 0;
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        int i24 = 1048575;
        while (true) {
            if (i19 < i18) {
                int i25 = i19 + 1;
                byte b2 = bArr2[i19];
                if (b2 < 0) {
                    int iK = m7.k(b2, bArr2, i25, l7Var3);
                    i4 = l7Var3.a;
                    i25 = iK;
                } else {
                    i4 = b2;
                }
                int i26 = i4 >>> 3;
                int i27 = i4 & 7;
                int iR = i26 > i21 ? aaVar2.R(i26, i22 / 3) : aaVar2.Q(i26);
                if (iR == -1) {
                    i5 = i26;
                    i6 = i25;
                    i7 = i4;
                    i8 = i23;
                    unsafe = unsafe2;
                    i3 = i3;
                    i9 = 0;
                } else {
                    int[] iArr = aaVar2.a;
                    int i28 = iArr[iR + 1];
                    int iJ = j(i28);
                    int i29 = i25;
                    long j = i28 & 1048575;
                    if (iJ <= 17) {
                        int i30 = iArr[iR + 2];
                        int i31 = 1 << (i30 >>> 20);
                        int i32 = i30 & 1048575;
                        if (i32 != i24) {
                            if (i24 != 1048575) {
                                unsafe2.putInt(obj3, i24, i23);
                            }
                            i23 = unsafe2.getInt(obj3, i32);
                            i24 = i32;
                        } else {
                            i24 = i24;
                        }
                        int i33 = i23;
                        switch (iJ) {
                            case 0:
                                i10 = iR;
                                i5 = i26;
                                i11 = i29;
                                if (i27 == 1) {
                                    jb.t(obj3, j, Double.longBitsToDouble(m7.n(bArr2, i11)));
                                    i19 = i11 + 8;
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i22 = i10;
                                    i20 = i4;
                                    i24 = i24;
                                    i18 = i2;
                                } else {
                                    i29 = i11;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 1:
                                i10 = iR;
                                i5 = i26;
                                i11 = i29;
                                if (i27 == 5) {
                                    jb.u(obj3, j, Float.intBitsToFloat(m7.b(bArr2, i11)));
                                    i19 = i11 + 4;
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i22 = i10;
                                    i20 = i4;
                                    i24 = i24;
                                    i18 = i2;
                                } else {
                                    i29 = i11;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 2:
                            case 3:
                                i10 = iR;
                                i5 = i26;
                                i11 = i29;
                                if (i27 == 0) {
                                    int iM = m7.m(bArr2, i11, l7Var3);
                                    unsafe2.putLong(obj, j, l7Var3.f3727b);
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i19 = iM;
                                    i22 = i10;
                                    i20 = i4;
                                    i24 = i24;
                                    i18 = i2;
                                } else {
                                    i29 = i11;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 4:
                            case 11:
                                i10 = iR;
                                i5 = i26;
                                i11 = i29;
                                if (i27 == 0) {
                                    i19 = m7.j(bArr2, i11, l7Var3);
                                    unsafe2.putInt(obj3, j, l7Var3.a);
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i22 = i10;
                                    i20 = i4;
                                    i24 = i24;
                                    i18 = i2;
                                } else {
                                    i29 = i11;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 5:
                            case 14:
                                int i34 = i4;
                                i5 = i26;
                                if (i27 == 1) {
                                    i10 = iR;
                                    i4 = i34;
                                    i11 = i29;
                                    unsafe2.putLong(obj, j, m7.n(bArr2, i29));
                                    i19 = i11 + 8;
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i22 = i10;
                                    i20 = i4;
                                    i24 = i24;
                                    i18 = i2;
                                } else {
                                    i10 = iR;
                                    i4 = i34;
                                    i29 = i29;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 6:
                            case 13:
                                i12 = i4;
                                i5 = i26;
                                i13 = i29;
                                if (i27 == 5) {
                                    unsafe2.putInt(obj3, j, m7.b(bArr2, i13));
                                    i19 = i13 + 4;
                                    i23 = i33 | i31;
                                    i22 = iR;
                                    i20 = i12;
                                    i21 = i5;
                                    i3 = i3;
                                } else {
                                    i10 = iR;
                                    i29 = i13;
                                    i4 = i12;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 7:
                                i12 = i4;
                                i5 = i26;
                                i13 = i29;
                                if (i27 == 0) {
                                    i19 = m7.m(bArr2, i13, l7Var3);
                                    jb.r(obj3, j, l7Var3.f3727b != 0);
                                    i23 = i33 | i31;
                                    i22 = iR;
                                    i20 = i12;
                                    i21 = i5;
                                    i3 = i3;
                                } else {
                                    i10 = iR;
                                    i29 = i13;
                                    i4 = i12;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 8:
                                i12 = i4;
                                i5 = i26;
                                i13 = i29;
                                if (i27 == 2) {
                                    i19 = (536870912 & i28) == 0 ? m7.g(bArr2, i13, l7Var3) : m7.h(bArr2, i13, l7Var3);
                                    unsafe2.putObject(obj3, j, l7Var3.c);
                                    i23 = i33 | i31;
                                    i22 = iR;
                                    i20 = i12;
                                    i21 = i5;
                                    i3 = i3;
                                } else {
                                    i10 = iR;
                                    i29 = i13;
                                    i4 = i12;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 9:
                                i14 = iR;
                                i12 = i4;
                                i5 = i26;
                                i15 = i29;
                                if (i27 == 2) {
                                    i19 = m7.d(aaVar2.n(i14), bArr2, i15, i18, l7Var3);
                                    if ((i33 & i31) == 0) {
                                        unsafe2.putObject(obj3, j, l7Var3.c);
                                    } else {
                                        unsafe2.putObject(obj3, j, b9.g(unsafe2.getObject(obj3, j), l7Var3.c));
                                    }
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i22 = i14;
                                    i20 = i12;
                                    i3 = i3;
                                } else {
                                    i29 = i15;
                                    i10 = i14;
                                    i4 = i12;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 10:
                                i14 = iR;
                                i12 = i4;
                                i5 = i26;
                                i15 = i29;
                                if (i27 == 2) {
                                    i19 = m7.a(bArr2, i15, l7Var3);
                                    unsafe2.putObject(obj3, j, l7Var3.c);
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i22 = i14;
                                    i20 = i12;
                                    i3 = i3;
                                } else {
                                    i29 = i15;
                                    i10 = i14;
                                    i4 = i12;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 12:
                                i14 = iR;
                                i12 = i4;
                                i5 = i26;
                                i15 = i29;
                                if (i27 == 0) {
                                    i19 = m7.j(bArr2, i15, l7Var3);
                                    int i35 = l7Var3.a;
                                    x8 x8VarM = aaVar2.m(i14);
                                    if (x8VarM == null || x8VarM.l(i35)) {
                                        unsafe2.putInt(obj3, j, i35);
                                        i23 = i33 | i31;
                                        i21 = i5;
                                    } else {
                                        E(obj).h(i12, Long.valueOf(i35));
                                        i21 = i5;
                                        i23 = i33;
                                    }
                                    i22 = i14;
                                    i20 = i12;
                                    i3 = i3;
                                } else {
                                    i29 = i15;
                                    i10 = i14;
                                    i4 = i12;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 15:
                                i14 = iR;
                                i12 = i4;
                                i5 = i26;
                                i15 = i29;
                                if (i27 == 0) {
                                    i19 = m7.j(bArr2, i15, l7Var3);
                                    unsafe2.putInt(obj3, j, a8.a(l7Var3.a));
                                    i23 = i33 | i31;
                                    i21 = i5;
                                    i22 = i14;
                                    i20 = i12;
                                    i3 = i3;
                                } else {
                                    i29 = i15;
                                    i10 = i14;
                                    i4 = i12;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            case 16:
                                if (i27 == 0) {
                                    int iM2 = m7.m(bArr2, i29, l7Var3);
                                    i14 = iR;
                                    i12 = i4;
                                    unsafe2.putLong(obj, j, a8.b(l7Var3.f3727b));
                                    i23 = i33 | i31;
                                    i21 = i26;
                                    i19 = iM2;
                                    i22 = i14;
                                    i20 = i12;
                                    i3 = i3;
                                } else {
                                    i5 = i26;
                                    i10 = iR;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                            default:
                                i10 = iR;
                                i5 = i26;
                                i11 = i29;
                                if (i27 == 3) {
                                    i19 = m7.c(aaVar2.n(i10), bArr, i11, i2, (i5 << 3) | 4, l7Var);
                                    if ((i33 & i31) == 0) {
                                        unsafe2.putObject(obj3, j, l7Var3.c);
                                    } else {
                                        unsafe2.putObject(obj3, j, b9.g(unsafe2.getObject(obj3, j), l7Var3.c));
                                    }
                                    i23 = i33 | i31;
                                    bArr2 = bArr;
                                    i21 = i5;
                                    i22 = i10;
                                    i20 = i4;
                                    i24 = i24;
                                    i18 = i2;
                                } else {
                                    i29 = i11;
                                    i3 = i3;
                                    i8 = i33;
                                    unsafe = unsafe2;
                                    i7 = i4;
                                    i6 = i29;
                                    i24 = i24;
                                    i9 = i10;
                                }
                                break;
                        }
                    } else {
                        int i36 = iR;
                        int i37 = i4;
                        if (iJ != 27) {
                            i8 = i23;
                            i16 = i24;
                            if (iJ <= 49) {
                                i5 = i26;
                                unsafe = unsafe2;
                                i9 = i36;
                                i19 = P(obj, bArr, i29, i2, i37, i26, i27, i36, i28, iJ, j, l7Var);
                                if (i19 != i29) {
                                    aaVar2 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    i21 = i5;
                                    i18 = i2;
                                    i3 = i3;
                                    l7Var3 = l7Var;
                                    i20 = i37;
                                    i22 = i9;
                                    i23 = i8;
                                    i24 = i16;
                                    unsafe2 = unsafe;
                                } else {
                                    i6 = i19;
                                    i7 = i37;
                                    i24 = i16;
                                }
                            } else {
                                i5 = i26;
                                unsafe = unsafe2;
                                i17 = i29;
                                i9 = i36;
                                if (iJ != 50) {
                                    i19 = N(obj, bArr, i17, i2, i37, i5, i27, i28, iJ, j, i9, l7Var);
                                    if (i19 != i17) {
                                        aaVar2 = this;
                                        obj3 = obj;
                                        bArr2 = bArr;
                                        i21 = i5;
                                        i18 = i2;
                                        i3 = i3;
                                        l7Var3 = l7Var;
                                        i20 = i37;
                                        i22 = i9;
                                        i23 = i8;
                                        i24 = i16;
                                        unsafe2 = unsafe;
                                    } else {
                                        i6 = i19;
                                        i7 = i37;
                                        i24 = i16;
                                    }
                                } else if (i27 == 2) {
                                    M(obj, bArr, i17, i2, i9, j, l7Var);
                                    throw null;
                                }
                            }
                        } else if (i27 == 2) {
                            a9 a9VarM = (a9) unsafe2.getObject(obj3, j);
                            if (!a9VarM.E()) {
                                int size = a9VarM.size();
                                a9VarM = a9VarM.m(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj3, j, a9VarM);
                            }
                            i20 = i37;
                            i24 = i24;
                            i19 = m7.e(aaVar2.n(i36), i20, bArr, i29, i2, a9VarM, l7Var);
                            bArr2 = bArr;
                            i3 = i3;
                            i21 = i26;
                            i22 = i36;
                            i23 = i23;
                            i24 = i24;
                            i18 = i2;
                        } else {
                            i8 = i23;
                            i16 = i24;
                            i5 = i26;
                            unsafe = unsafe2;
                            i17 = i29;
                            i9 = i36;
                        }
                        i6 = i17;
                        i7 = i37;
                        i24 = i16;
                    }
                }
                if (i7 != i3 || i3 == 0) {
                    if (this.f) {
                        l7Var2 = l7Var;
                        if (l7Var2.d != i8.a()) {
                            i5 = i5;
                            if (l7Var2.d.c(this.f3659e, i5) != null) {
                                throw null;
                            }
                            i19 = m7.i(i7, bArr, i6, i2, E(obj), l7Var);
                            obj = obj;
                        }
                        i18 = i2;
                        i20 = i7;
                        aaVar2 = this;
                        l7Var3 = l7Var2;
                        i21 = i5;
                        obj3 = obj;
                        i22 = i9;
                        i23 = i8;
                        unsafe2 = unsafe;
                        bArr2 = bArr;
                        i3 = i3;
                    } else {
                        l7Var2 = l7Var;
                    }
                    i19 = m7.i(i7, bArr, i6, i2, E(obj), l7Var);
                    i18 = i2;
                    i20 = i7;
                    aaVar2 = this;
                    l7Var3 = l7Var2;
                    i21 = i5;
                    obj3 = obj;
                    i22 = i9;
                    i23 = i8;
                    unsafe2 = unsafe;
                    bArr2 = bArr;
                    i3 = i3;
                } else {
                    aaVar = this;
                    obj2 = obj;
                    i19 = i6;
                    i20 = i7;
                    i23 = i8;
                }
            } else {
                unsafe = unsafe2;
                i3 = i3;
                obj2 = obj3;
                aaVar = aaVar2;
            }
        }
        if (i24 != 1048575) {
            unsafe.putInt(obj2, i24, i23);
        }
        for (int i38 = aaVar.i; i38 < aaVar.j; i38++) {
            int i39 = aaVar.h[i38];
            int i40 = aaVar.a[i39];
            Object objK = jb.k(obj2, aaVar.k(i39) & 1048575);
            if (objK != null && aaVar.m(i39) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (i19 != i2) {
                throw zzkm.e();
            }
        } else if (i19 > i2 || i20 != i3) {
            throw zzkm.e();
        }
        return i19;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void a(Object obj) {
        int i;
        int i2 = this.i;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long jK = k(this.h[i2]) & 1048575;
            Object objK = jb.k(obj, jK);
            if (objK != null) {
                ((r9) objK).c();
                jb.x(obj, jK, objK);
            }
            i2++;
        }
        int length = this.h.length;
        while (i < length) {
            this.k.a(obj, this.h[i]);
            i++;
        }
        this.l.g(obj);
        if (this.f) {
            this.m.b(obj);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void b(Object obj, byte[] bArr, int i, int i2, l7 l7Var) throws IOException {
        if (this.g) {
            O(obj, bArr, i, i2, l7Var);
        } else {
            D(obj, bArr, i, i2, 0, l7Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[LOOP:1: B:45:0x00b4->B:50:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.ia
    public final boolean c(Object obj) {
        int i;
        int i2;
        List list;
        ia iaVarN;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.i) {
            int i7 = this.h[i6];
            int i8 = this.a[i7];
            int iK = k(i7);
            int i9 = this.a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = p.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iK) != 0 && !y(obj, i7, i, i2, i11)) {
                return false;
            }
            int iJ = j(iK);
            if (iJ == 9 || iJ == 17) {
                if (y(obj, i7, i, i2, i11) && !z(obj, iK, n(i7))) {
                    return false;
                }
            } else if (iJ == 27) {
                list = (List) jb.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    iaVarN = n(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!iaVarN.c(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iJ == 60 || iJ == 68) {
                if (A(obj, i8, i7) && !z(obj, iK, n(i7))) {
                    return false;
                }
            } else if (iJ == 49) {
                list = (List) jb.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    iaVarN = n(i7);
                    while (i3 < list.size()) {
                        if (!iaVarN.c(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iJ == 50 && !((r9) jb.k(obj, iK & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final int d(Object obj) {
        int i;
        int iC;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iK = k(i3);
            int i4 = this.a[i3];
            long j = 1048575 & iK;
            int iHashCode = 37;
            switch (j(iK)) {
                case 0:
                    i = i2 * 53;
                    iC = b9.c(Double.doubleToLongBits(jb.f(obj, j)));
                    i2 = i + iC;
                    break;
                case 1:
                    i = i2 * 53;
                    iC = Float.floatToIntBits(jb.g(obj, j));
                    i2 = i + iC;
                    break;
                case 2:
                    i = i2 * 53;
                    iC = b9.c(jb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 3:
                    i = i2 * 53;
                    iC = b9.c(jb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 4:
                    i = i2 * 53;
                    iC = jb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 5:
                    i = i2 * 53;
                    iC = b9.c(jb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 6:
                    i = i2 * 53;
                    iC = jb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 7:
                    i = i2 * 53;
                    iC = b9.a(jb.B(obj, j));
                    i2 = i + iC;
                    break;
                case 8:
                    i = i2 * 53;
                    iC = ((String) jb.k(obj, j)).hashCode();
                    i2 = i + iC;
                    break;
                case 9:
                    Object objK = jb.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iC = jb.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 11:
                    i = i2 * 53;
                    iC = jb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 12:
                    i = i2 * 53;
                    iC = jb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 13:
                    i = i2 * 53;
                    iC = jb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 14:
                    i = i2 * 53;
                    iC = b9.c(jb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 15:
                    i = i2 * 53;
                    iC = jb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 16:
                    i = i2 * 53;
                    iC = b9.c(jb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 17:
                    Object objK2 = jb.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iC = jb.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 50:
                    i = i2 * 53;
                    iC = jb.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = b9.c(Double.doubleToLongBits(H(obj, j)));
                        i2 = i + iC;
                    }
                    break;
                case 52:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Float.floatToIntBits(I(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 53:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = b9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 54:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = b9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 55:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 56:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = b9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 57:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 58:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = b9.a(B(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 59:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = ((String) jb.k(obj, j)).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 60:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = jb.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 61:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = jb.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 62:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 63:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 64:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 65:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = b9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 66:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 67:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = b9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 68:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = jb.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.l.c(obj).hashCode();
        if (!this.f) {
            return iHashCode2;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final int e(Object obj) {
        return this.g ? K(obj) : J(obj);
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final Object f() {
        return ((v8) this.f3659e).v(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void g(Object obj, Object obj2) {
        if (obj2 == null) {
            throw null;
        }
        for (int i = 0; i < this.a.length; i += 3) {
            int iK = k(i);
            long j = 1048575 & iK;
            int i2 = this.a[i];
            switch (j(iK)) {
                case 0:
                    if (x(obj2, i)) {
                        jb.t(obj, j, jb.f(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 1:
                    if (x(obj2, i)) {
                        jb.u(obj, j, jb.g(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 2:
                    if (x(obj2, i)) {
                        jb.w(obj, j, jb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 3:
                    if (x(obj2, i)) {
                        jb.w(obj, j, jb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 4:
                    if (x(obj2, i)) {
                        jb.v(obj, j, jb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 5:
                    if (x(obj2, i)) {
                        jb.w(obj, j, jb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 6:
                    if (x(obj2, i)) {
                        jb.v(obj, j, jb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 7:
                    if (x(obj2, i)) {
                        jb.r(obj, j, jb.B(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 8:
                    if (x(obj2, i)) {
                        jb.x(obj, j, jb.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 9:
                    q(obj, obj2, i);
                    break;
                case 10:
                    if (x(obj2, i)) {
                        jb.x(obj, j, jb.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 11:
                    if (x(obj2, i)) {
                        jb.v(obj, j, jb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 12:
                    if (x(obj2, i)) {
                        jb.v(obj, j, jb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 13:
                    if (x(obj2, i)) {
                        jb.v(obj, j, jb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 14:
                    if (x(obj2, i)) {
                        jb.w(obj, j, jb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 15:
                    if (x(obj2, i)) {
                        jb.v(obj, j, jb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 16:
                    if (x(obj2, i)) {
                        jb.w(obj, j, jb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 17:
                    q(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.b(obj, obj2, j);
                    break;
                case 50:
                    ka.B(this.n, obj, obj2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (A(obj2, i2, i)) {
                        jb.x(obj, j, jb.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 60:
                    r(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (A(obj2, i2, i)) {
                        jb.x(obj, j, jb.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 68:
                    r(obj, obj2, i);
                    break;
            }
        }
        ka.f(this.l, obj, obj2);
        if (this.f) {
            ka.e(this.m, obj, obj2);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final void h(Object obj, qb qbVar) throws IOException {
        if (!this.g) {
            u(obj, qbVar);
            return;
        }
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iK = k(i);
            int i2 = this.a[i];
            switch (j(iK)) {
                case 0:
                    if (x(obj, i)) {
                        qbVar.t(i2, jb.f(obj, iK & 1048575));
                    }
                    break;
                case 1:
                    if (x(obj, i)) {
                        qbVar.w(i2, jb.g(obj, iK & 1048575));
                    }
                    break;
                case 2:
                    if (x(obj, i)) {
                        qbVar.j(i2, jb.i(obj, iK & 1048575));
                    }
                    break;
                case 3:
                    if (x(obj, i)) {
                        qbVar.C(i2, jb.i(obj, iK & 1048575));
                    }
                    break;
                case 4:
                    if (x(obj, i)) {
                        qbVar.r(i2, jb.h(obj, iK & 1048575));
                    }
                    break;
                case 5:
                    if (x(obj, i)) {
                        qbVar.F(i2, jb.i(obj, iK & 1048575));
                    }
                    break;
                case 6:
                    if (x(obj, i)) {
                        qbVar.e(i2, jb.h(obj, iK & 1048575));
                    }
                    break;
                case 7:
                    if (x(obj, i)) {
                        qbVar.f(i2, jb.B(obj, iK & 1048575));
                    }
                    break;
                case 8:
                    if (x(obj, i)) {
                        C(i2, jb.k(obj, iK & 1048575), qbVar);
                    }
                    break;
                case 9:
                    if (x(obj, i)) {
                        qbVar.d(i2, jb.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 10:
                    if (x(obj, i)) {
                        qbVar.g(i2, (w7) jb.k(obj, iK & 1048575));
                    }
                    break;
                case 11:
                    if (x(obj, i)) {
                        qbVar.a(i2, jb.h(obj, iK & 1048575));
                    }
                    break;
                case 12:
                    if (x(obj, i)) {
                        qbVar.p(i2, jb.h(obj, iK & 1048575));
                    }
                    break;
                case 13:
                    if (x(obj, i)) {
                        qbVar.v(i2, jb.h(obj, iK & 1048575));
                    }
                    break;
                case 14:
                    if (x(obj, i)) {
                        qbVar.l(i2, jb.i(obj, iK & 1048575));
                    }
                    break;
                case 15:
                    if (x(obj, i)) {
                        qbVar.h(i2, jb.h(obj, iK & 1048575));
                    }
                    break;
                case 16:
                    if (x(obj, i)) {
                        qbVar.I(i2, jb.i(obj, iK & 1048575));
                    }
                    break;
                case 17:
                    if (x(obj, i)) {
                        qbVar.H(i2, jb.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 18:
                    ka.j(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 19:
                    ka.n(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 20:
                    ka.q(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 21:
                    ka.y(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 22:
                    ka.p(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 23:
                    ka.m(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 24:
                    ka.l(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 25:
                    ka.h(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 26:
                    ka.w(i2, (List) jb.k(obj, iK & 1048575), qbVar);
                    break;
                case 27:
                    ka.r(i2, (List) jb.k(obj, iK & 1048575), qbVar, n(i));
                    break;
                case 28:
                    ka.i(i2, (List) jb.k(obj, iK & 1048575), qbVar);
                    break;
                case 29:
                    ka.x(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 30:
                    ka.k(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 31:
                    ka.s(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 32:
                    ka.t(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 33:
                    ka.u(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 34:
                    ka.v(i2, (List) jb.k(obj, iK & 1048575), qbVar, false);
                    break;
                case 35:
                    ka.j(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 36:
                    ka.n(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 37:
                    ka.q(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 38:
                    ka.y(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 39:
                    ka.p(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 40:
                    ka.m(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 41:
                    ka.l(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 42:
                    ka.h(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 43:
                    ka.x(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 44:
                    ka.k(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 45:
                    ka.s(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 46:
                    ka.t(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 47:
                    ka.u(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 48:
                    ka.v(i2, (List) jb.k(obj, iK & 1048575), qbVar, true);
                    break;
                case 49:
                    ka.o(i2, (List) jb.k(obj, iK & 1048575), qbVar, n(i));
                    break;
                case 50:
                    v(qbVar, i2, jb.k(obj, iK & 1048575), i);
                    break;
                case 51:
                    if (A(obj, i2, i)) {
                        qbVar.t(i2, H(obj, iK & 1048575));
                    }
                    break;
                case 52:
                    if (A(obj, i2, i)) {
                        qbVar.w(i2, I(obj, iK & 1048575));
                    }
                    break;
                case 53:
                    if (A(obj, i2, i)) {
                        qbVar.j(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 54:
                    if (A(obj, i2, i)) {
                        qbVar.C(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 55:
                    if (A(obj, i2, i)) {
                        qbVar.r(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 56:
                    if (A(obj, i2, i)) {
                        qbVar.F(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 57:
                    if (A(obj, i2, i)) {
                        qbVar.e(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 58:
                    if (A(obj, i2, i)) {
                        qbVar.f(i2, B(obj, iK & 1048575));
                    }
                    break;
                case 59:
                    if (A(obj, i2, i)) {
                        C(i2, jb.k(obj, iK & 1048575), qbVar);
                    }
                    break;
                case 60:
                    if (A(obj, i2, i)) {
                        qbVar.d(i2, jb.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 61:
                    if (A(obj, i2, i)) {
                        qbVar.g(i2, (w7) jb.k(obj, iK & 1048575));
                    }
                    break;
                case 62:
                    if (A(obj, i2, i)) {
                        qbVar.a(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 63:
                    if (A(obj, i2, i)) {
                        qbVar.p(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 64:
                    if (A(obj, i2, i)) {
                        qbVar.v(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 65:
                    if (A(obj, i2, i)) {
                        qbVar.l(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 66:
                    if (A(obj, i2, i)) {
                        qbVar.h(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 67:
                    if (A(obj, i2, i)) {
                        qbVar.I(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 68:
                    if (A(obj, i2, i)) {
                        qbVar.H(i2, jb.k(obj, iK & 1048575), n(i));
                    }
                    break;
            }
        }
        za zaVar = this.l;
        zaVar.i(zaVar.c(obj), qbVar);
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final boolean i(Object obj, Object obj2) {
        boolean z;
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iK = k(i);
            long j = iK & 1048575;
            switch (j(iK)) {
                case 0:
                    if (!w(obj, obj2, i) || Double.doubleToLongBits(jb.f(obj, j)) != Double.doubleToLongBits(jb.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!w(obj, obj2, i) || Float.floatToIntBits(jb.g(obj, j)) != Float.floatToIntBits(jb.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!w(obj, obj2, i) || jb.i(obj, j) != jb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!w(obj, obj2, i) || jb.i(obj, j) != jb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!w(obj, obj2, i) || jb.h(obj, j) != jb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!w(obj, obj2, i) || jb.i(obj, j) != jb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!w(obj, obj2, i) || jb.h(obj, j) != jb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!w(obj, obj2, i) || jb.B(obj, j) != jb.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!w(obj, obj2, i) || !ka.z(jb.k(obj, j), jb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!w(obj, obj2, i) || !ka.z(jb.k(obj, j), jb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!w(obj, obj2, i) || !ka.z(jb.k(obj, j), jb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!w(obj, obj2, i) || jb.h(obj, j) != jb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!w(obj, obj2, i) || jb.h(obj, j) != jb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!w(obj, obj2, i) || jb.h(obj, j) != jb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!w(obj, obj2, i) || jb.i(obj, j) != jb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!w(obj, obj2, i) || jb.h(obj, j) != jb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!w(obj, obj2, i) || jb.i(obj, j) != jb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!w(obj, obj2, i) || !ka.z(jb.k(obj, j), jb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    z = ka.z(jb.k(obj, j), jb.k(obj2, j));
                    break;
                case 50:
                    z = ka.z(jb.k(obj, j), jb.k(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jS = S(i) & 1048575;
                    if (jb.h(obj, jS) != jb.h(obj2, jS) || !ka.z(jb.k(obj, j), jb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!z) {
                return false;
            }
        }
        if (!this.l.c(obj).equals(this.l.c(obj2))) {
            return false;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        throw null;
    }
}
