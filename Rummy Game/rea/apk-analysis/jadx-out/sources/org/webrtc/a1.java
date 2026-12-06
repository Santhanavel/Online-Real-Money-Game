package org.webrtc;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: MediaCodecVideoDecoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
class a1 implements VideoDecoderFactory {
    private final l1<MediaCodecInfo> a;

    public a1(m0.b bVar, l1<MediaCodecInfo> l1Var) {
        this.a = l1Var;
    }

    private MediaCodecInfo b(VideoCodecMimeType videoCodecMimeType) {
        MediaCodecInfo codecInfoAt;
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            } catch (IllegalArgumentException e2) {
                Logging.e("MediaCodecVideoDecoderFactory", "Cannot retrieve decoder codec info", e2);
                codecInfoAt = null;
            }
            if (codecInfoAt != null && !codecInfoAt.isEncoder() && e(codecInfoAt, videoCodecMimeType)) {
                return codecInfoAt;
            }
        }
        return null;
    }

    private boolean c(MediaCodecInfo mediaCodecInfo) {
        l1<MediaCodecInfo> l1Var = this.a;
        if (l1Var == null) {
            return true;
        }
        return l1Var.test(mediaCodecInfo);
    }

    private boolean d(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        if (Build.VERSION.SDK_INT < 21 || !name.startsWith("OMX.qcom.")) {
            return Build.VERSION.SDK_INT >= 23 && name.startsWith("OMX.Exynos.");
        }
        return true;
    }

    private boolean e(MediaCodecInfo mediaCodecInfo, VideoCodecMimeType videoCodecMimeType) {
        if (z0.a(mediaCodecInfo, videoCodecMimeType) && z0.h(z0.f6901b, mediaCodecInfo.getCapabilitiesForType(videoCodecMimeType.mimeType())) != null) {
            return c(mediaCodecInfo);
        }
        return false;
    }

    @Override // org.webrtc.VideoDecoderFactory
    public y1[] a() {
        ArrayList arrayList = new ArrayList();
        VideoCodecMimeType[] videoCodecMimeTypeArr = {VideoCodecMimeType.VP8, VideoCodecMimeType.VP9, VideoCodecMimeType.H264, VideoCodecMimeType.AV1};
        for (int i = 0; i < 4; i++) {
            VideoCodecMimeType videoCodecMimeType = videoCodecMimeTypeArr[i];
            MediaCodecInfo mediaCodecInfoB = b(videoCodecMimeType);
            if (mediaCodecInfoB != null) {
                String strName = videoCodecMimeType.name();
                if (videoCodecMimeType == VideoCodecMimeType.H264 && d(mediaCodecInfoB)) {
                    arrayList.add(new y1(strName, z0.b(videoCodecMimeType, true)));
                }
                arrayList.add(new y1(strName, z0.b(videoCodecMimeType, false)));
            }
        }
        return (y1[]) arrayList.toArray(new y1[arrayList.size()]);
    }
}
