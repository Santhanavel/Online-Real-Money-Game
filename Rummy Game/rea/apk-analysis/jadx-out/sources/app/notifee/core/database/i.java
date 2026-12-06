package app.notifee.core.database;

import android.content.Context;
import c2$b.a.a.a.a.a.p;
import c2$b.a.a.a.a.a.r;
import com.google.android.gms.tasks.Task;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i f1892b;
    public p a;

    public i(Context context) {
        this.a = NotifeeCoreDatabase.A(context).B();
    }

    public static i a(Context context) {
        i iVar;
        synchronized (i.class) {
            if (f1892b == null) {
                f1892b = new i(context);
            }
            iVar = f1892b;
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List i(Boolean bool) throws Exception {
        return this.a.c(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(List list) {
        this.a.a((List<String>) list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(r rVar) {
        this.a.d(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str) {
        this.a.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(r rVar) {
        this.a.e(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List o() throws Exception {
        return this.a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ r p(String str) throws Exception {
        return this.a.b(str);
    }

    public Task<List<r>> b(final Boolean bool) {
        return com.google.android.gms.tasks.h.d(NotifeeCoreDatabase.o, new Callable() { // from class: app.notifee.core.database.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.i(bool);
            }
        });
    }

    public void c() {
        NotifeeCoreDatabase.o.execute(new Runnable() { // from class: app.notifee.core.database.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l();
            }
        });
    }

    public void d(final String str) {
        NotifeeCoreDatabase.o.execute(new Runnable() { // from class: app.notifee.core.database.h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(str);
            }
        });
    }

    public void e(final List<String> list) {
        NotifeeCoreDatabase.o.execute(new Runnable() { // from class: app.notifee.core.database.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(list);
            }
        });
    }

    public void f(final r rVar) {
        NotifeeCoreDatabase.o.execute(new Runnable() { // from class: app.notifee.core.database.f
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k(rVar);
            }
        });
    }

    public Task<List<r>> g() {
        return com.google.android.gms.tasks.h.d(NotifeeCoreDatabase.o, new Callable() { // from class: app.notifee.core.database.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.o();
            }
        });
    }

    public Task<r> h(final String str) {
        return com.google.android.gms.tasks.h.d(NotifeeCoreDatabase.o, new Callable() { // from class: app.notifee.core.database.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.p(str);
            }
        });
    }

    public void q(final r rVar) {
        NotifeeCoreDatabase.o.execute(new Runnable() { // from class: app.notifee.core.database.g
            @Override // java.lang.Runnable
            public final void run() {
                this.a.n(rVar);
            }
        });
    }
}
