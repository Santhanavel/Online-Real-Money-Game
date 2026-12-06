package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DatabaseConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {
    public final u.g.a.c.InterfaceC0435c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1582b;
    public final String c;
    public final RoomDatabase.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<RoomDatabase.b> f1583e;
    public final RoomDatabase.d f;
    public final List<Object> g;
    public final boolean h;
    public final RoomDatabase.JournalMode i;
    public final Executor j;
    public final Executor k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    private final Set<Integer> o;

    @SuppressLint({"LambdaLast"})
    public d0(Context context, String str, u.g.a.c.InterfaceC0435c interfaceC0435c, RoomDatabase.c cVar, List<RoomDatabase.b> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.d dVar, List<Object> list2) {
        this.a = interfaceC0435c;
        this.f1582b = context;
        this.c = str;
        this.d = cVar;
        this.f1583e = list;
        this.h = z;
        this.i = journalMode;
        this.j = executor;
        this.k = executor2;
        this.l = z2;
        this.m = z3;
        this.n = z4;
        this.o = set;
        this.f = dVar;
        this.g = list2 == null ? Collections.emptyList() : list2;
    }

    public boolean a(int i, int i2) {
        Set<Integer> set;
        return !((i > i2) && this.n) && this.m && ((set = this.o) == null || !set.contains(Integer.valueOf(i)));
    }
}
