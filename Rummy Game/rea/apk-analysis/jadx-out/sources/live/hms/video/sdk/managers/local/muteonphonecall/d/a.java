package live.hms.video.sdk.managers.local.muteonphonecall.d;

import kotlin.t.j.a.f;
import kotlin.t.j.a.k;
import kotlin.u.c.p;
import kotlin.u.d.l;
import kotlin.u.d.m;
import kotlinx.coroutines.channels.i;
import kotlinx.coroutines.channels.o;
import kotlinx.coroutines.channels.q;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.j;
import kotlinx.coroutines.o0;
import live.hms.video.audio.AudioChangeEvent;
import live.hms.video.audio.HMSAudioManager;

/* JADX INFO: compiled from: HmsAudioMangerFlowHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HmsAudioMangerFlowHelper.kt */
    @f(c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.HmsAudioMangerFlowHelperKt$audioFocusFlow$1", f = "HmsAudioMangerFlowHelper.kt", l = {44}, m = "invokeSuspend")
    static final class C0384a extends k implements p<q<? super d>, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6366b;
        private /* synthetic */ Object c;
        final /* synthetic */ HMSAudioManager d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.b.c f6367e;

        /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.d.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HmsAudioMangerFlowHelper.kt */
        static final class C0385a extends m implements kotlin.u.c.a<kotlin.q> {
            final /* synthetic */ HMSAudioManager a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f6368b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0385a(HMSAudioManager hMSAudioManager, b bVar) {
                super(0);
                this.a = hMSAudioManager;
                this.f6368b = bVar;
            }

            public final void a() {
                this.a.i(this.f6368b);
            }

            @Override // kotlin.u.c.a
            public /* bridge */ /* synthetic */ kotlin.q c() {
                a();
                return kotlin.q.a;
            }
        }

        /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.d.a$a$b */
        /* JADX INFO: compiled from: HmsAudioMangerFlowHelper.kt */
        public static final class b implements live.hms.video.audio.a {
            final /* synthetic */ q<d> a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ live.hms.video.b.c f6369b;

            /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.d.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HmsAudioMangerFlowHelper.kt */
            public /* synthetic */ class C0386a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[AudioChangeEvent.values().length];
                    iArr[AudioChangeEvent.AUDIOFOCUS_GAIN.ordinal()] = 1;
                    iArr[AudioChangeEvent.AUDIOFOCUS_LOSS_TRANSIENT.ordinal()] = 2;
                    a = iArr;
                }
            }

            /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.d.a$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HmsAudioMangerFlowHelper.kt */
            @f(c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.HmsAudioMangerFlowHelperKt$audioFocusFlow$1$focusChangeTransformer$1$onAudioFocusChange$1", f = "HmsAudioMangerFlowHelper.kt", l = {}, m = "invokeSuspend")
            static final class C0387b extends k implements p<o0, kotlin.t.d<? super kotlin.q>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f6370b;
                final /* synthetic */ live.hms.video.b.c c;
                final /* synthetic */ String d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0387b(live.hms.video.b.c cVar, String str, kotlin.t.d<? super C0387b> dVar) {
                    super(2, dVar);
                    this.c = cVar;
                    this.d = str;
                }

                @Override // kotlin.u.c.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                    return ((C0387b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
                }

                @Override // kotlin.t.j.a.a
                public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                    return new C0387b(this.c, this.d, dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    kotlin.coroutines.intrinsics.c.d();
                    if (this.f6370b != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                    live.hms.video.b.c cVar = this.c;
                    cVar.f(live.hms.video.b.b.a.f(this.d));
                    cVar.d();
                    return kotlin.q.a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(q<? super d> qVar, live.hms.video.b.c cVar) {
                this.a = qVar;
                this.f6369b = cVar;
            }

            @Override // live.hms.video.audio.a
            public void a(AudioChangeEvent audioChangeEvent) {
                String strName;
                l.e(audioChangeEvent, "event");
                int i = C0386a.a[audioChangeEvent.ordinal()];
                if (i == 1) {
                    i.b(this.a, d.b.a);
                    strName = "true";
                } else if (i != 2) {
                    strName = audioChangeEvent.name();
                } else {
                    i.b(this.a, d.a.a);
                    strName = "false";
                }
                j.d(live.hms.video.utils.j.a, null, null, new C0387b(this.f6369b, strName, null), 3, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0384a(HMSAudioManager hMSAudioManager, live.hms.video.b.c cVar, kotlin.t.d<? super C0384a> dVar) {
            super(2, dVar);
            this.d = hMSAudioManager;
            this.f6367e = cVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(q<? super d> qVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((C0384a) create(qVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            C0384a c0384a = new C0384a(this.d, this.f6367e, dVar);
            c0384a.c = obj;
            return c0384a;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6366b;
            if (i == 0) {
                kotlin.m.b(obj);
                q qVar = (q) this.c;
                b bVar = new b(qVar, this.f6367e);
                this.d.d(bVar);
                C0385a c0385a = new C0385a(this.d, bVar);
                this.f6366b = 1;
                if (o.a(qVar, c0385a, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    public static final kotlinx.coroutines.flow.e<d> a(HMSAudioManager hMSAudioManager, live.hms.video.b.c cVar) {
        l.e(hMSAudioManager, "<this>");
        l.e(cVar, "analyticsEventsService");
        return g.c(new C0384a(hMSAudioManager, cVar, null));
    }
}
