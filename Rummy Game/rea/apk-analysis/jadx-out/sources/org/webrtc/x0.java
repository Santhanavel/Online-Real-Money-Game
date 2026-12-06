package org.webrtc;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: HardwareVideoEncoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class x0 implements VideoEncoderFactory {
    private static final List<String> d = Arrays.asList("SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4");
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6899b;
    private final l1<MediaCodecInfo> c;

    /* JADX INFO: compiled from: HardwareVideoEncoderFactory.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VideoCodecMimeType.values().length];
            a = iArr;
            try {
                iArr[VideoCodecMimeType.VP8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VideoCodecMimeType.VP9.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[VideoCodecMimeType.H264.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[VideoCodecMimeType.AV1.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public x0(m0.b bVar, boolean z, boolean z2) {
        this(bVar, z, z2, null);
    }

    private MediaCodecInfo b(VideoCodecMimeType videoCodecMimeType) {
        int i = 0;
        while (true) {
            MediaCodecInfo codecInfoAt = null;
            if (i >= MediaCodecList.getCodecCount()) {
                return null;
            }
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            } catch (IllegalArgumentException e2) {
                Logging.e("HardwareVideoEncoderFactory", "Cannot retrieve encoder codec info", e2);
            }
            if (codecInfoAt != null && codecInfoAt.isEncoder() && i(codecInfoAt, videoCodecMimeType)) {
                return codecInfoAt;
            }
            i++;
        }
    }

    private boolean c(MediaCodecInfo mediaCodecInfo) {
        return this.f6899b && Build.VERSION.SDK_INT > 23 && mediaCodecInfo.getName().startsWith("OMX.Exynos.");
    }

    private boolean d(MediaCodecInfo mediaCodecInfo, VideoCodecMimeType videoCodecMimeType) {
        int i = a.a[videoCodecMimeType.ordinal()];
        if (i == 1) {
            return f(mediaCodecInfo);
        }
        if (i == 2) {
            return g(mediaCodecInfo);
        }
        if (i != 3) {
            return false;
        }
        return e(mediaCodecInfo);
    }

    private boolean e(MediaCodecInfo mediaCodecInfo) {
        if (d.contains(Build.MODEL)) {
            return false;
        }
        String name = mediaCodecInfo.getName();
        return (name.startsWith("OMX.qcom.") && Build.VERSION.SDK_INT >= 19) || (name.startsWith("OMX.Exynos.") && Build.VERSION.SDK_INT >= 21);
    }

    private boolean f(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        return (name.startsWith("OMX.qcom.") && Build.VERSION.SDK_INT >= 19) || (name.startsWith("OMX.Exynos.") && Build.VERSION.SDK_INT >= 23) || (name.startsWith("OMX.Intel.") && Build.VERSION.SDK_INT >= 21 && this.a);
    }

    private boolean g(MediaCodecInfo mediaCodecInfo) {
        String name = mediaCodecInfo.getName();
        return (name.startsWith("OMX.qcom.") || name.startsWith("OMX.Exynos.")) && Build.VERSION.SDK_INT >= 24;
    }

    private boolean h(MediaCodecInfo mediaCodecInfo) {
        l1<MediaCodecInfo> l1Var = this.c;
        if (l1Var == null) {
            return true;
        }
        return l1Var.test(mediaCodecInfo);
    }

    private boolean i(MediaCodecInfo mediaCodecInfo, VideoCodecMimeType videoCodecMimeType) {
        return z0.a(mediaCodecInfo, videoCodecMimeType) && z0.h(z0.c, mediaCodecInfo.getCapabilitiesForType(videoCodecMimeType.mimeType())) != null && d(mediaCodecInfo, videoCodecMimeType) && h(mediaCodecInfo);
    }

    @Override // org.webrtc.VideoEncoderFactory
    public y1[] a() {
        if (Build.VERSION.SDK_INT < 19) {
            return new y1[0];
        }
        ArrayList arrayList = new ArrayList();
        VideoCodecMimeType[] videoCodecMimeTypeArr = {VideoCodecMimeType.VP8, VideoCodecMimeType.VP9, VideoCodecMimeType.H264, VideoCodecMimeType.AV1};
        for (int i = 0; i < 4; i++) {
            VideoCodecMimeType videoCodecMimeType = videoCodecMimeTypeArr[i];
            MediaCodecInfo mediaCodecInfoB = b(videoCodecMimeType);
            if (mediaCodecInfoB != null) {
                String strName = videoCodecMimeType.name();
                if (videoCodecMimeType == VideoCodecMimeType.H264 && c(mediaCodecInfoB)) {
                    arrayList.add(new y1(strName, z0.b(videoCodecMimeType, true)));
                }
                arrayList.add(new y1(strName, z0.b(videoCodecMimeType, false)));
            }
        }
        return (y1[]) arrayList.toArray(new y1[arrayList.size()]);
    }

    public x0(m0.b bVar, boolean z, boolean z2, l1<MediaCodecInfo> l1Var) {
        if (bVar instanceof o0.a) {
        } else {
            Logging.i("HardwareVideoEncoderFactory", "No shared EglBase.Context.  Encoders will not use texture mode.");
        }
        this.a = z;
        this.f6899b = z2;
        this.c = l1Var;
    }
}
