package org.webrtc;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.ArrayList;

/* JADX INFO: compiled from: EglBase.java */
/* JADX INFO: loaded from: classes4.dex */
public interface m0 {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6871b = l0.a().a();
    public static final int[] c;

    /* JADX INFO: compiled from: EglBase.java */
    public static class a {
        private int a = 2;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6872b;
        private boolean c;
        private boolean d;

        public int[] a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(12324);
            arrayList.add(8);
            arrayList.add(12323);
            arrayList.add(8);
            arrayList.add(12322);
            arrayList.add(8);
            if (this.f6872b) {
                arrayList.add(12321);
                arrayList.add(8);
            }
            int i = this.a;
            if (i == 2 || i == 3) {
                arrayList.add(12352);
                arrayList.add(Integer.valueOf(this.a == 3 ? 64 : 4));
            }
            if (this.c) {
                arrayList.add(12339);
                arrayList.add(1);
            }
            if (this.d) {
                arrayList.add(12610);
                arrayList.add(1);
            }
            arrayList.add(12344);
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            return iArr;
        }

        public a b(boolean z) {
            this.f6872b = z;
            return this;
        }

        public a c(boolean z) {
            this.d = z;
            return this;
        }

        public a d(boolean z) {
            this.c = z;
            return this;
        }
    }

    /* JADX INFO: compiled from: EglBase.java */
    public interface b {
    }

    static {
        a aVarA = l0.a();
        aVarA.b(true);
        aVarA.a();
        a aVarA2 = l0.a();
        aVarA2.d(true);
        c = aVarA2.a();
        a aVarA3 = l0.a();
        aVarA3.b(true);
        aVarA3.d(true);
        aVarA3.a();
        a aVarA4 = l0.a();
        aVarA4.c(true);
        aVarA4.a();
    }

    int a();

    void b(Surface surface);

    b c();

    void d();

    void e(SurfaceTexture surfaceTexture);

    void f();

    void g();

    int h();

    void i(long j);

    void j();

    boolean k();

    void l();

    void release();
}
