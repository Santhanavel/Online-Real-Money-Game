package org.webrtc;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
enum HardwareVideoEncoder$YuvFormat {
    I420 { // from class: org.webrtc.HardwareVideoEncoder$YuvFormat.1
        @Override // org.webrtc.HardwareVideoEncoder$YuvFormat
        void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
            VideoFrame.a aVarC = buffer.c();
            YuvHelper.a(aVarC.j(), aVarC.k(), aVarC.e(), aVarC.g(), aVarC.m(), aVarC.h(), byteBuffer, aVarC.b(), aVarC.a());
            aVarC.release();
        }
    },
    NV12 { // from class: org.webrtc.HardwareVideoEncoder$YuvFormat.2
        @Override // org.webrtc.HardwareVideoEncoder$YuvFormat
        void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer) {
            VideoFrame.a aVarC = buffer.c();
            YuvHelper.b(aVarC.j(), aVarC.k(), aVarC.e(), aVarC.g(), aVarC.m(), aVarC.h(), byteBuffer, aVarC.b(), aVarC.a());
            aVarC.release();
        }
    };

    abstract void fillBuffer(ByteBuffer byteBuffer, VideoFrame.Buffer buffer);

    /* synthetic */ HardwareVideoEncoder$YuvFormat(w0 w0Var) {
        this();
    }

    static HardwareVideoEncoder$YuvFormat valueOf(int i) {
        if (i == 19) {
            return I420;
        }
        if (i == 21 || i == 2141391872 || i == 2141391876) {
            return NV12;
        }
        throw new IllegalArgumentException("Unsupported colorFormat: " + i);
    }
}
