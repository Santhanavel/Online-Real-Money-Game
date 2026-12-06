package org.webrtc;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes4.dex */
class GlGenericDrawer implements RendererCommon.b {
    private static final FloatBuffer i = GlUtil.b(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    private static final FloatBuffer j = GlUtil.b(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6806b;
    private final a c;
    private ShaderType d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t0 f6807e;
    private int f;
    private int g;
    private int h;

    public enum ShaderType {
        OES,
        RGB,
        YUV
    }

    public interface a {
        void a(t0 t0Var, float[] fArr, int i, int i2, int i3, int i4);

        void b(t0 t0Var);
    }

    public GlGenericDrawer(String str, a aVar) {
        this("varying vec2 tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\nuniform mat4 tex_mat;\nvoid main() {\n  gl_Position = in_pos;\n  tc = (tex_mat * in_tc).xy;\n}\n", str, aVar);
    }

    static String d(String str, ShaderType shaderType) {
        StringBuilder sb = new StringBuilder();
        if (shaderType == ShaderType.OES) {
            sb.append("#extension GL_OES_EGL_image_external : require\n");
        }
        sb.append("precision mediump float;\n");
        sb.append("varying vec2 tc;\n");
        if (shaderType == ShaderType.YUV) {
            sb.append("uniform sampler2D y_tex;\n");
            sb.append("uniform sampler2D u_tex;\n");
            sb.append("uniform sampler2D v_tex;\n");
            sb.append("vec4 sample(vec2 p) {\n");
            sb.append("  float y = texture2D(y_tex, p).r * 1.16438;\n");
            sb.append("  float u = texture2D(u_tex, p).r;\n");
            sb.append("  float v = texture2D(v_tex, p).r;\n");
            sb.append("  return vec4(y + 1.59603 * v - 0.874202,\n");
            sb.append("    y - 0.391762 * u - 0.812968 * v + 0.531668,\n");
            sb.append("    y + 2.01723 * u - 1.08563, 1);\n");
            sb.append("}\n");
            sb.append(str);
        } else {
            String str2 = shaderType == ShaderType.OES ? "samplerExternalOES" : "sampler2D";
            sb.append("uniform ");
            sb.append(str2);
            sb.append(" tex;\n");
            sb.append(str.replace("sample(", "texture2D(tex, "));
        }
        return sb.toString();
    }

    private void f(ShaderType shaderType, float[] fArr, int i2, int i3, int i4, int i5) {
        t0 t0Var;
        if (shaderType.equals(this.d)) {
            t0Var = this.f6807e;
        } else {
            this.d = null;
            t0 t0Var2 = this.f6807e;
            if (t0Var2 != null) {
                t0Var2.d();
                this.f6807e = null;
            }
            t0 t0VarE = e(shaderType);
            this.d = shaderType;
            this.f6807e = t0VarE;
            t0VarE.e();
            if (shaderType == ShaderType.YUV) {
                GLES20.glUniform1i(t0VarE.c("y_tex"), 0);
                GLES20.glUniform1i(t0VarE.c("u_tex"), 1);
                GLES20.glUniform1i(t0VarE.c("v_tex"), 2);
            } else {
                GLES20.glUniform1i(t0VarE.c("tex"), 0);
            }
            GlUtil.a("Create shader");
            this.c.b(t0VarE);
            this.h = t0VarE.c("tex_mat");
            this.f = t0VarE.b("in_pos");
            this.g = t0VarE.b("in_tc");
            t0Var = t0VarE;
        }
        t0Var.e();
        GLES20.glEnableVertexAttribArray(this.f);
        GLES20.glVertexAttribPointer(this.f, 2, 5126, false, 0, (Buffer) i);
        GLES20.glEnableVertexAttribArray(this.g);
        GLES20.glVertexAttribPointer(this.g, 2, 5126, false, 0, (Buffer) j);
        GLES20.glUniformMatrix4fv(this.h, 1, false, fArr, 0);
        this.c.a(t0Var, fArr, i2, i3, i4, i5);
        GlUtil.a("Prepare shader");
    }

    @Override // org.webrtc.RendererCommon.b
    public void a(int i2, float[] fArr, int i3, int i4, int i5, int i6, int i7, int i8) {
        f(ShaderType.RGB, fArr, i3, i4, i7, i8);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i2);
        GLES20.glViewport(i5, i6, i7, i8);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // org.webrtc.RendererCommon.b
    public void b(int i2, float[] fArr, int i3, int i4, int i5, int i6, int i7, int i8) {
        f(ShaderType.OES, fArr, i3, i4, i7, i8);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i2);
        GLES20.glViewport(i5, i6, i7, i8);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(36197, 0);
    }

    @Override // org.webrtc.RendererCommon.b
    public void c(int[] iArr, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        f(ShaderType.YUV, fArr, i2, i3, i6, i7);
        for (int i8 = 0; i8 < 3; i8++) {
            GLES20.glActiveTexture(33984 + i8);
            GLES20.glBindTexture(3553, iArr[i8]);
        }
        GLES20.glViewport(i4, i5, i6, i7);
        GLES20.glDrawArrays(5, 0, 4);
        for (int i9 = 0; i9 < 3; i9++) {
            GLES20.glActiveTexture(i9 + 33984);
            GLES20.glBindTexture(3553, 0);
        }
    }

    t0 e(ShaderType shaderType) {
        return new t0(this.f6806b, d(this.a, shaderType));
    }

    @Override // org.webrtc.RendererCommon.b
    public void release() {
        t0 t0Var = this.f6807e;
        if (t0Var != null) {
            t0Var.d();
            this.f6807e = null;
            this.d = null;
        }
    }

    public GlGenericDrawer(String str, String str2, a aVar) {
        this.f6806b = str;
        this.a = str2;
        this.c = aVar;
    }
}
