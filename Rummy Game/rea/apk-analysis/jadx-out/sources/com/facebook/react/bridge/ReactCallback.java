package com.facebook.react.bridge;

import p1.b.i.a.a;

/* JADX INFO: loaded from: classes2.dex */
@a
interface ReactCallback {
    @a
    void decrementPendingJSCalls();

    @a
    void incrementPendingJSCalls();

    @a
    void onBatchComplete();
}
