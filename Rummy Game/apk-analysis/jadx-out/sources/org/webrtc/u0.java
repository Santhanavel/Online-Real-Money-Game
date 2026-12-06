package org.webrtc;

import android.opengl.GLES20;

/* JADX INFO: compiled from: GlTextureFrameBuffer.java */
/* JADX INFO: loaded from: classes4.dex */
public class u0 {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6889b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6890e;

    public u0(int i) {
        switch (i) {
            case 6407:
            case 6408:
            case 6409:
                this.a = i;
                this.d = 0;
                this.f6890e = 0;
                return;
            default:
                throw new IllegalArgumentException("Invalid pixel format: " + i);
        }
    }

    public int a() {
        return this.f6889b;
    }

    public int b() {
        return this.f6890e;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public void e() {
        GLES20.glDeleteTextures(1, new int[]{this.c}, 0);
        this.c = 0;
        GLES20.glDeleteFramebuffers(1, new int[]{this.f6889b}, 0);
        this.f6889b = 0;
        this.d = 0;
        this.f6890e = 0;
    }

    public void f(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Invalid size: " + i + "x" + i2);
        }
        if (i == this.d && i2 == this.f6890e) {
            return;
        }
        this.d = i;
        this.f6890e = i2;
        if (this.c == 0) {
            this.c = GlUtil.c(3553);
        }
        if (this.f6889b == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.f6889b = iArr[0];
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.c);
        int i3 = this.a;
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i3, 5121, null);
        GLES20.glBindTexture(3553, 0);
        GlUtil.a("GlTextureFrameBuffer setSize");
        GLES20.glBindFramebuffer(36160, this.f6889b);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.c, 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus == 36053) {
            GLES20.glBindFramebuffer(36160, 0);
            return;
        }
        throw new IllegalStateException("Framebuffer not complete, status: " + iGlCheckFramebufferStatus);
    }
}
