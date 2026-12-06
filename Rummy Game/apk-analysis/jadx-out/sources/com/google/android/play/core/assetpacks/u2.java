package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class u2 implements com.google.android.play.core.tasks.b {
    static final com.google.android.play.core.tasks.b a = new u2();

    private u2() {
    }

    @Override // com.google.android.play.core.tasks.b
    public final void onFailure(Exception exc) {
        v2.f4368e.e(String.format("Could not sync active asset packs. %s", exc), new Object[0]);
    }
}
