package kotlin.w;

import java.util.Random;

/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends c {
    @Override // kotlin.w.c
    public int b() {
        return d().nextInt();
    }

    @Override // kotlin.w.c
    public int c(int i) {
        return d().nextInt(i);
    }

    public abstract Random d();
}
