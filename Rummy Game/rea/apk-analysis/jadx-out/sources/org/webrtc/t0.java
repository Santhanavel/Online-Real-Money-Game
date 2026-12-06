package org.webrtc;

import android.opengl.GLES20;

/* JADX INFO: compiled from: GlShader.java */
/* JADX INFO: loaded from: classes4.dex */
public class t0 {
    private int a;

    public t0(String str, String str2) {
        int iA = a(35633, str);
        int iA2 = a(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.a = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw new RuntimeException("glCreateProgram() failed. GLES20 error: " + GLES20.glGetError());
        }
        GLES20.glAttachShader(iGlCreateProgram, iA);
        GLES20.glAttachShader(this.a, iA2);
        GLES20.glLinkProgram(this.a);
        int[] iArr = {0};
        GLES20.glGetProgramiv(this.a, 35714, iArr, 0);
        if (iArr[0] == 1) {
            GLES20.glDeleteShader(iA);
            GLES20.glDeleteShader(iA2);
            GlUtil.a("Creating GlShader");
        } else {
            Logging.d("GlShader", "Could not link program: " + GLES20.glGetProgramInfoLog(this.a));
            throw new RuntimeException(GLES20.glGetProgramInfoLog(this.a));
        }
    }

    private static int a(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader == 0) {
            throw new RuntimeException("glCreateShader() failed. GLES20 error: " + GLES20.glGetError());
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 1) {
            GlUtil.a("compileShader");
            return iGlCreateShader;
        }
        Logging.d("GlShader", "Compile error " + GLES20.glGetShaderInfoLog(iGlCreateShader) + " in shader:\n" + str);
        throw new RuntimeException(GLES20.glGetShaderInfoLog(iGlCreateShader));
    }

    public int b(String str) {
        int i = this.a;
        if (i == -1) {
            throw new RuntimeException("The program has been released");
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, str);
        if (iGlGetAttribLocation >= 0) {
            return iGlGetAttribLocation;
        }
        throw new RuntimeException("Could not locate '" + str + "' in program");
    }

    public int c(String str) {
        int i = this.a;
        if (i == -1) {
            throw new RuntimeException("The program has been released");
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        if (iGlGetUniformLocation >= 0) {
            return iGlGetUniformLocation;
        }
        throw new RuntimeException("Could not locate uniform '" + str + "' in program");
    }

    public void d() {
        Logging.b("GlShader", "Deleting shader.");
        int i = this.a;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.a = -1;
        }
    }

    public void e() {
        if (this.a == -1) {
            throw new RuntimeException("The program has been released");
        }
        synchronized (m0.a) {
            GLES20.glUseProgram(this.a);
        }
        GlUtil.a("glUseProgram");
    }
}
