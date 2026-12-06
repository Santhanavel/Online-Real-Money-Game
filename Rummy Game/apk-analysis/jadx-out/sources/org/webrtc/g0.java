package org.webrtc;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: CameraVideoCapturer.java */
/* JADX INFO: loaded from: classes4.dex */
public interface g0 extends x1 {

    /* JADX INFO: compiled from: CameraVideoCapturer.java */
    public interface a {
        void a();

        void b(String str);

        void c();

        void d(String str);

        void e(String str);

        void f();
    }

    /* JADX INFO: compiled from: CameraVideoCapturer.java */
    public static class b {
        private final u1 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f6863b;
        private int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Runnable f6864e = new a();

        /* JADX INFO: compiled from: CameraVideoCapturer.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Logging.b("CameraStatistics", "Camera fps: " + Math.round((b.this.c * 1000.0f) / 2000.0f) + ".");
                if (b.this.c == 0) {
                    b.e(b.this);
                    if (b.this.d * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL >= 4000 && b.this.f6863b != null) {
                        Logging.d("CameraStatistics", "Camera freezed.");
                        if (b.this.a.m()) {
                            b.this.f6863b.d("Camera failure. Client must return video buffers.");
                            return;
                        } else {
                            b.this.f6863b.d("Camera failure.");
                            return;
                        }
                    }
                } else {
                    b.this.d = 0;
                }
                b.this.c = 0;
                b.this.a.k().postDelayed(this, 2000L);
            }
        }

        public b(u1 u1Var, a aVar) {
            if (u1Var == null) {
                throw new IllegalArgumentException("SurfaceTextureHelper is null");
            }
            this.a = u1Var;
            this.f6863b = aVar;
            this.c = 0;
            this.d = 0;
            u1Var.k().postDelayed(this.f6864e, 2000L);
        }

        static /* synthetic */ int e(b bVar) {
            int i = bVar.d + 1;
            bVar.d = i;
            return i;
        }

        private void i() {
            if (Thread.currentThread() != this.a.k().getLooper().getThread()) {
                throw new IllegalStateException("Wrong thread");
            }
        }

        public void h() {
            i();
            this.c++;
        }

        public void j() {
            this.a.k().removeCallbacks(this.f6864e);
        }
    }

    /* JADX INFO: compiled from: CameraVideoCapturer.java */
    public interface c {
        void a(boolean z);

        void b(String str);
    }

    void b(c cVar, String str);
}
