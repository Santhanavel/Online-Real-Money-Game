package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
final class e implements kotlin.y.d<kotlin.x.f> {
    private final CharSequence a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5846b;
    private final int c;
    private final kotlin.u.c.p<CharSequence, Integer, kotlin.k<Integer, Integer>> d;

    /* JADX INFO: compiled from: Strings.kt */
    public static final class a implements Iterator<kotlin.x.f>, kotlin.u.d.c0.a {
        private int a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5847b;
        private int c;
        private kotlin.x.f d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5848e;

        a() {
            int iF = kotlin.x.i.f(e.this.f5846b, 0, e.this.a.length());
            this.f5847b = iF;
            this.c = iF;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:17:0x0098  */
        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        private final void a() {
            kotlin.k kVar;
            if (this.c < 0) {
                this.a = 0;
                this.d = null;
                return;
            }
            if (e.this.c > 0) {
                int i = this.f5848e + 1;
                this.f5848e = i;
                if (i >= e.this.c) {
                    this.d = new kotlin.x.f(this.f5847b, q.L(e.this.a));
                    this.c = -1;
                } else if (this.c > e.this.a.length() && (kVar = (kotlin.k) e.this.d.l(e.this.a, Integer.valueOf(this.c))) != null) {
                    int iIntValue = ((Number) kVar.a()).intValue();
                    int iIntValue2 = ((Number) kVar.b()).intValue();
                    this.d = kotlin.x.i.i(this.f5847b, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.f5847b = i2;
                    this.c = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new kotlin.x.f(this.f5847b, q.L(e.this.a));
                    this.c = -1;
                }
            } else if (this.c > e.this.a.length()) {
                this.d = new kotlin.x.f(this.f5847b, q.L(e.this.a));
                this.c = -1;
            } else {
                int iIntValue3 = ((Number) kVar.a()).intValue();
                int iIntValue4 = ((Number) kVar.b()).intValue();
                this.d = kotlin.x.i.i(this.f5847b, iIntValue3);
                int i3 = iIntValue3 + iIntValue4;
                this.f5847b = i3;
                this.c = i3 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public kotlin.x.f next() {
            if (this.a == -1) {
                a();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            kotlin.x.f fVar = this.d;
            if (fVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            this.d = null;
            this.a = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(CharSequence charSequence, int i, int i2, kotlin.u.c.p<? super CharSequence, ? super Integer, kotlin.k<Integer, Integer>> pVar) {
        kotlin.u.d.l.e(charSequence, "input");
        kotlin.u.d.l.e(pVar, "getNextMatch");
        this.a = charSequence;
        this.f5846b = i;
        this.c = i2;
        this.d = pVar;
    }

    @Override // kotlin.y.d
    public Iterator<kotlin.x.f> iterator() {
        return new a();
    }
}
