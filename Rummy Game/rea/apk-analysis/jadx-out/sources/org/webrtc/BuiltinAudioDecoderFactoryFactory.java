package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
public class BuiltinAudioDecoderFactoryFactory implements v {
    private static native long nativeCreateBuiltinAudioDecoderFactory();

    @Override // org.webrtc.v
    public long a() {
        return nativeCreateBuiltinAudioDecoderFactory();
    }
}
