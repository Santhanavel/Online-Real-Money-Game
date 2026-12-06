package org.webrtc;

import android.media.MediaCodecInfo;

/* JADX INFO: compiled from: PlatformSoftwareVideoDecoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class i1 extends a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l1<MediaCodecInfo> f6867b = new a();

    /* JADX INFO: compiled from: PlatformSoftwareVideoDecoderFactory.java */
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
            return z0.f(mediaCodecInfo);
        }
    }

    public i1(m0.b bVar) {
        super(bVar, f6867b);
    }
}
