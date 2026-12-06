package com.google.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f4941b = new i(x.f4968b);
    private static final e c;
    private int a = 0;

    /* JADX INFO: compiled from: ByteString.java */
    class a extends b {
        private int a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4942b;

        a() {
            this.f4942b = h.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.f4942b;
        }

        @Override // com.google.protobuf.h.f
        public byte nextByte() {
            int i = this.a;
            if (i >= this.f4942b) {
                throw new NoSuchElementException();
            }
            this.a = i + 1;
            return h.this.j(i);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class b implements f {
        b() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class c implements e {
        private c() {
        }

        @Override // com.google.protobuf.h.e
        public byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class d extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f4943e;
        private final int f;

        d(byte[] bArr, int i, int i2) {
            super(bArr);
            h.d(i, i + i2, bArr.length);
            this.f4943e = i;
            this.f = i2;
        }

        @Override // com.google.protobuf.h.i
        protected int I() {
            return this.f4943e;
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        public byte a(int i) {
            h.b(i, size());
            return this.d[this.f4943e + i];
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        protected void i(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.d, I() + i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        byte j(int i) {
            return this.d[this.f4943e + i];
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        public int size() {
            return this.f;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private interface e {
        byte[] a(byte[] bArr, int i, int i2);
    }

    /* JADX INFO: compiled from: ByteString.java */
    public interface f extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: compiled from: ByteString.java */
    static final class g {
        private final CodedOutputStream a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f4944b;

        /* synthetic */ g(int i, a aVar) {
            this(i);
        }

        public h a() {
            this.a.c();
            return new i(this.f4944b);
        }

        public CodedOutputStream b() {
            return this.a;
        }

        private g(int i) {
            byte[] bArr = new byte[i];
            this.f4944b = bArr;
            this.a = CodedOutputStream.d0(bArr);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    static abstract class AbstractC0287h extends h {
        AbstractC0287h() {
        }

        @Override // com.google.protobuf.h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static class i extends AbstractC0287h {
        protected final byte[] d;

        i(byte[] bArr) {
            if (bArr == null) {
                throw null;
            }
            this.d = bArr;
        }

        @Override // com.google.protobuf.h
        final void G(com.google.protobuf.g gVar) throws IOException {
            gVar.a(this.d, I(), size());
        }

        final boolean H(h hVar, int i, int i2) {
            if (i2 > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > hVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + hVar.size());
            }
            if (!(hVar instanceof i)) {
                return hVar.u(i, i3).equals(u(0, i2));
            }
            i iVar = (i) hVar;
            byte[] bArr = this.d;
            byte[] bArr2 = iVar.d;
            int I = I() + i2;
            int I2 = I();
            int I3 = iVar.I() + i;
            while (I2 < I) {
                if (bArr[I2] != bArr2[I3]) {
                    return false;
                }
                I2++;
                I3++;
            }
            return true;
        }

        protected int I() {
            return 0;
        }

        @Override // com.google.protobuf.h
        public byte a(int i) {
            return this.d[i];
        }

        @Override // com.google.protobuf.h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h) || size() != ((h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iT = t();
            int iT2 = iVar.t();
            if (iT == 0 || iT2 == 0 || iT == iT2) {
                return H(iVar, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.h
        protected void i(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.d, i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.h
        byte j(int i) {
            return this.d[i];
        }

        @Override // com.google.protobuf.h
        public final boolean k() {
            int I = I();
            return n1.n(this.d, I, size() + I);
        }

        @Override // com.google.protobuf.h
        public final com.google.protobuf.i q() {
            return com.google.protobuf.i.h(this.d, I(), size(), true);
        }

        @Override // com.google.protobuf.h
        protected final int r(int i, int i2, int i3) {
            return x.i(i, this.d, I() + i2, i3);
        }

        @Override // com.google.protobuf.h
        public int size() {
            return this.d.length;
        }

        @Override // com.google.protobuf.h
        public final h u(int i, int i2) {
            int iD = h.d(i, i2, size());
            return iD == 0 ? h.f4941b : new d(this.d, I() + i, iD);
        }

        @Override // com.google.protobuf.h
        protected final String x(Charset charset) {
            return new String(this.d, I(), size(), charset);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class j implements e {
        private j() {
        }

        @Override // com.google.protobuf.h.e
        public byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        c = com.google.protobuf.d.c() ? new j(aVar) : new c(aVar);
    }

    h() {
    }

    private String B() {
        if (size() <= 50) {
            return h1.a(this);
        }
        return h1.a(u(0, 47)) + "...";
    }

    static h C(byte[] bArr) {
        return new i(bArr);
    }

    static h F(byte[] bArr, int i2, int i3) {
        return new d(bArr, i2, i3);
    }

    static void b(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i2);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
        }
    }

    static int d(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i2 + " < 0");
        }
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i2 + ", " + i3);
        }
        throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + i4);
    }

    public static h e(byte[] bArr, int i2, int i3) {
        d(i2, i2 + i3, bArr.length);
        return new i(c.a(bArr, i2, i3));
    }

    public static h h(String str) {
        return new i(str.getBytes(x.a));
    }

    static g o(int i2) {
        return new g(i2, null);
    }

    public final String A() {
        return w(x.a);
    }

    abstract void G(com.google.protobuf.g gVar) throws IOException;

    public abstract byte a(int i2);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iR = this.a;
        if (iR == 0) {
            int size = size();
            iR = r(size, 0, size);
            if (iR == 0) {
                iR = 1;
            }
            this.a = iR;
        }
        return iR;
    }

    protected abstract void i(byte[] bArr, int i2, int i3, int i4);

    abstract byte j(int i2);

    public abstract boolean k();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public f iterator() {
        return new a();
    }

    public abstract com.google.protobuf.i q();

    protected abstract int r(int i2, int i3, int i4);

    public abstract int size();

    protected final int t() {
        return this.a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), B());
    }

    public abstract h u(int i2, int i3);

    public final byte[] v() {
        int size = size();
        if (size == 0) {
            return x.f4968b;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public final String w(Charset charset) {
        return size() == 0 ? "" : x(charset);
    }

    protected abstract String x(Charset charset);
}
