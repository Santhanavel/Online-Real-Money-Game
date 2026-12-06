package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class fg extends ew {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f5487b = 10000;
    private static int c = 10000;
    private static int d = 10000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f5488e = 10485760;
    private static int f = 104857600;

    public static class a extends ew.a {
        public a() {
            super(false, true);
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.ew.a, com.xiaomi.push.fc
        public fa a(fj fjVar) {
            fg fgVar = new fg(fjVar, ((ew.a) this).f616a, this.f5484b);
            int i = ((ew.a) this).a;
            if (i != 0) {
                fgVar.b(i);
            }
            return fgVar;
        }
    }

    public fg(fj fjVar, boolean z, boolean z2) {
        super(fjVar, z, z2);
    }

    @Override // com.xiaomi.push.ew, com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    public ey mo413a() throws eu {
        byte bA = a();
        int iMo410a = mo410a();
        if (iMo410a <= c) {
            return new ey(bA, iMo410a);
        }
        throw new fb(3, "Thrift list size " + iMo410a + " out of range!");
    }

    @Override // com.xiaomi.push.ew, com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    public ez mo414a() throws eu {
        byte bA = a();
        byte bA2 = a();
        int iMo410a = mo410a();
        if (iMo410a <= f5487b) {
            return new ez(bA, bA2, iMo410a);
        }
        throw new fb(3, "Thrift map size " + iMo410a + " out of range!");
    }

    @Override // com.xiaomi.push.ew, com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    public fe mo415a() throws eu {
        byte bA = a();
        int iMo410a = mo410a();
        if (iMo410a <= d) {
            return new fe(bA, iMo410a);
        }
        throw new fb(3, "Thrift set size " + iMo410a + " out of range!");
    }

    @Override // com.xiaomi.push.ew, com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    public String mo417a() throws eu {
        int iMo410a = mo410a();
        if (iMo410a > f5488e) {
            throw new fb(3, "Thrift string size " + iMo410a + " out of range!");
        }
        if (((fa) this).a.b() < iMo410a) {
            return a(iMo410a);
        }
        try {
            String str = new String(((fa) this).a.mo424a(), ((fa) this).a.a(), iMo410a, "UTF-8");
            ((fa) this).a.a(iMo410a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new eu("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.ew, com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo418a() throws eu {
        int iMo410a = mo410a();
        if (iMo410a > f) {
            throw new fb(3, "Thrift binary size " + iMo410a + " out of range!");
        }
        c(iMo410a);
        if (((fa) this).a.b() >= iMo410a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((fa) this).a.mo424a(), ((fa) this).a.a(), iMo410a);
            ((fa) this).a.a(iMo410a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo410a];
        ((fa) this).a.b(bArr, 0, iMo410a);
        return ByteBuffer.wrap(bArr);
    }
}
