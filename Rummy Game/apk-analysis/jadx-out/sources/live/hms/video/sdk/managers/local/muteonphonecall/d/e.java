package live.hms.video.sdk.managers.local.muteonphonecall.d;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.m;
import kotlin.q;
import kotlin.t.j.a.k;
import kotlin.u.c.l;
import kotlin.u.c.p;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import live.hms.video.sdk.managers.local.muteonphonecall.PeersMuteState;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;

/* JADX INFO: compiled from: PhoneMutingUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f6371b;
    private PeersMuteState c;

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a implements kotlinx.coroutines.flow.e<d> {
        final /* synthetic */ kotlinx.coroutines.flow.e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.a f6372b;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.d.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        public static final class C0388a<T> implements f {
            final /* synthetic */ f a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.u.c.a f6373b;

            /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.d.e$a$a$a, reason: collision with other inner class name */
            @kotlin.t.j.a.f(c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.PhoneMutingUseCase$execute$$inlined$filter$1$2", f = "PhoneMutingUseCase.kt", l = {224}, m = "emit")
            public static final class C0389a extends kotlin.t.j.a.d {
                /* synthetic */ Object a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f6374b;

                public C0389a(kotlin.t.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.f6374b |= RecyclerView.UNDEFINED_DURATION;
                    return C0388a.this.b(null, this);
                }
            }

            public C0388a(f fVar, kotlin.u.c.a aVar) {
                this.a = fVar;
                this.f6373b = aVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            public final Object b(Object obj, kotlin.t.d dVar) throws Throwable {
                C0389a c0389a;
                if (dVar instanceof C0389a) {
                    c0389a = (C0389a) dVar;
                    int i = c0389a.f6374b;
                    if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                        c0389a.f6374b = i - RecyclerView.UNDEFINED_DURATION;
                    } else {
                        c0389a = new C0389a(dVar);
                    }
                } else {
                    c0389a = new C0389a(dVar);
                }
                Object obj2 = c0389a.a;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i2 = c0389a.f6374b;
                if (i2 == 0) {
                    m.b(obj2);
                    f fVar = this.a;
                    if (((Boolean) this.f6373b.c()).booleanValue()) {
                        c0389a.f6374b = 1;
                        if (fVar.b(obj, c0389a) == objD) {
                            return objD;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m.b(obj2);
                }
                return q.a;
            }
        }

        public a(kotlinx.coroutines.flow.e eVar, kotlin.u.c.a aVar) {
            this.a = eVar;
            this.f6372b = aVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super d> fVar, kotlin.t.d dVar) {
            Object objA = this.a.a(new C0388a(fVar, this.f6372b), dVar);
            return objA == kotlin.coroutines.intrinsics.c.d() ? objA : q.a;
        }
    }

    /* JADX INFO: compiled from: PhoneMutingUseCase.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.PhoneMutingUseCase$execute$2", f = "PhoneMutingUseCase.kt", l = {}, m = "invokeSuspend")
    static final class b extends k implements p<d, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6375b;
        /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.sdk.managers.local.muteonphonecall.d.b f6376e;
        final /* synthetic */ c f;
        final /* synthetic */ l<HMSRoomUpdate, q> g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(live.hms.video.sdk.managers.local.muteonphonecall.d.b bVar, c cVar, l<? super HMSRoomUpdate, q> lVar, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.f6376e = bVar;
            this.f = cVar;
            this.g = lVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(d dVar, kotlin.t.d<? super q> dVar2) {
            return ((b) create(dVar, dVar2)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            b bVar = e.this.new b(this.f6376e, this.f, this.g, dVar);
            bVar.c = obj;
            return bVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6375b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(obj);
            d dVar = (d) this.c;
            if (kotlin.u.d.l.a(dVar, d.a.a)) {
                e.this.a = this.f6376e.d();
                e.this.f6371b = this.f6376e.a();
                e.this.c = this.f.a();
                this.f6376e.b(false);
                this.f6376e.c(false);
                this.f.b(PeersMuteState.PEERS_MUTE, false);
                this.g.invoke(HMSRoomUpdate.ROOM_MUTED);
            } else if (kotlin.u.d.l.a(dVar, d.b.a)) {
                Boolean bool = e.this.a;
                if (bool != null) {
                    this.f6376e.b(bool.booleanValue());
                }
                Boolean bool2 = e.this.f6371b;
                if (bool2 != null) {
                    this.f6376e.c(bool2.booleanValue());
                }
                PeersMuteState peersMuteState = e.this.c;
                if (peersMuteState != null) {
                    this.f.b(peersMuteState, true);
                }
                this.g.invoke(HMSRoomUpdate.ROOM_UNMUTED);
            }
            return q.a;
        }
    }

    public final kotlinx.coroutines.flow.e<d> g(live.hms.video.sdk.managers.local.muteonphonecall.d.b bVar, c cVar, kotlin.u.c.a<Boolean> aVar, kotlinx.coroutines.flow.e<? extends d> eVar, l<? super HMSRoomUpdate, q> lVar) {
        kotlin.u.d.l.e(bVar, "localMc");
        kotlin.u.d.l.e(cVar, "peerMc");
        kotlin.u.d.l.e(aVar, "enabled");
        kotlin.u.d.l.e(eVar, "audioFocusFlow");
        kotlin.u.d.l.e(lVar, "fireRoomMuteUpdate");
        return g.u(new a(g.h(eVar), aVar), new b(bVar, cVar, lVar, null));
    }
}
