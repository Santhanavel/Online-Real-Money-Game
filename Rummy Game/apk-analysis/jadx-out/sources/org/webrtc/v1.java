package org.webrtc;

import android.graphics.Matrix;
import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: TextureBufferImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class v1 implements VideoFrame.TextureBuffer {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6896b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final VideoFrame.TextureBuffer.Type f6897e;
    private final int f;
    private final Matrix g;
    private final Handler h;
    private final e2 i;
    private final o1 j;
    private final b k;

    /* JADX INFO: compiled from: TextureBufferImpl.java */
    class a implements b {
        a() {
        }

        @Override // org.webrtc.v1.b
        public void a(v1 v1Var) {
            v1.this.release();
        }

        @Override // org.webrtc.v1.b
        public void b(v1 v1Var) {
            v1.this.k.b(v1.this);
        }

        @Override // org.webrtc.v1.b
        public void c(v1 v1Var) {
            v1.this.k.c(v1.this);
        }
    }

    /* JADX INFO: compiled from: TextureBufferImpl.java */
    interface b {
        void a(v1 v1Var);

        void b(v1 v1Var);

        void c(v1 v1Var);
    }

    v1(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, Handler handler, e2 e2Var, b bVar) {
        this(i, i2, i, i2, type, i3, matrix, handler, e2Var, bVar);
    }

    private v1 p(Matrix matrix, int i, int i2, int i3, int i4) {
        Matrix matrix2 = new Matrix(this.g);
        matrix2.preConcat(matrix);
        l();
        return new v1(i, i2, i3, i4, this.f6897e, this.f, matrix2, this.h, this.i, new a());
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int a() {
        return this.d;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public int b() {
        return this.c;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.a c() {
        return (VideoFrame.a) w1.e(this.h, new Callable() { // from class: org.webrtc.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.r();
            }
        });
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public int d() {
        return this.f;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public Matrix f() {
        return this.g;
    }

    @Override // org.webrtc.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        return this.f6897e;
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public VideoFrame.Buffer i(int i, int i2, int i3, int i4, int i5, int i6) {
        Matrix matrix = new Matrix();
        int i7 = this.d;
        matrix.preTranslate(i / this.c, (i7 - (i2 + i4)) / i7);
        matrix.preScale(i3 / this.c, i4 / this.d);
        return p(matrix, Math.round((this.a * i3) / this.c), Math.round((this.f6896b * i4) / this.d), i5, i6);
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public void l() {
        this.k.b(this);
        this.j.b();
    }

    public v1 o(Matrix matrix, int i, int i2) {
        return p(matrix, i, i2, i, i2);
    }

    public /* synthetic */ void q(b bVar) {
        bVar.a(this);
    }

    public /* synthetic */ VideoFrame.a r() throws Exception {
        return this.i.a(this);
    }

    @Override // org.webrtc.VideoFrame.Buffer
    public void release() {
        this.k.c(this);
        this.j.a();
    }

    private v1(int i, int i2, int i3, int i4, VideoFrame.TextureBuffer.Type type, int i5, Matrix matrix, Handler handler, e2 e2Var, final b bVar) {
        this.a = i;
        this.f6896b = i2;
        this.c = i3;
        this.d = i4;
        this.f6897e = type;
        this.f = i5;
        this.g = matrix;
        this.h = handler;
        this.i = e2Var;
        this.j = new o1(new Runnable() { // from class: org.webrtc.s
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q(bVar);
            }
        });
        this.k = bVar;
    }
}
