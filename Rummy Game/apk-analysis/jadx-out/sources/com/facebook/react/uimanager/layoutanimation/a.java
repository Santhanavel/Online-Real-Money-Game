package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.IllegalViewOperationException;
import java.util.Map;

/* JADX INFO: compiled from: AbstractLayoutAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<InterpolatorType, BaseInterpolator> f3155e = com.facebook.react.common.c.g(InterpolatorType.LINEAR, new LinearInterpolator(), InterpolatorType.EASE_IN, new AccelerateInterpolator(), InterpolatorType.EASE_OUT, new DecelerateInterpolator(), InterpolatorType.EASE_IN_EASE_OUT, new AccelerateDecelerateInterpolator());
    private Interpolator a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3156b;
    protected AnimatedPropertyType c;
    protected int d;

    a() {
    }

    private static Interpolator c(InterpolatorType interpolatorType, ReadableMap readableMap) {
        BaseInterpolator kVar = interpolatorType.equals(InterpolatorType.SPRING) ? new k(k.a(readableMap)) : f3155e.get(interpolatorType);
        if (kVar != null) {
            return kVar;
        }
        throw new IllegalArgumentException("Missing interpolator for type : " + interpolatorType);
    }

    public final Animation a(View view, int i, int i2, int i3, int i4) {
        if (!e()) {
            return null;
        }
        Animation animationB = b(view, i, i2, i3, i4);
        if (animationB != null) {
            animationB.setDuration(this.d * 1);
            animationB.setStartOffset(this.f3156b * 1);
            animationB.setInterpolator(this.a);
        }
        return animationB;
    }

    abstract Animation b(View view, int i, int i2, int i3, int i4);

    public void d(ReadableMap readableMap, int i) {
        this.c = readableMap.hasKey("property") ? AnimatedPropertyType.fromString(readableMap.getString("property")) : null;
        if (readableMap.hasKey("duration")) {
            i = readableMap.getInt("duration");
        }
        this.d = i;
        this.f3156b = readableMap.hasKey("delay") ? readableMap.getInt("delay") : 0;
        if (!readableMap.hasKey("type")) {
            throw new IllegalArgumentException("Missing interpolation type.");
        }
        this.a = c(InterpolatorType.fromString(readableMap.getString("type")), readableMap);
        if (e()) {
            return;
        }
        throw new IllegalViewOperationException("Invalid layout animation : " + readableMap);
    }

    abstract boolean e();

    public void f() {
        this.c = null;
        this.d = 0;
        this.f3156b = 0;
        this.a = null;
    }
}
