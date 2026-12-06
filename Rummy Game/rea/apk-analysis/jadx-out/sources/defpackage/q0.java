package defpackage;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.b.b;
import com.amazon.identity.auth.device.b.d;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class q0<T extends b<S, U, V>, S, U, V> implements b<S, U, V> {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<T> f6992b;

    public q0(String str, Set<T> set) {
        this.a = str;
        set = set == null ? Collections.emptySet() : set;
        this.f6992b = set;
        for (T t2 : set) {
            if (!str.equals(t2.e())) {
                throw new IllegalStateException("AggregateInteractiveListener created for request type \"" + str + "\" but received listener with request type \"" + t2.e() + "\"");
            }
        }
    }

    @Override // com.amazon.identity.auth.device.b.b
    public void b(V v) {
        Iterator<T> it = this.f6992b.iterator();
        while (it.hasNext()) {
            it.next().b(v);
        }
    }

    @Override // com.amazon.identity.auth.device.b.a
    public String e() {
        return this.a;
    }

    @Override // com.amazon.identity.auth.device.b.b
    public void f(U u2) {
        Iterator<T> it = this.f6992b.iterator();
        while (it.hasNext()) {
            it.next().f(u2);
        }
    }

    @Override // defpackage.v0
    public void g(Context context, d dVar, Uri uri) {
        Iterator<T> it = this.f6992b.iterator();
        while (it.hasNext()) {
            it.next().g(context, dVar, uri);
        }
    }

    @Override // com.amazon.identity.auth.device.b.b
    public void onSuccess(S s) {
        Iterator<T> it = this.f6992b.iterator();
        while (it.hasNext()) {
            it.next().onSuccess(s);
        }
    }
}
