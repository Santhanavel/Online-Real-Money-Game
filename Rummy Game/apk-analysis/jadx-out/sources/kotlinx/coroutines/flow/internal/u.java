package kotlinx.coroutines.flow.internal;

import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.p<Integer, kotlin.t.g.b, Integer> {
        final /* synthetic */ s<?> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s<?> sVar) {
            super(2);
            this.a = sVar;
        }

        public final Integer a(int i, kotlin.t.g.b bVar) {
            kotlin.t.g.c<?> key = bVar.getKey();
            kotlin.t.g.b bVar2 = this.a.f5942b.get(key);
            if (key != z1.Q) {
                return Integer.valueOf(bVar != bVar2 ? RecyclerView.UNDEFINED_DURATION : i + 1);
            }
            z1 z1Var = (z1) bVar2;
            z1 z1VarB = u.b((z1) bVar, z1Var);
            if (z1VarB == z1Var) {
                if (z1Var != null) {
                    i++;
                }
                return Integer.valueOf(i);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + z1VarB + ", expected child of " + z1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ Integer l(Integer num, kotlin.t.g.b bVar) {
            return a(num.intValue(), bVar);
        }
    }

    public static final void a(s<?> sVar, kotlin.t.g gVar) {
        if (((Number) gVar.fold(0, new a(sVar))).intValue() == sVar.c) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + sVar.f5942b + ",\n\t\tbut emission happened in " + gVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final z1 b(z1 z1Var, z1 z1Var2) {
        while (z1Var != null) {
            if (z1Var == z1Var2 || !(z1Var instanceof c0)) {
                return z1Var;
            }
            z1Var = ((c0) z1Var).Q0();
        }
        return null;
    }
}
