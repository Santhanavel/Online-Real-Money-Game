package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class bt {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    int f215a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bh.a f216a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f217a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f218a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f219b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f5385b = df.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    private static long a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final byte[] f214a = new byte[0];

    public bt() {
        this.f218a = (short) 2;
        this.f219b = f214a;
        this.f217a = null;
        this.f216a = new bh.a();
        this.f215a = 1;
    }

    bt(bh.a aVar, short s, byte[] bArr) {
        this.f218a = (short) 2;
        this.f219b = f214a;
        this.f217a = null;
        this.f216a = aVar;
        this.f218a = s;
        this.f219b = bArr;
        this.f215a = 2;
    }

    @Deprecated
    public static bt a(cu cuVar, String str) {
        int i;
        bt btVar = new bt();
        try {
            i = Integer.parseInt(cuVar.k());
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Blob parse chid err " + e2.getMessage());
            i = 1;
        }
        btVar.a(i);
        btVar.a(cuVar.j());
        btVar.c(cuVar.m());
        btVar.b(cuVar.n());
        btVar.a("XMLMSG", (String) null);
        try {
            btVar.a(cuVar.mo272a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                btVar.a((short) 3);
            } else {
                btVar.a((short) 2);
                btVar.a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e3) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Blob setPayload err： " + e3.getMessage());
        }
        return btVar;
    }

    static bt a(ByteBuffer byteBuffer) throws IOException {
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            short s = byteBufferSlice.getShort(0);
            short s2 = byteBufferSlice.getShort(2);
            int i = byteBufferSlice.getInt(4);
            bh.a aVar = new bh.a();
            aVar.a(byteBufferSlice.array(), byteBufferSlice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            byteBufferSlice.position(s2 + 8);
            byteBufferSlice.get(bArr, 0, i);
            return new bt(aVar, s, bArr);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("read Blob err :" + e2.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    public static synchronized String d() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(f5385b);
        long j = a;
        a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    public int a() {
        return this.f216a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m216a() {
        return this.f216a.m146c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    ByteBuffer mo217a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f218a);
        byteBuffer.putShort((short) this.f216a.a());
        byteBuffer.putInt(this.f219b.length);
        int iPosition = byteBuffer.position();
        this.f216a.m334a(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, this.f216a.a());
        byteBuffer.position(iPosition + this.f216a.a());
        byteBuffer.put(this.f219b);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short m218a() {
        return this.f218a;
    }

    public void a(int i) {
        this.f216a.a(i);
    }

    public void a(long j, String str, String str2) {
        if (j != 0) {
            this.f216a.a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f216a.a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f216a.b(str2);
    }

    public void a(String str) {
        this.f216a.e(str);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f216a.c(str);
        this.f216a.m141a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f216a.d(str2);
    }

    public void a(short s) {
        this.f218a = s;
    }

    public void a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            this.f216a.c(0);
            this.f219b = bArr;
        } else {
            this.f216a.c(1);
            this.f219b = com.xiaomi.push.service.bh.a(com.xiaomi.push.service.bh.a(str, e()), bArr);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m219a() {
        return this.f216a.j();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m220a() {
        return bu.a(this, this.f219b);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m221a(String str) {
        if (this.f216a.e() == 1) {
            return bu.a(this, com.xiaomi.push.service.bh.a(com.xiaomi.push.service.bh.a(str, e()), this.f219b));
        }
        if (this.f216a.e() == 0) {
            return bu.a(this, this.f219b);
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("unknow cipher = " + this.f216a.e());
        return bu.a(this, this.f219b);
    }

    public int b() {
        return this.f216a.f();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m222b() {
        return this.f216a.m148d();
    }

    public void b(String str) {
        this.f217a = str;
    }

    public int c() {
        return this.f216a.b() + 8 + this.f219b.length;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m223c() {
        return this.f216a.m152f();
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iIndexOf = str.indexOf("@");
        try {
            long j = Long.parseLong(str.substring(0, iIndexOf));
            int iIndexOf2 = str.indexOf("/", iIndexOf);
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            String strSubstring2 = str.substring(iIndexOf2 + 1);
            this.f216a.a(j);
            this.f216a.a(strSubstring);
            this.f216a.b(strSubstring2);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Blob parse user err " + e2.getMessage());
        }
    }

    public String e() {
        String strM150e = this.f216a.m150e();
        if ("ID_NOT_AVAILABLE".equals(strM150e)) {
            return null;
        }
        if (this.f216a.g()) {
            return strM150e;
        }
        String strD = d();
        this.f216a.e(strD);
        return strD;
    }

    public String f() {
        return this.f217a;
    }

    public String g() {
        if (!this.f216a.m145b()) {
            return null;
        }
        return Long.toString(this.f216a.m140a()) + "@" + this.f216a.m142a() + "/" + this.f216a.m144b();
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + e() + "; cmd=" + m216a() + "; type=" + ((int) m218a()) + "; from=" + g() + " ]";
    }
}
