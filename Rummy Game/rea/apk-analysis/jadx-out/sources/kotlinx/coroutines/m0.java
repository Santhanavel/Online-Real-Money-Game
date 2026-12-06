package kotlinx.coroutines;

import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@IgnoreJRERequirement
public final class m0 extends kotlin.t.a implements w2<String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6028b = new a(null);
    private final long a;

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public static final class a implements kotlin.t.g.c<m0> {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public m0(long j) {
        super(f6028b);
        this.a = j;
    }

    public final long N() {
        return this.a;
    }

    @Override // kotlinx.coroutines.w2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void z(kotlin.t.g gVar, String str) {
        Thread.currentThread().setName(str);
    }

    @Override // kotlinx.coroutines.w2
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public String J(kotlin.t.g gVar) {
        String strN;
        n0 n0Var = (n0) gVar.get(n0.f6029b);
        String str = "coroutine";
        if (n0Var != null && (strN = n0Var.N()) != null) {
            str = strN;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        int iW = kotlin.text.q.W(name, " @", 0, false, 6, null);
        if (iW < 0) {
            iW = name.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + iW + 10);
        String strSubstring = name.substring(0, iW);
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append(" @");
        sb.append(str);
        sb.append('#');
        sb.append(N());
        String string = sb.toString();
        kotlin.u.d.l.d(string, "StringBuilder(capacity).…builderAction).toString()");
        threadCurrentThread.setName(string);
        return name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m0) && this.a == ((m0) obj).a;
    }

    public int hashCode() {
        return defpackage.d.a(this.a);
    }

    public String toString() {
        return "CoroutineId(" + this.a + ')';
    }
}
