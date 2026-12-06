package live.hms.video.g;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.m;
import kotlin.q;
import kotlin.t.d;
import kotlin.t.j.a.f;
import kotlin.t.j.a.k;
import kotlin.u.c.p;
import kotlin.u.d.l;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import live.hms.video.database.EventsDatabase;

/* JADX INFO: compiled from: OfflineAnalyticsManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private live.hms.video.database.a a;

    /* JADX INFO: renamed from: live.hms.video.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OfflineAnalyticsManager.kt */
    @f(c = "live.hms.video.viewModels.OfflineAnalyticsManager$flushExistingLogs$1", f = "OfflineAnalyticsManager.kt", l = {40, 42, 44}, m = "invokeSuspend")
    static final class C0379a extends k implements p<o0, d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6319b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6320e;
        Object f;
        Object g;
        int h;
        final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0379a(String str, d<? super C0379a> dVar) {
            super(2, dVar);
            this.j = str;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, d<? super q> dVar) {
            return ((C0379a) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final d<q> create(Object obj, d<?> dVar) {
            return a.this.new C0379a(this.j, dVar);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0088  */
        /* JADX WARN: Code duplicated, block: B:21:0x00a9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:27:0x00d2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d3 -> B:29:0x00d4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d8 -> B:31:0x00dc). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.t.j.a.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: live.hms.video.g.a.C0379a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: OfflineAnalyticsManager.kt */
    @f(c = "live.hms.video.viewModels.OfflineAnalyticsManager", f = "OfflineAnalyticsManager.kt", l = {21}, m = "flushLog")
    static final class b extends kotlin.t.j.a.d {
        /* synthetic */ Object a;
        int c;

        b(d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return a.this.d(null, this);
        }
    }

    /* JADX INFO: compiled from: OfflineAnalyticsManager.kt */
    @f(c = "live.hms.video.viewModels.OfflineAnalyticsManager$persistLog$1", f = "OfflineAnalyticsManager.kt", l = {29}, m = "invokeSuspend")
    static final class c extends k implements p<o0, d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6322b;
        final /* synthetic */ live.hms.video.database.d.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(live.hms.video.database.d.a aVar, d<? super c> dVar) {
            super(2, dVar);
            this.d = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, d<? super q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final d<q> create(Object obj, d<?> dVar) {
            return a.this.new c(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6322b;
            if (i == 0) {
                m.b(obj);
                live.hms.video.database.a aVar = a.this.a;
                live.hms.video.database.d.a aVar2 = this.d;
                this.f6322b = 1;
                if (aVar.e(aVar2, this) == objD) {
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

    public a(Context context) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        this.a = new live.hms.video.database.a(EventsDatabase.n.a(context).C());
    }

    public final Object b(String str, d<? super q> dVar) {
        Object objB = this.a.b(str, dVar);
        return objB == kotlin.coroutines.intrinsics.c.d() ? objB : q.a;
    }

    public final void c(Context context) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        j.d(p0.a(d1.b()), null, null, new C0379a(live.hms.video.utils.l.a.c(context), null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(live.hms.video.database.d.a aVar, d<? super Boolean> dVar) {
        b bVar;
        boolean zBooleanValue;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i = bVar.c;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                bVar.c = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objC = bVar.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = bVar.c;
        try {
            if (i2 == 0) {
                m.b(objC);
                live.hms.video.database.a aVar2 = this.a;
                bVar.c = 1;
                objC = aVar2.c(aVar, bVar);
                if (objC == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(objC);
            }
            zBooleanValue = ((Boolean) objC).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        return kotlin.t.j.a.b.a(zBooleanValue);
    }

    public final void e(live.hms.video.database.d.a aVar) {
        l.e(aVar, "analyticsEntityModel");
        j.d(p0.a(d1.b()), null, null, new c(aVar, null), 3, null);
    }
}
