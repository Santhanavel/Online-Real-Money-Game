package com.xiaomi.push;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes3.dex */
class bv {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ca f220a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private InputStream f221a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f224a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f225a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ByteBuffer f222a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f5386b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f223a = new Adler32();
    private by a = new by();

    bv(InputStream inputStream, ca caVar) {
        this.f221a = new BufferedInputStream(inputStream);
        this.f220a = caVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00be  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00cf, please report this as an issue */
    private ByteBuffer a() throws IOException {
        ByteBuffer byteBufferAllocate;
        int i;
        byte[] bArr;
        this.f222a.clear();
        a(this.f222a, 8);
        short s = this.f222a.getShort(0);
        short s2 = this.f222a.getShort(2);
        if (s != -15618 || s2 != 5) {
            throw new IOException("Malformed Input");
        }
        int i2 = this.f222a.getInt(4);
        int iPosition = this.f222a.position();
        if (i2 > 32768) {
            throw new IOException("Blob size too large");
        }
        if (i2 + 4 <= this.f222a.remaining()) {
            if (this.f222a.capacity() > 4096 && i2 < 2048) {
                byteBufferAllocate = ByteBuffer.allocate(2048);
                byteBufferAllocate.put(this.f222a.array(), 0, this.f222a.arrayOffset() + this.f222a.position());
            }
            a(this.f222a, i2);
            this.f5386b.clear();
            a(this.f5386b, 4);
            this.f5386b.position(0);
            i = this.f5386b.getInt();
            this.f223a.reset();
            this.f223a.update(this.f222a.array(), 0, this.f222a.position());
            if (i == ((int) this.f223a.getValue())) {
                bArr = this.f225a;
                if (bArr != null) {
                    com.xiaomi.push.service.bh.a(bArr, this.f222a.array(), true, iPosition, i2);
                }
                return this.f222a;
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("CRC = " + ((int) this.f223a.getValue()) + " and " + i);
            throw new IOException("Corrupted Blob bad CRC");
        }
        byteBufferAllocate = ByteBuffer.allocate(i2 + 2048);
        byteBufferAllocate.put(this.f222a.array(), 0, this.f222a.arrayOffset() + this.f222a.position());
        this.f222a = byteBufferAllocate;
        a(this.f222a, i2);
        this.f5386b.clear();
        a(this.f5386b, 4);
        this.f5386b.position(0);
        i = this.f5386b.getInt();
        this.f223a.reset();
        this.f223a.update(this.f222a.array(), 0, this.f222a.position());
        if (i == ((int) this.f223a.getValue())) {
            bArr = this.f225a;
            if (bArr != null) {
                com.xiaomi.push.service.bh.a(bArr, this.f222a.array(), true, iPosition, i2);
            }
            return this.f222a;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("CRC = " + ((int) this.f223a.getValue()) + " and " + i);
        throw new IOException("Corrupted Blob bad CRC");
    }

    private void a(ByteBuffer byteBuffer, int i) throws IOException {
        int iPosition = byteBuffer.position();
        do {
            int i2 = this.f221a.read(byteBuffer.array(), iPosition, i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i -= i2;
            iPosition += i2;
        } while (i > 0);
        byteBuffer.position(iPosition);
    }

    private void c() throws IOException {
        String string;
        StringBuilder sb;
        boolean z = false;
        this.f224a = false;
        bt btVarM224a = m224a();
        if ("CONN".equals(btVarM224a.m216a())) {
            bh.f fVarA = bh.f.a(btVarM224a.m220a());
            if (fVarA.m186a()) {
                this.f220a.a(fVarA.m185a());
                z = true;
            }
            if (fVarA.c()) {
                bh.b bVarM184a = fVarA.m184a();
                bt btVar = new bt();
                btVar.a("SYNC", "CONF");
                btVar.a(bVarM184a.m335a(), (String) null);
                this.f220a.a(btVar);
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("[Slim] CONN: host = " + fVarA.m187b());
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.m28a("[Slim] Invalid CONN");
            throw new IOException("Invalid Connection");
        }
        this.f225a = this.f220a.m250a();
        while (!this.f224a) {
            bt btVarM224a2 = m224a();
            this.f220a.c();
            short sM218a = btVarM224a2.m218a();
            if (sM218a != 1) {
                if (sM218a != 2) {
                    if (sM218a != 3) {
                        string = "[Slim] unknow blob type " + ((int) btVarM224a2.m218a());
                        com.xiaomi.channel.commonutils.logger.b.m28a(string);
                    } else {
                        try {
                            this.f220a.b(this.a.a(btVarM224a2.m220a(), this.f220a));
                        } catch (Exception e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("[Slim] Parse packet from Blob chid=");
                            sb.append(btVarM224a2.a());
                            sb.append("; Id=");
                            sb.append(btVarM224a2.e());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            string = sb.toString();
                            com.xiaomi.channel.commonutils.logger.b.m28a(string);
                        }
                    }
                } else if ("SECMSG".equals(btVarM224a2.m216a()) && ((btVarM224a2.a() == 2 || btVarM224a2.a() == 3) && TextUtils.isEmpty(btVarM224a2.m222b()))) {
                    try {
                        this.f220a.b(this.a.a(btVarM224a2.m221a(com.xiaomi.push.service.az.a().a(Integer.valueOf(btVarM224a2.a()).toString(), btVarM224a2.g()).h), this.f220a));
                    } catch (Exception e3) {
                        e = e3;
                        sb = new StringBuilder();
                        sb.append("[Slim] Parse packet from Blob chid=");
                        sb.append(btVarM224a2.a());
                        sb.append("; Id=");
                        sb.append(btVarM224a2.e());
                        sb.append(" failure:");
                        sb.append(e.getMessage());
                        string = sb.toString();
                        com.xiaomi.channel.commonutils.logger.b.m28a(string);
                    }
                }
            }
            this.f220a.a(btVarM224a2);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    bt m224a() throws IOException {
        int iPosition;
        try {
            ByteBuffer byteBufferA = a();
            iPosition = byteBufferA.position();
            try {
                byteBufferA.flip();
                byteBufferA.position(8);
                bt bzVar = iPosition == 8 ? new bz() : bt.a(byteBufferA.slice());
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] Read {cmd=" + bzVar.m216a() + ";chid=" + bzVar.a() + ";len=" + iPosition + "}");
                return bzVar;
            } catch (IOException e2) {
                e = e2;
                if (iPosition == 0) {
                    iPosition = this.f222a.position();
                }
                StringBuilder sb = new StringBuilder();
                sb.append("[Slim] read Blob [");
                byte[] bArrArray = this.f222a.array();
                if (iPosition > 128) {
                    iPosition = 128;
                }
                sb.append(z.a(bArrArray, 0, iPosition));
                sb.append("] Err:");
                sb.append(e.getMessage());
                com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
                throw e;
            }
        } catch (IOException e3) {
            e = e3;
            iPosition = 0;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m225a() throws IOException {
        try {
            c();
        } catch (IOException e2) {
            if (!this.f224a) {
                throw e2;
            }
        }
    }

    void b() {
        this.f224a = true;
    }
}
