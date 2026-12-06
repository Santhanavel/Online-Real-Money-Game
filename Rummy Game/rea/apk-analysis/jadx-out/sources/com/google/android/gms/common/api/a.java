package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class a<O extends d> {
    private final AbstractC0221a<?, O> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f3458b;
    private final String c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static abstract class AbstractC0221a<T extends f, O> extends e<T, O> {
        @Deprecated
        public T c(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, O o, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
            return (T) d(context, looper, eVar, o, bVar, cVar);
        }

        public T d(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, O o, com.google.android.gms.common.api.internal.f fVar, com.google.android.gms.common.api.internal.m mVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface b {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class c<C extends b> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface d {
        public static final c F = new c(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public interface InterfaceC0222a extends d {
            Account b();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public interface b extends d {
            GoogleSignInAccount a();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public static final class c implements d {
            private c() {
            }

            /* synthetic */ c(n nVar) {
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static abstract class e<T extends b, O> {
        public List<Scope> a(O o) {
            return Collections.emptyList();
        }

        public int b() {
            return Integer.MAX_VALUE;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface f extends b {
        boolean a();

        void b();

        Set<Scope> c();

        void d(com.google.android.gms.common.internal.k kVar, Set<Scope> set);

        void e(String str);

        boolean f();

        String g();

        void h(com.google.android.gms.common.internal.c.InterfaceC0224c interfaceC0224c);

        void i(com.google.android.gms.common.internal.c.e eVar);

        boolean isConnected();

        void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        boolean k();

        int m();

        com.google.android.gms.common.d[] n();

        String q();

        Intent r();

        boolean s();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class g<C extends f> extends c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends f> a(String str, AbstractC0221a<C, O> abstractC0221a, g<C> gVar) {
        com.google.android.gms.common.internal.r.l(abstractC0221a, "Cannot construct an Api with a null ClientBuilder");
        com.google.android.gms.common.internal.r.l(gVar, "Cannot construct an Api with a null ClientKey");
        this.c = str;
        this.a = abstractC0221a;
        this.f3458b = gVar;
    }

    public final AbstractC0221a<?, O> a() {
        return this.a;
    }

    public final c<?> b() {
        return this.f3458b;
    }

    public final e<?, O> c() {
        return this.a;
    }

    public final String d() {
        return this.c;
    }
}
