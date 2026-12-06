package f2;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import in.juspay.hypersdk.core.Labels;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes4.dex */
public class i implements Serializable, Comparable<i> {
    private transient int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f5613b;
    private final byte[] c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5612e = new a(null);
    public static final i d = new i(new byte[0]);

    /* JADX INFO: compiled from: ByteString.kt */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ i g(a aVar, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = bArr.length;
            }
            return aVar.f(bArr, i, i2);
        }

        public final i a(String str) {
            kotlin.u.d.l.e(str, "$this$decodeBase64");
            byte[] bArrA = f2.a.a(str);
            if (bArrA != null) {
                return new i(bArrA);
            }
            return null;
        }

        public final i b(String str) {
            kotlin.u.d.l.e(str, "$this$decodeHex");
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((f2.e0.b.g(str.charAt(i2)) << 4) + f2.e0.b.g(str.charAt(i2 + 1)));
            }
            return new i(bArr);
        }

        public final i c(String str, Charset charset) {
            kotlin.u.d.l.e(str, "$this$encode");
            kotlin.u.d.l.e(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            kotlin.u.d.l.d(bytes, "(this as java.lang.String).getBytes(charset)");
            return new i(bytes);
        }

        public final i d(String str) {
            kotlin.u.d.l.e(str, "$this$encodeUtf8");
            i iVar = new i(b.a(str));
            iVar.s(str);
            return iVar;
        }

        public final i e(byte... bArr) {
            kotlin.u.d.l.e(bArr, Labels.Device.DATA);
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            kotlin.u.d.l.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
            return new i(bArrCopyOf);
        }

        public final i f(byte[] bArr, int i, int i2) {
            kotlin.u.d.l.e(bArr, "$this$toByteString");
            c.b(bArr.length, i, i2);
            return new i(kotlin.collections.i.g(bArr, i, i2 + i));
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public i(byte[] bArr) {
        kotlin.u.d.l.e(bArr, Labels.Device.DATA);
        this.c = bArr;
    }

    public static final i c(String str) {
        return f5612e.a(str);
    }

    public static final i e(String str) {
        return f5612e.d(str);
    }

    public static final i o(byte... bArr) {
        return f5612e.e(bArr);
    }

    public void A(f fVar, int i, int i2) {
        kotlin.u.d.l.e(fVar, "buffer");
        f2.e0.b.f(this, fVar, i, i2);
    }

    public String a() {
        return f2.a.c(g(), null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        kotlin.u.d.l.e(iVar, "other");
        int iV = v();
        int iV2 = iVar.v();
        int iMin = Math.min(iV, iV2);
        for (int i = 0; i < iMin; i++) {
            int iF = f(i) & 255;
            int iF2 = iVar.f(i) & 255;
            if (iF != iF2) {
                if (iF < iF2) {
                    return -1;
                }
                return 1;
            }
        }
        if (iV == iV2) {
            return 0;
        }
        if (iV < iV2) {
            return -1;
        }
        return 1;
    }

    public i d(String str) {
        kotlin.u.d.l.e(str, "algorithm");
        return f2.e0.b.d(this, str);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.v() == g().length && iVar.q(0, g(), 0, g().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte f(int i) {
        return m(i);
    }

    public final byte[] g() {
        return this.c;
    }

    public final int h() {
        return this.a;
    }

    public int hashCode() {
        int iH = h();
        if (iH != 0) {
            return iH;
        }
        int iHashCode = Arrays.hashCode(g());
        r(iHashCode);
        return iHashCode;
    }

    public int i() {
        return g().length;
    }

    public final String j() {
        return this.f5613b;
    }

    public String k() {
        char[] cArr = new char[g().length * 2];
        int i = 0;
        for (byte b2 : g()) {
            int i2 = i + 1;
            cArr[i] = f2.e0.b.h()[(b2 >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = f2.e0.b.h()[b2 & 15];
        }
        return new String(cArr);
    }

    public byte[] l() {
        return g();
    }

    public byte m(int i) {
        return g()[i];
    }

    public final i n() {
        return d("MD5");
    }

    public boolean p(int i, i iVar, int i2, int i3) {
        kotlin.u.d.l.e(iVar, "other");
        return iVar.q(i2, g(), i, i3);
    }

    public boolean q(int i, byte[] bArr, int i2, int i3) {
        kotlin.u.d.l.e(bArr, "other");
        return i >= 0 && i <= g().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && c.a(g(), i, bArr, i2, i3);
    }

    public final void r(int i) {
        this.a = i;
    }

    public final void s(String str) {
        this.f5613b = str;
    }

    public final i t() {
        return d("SHA-1");
    }

    public String toString() {
        if (g().length == 0) {
            return "[size=0]";
        }
        int iC = f2.e0.b.c(g(), 64);
        if (iC == -1) {
            if (g().length <= 64) {
                return "[hex=" + k() + ']';
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[size=");
            sb.append(g().length);
            sb.append(" hex=");
            if (64 <= g().length) {
                sb.append((64 == g().length ? this : new i(kotlin.collections.i.g(g(), 0, 64))).k());
                sb.append("…]");
                return sb.toString();
            }
            throw new IllegalArgumentException(("endIndex > length(" + g().length + ')').toString());
        }
        String strZ = z();
        if (strZ == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = strZ.substring(0, iC);
        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        String strX = kotlin.text.p.x(kotlin.text.p.x(kotlin.text.p.x(strSubstring, "\\", "\\\\", false, 4, null), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\\n", false, 4, null), "\r", "\\r", false, 4, null);
        if (iC >= strZ.length()) {
            return "[text=" + strX + ']';
        }
        return "[size=" + g().length + " text=" + strX + "…]";
    }

    public final i u() {
        return d("SHA-256");
    }

    public final int v() {
        return i();
    }

    public final boolean w(i iVar) {
        kotlin.u.d.l.e(iVar, "prefix");
        return p(0, iVar, 0, iVar.v());
    }

    public i x() {
        byte b2;
        for (int i = 0; i < g().length; i++) {
            byte b3 = g()[i];
            byte b4 = (byte) 65;
            if (b3 >= b4 && b3 <= (b2 = (byte) 90)) {
                byte[] bArrG = g();
                byte[] bArrCopyOf = Arrays.copyOf(bArrG, bArrG.length);
                kotlin.u.d.l.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i] = (byte) (b3 + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b5 = bArrCopyOf[i2];
                    if (b5 >= b4 && b5 <= b2) {
                        bArrCopyOf[i2] = (byte) (b5 + 32);
                    }
                }
                return new i(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] y() {
        byte[] bArrG = g();
        byte[] bArrCopyOf = Arrays.copyOf(bArrG, bArrG.length);
        kotlin.u.d.l.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return bArrCopyOf;
    }

    public String z() {
        String strJ = j();
        if (strJ != null) {
            return strJ;
        }
        String strB = b.b(l());
        s(strB);
        return strB;
    }
}
