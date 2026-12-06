package kotlin.x;

import kotlin.collections.l;

/* JADX INFO: compiled from: Progressions.kt */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Iterable<Character>, kotlin.u.d.c0.a {
    private final char a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f5857b;
    private final int c;

    public a(char c, char c2, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.a = c;
        this.f5857b = (char) kotlin.internal.c.b(c, c2, i);
        this.c = i;
    }

    public final char a() {
        return this.a;
    }

    public final char b() {
        return this.f5857b;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public l iterator() {
        return new b(this.a, this.f5857b, this.c);
    }
}
