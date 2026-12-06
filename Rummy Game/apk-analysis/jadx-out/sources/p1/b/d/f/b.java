package p1.b.d.f;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: TailAppendingInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends FilterInputStream {
    private final byte[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6933b;
    private int c;

    public b(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        if (inputStream == null || bArr == null) {
            throw null;
        }
        this.a = bArr;
    }

    private int a() {
        int i = this.f6933b;
        byte[] bArr = this.a;
        if (i >= bArr.length) {
            return -1;
        }
        this.f6933b = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i);
            this.c = this.f6933b;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        return i != -1 ? i : a();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        ((FilterInputStream) this).in.reset();
        this.f6933b = this.c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i4 < i2) {
            int iA = a();
            if (iA == -1) {
                break;
            }
            bArr[i + i4] = (byte) iA;
            i4++;
        }
        if (i4 > 0) {
            return i4;
        }
        return -1;
    }
}
