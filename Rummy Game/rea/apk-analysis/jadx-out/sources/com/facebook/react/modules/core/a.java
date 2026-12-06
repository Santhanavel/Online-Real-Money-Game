package com.facebook.react.modules.core;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: compiled from: ChoreographerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f3053b;
    private Choreographer a = c();

    /* JADX INFO: renamed from: com.facebook.react.modules.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChoreographerCompat.java */
    public static abstract class AbstractC0189a {
        private Choreographer.FrameCallback a;

        /* JADX INFO: renamed from: com.facebook.react.modules.core.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChoreographerCompat.java */
        class ChoreographerFrameCallbackC0190a implements Choreographer.FrameCallback {
            ChoreographerFrameCallbackC0190a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                AbstractC0189a.this.a(j);
            }
        }

        public abstract void a(long j);

        Choreographer.FrameCallback b() {
            if (this.a == null) {
                this.a = new ChoreographerFrameCallbackC0190a();
            }
            return this.a;
        }
    }

    private a() {
    }

    private void a(Choreographer.FrameCallback frameCallback) {
        this.a.postFrameCallback(frameCallback);
    }

    private void b(Choreographer.FrameCallback frameCallback) {
        this.a.removeFrameCallback(frameCallback);
    }

    private Choreographer c() {
        return Choreographer.getInstance();
    }

    public static a d() {
        UiThreadUtil.assertOnUiThread();
        if (f3053b == null) {
            f3053b = new a();
        }
        return f3053b;
    }

    public void e(AbstractC0189a abstractC0189a) {
        a(abstractC0189a.b());
    }

    public void f(AbstractC0189a abstractC0189a) {
        b(abstractC0189a.b());
    }
}
