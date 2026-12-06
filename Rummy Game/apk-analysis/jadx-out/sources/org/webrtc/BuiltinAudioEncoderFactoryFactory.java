package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
public class BuiltinAudioEncoderFactoryFactory implements w {
    private static native long nativeCreateBuiltinAudioEncoderFactory();

    @Override // org.webrtc.w
    public long a() {
        return nativeCreateBuiltinAudioEncoderFactory();
    }
}
