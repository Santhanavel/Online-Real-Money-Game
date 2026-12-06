package org.webrtc;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: SoftwareVideoDecoderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class r1 implements VideoDecoderFactory {
    static y1[] b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new y1(VideoCodecMimeType.VP8.name(), new HashMap()));
        if (LibvpxVp9Decoder.nativeIsSupported()) {
            arrayList.add(new y1(VideoCodecMimeType.VP9.name(), new HashMap()));
        }
        if (LibaomAv1Decoder.nativeIsSupported()) {
            arrayList.add(new y1(VideoCodecMimeType.AV1.name(), new HashMap()));
        }
        return (y1[]) arrayList.toArray(new y1[arrayList.size()]);
    }

    @Override // org.webrtc.VideoDecoderFactory
    public y1[] a() {
        return b();
    }
}
