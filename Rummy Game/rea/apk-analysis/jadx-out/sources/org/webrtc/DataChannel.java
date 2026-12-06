package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
public class DataChannel {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6804b;

    public static class Init {
    }

    public interface Observer {
    }

    public enum State {
        CONNECTING,
        OPEN,
        CLOSING,
        CLOSED;

        static State fromNativeIndex(int i) {
            return values()[i];
        }
    }

    private void a() {
        if (this.a == 0) {
            throw new IllegalStateException("DataChannel has been disposed.");
        }
    }

    private native long nativeBufferedAmount();

    private native void nativeClose();

    private native int nativeId();

    private native String nativeLabel();

    private native long nativeRegisterObserver(Observer observer);

    private native boolean nativeSend(byte[] bArr, boolean z);

    private native State nativeState();

    private native void nativeUnregisterObserver(long j);

    public void b() {
        a();
        nativeClose();
    }

    public int c() {
        a();
        return nativeId();
    }

    public String d() {
        a();
        return nativeLabel();
    }

    public void e(Observer observer) {
        a();
        long j = this.f6804b;
        if (j != 0) {
            nativeUnregisterObserver(j);
        }
        this.f6804b = nativeRegisterObserver(observer);
    }

    public State f() {
        a();
        return nativeState();
    }

    public void g() {
        a();
        nativeUnregisterObserver(this.f6804b);
        this.f6804b = 0L;
    }
}
