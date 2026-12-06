package live.hms.video.signal.d;

import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.g0;
import kotlin.m;
import kotlin.q;
import kotlin.u.c.p;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w;
import kotlinx.coroutines.y;
import live.hms.video.connection.models.HMSSessionDescription;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.signal.HMSSignalMethod;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.o;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSONRpcSignal.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends live.hms.video.signal.d.a implements live.hms.video.signal.a {
    private final live.hms.video.signal.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6478b;
    private w<Boolean> c;
    private w<Boolean> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i0 f6479e;
    private final HashMap<String, a> f;
    private final ArrayList<live.hms.video.connection.models.c> g;
    private boolean h;
    private boolean i;

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    private static final class a {
        private final w<String> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f6480b;
        private final HMSSignalMethod c;

        public a(w<String> wVar, String str, HMSSignalMethod hMSSignalMethod) {
            kotlin.u.d.l.e(wVar, "deferred");
            kotlin.u.d.l.e(str, "message");
            kotlin.u.d.l.e(hMSSignalMethod, "method");
            this.a = wVar;
            this.f6480b = str;
            this.c = hMSSignalMethod;
        }

        public final w<String> a() {
            return this.a;
        }

        public final HMSSignalMethod b() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f6480b, aVar.f6480b) && this.c == aVar.c;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.f6480b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Callback(deferred=" + this.a + ", message=" + this.f6480b + ", method=" + this.c + ')';
        }
    }

    /* JADX INFO: renamed from: live.hms.video.signal.d.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    public /* synthetic */ class C0391b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSSignalMethod.values().length];
            iArr[HMSSignalMethod.TRICKLE.ordinal()] = 1;
            iArr[HMSSignalMethod.OFFER.ordinal()] = 2;
            iArr[HMSSignalMethod.SERVER_ERROR.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal", f = "JSONRpcSignal.kt", l = {90}, m = "call")
    static final class c<T> extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6481b;
        Object c;
        /* synthetic */ Object d;
        int f;

        c(kotlin.t.d<? super c> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= RecyclerView.UNDEFINED_DURATION;
            return b.this.C(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal", f = "JSONRpcSignal.kt", l = {219}, m = "endRoom")
    static final class d extends kotlin.t.j.a.d {
        /* synthetic */ Object a;
        int c;

        d(kotlin.t.d<? super d> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return b.this.f(null, false, this);
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal", f = "JSONRpcSignal.kt", l = {146}, m = "join")
    static final class e extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6484b;
        int d;

        e(kotlin.t.d<? super e> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6484b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return b.this.q(null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal$onMessage$1", f = "JSONRpcSignal.kt", l = {}, m = "invokeSuspend")
    static final class f extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6485b;
        final /* synthetic */ JsonObject d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(JsonObject jsonObject, kotlin.t.d<? super f> dVar) {
            super(2, dVar);
            this.d = jsonObject;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((f) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return b.this.new f(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6485b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(obj);
            live.hms.video.signal.b bVarD = b.this.D();
            JsonObject jsonObject = this.d;
            kotlin.u.d.l.d(jsonObject, "response");
            bVarD.a(jsonObject);
            return q.a;
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal$onMessage$2", f = "JSONRpcSignal.kt", l = {}, m = "invokeSuspend")
    static final class g extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6486b;
        final /* synthetic */ JsonObject d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(JsonObject jsonObject, kotlin.t.d<? super g> dVar) {
            super(2, dVar);
            this.d = jsonObject;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((g) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return b.this.new g(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6486b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(obj);
            live.hms.video.signal.b bVarD = b.this.D();
            JsonObject jsonObject = this.d;
            kotlin.u.d.l.d(jsonObject, "response");
            bVarD.a(jsonObject);
            return q.a;
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal$onMessage$3", f = "JSONRpcSignal.kt", l = {}, m = "invokeSuspend")
    static final class h extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6487b;
        final /* synthetic */ live.hms.video.signal.d.c.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(live.hms.video.signal.d.c.a aVar, kotlin.t.d<? super h> dVar) {
            super(2, dVar);
            this.d = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((h) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return b.this.new h(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6487b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(obj);
            b.this.D().c(((live.hms.video.signal.d.c.a.v) this.d).a());
            return q.a;
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal$onMessage$4", f = "JSONRpcSignal.kt", l = {407}, m = "invokeSuspend")
    static final class i extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6488b;
        final /* synthetic */ live.hms.video.signal.d.c.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(live.hms.video.signal.d.c.a aVar, kotlin.t.d<? super i> dVar) {
            super(2, dVar);
            this.d = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((i) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return b.this.new i(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6488b;
            if (i == 0) {
                m.b(obj);
                live.hms.video.signal.b bVarD = b.this.D();
                HMSSessionDescription hMSSessionDescriptionA = ((live.hms.video.signal.d.c.a.i) this.d).a();
                this.f6488b = 1;
                if (bVarD.e(hMSSessionDescriptionA, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            return q.a;
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal$onMessage$5", f = "JSONRpcSignal.kt", l = {}, m = "invokeSuspend")
    static final class j extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6489b;
        final /* synthetic */ live.hms.video.signal.d.c.a c;
        final /* synthetic */ b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ HMSSignalMethod f6490e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(live.hms.video.signal.d.c.a aVar, b bVar, HMSSignalMethod hMSSignalMethod, kotlin.t.d<? super j> dVar) {
            super(2, dVar);
            this.c = aVar;
            this.d = bVar;
            this.f6490e = hMSSignalMethod;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((j) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return new j(this.c, this.d, this.f6490e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6489b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(obj);
            this.d.D().b(ErrorFactory.e.f(ErrorFactory.e.a, ((live.hms.video.signal.d.c.a.j) this.c).a(), this.f6490e.toErrorAction(), ((live.hms.video.signal.d.c.a.j) this.c).b(), null, null, 24, null));
            return q.a;
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal", f = "JSONRpcSignal.kt", l = {129}, m = "open")
    static final class k extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6491b;
        /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6492e;

        k(kotlin.t.d<? super k> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f6492e |= RecyclerView.UNDEFINED_DURATION;
            return b.this.r(null, this);
        }
    }

    /* JADX INFO: compiled from: JSONRpcSignal.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.signal.jsonrpc.JSONRpcSignal", f = "JSONRpcSignal.kt", l = {258}, m = "stopRtmpAndRecording")
    static final class l extends kotlin.t.j.a.d {
        /* synthetic */ Object a;
        int c;

        l(kotlin.t.d<? super l> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return b.this.d(this);
        }
    }

    public b(live.hms.video.signal.b bVar) {
        kotlin.u.d.l.e(bVar, "observer");
        this.a = bVar;
        this.c = y.b(null, 1, null);
        this.d = y.b(null, 1, null);
        this.f = new HashMap<>();
        this.g = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    public final <T> Object C(HMSSignalMethod hMSSignalMethod, live.hms.video.signal.d.c.a aVar, Class<T> cls, kotlin.t.d<? super T> dVar) throws Throwable {
        c cVar;
        b bVar;
        String str;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i2 = cVar.f;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                cVar.f = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object obj = cVar.d;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = cVar.f;
        try {
            if (i3 == 0) {
                m.b(obj);
                String strB = o.a.b();
                w wVarB = y.b(null, 1, null);
                String strD = new live.hms.video.signal.d.c.b(strB, hMSSignalMethod, aVar).d();
                this.f.put(strB, new a(wVarB, strD, hMSSignalMethod));
                try {
                    HMSLogger.a.n("JsonRPCSignal", "Sending ws message: [size=" + strD.length() + "] " + strD);
                    F(this.f6479e, strD);
                    cVar.a = this;
                    cVar.f6481b = cls;
                    cVar.c = strB;
                    cVar.f = 1;
                    Object objS = wVarB.s(cVar);
                    if (objS == objD) {
                        return objD;
                    }
                    bVar = this;
                    obj = objS;
                    str = strB;
                } catch (UninitializedPropertyAccessException unused) {
                    throw ErrorFactory.a.f(ErrorFactory.a.a, ErrorFactory.Action.NONE, "Websocket was either not initialized or not connected", null, null, 12, null);
                } catch (Throwable th) {
                    th = th;
                    aVar = this;
                    hMSSignalMethod = strB;
                    aVar.f.remove(hMSSignalMethod);
                    throw th;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) cVar.c;
                cls = (Class) cVar.f6481b;
                bVar = (b) cVar.a;
                try {
                    m.b(obj);
                } catch (UninitializedPropertyAccessException unused2) {
                    throw ErrorFactory.a.f(ErrorFactory.a.a, ErrorFactory.Action.NONE, "Websocket was either not initialized or not connected", null, null, 12, null);
                }
            }
            bVar.f.remove(str);
            Object objFromJson = live.hms.video.utils.h.a.a().fromJson((String) obj, (Class<Object>) cls);
            bVar.f.remove(str);
            return objFromJson;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void E(HMSSignalMethod hMSSignalMethod, live.hms.video.signal.d.c.a aVar) {
        String strD = new live.hms.video.signal.d.c.b(hMSSignalMethod, aVar).d();
        HMSLogger.a.n("JsonRPCSignal", "Sending ws message: [size=" + strD.length() + "] " + strD);
        F(this.f6479e, strD);
    }

    private final void F(i0 i0Var, String str) {
        if (i0Var == null) {
            return;
        }
        i0Var.b(str);
    }

    @Override // live.hms.video.signal.d.a, okhttp3.j0
    public void A(i0 i0Var, f0 f0Var) {
        kotlin.u.d.l.e(i0Var, "webSocket");
        kotlin.u.d.l.e(f0Var, "response");
        super.A(i0Var, f0Var);
        this.c.E(Boolean.TRUE);
    }

    public live.hms.video.signal.b D() {
        return this.a;
    }

    public void G(live.hms.video.connection.models.c cVar) {
        kotlin.u.d.l.e(cVar, "trickle");
        if (this.h) {
            E(HMSSignalMethod.TRICKLE, live.hms.video.signal.d.c.a.v.d.a(cVar));
        } else {
            this.g.add(cVar);
        }
    }

    @Override // live.hms.video.signal.a
    public Object a(live.hms.video.sdk.models.c cVar, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.HLS_STOP, new live.hms.video.signal.d.c.a.f(cVar == null ? null : cVar.b()), JSONObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object b(live.hms.video.media.tracks.i iVar, String str, boolean z, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.TRACK_UPDATE_REQUEST, new live.hms.video.signal.d.c.a.u(str, iVar.e(), iVar.d().a(), z), JsonObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object c(String str, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.PEER_UPDATE, new live.hms.video.signal.d.c.a.k(str, null, null, 4, null), JSONObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.signal.a
    public Object d(kotlin.t.d<? super q> dVar) throws Throwable {
        l lVar;
        if (dVar instanceof l) {
            lVar = (l) dVar;
            int i2 = lVar.c;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                lVar.c = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                lVar = new l(dVar);
            }
        } else {
            lVar = new l(dVar);
        }
        Object objC = lVar.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = lVar.c;
        if (i3 == 0) {
            m.b(objC);
            HMSSignalMethod hMSSignalMethod = HMSSignalMethod.RTMP_STOP;
            live.hms.video.signal.d.c.a.p pVar = new live.hms.video.signal.d.c.a.p(null, 1, null);
            lVar.c = 1;
            objC = C(hMSSignalMethod, pVar, JSONObject.class, lVar);
            if (objC == objD) {
                return objD;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(objC);
        }
        HMSLogger.a("JsonRPCSignal", kotlin.u.d.l.l("Result was ", (JSONObject) objC));
        return q.a;
    }

    @Override // live.hms.video.signal.a
    public Object e(boolean z, HMSTrackType hMSTrackType, String str, List<String> list, String str2, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.CHANGE_TRACK_MUTE_STATE_REQUEST, new live.hms.video.signal.d.c.a.t(null, list, hMSTrackType, str, z), JsonObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.signal.a
    public Object f(String str, boolean z, kotlin.t.d<? super Boolean> dVar) throws Throwable {
        d dVar2;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i2 = dVar2.c;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                dVar2.c = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = dVar2.c;
        if (i3 == 0) {
            m.b(obj);
            HMSSignalMethod hMSSignalMethod = HMSSignalMethod.END_ROOM;
            live.hms.video.signal.d.c.a.c cVar = new live.hms.video.signal.d.c.a.c(z, str);
            dVar2.c = 1;
            if (C(hMSSignalMethod, cVar, JsonObject.class, dVar2) == objD) {
                return objD;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(obj);
        }
        return kotlin.t.j.a.b.a(true);
    }

    @Override // live.hms.video.signal.a
    public Object g(kotlin.t.d<? super q> dVar) {
        this.i = true;
        if (!this.f6478b) {
            return q.a;
        }
        E(HMSSignalMethod.LEAVE, new live.hms.video.signal.d.c.a.h("1.0"));
        Object objN = n(dVar);
        return objN == kotlin.coroutines.intrinsics.c.d() ? objN : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object h(live.hms.video.sdk.models.m mVar, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.RTMP_START, new live.hms.video.signal.d.c.a.o(mVar.a(), mVar.d(), mVar.b(), mVar.c(), null, 16, null), JSONObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object i(live.hms.video.sdk.models.c cVar, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.HLS_START, new live.hms.video.signal.d.c.a.e(cVar.b(), cVar.a()), JSONObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public boolean isConnected() {
        return this.f6478b;
    }

    @Override // live.hms.video.signal.a
    public Object j(String str, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.PEER_UPDATE, new live.hms.video.signal.d.c.a.k(null, str, null, 4, null), JSONObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object k(String str, String str2, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.ROLE_CHANGE, new live.hms.video.signal.d.c.a.m(str, str2), JsonObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object l(live.hms.video.signal.d.c.a aVar, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.BROADCAST, aVar, JsonObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public void m(HMSSessionDescription hMSSessionDescription) {
        kotlin.u.d.l.e(hMSSessionDescription, "answer");
        E(HMSSignalMethod.ANSWER, new live.hms.video.signal.d.c.a.C0392a(hMSSessionDescription));
    }

    @Override // live.hms.video.signal.a
    public Object n(kotlin.t.d<? super q> dVar) {
        if (this.f6479e == null || !isConnected()) {
            HMSLogger.a.o("JsonRPCSignal", "close: Socket not yet initialized, ignoring `close()` call");
            return q.a;
        }
        HMSLogger.a("JsonRPCSignal", "close: closing socket");
        i0 i0Var = this.f6479e;
        Boolean boolA = i0Var == null ? null : kotlin.t.j.a.b.a(i0Var.f(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA, "Closing"));
        return boolA == kotlin.coroutines.intrinsics.c.d() ? boolA : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object o(String str, boolean z, String str2, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.ROLE_CHANGE_REQUEST, new live.hms.video.signal.d.c.a.n(str, z, str2), JsonObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.signal.a
    public Object p(HMSSessionDescription hMSSessionDescription, List<live.hms.video.sdk.models.k.z> list, kotlin.t.d<? super HMSSessionDescription> dVar) {
        HashMap map = new HashMap();
        for (live.hms.video.sdk.models.k.z zVar : list) {
            if (kotlin.text.q.G(hMSSessionDescription.a(), zVar.c(), false, 2, null)) {
                map.put(zVar.c(), zVar);
            }
        }
        return C(HMSSignalMethod.OFFER, new live.hms.video.signal.d.c.a.r(hMSSessionDescription, map), HMSSessionDescription.class, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // live.hms.video.signal.a
    public Object q(String str, String str2, boolean z, HMSSessionDescription hMSSessionDescription, kotlin.t.d<? super HMSSessionDescription> dVar) throws Throwable {
        e eVar;
        b bVar;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i2 = eVar.d;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                eVar.d = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        Object objC = eVar.f6484b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = eVar.d;
        if (i3 == 0) {
            m.b(objC);
            live.hms.video.signal.d.c.a.g gVar = new live.hms.video.signal.d.c.a.g(str, str2, hMSSessionDescription, false, z, 8, null);
            HMSSignalMethod hMSSignalMethod = HMSSignalMethod.JOIN;
            eVar.a = this;
            eVar.d = 1;
            objC = C(hMSSignalMethod, gVar, HMSSessionDescription.class, eVar);
            if (objC == objD) {
                return objD;
            }
            bVar = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) eVar.a;
            m.b(objC);
        }
        HMSSessionDescription hMSSessionDescription2 = (HMSSessionDescription) objC;
        bVar.h = true;
        Iterator<T> it = bVar.g.iterator();
        while (it.hasNext()) {
            bVar.G((live.hms.video.connection.models.c) it.next());
        }
        bVar.g.clear();
        return hMSSessionDescription2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.signal.a
    public Object r(String str, kotlin.t.d<? super q> dVar) throws Throwable {
        k kVar;
        b bVar;
        if (dVar instanceof k) {
            kVar = (k) dVar;
            int i2 = kVar.f6492e;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                kVar.f6492e = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                kVar = new k(dVar);
            }
        } else {
            kVar = new k(dVar);
        }
        Object obj = kVar.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = kVar.f6492e;
        if (i3 == 0) {
            m.b(obj);
            HMSLogger.a("JsonRPCSignal", "open: Connecting WebSocket to endpoint=" + str + " ⏰");
            if (this.c.H()) {
                this.c = y.b(null, 1, null);
            }
            this.f6479e = live.hms.video.c.h.a.e(str, this);
            w<Boolean> wVar = this.c;
            kVar.a = this;
            kVar.f6491b = str;
            kVar.f6492e = 1;
            if (wVar.s(kVar) == objD) {
                return objD;
            }
            bVar = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) kVar.f6491b;
            bVar = (b) kVar.a;
            m.b(obj);
        }
        bVar.f6478b = true;
        HMSLogger.a("JsonRPCSignal", "open: WebSocket connected to endpoint=" + str + " ✅");
        return q.a;
    }

    @Override // live.hms.video.signal.a
    public Object s(String str, String str2, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objC = C(HMSSignalMethod.PEER_LEAVE_REQUEST, new live.hms.video.signal.d.c.a.l(str, str2), JsonObject.class, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : q.a;
    }

    @Override // live.hms.video.b.e
    public void t(live.hms.video.b.a aVar) {
        kotlin.u.d.l.e(aVar, "event");
        E(HMSSignalMethod.ANALYTICS, live.hms.video.signal.d.c.a.d.f6496e.a(aVar));
    }

    @Override // live.hms.video.signal.a
    public void u(List<live.hms.video.sdk.models.k.z> list) {
        kotlin.u.d.l.e(list, "tracks");
        HashMap map = new HashMap();
        for (live.hms.video.sdk.models.k.z zVar : list) {
            map.put(zVar.c(), zVar);
        }
        E(HMSSignalMethod.TRACK_UPDATE, new live.hms.video.signal.d.c.a.s(map, null, 2, null));
    }

    @Override // live.hms.video.signal.d.a, okhttp3.j0
    public void v(i0 i0Var, int i2, String str) {
        kotlin.u.d.l.e(i0Var, "webSocket");
        kotlin.u.d.l.e(str, "reason");
        super.v(i0Var, i2, str);
        this.i = false;
        this.f6478b = false;
    }

    @Override // live.hms.video.signal.d.a, okhttp3.j0
    public void x(i0 i0Var, Throwable th, f0 f0Var) {
        d0 d0VarH;
        kotlin.u.d.l.e(i0Var, "webSocket");
        kotlin.u.d.l.e(th, "t");
        this.f6478b = false;
        if (this.d.a()) {
            this.d.D(th);
        }
        x xVarL = null;
        this.d = y.b(null, 1, null);
        if (this.i) {
            this.i = false;
            return;
        }
        super.x(i0Var, th, f0Var);
        ErrorFactory.d dVar = ErrorFactory.d.a;
        ErrorFactory.Action action = ErrorFactory.Action.NONE;
        String message = th.getMessage();
        if (message == null) {
            message = "WebSocket Disconnected";
        }
        HMSException hMSExceptionB = ErrorFactory.d.b(dVar, action, message, th, null, 8, null);
        if (f0Var != null && (f0Var.g() == 401 || f0Var.g() == 403)) {
            ErrorFactory.b bVar = ErrorFactory.b.a;
            int iG = f0Var.g();
            ErrorFactory.Action action2 = ErrorFactory.Action.INIT;
            kotlin.k[] kVarArr = new kotlin.k[3];
            i0 i0Var2 = this.f6479e;
            if (i0Var2 != null && (d0VarH = i0Var2.H()) != null) {
                xVarL = d0VarH.l();
            }
            kVarArr[0] = kotlin.o.a("endpoint", String.valueOf(xVarL));
            kVarArr[1] = kotlin.o.a("response_code", Integer.valueOf(f0Var.g()));
            kVarArr[2] = kotlin.o.a("response", f0Var.toString());
            hMSExceptionB = bVar.c(iG, action2, "Token Not Authorized", th, g0.e(kVarArr));
        }
        if (this.c.H()) {
            D().d(hMSExceptionB);
        } else {
            this.c.D(hMSExceptionB);
        }
    }

    @Override // live.hms.video.signal.d.a, okhttp3.j0
    public void y(i0 i0Var, String str) {
        kotlin.u.d.l.e(i0Var, "webSocket");
        kotlin.u.d.l.e(str, "text");
        super.y(i0Var, str);
        JsonObject jsonObject = (JsonObject) live.hms.video.utils.h.a.a().fromJson(str, JsonObject.class);
        if (jsonObject.has("id")) {
            String asString = jsonObject.get("id").getAsString();
            if (!this.f.containsKey(asString)) {
                kotlinx.coroutines.j.d(live.hms.video.utils.j.a, live.hms.video.utils.f.a("JsonRPCSignal"), null, new f(jsonObject, null), 2, null);
                return;
            }
            a aVarRemove = this.f.remove(asString);
            kotlin.u.d.l.c(aVarRemove);
            kotlin.u.d.l.d(aVarRemove, "callbacks.remove(id)!!");
            a aVar = aVarRemove;
            if (jsonObject.has("result")) {
                w<String> wVarA = aVar.a();
                String string = jsonObject.get("result").toString();
                kotlin.u.d.l.d(string, "response.get(\"result\").toString()");
                wVarA.E(string);
                return;
            }
            HMSLogger.b("JsonRPCSignal", "Server Side Error: [size=" + str.length() + "] " + str);
            JsonObject asJsonObject = jsonObject.getAsJsonObject("error");
            ErrorFactory.e eVar = ErrorFactory.e.a;
            int asInt = asJsonObject.get("code").getAsInt();
            ErrorFactory.Action errorAction = aVar.b().toErrorAction();
            String asString2 = asJsonObject.get("message").getAsString();
            kotlin.u.d.l.d(asString2, "error.get(\"message\").asString");
            aVar.a().D(ErrorFactory.e.f(eVar, asInt, errorAction, asString2, null, null, 24, null));
            return;
        }
        if (!jsonObject.has("method")) {
            HMSLogger.a.o("JsonRPCSignal", kotlin.u.d.l.l("WebSocket message has no `method` or `id` field, message=", jsonObject));
            return;
        }
        String asString3 = jsonObject.get("method").getAsString();
        if (kotlin.u.d.l.a(asString3, "on-policy-change") && !this.d.H()) {
            this.d.E(Boolean.TRUE);
        }
        HMSSignalMethod.a aVar2 = HMSSignalMethod.Companion;
        kotlin.u.d.l.d(asString3, "methodStr");
        HMSSignalMethod hMSSignalMethodA = aVar2.a(asString3);
        if (hMSSignalMethodA == HMSSignalMethod.SDK_NOTIFICATION) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, live.hms.video.utils.f.a("JsonRPCSignal"), null, new g(jsonObject, null), 2, null);
            return;
        }
        live.hms.video.signal.d.c.a.b bVar = live.hms.video.signal.d.c.a.a;
        JsonObject asJsonObject2 = jsonObject.get("params").getAsJsonObject();
        kotlin.u.d.l.d(asJsonObject2, "response.get(\"params\").asJsonObject");
        live.hms.video.signal.d.c.a aVarA = bVar.a(hMSSignalMethodA, asJsonObject2);
        if (aVarA instanceof live.hms.video.signal.d.c.a.w) {
            HMSLogger.a.o("JsonRPCSignal", kotlin.u.d.l.l("Ignoring unsupported notification: ", jsonObject.get("params")));
            return;
        }
        HMSLogger.a.n("JsonRPCSignal", "[method=" + hMSSignalMethodA + "] Received params=" + aVarA);
        int i2 = C0391b.a[hMSSignalMethodA.ordinal()];
        if (i2 == 1) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new h(aVarA, null), 3, null);
            return;
        }
        if (i2 == 2) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new i(aVarA, null), 3, null);
            return;
        }
        if (i2 == 3) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new j(aVarA, this, hMSSignalMethodA, null), 3, null);
            return;
        }
        HMSLogger.a.o("JsonRPCSignal", "Received unknown " + hMSSignalMethodA + " message from server, [size=" + str.length() + "] " + str);
    }
}
