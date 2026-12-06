package com.google.firebase.perf.session.gauges;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.w;
import com.google.firebase.perf.v1.ApplicationProcessState;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private ApplicationProcessState applicationProcessState;
    private final com.google.firebase.perf.config.d configResolver;
    private final w<j> cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final w<ScheduledExecutorService> gaugeManagerExecutor;
    private k gaugeMetadataManager;
    private final w<l> memoryGaugeCollector;
    private String sessionId;
    private final com.google.firebase.perf.h.k transportManager;
    private static final com.google.firebase.perf.g.a logger = com.google.firebase.perf.g.a.e();
    private static final GaugeManager instance = new GaugeManager();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ApplicationProcessState.values().length];
            a = iArr;
            try {
                iArr[ApplicationProcessState.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ApplicationProcessState.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private GaugeManager() {
        this(new w(new com.google.firebase.m.b() { // from class: com.google.firebase.perf.session.gauges.d
            @Override // com.google.firebase.m.b
            public final Object get() {
                return Executors.newSingleThreadScheduledExecutor();
            }
        }), com.google.firebase.perf.h.k.e(), com.google.firebase.perf.config.d.g(), null, new w(new com.google.firebase.m.b() { // from class: com.google.firebase.perf.session.gauges.e
            @Override // com.google.firebase.m.b
            public final Object get() {
                return GaugeManager.b();
            }
        }), new w(new com.google.firebase.m.b() { // from class: com.google.firebase.perf.session.gauges.c
            @Override // com.google.firebase.m.b
            public final Object get() {
                return GaugeManager.c();
            }
        }));
    }

    static /* synthetic */ j b() {
        return new j();
    }

    static /* synthetic */ l c() {
        return new l();
    }

    private long getCpuGaugeCollectionFrequencyMs(ApplicationProcessState applicationProcessState) {
        long jX;
        int i = a.a[applicationProcessState.ordinal()];
        if (i != 1) {
            jX = i != 2 ? -1L : this.configResolver.y();
        } else {
            jX = this.configResolver.x();
        }
        if (j.d(jX)) {
            return -1L;
        }
        return jX;
    }

    private com.google.firebase.perf.v1.e getGaugeMetadata() {
        com.google.firebase.perf.v1.e.b bVarW = com.google.firebase.perf.v1.e.W();
        bVarW.J(this.gaugeMetadataManager.e());
        bVarW.D(this.gaugeMetadataManager.b());
        bVarW.E(this.gaugeMetadataManager.c());
        bVarW.I(this.gaugeMetadataManager.d());
        return bVarW.F();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(ApplicationProcessState applicationProcessState) {
        long jA;
        int i = a.a[applicationProcessState.ordinal()];
        if (i != 1) {
            jA = i != 2 ? -1L : this.configResolver.B();
        } else {
            jA = this.configResolver.A();
        }
        if (l.c(jA)) {
            return -1L;
        }
        return jA;
    }

    private boolean startCollectingCpuMetrics(long j, com.google.firebase.perf.util.f fVar) {
        if (j == -1) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        this.cpuGaugeCollector.get().i(j, fVar);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j, com.google.firebase.perf.util.f fVar) {
        if (j == -1) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        this.memoryGaugeCollector.get().h(j, fVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncFlush, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void e(String str, ApplicationProcessState applicationProcessState) {
        com.google.firebase.perf.v1.f.b bVarE0 = com.google.firebase.perf.v1.f.e0();
        while (!this.cpuGaugeCollector.get().a.isEmpty()) {
            bVarE0.E(this.cpuGaugeCollector.get().a.poll());
        }
        while (!this.memoryGaugeCollector.get().f4871b.isEmpty()) {
            bVarE0.D(this.memoryGaugeCollector.get().f4871b.poll());
        }
        bVarE0.J(str);
        this.transportManager.v(bVarE0.F(), applicationProcessState);
    }

    public void collectGaugeMetricOnce(com.google.firebase.perf.util.f fVar) {
        collectGaugeMetricOnce(this.cpuGaugeCollector.get(), this.memoryGaugeCollector.get(), fVar);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new k(context);
    }

    public boolean logGaugeMetadata(String str, ApplicationProcessState applicationProcessState) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        com.google.firebase.perf.v1.f.b bVarE0 = com.google.firebase.perf.v1.f.e0();
        bVarE0.J(str);
        bVarE0.I(getGaugeMetadata());
        this.transportManager.v(bVarE0.F(), applicationProcessState);
        return true;
    }

    public void startCollectingGauges(com.google.firebase.perf.session.b bVar, final ApplicationProcessState applicationProcessState) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(applicationProcessState, bVar.d());
        if (jStartCollectingGauges == -1) {
            logger.j("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        final String strH = bVar.h();
        this.sessionId = strH;
        this.applicationProcessState = applicationProcessState;
        try {
            long j = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = this.gaugeManagerExecutor.get().scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(strH, applicationProcessState);
                }
            }, j, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            logger.j("Unable to start collecting Gauges: " + e2.getMessage());
        }
    }

    public void stopCollectingGauges() {
        final String str = this.sessionId;
        if (str == null) {
            return;
        }
        final ApplicationProcessState applicationProcessState = this.applicationProcessState;
        this.cpuGaugeCollector.get().j();
        this.memoryGaugeCollector.get().i();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.gaugeManagerExecutor.get().schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.g
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e(str, applicationProcessState);
            }
        }, 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    private static void collectGaugeMetricOnce(j jVar, l lVar, com.google.firebase.perf.util.f fVar) {
        jVar.a(fVar);
        lVar.a(fVar);
    }

    GaugeManager(w<ScheduledExecutorService> wVar, com.google.firebase.perf.h.k kVar, com.google.firebase.perf.config.d dVar, k kVar2, w<j> wVar2, w<l> wVar3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = wVar;
        this.transportManager = kVar;
        this.configResolver = dVar;
        this.gaugeMetadataManager = kVar2;
        this.cpuGaugeCollector = wVar2;
        this.memoryGaugeCollector = wVar3;
    }

    private long startCollectingGauges(ApplicationProcessState applicationProcessState, com.google.firebase.perf.util.f fVar) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(applicationProcessState);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, fVar)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(applicationProcessState);
        if (startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, fVar)) {
            return cpuGaugeCollectionFrequencyMs == -1 ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs);
        }
        return cpuGaugeCollectionFrequencyMs;
    }
}
