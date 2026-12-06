package com.google.firebase.crashlytics.h.j;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: QueueFile.java */
/* JADX INFO: loaded from: classes2.dex */
class g implements Closeable {
    private static final Logger g = Logger.getLogger(g.class.getName());
    private final RandomAccessFile a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4485b;
    private int c;
    private b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f4486e;
    private final byte[] f = new byte[16];

    /* JADX INFO: compiled from: QueueFile.java */
    class a implements d {
        boolean a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f4487b;

        a(StringBuilder sb) {
            this.f4487b = sb;
        }

        @Override // com.google.firebase.crashlytics.h.j.g.d
        public void a(InputStream inputStream, int i) throws IOException {
            if (this.a) {
                this.a = false;
            } else {
                this.f4487b.append(", ");
            }
            this.f4487b.append(i);
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    static class b {
        static final b c = new b(0, 0);
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f4488b;

        b(int i, int i2) {
            this.a = i;
            this.f4488b = i2;
        }

        public String toString() {
            return b.class.getSimpleName() + "[position = " + this.a + ", length = " + this.f4488b + "]";
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    private final class c extends InputStream {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4489b;

        /* synthetic */ c(g gVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            g.b(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.f4489b;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            g.this.J(this.a, bArr, i, i2);
            this.a = g.this.W(this.a + i2);
            this.f4489b -= i2;
            return i2;
        }

        private c(b bVar) {
            this.a = g.this.W(bVar.a + 4);
            this.f4489b = bVar.f4488b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f4489b == 0) {
                return -1;
            }
            g.this.a.seek(this.a);
            int i = g.this.a.read();
            this.a = g.this.W(this.a + 1);
            this.f4489b--;
            return i;
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public interface d {
        void a(InputStream inputStream, int i) throws IOException;
    }

    public g(File file) throws IOException {
        if (!file.exists()) {
            w(file);
        }
        this.a = z(file);
        E();
    }

    private b D(int i) throws IOException {
        if (i == 0) {
            return b.c;
        }
        this.a.seek(i);
        return new b(i, this.a.readInt());
    }

    private void E() throws IOException {
        this.a.seek(0L);
        this.a.readFully(this.f);
        int iF = F(this.f, 0);
        this.f4485b = iF;
        if (iF <= this.a.length()) {
            this.c = F(this.f, 4);
            int iF2 = F(this.f, 8);
            int iF3 = F(this.f, 12);
            this.d = D(iF2);
            this.f4486e = D(iF3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f4485b + ", Actual length: " + this.a.length());
    }

    private static int F(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    private int G() {
        return this.f4485b - T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iW = W(i);
        int i4 = iW + i3;
        int i5 = this.f4485b;
        if (i4 <= i5) {
            this.a.seek(iW);
            this.a.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iW;
        this.a.seek(iW);
        this.a.readFully(bArr, i2, i6);
        this.a.seek(16L);
        this.a.readFully(bArr, i2 + i6, i3 - i6);
    }

    private void L(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iW = W(i);
        int i4 = iW + i3;
        int i5 = this.f4485b;
        if (i4 <= i5) {
            this.a.seek(iW);
            this.a.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iW;
        this.a.seek(iW);
        this.a.write(bArr, i2, i6);
        this.a.seek(16L);
        this.a.write(bArr, i2 + i6, i3 - i6);
    }

    private void N(int i) throws IOException {
        this.a.setLength(i);
        this.a.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int W(int i) {
        int i2 = this.f4485b;
        return i < i2 ? i : (i + 16) - i2;
    }

    private void Y(int i, int i2, int i3, int i4) throws IOException {
        i0(this.f, i, i2, i3, i4);
        this.a.seek(0L);
        this.a.write(this.f);
    }

    private static void a0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    static /* synthetic */ Object b(Object obj, String str) {
        y(obj, str);
        return obj;
    }

    private static void i0(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            a0(bArr, i, i2);
            i += 4;
        }
    }

    private void p(int i) throws IOException {
        int i2 = i + 4;
        int iG = G();
        if (iG >= i2) {
            return;
        }
        int i3 = this.f4485b;
        do {
            iG += i3;
            i3 <<= 1;
        } while (iG < i2);
        N(i3);
        b bVar = this.f4486e;
        int iW = W(bVar.a + 4 + bVar.f4488b);
        if (iW < this.d.a) {
            FileChannel channel = this.a.getChannel();
            channel.position(this.f4485b);
            long j = iW - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.f4486e.a;
        int i5 = this.d.a;
        if (i4 < i5) {
            int i6 = (this.f4485b + i4) - 16;
            Y(i3, this.c, i5, i6);
            this.f4486e = new b(i6, this.f4486e.f4488b);
        } else {
            Y(i3, this.c, i5, i4);
        }
        this.f4485b = i3;
    }

    private static void w(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileZ = z(file2);
        try {
            randomAccessFileZ.setLength(4096L);
            randomAccessFileZ.seek(0L);
            byte[] bArr = new byte[16];
            i0(bArr, 4096, 0, 0, 0);
            randomAccessFileZ.write(bArr);
            randomAccessFileZ.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileZ.close();
            throw th;
        }
    }

    private static <T> T y(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile z(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    public synchronized void H() throws IOException {
        if (x()) {
            throw new NoSuchElementException();
        }
        if (this.c == 1) {
            m();
        } else {
            int iW = W(this.d.a + 4 + this.d.f4488b);
            J(iW, this.f, 0, 4);
            int iF = F(this.f, 0);
            Y(this.f4485b, this.c - 1, iW, this.f4486e.a);
            this.c--;
            this.d = new b(iW, iF);
        }
    }

    public int T() {
        if (this.c == 0) {
            return 16;
        }
        b bVar = this.f4486e;
        int i = bVar.a;
        int i2 = this.d.a;
        return i >= i2 ? (i - i2) + 4 + bVar.f4488b + 16 : (((i + 4) + bVar.f4488b) + this.f4485b) - i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.a.close();
    }

    public void g(byte[] bArr) throws IOException {
        l(bArr, 0, bArr.length);
    }

    public synchronized void l(byte[] bArr, int i, int i2) throws IOException {
        y(bArr, "buffer");
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        p(i2);
        boolean zX = x();
        b bVar = new b(zX ? 16 : W(this.f4486e.a + 4 + this.f4486e.f4488b), i2);
        a0(this.f, 0, i2);
        L(bVar.a, this.f, 0, 4);
        L(bVar.a + 4, bArr, i, i2);
        Y(this.f4485b, this.c + 1, zX ? bVar.a : this.d.a, bVar.a);
        this.f4486e = bVar;
        this.c++;
        if (zX) {
            this.d = bVar;
        }
    }

    public synchronized void m() throws IOException {
        Y(4096, 0, 0, 0);
        this.c = 0;
        this.d = b.c;
        this.f4486e = b.c;
        if (this.f4485b > 4096) {
            N(4096);
        }
        this.f4485b = 4096;
    }

    public synchronized void s(d dVar) throws IOException {
        int iW = this.d.a;
        for (int i = 0; i < this.c; i++) {
            b bVarD = D(iW);
            dVar.a(new c(this, bVarD, null), bVarD.f4488b);
            iW = W(bVarD.a + 4 + bVarD.f4488b);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(g.class.getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f4485b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", first=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.f4486e);
        sb.append(", element lengths=[");
        try {
            s(new a(sb));
        } catch (IOException e2) {
            g.log(Level.WARNING, "read error", (Throwable) e2);
        }
        sb.append("]]");
        return sb.toString();
    }

    public synchronized boolean x() {
        return this.c == 0;
    }
}
