package org.webrtc.audio;

import android.content.Context;
import android.media.AudioManager;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.webrtc.Logging;

/* JADX INFO: loaded from: classes4.dex */
class WebRtcAudioRecord {
    private static final AtomicInteger a = new AtomicInteger(0);

    class a implements ThreadFactory {
        final /* synthetic */ AtomicInteger a;

        a(AtomicInteger atomicInteger) {
            this.a = atomicInteger;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName(String.format("WebRtcAudioRecordScheduler-%s-%s", Integer.valueOf(WebRtcAudioRecord.a.getAndIncrement()), Integer.valueOf(this.a.getAndIncrement())));
            return threadNewThread;
        }
    }

    public WebRtcAudioRecord(Context context, ScheduledExecutorService scheduledExecutorService, AudioManager audioManager, int i, int i2, JavaAudioDeviceModule.b bVar, JavaAudioDeviceModule.c cVar, JavaAudioDeviceModule.g gVar, boolean z, boolean z2) {
        new b();
        new AtomicReference();
        if (z && !b.b()) {
            throw new IllegalArgumentException("HW AEC not supported");
        }
        if (z2 && !b.d()) {
            throw new IllegalArgumentException("HW NS not supported");
        }
        Logging.b("WebRtcAudioRecordExternal", "ctor" + d.a());
    }

    static ScheduledExecutorService b() {
        return Executors.newScheduledThreadPool(0, new a(new AtomicInteger(0)));
    }

    private native void nativeCacheDirectBufferAddress(long j, ByteBuffer byteBuffer);

    private native void nativeDataIsRecorded(long j, int i);
}
