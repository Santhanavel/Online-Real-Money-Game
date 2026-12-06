package org.webrtc;

import android.media.MediaCodecInfo;

/* JADX INFO: compiled from: HardwareVideoDecoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class v0 extends a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l1<MediaCodecInfo> f6895b = new a();

    /* JADX INFO: compiled from: HardwareVideoDecoderFactory.java */
    class a implements l1<MediaCodecInfo> {
        a() {
        }

        @Override // org.webrtc.l1
        public /* synthetic */ l1<T> a(l1<? super T> l1Var) {
            return j1.a(this, l1Var);
        }

        @Override // org.webrtc.l1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean test(MediaCodecInfo mediaCodecInfo) {
            return z0.d(mediaCodecInfo);
        }
    }

    public v0(m0.b bVar) {
        this(bVar, null);
    }

    public v0(m0.b bVar, l1<MediaCodecInfo> l1Var) {
        super(bVar, l1Var == null ? f6895b : l1Var.a(f6895b));
    }
}
