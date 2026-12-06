package androidx.work;

import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {
    private UUID a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f1748b;
    private Set<String> c;
    private a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1749e;
    private Executor f;
    private androidx.work.impl.utils.p.a g;
    private v h;
    private q i;
    private f j;

    public static class a {
        public List<String> a = Collections.emptyList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Uri> f1750b = Collections.emptyList();
        public Network c;
    }

    public WorkerParameters(UUID uuid, d dVar, Collection<String> collection, a aVar, int i, Executor executor, androidx.work.impl.utils.p.a aVar2, v vVar, q qVar, f fVar) {
        this.a = uuid;
        this.f1748b = dVar;
        this.c = new HashSet(collection);
        this.d = aVar;
        this.f1749e = i;
        this.f = executor;
        this.g = aVar2;
        this.h = vVar;
        this.i = qVar;
        this.j = fVar;
    }

    public Executor a() {
        return this.f;
    }

    public f b() {
        return this.j;
    }

    public UUID c() {
        return this.a;
    }

    public d d() {
        return this.f1748b;
    }

    public Network e() {
        return this.d.c;
    }

    public q f() {
        return this.i;
    }

    public int g() {
        return this.f1749e;
    }

    public Set<String> h() {
        return this.c;
    }

    public androidx.work.impl.utils.p.a i() {
        return this.g;
    }

    public List<String> j() {
        return this.d.a;
    }

    public List<Uri> k() {
        return this.d.f1750b;
    }

    public v l() {
        return this.h;
    }
}
