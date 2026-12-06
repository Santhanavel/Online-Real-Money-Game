package com.fingerprintjs.android.fingerprint.i;

import kotlin.collections.j;
import kotlin.u.c.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: MediaDrmIdProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: compiled from: MediaDrmIdProvider.kt */
    static final class a extends m implements l<Byte, CharSequence> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final CharSequence a(byte b2) {
            String str = String.format("%02x", Byte.valueOf(b2));
            kotlin.u.d.l.d(str, "format(\"%02x\", it)");
            return str;
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b2) {
            return a(b2.byteValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(byte[] bArr) {
        return j.z(bArr, "", null, null, 0, null, a.a, 30, null);
    }
}
