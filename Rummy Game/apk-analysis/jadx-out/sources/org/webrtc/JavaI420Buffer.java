package org.webrtc;

import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class JavaI420Buffer implements VideoFrame.a {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6810b;
    private final ByteBuffer c;
    private final ByteBuffer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ByteBuffer f6811e;
    private final int f;
    private final int g;
    private final int h;
    private final o1 i;

    private JavaI420Buffer(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        this.a = i;
        this.f6810b = i2;
        this.c = byteBuffer;
        this.d = byteBuffer2;
        this.f6811e = byteBuffer3;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = new o1(runnable);
    }

    public static JavaI420Buffer n(int i, int i2) {
        int i3 = (i2 + 1) / 2;
        int i4 = (i + 1) / 2;
        int i5 = i * i2;
        int i6 = i5 + 0;
        int i7 = i4 * i3;
        int i8 = i6 + i7;
        final ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i5 + (i4 * 2 * i3));
        byteBufferNativeAllocateByteBuffer.position(0);
        byteBufferNativeAllocateByteBuffer.limit(i6);
        ByteBuffer byteBufferSlice = byteBufferNativeAllocateByteBuffer.slice();
        byteBufferNativeAllocateByteBuffer.position(i6);
        byteBufferNativeAllocateByteBuffer.limit(i8);
        ByteBuffer byteBufferSlice2 = byteBufferNativeAllocateByteBuffer.slice();
        byteBufferNativeAllocateByteBuffer.position(i8);
        byteBufferNativeAllocateByteBuffer.limit(i8 + i7);
        return new JavaI420Buffer(i, i2, byteBufferSlice, i, byteBufferSlice2, i4, byteBufferNativeAllocateByteBuffer.slice(), i4, new Runnable() { // from class: org.webrtc.k
            @Override // java.lang.Runnable
            public final void run() {
                JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
            }
        });
    }

    private static native void nativeCropAndScaleI420(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, ByteBuffer byteBuffer4, int i8, ByteBuffer byteBuffer5, int i9, ByteBuffer byteBuffer6, int i10, int i11, int i12);

    private static void o(ByteBuffer byteBuffer, int i, int i2, int i3) {
        int i4 = (i3 * (i2 - 1)) + i;
        if (byteBuffer.capacity() >= i4) {
            return;
        }
        throw new IllegalArgumentException("Buffer must be at least " + i4 + " bytes, but was " + byteBuffer.capacity());
    }

    public static VideoFrame.Buffer p(final VideoFrame.a aVar, int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 != i5 || i4 != i6) {
            JavaI420Buffer javaI420BufferN = n(i5, i6);
            nativeCropAndScaleI420(aVar.j(), aVar.k(), aVar.e(), aVar.g(), aVar.m(), aVar.h(), i, i2, i3, i4, javaI420BufferN.j(), javaI420BufferN.k(), javaI420BufferN.e(), javaI420BufferN.g(), javaI420BufferN.m(), javaI420BufferN.h(), i5, i6);
            return javaI420BufferN;
        }
        ByteBuffer byteBufferJ = aVar.j();
        ByteBuffer byteBufferE = aVar.e();
        ByteBuffer byteBufferM = aVar.m();
        byteBufferJ.position(i + (aVar.k() * i2));
        int i7 = i / 2;
        int i8 = i2 / 2;
        byteBufferE.position((aVar.g() * i8) + i7);
        byteBufferM.position(i7 + (i8 * aVar.h()));
        aVar.l();
        ByteBuffer byteBufferSlice = byteBufferJ.slice();
        int iK = aVar.k();
        ByteBuffer byteBufferSlice2 = byteBufferE.slice();
        int iG = aVar.g();
        ByteBuffer byteBufferSlice3 = byteBufferM.slice();
        int iH = aVar.h();
        Objects.requireNonNull(aVar);
        return r(i5, i6, byteBufferSlice, iK, byteBufferSlice2, iG, byteBufferSlice3, iH, new Runnable() { // from class: org.webrtc.u
            @Override // java.lang.Runnable
            public final void run() {
                aVar.release();
            }
        });
    }

    public static JavaI420Buffer r(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        if (byteBuffer == null || byteBuffer2 == null || byteBuffer3 == null) {
            throw new IllegalArgumentException("Data buffers cannot be null.");
        }
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
        }
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
        ByteBuffer byteBufferSlice3 = byteBuffer3.slice();
        int i6 = (i + 1) / 2;
        int i7 = (i2 + 1) / 2;
        o(byteBufferSlice, i, i2, i3);
        o(byteBufferSlice2, i6, i7, i4);
        o(byteBufferSlice3, i6, i7, i5);
        return new JavaI420Buffer(i, i2, byteBufferSlice, i3, byteBufferSlice2, i4, byteBufferSlice3, i5, runnable);
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int a() {
        return this.f6810b;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int b() {
        return this.a;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.a c() {
        l();
        return this;
    }

    @Override // org.webrtc.VideoFrame.a
    public ByteBuffer e() {
        return this.d.slice();
    }

    @Override // org.webrtc.VideoFrame.a
    public int g() {
        return this.g;
    }

    @Override // org.webrtc.VideoFrame.a
    public int h() {
        return this.h;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.Buffer i(int i, int i2, int i3, int i4, int i5, int i6) {
        return p(this, i, i2, i3, i4, i5, i6);
    }

    @Override // org.webrtc.VideoFrame.a
    public ByteBuffer j() {
        return this.c.slice();
    }

    @Override // org.webrtc.VideoFrame.a
    public int k() {
        return this.f;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public void l() {
        this.i.b();
    }

    @Override // org.webrtc.VideoFrame.a
    public ByteBuffer m() {
        return this.f6811e.slice();
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public void release() {
        this.i.a();
    }
}
