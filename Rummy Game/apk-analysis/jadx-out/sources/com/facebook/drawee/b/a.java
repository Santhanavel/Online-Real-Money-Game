package com.facebook.drawee.b;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: GestureDetector.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    InterfaceC0163a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f2699b;
    boolean c;
    boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f2700e;
    float f;
    float g;

    /* JADX INFO: renamed from: com.facebook.drawee.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GestureDetector.java */
    public interface InterfaceC0163a {
        boolean d();
    }

    public a(Context context) {
        this.f2699b = ViewConfiguration.get(context).getScaledTouchSlop();
        a();
    }

    public static a c(Context context) {
        return new a(context);
    }

    public void a() {
        this.a = null;
        e();
    }

    public boolean b() {
        return this.c;
    }

    public boolean d(MotionEvent motionEvent) {
        InterfaceC0163a interfaceC0163a;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.c = true;
            this.d = true;
            this.f2700e = motionEvent.getEventTime();
            this.f = motionEvent.getX();
            this.g = motionEvent.getY();
        } else if (action == 1) {
            this.c = false;
            if (Math.abs(motionEvent.getX() - this.f) > this.f2699b || Math.abs(motionEvent.getY() - this.g) > this.f2699b) {
                this.d = false;
            }
            if (this.d && motionEvent.getEventTime() - this.f2700e <= ViewConfiguration.getLongPressTimeout() && (interfaceC0163a = this.a) != null) {
                interfaceC0163a.d();
            }
            this.d = false;
        } else if (action != 2) {
            if (action == 3) {
                this.c = false;
                this.d = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f) > this.f2699b || Math.abs(motionEvent.getY() - this.g) > this.f2699b) {
            this.d = false;
        }
        return true;
    }

    public void e() {
        this.c = false;
        this.d = false;
    }

    public void f(InterfaceC0163a interfaceC0163a) {
        this.a = interfaceC0163a;
    }
}
