package live.hms.video.f;

import androidx.recyclerview.widget.RecyclerView;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import kotlin.NoWhenBranchMatchedException;
import kotlin.m;
import kotlin.q;
import kotlin.t.j.a.f;
import kotlin.t.j.a.k;
import kotlin.u.c.l;
import kotlin.u.c.p;
import kotlin.u.d.g;
import kotlinx.coroutines.w;
import live.hms.video.error.HMSException;
import live.hms.video.sdk.models.enums.RetrySchedulerState;
import live.hms.video.transport.models.TransportFailureCategory;
import live.hms.video.transport.models.TransportState;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: RetryScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final a f = new a(null);
    private final live.hms.video.b.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p<TransportState, HMSException, q> f6313b;
    private final HashMap<TransportFailureCategory, w<Long>> c;
    private final ArrayList<ScheduledFuture<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RetrySchedulerState f6314e;

    /* JADX INFO: compiled from: RetryScheduler.kt */
    public static final class a {

        /* JADX INFO: renamed from: live.hms.video.f.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RetryScheduler.kt */
        public /* synthetic */ class C0377a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[TransportFailureCategory.values().length];
                iArr[TransportFailureCategory.SignalDisconnect.ordinal()] = 1;
                iArr[TransportFailureCategory.ConnectFailed.ordinal()] = 2;
                iArr[TransportFailureCategory.JoinAPIFailed.ordinal()] = 3;
                a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long b(TransportFailureCategory transportFailureCategory) {
            int iC = kotlin.w.c.a.c(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
            int i = C0377a.a[transportFailureCategory.ordinal()];
            if (i == 1 || i == 2) {
                return 1000L;
            }
            if (i != 3) {
                return 0L;
            }
            return ((long) iC) + 2000;
        }
    }

    /* JADX INFO: compiled from: RetryScheduler.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TransportFailureCategory.values().length];
            iArr[TransportFailureCategory.SignalDisconnect.ordinal()] = 1;
            iArr[TransportFailureCategory.PublishIceConnectionFailed.ordinal()] = 2;
            iArr[TransportFailureCategory.SubscribeIceConnectionFailed.ordinal()] = 3;
            iArr[TransportFailureCategory.ConnectFailed.ordinal()] = 4;
            iArr[TransportFailureCategory.JoinAPIFailed.ordinal()] = 5;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: RetryScheduler.kt */
    @f(c = "live.hms.video.transport.RetryScheduler", f = "RetryScheduler.kt", l = {121, 144, 223}, m = "schedule")
    static final class c extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6315b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6316e;
        Object f;
        Object g;
        Object h;
        boolean i;
        long j;
        long k;
        int l;
        int m;
        int n;
        /* synthetic */ Object o;
        int q;

        c(kotlin.t.d<? super c> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= RecyclerView.UNDEFINED_DURATION;
            return d.this.e(null, null, false, null, 0L, 0L, false, this);
        }
    }

    /* JADX INFO: renamed from: live.hms.video.f.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RetryScheduler.kt */
    @f(c = "live.hms.video.transport.RetryScheduler$schedule$future$1", f = "RetryScheduler.kt", l = {195, 213}, m = "invokeSuspend")
    static final class C0378d extends k implements l<kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6317b;
        final /* synthetic */ l<kotlin.t.d<? super Boolean>, Object> c;
        final /* synthetic */ TransportFailureCategory d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6318e;
        final /* synthetic */ long f;
        final /* synthetic */ boolean g;
        final /* synthetic */ HMSException h;
        final /* synthetic */ long i;
        final /* synthetic */ w<q> j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0378d(l<? super kotlin.t.d<? super Boolean>, ? extends Object> lVar, TransportFailureCategory transportFailureCategory, d dVar, long j, boolean z, HMSException hMSException, long j2, w<q> wVar, kotlin.t.d<? super C0378d> dVar2) {
            super(1, dVar2);
            this.c = lVar;
            this.d = transportFailureCategory;
            this.f6318e = dVar;
            this.f = j;
            this.g = z;
            this.h = hMSException;
            this.i = j2;
            this.j = wVar;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlin.t.d<? super q> dVar) {
            return ((C0378d) create(dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(kotlin.t.d<?> dVar) {
            return new C0378d(this.c, this.d, this.f6318e, this.f, this.g, this.h, this.i, this.j, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean zBooleanValue;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6317b;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            m.b(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            m.b(obj);
                        }
                        this.j.E(q.a);
                        return q.a;
                    }
                    m.b(obj);
                    l<kotlin.t.d<? super Boolean>, Object> lVar = this.c;
                    this.f6317b = 1;
                    obj = lVar.invoke(this);
                    if (obj == objD) {
                        return objD;
                    }
                    zBooleanValue = ((Boolean) obj).booleanValue();
                } catch (Exception e2) {
                    this.j.D(e2);
                }
            } catch (Exception e3) {
                HMSLogger.a.p("RetryScheduler", '[' + this.d + "] Un-caught exception " + e3 + " in retry-task, initiating retry", e3);
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                Object objRemove = this.f6318e.c.remove(this.d);
                kotlin.u.d.l.c(objRemove);
                ((w) objRemove).E(kotlin.t.j.a.b.d(this.f));
                if (this.g) {
                    this.f6318e.f6313b.l(TransportState.Joined, null);
                }
                HMSLogger.a.e("RetryScheduler", "schedule: [" + this.d + "] [failedRetryCount=" + this.f + "] Recovered ♻️");
            } else {
                d dVar = this.f6318e;
                TransportFailureCategory transportFailureCategory = this.d;
                HMSException hMSException = this.h;
                boolean z = this.g;
                l<kotlin.t.d<? super Boolean>, Object> lVar2 = this.c;
                long j = this.i;
                long j2 = this.f;
                this.f6317b = 2;
                if (dVar.e(transportFailureCategory, hMSException, z, lVar2, j, j2, false, this) == objD) {
                    return objD;
                }
            }
            this.j.E(q.a);
            return q.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(live.hms.video.b.c cVar, p<? super TransportState, ? super HMSException, q> pVar) {
        kotlin.u.d.l.e(cVar, "analyticsEventsService");
        kotlin.u.d.l.e(pVar, "onStateChange");
        this.a = cVar;
        this.f6313b = pVar;
        this.c = new HashMap<>();
        this.d = new ArrayList<>();
        this.f6314e = RetrySchedulerState.PREVIEW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x012e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0140 A[LOOP:0: B:36:0x012c->B:40:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x019f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01a0 -> B:50:0x01ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(live.hms.video.transport.models.TransportFailureCategory r30, live.hms.video.error.HMSException r31, boolean r32, kotlin.u.c.l<? super kotlin.t.d<? super java.lang.Boolean>, ? extends java.lang.Object> r33, long r34, long r36, boolean r38, kotlin.t.d<? super kotlin.q> r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: live.hms.video.f.d.e(live.hms.video.transport.models.TransportFailureCategory, live.hms.video.error.HMSException, boolean, kotlin.u.c.l, long, long, boolean, kotlin.t.d):java.lang.Object");
    }

    private final void h(HMSException hMSException, TransportFailureCategory transportFailureCategory) {
        Object objE;
        int i = b.a[transportFailureCategory.ordinal()];
        if (i == 1) {
            objE = live.hms.video.b.b.a.e(hMSException, this.f6314e);
        } else if (i == 2) {
            objE = live.hms.video.b.b.a.l(hMSException);
        } else if (i == 3) {
            objE = live.hms.video.b.b.a.o(hMSException);
        } else if (i == 4) {
            objE = live.hms.video.b.b.a.c(hMSException, this.f6314e);
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            objE = q.a;
        }
        if (objE instanceof live.hms.video.b.a) {
            live.hms.video.b.c cVar = this.a;
            cVar.f((live.hms.video.b.a) objE);
            cVar.d();
        }
    }

    public final void d() {
        Iterator<ScheduledFuture<?>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
        this.d.clear();
    }

    public final Object f(TransportFailureCategory transportFailureCategory, HMSException hMSException, boolean z, l<? super kotlin.t.d<? super Boolean>, ? extends Object> lVar, long j, kotlin.t.d<? super q> dVar) throws Throwable {
        Object objE = e(transportFailureCategory, hMSException, z, lVar, j, System.currentTimeMillis(), true, dVar);
        return objE == kotlin.coroutines.intrinsics.c.d() ? objE : q.a;
    }

    public final void i(RetrySchedulerState retrySchedulerState) {
        kotlin.u.d.l.e(retrySchedulerState, "<set-?>");
        this.f6314e = retrySchedulerState;
    }
}
