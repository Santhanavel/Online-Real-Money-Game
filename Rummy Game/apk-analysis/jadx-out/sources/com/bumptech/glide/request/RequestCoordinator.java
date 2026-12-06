package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z) {
            this.isComplete = z;
        }

        boolean isComplete() {
            return this.isComplete;
        }
    }

    void a(d dVar);

    boolean b();

    RequestCoordinator c();

    boolean f(d dVar);

    boolean h(d dVar);

    void j(d dVar);

    boolean l(d dVar);
}
