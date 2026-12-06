package com.reactnativehmssdk;

import android.content.Intent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import in.juspay.hypersdk.core.Labels;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.u.d.x;
import kotlinx.coroutines.o0;
import live.hms.video.error.HMSException;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;

/* JADX INFO: compiled from: HMSRNSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    private live.hms.video.e.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Promise f5133b;
    private HMSManager c;
    private live.hms.video.sdk.models.p d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ReactApplicationContext f5134e;
    private boolean f;
    private String g;
    private f h;

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class a implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5135b;

        a(Promise promise, f fVar) {
            this.a = promise;
            this.f5135b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            this.f5135b.h.l(hMSException);
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5135b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class b implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5136b;

        b(Promise promise, f fVar) {
            this.a = promise;
            this.f5136b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            Promise promise = this.a;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            this.f5136b.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5136b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class c implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5137b;

        c(Promise promise, f fVar) {
            this.a = promise;
            this.f5137b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            Promise promise = this.a;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            this.f5137b.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5137b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class d implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5138b;

        d(Promise promise, f fVar) {
            this.a = promise;
            this.f5138b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            this.f5138b.h.l(hMSException);
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5138b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class e implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5139b;

        e(Promise promise, f fVar) {
            this.a = promise;
            this.f5139b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            this.f5139b.h.l(hMSException);
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5139b, null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.reactnativehmssdk.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class C0299f implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5140b;

        C0299f(Promise promise, f fVar) {
            this.a = promise;
            this.f5140b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            this.f5140b.h.l(hMSException);
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5140b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class g implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5141b;

        g(Promise promise, f fVar) {
            this.a = promise;
            this.f5141b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            this.f5141b.h.l(hMSException);
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5141b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    @kotlin.t.j.a.f(c = "com.reactnativehmssdk.HMSRNSDK$join$1", f = "HMSRNSDK.kt", l = {}, m = "invokeSuspend")
    static final class h extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5142b;
        final /* synthetic */ live.hms.video.sdk.models.b d;

        /* JADX INFO: compiled from: HMSRNSDK.kt */
        public static final class a implements live.hms.video.e.i {
            final /* synthetic */ f a;

            a(f fVar) {
                this.a = fVar;
            }

            @Override // live.hms.video.e.i
            public void a(HMSRoomUpdate hMSRoomUpdate, live.hms.video.sdk.models.q qVar) {
                kotlin.u.d.l.e(hMSRoomUpdate, "type");
                kotlin.u.d.l.e(qVar, "hmsRoom");
                String strName = hMSRoomUpdate.name();
                WritableMap writableMapC = com.reactnativehmssdk.d.a.C(qVar);
                com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR = this.a.r();
                WritableMap writableMapP = dVar.p(hVarR == null ? null : hVarR.k());
                com.reactnativehmssdk.d dVar2 = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR2 = this.a.r();
                WritableArray writableArrayY = dVar2.y(hVarR2 != null ? hVarR2.l() : null);
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putString("type", strName);
                writableMapCreateMap.putMap("room", writableMapC);
                writableMapCreateMap.putMap("localPeer", writableMapP);
                writableMapCreateMap.putArray("remotePeers", writableArrayY);
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("ON_ROOM_UPDATE", writableMapCreateMap);
            }

            @Override // live.hms.video.e.i
            public void b(HMSPeerUpdate hMSPeerUpdate, live.hms.video.sdk.models.l lVar) {
                kotlin.u.d.l.e(hMSPeerUpdate, "type");
                kotlin.u.d.l.e(lVar, "peer");
                if (hMSPeerUpdate == HMSPeerUpdate.AUDIO_TOGGLED || hMSPeerUpdate == HMSPeerUpdate.VIDEO_TOGGLED || hMSPeerUpdate == HMSPeerUpdate.BECAME_DOMINANT_SPEAKER || hMSPeerUpdate == HMSPeerUpdate.NO_DOMINANT_SPEAKER || hMSPeerUpdate == HMSPeerUpdate.RESIGNED_DOMINANT_SPEAKER || hMSPeerUpdate == HMSPeerUpdate.STARTED_SPEAKING || hMSPeerUpdate == HMSPeerUpdate.STOPPED_SPEAKING) {
                    return;
                }
                String strName = hMSPeerUpdate.name();
                com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR = this.a.r();
                WritableMap writableMapC = dVar.C(hVarR == null ? null : hVarR.n());
                com.reactnativehmssdk.d dVar2 = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR2 = this.a.r();
                WritableMap writableMapP = dVar2.p(hVarR2 == null ? null : hVarR2.k());
                com.reactnativehmssdk.d dVar3 = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR3 = this.a.r();
                WritableArray writableArrayY = dVar3.y(hVarR3 != null ? hVarR3.l() : null);
                WritableMap writableMapT = com.reactnativehmssdk.d.a.t(lVar);
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putMap("peer", writableMapT);
                writableMapCreateMap.putMap("room", writableMapC);
                writableMapCreateMap.putString("type", strName);
                writableMapCreateMap.putMap("localPeer", writableMapP);
                writableMapCreateMap.putArray("remotePeers", writableArrayY);
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("ON_PEER_UPDATE", writableMapCreateMap);
            }

            @Override // live.hms.video.e.i
            public void d(HMSTrackUpdate hMSTrackUpdate, live.hms.video.media.tracks.i iVar, live.hms.video.sdk.models.l lVar) {
                kotlin.u.d.l.e(hMSTrackUpdate, "type");
                kotlin.u.d.l.e(iVar, "track");
                kotlin.u.d.l.e(lVar, "peer");
                String strName = hMSTrackUpdate.name();
                com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR = this.a.r();
                WritableMap writableMapP = dVar.p(hVarR == null ? null : hVarR.k());
                com.reactnativehmssdk.d dVar2 = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR2 = this.a.r();
                WritableArray writableArrayY = dVar2.y(hVarR2 == null ? null : hVarR2.l());
                com.reactnativehmssdk.d dVar3 = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR3 = this.a.r();
                WritableMap writableMapC = dVar3.C(hVarR3 != null ? hVarR3.n() : null);
                WritableMap writableMapT = com.reactnativehmssdk.d.a.t(lVar);
                WritableMap writableMapF = com.reactnativehmssdk.d.a.F(iVar);
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putMap("peer", writableMapT);
                writableMapCreateMap.putMap("track", writableMapF);
                writableMapCreateMap.putMap("room", writableMapC);
                writableMapCreateMap.putString("type", strName);
                writableMapCreateMap.putMap("localPeer", writableMapP);
                writableMapCreateMap.putArray("remotePeers", writableArrayY);
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("ON_TRACK_UPDATE", writableMapCreateMap);
            }

            @Override // live.hms.video.e.i
            public void e(HMSException hMSException) {
                kotlin.u.d.l.e(hMSException, "error");
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putString("event", "RECONNECTING");
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("RECONNECTING", writableMapCreateMap);
            }

            @Override // live.hms.video.e.j
            public void f(HMSException hMSException) {
                kotlin.u.d.l.e(hMSException, "error");
                this.a.h.l(hMSException);
            }

            @Override // live.hms.video.e.i
            public void g(live.hms.video.sdk.models.i iVar) {
                kotlin.u.d.l.e(iVar, "message");
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putMap("sender", com.reactnativehmssdk.d.a.t(iVar.c()));
                writableMapCreateMap.putString("message", iVar.a());
                writableMapCreateMap.putString("type", iVar.e());
                writableMapCreateMap.putString("time", String.valueOf(iVar.d()));
                writableMapCreateMap.putString("id", this.a.g);
                writableMapCreateMap.putMap("recipient", com.reactnativehmssdk.d.a.r(iVar.b()));
                this.a.q().emitEvent("ON_MESSAGE", writableMapCreateMap);
            }

            @Override // live.hms.video.e.i
            public void h(live.hms.video.sdk.models.q qVar) {
                kotlin.u.d.l.e(qVar, "room");
                WritableMap writableMapC = com.reactnativehmssdk.d.a.C(qVar);
                com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR = this.a.r();
                WritableMap writableMapP = dVar.p(hVarR == null ? null : hVarR.k());
                com.reactnativehmssdk.d dVar2 = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR2 = this.a.r();
                WritableArray writableArrayY = dVar2.y(hVarR2 == null ? null : hVarR2.l());
                com.reactnativehmssdk.d dVar3 = com.reactnativehmssdk.d.a;
                live.hms.video.e.h hVarR3 = this.a.r();
                WritableArray writableArrayB = dVar3.b(hVarR3 != null ? hVarR3.m() : null);
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putMap("room", writableMapC);
                writableMapCreateMap.putMap("localPeer", writableMapP);
                writableMapCreateMap.putArray("remotePeers", writableArrayY);
                writableMapCreateMap.putArray("roles", writableArrayB);
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("ON_JOIN", writableMapCreateMap);
            }

            @Override // live.hms.video.e.i
            public void i(live.hms.video.sdk.models.o oVar) {
                kotlin.u.d.l.e(oVar, "notification");
                live.hms.video.e.i.a.a(this, oVar);
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                WritableMap writableMapX = com.reactnativehmssdk.d.a.x((live.hms.video.sdk.models.n) oVar.a());
                boolean zC = oVar.c();
                String strB = oVar.b();
                writableMapCreateMap.putMap("requestedBy", writableMapX);
                writableMapCreateMap.putBoolean("roomEnded", zC);
                writableMapCreateMap.putString("reason", strB);
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("ON_REMOVED_FROM_ROOM", writableMapCreateMap);
            }

            @Override // live.hms.video.e.i
            public void j(live.hms.video.sdk.models.p pVar) {
                kotlin.u.d.l.e(pVar, "request");
                this.a.q().emitEvent("ON_ROLE_CHANGE_REQUEST", com.reactnativehmssdk.d.a.B(pVar, this.a.g));
                this.a.d = pVar;
            }

            @Override // live.hms.video.e.i
            public void k(live.hms.video.sdk.models.a0.a aVar) {
                kotlin.u.d.l.e(aVar, "details");
                this.a.q().emitEvent("ON_CHANGE_TRACK_STATE_REQUEST", com.reactnativehmssdk.d.a.n(aVar, this.a.g));
            }

            @Override // live.hms.video.e.i
            public void m() {
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putString("event", "RECONNECTED");
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("RECONNECTED", writableMapCreateMap);
            }
        }

        /* JADX INFO: compiled from: HMSRNSDK.kt */
        public static final class b implements live.hms.video.e.e {
            final /* synthetic */ f a;

            b(f fVar) {
                this.a = fVar;
            }

            @Override // live.hms.video.e.e
            public void a(live.hms.video.sdk.models.t[] tVarArr) {
                kotlin.u.d.l.e(tVarArr, "speakers");
                WritableMap writableMapCreateMap = Arguments.createMap();
                kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
                writableMapCreateMap.putString("event", "ON_SPEAKER");
                WritableArray writableArrayCreateArray = Arguments.createArray();
                kotlin.u.d.l.d(writableArrayCreateArray, "createArray()");
                int length = tVarArr.length;
                int i = 0;
                while (i < length) {
                    live.hms.video.sdk.models.t tVar = tVarArr[i];
                    i++;
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    kotlin.u.d.l.d(writableMapCreateMap2, "createMap()");
                    writableMapCreateMap2.putMap("peer", com.reactnativehmssdk.d.a.t(tVar.c()));
                    writableMapCreateMap2.putInt("level", tVar.b());
                    writableMapCreateMap2.putMap("track", com.reactnativehmssdk.d.a.F(tVar.a()));
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                writableMapCreateMap.putArray("speakers", writableArrayCreateArray);
                writableMapCreateMap.putString("id", this.a.g);
                this.a.q().emitEvent("ON_SPEAKER", writableMapCreateMap);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(live.hms.video.sdk.models.b bVar, kotlin.t.d<? super h> dVar) {
            super(2, dVar);
            this.d = bVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((h) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return f.this.new h(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f5142b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            try {
                live.hms.video.e.h hVarR = f.this.r();
                if (hVarR != null) {
                    hVarR.q(this.d, new a(f.this));
                }
            } catch (HMSException e2) {
                f.this.h.l(e2);
            }
            live.hms.video.e.h hVarR2 = f.this.r();
            if (hVarR2 != null) {
                hVarR2.d(new b(f.this));
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class i implements live.hms.video.e.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f5143b;

        i(Promise promise) {
            this.f5143b = promise;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            Promise promise = this.f5143b;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            f.this.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            f.this.N(null);
            Promise promise = this.f5143b;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(f.this, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class j implements live.hms.video.e.g {
        j() {
        }

        @Override // live.hms.video.e.g
        public void a(HMSRoomUpdate hMSRoomUpdate, live.hms.video.sdk.models.q qVar) {
            kotlin.u.d.l.e(hMSRoomUpdate, "type");
            kotlin.u.d.l.e(qVar, "hmsRoom");
            String strName = hMSRoomUpdate.name();
            WritableMap writableMapC = com.reactnativehmssdk.d.a.C(qVar);
            com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVarR = f.this.r();
            WritableMap writableMapP = dVar.p(hVarR == null ? null : hVarR.k());
            com.reactnativehmssdk.d dVar2 = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVarR2 = f.this.r();
            WritableArray writableArrayY = dVar2.y(hVarR2 != null ? hVarR2.l() : null);
            WritableMap writableMapCreateMap = Arguments.createMap();
            kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
            writableMapCreateMap.putString("type", strName);
            writableMapCreateMap.putMap("room", writableMapC);
            writableMapCreateMap.putMap("localPeer", writableMapP);
            writableMapCreateMap.putArray("remotePeers", writableArrayY);
            writableMapCreateMap.putString("id", f.this.g);
            f.this.q().emitEvent("ON_ROOM_UPDATE", writableMapCreateMap);
        }

        @Override // live.hms.video.e.g
        public void b(HMSPeerUpdate hMSPeerUpdate, live.hms.video.sdk.models.l lVar) {
            kotlin.u.d.l.e(hMSPeerUpdate, "type");
            kotlin.u.d.l.e(lVar, "peer");
            if (hMSPeerUpdate == HMSPeerUpdate.AUDIO_TOGGLED || hMSPeerUpdate == HMSPeerUpdate.VIDEO_TOGGLED || hMSPeerUpdate == HMSPeerUpdate.BECAME_DOMINANT_SPEAKER || hMSPeerUpdate == HMSPeerUpdate.NO_DOMINANT_SPEAKER || hMSPeerUpdate == HMSPeerUpdate.RESIGNED_DOMINANT_SPEAKER || hMSPeerUpdate == HMSPeerUpdate.STARTED_SPEAKING || hMSPeerUpdate == HMSPeerUpdate.STOPPED_SPEAKING) {
                return;
            }
            String strName = hMSPeerUpdate.name();
            com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVarR = f.this.r();
            WritableMap writableMapC = dVar.C(hVarR == null ? null : hVarR.n());
            com.reactnativehmssdk.d dVar2 = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVarR2 = f.this.r();
            WritableMap writableMapP = dVar2.p(hVarR2 == null ? null : hVarR2.k());
            com.reactnativehmssdk.d dVar3 = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVarR3 = f.this.r();
            WritableArray writableArrayY = dVar3.y(hVarR3 != null ? hVarR3.l() : null);
            WritableMap writableMapT = com.reactnativehmssdk.d.a.t(lVar);
            WritableMap writableMapCreateMap = Arguments.createMap();
            kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
            writableMapCreateMap.putMap("peer", writableMapT);
            writableMapCreateMap.putMap("room", writableMapC);
            writableMapCreateMap.putString("type", strName);
            writableMapCreateMap.putMap("localPeer", writableMapP);
            writableMapCreateMap.putArray("remotePeers", writableArrayY);
            writableMapCreateMap.putString("id", f.this.g);
            f.this.q().emitEvent("ON_PEER_UPDATE", writableMapCreateMap);
        }

        @Override // live.hms.video.e.g
        public void c(live.hms.video.sdk.models.q qVar, live.hms.video.media.tracks.i[] iVarArr) {
            kotlin.u.d.l.e(qVar, "room");
            kotlin.u.d.l.e(iVarArr, "localTracks");
            WritableMap writableMapK = com.reactnativehmssdk.d.a.K(iVarArr);
            WritableMap writableMapC = com.reactnativehmssdk.d.a.C(qVar);
            com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVarR = f.this.r();
            WritableMap writableMapP = dVar.p(hVarR == null ? null : hVarR.k());
            WritableMap writableMapCreateMap = Arguments.createMap();
            kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
            writableMapCreateMap.putMap("previewTracks", writableMapK);
            writableMapCreateMap.putMap("room", writableMapC);
            writableMapCreateMap.putMap("localPeer", writableMapP);
            writableMapCreateMap.putString("id", f.this.g);
            f.this.q().emitEvent("ON_PREVIEW", writableMapCreateMap);
            f.this.f = false;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            f.this.h.l(hMSException);
            f.this.f = false;
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class k implements live.hms.video.e.d {
        final /* synthetic */ x<HMSException> a;

        k(x<HMSException> xVar) {
            this.a = xVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            this.a.a = hMSException;
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class l implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5144b;

        l(Promise promise, f fVar) {
            this.a = promise;
            this.f5144b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            this.f5144b.h.l(hMSException);
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5144b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class m implements live.hms.video.e.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f5145b;

        m(Promise promise) {
            this.f5145b = promise;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            f.this.h.l(hMSException);
            Promise promise = this.f5145b;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.f
        public void l(live.hms.video.sdk.models.i iVar) {
            kotlin.u.d.l.e(iVar, "hmsMessage");
            Promise promise = this.f5145b;
            if (promise == null) {
                return;
            }
            promise.resolve(f.this.m(iVar));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class n implements live.hms.video.e.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f5146b;

        n(Promise promise) {
            this.f5146b = promise;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            f.this.h.l(hMSException);
            Promise promise = this.f5146b;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.f
        public void l(live.hms.video.sdk.models.i iVar) {
            kotlin.u.d.l.e(iVar, "hmsMessage");
            Promise promise = this.f5146b;
            if (promise == null) {
                return;
            }
            promise.resolve(f.this.m(iVar));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class o implements live.hms.video.e.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f5147b;

        o(Promise promise) {
            this.f5147b = promise;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            f.this.h.l(hMSException);
            Promise promise = this.f5147b;
            if (promise == null) {
                return;
            }
            promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
        }

        @Override // live.hms.video.e.f
        public void l(live.hms.video.sdk.models.i iVar) {
            kotlin.u.d.l.e(iVar, "hmsMessage");
            Promise promise = this.f5147b;
            if (promise == null) {
                return;
            }
            promise.resolve(f.this.m(iVar));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class p implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5148b;

        p(Promise promise, f fVar) {
            this.a = promise;
            this.f5148b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            Promise promise = this.a;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            this.f5148b.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5148b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class q implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5149b;

        q(Promise promise, f fVar) {
            this.a = promise;
            this.f5149b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            Promise promise = this.a;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            this.f5149b.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5149b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class r implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5150b;

        r(Promise promise, f fVar) {
            this.a = promise;
            this.f5150b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            Promise promise = this.a;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            this.f5150b.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5150b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class s implements live.hms.video.e.d {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f5151b;

        s(Promise promise, f fVar) {
            this.a = promise;
            this.f5151b = fVar;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            Promise promise = this.a;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            this.f5151b.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            Promise promise = this.a;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(this.f5151b, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    public static final class t implements live.hms.video.e.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f5152b;

        t(Promise promise) {
            this.f5152b = promise;
        }

        @Override // live.hms.video.e.j
        public void f(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            f.this.N(null);
            Promise promise = this.f5152b;
            if (promise != null) {
                promise.reject(String.valueOf(hMSException.b()), hMSException.getMessage());
            }
            f.this.h.l(hMSException);
        }

        @Override // live.hms.video.e.d
        public void onSuccess() {
            f.this.N(null);
            Promise promise = this.f5152b;
            if (promise == null) {
                return;
            }
            promise.resolve(f.n(f.this, null, 1, null));
        }
    }

    /* JADX INFO: compiled from: HMSRNSDK.kt */
    @kotlin.t.j.a.f(c = "com.reactnativehmssdk.HMSRNSDK$switchCamera$1", f = "HMSRNSDK.kt", l = {}, m = "invokeSuspend")
    static final class u extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5153b;

        u(kotlin.t.d<? super u> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((u) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return f.this.new u(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            live.hms.video.sdk.models.h hVarK;
            live.hms.video.media.tracks.e eVarK;
            kotlin.coroutines.intrinsics.c.d();
            if (this.f5153b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            live.hms.video.e.h hVarR = f.this.r();
            if (hVarR != null && (hVarK = hVarR.k()) != null && (eVarK = hVarK.k()) != null) {
                live.hms.video.media.tracks.e.F(eVarK, null, 1, null);
            }
            return kotlin.q.a;
        }
    }

    public f(ReadableMap readableMap, HMSManager hMSManager, String str, ReactApplicationContext reactApplicationContext) {
        kotlin.u.d.l.e(hMSManager, "HmsDelegate");
        kotlin.u.d.l.e(str, "sdkId");
        kotlin.u.d.l.e(reactApplicationContext, "reactApplicationContext");
        this.c = hMSManager;
        this.f5134e = reactApplicationContext;
        this.g = str;
        this.h = this;
        live.hms.video.media.settings.e eVarT = com.reactnativehmssdk.e.a.t(readableMap);
        if (eVarT == null) {
            this.a = new live.hms.video.e.h.a(reactApplicationContext).a();
            return;
        }
        live.hms.video.e.h.a aVar = new live.hms.video.e.h.a(reactApplicationContext);
        aVar.b(eVarT);
        this.a = aVar.a();
    }

    private final void C(Promise promise, String str) {
        if (promise == null) {
            return;
        }
        promise.reject("102", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(f fVar) {
        kotlin.u.d.l.e(fVar, "this$0");
        Intent intent = new Intent(fVar.f5134e, (Class<?>) HmsScreenshareActivity.class);
        intent.setFlags(268435456);
        intent.putExtra("id", fVar.g);
        fVar.f5134e.startActivity(intent);
    }

    private final void k(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
        HMSException hMSException = new HMSException(102, str, str, str, str, null, false, null, 224, null);
        writableMapCreateMap.putString("event", "ON_ERROR");
        writableMapCreateMap.putString("id", this.g);
        writableMapCreateMap.putMap("error", com.reactnativehmssdk.d.a.d(hMSException));
        this.c.emitEvent("ON_ERROR", writableMapCreateMap);
    }

    public static /* synthetic */ ReadableMap n(f fVar, live.hms.video.sdk.models.i iVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iVar = null;
        }
        return fVar.m(iVar);
    }

    private final void o(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
        HMSException hMSException = new HMSException(102, "REQUIRED_KEYS_NOT_FOUND", "SEND_ALL_REQUIRED_KEYS", str, str, null, false, null, 224, null);
        writableMapCreateMap.putString("event", "ON_ERROR");
        writableMapCreateMap.putString("id", this.g);
        writableMapCreateMap.putMap("error", com.reactnativehmssdk.d.a.d(hMSException));
        this.c.emitEvent("ON_ERROR", writableMapCreateMap);
    }

    public final void A(Promise promise) {
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.r(new i(promise));
    }

    public final void B(ReadableMap readableMap) {
        kotlin.u.d.l.e(readableMap, "credentials");
        if (this.f) {
            this.h.k("PREVIEW_ALREADY_IN_PROGRESS");
            return;
        }
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("username", "String"), new kotlin.k<>("authToken", "String")});
        if (strU != null) {
            this.h.o(kotlin.u.d.l.l("preview: ", strU));
            return;
        }
        this.f = true;
        live.hms.video.sdk.models.b bVarK = com.reactnativehmssdk.e.a.k(readableMap);
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.s(bVarK, new j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        live.hms.video.sdk.models.q qVarN;
        live.hms.video.e.h hVar = this.a;
        ArrayList<live.hms.video.media.tracks.a> arrayListA = null;
        if (hVar != null && (qVarN = hVar.n()) != null) {
            arrayListA = live.hms.video.utils.n.a.a(qVarN);
        }
        if (arrayListA != null) {
            x xVar = new x();
            for (live.hms.video.media.tracks.a aVar : arrayListA) {
                live.hms.video.e.h hVar2 = this.a;
                if (hVar2 != null) {
                    kotlin.u.d.l.d(aVar, "audioTrack");
                    hVar2.h(aVar, true, new k(xVar));
                }
            }
            T t2 = xVar.a;
            if (t2 != 0) {
                f fVar = this.h;
                kotlin.u.d.l.c(t2);
                fVar.l((HMSException) t2);
            }
        }
    }

    public final void E(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("peerId", "String"), new kotlin.k<>("reason", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("removePeer: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("peerId");
        com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar = this.a;
        live.hms.video.sdk.models.n nVarN = eVar.n(string, hVar == null ? null : hVar.n());
        if (nVarN == null) {
            this.h.k("PEER_NOT_FOUND");
            if (promise == null) {
                return;
            }
            promise.reject("101", "PEER_NOT_FOUND");
            return;
        }
        live.hms.video.e.h hVar2 = this.a;
        if (hVar2 == null) {
            return;
        }
        String string2 = readableMap.getString("reason");
        if (string2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        hVar2.t(nVarN, string2, new l(promise, this));
    }

    public final void F() {
        live.hms.video.media.tracks.f fVarB;
        live.hms.video.e.h hVar = this.a;
        live.hms.video.sdk.models.n[] nVarArrL = hVar == null ? null : hVar.l();
        if (nVarArrL != null) {
            Iterator itA = kotlin.u.d.b.a(nVarArrL);
            while (itA.hasNext()) {
                live.hms.video.sdk.models.n nVar = (live.hms.video.sdk.models.n) itA.next();
                live.hms.video.media.tracks.f fVarB2 = nVar.b();
                Boolean boolValueOf = fVarB2 == null ? null : Boolean.valueOf(fVarB2.r());
                if (boolValueOf != null && boolValueOf.booleanValue() && (fVarB = nVar.b()) != null) {
                    fVarB.t(10.0d);
                }
                for (live.hms.video.media.tracks.i iVar : nVar.c()) {
                    if (iVar.f() == HMSTrackType.AUDIO) {
                        live.hms.video.media.tracks.f fVar = iVar instanceof live.hms.video.media.tracks.f ? (live.hms.video.media.tracks.f) iVar : null;
                        if (fVar != null) {
                            fVar.t(10.0d);
                        }
                    }
                }
            }
        }
    }

    public final void G(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("message", "String"), new kotlin.k<>("type", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("sendBroadcastMessage: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        String string = readableMap.getString("message");
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String string2 = readableMap.getString("type");
        if (string2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        hVar.u(string, string2, new m(promise));
    }

    public final void H(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("message", "String"), new kotlin.k<>("peerId", "String"), new kotlin.k<>("type", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("sendDirectMessage: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("peerId");
        com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar = this.a;
        live.hms.video.sdk.models.l lVarL = eVar.l(string, hVar == null ? null : hVar.n());
        if (lVarL == null) {
            this.h.k("PEER_NOT_FOUND");
            if (promise == null) {
                return;
            }
            promise.reject("101", "PEER_NOT_FOUND");
            return;
        }
        live.hms.video.e.h hVar2 = this.a;
        if (hVar2 == null) {
            return;
        }
        String string2 = readableMap.getString("message");
        if (string2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String string3 = readableMap.getString("type");
        if (string3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        hVar2.v(string2, string3, lVarL, new n(promise));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("message", "String"), new kotlin.k<>("roles", "Array"), new kotlin.k<>("type", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("sendGroupMessage: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        ReadableArray array = readableMap.getArray("roles");
        ArrayList<Object> arrayList = array == null ? null : array.toArrayList();
        if (!(arrayList instanceof ArrayList)) {
            arrayList = null;
        }
        live.hms.video.e.h hVar = this.a;
        List<live.hms.video.sdk.models.z.b> listQ = com.reactnativehmssdk.e.a.q(arrayList, hVar != null ? hVar.m() : null);
        live.hms.video.e.h hVar2 = this.a;
        if (hVar2 == null) {
            return;
        }
        String string = readableMap.getString("message");
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String string2 = readableMap.getString("type");
        if (string2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        hVar2.w(string, string2, listQ, new o(promise));
    }

    public final void J(ReadableMap readableMap) {
        live.hms.video.sdk.models.h hVarK;
        live.hms.video.media.tracks.c cVarB;
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        boolean z = readableMap.getBoolean("isMute");
        live.hms.video.e.h hVar = this.a;
        if (hVar == null || (hVarK = hVar.k()) == null || (cVarB = hVarK.b()) == null) {
            return;
        }
        cVarB.u(z);
    }

    public final void K(ReadableMap readableMap) {
        live.hms.video.sdk.models.h hVarK;
        live.hms.video.media.tracks.e eVarK;
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        boolean z = readableMap.getBoolean("isMute");
        live.hms.video.e.h hVar = this.a;
        if (hVar == null || (hVarK = hVar.k()) == null || (eVarK = hVarK.k()) == null) {
            return;
        }
        eVarK.y(z);
    }

    public final void L(ReadableMap readableMap) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("trackId", "String"), new kotlin.k<>("playbackAllowed", "Boolean")});
        if (strU != null) {
            this.h.o(kotlin.u.d.l.l("setPlaybackAllowed: ", strU));
            return;
        }
        String string = readableMap.getString("trackId");
        boolean z = readableMap.getBoolean("playbackAllowed");
        com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar = this.a;
        live.hms.video.media.tracks.f fVarM = eVar.m(string, hVar == null ? null : hVar.n());
        com.reactnativehmssdk.e eVar2 = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar2 = this.a;
        live.hms.video.media.tracks.g gVarO = eVar2.o(string, hVar2 != null ? hVar2.n() : null);
        if (fVarM != null) {
            fVarM.s(z);
        } else if (gVarO != null) {
            gVarO.B(z);
        }
    }

    public final void M(ReadableMap readableMap) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("mute", "Boolean")});
        if (strU != null) {
            this.h.o(kotlin.u.d.l.l("setPlaybackForAllAudio: ", strU));
            return;
        }
        boolean z = readableMap.getBoolean("mute");
        live.hms.video.e.h hVar = this.a;
        live.hms.video.sdk.models.n[] nVarArrL = hVar == null ? null : hVar.l();
        if (nVarArrL != null) {
            Iterator itA = kotlin.u.d.b.a(nVarArrL);
            while (itA.hasNext()) {
                String strI = ((live.hms.video.sdk.models.n) itA.next()).i();
                com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
                live.hms.video.e.h hVar2 = this.a;
                live.hms.video.sdk.models.n nVarN = eVar.n(strI, hVar2 == null ? null : hVar2.n());
                live.hms.video.media.tracks.f fVarB = nVarN == null ? null : nVarN.b();
                if (fVarB != null) {
                    fVarB.s(!z);
                }
            }
            com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVar3 = this.a;
            WritableMap writableMapP = dVar.p(hVar3 == null ? null : hVar3.k());
            com.reactnativehmssdk.d dVar2 = com.reactnativehmssdk.d.a;
            live.hms.video.e.h hVar4 = this.a;
            WritableArray writableArrayY = dVar2.y(hVar4 != null ? hVar4.l() : null);
            WritableMap writableMapCreateMap = Arguments.createMap();
            kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
            writableMapCreateMap.putMap("localPeer", writableMapP);
            writableMapCreateMap.putArray("remotePeers", writableArrayY);
            writableMapCreateMap.putString("id", this.g);
            this.c.emitEvent("ON_PEER_UPDATE", writableMapCreateMap);
        }
    }

    public final void N(Promise promise) {
        this.f5133b = promise;
    }

    public final void O(ReadableMap readableMap) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("trackId", "String"), new kotlin.k<>("volume", "Float")});
        if (strU != null) {
            this.h.o(kotlin.u.d.l.l("setVolume: ", strU));
            return;
        }
        String string = readableMap.getString("trackId");
        double d3 = readableMap.getDouble("volume");
        live.hms.video.e.h hVar = this.a;
        live.hms.video.sdk.models.n[] nVarArrL = hVar == null ? null : hVar.l();
        if (nVarArrL == null) {
            k("REMOTE_PEERS_NOT_FOUND");
            return;
        }
        Iterator itA = kotlin.u.d.b.a(nVarArrL);
        while (itA.hasNext()) {
            live.hms.video.sdk.models.n nVar = (live.hms.video.sdk.models.n) itA.next();
            live.hms.video.media.tracks.f fVarB = nVar.b();
            if (kotlin.u.d.l.a(fVarB == null ? null : fVarB.e(), string)) {
                live.hms.video.media.tracks.f fVarB2 = nVar.b();
                if (fVarB2 == null) {
                    return;
                }
                fVarB2.t(d3);
                return;
            }
            for (live.hms.video.media.tracks.i iVar : nVar.c()) {
                if (kotlin.u.d.l.a(iVar.e(), string) && iVar.f() == HMSTrackType.AUDIO) {
                    live.hms.video.media.tracks.f fVar = iVar instanceof live.hms.video.media.tracks.f ? (live.hms.video.media.tracks.f) iVar : null;
                    if (fVar != null) {
                        fVar.t(d3);
                        return;
                    }
                }
            }
        }
        k("TRACKID_NOT_MATCHED");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("meetingURLVariants", "Array")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("startHLSStreaming: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        ReadableArray array = readableMap.getArray("meetingURLVariants");
        ArrayList<Object> arrayList = array == null ? null : array.toArrayList();
        live.hms.video.sdk.models.c cVar = new live.hms.video.sdk.models.c(com.reactnativehmssdk.e.a.h(arrayList instanceof ArrayList ? arrayList : null), com.reactnativehmssdk.e.a.i(readableMap));
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.x(cVar, new p(promise, this));
    }

    public final void Q(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("record", "Boolean"), new kotlin.k<>("meetingURL", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("startRTMPOrRecording: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        boolean z = readableMap.getBoolean("record");
        String string = readableMap.getString("meetingURL");
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        ReadableArray array = readableMap.getArray("rtmpURLs");
        if (array == null) {
            array = Arguments.createArray();
        }
        live.hms.video.sdk.models.m mVar = new live.hms.video.sdk.models.m(string, com.reactnativehmssdk.e.a.r(array), z, null, 8, null);
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.y(mVar, new q(promise, this));
    }

    public final void R(Promise promise) {
        this.f5133b = promise;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.reactnativehmssdk.b
            @Override // java.lang.Runnable
            public final void run() {
                f.S(this.a);
            }
        });
    }

    public final void T(Promise promise) {
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.B(null, new r(promise, this));
    }

    public final void U(Promise promise) {
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.C(new s(promise, this));
    }

    public final void V(Promise promise) {
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.D(new t(promise));
    }

    public final void W() {
        live.hms.video.sdk.models.h hVarK;
        live.hms.video.media.tracks.e eVarK;
        live.hms.video.e.h hVar = this.a;
        boolean z = false;
        if (hVar != null && (hVarK = hVar.k()) != null && (eVarK = hVarK.k()) != null && !eVarK.h()) {
            z = true;
        }
        if (z) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new u(null), 3, null);
        }
    }

    public final void a(Promise promise) {
        live.hms.video.sdk.models.p pVar = this.d;
        if (pVar == null) {
            this.h.o("acceptRoleChange: recentRoleChangeRequest null");
            C(promise, "acceptRoleChange: recentRoleChangeRequest null");
            return;
        }
        live.hms.video.e.h hVar = this.a;
        if (hVar != null) {
            kotlin.u.d.l.c(pVar);
            hVar.a(pVar, new a(promise, this));
        }
        this.d = null;
    }

    public final void f(ReadableMap readableMap, Promise promise) {
        live.hms.video.e.h hVar;
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("metadata", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("changeMetadata: ", strU);
            this.h.o(strL);
            C(promise, strL);
        } else {
            String string = readableMap.getString("metadata");
            if (string == null || (hVar = this.a) == null) {
                return;
            }
            hVar.e(string, new b(promise, this));
        }
    }

    public final void g(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("name", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("changeName: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("name");
        if (string == null || kotlin.u.d.l.a(string, "")) {
            this.h.k("NAME_UNDEFINED");
            if (promise == null) {
                return;
            }
            promise.reject("101", "NAME_UNDEFINED");
            return;
        }
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        hVar.f(string, new c(promise, this));
    }

    public final void h(ReadableMap readableMap, Promise promise) {
        live.hms.video.e.h hVar;
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("peerId", "String"), new kotlin.k<>("role", "String"), new kotlin.k<>("force", "Boolean")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("changeRole: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("peerId");
        String string2 = readableMap.getString("role");
        boolean z = readableMap.getBoolean("force");
        if (string == null || string2 == null) {
            return;
        }
        com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar2 = this.a;
        live.hms.video.sdk.models.l lVarL = eVar.l(string, hVar2 == null ? null : hVar2.n());
        com.reactnativehmssdk.e eVar2 = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar3 = this.a;
        live.hms.video.sdk.models.z.b bVarP = eVar2.p(string2, hVar3 != null ? hVar3.m() : null);
        if (bVarP == null || lVarL == null || (hVar = this.a) == null) {
            return;
        }
        hVar.g(lVarL, bVarP, z, new d(promise, this));
    }

    public final void i(ReadableMap readableMap, Promise promise) {
        live.hms.video.e.h hVar;
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("trackId", "String"), new kotlin.k<>("mute", "Boolean")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("changeTrackState: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("trackId");
        boolean z = readableMap.getBoolean("mute");
        com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar2 = this.a;
        live.hms.video.media.tracks.i iVarS = eVar.s(string, hVar2 == null ? null : hVar2.n());
        if (iVarS == null || (hVar = this.a) == null) {
            return;
        }
        hVar.h(iVarS, z, new e(promise, this));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void j(ReadableMap readableMap, Promise promise) {
        HMSTrackType hMSTrackType;
        ArrayList<Object> arrayList;
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("mute", "Boolean")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("changeTrackStateForRoles: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        boolean z = readableMap.getBoolean("mute");
        if (com.reactnativehmssdk.e.a.a(readableMap, new kotlin.k[]{new kotlin.k<>("type", "String")})) {
            hMSTrackType = kotlin.u.d.l.a(readableMap.getString("type"), HMSTrackType.AUDIO.toString()) ? HMSTrackType.AUDIO : HMSTrackType.VIDEO;
        } else {
            hMSTrackType = null;
        }
        String string = com.reactnativehmssdk.e.a.a(readableMap, new kotlin.k[]{new kotlin.k<>("source", "String")}) ? readableMap.getString("source") : null;
        if (com.reactnativehmssdk.e.a.a(readableMap, new kotlin.k[]{new kotlin.k<>("roles", "Array")})) {
            ReadableArray array = readableMap.getArray("roles");
            arrayList = array == null ? null : array.toArrayList();
            if (!(arrayList instanceof ArrayList)) {
                arrayList = null;
            }
        } else {
            arrayList = null;
        }
        live.hms.video.e.h hVar = this.a;
        List<live.hms.video.sdk.models.z.b> listQ = com.reactnativehmssdk.e.a.q(arrayList, hVar != null ? hVar.m() : null);
        live.hms.video.e.h hVar2 = this.a;
        if (hVar2 == null) {
            return;
        }
        hVar2.i(z, hMSTrackType, string, listQ, new C0299f(promise, this));
    }

    public final void l(HMSException hMSException) {
        kotlin.u.d.l.e(hMSException, "error");
        WritableMap writableMapCreateMap = Arguments.createMap();
        kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
        writableMapCreateMap.putString("event", "ON_ERROR");
        writableMapCreateMap.putString("id", this.g);
        writableMapCreateMap.putMap("error", com.reactnativehmssdk.d.a.d(hMSException));
        this.c.emitEvent("ON_ERROR", writableMapCreateMap);
    }

    public final ReadableMap m(live.hms.video.sdk.models.i iVar) {
        String strA = iVar != null ? iVar.a() : "function call executed successfully";
        WritableMap writableMapCreateMap = Arguments.createMap();
        kotlin.u.d.l.d(writableMapCreateMap, "createMap()");
        writableMapCreateMap.putBoolean("success", true);
        writableMapCreateMap.putString("message", strA);
        return writableMapCreateMap;
    }

    public final void p(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("lock", "Boolean"), new kotlin.k<>("reason", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("endRoom: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        live.hms.video.e.h hVar = this.a;
        if (hVar == null) {
            return;
        }
        String string = readableMap.getString("reason");
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        hVar.j(string, readableMap.getBoolean("lock"), new g(promise, this));
    }

    public final HMSManager q() {
        return this.c;
    }

    public final live.hms.video.e.h r() {
        return this.a;
    }

    public final void s(Promise promise) {
        com.reactnativehmssdk.d dVar = com.reactnativehmssdk.d.a;
        live.hms.video.e.h hVar = this.a;
        WritableMap writableMapC = dVar.C(hVar == null ? null : hVar.n());
        if (promise == null) {
            return;
        }
        promise.resolve(writableMapC);
    }

    public final Promise t() {
        return this.f5133b;
    }

    public final void u(ReadableMap readableMap, Promise promise) {
        live.hms.video.media.tracks.c cVarB;
        live.hms.video.media.tracks.c cVarB2;
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("trackId", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("getVolume: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("trackId");
        live.hms.video.e.h hVar = this.a;
        Double dValueOf = null;
        live.hms.video.sdk.models.h hVarK = hVar == null ? null : hVar.k();
        if (!kotlin.u.d.l.a((hVarK == null || (cVarB = hVarK.b()) == null) ? null : cVarB.e(), string)) {
            if (promise == null) {
                return;
            }
            promise.reject("101", "TRACK_IDS_DO_NOT_MATCH");
        } else {
            if (hVarK != null && (cVarB2 = hVarK.b()) != null) {
                dValueOf = Double.valueOf(cVarB2.t());
            }
            if (promise == null) {
                return;
            }
            promise.resolve(dValueOf);
        }
    }

    public final void v(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("trackId", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("isMute: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("trackId");
        com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar = this.a;
        live.hms.video.media.tracks.i iVarS = eVar.s(string, hVar == null ? null : hVar.n());
        if (iVarS != null) {
            boolean zH = iVarS.h();
            if (promise == null) {
                return;
            }
            promise.resolve(Boolean.valueOf(zH));
            return;
        }
        com.reactnativehmssdk.e eVar2 = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar2 = this.a;
        live.hms.video.media.tracks.i iVarS2 = eVar2.s(string, hVar2 != null ? hVar2.n() : null);
        if (iVarS2 == null) {
            if (promise == null) {
                return;
            }
            promise.reject("101", "NOT_FOUND");
        } else {
            boolean zH2 = iVarS2.h();
            if (promise == null) {
                return;
            }
            promise.resolve(Boolean.valueOf(zH2));
        }
    }

    public final void w(ReadableMap readableMap, Promise promise) {
        kotlin.u.d.l.e(readableMap, Labels.Device.DATA);
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("trackId", "String")});
        if (strU != null) {
            String strL = kotlin.u.d.l.l("isPlaybackAllowed: ", strU);
            this.h.o(strL);
            C(promise, strL);
            return;
        }
        String string = readableMap.getString("trackId");
        com.reactnativehmssdk.e eVar = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar = this.a;
        live.hms.video.media.tracks.f fVarM = eVar.m(string, hVar == null ? null : hVar.n());
        com.reactnativehmssdk.e eVar2 = com.reactnativehmssdk.e.a;
        live.hms.video.e.h hVar2 = this.a;
        live.hms.video.media.tracks.g gVarO = eVar2.o(string, hVar2 != null ? hVar2.n() : null);
        if (fVarM != null) {
            boolean zR = fVarM.r();
            if (promise == null) {
                return;
            }
            promise.resolve(Boolean.valueOf(zR));
            return;
        }
        if (gVarO == null) {
            if (promise == null) {
                return;
            }
            promise.reject("101", "NOT_FOUND");
        } else {
            boolean z = gVarO.z();
            if (promise == null) {
                return;
            }
            promise.resolve(Boolean.valueOf(z));
        }
    }

    public final void x(Promise promise) {
        if (promise == null) {
            return;
        }
        live.hms.video.e.h hVar = this.a;
        promise.resolve(hVar == null ? null : Boolean.valueOf(hVar.p()));
    }

    public final void y(ReadableMap readableMap) {
        kotlin.u.d.l.e(readableMap, "credentials");
        if (this.f) {
            this.h.k("PREVIEW_IS_IN_PROGRESS");
            return;
        }
        String strU = com.reactnativehmssdk.e.a.u(readableMap, new kotlin.k[]{new kotlin.k<>("username", "String"), new kotlin.k<>("authToken", "String")});
        if (strU == null) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new h(com.reactnativehmssdk.e.a.k(readableMap), null), 3, null);
        } else {
            this.h.o(kotlin.u.d.l.l("join: ", strU));
        }
    }
}
