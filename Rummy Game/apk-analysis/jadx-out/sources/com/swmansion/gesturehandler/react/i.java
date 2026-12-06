package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.swmansion.gesturehandler.GestureHandler;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerStateChangeEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.facebook.react.uimanager.events.c<i> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5251b = new a(null);
    private static final androidx.core.util.f<i> c = new androidx.core.util.f<>(7);
    private WritableMap a;

    /* JADX INFO: compiled from: RNGestureHandlerStateChangeEvent.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final <T extends GestureHandler<T>> WritableMap a(T t2, e<T> eVar, int i, int i2) {
            l.e(t2, "handler");
            WritableMap writableMapCreateMap = Arguments.createMap();
            if (eVar != null) {
                l.d(writableMapCreateMap, "this");
                eVar.a(t2, writableMapCreateMap);
            }
            writableMapCreateMap.putInt("handlerTag", t2.O());
            writableMapCreateMap.putInt("state", i);
            writableMapCreateMap.putInt("oldState", i2);
            l.d(writableMapCreateMap, "createMap().apply {\n        dataExtractor?.extractEventData(handler, this)\n        putInt(\"handlerTag\", handler.tag)\n        putInt(\"state\", newState)\n        putInt(\"oldState\", oldState)\n      }");
            return writableMapCreateMap;
        }

        public final <T extends GestureHandler<T>> i b(T t2, int i, int i2, e<T> eVar) {
            l.e(t2, "handler");
            i iVar = (i) i.c.b();
            if (iVar == null) {
                iVar = new i(null);
            }
            iVar.c(t2, i, i2, eVar);
            return iVar;
        }
    }

    private i() {
    }

    public /* synthetic */ i(kotlin.u.d.g gVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends GestureHandler<T>> void c(T t2, int i, int i2, e<T> eVar) {
        View viewR = t2.R();
        l.c(viewR);
        super.init(viewR.getId());
        this.a = f5251b.a(t2, eVar, i, i2);
    }

    @Override // com.facebook.react.uimanager.events.c
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        l.e(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(getViewTag(), "onGestureHandlerStateChange", this.a);
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "onGestureHandlerStateChange";
    }

    @Override // com.facebook.react.uimanager.events.c
    public void onDispose() {
        this.a = null;
        c.a(this);
    }
}
