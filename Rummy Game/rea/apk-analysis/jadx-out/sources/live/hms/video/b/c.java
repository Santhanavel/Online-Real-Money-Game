package live.hms.video.b;

import android.annotation.SuppressLint;
import android.content.Context;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import kotlin.m;
import kotlin.q;
import kotlin.t.j.a.k;
import kotlin.u.c.p;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import live.hms.video.sdk.models.enums.HMSAnalyticsEventLevel;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.l;

/* JADX INFO: compiled from: AnalyticsEventsService.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HMSAnalyticsEventLevel f6143b;
    private final live.hms.video.g.a c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6144e;
    private String f;
    private final ArrayList<e> g;
    private final Deque<live.hms.video.b.a> h;

    /* JADX INFO: compiled from: AnalyticsEventsService.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.events.AnalyticsEventsService$flush$1$1", f = "AnalyticsEventsService.kt", l = {117}, m = "invokeSuspend")
    static final class a extends k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6145b;
        final /* synthetic */ live.hms.video.database.d.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(live.hms.video.database.d.a aVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return c.this.new a(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6145b;
            if (i == 0) {
                m.b(obj);
                live.hms.video.g.a aVar = c.this.c;
                live.hms.video.database.d.a aVar2 = this.d;
                this.f6145b = 1;
                obj = aVar.d(aVar2, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            if (((Boolean) obj).booleanValue() && (!c.this.h.isEmpty())) {
                c.this.h.removeFirst();
            } else {
                c.this.c.e(this.d);
            }
            return q.a;
        }
    }

    /* JADX INFO: compiled from: AnalyticsEventsService.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.events.AnalyticsEventsService$flush$2$2", f = "AnalyticsEventsService.kt", l = {134}, m = "invokeSuspend")
    static final class b extends k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6146b;
        final /* synthetic */ live.hms.video.b.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(live.hms.video.b.a aVar, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.d = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return c.this.new b(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6146b;
            if (i == 0) {
                m.b(obj);
                live.hms.video.g.a aVar = c.this.c;
                l lVar = l.a;
                live.hms.video.b.a aVar2 = this.d;
                kotlin.u.d.l.d(aVar2, "event");
                String strE = lVar.e(aVar2);
                this.f6146b = 1;
                if (aVar.b(strE, this) == objD) {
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

    public c(Context context, HMSAnalyticsEventLevel hMSAnalyticsEventLevel) {
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        kotlin.u.d.l.e(hMSAnalyticsEventLevel, "level");
        this.a = context;
        this.f6143b = hMSAnalyticsEventLevel;
        this.c = new live.hms.video.g.a(context);
        this.d = "";
        this.f6144e = "";
        this.f = "";
        e();
        this.g = new ArrayList<>();
        this.h = new LinkedList();
    }

    private final void e() {
        this.c.c(this.a);
    }

    public final boolean c(e eVar) {
        kotlin.u.d.l.e(eVar, "transport");
        return this.g.add(eVar);
    }

    @SuppressLint({"HardwareIds"})
    public final synchronized void d() {
        if (this.h.isEmpty()) {
            return;
        }
        if (this.g.isEmpty()) {
            HMSLogger.a.o("AnalyticsEventsService", "No valid signalling api found to flush analytics, trying to send via REST API");
            live.hms.video.b.a aVarPeekFirst = this.h.peekFirst();
            if (aVarPeekFirst != null) {
                long jD = aVarPeekFirst.d();
                l lVar = l.a;
                kotlin.u.d.l.d(aVarPeekFirst, "event");
                j.d(p0.a(d1.b()), null, null, new a(new live.hms.video.database.d.a(jD, lVar.e(aVarPeekFirst), l.a.c(this.a), null, aVarPeekFirst.c(), aVarPeekFirst.b(), this.d, this.f, this.f6144e, 8, null), null), 3, null);
            }
        } else {
            HMSLogger.a("AnalyticsEventsService", "Sending analytics via websocket");
            synchronized (this.h) {
                while (!this.h.isEmpty()) {
                    live.hms.video.b.a aVarRemoveFirst = this.h.removeFirst();
                    for (e eVar : this.g) {
                        kotlin.u.d.l.d(aVarRemoveFirst, "event");
                        eVar.t(aVarRemoveFirst);
                    }
                    j.d(p0.a(d1.b()), null, null, new b(aVarRemoveFirst, null), 3, null);
                }
                q qVar = q.a;
            }
        }
    }

    public final synchronized c f(live.hms.video.b.a aVar) {
        kotlin.u.d.l.e(aVar, "event");
        if (aVar.a().ordinal() <= this.f6143b.ordinal()) {
            HMSLogger.a("AnalyticsEventsService", aVar + " queued");
            this.h.addLast(aVar);
            if (this.h.size() > 100) {
                HMSLogger.a("AnalyticsEventsService", "Max buffer size reached, removing " + this.h.removeFirst() + " to accommodate new events");
            }
        }
        return this;
    }

    public final boolean g(e eVar) {
        kotlin.u.d.l.e(eVar, "transport");
        return this.g.remove(eVar);
    }

    public final void h(String str, String str2, String str3) {
        if (str != null) {
            this.f6144e = str;
        }
        if (str2 != null) {
            this.d = str2;
        }
        if (str3 == null) {
            return;
        }
        this.f = str3;
    }
}
