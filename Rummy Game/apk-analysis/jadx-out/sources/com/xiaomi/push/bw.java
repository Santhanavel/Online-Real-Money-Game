package com.xiaomi.push;

import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes3.dex */
public class bw {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ca f226a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private OutputStream f227a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5387b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    ByteBuffer f228a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ByteBuffer f231b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f229a = new Adler32();

    bw(OutputStream outputStream, ca caVar) {
        this.f227a = new BufferedOutputStream(outputStream);
        this.f226a = caVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.a = timeZone.getRawOffset() / 3600000;
        this.f5387b = timeZone.useDaylightTime() ? 1 : 0;
    }

    public int a(bt btVar) {
        int iC = btVar.c();
        if (iC > 32768) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Blob size=" + iC + " should be less than 32768 Drop blob chid=" + btVar.a() + " id=" + btVar.e());
            return 0;
        }
        this.f228a.clear();
        int i = iC + 8 + 4;
        if (i > this.f228a.capacity() || this.f228a.capacity() > 4096) {
            this.f228a = ByteBuffer.allocate(i);
        }
        this.f228a.putShort((short) -15618);
        this.f228a.putShort((short) 5);
        this.f228a.putInt(iC);
        int iPosition = this.f228a.position();
        this.f228a = btVar.mo217a(this.f228a);
        if (!"CONN".equals(btVar.m216a())) {
            if (this.f230a == null) {
                this.f230a = this.f226a.m250a();
            }
            com.xiaomi.push.service.bh.a(this.f230a, this.f228a.array(), true, iPosition, iC);
        }
        this.f229a.reset();
        this.f229a.update(this.f228a.array(), 0, this.f228a.position());
        this.f231b.putInt(0, (int) this.f229a.getValue());
        this.f227a.write(this.f228a.array(), 0, this.f228a.position());
        this.f227a.write(this.f231b.array(), 0, 4);
        this.f227a.flush();
        int iPosition2 = this.f228a.position() + 4;
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Wrote {cmd=" + btVar.m216a() + ";chid=" + btVar.a() + ";len=" + iPosition2 + "}");
        return iPosition2;
    }

    public void a() {
        bh.e eVar = new bh.e();
        eVar.a(106);
        eVar.a(Build.MODEL);
        eVar.b(r.m445a());
        eVar.c(com.xiaomi.push.service.bn.m523a());
        eVar.b(48);
        eVar.d(this.f226a.b());
        eVar.e(this.f226a.mo256a());
        eVar.f(Locale.getDefault().toString());
        eVar.c(Build.VERSION.SDK_INT);
        byte[] bArrMo263a = this.f226a.m255a().mo263a();
        if (bArrMo263a != null) {
            eVar.a(bh.b.a(bArrMo263a));
        }
        bt btVar = new bt();
        btVar.a(0);
        btVar.a("CONN", (String) null);
        btVar.a(0L, "xiaomi.com", null);
        btVar.a(eVar.m335a(), (String) null);
        a(btVar);
        com.xiaomi.channel.commonutils.logger.b.m28a("[slim] open conn: andver=" + Build.VERSION.SDK_INT + " sdk=48 tz=" + this.a + Constants.COLON_SEPARATOR + this.f5387b + " Model=" + Build.MODEL + " os=" + Build.VERSION.INCREMENTAL);
    }

    public void b() throws IOException {
        bt btVar = new bt();
        btVar.a("CLOSE", (String) null);
        a(btVar);
        this.f227a.close();
    }
}
