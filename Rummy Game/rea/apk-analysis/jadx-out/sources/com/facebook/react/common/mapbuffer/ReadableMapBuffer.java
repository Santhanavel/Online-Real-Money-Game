package com.facebook.react.common.mapbuffer;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class ReadableMapBuffer implements Iterable<b> {
    ByteBuffer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f3016b = 0;

    @p1.b.i.a.a
    private HybridData mHybridData;

    class a implements Iterator<b> {
        short a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        short f3017b;

        a() {
            this.f3017b = (short) (ReadableMapBuffer.this.q() - 1);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b next() {
            ReadableMapBuffer readableMapBuffer = ReadableMapBuffer.this;
            short s = this.a;
            this.a = (short) (s + 1);
            return new b(readableMapBuffer, readableMapBuffer.u(s), null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a <= this.f3017b;
        }
    }

    public class b {
        private final int a;

        /* synthetic */ b(ReadableMapBuffer readableMapBuffer, int i, a aVar) {
            this(i);
        }

        public boolean a(boolean z) {
            return ReadableMapBuffer.this.F(this.a + 2);
        }

        public double b(double d) {
            return ReadableMapBuffer.this.G(this.a + 2);
        }

        public int c(int i) {
            return ReadableMapBuffer.this.I(this.a + 2);
        }

        public short d() {
            return ReadableMapBuffer.this.J(this.a);
        }

        public ReadableMapBuffer e() {
            return ReadableMapBuffer.this.K(this.a + 2);
        }

        public String f() {
            return ReadableMapBuffer.this.L(this.a + 2);
        }

        private b(int i) {
            this.a = i;
        }
    }

    static {
        SoLoader.j("mapbufferjni");
    }

    private ReadableMapBuffer(ByteBuffer byteBuffer) {
        this.a = null;
        this.a = byteBuffer;
        H();
    }

    private int A(short s) {
        C();
        int iO = o(s);
        if (iO != -1) {
            k(s, iO);
            return u(iO) + 2;
        }
        throw new IllegalArgumentException("Unable to find key: " + ((int) s));
    }

    private ByteBuffer C() {
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        this.a = importByteBuffer();
        H();
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F(int i) {
        return I(i) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double G(int i) {
        return this.a.getDouble(i);
    }

    private void H() {
        if (this.a.getShort() != 254) {
            this.a.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.f3016b = this.a.getShort();
        this.a.getInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int I(int i) {
        return this.a.getInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public short J(int i) {
        return this.a.getShort(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ReadableMapBuffer K(int i) {
        int iW = w() + this.a.getInt(i);
        int i2 = this.a.getInt(iW);
        byte[] bArr = new byte[i2];
        this.a.position(iW + 4);
        this.a.get(bArr, 0, i2);
        return new ReadableMapBuffer(ByteBuffer.wrap(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String L(int i) {
        int iW = w() + this.a.getInt(i);
        int i2 = this.a.getInt(iW);
        byte[] bArr = new byte[i2];
        this.a.position(iW + 4);
        this.a.get(bArr, 0, i2);
        return new String(bArr);
    }

    private native ByteBuffer importByteBuffer();

    private native ByteBuffer importByteBufferAllocateDirect();

    private void k(short s, int i) {
        short s2 = this.a.getShort(u(i));
        if (s2 == s) {
            return;
        }
        throw new IllegalStateException("Stored key doesn't match parameter - expected: " + ((int) s) + " - found: " + ((int) s2));
    }

    private int o(short s) {
        short sQ = (short) (q() - 1);
        short s2 = 0;
        while (s2 <= sQ) {
            short s3 = (short) ((s2 + sQ) >>> 1);
            short sJ = J(u(s3));
            if (sJ < s) {
                s2 = (short) (s3 + 1);
            } else {
                if (sJ <= s) {
                    return s3;
                }
                sQ = (short) (s3 - 1);
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u(int i) {
        return (i * 10) + 8;
    }

    private int w() {
        return u(this.f3016b);
    }

    public boolean B(short s) {
        return o(s) != -1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBufferC = C();
        ByteBuffer byteBufferC2 = ((ReadableMapBuffer) obj).C();
        if (byteBufferC == byteBufferC2) {
            return true;
        }
        byteBufferC.rewind();
        byteBufferC2.rewind();
        return byteBufferC.equals(byteBufferC2);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        HybridData hybridData = this.mHybridData;
        if (hybridData != null) {
            hybridData.resetNative();
        }
    }

    public int hashCode() {
        ByteBuffer byteBufferC = C();
        byteBufferC.rewind();
        return byteBufferC.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<b> iterator() {
        return new a();
    }

    public boolean n(short s) {
        return F(A(s));
    }

    public short q() {
        C();
        return this.f3016b;
    }

    public double r(short s) {
        return G(A(s));
    }

    public int t(short s) {
        return I(A(s));
    }

    public ReadableMapBuffer v(short s) {
        return K(A(s));
    }

    public String x(short s) {
        return L(A(s));
    }
}
