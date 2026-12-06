package kotlin.x;

import java.util.NoSuchElementException;
import kotlin.collections.c0;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends c0 {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5860b;
    private boolean c;
    private int d;

    public e(int i, int i2, int i3) {
        this.a = i3;
        this.f5860b = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.c = z;
        this.d = z ? i : this.f5860b;
    }

    @Override // kotlin.collections.c0
    public int a() {
        int i = this.d;
        if (i != this.f5860b) {
            this.d = this.a + i;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }
}
