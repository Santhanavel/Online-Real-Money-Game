package com.bumptech.glide.o;

import android.content.Context;
import com.bumptech.glide.p.k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: AndroidResourceSignature.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.bumptech.glide.load.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2393b;
    private final com.bumptech.glide.load.c c;

    private a(int i, com.bumptech.glide.load.c cVar) {
        this.f2393b = i;
        this.c = cVar;
    }

    public static com.bumptech.glide.load.c c(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        this.c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f2393b).array());
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2393b == aVar.f2393b && this.c.equals(aVar.c);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return k.o(this.c, this.f2393b);
    }
}
