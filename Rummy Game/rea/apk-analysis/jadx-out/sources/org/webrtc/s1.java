package org.webrtc;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: SoftwareVideoEncoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class s1 implements VideoEncoderFactory {
    static y1[] b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new y1(VideoCodecMimeType.VP8.name(), new HashMap()));
        if (LibvpxVp9Encoder.nativeIsSupported()) {
            arrayList.add(new y1(VideoCodecMimeType.VP9.name(), new HashMap()));
        }
        if (LibaomAv1Encoder.nativeIsSupported()) {
            arrayList.add(new y1(VideoCodecMimeType.AV1.name(), new HashMap()));
        }
        return (y1[]) arrayList.toArray(new y1[arrayList.size()]);
    }

    @Override // org.webrtc.VideoEncoderFactory
    public y1[] a() {
        return b();
    }
}
