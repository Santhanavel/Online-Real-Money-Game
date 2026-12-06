package kotlin.x;

import java.util.NoSuchElementException;
import kotlin.collections.l;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends l {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5858b;
    private boolean c;
    private int d;

    public b(char c, char c2, int i) {
        this.a = i;
        this.f5858b = c2;
        boolean z = true;
        int iG = kotlin.u.d.l.g(c, c2);
        if (i <= 0 ? iG < 0 : iG > 0) {
            z = false;
        }
        this.c = z;
        this.d = z ? c : this.f5858b;
    }

    @Override // kotlin.collections.l
    public char a() {
        int i = this.d;
        if (i != this.f5858b) {
            this.d = this.a + i;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }
}
