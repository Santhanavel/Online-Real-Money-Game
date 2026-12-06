package androidx.work.impl.n;

import android.annotation.SuppressLint;
import androidx.work.WorkInfo$State;
import java.util.List;

/* JADX INFO: compiled from: WorkSpecDao.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public interface q {
    void a(String str);

    int b(WorkInfo$State workInfo$State, String... strArr);

    void c();

    int d(String str, long j);

    List<p.a> e(String str);

    List<p> f(long j);

    List<p> g(int i);

    void h(p pVar);

    List<p> i();

    void j(String str, androidx.work.d dVar);

    List<p> k();

    boolean l();

    List<String> m(String str);

    WorkInfo$State n(String str);

    p o(String str);

    int p(String str);

    List<String> q(String str);

    List<androidx.work.d> r(String str);

    int s(String str);

    void t(String str, long j);

    List<p> u(int i);

    int v();
}
