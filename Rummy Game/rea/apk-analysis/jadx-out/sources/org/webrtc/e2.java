package org.webrtc;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: YuvConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e2 {
    private final w1.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f6857b;
    private final b c;
    private final GlGenericDrawer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z1 f6858e;

    /* JADX INFO: compiled from: YuvConverter.java */
    private static class b implements GlGenericDrawer.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final float[] f6859e = {0.256788f, 0.504129f, 0.0979059f, 0.0627451f};
        private static final float[] f = {-0.148223f, -0.290993f, 0.439216f, 0.501961f};
        private static final float[] g = {0.439216f, -0.367788f, -0.0714274f, 0.501961f};
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6860b;
        private float[] c;
        private float d;

        private b() {
        }

        @Override // org.webrtc.GlGenericDrawer.a
        public void a(t0 t0Var, float[] fArr, int i, int i2, int i3, int i4) {
            GLES20.glUniform4fv(this.f6860b, 1, this.c, 0);
            int i5 = this.a;
            float f3 = this.d;
            float f4 = i;
            GLES20.glUniform2f(i5, (fArr[0] * f3) / f4, (f3 * fArr[1]) / f4);
        }

        @Override // org.webrtc.GlGenericDrawer.a
        public void b(t0 t0Var) {
            this.a = t0Var.c("xUnit");
            this.f6860b = t0Var.c("coeffs");
        }

        public void c() {
            this.c = f;
            this.d = 2.0f;
        }

        public void d() {
            this.c = g;
            this.d = 2.0f;
        }

        public void e() {
            this.c = f6859e;
            this.d = 1.0f;
        }
    }

    public e2() {
        this(new z1());
    }

    private VideoFrame.a b(VideoFrame.TextureBuffer textureBuffer) {
        this.f6858e.e(textureBuffer, textureBuffer.b(), textureBuffer.a());
        VideoFrame.TextureBuffer textureBuffer2 = textureBuffer;
        int iB = textureBuffer2.b();
        int iA = textureBuffer2.a();
        int i = ((iB + 7) / 8) * 8;
        int i2 = (iA + 1) / 2;
        int i3 = iA + i2;
        final ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i * i3);
        int i4 = i / 4;
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preScale(1.0f, -1.0f);
        matrix.preTranslate(-0.5f, -0.5f);
        this.f6857b.f(i4, i3);
        GLES20.glBindFramebuffer(36160, this.f6857b.a());
        GlUtil.a("glBindFramebuffer");
        this.c.e();
        z1.d(this.d, textureBuffer2, matrix, iB, iA, 0, 0, i4, iA);
        this.c.c();
        int i5 = i4 / 2;
        z1.d(this.d, textureBuffer2, matrix, iB, iA, 0, iA, i5, i2);
        this.c.d();
        z1.d(this.d, textureBuffer2, matrix, iB, iA, i5, iA, i5, i2);
        GLES20.glReadPixels(0, 0, this.f6857b.d(), this.f6857b.b(), 6408, 5121, byteBufferNativeAllocateByteBuffer);
        GlUtil.a("YuvConverter.convert");
        GLES20.glBindFramebuffer(36160, 0);
        int i6 = (i * iA) + 0;
        int i7 = i / 2;
        int i8 = i6 + i7;
        byteBufferNativeAllocateByteBuffer.position(0);
        byteBufferNativeAllocateByteBuffer.limit(i6);
        ByteBuffer byteBufferSlice = byteBufferNativeAllocateByteBuffer.slice();
        byteBufferNativeAllocateByteBuffer.position(i6);
        int i9 = ((i2 - 1) * i) + i7;
        byteBufferNativeAllocateByteBuffer.limit(i6 + i9);
        ByteBuffer byteBufferSlice2 = byteBufferNativeAllocateByteBuffer.slice();
        byteBufferNativeAllocateByteBuffer.position(i8);
        byteBufferNativeAllocateByteBuffer.limit(i8 + i9);
        ByteBuffer byteBufferSlice3 = byteBufferNativeAllocateByteBuffer.slice();
        textureBuffer2.release();
        return JavaI420Buffer.r(iB, iA, byteBufferSlice, i, byteBufferSlice2, i, byteBufferSlice3, i, new Runnable() { // from class: org.webrtc.t
            @Override // java.lang.Runnable
            public final void run() {
                JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
            }
        });
    }

    public VideoFrame.a a(VideoFrame.TextureBuffer textureBuffer) {
        try {
            return b(textureBuffer);
        } catch (GLException e2) {
            Logging.j("YuvConverter", "Failed to convert TextureBuffer", e2);
            return null;
        }
    }

    public void d() {
        this.a.a();
        this.d.release();
        this.f6857b.e();
        this.f6858e.f();
        this.a.b();
    }

    public e2(z1 z1Var) {
        this.a = new w1.g();
        this.f6857b = new u0(6408);
        this.c = new b();
        this.d = new GlGenericDrawer("uniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 1.5 * xUnit).rgb);\n}\n", this.c);
        this.f6858e = z1Var;
        this.a.b();
    }
}
