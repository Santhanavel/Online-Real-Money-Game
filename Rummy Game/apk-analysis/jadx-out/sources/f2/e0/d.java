package f2.e0;

import java.security.MessageDigest;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HashFunction.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: compiled from: HashFunction.kt */
    public static final class a implements c {
        private final MessageDigest a;

        a(String str) {
            this.a = MessageDigest.getInstance(str);
        }

        @Override // f2.e0.c
        public byte[] a() {
            return this.a.digest();
        }

        @Override // f2.e0.c
        public void b(byte[] bArr, int i, int i2) {
            l.e(bArr, "input");
            this.a.update(bArr, i, i2);
        }
    }

    public static final c a(String str) {
        l.e(str, "algorithm");
        return new a(str);
    }
}
