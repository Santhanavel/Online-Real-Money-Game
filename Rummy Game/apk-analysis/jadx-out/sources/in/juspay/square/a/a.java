package in.juspay.square.a;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Closeable, Iterable<byte[]> {
    private static final byte[] f = new byte[4096];
    final RandomAccessFile a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final File f5745b;
    final boolean c;
    final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f5746e;
    private final boolean h;
    private int i;
    private b j;
    private b k;
    private boolean m;
    private final byte[] g = new byte[32];
    private int l = 0;

    /* JADX INFO: renamed from: in.juspay.square.a.a$a, reason: collision with other inner class name */
    public static final class C0323a {
        final File a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f5747b = true;
        boolean c = false;

        public C0323a(File file) {
            if (file == null) {
                throw new NullPointerException("file == null");
            }
            this.a = file;
        }

        public a a() throws IOException {
            RandomAccessFile randomAccessFileB = a.b(this.a, this.c);
            try {
                return new a(this.a, randomAccessFileB, this.f5747b, this.c);
            } catch (Throwable th) {
                randomAccessFileB.close();
                throw th;
            }
        }
    }

    static class b {
        static final b a = new b(0, 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f5748b;
        final int c;

        b(long j, int i) {
            this.f5748b = j;
            this.c = i;
        }

        public String toString() {
            return b.class.getSimpleName() + "[position=" + this.f5748b + ", length=" + this.c + "]";
        }
    }

    private final class c implements Iterator<byte[]> {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5749b;
        private long d;

        private c() {
            this.a = 0;
            this.f5749b = a.this.l;
            this.d = a.this.j.f5748b;
        }

        private void b() {
            if (a.this.l != this.f5749b) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public byte[] next() {
            if (a.this.m) {
                throw new IllegalStateException("closed");
            }
            b();
            if (a.this.a()) {
                throw new NoSuchElementException();
            }
            if (this.a >= a.this.i) {
                throw new NoSuchElementException();
            }
            try {
                b bVarA = a.this.a(this.d);
                byte[] bArr = new byte[bVarA.c];
                long jB = a.this.b(bVarA.f5748b + 4);
                this.d = jB;
                a.this.b(jB, bArr, 0, bVarA.c);
                this.d = a.this.b(bVarA.f5748b + 4 + ((long) bVarA.c));
                this.a++;
                return bArr;
            } catch (IOException e2) {
                throw new RuntimeException("Failed to read line from queue file : " + e2.getMessage());
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (a.this.m) {
                throw new IllegalStateException("closed");
            }
            b();
            return this.a != a.this.i;
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            if (a.this.a()) {
                throw new NoSuchElementException();
            }
            if (this.a != 1) {
                throw new UnsupportedOperationException("Removal is only permitted from the head.");
            }
            try {
                a.this.b();
                this.f5749b = a.this.l;
                this.a--;
            } catch (IOException e2) {
                throw new RuntimeException("Failed to read line from queue file : " + e2.getMessage());
            }
        }
    }

    a(File file, RandomAccessFile randomAccessFile, boolean z, boolean z2) throws IOException {
        long jA;
        long jA2;
        this.f5745b = file;
        this.a = randomAccessFile;
        this.h = z;
        randomAccessFile.seek(0L);
        randomAccessFile.readFully(this.g);
        boolean z3 = (z2 || (this.g[0] & 128) == 0) ? false : true;
        this.c = z3;
        if (z3) {
            this.d = 32;
            int iA = a(this.g, 0) & Integer.MAX_VALUE;
            if (iA != 1) {
                throw new IOException("Unable to read version " + iA + " format. Supported versions are 1 and legacy.");
            }
            this.f5746e = b(this.g, 4);
            this.i = a(this.g, 12);
            jA = b(this.g, 16);
            jA2 = b(this.g, 24);
        } else {
            this.d = 16;
            this.f5746e = a(this.g, 0);
            this.i = a(this.g, 4);
            jA = a(this.g, 8);
            jA2 = a(this.g, 12);
        }
        if (this.f5746e > randomAccessFile.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f5746e + ", Actual length: " + randomAccessFile.length());
        }
        if (this.f5746e > this.d) {
            this.j = a(jA);
            this.k = a(jA2);
        } else {
            throw new IOException("File is corrupt; length stored in header (" + this.f5746e + ") is invalid.");
        }
    }

    private static int a(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b a(long j) throws IOException {
        if (j == 0) {
            return b.a;
        }
        b(j, this.g, 0, 4);
        return new b(j, a(this.g, 0));
    }

    private static RandomAccessFile a(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    private void a(long j, int i, long j2, long j3) throws IOException {
        this.a.seek(0L);
        if (!this.c) {
            b(this.g, 0, (int) j);
            b(this.g, 4, i);
            b(this.g, 8, (int) j2);
            b(this.g, 12, (int) j3);
            this.a.write(this.g, 0, 16);
            return;
        }
        b(this.g, 0, -2147483647);
        a(this.g, 4, j);
        b(this.g, 12, i);
        a(this.g, 16, j2);
        a(this.g, 24, j3);
        this.a.write(this.g, 0, 32);
    }

    private void a(long j, long j2) throws IOException {
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, f.length);
            a(j, f, 0, iMin);
            long j3 = iMin;
            j2 -= j3;
            j += j3;
        }
    }

    private void a(long j, byte[] bArr, int i, int i2) throws IOException {
        RandomAccessFile randomAccessFile;
        long jB = b(j);
        long j2 = ((long) i2) + jB;
        long j3 = this.f5746e;
        if (j2 <= j3) {
            this.a.seek(jB);
            randomAccessFile = this.a;
        } else {
            int i3 = (int) (j3 - jB);
            this.a.seek(jB);
            this.a.write(bArr, i, i3);
            this.a.seek(this.d);
            randomAccessFile = this.a;
            i += i3;
            i2 -= i3;
        }
        randomAccessFile.write(bArr, i, i2);
    }

    private static void a(byte[] bArr, int i, long j) {
        bArr[i] = (byte) (j >> 56);
        bArr[i + 1] = (byte) (j >> 48);
        bArr[i + 2] = (byte) (j >> 40);
        bArr[i + 3] = (byte) (j >> 32);
        bArr[i + 4] = (byte) (j >> 24);
        bArr[i + 5] = (byte) (j >> 16);
        bArr[i + 6] = (byte) (j >> 8);
        bArr[i + 7] = (byte) j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long b(long j) {
        long j2 = this.f5746e;
        return j < j2 ? j : (((long) this.d) + j) - j2;
    }

    private static long b(byte[] bArr, int i) {
        return ((((long) bArr[i]) & 255) << 56) + ((((long) bArr[i + 1]) & 255) << 48) + ((((long) bArr[i + 2]) & 255) << 40) + ((((long) bArr[i + 3]) & 255) << 32) + ((((long) bArr[i + 4]) & 255) << 24) + ((((long) bArr[i + 5]) & 255) << 16) + ((((long) bArr[i + 6]) & 255) << 8) + (((long) bArr[i + 7]) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RandomAccessFile b(File file, boolean z) throws IOException {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFileA = a(file2);
            try {
                randomAccessFileA.setLength(4096L);
                randomAccessFileA.seek(0L);
                if (z) {
                    randomAccessFileA.writeInt(4096);
                } else {
                    randomAccessFileA.writeInt(-2147483647);
                    randomAccessFileA.writeLong(4096L);
                }
                randomAccessFileA.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFileA.close();
                throw th;
            }
        }
        return a(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j, byte[] bArr, int i, int i2) throws IOException {
        RandomAccessFile randomAccessFile;
        long jB = b(j);
        long j2 = ((long) i2) + jB;
        long j3 = this.f5746e;
        if (j2 <= j3) {
            this.a.seek(jB);
            randomAccessFile = this.a;
        } else {
            int i3 = (int) (j3 - jB);
            this.a.seek(jB);
            this.a.readFully(bArr, i, i3);
            this.a.seek(this.d);
            randomAccessFile = this.a;
            i += i3;
            i2 -= i3;
        }
        randomAccessFile.readFully(bArr, i, i2);
    }

    private static void b(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private void c(long j) throws IOException {
        long j2;
        long j3;
        long j4 = j + 4;
        long jE = e();
        if (jE >= j4) {
            return;
        }
        long j5 = this.f5746e;
        while (true) {
            jE += j5;
            j2 = j5 << 1;
            if (jE >= j4) {
                break;
            } else {
                j5 = j2;
            }
        }
        d(j2);
        b bVar = this.k;
        long jB = b(bVar.f5748b + 4 + ((long) bVar.c));
        if (jB <= this.j.f5748b) {
            FileChannel channel = this.a.getChannel();
            channel.position(this.f5746e);
            int i = this.d;
            long j6 = jB - ((long) i);
            if (channel.transferTo(i, j6, channel) != j6) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
            j3 = j6;
        } else {
            j3 = 0;
        }
        long j7 = this.k.f5748b;
        long j8 = this.j.f5748b;
        if (j7 < j8) {
            long j9 = (this.f5746e + j7) - ((long) this.d);
            a(j2, this.i, j8, j9);
            this.k = new b(j9, this.k.c);
        } else {
            a(j2, this.i, j8, j7);
        }
        this.f5746e = j2;
        if (this.h) {
            a(this.d, j3);
        }
    }

    private long d() {
        if (this.i == 0) {
            return this.d;
        }
        b bVar = this.k;
        long j = bVar.f5748b;
        long j2 = this.j.f5748b;
        return j >= j2 ? (j - j2) + 4 + ((long) bVar.c) + ((long) this.d) : (((j + 4) + ((long) bVar.c)) + this.f5746e) - j2;
    }

    private void d(long j) throws IOException {
        this.a.setLength(j);
        this.a.getChannel().force(true);
    }

    private long e() {
        return this.f5746e - d();
    }

    public void a(int i) throws IOException {
        if (i < 0) {
            throw new IllegalArgumentException("Cannot remove negative (" + i + ") number of elements.");
        }
        if (i == 0) {
            return;
        }
        if (i == this.i) {
            c();
            return;
        }
        if (a()) {
            throw new NoSuchElementException();
        }
        if (i > this.i) {
            throw new IllegalArgumentException("Cannot remove more elements (" + i + ") than present in queue (" + this.i + ").");
        }
        b bVar = this.j;
        long j = bVar.f5748b;
        int iA = bVar.c;
        long j2 = 0;
        long j3 = j;
        int i2 = 0;
        while (i2 < i) {
            j2 += (long) (iA + 4);
            long jB = b(j3 + 4 + ((long) iA));
            b(jB, this.g, 0, 4);
            iA = a(this.g, 0);
            i2++;
            j3 = jB;
        }
        a(this.f5746e, this.i - i, j3, this.k.f5748b);
        this.i -= i;
        this.l++;
        this.j = new b(j3, iA);
        if (this.h) {
            a(j, j2);
        }
    }

    public void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i, int i2) throws IOException {
        long jB;
        if (bArr == null) {
            throw new NullPointerException("data == null");
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        if (this.m) {
            throw new IllegalStateException("closed");
        }
        c(i2);
        boolean zA = a();
        if (zA) {
            jB = this.d;
        } else {
            b bVar = this.k;
            jB = b(bVar.f5748b + 4 + ((long) bVar.c));
        }
        b bVar2 = new b(jB, i2);
        b(this.g, 0, i2);
        a(bVar2.f5748b, this.g, 0, 4);
        a(bVar2.f5748b + 4, bArr, i, i2);
        a(this.f5746e, this.i + 1, zA ? bVar2.f5748b : this.j.f5748b, bVar2.f5748b);
        this.k = bVar2;
        this.i++;
        this.l++;
        if (zA) {
            this.j = bVar2;
        }
    }

    public boolean a() {
        return this.i == 0;
    }

    public void b() throws IOException {
        a(1);
    }

    public void c() throws IOException {
        if (this.m) {
            throw new IllegalStateException("closed");
        }
        a(4096L, 0, 0L, 0L);
        if (this.h) {
            this.a.seek(this.d);
            this.a.write(f, 0, 4096 - this.d);
        }
        this.i = 0;
        b bVar = b.a;
        this.j = bVar;
        this.k = bVar;
        if (this.f5746e > 4096) {
            d(4096L);
        }
        this.f5746e = 4096L;
        this.l++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.m = true;
        this.a.close();
    }

    @Override // java.lang.Iterable
    public Iterator<byte[]> iterator() {
        return new c();
    }

    public String toString() {
        return "QueueFile{file=" + this.f5745b + ", zero=" + this.h + ", versioned=" + this.c + ", length=" + this.f5746e + ", size=" + this.i + ", first=" + this.j + ", last=" + this.k + '}';
    }
}
