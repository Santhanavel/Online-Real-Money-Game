package org.webrtc.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Build;
import java.util.concurrent.ScheduledExecutorService;
import org.webrtc.Logging;

/* JADX INFO: loaded from: classes4.dex */
public class JavaAudioDeviceModule implements org.webrtc.audio.a {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f6842b;
    private final WebRtcAudioRecord c;
    private final WebRtcAudioTrack d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6843e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final Object i;
    private long j;

    public enum AudioRecordStartErrorCode {
        AUDIO_RECORD_START_EXCEPTION,
        AUDIO_RECORD_START_STATE_MISMATCH
    }

    public enum AudioTrackStartErrorCode {
        AUDIO_TRACK_START_EXCEPTION,
        AUDIO_TRACK_START_STATE_MISMATCH
    }

    public interface b {
    }

    public interface c {
    }

    public interface d {
    }

    public interface e {
    }

    public static class f {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ScheduledExecutorService f6844b;
        private final AudioManager c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6845e;
        private int f;
        private int g;
        private d h;
        private b i;
        private g j;
        private e k;
        private c l;
        private boolean m;
        private boolean n;
        private boolean o;
        private boolean p;
        private AudioAttributes q;
        private boolean r;

        public JavaAudioDeviceModule a() {
            Logging.b("JavaAudioDeviceModule", "createAudioDeviceModule");
            if (this.n) {
                Logging.b("JavaAudioDeviceModule", "HW NS will be used.");
            } else {
                if (JavaAudioDeviceModule.d()) {
                    Logging.b("JavaAudioDeviceModule", "Overriding default behavior; now using WebRTC NS!");
                }
                Logging.b("JavaAudioDeviceModule", "HW NS will not be used.");
            }
            if (this.m) {
                Logging.b("JavaAudioDeviceModule", "HW AEC will be used.");
            } else {
                if (JavaAudioDeviceModule.c()) {
                    Logging.b("JavaAudioDeviceModule", "Overriding default behavior; now using WebRTC AEC!");
                }
                Logging.b("JavaAudioDeviceModule", "HW AEC will not be used.");
            }
            if (this.r && Build.VERSION.SDK_INT >= 26) {
                Logging.b("JavaAudioDeviceModule", "Low latency mode will be used.");
            }
            ScheduledExecutorService scheduledExecutorServiceB = this.f6844b;
            if (scheduledExecutorServiceB == null) {
                scheduledExecutorServiceB = WebRtcAudioRecord.b();
            }
            return new JavaAudioDeviceModule(this.a, this.c, new WebRtcAudioRecord(this.a, scheduledExecutorServiceB, this.c, this.f, this.g, this.i, this.l, this.j, this.m, this.n), new WebRtcAudioTrack(this.a, this.c, this.q, this.h, this.k, this.r), this.d, this.f6845e, this.o, this.p);
        }

        public f b(b bVar) {
            this.i = bVar;
            return this;
        }

        public f c(c cVar) {
            this.l = cVar;
            return this;
        }

        public f d(d dVar) {
            this.h = dVar;
            return this;
        }

        public f e(boolean z) {
            if (z && !JavaAudioDeviceModule.c()) {
                Logging.d("JavaAudioDeviceModule", "HW AEC not supported");
                z = false;
            }
            this.m = z;
            return this;
        }

        private f(Context context) {
            this.f = 7;
            this.g = 2;
            this.m = JavaAudioDeviceModule.c();
            this.n = JavaAudioDeviceModule.d();
            this.a = context;
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            this.c = audioManager;
            this.d = org.webrtc.audio.c.a(audioManager);
            this.f6845e = org.webrtc.audio.c.a(this.c);
            this.r = false;
        }
    }

    public interface g {
    }

    public static f b(Context context) {
        return new f(context);
    }

    public static boolean c() {
        return org.webrtc.audio.b.b();
    }

    public static boolean d() {
        return org.webrtc.audio.b.d();
    }

    private static native long nativeCreateAudioDeviceModule(Context context, AudioManager audioManager, WebRtcAudioRecord webRtcAudioRecord, WebRtcAudioTrack webRtcAudioTrack, int i, int i2, boolean z, boolean z2);

    @Override // org.webrtc.audio.a
    public long a() {
        long j;
        synchronized (this.i) {
            if (this.j == 0) {
                this.j = nativeCreateAudioDeviceModule(this.a, this.f6842b, this.c, this.d, this.f6843e, this.f, this.g, this.h);
            }
            j = this.j;
        }
        return j;
    }

    private JavaAudioDeviceModule(Context context, AudioManager audioManager, WebRtcAudioRecord webRtcAudioRecord, WebRtcAudioTrack webRtcAudioTrack, int i, int i2, boolean z, boolean z2) {
        this.i = new Object();
        this.a = context;
        this.f6842b = audioManager;
        this.c = webRtcAudioRecord;
        this.d = webRtcAudioTrack;
        this.f6843e = i;
        this.f = i2;
        this.g = z;
        this.h = z2;
    }
}
