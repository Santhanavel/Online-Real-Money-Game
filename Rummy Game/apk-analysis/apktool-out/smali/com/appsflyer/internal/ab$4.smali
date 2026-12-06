.class final Lcom/appsflyer/internal/ab$4;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lcom/appsflyer/internal/af$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/ab;->start(Landroid/content/Context;Ljava/lang/String;Lcom/appsflyer/attribution/AppsFlyerRequestListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventParameterName:Ljava/lang/String;

.field private synthetic AFInAppEventType:Lcom/appsflyer/internal/cm;

.field private synthetic valueOf:Lcom/appsflyer/internal/ab;

.field private synthetic values:Lcom/appsflyer/attribution/AppsFlyerRequestListener;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/cm;Ljava/lang/String;Lcom/appsflyer/attribution/AppsFlyerRequestListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/ab$4;->valueOf:Lcom/appsflyer/internal/ab;

    iput-object p2, p0, Lcom/appsflyer/internal/ab$4;->AFInAppEventType:Lcom/appsflyer/internal/cm;

    iput-object p3, p0, Lcom/appsflyer/internal/ab$4;->AFInAppEventParameterName:Ljava/lang/String;

    iput-object p4, p0, Lcom/appsflyer/internal/ab$4;->values:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final AFInAppEventParameterName(Landroid/app/Activity;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/ab$4;->AFInAppEventType:Lcom/appsflyer/internal/cm;

    invoke-virtual {v0}, Lcom/appsflyer/internal/cm;->valueOf()V

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/ab$4;->valueOf:Lcom/appsflyer/internal/ab;

    invoke-virtual {v0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v0

    invoke-interface {v0}, Lcom/appsflyer/internal/az;->AFLogger()Lcom/appsflyer/internal/by;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/appsflyer/internal/by;->valueOf(Lcom/appsflyer/internal/bz;)V

    .line 3
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result v0

    const-string v1, "onBecameForeground"

    .line 4
    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    const/4 v1, 0x2

    if-ge v0, v1, :cond_0

    .line 5
    invoke-static {p1}, Lcom/appsflyer/internal/u;->values(Landroid/content/Context;)Lcom/appsflyer/internal/u;

    move-result-object v0

    .line 6
    iget-object v1, v0, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object v2, v0, Lcom/appsflyer/internal/u;->afRDLog:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 7
    iget-object v1, v0, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object v0, v0, Lcom/appsflyer/internal/u;->AFInAppEventType:Ljava/lang/Runnable;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 8
    :cond_0
    new-instance v0, Lcom/appsflyer/internal/cu;

    invoke-direct {v0}, Lcom/appsflyer/internal/cu;-><init>()V

    .line 9
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v1

    .line 10
    invoke-virtual {v0}, Lcom/appsflyer/internal/h;->AFInAppEventParameterName()Ljava/util/Map;

    move-result-object v2

    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    .line 12
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v4

    .line 13
    invoke-virtual {v1, v2, v3, v4}, Lcom/appsflyer/internal/i;->AFKeystoreWrapper(Ljava/util/Map;Landroid/content/Intent;Landroid/content/Context;)V

    .line 14
    iget-object v1, p0, Lcom/appsflyer/internal/ab$4;->valueOf:Lcom/appsflyer/internal/ab;

    if-eqz p1, :cond_1

    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    check-cast v2, Landroid/app/Application;

    iput-object v2, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 16
    :cond_1
    iget-object v2, p0, Lcom/appsflyer/internal/ab$4;->AFInAppEventParameterName:Ljava/lang/String;

    .line 17
    iput-object v2, v0, Lcom/appsflyer/internal/h;->afDebugLog:Ljava/lang/String;

    .line 18
    iget-object v2, p0, Lcom/appsflyer/internal/ab$4;->values:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    .line 19
    iput-object v2, v0, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    .line 20
    invoke-virtual {v1, v0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Lcom/appsflyer/internal/h;Landroid/app/Activity;)V

    return-void
.end method

.method public final valueOf(Landroid/content/Context;)V
    .locals 8

    const-string v0, "onBecameBackground"

    .line 1
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/ab$4;->AFInAppEventType:Lcom/appsflyer/internal/cm;

    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 4
    iget-wide v3, v0, Lcom/appsflyer/internal/cm;->AFLogger:J

    const-wide/16 v5, 0x0

    cmp-long v7, v3, v5

    if-eqz v7, :cond_1

    sub-long/2addr v1, v3

    const-wide/16 v3, 0x3e8

    cmp-long v7, v1, v5

    if-lez v7, :cond_0

    cmp-long v5, v1, v3

    if-gez v5, :cond_0

    move-wide v1, v3

    .line 5
    :cond_0
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v1, v2}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    move-result-wide v1

    iput-wide v1, v0, Lcom/appsflyer/internal/cm;->AFVersionDeclaration:J

    .line 6
    iget-object v0, v0, Lcom/appsflyer/internal/cm;->values:Lcom/appsflyer/internal/bz;

    const-string v3, "prev_session_dur"

    invoke-interface {v0, v3, v1, v2}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;J)V

    goto :goto_0

    :cond_1
    const-string v0, "Metrics: fg ts is missing"

    .line 7
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    :goto_0
    const-string v0, "callStatsBackground background call"

    .line 8
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, Lcom/appsflyer/internal/ab$4;->valueOf:Lcom/appsflyer/internal/ab;

    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/lang/ref/WeakReference;)V

    .line 10
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/appsflyer/internal/aj;->afErrorLog()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 12
    invoke-virtual {v0}, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName()V

    if-eqz p1, :cond_2

    .line 13
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v1

    invoke-virtual {v1}, Lcom/appsflyer/AppsFlyerLib;->isStopped()Z

    move-result v1

    if-nez v1, :cond_2

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    .line 16
    iget-object v3, p0, Lcom/appsflyer/internal/ab$4;->valueOf:Lcom/appsflyer/internal/ab;

    invoke-static {v3}, Lcom/appsflyer/internal/ab;->values(Lcom/appsflyer/internal/ab;)Lcom/appsflyer/internal/bc;

    invoke-virtual {v0, v1, v2}, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper(Ljava/lang/String;Landroid/content/pm/PackageManager;)V

    .line 17
    :cond_2
    invoke-virtual {v0}, Lcom/appsflyer/internal/aj;->AFInAppEventType()V

    goto :goto_1

    :cond_3
    const-string v0, "RD status is OFF"

    .line 18
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 19
    :goto_1
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez v0, :cond_4

    .line 20
    new-instance v0, Lcom/appsflyer/internal/m;

    invoke-direct {v0}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 21
    :cond_4
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 22
    :try_start_0
    iget-object v1, v0, Lcom/appsflyer/internal/m;->AFInAppEventType:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v1}, Lcom/appsflyer/internal/m;->AFInAppEventType(Ljava/util/concurrent/ExecutorService;)V

    .line 23
    iget-object v1, v0, Lcom/appsflyer/internal/m;->valueOf:Ljava/util/concurrent/Executor;

    instance-of v1, v1, Ljava/util/concurrent/ThreadPoolExecutor;

    if-eqz v1, :cond_5

    .line 24
    iget-object v0, v0, Lcom/appsflyer/internal/m;->valueOf:Ljava/util/concurrent/Executor;

    check-cast v0, Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-static {v0}, Lcom/appsflyer/internal/m;->AFInAppEventType(Ljava/util/concurrent/ExecutorService;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    const-string v1, "failed to stop Executors"

    .line 25
    invoke-static {v1, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    :cond_5
    :goto_2
    invoke-static {p1}, Lcom/appsflyer/internal/u;->values(Landroid/content/Context;)Lcom/appsflyer/internal/u;

    move-result-object p1

    .line 27
    iget-object v0, p1, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object p1, p1, Lcom/appsflyer/internal/u;->afRDLog:Ljava/lang/Runnable;

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
