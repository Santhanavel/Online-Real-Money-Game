package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
interface CameraSession {

    public enum FailureType {
        ERROR,
        DISCONNECTED
    }

    public interface a {
        void a(CameraSession cameraSession);

        void b(FailureType failureType, String str);
    }

    public interface b {
        void a(CameraSession cameraSession);

        void b(CameraSession cameraSession, String str);

        void c(CameraSession cameraSession);

        void d();

        void e(CameraSession cameraSession, VideoFrame videoFrame);
    }

    void stop();
}
