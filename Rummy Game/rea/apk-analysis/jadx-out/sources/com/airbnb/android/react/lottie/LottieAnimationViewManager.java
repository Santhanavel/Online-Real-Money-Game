package com.airbnb.android.react.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.w;
import com.airbnb.lottie.RenderMode;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.g0;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class LottieAnimationViewManager extends SimpleViewManager<com.airbnb.lottie.d> {
    private static final int COMMAND_PAUSE = 3;
    private static final int COMMAND_PLAY = 1;
    private static final int COMMAND_RESET = 2;
    private static final int COMMAND_RESUME = 4;
    private static final String REACT_CLASS = "LottieAnimationView";
    private static final String TAG = "LottieAnimationViewManager";
    private static final int VERSION = 1;
    private Map<com.airbnb.lottie.d, com.airbnb.android.react.lottie.a> propManagersMap = new WeakHashMap();

    class a implements Animator.AnimatorListener {
        final /* synthetic */ com.airbnb.lottie.d a;

        a(com.airbnb.lottie.d dVar) {
            this.a = dVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LottieAnimationViewManager.this.sendOnAnimationFinishEvent(this.a, true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            LottieAnimationViewManager.this.sendOnAnimationFinishEvent(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class b implements Runnable {
        final /* synthetic */ ReadableArray a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.d f1993b;

        class a implements View.OnAttachStateChangeListener {
            a() {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                com.airbnb.lottie.d dVar = (com.airbnb.lottie.d) view;
                dVar.setProgress(0.0f);
                dVar.p();
                dVar.removeOnAttachStateChangeListener(this);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                b.this.f1993b.removeOnAttachStateChangeListener(this);
            }
        }

        b(LottieAnimationViewManager lottieAnimationViewManager, ReadableArray readableArray, com.airbnb.lottie.d dVar) {
            this.a = readableArray;
            this.f1993b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a.getInt(0);
            int i2 = this.a.getInt(1);
            if (i != -1 && i2 != -1) {
                if (i > i2) {
                    this.f1993b.u(i2, i);
                    this.f1993b.r();
                } else {
                    this.f1993b.u(i, i2);
                }
            }
            if (!w.T(this.f1993b)) {
                this.f1993b.addOnAttachStateChangeListener(new a());
            } else {
                this.f1993b.setProgress(0.0f);
                this.f1993b.p();
            }
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.airbnb.lottie.d a;

        c(LottieAnimationViewManager lottieAnimationViewManager, com.airbnb.lottie.d dVar) {
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w.T(this.a)) {
                this.a.h();
                this.a.setProgress(0.0f);
            }
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.airbnb.lottie.d a;

        d(LottieAnimationViewManager lottieAnimationViewManager, com.airbnb.lottie.d dVar) {
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w.T(this.a)) {
                this.a.o();
            }
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.airbnb.lottie.d a;

        e(LottieAnimationViewManager lottieAnimationViewManager, com.airbnb.lottie.d dVar) {
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w.T(this.a)) {
                this.a.q();
            }
        }
    }

    LottieAnimationViewManager() {
    }

    private com.airbnb.android.react.lottie.a getOrCreatePropertyManager(com.airbnb.lottie.d dVar) {
        com.airbnb.android.react.lottie.a aVar = this.propManagersMap.get(dVar);
        if (aVar != null) {
            return aVar;
        }
        com.airbnb.android.react.lottie.a aVar2 = new com.airbnb.android.react.lottie.a(dVar);
        this.propManagersMap.put(dVar, aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOnAnimationFinishEvent(com.airbnb.lottie.d dVar, boolean z) {
        ReactContext reactContext;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isCancelled", z);
        Context context = dVar.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                reactContext = null;
                break;
            } else {
                if (context instanceof ReactContext) {
                    reactContext = (ReactContext) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (reactContext != null) {
            ((RCTEventEmitter) reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(dVar.getId(), "animationFinish", writableMapCreateMap);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return com.facebook.react.common.c.g("play", 1, "reset", 2, "pause", 3, "resume", 4);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map getExportedCustomBubblingEventTypeConstants() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("animationFinish", com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.d("bubbled", "onAnimationFinish")));
        return bVarA.a();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("VERSION", 1);
        return bVarA.a();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @com.facebook.react.uimanager.b1.a(name = "colorFilters")
    public void setColorFilters(com.airbnb.lottie.d dVar, ReadableArray readableArray) {
        getOrCreatePropertyManager(dVar).d(readableArray);
    }

    @com.facebook.react.uimanager.b1.a(name = "enableMergePathsAndroidForKitKatAndAbove")
    public void setEnableMergePaths(com.airbnb.lottie.d dVar, boolean z) {
        getOrCreatePropertyManager(dVar).e(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "imageAssetsFolder")
    public void setImageAssetsFolder(com.airbnb.lottie.d dVar, String str) {
        getOrCreatePropertyManager(dVar).f(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "loop")
    public void setLoop(com.airbnb.lottie.d dVar, boolean z) {
        getOrCreatePropertyManager(dVar).g(z);
    }

    @com.facebook.react.uimanager.b1.a(name = "progress")
    public void setProgress(com.airbnb.lottie.d dVar, float f) {
        getOrCreatePropertyManager(dVar).h(Float.valueOf(f));
    }

    @com.facebook.react.uimanager.b1.a(name = "renderMode")
    public void setRenderMode(com.airbnb.lottie.d dVar, String str) {
        RenderMode renderMode;
        if ("AUTOMATIC".equals(str)) {
            renderMode = RenderMode.AUTOMATIC;
        } else if ("HARDWARE".equals(str)) {
            renderMode = RenderMode.HARDWARE;
        } else {
            renderMode = "SOFTWARE".equals(str) ? RenderMode.SOFTWARE : null;
        }
        getOrCreatePropertyManager(dVar).i(renderMode);
    }

    @com.facebook.react.uimanager.b1.a(name = "resizeMode")
    public void setResizeMode(com.airbnb.lottie.d dVar, String str) {
        ImageView.ScaleType scaleType;
        if ("cover".equals(str)) {
            scaleType = ImageView.ScaleType.CENTER_CROP;
        } else if ("contain".equals(str)) {
            scaleType = ImageView.ScaleType.CENTER_INSIDE;
        } else {
            scaleType = "center".equals(str) ? ImageView.ScaleType.CENTER : null;
        }
        getOrCreatePropertyManager(dVar).j(scaleType);
    }

    @com.facebook.react.uimanager.b1.a(name = "sourceJson")
    public void setSourceJson(com.airbnb.lottie.d dVar, String str) {
        getOrCreatePropertyManager(dVar).b(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "sourceName")
    public void setSourceName(com.airbnb.lottie.d dVar, String str) {
        if (!str.contains(".")) {
            str = str + ".json";
        }
        getOrCreatePropertyManager(dVar).c(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "speed")
    public void setSpeed(com.airbnb.lottie.d dVar, double d3) {
        getOrCreatePropertyManager(dVar).k((float) d3);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public com.airbnb.lottie.d createViewInstance(g0 g0Var) {
        com.airbnb.lottie.d dVar = new com.airbnb.lottie.d(g0Var);
        dVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        dVar.f(new a(dVar));
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(com.airbnb.lottie.d dVar) {
        super.onAfterUpdateTransaction(dVar);
        getOrCreatePropertyManager(dVar).a();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(com.airbnb.lottie.d dVar, int i, ReadableArray readableArray) {
        if (i == 1) {
            new Handler(Looper.getMainLooper()).post(new b(this, readableArray, dVar));
            return;
        }
        if (i == 2) {
            new Handler(Looper.getMainLooper()).post(new c(this, dVar));
        } else if (i == 3) {
            new Handler(Looper.getMainLooper()).post(new d(this, dVar));
        } else {
            if (i != 4) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new e(this, dVar));
        }
    }
}
