package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    public static final long j = TimeUnit.HOURS.toSeconds(12);
    static final int[] k = {2, 4, 8, 16, 32, 64, 128, 256};
    private final com.google.firebase.installations.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> f4891b;
    private final Executor c;
    private final com.google.android.gms.common.util.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Random f4892e;
    private final j f;
    private final ConfigFetchHttpClient g;
    private final n h;
    private final Map<String, String> i;

    /* JADX INFO: compiled from: ConfigFetchHandler.java */
    public static class a {
        private final Date a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4893b;
        private final k c;
        private final String d;

        private a(Date date, int i, k kVar, String str) {
            this.a = date;
            this.f4893b = i;
            this.c = kVar;
            this.d = str;
        }

        public static a a(Date date) {
            return new a(date, 1, null, null);
        }

        public static a b(k kVar, String str) {
            return new a(kVar.e(), 0, kVar, str);
        }

        public static a c(Date date) {
            return new a(date, 2, null, null);
        }

        public k d() {
            return this.c;
        }

        String e() {
            return this.d;
        }

        int f() {
            return this.f4893b;
        }
    }

    public l(com.google.firebase.installations.h hVar, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar, Executor executor, com.google.android.gms.common.util.f fVar, Random random, j jVar, ConfigFetchHttpClient configFetchHttpClient, n nVar, Map<String, String> map) {
        this.a = hVar;
        this.f4891b = bVar;
        this.c = executor;
        this.d = fVar;
        this.f4892e = random;
        this.f = jVar;
        this.g = configFetchHttpClient;
        this.h = nVar;
        this.i = map;
    }

    private boolean a(long j2, Date date) {
        Date dateF = this.h.f();
        if (dateF.equals(n.d)) {
            return false;
        }
        return date.before(new Date(dateF.getTime() + TimeUnit.SECONDS.toMillis(j2)));
    }

    private FirebaseRemoteConfigServerException b(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int iA = firebaseRemoteConfigServerException.a();
        if (iA == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iA == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iA == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iA != 500) {
                switch (iA) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.a(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    private String c(long j2) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j2)));
    }

    private a f(String str, String str2, Date date) throws FirebaseRemoteConfigException {
        try {
            a aVarFetch = this.g.fetch(this.g.d(), str, str2, l(), this.h.e(), this.i, j(), date);
            if (aVarFetch.e() != null) {
                this.h.k(aVarFetch.e());
            }
            this.h.h();
            return aVarFetch;
        } catch (FirebaseRemoteConfigServerException e2) {
            n.a aVarS = s(e2.a(), date);
            if (r(aVarS, e2.a())) {
                throw new FirebaseRemoteConfigFetchThrottledException(aVarS.a().getTime());
            }
            throw b(e2);
        }
    }

    private Task<a> g(String str, String str2, Date date) {
        try {
            final a aVarF = f(str, str2, date);
            return aVarF.f() != 0 ? com.google.android.gms.tasks.h.f(aVarF) : this.f.i(aVarF.d()).t(this.c, new com.google.android.gms.tasks.e() { // from class: com.google.firebase.remoteconfig.internal.e
                @Override // com.google.android.gms.tasks.e
                public final Task a(Object obj) {
                    return com.google.android.gms.tasks.h.f(aVarF);
                }
            });
        } catch (FirebaseRemoteConfigException e2) {
            return com.google.android.gms.tasks.h.e(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Task<a> n(Task<k> task, long j2) {
        Task taskL;
        final Date date = new Date(this.d.a());
        if (task.r() && a(j2, date)) {
            return com.google.android.gms.tasks.h.f(a.c(date));
        }
        Date dateI = i(date);
        if (dateI != null) {
            taskL = com.google.android.gms.tasks.h.e(new FirebaseRemoteConfigFetchThrottledException(c(dateI.getTime() - date.getTime()), dateI.getTime()));
        } else {
            final Task<String> taskA = this.a.a();
            final Task<com.google.firebase.installations.k> taskB = this.a.b(false);
            taskL = com.google.android.gms.tasks.h.j(taskA, taskB).l(this.c, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.remoteconfig.internal.d
                @Override // com.google.android.gms.tasks.a
                public final Object a(Task task2) {
                    return this.a.p(taskA, taskB, date, task2);
                }
            });
        }
        return taskL.l(this.c, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.remoteconfig.internal.c
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task2) {
                return this.a.q(date, task2);
            }
        });
    }

    private Date i(Date date) {
        Date dateA = this.h.b().a();
        if (date.before(dateA)) {
            return dateA;
        }
        return null;
    }

    private Long j() {
        com.google.firebase.analytics.a.a aVar = this.f4891b.get();
        if (aVar == null) {
            return null;
        }
        return (Long) aVar.a(true).get("_fot");
    }

    private long k(int i) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = k;
        long millis = timeUnit.toMillis(iArr[Math.min(i, iArr.length) - 1]);
        return (millis / 2) + ((long) this.f4892e.nextInt((int) millis));
    }

    private Map<String, String> l() {
        HashMap map = new HashMap();
        com.google.firebase.analytics.a.a aVar = this.f4891b.get();
        if (aVar == null) {
            return map;
        }
        for (Map.Entry<String, Object> entry : aVar.a(false).entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    private boolean m(int i) {
        return i == 429 || i == 502 || i == 503 || i == 504;
    }

    private boolean r(n.a aVar, int i) {
        return aVar.b() > 1 || i == 429;
    }

    private n.a s(int i, Date date) {
        if (m(i)) {
            t(date);
        }
        return this.h.b();
    }

    private void t(Date date) {
        int iB = this.h.b().b() + 1;
        this.h.i(iB, new Date(date.getTime() + k(iB)));
    }

    private void u(Task<a> task, Date date) {
        if (task.r()) {
            this.h.m(date);
            return;
        }
        Exception excM = task.m();
        if (excM == null) {
            return;
        }
        if (excM instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.h.n();
        } else {
            this.h.l();
        }
    }

    public Task<a> d() {
        return e(this.h.g());
    }

    public Task<a> e(final long j2) {
        return this.f.c().l(this.c, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.remoteconfig.internal.f
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return this.a.n(j2, task);
            }
        });
    }

    public /* synthetic */ Task p(Task task, Task task2, Date date, Task task3) throws Exception {
        if (task.r()) {
            return !task2.r() ? com.google.android.gms.tasks.h.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task2.m())) : g((String) task.n(), ((com.google.firebase.installations.k) task2.n()).b(), date);
        }
        return com.google.android.gms.tasks.h.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task.m()));
    }

    public /* synthetic */ Task q(Date date, Task task) throws Exception {
        u(task, date);
        return task;
    }
}
