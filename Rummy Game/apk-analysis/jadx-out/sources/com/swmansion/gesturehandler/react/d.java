package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.swmansion.gesturehandler.GestureHandler;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.facebook.react.uimanager.events.c<d> {
    public static final a c = new a(null);
    private static final androidx.core.util.f<d> d = new androidx.core.util.f<>(7);
    private WritableMap a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f5246b;

    /* JADX INFO: compiled from: RNGestureHandlerEvent.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final <T extends GestureHandler<T>> WritableMap a(T t2, e<T> eVar) {
            l.e(t2, "handler");
            WritableMap writableMapCreateMap = Arguments.createMap();
            if (eVar != null) {
                l.d(writableMapCreateMap, "this");
                eVar.a(t2, writableMapCreateMap);
            }
            writableMapCreateMap.putInt("handlerTag", t2.O());
            writableMapCreateMap.putInt("state", t2.N());
            l.d(writableMapCreateMap, "createMap().apply {\n        dataExtractor?.extractEventData(handler, this)\n        putInt(\"handlerTag\", handler.tag)\n        putInt(\"state\", handler.state)\n      }");
            return writableMapCreateMap;
        }

        public final <T extends GestureHandler<T>> d b(T t2, e<T> eVar) {
            l.e(t2, "handler");
            d dVar = (d) d.d.b();
            if (dVar == null) {
                dVar = new d(null);
            }
            dVar.c(t2, eVar);
            return dVar;
        }
    }

    private d() {
    }

    public /* synthetic */ d(kotlin.u.d.g gVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends GestureHandler<T>> void c(T t2, e<T> eVar) {
        View viewR = t2.R();
        l.c(viewR);
        super.init(viewR.getId());
        this.a = c.a(t2, eVar);
        this.f5246b = t2.F();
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
        return this.f5246b;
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
