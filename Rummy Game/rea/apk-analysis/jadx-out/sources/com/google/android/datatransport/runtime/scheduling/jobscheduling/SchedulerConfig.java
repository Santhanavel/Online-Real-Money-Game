package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class SchedulerConfig {

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static class a {
        private com.google.android.datatransport.runtime.a0.a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Priority, b> f3350b = new HashMap();

        public a a(Priority priority, b bVar) {
            this.f3350b.put(priority, bVar);
            return this;
        }

        public SchedulerConfig b() {
            if (this.a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f3350b.keySet().size() < Priority.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<Priority, b> map = this.f3350b;
            this.f3350b = new HashMap();
            return SchedulerConfig.d(this.a, map);
        }

        public a c(com.google.android.datatransport.runtime.a0.a aVar) {
            this.a = aVar;
            return this;
        }
    }

    @AutoValue
    public static abstract class b {

        @AutoValue.Builder
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j);

            public abstract a c(Set<Flag> set);

            public abstract a d(long j);
        }

        public static a a() {
            r.b bVar = new r.b();
            bVar.c(Collections.emptySet());
            return bVar;
        }

        abstract long b();

        abstract Set<Flag> c();

        abstract long d();
    }

    private long a(int i, long j) {
        int i2 = i - 1;
        return (long) (Math.pow(3.0d, i2) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) i2))));
    }

    public static a b() {
        return new a();
    }

    static SchedulerConfig d(com.google.android.datatransport.runtime.a0.a aVar, Map<Priority, b> map) {
        return new q(aVar, map);
    }

    public static SchedulerConfig f(com.google.android.datatransport.runtime.a0.a aVar) {
        a aVarB = b();
        Priority priority = Priority.DEFAULT;
        b.a aVarA = b.a();
        aVarA.b(30000L);
        aVarA.d(86400000L);
        aVarB.a(priority, aVarA.a());
        Priority priority2 = Priority.HIGHEST;
        b.a aVarA2 = b.a();
        aVarA2.b(1000L);
        aVarA2.d(86400000L);
        aVarB.a(priority2, aVarA2.a());
        Priority priority3 = Priority.VERY_LOW;
        b.a aVarA3 = b.a();
        aVarA3.b(86400000L);
        aVarA3.d(86400000L);
        aVarA3.c(i(Flag.NETWORK_UNMETERED, Flag.DEVICE_IDLE));
        aVarB.a(priority3, aVarA3.a());
        aVarB.c(aVar);
        return aVarB.b();
    }

    private static <T> Set<T> i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    private void j(JobInfo.Builder builder, Set<Flag> set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, Priority priority, long j, int i) {
        builder.setMinimumLatency(g(priority, j, i));
        j(builder, h().get(priority).c());
        return builder;
    }

    abstract com.google.android.datatransport.runtime.a0.a e();

    public long g(Priority priority, long j, int i) {
        long jA = j - e().a();
        b bVar = h().get(priority);
        return Math.min(Math.max(a(i, bVar.b()), jA), bVar.d());
    }

    abstract Map<Priority, b> h();
}
