package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.uimanager.c0;

/* JADX INFO: compiled from: NativeGestureUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static void a(View view, MotionEvent motionEvent) {
        c0.a(view).onChildStartedNativeGesture(motionEvent);
    }
}
