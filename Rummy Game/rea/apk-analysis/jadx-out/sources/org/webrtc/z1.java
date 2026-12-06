package org.webrtc;

import android.graphics.Matrix;
import android.graphics.Point;
import android.opengl.GLES20;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: VideoFrameDrawer.java */
/* JADX INFO: loaded from: classes4.dex */
public class z1 {
    static final float[] g = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    private final float[] a = new float[6];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6902b;
    private int c;
    private final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoFrame f6903e;
    private final Matrix f;

    /* JADX INFO: compiled from: VideoFrameDrawer.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VideoFrame.TextureBuffer.Type.values().length];
            a = iArr;
            try {
                iArr[VideoFrame.TextureBuffer.Type.OES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VideoFrame.TextureBuffer.Type.RGB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: VideoFrameDrawer.java */
    private static class b {
        private ByteBuffer a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int[] f6904b;

        private b() {
        }

        public int[] a() {
            return this.f6904b;
        }

        public void b() {
            this.a = null;
            int[] iArr = this.f6904b;
            if (iArr != null) {
                GLES20.glDeleteTextures(3, iArr, 0);
                this.f6904b = null;
            }
        }

        public int[] c(VideoFrame.a aVar) {
            return d(aVar.b(), aVar.a(), new int[]{aVar.k(), aVar.g(), aVar.h()}, new ByteBuffer[]{aVar.j(), aVar.e(), aVar.m()});
        }

        public int[] d(int i, int i2, int[] iArr, ByteBuffer[] byteBufferArr) {
            ByteBuffer byteBuffer;
            ByteBuffer byteBuffer2;
            int i3 = i / 2;
            int[] iArr2 = {i, i3, i3};
            int i4 = i2 / 2;
            int[] iArr3 = {i2, i4, i4};
            int iMax = 0;
            for (int i5 = 0; i5 < 3; i5++) {
                if (iArr[i5] > iArr2[i5]) {
                    iMax = Math.max(iMax, iArr2[i5] * iArr3[i5]);
                }
            }
            if (iMax > 0 && ((byteBuffer2 = this.a) == null || byteBuffer2.capacity() < iMax)) {
                this.a = ByteBuffer.allocateDirect(iMax);
            }
            if (this.f6904b == null) {
                this.f6904b = new int[3];
                for (int i6 = 0; i6 < 3; i6++) {
                    this.f6904b[i6] = GlUtil.c(3553);
                }
            }
            for (int i7 = 0; i7 < 3; i7++) {
                GLES20.glActiveTexture(33984 + i7);
                GLES20.glBindTexture(3553, this.f6904b[i7]);
                if (iArr[i7] == iArr2[i7]) {
                    byteBuffer = byteBufferArr[i7];
                } else {
                    YuvHelper.c(byteBufferArr[i7], iArr[i7], this.a, iArr2[i7], iArr2[i7], iArr3[i7]);
                    byteBuffer = this.a;
                }
                GLES20.glTexImage2D(3553, 0, 6409, iArr2[i7], iArr3[i7], 0, 6409, 5121, byteBuffer);
            }
            return this.f6904b;
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public z1() {
        new Point();
        this.d = new b(null);
        this.f = new Matrix();
    }

    private void a(int i, int i2, Matrix matrix) {
        if (matrix == null) {
            this.f6902b = i;
            this.c = i2;
            return;
        }
        matrix.mapPoints(this.a, g);
        for (int i3 = 0; i3 < 3; i3++) {
            float[] fArr = this.a;
            int i4 = i3 * 2;
            int i5 = i4 + 0;
            fArr[i5] = fArr[i5] * i;
            int i6 = i4 + 1;
            fArr[i6] = fArr[i6] * i2;
        }
        float[] fArr2 = this.a;
        this.f6902b = b(fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
        float[] fArr3 = this.a;
        this.c = b(fArr3[0], fArr3[1], fArr3[4], fArr3[5]);
    }

    private static int b(float f, float f3, float f4, float f5) {
        return (int) Math.round(Math.hypot(f4 - f, f5 - f3));
    }

    public static void d(RendererCommon.b bVar, VideoFrame.TextureBuffer textureBuffer, Matrix matrix, int i, int i2, int i3, int i4, int i5, int i6) {
        Matrix matrix2 = new Matrix(textureBuffer.f());
        matrix2.preConcat(matrix);
        float[] fArrB = RendererCommon.b(matrix2);
        int i7 = a.a[textureBuffer.getType().ordinal()];
        if (i7 == 1) {
            bVar.b(textureBuffer.d(), fArrB, i, i2, i3, i4, i5, i6);
        } else {
            if (i7 != 2) {
                throw new RuntimeException("Unknown texture type.");
            }
            bVar.a(textureBuffer.d(), fArrB, i, i2, i3, i4, i5, i6);
        }
    }

    public void c(VideoFrame videoFrame, RendererCommon.b bVar, Matrix matrix, int i, int i2, int i3, int i4) {
        a(videoFrame.c(), videoFrame.b(), matrix);
        if (this.f6902b <= 0 || this.c <= 0) {
            Logging.i("VideoFrameDrawer", "Illegal frame size: " + this.f6902b + "x" + this.c);
            return;
        }
        boolean z = videoFrame.a() instanceof VideoFrame.TextureBuffer;
        this.f.reset();
        this.f.preTranslate(0.5f, 0.5f);
        if (!z) {
            this.f.preScale(1.0f, -1.0f);
        }
        this.f.preRotate(videoFrame.d());
        this.f.preTranslate(-0.5f, -0.5f);
        if (matrix != null) {
            this.f.preConcat(matrix);
        }
        if (z) {
            this.f6903e = null;
            d(bVar, (VideoFrame.TextureBuffer) videoFrame.a(), this.f, this.f6902b, this.c, i, i2, i3, i4);
            return;
        }
        if (videoFrame != this.f6903e) {
            this.f6903e = videoFrame;
            VideoFrame.a aVarC = videoFrame.a().c();
            this.d.c(aVarC);
            aVarC.release();
        }
        bVar.c(this.d.a(), RendererCommon.b(this.f), this.f6902b, this.c, i, i2, i3, i4);
    }

    public VideoFrame.Buffer e(VideoFrame.Buffer buffer, int i, int i2) {
        buffer.l();
        return buffer;
    }

    public void f() {
        this.d.b();
        this.f6903e = null;
    }
}
