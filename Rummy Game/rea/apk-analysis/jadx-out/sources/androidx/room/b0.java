package androidx.room;

import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Callable;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public static final a a = new a(null);

    /* JADX INFO: compiled from: CoroutinesRoom.kt */
    public static final class a {

        /* JADX INFO: renamed from: androidx.room.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutinesRoom.kt */
        @kotlin.t.j.a.f(c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", f = "CoroutinesRoom.kt", l = {}, m = "invokeSuspend")
        static final class C0071a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f1568b;
            final /* synthetic */ kotlinx.coroutines.n c;
            final /* synthetic */ kotlin.t.e d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Callable f1569e;
            final /* synthetic */ CancellationSignal f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0071a(kotlinx.coroutines.n nVar, kotlin.t.d dVar, kotlin.t.e eVar, Callable callable, CancellationSignal cancellationSignal) {
                super(2, dVar);
                this.c = nVar;
                this.d = eVar;
                this.f1569e = callable;
                this.f = cancellationSignal;
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                kotlin.u.d.l.e(dVar, "completion");
                return new C0071a(this.c, dVar, this.d, this.f1569e, this.f);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.c.d();
                if (this.f1568b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
                try {
                    Object objCall = this.f1569e.call();
                    kotlinx.coroutines.n nVar = this.c;
                    kotlin.l.a aVar = kotlin.l.a;
                    kotlin.l.a(objCall);
                    nVar.resumeWith(objCall);
                } catch (Throwable th) {
                    kotlinx.coroutines.n nVar2 = this.c;
                    kotlin.l.a aVar2 = kotlin.l.a;
                    Object objA = kotlin.m.a(th);
                    kotlin.l.a(objA);
                    nVar2.resumeWith(objA);
                }
                return kotlin.q.a;
            }

            @Override // kotlin.u.c.p
            public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                return ((C0071a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }
        }

        /* JADX INFO: compiled from: CoroutinesRoom.kt */
        static final class b extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, kotlin.q> {
            final /* synthetic */ z1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CancellationSignal f1570b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(z1 z1Var, kotlin.t.e eVar, Callable callable, CancellationSignal cancellationSignal) {
                super(1);
                this.a = z1Var;
                this.f1570b = cancellationSignal;
            }

            public final void a(Throwable th) {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f1570b.cancel();
                }
                z1.a.a(this.a, null, 1, null);
            }

            @Override // kotlin.u.c.l
            public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
                a(th);
                return kotlin.q.a;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [R] */
        /* JADX INFO: compiled from: CoroutinesRoom.kt */
        @kotlin.t.j.a.f(c = "androidx.room.CoroutinesRoom$Companion$execute$2", f = "CoroutinesRoom.kt", l = {}, m = "invokeSuspend")
        static final class c<R> extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super R>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f1571b;
            final /* synthetic */ Callable c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Callable callable, kotlin.t.d dVar) {
                super(2, dVar);
                this.c = callable;
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                kotlin.u.d.l.e(dVar, "completion");
                return new c(this.c, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.c.d();
                if (this.f1571b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
                return this.c.call();
            }

            @Override // kotlin.u.c.p
            public final Object l(kotlinx.coroutines.o0 o0Var, Object obj) {
                return ((c) create(o0Var, (kotlin.t.d) obj)).invokeSuspend(kotlin.q.a);
            }
        }

        private a() {
        }

        public final <R> Object a(RoomDatabase roomDatabase, boolean z, CancellationSignal cancellationSignal, Callable<R> callable, kotlin.t.d<? super R> dVar) {
            kotlin.t.e eVarB;
            if (roomDatabase.t() && roomDatabase.n()) {
                return callable.call();
            }
            y0 y0Var = (y0) dVar.getContext().get(y0.f1617b);
            if (y0Var == null || (eVarB = y0Var.d()) == null) {
                eVarB = z ? c0.b(roomDatabase) : c0.a(roomDatabase);
            }
            kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(kotlin.coroutines.intrinsics.b.c(dVar), 1);
            oVar.z();
            oVar.i(new b(kotlinx.coroutines.j.d(s1.a, eVarB, null, new C0071a(oVar, null, eVarB, callable, cancellationSignal), 2, null), eVarB, callable, cancellationSignal));
            Object objV = oVar.v();
            if (objV == kotlin.coroutines.intrinsics.c.d()) {
                kotlin.t.j.a.h.c(dVar);
            }
            return objV;
        }

        public final <R> Object b(RoomDatabase roomDatabase, boolean z, Callable<R> callable, kotlin.t.d<? super R> dVar) {
            kotlin.t.e eVarB;
            if (roomDatabase.t() && roomDatabase.n()) {
                return callable.call();
            }
            y0 y0Var = (y0) dVar.getContext().get(y0.f1617b);
            if (y0Var == null || (eVarB = y0Var.d()) == null) {
                eVarB = z ? c0.b(roomDatabase) : c0.a(roomDatabase);
            }
            return kotlinx.coroutines.h.g(eVarB, new c(callable, null), dVar);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public static final <R> Object a(RoomDatabase roomDatabase, boolean z, CancellationSignal cancellationSignal, Callable<R> callable, kotlin.t.d<? super R> dVar) {
        return a.a(roomDatabase, z, cancellationSignal, callable, dVar);
    }

    public static final <R> Object b(RoomDatabase roomDatabase, boolean z, Callable<R> callable, kotlin.t.d<? super R> dVar) {
        return a.b(roomDatabase, z, callable, dVar);
    }
}
