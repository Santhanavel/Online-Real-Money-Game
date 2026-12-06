package org.webrtc;

import android.content.Context;
import org.webrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes4.dex */
public class PeerConnectionFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f6824b;
    private long a;

    public static class Options {
    }

    public static class b {
        private Options a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private org.webrtc.audio.a f6825b;
        private w c;
        private v d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private VideoEncoderFactory f6826e;
        private VideoDecoderFactory f;
        private x g;
        private r0 h;
        private g1 i;
        private h1 j;
        private d1 k;

        public PeerConnectionFactory a() {
            PeerConnectionFactory.d();
            if (this.f6825b == null) {
                this.f6825b = JavaAudioDeviceModule.b(i0.a()).a();
            }
            Context contextA = i0.a();
            Options options = this.a;
            long jA = this.f6825b.a();
            long jA2 = this.c.a();
            long jA3 = this.d.a();
            VideoEncoderFactory videoEncoderFactory = this.f6826e;
            VideoDecoderFactory videoDecoderFactory = this.f;
            x xVar = this.g;
            long jA4 = xVar == null ? 0L : xVar.a();
            r0 r0Var = this.h;
            long jA5 = r0Var == null ? 0L : r0Var.a();
            g1 g1Var = this.i;
            long jA6 = g1Var == null ? 0L : g1Var.a();
            h1 h1Var = this.j;
            long jA7 = h1Var == null ? 0L : h1Var.a();
            d1 d1Var = this.k;
            return PeerConnectionFactory.nativeCreatePeerConnectionFactory(contextA, options, jA, jA2, jA3, videoEncoderFactory, videoDecoderFactory, jA4, jA5, jA6, jA7, d1Var != null ? d1Var.a() : 0L);
        }

        public b b(org.webrtc.audio.a aVar) {
            this.f6825b = aVar;
            return this;
        }

        public b c(Options options) {
            this.a = options;
            return this;
        }

        public b d(VideoDecoderFactory videoDecoderFactory) {
            this.f = videoDecoderFactory;
            return this;
        }

        public b e(VideoEncoderFactory videoEncoderFactory) {
            this.f6826e = videoEncoderFactory;
            return this;
        }

        private b() {
            this.c = new BuiltinAudioEncoderFactoryFactory();
            this.d = new BuiltinAudioDecoderFactoryFactory();
        }
    }

    public static class c {
        final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f6827b;
        final boolean c;
        final c1 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final String f6828e;
        y0 f;
        Logging.Severity g;

        public static class a {
            private final Context a;
            private boolean c;
            private y0 f;
            private Logging.Severity g;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f6829b = "";
            private c1 d = new b1.a();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f6830e = "jingle_peerconnection_so";

            a(Context context) {
                this.a = context;
            }

            public c a() {
                return new c(this.a, this.f6829b, this.c, this.d, this.f6830e, this.f, this.g);
            }

            public a b(String str) {
                this.f6829b = str;
                return this;
            }

            public a c(y0 y0Var, Logging.Severity severity) {
                this.f = y0Var;
                this.g = severity;
                return this;
            }
        }

        public static a a(Context context) {
            return new a(context);
        }

        private c(Context context, String str, boolean z, c1 c1Var, String str2, y0 y0Var, Logging.Severity severity) {
            this.a = context;
            this.f6827b = str;
            this.c = z;
            this.d = c1Var;
            this.f6828e = str2;
            this.f = y0Var;
            this.g = severity;
        }
    }

    public static b c() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d() {
        if (!b1.c() || i0.a() == null) {
            throw new IllegalStateException("PeerConnectionFactory.initialize was not called before creating a PeerConnectionFactory.");
        }
    }

    private void e() {
        if (this.a == 0) {
            throw new IllegalStateException("PeerConnectionFactory has been disposed.");
        }
    }

    private static native long nativeCreateAudioSource(long j, MediaConstraints mediaConstraints);

    private static native long nativeCreateAudioTrack(long j, String str, long j2);

    private static native long nativeCreateLocalMediaStream(long j, String str);

    private static native long nativeCreatePeerConnection(long j, PeerConnection.RTCConfiguration rTCConfiguration, MediaConstraints mediaConstraints, long j2, SSLCertificateVerifier sSLCertificateVerifier);

    /* JADX INFO: Access modifiers changed from: private */
    public static native PeerConnectionFactory nativeCreatePeerConnectionFactory(Context context, Options options, long j, long j2, long j3, VideoEncoderFactory videoEncoderFactory, VideoDecoderFactory videoDecoderFactory, long j4, long j5, long j6, long j7, long j8);

    private static native long nativeCreateVideoSource(long j, boolean z, boolean z2);

    private static native long nativeCreateVideoTrack(long j, String str, long j2);

    private static native void nativeDeleteLoggable();

    private static native String nativeFindFieldTrialsFullName(String str);

    private static native void nativeFreeFactory(long j);

    private static native long nativeGetNativePeerConnectionFactory(long j);

    private static native void nativeInitializeAndroidGlobals();

    private static native void nativeInitializeFieldTrials(String str);

    private static native void nativeInitializeInternalTracer();

    private static native void nativeInjectLoggable(JNILogging jNILogging, int i);

    private static native void nativePrintStackTrace(int i);

    private static native void nativePrintStackTracesOfRegisteredThreads();

    private static native void nativeShutdownInternalTracer();

    private static native boolean nativeStartAecDump(long j, int i, int i2);

    private static native boolean nativeStartInternalTracingCapture(String str);

    private static native void nativeStopAecDump(long j);

    private static native void nativeStopInternalTracingCapture();

    public static void o(c cVar) {
        i0.b(cVar.a);
        b1.b(cVar.d, cVar.f6828e);
        nativeInitializeAndroidGlobals();
        nativeInitializeFieldTrials(cVar.f6827b);
        if (cVar.c && !f6824b) {
            p();
        }
        y0 y0Var = cVar.f;
        if (y0Var != null) {
            Logging.g(y0Var, cVar.g);
            nativeInjectLoggable(new JNILogging(cVar.f), cVar.g.ordinal());
        } else {
            Logging.b("PeerConnectionFactory", "PeerConnectionFactory was initialized without an injected Loggable. Any existing Loggable will be deleted.");
            Logging.c();
            nativeDeleteLoggable();
        }
    }

    private static void p() {
        f6824b = true;
        nativeInitializeInternalTracer();
    }

    public y f(MediaConstraints mediaConstraints) {
        e();
        return new y(nativeCreateAudioSource(this.a, mediaConstraints));
    }

    public AudioTrack g(String str, y yVar) {
        e();
        return new AudioTrack(nativeCreateAudioTrack(this.a, str, yVar.d()));
    }

    public MediaStream h(String str) {
        e();
        return new MediaStream(nativeCreateLocalMediaStream(this.a, str));
    }

    @Deprecated
    public PeerConnection i(PeerConnection.RTCConfiguration rTCConfiguration, MediaConstraints mediaConstraints, PeerConnection.Observer observer) {
        return k(rTCConfiguration, mediaConstraints, observer, null);
    }

    public PeerConnection j(PeerConnection.RTCConfiguration rTCConfiguration, PeerConnection.Observer observer) {
        return i(rTCConfiguration, null, observer);
    }

    PeerConnection k(PeerConnection.RTCConfiguration rTCConfiguration, MediaConstraints mediaConstraints, PeerConnection.Observer observer, SSLCertificateVerifier sSLCertificateVerifier) {
        e();
        long jF = PeerConnection.f(observer);
        if (jF == 0) {
            return null;
        }
        long jNativeCreatePeerConnection = nativeCreatePeerConnection(this.a, rTCConfiguration, mediaConstraints, jF, sSLCertificateVerifier);
        if (jNativeCreatePeerConnection == 0) {
            return null;
        }
        return new PeerConnection(jNativeCreatePeerConnection);
    }

    public b2 l(boolean z) {
        return m(z, true);
    }

    public b2 m(boolean z, boolean z2) {
        e();
        return new b2(nativeCreateVideoSource(this.a, z, z2));
    }

    public VideoTrack n(String str, b2 b2Var) {
        e();
        return new VideoTrack(nativeCreateVideoTrack(this.a, str, b2Var.i()));
    }
}
