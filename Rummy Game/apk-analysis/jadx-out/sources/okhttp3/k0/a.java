package okhttp3.k0;

import com.xiaomi.mipush.sdk.Constants;
import f2.f;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.text.p;
import kotlin.text.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: hostnames.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final boolean a(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (l.g(cCharAt, 31) <= 0 || l.g(cCharAt, 127) >= 0 || q.Q(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean b(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char cCharAt = str.charAt(i5);
                if (l.g(cCharAt, 48) < 0 || l.g(cCharAt, 57) > 0) {
                    break;
                }
                if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i5++;
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[LOOP:1: B:30:0x0069->B:34:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x007c A[EDGE_INSN: B:55:0x007c->B:35:0x007c BREAK  A[LOOP:1: B:30:0x0069->B:34:0x0076], SYNTHETIC] */
    private static final InetAddress c(String str, int i, int i2) {
        int i3;
        int i4;
        int iE;
        byte[] bArr = new byte[16];
        int i5 = i;
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (i5 < i2) {
            if (i6 == 16) {
                return null;
            }
            int i9 = i5 + 2;
            if (i9 <= i2 && p.A(str, "::", i5, false, 4, null)) {
                if (i7 != -1) {
                    return null;
                }
                i6 += 2;
                if (i9 == i2) {
                    i7 = i6;
                    break;
                }
                i8 = i9;
                i7 = i6;
                i5 = i8;
                i3 = 0;
                while (i5 < i2) {
                    iE = c.E(str.charAt(i5));
                    if (iE == -1) {
                        break;
                        break;
                    }
                    i3 = (i3 << 4) + iE;
                    i5++;
                }
                i4 = i5 - i8;
                if (i4 != 0) {
                }
                return null;
            }
            if (i6 != 0) {
                if (!p.A(str, Constants.COLON_SEPARATOR, i5, false, 4, null)) {
                    if (!p.A(str, ".", i5, false, 4, null) || !b(str, i8, i2, bArr, i6 - 2)) {
                        return null;
                    }
                    i6 += 2;
                    break;
                }
                i5++;
            }
            i8 = i5;
            i5 = i8;
            i3 = 0;
            while (i5 < i2) {
                iE = c.E(str.charAt(i5));
                if (iE == -1) {
                    break;
                }
                i3 = (i3 << 4) + iE;
                i5++;
            }
            i4 = i5 - i8;
            if (i4 != 0 || i4 > 4) {
                return null;
            }
            int i10 = i6 + 1;
            bArr[i6] = (byte) ((i3 >>> 8) & 255);
            i6 = i10 + 1;
            bArr[i10] = (byte) (i3 & 255);
        }
        if (i6 != 16) {
            if (i7 == -1) {
                return null;
            }
            int i11 = i6 - i7;
            System.arraycopy(bArr, i7, bArr, 16 - i11, i11);
            Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    private static final String d(byte[] bArr) {
        int i = 0;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i2 = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        f fVar = new f();
        while (i < bArr.length) {
            if (i == i2) {
                fVar.Q0(58);
                i += i4;
                if (i == 16) {
                    fVar.Q0(58);
                }
            } else {
                if (i > 0) {
                    fVar.Q0(58);
                }
                fVar.S0((c.b(bArr[i], 255) << 8) | c.b(bArr[i + 1], 255));
                i += 2;
            }
        }
        return fVar.z0();
    }

    public static final String e(String str) {
        l.e(str, "$this$toCanonicalHost");
        if (!q.G(str, Constants.COLON_SEPARATOR, false, 2, null)) {
            try {
                String ascii = IDN.toASCII(str);
                l.d(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                l.d(locale, "Locale.US");
                if (ascii == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = ascii.toLowerCase(locale);
                l.d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!(lowerCase.length() == 0) && !a(lowerCase)) {
                    return lowerCase;
                }
                return null;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressC = (p.B(str, "[", false, 2, null) && p.n(str, "]", false, 2, null)) ? c(str, 1, str.length() - 1) : c(str, 0, str.length());
        if (inetAddressC == null) {
            return null;
        }
        byte[] address = inetAddressC.getAddress();
        if (address.length == 16) {
            l.d(address, "address");
            return d(address);
        }
        if (address.length == 4) {
            return inetAddressC.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
