package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.swmansion.gesturehandler.GestureHandler;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerTouchEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.facebook.react.uimanager.events.c<j> {
    public static final a c = new a(null);
    private static final androidx.core.util.f<j> d = new androidx.core.util.f<>(7);
    private WritableMap a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f5252b;

    /* JADX INFO: compiled from: RNGestureHandlerTouchEvent.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final <T extends GestureHandler<T>> WritableMap a(T t2) {
            l.e(t2, "handler");
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("handlerTag", t2.O());
            writableMapCreateMap.putInt("state", t2.N());
            writableMapCreateMap.putInt("numberOfTouches", t2.Q());
            writableMapCreateMap.putInt("eventType", t2.P());
            WritableArray writableArrayR = t2.r();
            if (writableArrayR != null) {
                writableMapCreateMap.putArray("changedTouches", writableArrayR);
            }
            WritableArray writableArrayQ = t2.q();
            if (writableArrayQ != null) {
                writableMapCreateMap.putArray("allTouches", writableArrayQ);
            }
            if (t2.W() && t2.N() == 4) {
                writableMapCreateMap.putInt("state", 2);
            }
            l.d(writableMapCreateMap, "createMap().apply {\n      putInt(\"handlerTag\", handler.tag)\n      putInt(\"state\", handler.state)\n      putInt(\"numberOfTouches\", handler.trackedPointersCount)\n      putInt(\"eventType\", handler.touchEventType)\n\n      handler.consumeChangedTouchesPayload()?.let {\n        putArray(\"changedTouches\", it)\n      }\n\n      handler.consumeAllTouchesPayload()?.let {\n        putArray(\"allTouches\", it)\n      }\n\n      if (handler.isAwaiting && handler.state == GestureHandler.STATE_ACTIVE) {\n        putInt(\"state\", GestureHandler.STATE_BEGAN)\n      }\n    }");
            return writableMapCreateMap;
        }

        public final <T extends GestureHandler<T>> j b(T t2) {
            l.e(t2, "handler");
            j jVar = (j) j.d.b();
            if (jVar == null) {
                jVar = new j(null);
            }
            jVar.c(t2);
            return jVar;
        }
    }

    private j() {
    }

    public /* synthetic */ j(kotlin.u.d.g gVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends GestureHandler<T>> void c(T t2) {
        View viewR = t2.R();
        l.c(viewR);
        super.init(viewR.getId());
        this.a = c.a(t2);
        this.f5252b = t2.F();
    }

    @Override // com.facebook.react.uimanager.events.c
    public boolean canCoalesce() {
        return true;
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        l.e(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(getViewTag(), "onGestureHandlerEvent", this.a);
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return this.f5252b;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "onGestureHandlerEvent";
    }

    @Override // com.facebook.react.uimanager.events.c
    public void onDispose() {
        this.a = null;
        d.a(this);
    }
}
