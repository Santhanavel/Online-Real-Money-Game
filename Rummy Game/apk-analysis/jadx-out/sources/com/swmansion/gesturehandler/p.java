package com.swmansion.gesturehandler;

import android.view.MotionEvent;

/* JADX INFO: compiled from: OnTouchEventListener.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface p {
    <T extends GestureHandler<T>> void a(T t2);

    <T extends GestureHandler<T>> void b(T t2, int i, int i2);

    <T extends GestureHandler<T>> void c(T t2, MotionEvent motionEvent);
}
