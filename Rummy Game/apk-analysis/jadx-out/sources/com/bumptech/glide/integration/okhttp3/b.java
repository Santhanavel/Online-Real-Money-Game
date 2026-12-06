package com.bumptech.glide.integration.okhttp3;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.p.j;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.d0;
import okhttp3.f;
import okhttp3.f0;
import okhttp3.g;
import okhttp3.g0;

/* JADX INFO: compiled from: OkHttpStreamFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d<InputStream>, g {
    private final f.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.j.g f2183b;
    private InputStream c;
    private g0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d.a<? super InputStream> f2184e;
    private volatile f f;

    public b(f.a aVar, com.bumptech.glide.load.j.g gVar) {
        this.a = aVar;
        this.f2183b = gVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        try {
            if (this.c != null) {
                this.c.close();
            }
        } catch (IOException unused) {
        }
        g0 g0Var = this.d;
        if (g0Var != null) {
            g0Var.close();
        }
        this.f2184e = null;
    }

    @Override // okhttp3.g
    public void c(f fVar, f0 f0Var) {
        this.d = f0Var.a();
        if (!f0Var.y()) {
            this.f2184e.c(new HttpException(f0Var.z(), f0Var.g()));
            return;
        }
        g0 g0Var = this.d;
        j.d(g0Var);
        InputStream inputStreamB = com.bumptech.glide.p.c.b(this.d.a(), g0Var.f());
        this.c = inputStreamB;
        this.f2184e.d(inputStreamB);
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        f fVar = this.f;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // okhttp3.g
    public void d(f fVar, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f2184e.c(iOException);
    }

    @Override // com.bumptech.glide.load.data.d
    public DataSource e() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(Priority priority, d.a<? super InputStream> aVar) {
        d0.a aVar2 = new d0.a();
        aVar2.l(this.f2183b.h());
        for (Map.Entry<String, String> entry : this.f2183b.e().entrySet()) {
            aVar2.a(entry.getKey(), entry.getValue());
        }
        d0 d0VarB = aVar2.b();
        this.f2184e = aVar;
        this.f = this.a.a(d0VarB);
        FirebasePerfOkHttpClient.enqueue(this.f, this);
    }
}
