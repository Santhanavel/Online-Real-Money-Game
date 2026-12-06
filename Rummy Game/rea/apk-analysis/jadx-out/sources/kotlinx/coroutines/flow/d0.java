package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes3.dex */
final class d0 implements c0 {
    @Override // kotlinx.coroutines.flow.c0
    public e<SharingCommand> a(g0<Integer> g0Var) {
        return g.o(SharingCommand.START);
    }

    public String toString() {
        return "SharingStarted.Eagerly";
    }
}
