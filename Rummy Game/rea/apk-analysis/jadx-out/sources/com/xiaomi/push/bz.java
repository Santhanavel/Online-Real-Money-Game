package com.xiaomi.push;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class bz extends bt {
    public bz() {
        a("PING", (String) null);
        a("0");
        a(0);
    }

    @Override // com.xiaomi.push.bt
    /* JADX INFO: renamed from: a */
    ByteBuffer mo217a(ByteBuffer byteBuffer) {
        return m220a().length == 0 ? byteBuffer : super.mo217a(byteBuffer);
    }

    @Override // com.xiaomi.push.bt
    public int c() {
        if (m220a().length == 0) {
            return 0;
        }
        return super.c();
    }
}
