package okhttp3.k0.m;

import java.io.IOException;
import kotlin.text.o;
import kotlin.text.p;
import kotlin.text.q;
import kotlin.u.d.l;
import okhttp3.w;

/* JADX INFO: compiled from: WebSocketExtensions.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final a g = new a(null);
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f6749b;
    public final boolean c;
    public final Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6750e;
    public final boolean f;

    /* JADX INFO: compiled from: WebSocketExtensions.kt */
    public static final class a {
        private a() {
        }

        /* JADX WARN: Code duplicated, block: B:51:0x00c3 A[PHI: r7 r9
  0x00c3: PHI (r7v6 java.lang.Integer) = (r7v4 java.lang.Integer), (r7v4 java.lang.Integer), (r7v8 java.lang.Integer) binds: [B:45:0x00b9, B:42:0x00b0, B:26:0x0089] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r9v9 java.lang.Integer) = (r9v4 java.lang.Integer), (r9v6 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:45:0x00b9, B:42:0x00b0, B:26:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
        public final e a(w wVar) throws IOException {
            l.e(wVar, "responseHeaders");
            int size = wVar.size();
            boolean z = false;
            Integer numI = null;
            boolean z2 = false;
            Integer numI2 = null;
            boolean z3 = false;
            boolean z4 = false;
            for (int i = 0; i < size; i++) {
                if (p.o(wVar.b(i), "Sec-WebSocket-Extensions", true)) {
                    String strH = wVar.h(i);
                    int i2 = 0;
                    while (i2 < strH.length()) {
                        int iO = okhttp3.k0.c.o(strH, ',', i2, 0, 4, null);
                        int iM = okhttp3.k0.c.m(strH, ';', i2, iO);
                        String strU = okhttp3.k0.c.U(strH, i2, iM);
                        int i3 = iM + 1;
                        if (p.o(strU, "permessage-deflate", true)) {
                            if (z) {
                                z4 = true;
                            }
                            while (i3 < iO) {
                                int iM2 = okhttp3.k0.c.m(strH, ';', i3, iO);
                                int iM3 = okhttp3.k0.c.m(strH, '=', i3, iM2);
                                String strU2 = okhttp3.k0.c.U(strH, i3, iM3);
                                String strH0 = iM3 < iM2 ? q.h0(okhttp3.k0.c.U(strH, iM3 + 1, iM2), "\"") : null;
                                int i4 = iM2 + 1;
                                if (p.o(strU2, "client_max_window_bits", true)) {
                                    if (numI != null) {
                                        z4 = true;
                                    }
                                    numI = strH0 != null ? o.i(strH0) : null;
                                    if (numI == null) {
                                        z4 = true;
                                    }
                                } else if (p.o(strU2, "client_no_context_takeover", true)) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (strH0 != null) {
                                        z4 = true;
                                    }
                                    z2 = true;
                                } else if (p.o(strU2, "server_max_window_bits", true)) {
                                    if (numI2 != null) {
                                        z4 = true;
                                    }
                                    numI2 = strH0 != null ? o.i(strH0) : null;
                                    if (numI2 == null) {
                                        z4 = true;
                                    }
                                } else if (p.o(strU2, "server_no_context_takeover", true)) {
                                    if (z3) {
                                        z4 = true;
                                    }
                                    if (strH0 != null) {
                                        z4 = true;
                                    }
                                    z3 = true;
                                } else {
                                    z4 = true;
                                }
                                i3 = i4;
                            }
                            i2 = i3;
                            z = true;
                        } else {
                            i2 = i3;
                            z4 = true;
                        }
                    }
                }
            }
            return new e(z, numI, z2, numI2, z3, z4);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public e() {
        this(false, null, false, null, false, false, 63, null);
    }

    public e(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4) {
        this.a = z;
        this.f6749b = num;
        this.c = z2;
        this.d = num2;
        this.f6750e = z3;
        this.f = z4;
    }

    public final boolean a(boolean z) {
        return z ? this.c : this.f6750e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && l.a(this.f6749b, eVar.f6749b) && this.c == eVar.c && l.a(this.d, eVar.d) && this.f6750e == eVar.f6750e && this.f == eVar.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Integer num = this.f6749b;
        int iHashCode = (i + (num != null ? num.hashCode() : 0)) * 31;
        boolean z2 = this.c;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (iHashCode + r2) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (i2 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z3 = this.f6750e;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (iHashCode2 + r3) * 31;
        boolean z4 = this.f;
        return i3 + (z4 ? 1 : z4);
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.a + ", clientMaxWindowBits=" + this.f6749b + ", clientNoContextTakeover=" + this.c + ", serverMaxWindowBits=" + this.d + ", serverNoContextTakeover=" + this.f6750e + ", unknownValues=" + this.f + ")";
    }

    public /* synthetic */ e(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4, int i, kotlin.u.d.g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z2, (i & 8) == 0 ? num2 : null, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }
}
