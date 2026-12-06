package org.webrtc;

/* JADX INFO: compiled from: GlRectDrawer.java */
/* JADX INFO: loaded from: classes4.dex */
public class s0 extends GlGenericDrawer {

    /* JADX INFO: compiled from: GlRectDrawer.java */
    private static class b implements GlGenericDrawer.a {
        private b() {
        }

        @Override // org.webrtc.GlGenericDrawer.a
        public void a(t0 t0Var, float[] fArr, int i, int i2, int i3, int i4) {
        }

        @Override // org.webrtc.GlGenericDrawer.a
        public void b(t0 t0Var) {
        }
    }

    public s0() {
        super("void main() {\n  gl_FragColor = sample(tc);\n}\n", new b());
    }
}
