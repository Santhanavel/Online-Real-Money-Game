package org.webrtc;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class NV21Buffer implements VideoFrame.Buffer {
    private final byte[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6816b;
    private final int c;
    private final o1 d;

    public NV21Buffer(byte[] bArr, int i, int i2, Runnable runnable) {
        this.a = bArr;
        this.f6816b = i;
        this.c = i2;
        this.d = new o1(runnable);
    }

    private static native void nativeCropAndScale(int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr, int i7, int i8, ByteBuffer byteBuffer, int i9, ByteBuffer byteBuffer2, int i10, ByteBuffer byteBuffer3, int i11);

    @Override // org.webrtc.VideoFrame.Buffer
    public int a() {
        return this.c;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int b() {
        return this.f6816b;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.a c() {
        int i = this.f6816b;
        int i2 = this.c;
        return (VideoFrame.a) i(0, 0, i, i2, i, i2);
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.Buffer i(int i, int i2, int i3, int i4, int i5, int i6) {
        JavaI420Buffer javaI420BufferN = JavaI420Buffer.n(i5, i6);
        nativeCropAndScale(i, i2, i3, i4, i5, i6, this.a, this.f6816b, this.c, javaI420BufferN.j(), javaI420BufferN.k(), javaI420BufferN.e(), javaI420BufferN.g(), javaI420BufferN.m(), javaI420BufferN.h());
        return javaI420BufferN;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public void l() {
        this.d.b();
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public void release() {
        this.d.a();
    }
}
