package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.reactnativecommunity.webview.RNCWebViewManager;

/* JADX INFO: loaded from: classes.dex */
public final class GestureDetectorCompat {
    private final a a;

    interface a {
        boolean a(MotionEvent motionEvent);
    }

    static class b implements a {
        private static final int v = ViewConfiguration.getTapTimeout();
        private static final int w = ViewConfiguration.getDoubleTapTimeout();
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1257b;
        private int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Handler f1258e;
        final GestureDetector.OnGestureListener f;
        GestureDetector.OnDoubleTapListener g;
        boolean h;
        boolean i;
        private boolean j;
        private boolean k;
        private boolean l;
        MotionEvent m;
        private MotionEvent n;
        private boolean o;
        private float p;
        private float q;
        private float r;
        private float s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f1259t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private VelocityTracker f1260u;

        b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f1258e = new a(handler);
            } else {
                this.f1258e = new a();
            }
            this.f = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                g((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            e(context);
        }

        private void b() {
            this.f1258e.removeMessages(1);
            this.f1258e.removeMessages(2);
            this.f1258e.removeMessages(3);
            this.f1260u.recycle();
            this.f1260u = null;
            this.o = false;
            this.h = false;
            this.k = false;
            this.l = false;
            this.i = false;
            if (this.j) {
                this.j = false;
            }
        }

        private void c() {
            this.f1258e.removeMessages(1);
            this.f1258e.removeMessages(2);
            this.f1258e.removeMessages(3);
            this.o = false;
            this.k = false;
            this.l = false;
            this.i = false;
            if (this.j) {
                this.j = false;
            }
        }

        private void e(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            }
            if (this.f == null) {
                throw new IllegalArgumentException("OnGestureListener must not be null");
            }
            this.f1259t = true;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.c = viewConfiguration.getScaledMinimumFlingVelocity();
            this.d = viewConfiguration.getScaledMaximumFlingVelocity();
            this.a = scaledTouchSlop * scaledTouchSlop;
            this.f1257b = scaledDoubleTapSlop * scaledDoubleTapSlop;
        }

        private boolean f(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (!this.l || motionEvent3.getEventTime() - motionEvent2.getEventTime() > w) {
                return false;
            }
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            return (x * x) + (y * y) < this.f1257b;
        }

        @Override // androidx.core.view.GestureDetectorCompat.a
        public boolean a(MotionEvent motionEvent) {
            boolean zOnDoubleTap;
            MotionEvent motionEvent2;
            boolean zOnFling;
            GestureDetector.OnDoubleTapListener onDoubleTapListener;
            int action = motionEvent.getAction();
            if (this.f1260u == null) {
                this.f1260u = VelocityTracker.obtain();
            }
            this.f1260u.addMovement(motionEvent);
            int i = action & 255;
            boolean z = i == 6;
            int actionIndex = z ? motionEvent.getActionIndex() : -1;
            int pointerCount = motionEvent.getPointerCount();
            float x = 0.0f;
            float y = 0.0f;
            for (int i2 = 0; i2 < pointerCount; i2++) {
                if (actionIndex != i2) {
                    x += motionEvent.getX(i2);
                    y += motionEvent.getY(i2);
                }
            }
            float f = z ? pointerCount - 1 : pointerCount;
            float f3 = x / f;
            float f4 = y / f;
            if (i == 0) {
                if (this.g == null) {
                    zOnDoubleTap = false;
                } else {
                    boolean zHasMessages = this.f1258e.hasMessages(3);
                    if (zHasMessages) {
                        this.f1258e.removeMessages(3);
                    }
                    MotionEvent motionEvent3 = this.m;
                    if (motionEvent3 == null || (motionEvent2 = this.n) == null || !zHasMessages || !f(motionEvent3, motionEvent2, motionEvent)) {
                        this.f1258e.sendEmptyMessageDelayed(3, w);
                        zOnDoubleTap = false;
                    } else {
                        this.o = true;
                        zOnDoubleTap = this.g.onDoubleTap(this.m) | false | this.g.onDoubleTapEvent(motionEvent);
                    }
                }
                this.p = f3;
                this.r = f3;
                this.q = f4;
                this.s = f4;
                MotionEvent motionEvent4 = this.m;
                if (motionEvent4 != null) {
                    motionEvent4.recycle();
                }
                this.m = MotionEvent.obtain(motionEvent);
                this.k = true;
                this.l = true;
                this.h = true;
                this.j = false;
                this.i = false;
                if (this.f1259t) {
                    this.f1258e.removeMessages(2);
                    this.f1258e.sendEmptyMessageAtTime(2, this.m.getDownTime() + ((long) v) + ((long) ViewConfiguration.getLongPressTimeout()));
                }
                this.f1258e.sendEmptyMessageAtTime(1, this.m.getDownTime() + ((long) v));
                return zOnDoubleTap | this.f.onDown(motionEvent);
            }
            if (i == 1) {
                this.h = false;
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                if (this.o) {
                    zOnFling = this.g.onDoubleTapEvent(motionEvent) | false;
                } else {
                    if (this.j) {
                        this.f1258e.removeMessages(3);
                        this.j = false;
                    } else if (this.k) {
                        boolean zOnSingleTapUp = this.f.onSingleTapUp(motionEvent);
                        if (this.i && (onDoubleTapListener = this.g) != null) {
                            onDoubleTapListener.onSingleTapConfirmed(motionEvent);
                        }
                        zOnFling = zOnSingleTapUp;
                    } else {
                        VelocityTracker velocityTracker = this.f1260u;
                        int pointerId = motionEvent.getPointerId(0);
                        velocityTracker.computeCurrentVelocity(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA, this.d);
                        float yVelocity = velocityTracker.getYVelocity(pointerId);
                        float xVelocity = velocityTracker.getXVelocity(pointerId);
                        if (Math.abs(yVelocity) > this.c || Math.abs(xVelocity) > this.c) {
                            zOnFling = this.f.onFling(this.m, motionEvent, xVelocity, yVelocity);
                        }
                    }
                    zOnFling = false;
                }
                MotionEvent motionEvent5 = this.n;
                if (motionEvent5 != null) {
                    motionEvent5.recycle();
                }
                this.n = motionEventObtain;
                VelocityTracker velocityTracker2 = this.f1260u;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f1260u = null;
                }
                this.o = false;
                this.i = false;
                this.f1258e.removeMessages(1);
                this.f1258e.removeMessages(2);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        b();
                        return false;
                    }
                    if (i == 5) {
                        this.p = f3;
                        this.r = f3;
                        this.q = f4;
                        this.s = f4;
                        c();
                        return false;
                    }
                    if (i != 6) {
                        return false;
                    }
                    this.p = f3;
                    this.r = f3;
                    this.q = f4;
                    this.s = f4;
                    this.f1260u.computeCurrentVelocity(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA, this.d);
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId2 = motionEvent.getPointerId(actionIndex2);
                    float xVelocity2 = this.f1260u.getXVelocity(pointerId2);
                    float yVelocity2 = this.f1260u.getYVelocity(pointerId2);
                    for (int i3 = 0; i3 < pointerCount; i3++) {
                        if (i3 != actionIndex2) {
                            int pointerId3 = motionEvent.getPointerId(i3);
                            if ((this.f1260u.getXVelocity(pointerId3) * xVelocity2) + (this.f1260u.getYVelocity(pointerId3) * yVelocity2) < 0.0f) {
                                this.f1260u.clear();
                                return false;
                            }
                        }
                    }
                    return false;
                }
                if (this.j) {
                    return false;
                }
                float f5 = this.p - f3;
                float f6 = this.q - f4;
                if (this.o) {
                    return false | this.g.onDoubleTapEvent(motionEvent);
                }
                if (!this.k) {
                    if (Math.abs(f5) < 1.0f && Math.abs(f6) < 1.0f) {
                        return false;
                    }
                    boolean zOnScroll = this.f.onScroll(this.m, motionEvent, f5, f6);
                    this.p = f3;
                    this.q = f4;
                    return zOnScroll;
                }
                int i4 = (int) (f3 - this.r);
                int i5 = (int) (f4 - this.s);
                int i6 = (i4 * i4) + (i5 * i5);
                if (i6 > this.a) {
                    zOnFling = this.f.onScroll(this.m, motionEvent, f5, f6);
                    this.p = f3;
                    this.q = f4;
                    this.k = false;
                    this.f1258e.removeMessages(3);
                    this.f1258e.removeMessages(1);
                    this.f1258e.removeMessages(2);
                } else {
                    zOnFling = false;
                }
                if (i6 > this.a) {
                    this.l = false;
                }
            }
            return zOnFling;
        }

        void d() {
            this.f1258e.removeMessages(3);
            this.i = false;
            this.j = true;
            this.f.onLongPress(this.m);
        }

        public void g(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.g = onDoubleTapListener;
        }

        private class a extends Handler {
            a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    b bVar = b.this;
                    bVar.f.onShowPress(bVar.m);
                    return;
                }
                if (i == 2) {
                    b.this.d();
                    return;
                }
                if (i != 3) {
                    throw new RuntimeException("Unknown message " + message);
                }
                b bVar2 = b.this;
                GestureDetector.OnDoubleTapListener onDoubleTapListener = bVar2.g;
                if (onDoubleTapListener != null) {
                    if (bVar2.h) {
                        bVar2.i = true;
                    } else {
                        onDoubleTapListener.onSingleTapConfirmed(bVar2.m);
                    }
                }
            }

            a(Handler handler) {
                super(handler.getLooper());
            }
        }
    }

    static class c implements a {
        private final GestureDetector a;

        c(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // androidx.core.view.GestureDetectorCompat.a
        public boolean a(MotionEvent motionEvent) {
            return this.a.onTouchEvent(motionEvent);
        }
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public boolean a(MotionEvent motionEvent) {
        return this.a.a(motionEvent);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        if (Build.VERSION.SDK_INT > 17) {
            this.a = new c(context, onGestureListener, handler);
        } else {
            this.a = new b(context, onGestureListener, handler);
        }
    }
}
