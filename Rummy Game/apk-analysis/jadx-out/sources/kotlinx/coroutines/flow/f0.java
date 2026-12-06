package kotlinx.coroutines.flow;

import java.util.List;
import kotlinx.coroutines.y0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes3.dex */
final class f0 implements c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5907b;
    private final long c;

    /* JADX INFO: compiled from: SharingStarted.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {178, 180, 182, 183, 185}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.q<f<? super SharingCommand>, Integer, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5908b;
        private /* synthetic */ Object c;
        /* synthetic */ int d;

        a(kotlin.t.d<? super a> dVar) {
            super(3, dVar);
        }

        public final Object a(f<? super SharingCommand> fVar, int i, kotlin.t.d<? super kotlin.q> dVar) {
            a aVar = f0.this.new a(dVar);
            aVar.c = fVar;
            aVar.d = i;
            return aVar.invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.u.c.q
        public /* bridge */ /* synthetic */ Object e(f<? super SharingCommand> fVar, Integer num, kotlin.t.d<? super kotlin.q> dVar) {
            return a(fVar, num.intValue(), dVar);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x008d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            SharingCommand sharingCommand;
            long j;
            SharingCommand sharingCommand2;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5908b;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        fVar = (f) this.c;
                        kotlin.m.b(obj);
                        if (f0.this.c > 0) {
                            sharingCommand = SharingCommand.STOP;
                            this.c = fVar;
                            this.f5908b = 3;
                            if (fVar.b(sharingCommand, this) == objD) {
                                return objD;
                            }
                            j = f0.this.c;
                            this.c = fVar;
                            this.f5908b = 4;
                            if (y0.a(j, this) == objD) {
                                return objD;
                            }
                        }
                    } else if (i == 3) {
                        fVar = (f) this.c;
                        kotlin.m.b(obj);
                        j = f0.this.c;
                        this.c = fVar;
                        this.f5908b = 4;
                        if (y0.a(j, this) == objD) {
                            return objD;
                        }
                    } else if (i == 4) {
                        fVar = (f) this.c;
                        kotlin.m.b(obj);
                    } else if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                    this.c = null;
                    this.f5908b = 5;
                    if (fVar.b(sharingCommand2, this) == objD) {
                        return objD;
                    }
                }
                kotlin.m.b(obj);
            } else {
                kotlin.m.b(obj);
                fVar = (f) this.c;
                if (this.d > 0) {
                    SharingCommand sharingCommand3 = SharingCommand.START;
                    this.f5908b = 1;
                    if (fVar.b(sharingCommand3, this) == objD) {
                        return objD;
                    }
                } else {
                    long j2 = f0.this.f5907b;
                    this.c = fVar;
                    this.f5908b = 2;
                    if (y0.a(j2, this) == objD) {
                        return objD;
                    }
                    if (f0.this.c > 0) {
                        sharingCommand = SharingCommand.STOP;
                        this.c = fVar;
                        this.f5908b = 3;
                        if (fVar.b(sharingCommand, this) == objD) {
                            return objD;
                        }
                        j = f0.this.c;
                        this.c = fVar;
                        this.f5908b = 4;
                        if (y0.a(j, this) == objD) {
                            return objD;
                        }
                    }
                    sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                    this.c = null;
                    this.f5908b = 5;
                    if (fVar.b(sharingCommand2, this) == objD) {
                        return objD;
                    }
                }
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SharingStarted.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", l = {}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<SharingCommand, kotlin.t.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5910b;
        /* synthetic */ Object c;

        b(kotlin.t.d<? super b> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(SharingCommand sharingCommand, kotlin.t.d<? super Boolean> dVar) {
            return ((b) create(sharingCommand, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            b bVar = new b(dVar);
            bVar.c = obj;
            return bVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f5910b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            return kotlin.t.j.a.b.a(((SharingCommand) this.c) != SharingCommand.START);
        }
    }

    public f0(long j, long j2) {
        this.f5907b = j;
        this.c = j2;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("stopTimeout(" + this.f5907b + " ms) cannot be negative").toString());
        }
        if (this.c >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + this.c + " ms) cannot be negative").toString());
    }

    @Override // kotlinx.coroutines.flow.c0
    public e<SharingCommand> a(g0<Integer> g0Var) {
        return g.h(g.i(g.A(g0Var, new a(null)), new b(null)));
    }

    public boolean equals(Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.f5907b == f0Var.f5907b && this.c == f0Var.c) {
                return true;
            }
        }
        return false;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return (defpackage.d.a(this.f5907b) * 31) + defpackage.d.a(this.c);
    }

    public String toString() {
        List listC = kotlin.collections.n.c(2);
        if (this.f5907b > 0) {
            listC.add("stopTimeout=" + this.f5907b + "ms");
        }
        if (this.c < Long.MAX_VALUE) {
            listC.add("replayExpiration=" + this.c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + kotlin.collections.w.M(kotlin.collections.n.a(listC), null, null, null, 0, null, null, 63, null) + ')';
    }
}
