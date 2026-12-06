package com.google.android.play.core.internal;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class g1 implements s0 {
    private final FileChannel a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4381b;
    private final long c;

    public g1(FileChannel fileChannel, long j, long j2) {
        this.a = fileChannel;
        this.f4381b = j;
        this.c = j2;
    }

    @Override // com.google.android.play.core.internal.s0
    public final long a() {
        return this.c;
    }

    @Override // com.google.android.play.core.internal.s0
    public final void a(MessageDigest[] messageDigestArr, long j, int i) throws IOException {
        MappedByteBuffer map = this.a.map(FileChannel.MapMode.READ_ONLY, this.f4381b + j, i);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }
}
