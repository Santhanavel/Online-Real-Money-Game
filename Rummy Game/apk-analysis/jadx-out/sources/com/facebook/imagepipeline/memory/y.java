package com.facebook.imagepipeline.memory;

/* JADX INFO: compiled from: NoOpPoolStatsTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements e0 {
    private static y a;

    private y() {
    }

    public static synchronized y h() {
        if (a == null) {
            a = new y();
        }
        return a;
    }

    @Override // com.facebook.imagepipeline.memory.e0
    public void a(int i) {
    }

    @Override // com.facebook.imagepipeline.memory.e0
    public void b(int i) {
    }

    @Override // com.facebook.imagepipeline.memory.e0
    public void c(BasePool basePool) {
    }

    @Override // com.facebook.imagepipeline.memory.e0
    public void d() {
    }

    @Override // com.facebook.imagepipeline.memory.e0
    public void e(int i) {
    }

    @Override // com.facebook.imagepipeline.memory.e0
    public void f() {
    }

    @Override // com.facebook.imagepipeline.memory.e0
    public void g(int i) {
    }
}
