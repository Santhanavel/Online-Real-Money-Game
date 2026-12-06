.class final Lcom/google/firebase/crashlytics/h/m/d;
.super Ljava/lang/Object;
.source "ReportQueue.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/crashlytics/h/m/d$b;
    }
.end annotation


# instance fields
.field private final a:D

.field private final b:D

.field private final c:J

.field private final d:I

.field private final e:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ljava/util/concurrent/ThreadPoolExecutor;

.field private final g:Lcom/google/android/datatransport/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/datatransport/e<",
            "Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Lcom/google/firebase/crashlytics/internal/common/d0;

.field private i:I

.field private j:J


# direct methods
.method constructor <init>(DDJLcom/google/android/datatransport/e;Lcom/google/firebase/crashlytics/internal/common/d0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DDJ",
            "Lcom/google/android/datatransport/e<",
            "Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport;",
            ">;",
            "Lcom/google/firebase/crashlytics/internal/common/d0;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/google/firebase/crashlytics/h/m/d;->a:D

    .line 4
    iput-wide p3, p0, Lcom/google/firebase/crashlytics/h/m/d;->b:D

    .line 5
    iput-wide p5, p0, Lcom/google/firebase/crashlytics/h/m/d;->c:J

    .line 6
    iput-object p7, p0, Lcom/google/firebase/crashlytics/h/m/d;->g:Lcom/google/android/datatransport/e;

    .line 7
    iput-object p8, p0, Lcom/google/firebase/crashlytics/h/m/d;->h:Lcom/google/firebase/crashlytics/internal/common/d0;

    double-to-int p1, p1

    .line 8
    iput p1, p0, Lcom/google/firebase/crashlytics/h/m/d;->d:I

    .line 9
    new-instance p1, Ljava/util/concurrent/ArrayBlockingQueue;

    iget p2, p0, Lcom/google/firebase/crashlytics/h/m/d;->d:I

    invoke-direct {p1, p2}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/h/m/d;->e:Ljava/util/concurrent/BlockingQueue;

    .line 10
    new-instance p1, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v6, p0, Lcom/google/firebase/crashlytics/h/m/d;->e:Ljava/util/concurrent/BlockingQueue;

    const/4 v1, 0x1

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v6}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/h/m/d;->f:Ljava/util/concurrent/ThreadPoolExecutor;

    const/4 p1, 0x0

    .line 11
    iput p1, p0, Lcom/google/firebase/crashlytics/h/m/d;->i:I

    const-wide/16 p1, 0x0

    .line 12
    iput-wide p1, p0, Lcom/google/firebase/crashlytics/h/m/d;->j:J

    return-void
.end method

.method constructor <init>(Lcom/google/android/datatransport/e;Lcom/google/firebase/crashlytics/internal/settings/d;Lcom/google/firebase/crashlytics/internal/common/d0;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/datatransport/e<",
            "Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport;",
            ">;",
            "Lcom/google/firebase/crashlytics/internal/settings/d;",
            "Lcom/google/firebase/crashlytics/internal/common/d0;",
            ")V"
        }
    .end annotation

    .line 1
    iget-wide v1, p2, Lcom/google/firebase/crashlytics/internal/settings/d;->d:D

    iget-wide v3, p2, Lcom/google/firebase/crashlytics/internal/settings/d;->e:D

    iget p2, p2, Lcom/google/firebase/crashlytics/internal/settings/d;->f:I

    int-to-long v5, p2

    const-wide/16 v7, 0x3e8

    mul-long v5, v5, v7

    move-object v0, p0

    move-object v7, p1

    move-object v8, p3

    invoke-direct/range {v0 .. v8}, Lcom/google/firebase/crashlytics/h/m/d;-><init>(DDJLcom/google/android/datatransport/e;Lcom/google/firebase/crashlytics/internal/common/d0;)V

    return-void
.end method

.method static synthetic a(Lcom/google/firebase/crashlytics/h/m/d;Lcom/google/firebase/crashlytics/internal/common/s;Lcom/google/android/gms/tasks/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/firebase/crashlytics/h/m/d;->l(Lcom/google/firebase/crashlytics/internal/common/s;Lcom/google/android/gms/tasks/f;)V

    return-void
.end method

.method static synthetic b(Lcom/google/firebase/crashlytics/h/m/d;)Lcom/google/firebase/crashlytics/internal/common/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/h/m/d;->h:Lcom/google/firebase/crashlytics/internal/common/d0;

    return-object p0
.end method

.method static synthetic c(Lcom/google/firebase/crashlytics/h/m/d;)D
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->e()D

    move-result-wide v0

    return-wide v0
.end method

.method static synthetic d(D)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/google/firebase/crashlytics/h/m/d;->m(D)V

    return-void
.end method

.method private e()D
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->a:D

    const-wide v2, 0x40ed4c0000000000L    # 60000.0

    div-double/2addr v2, v0

    iget-wide v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->b:D

    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->f()I

    move-result v4

    int-to-double v4, v4

    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    mul-double v2, v2, v0

    const-wide v0, 0x414b774000000000L    # 3600000.0

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v0

    return-wide v0
.end method

.method private f()I
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->j:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->k()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->j:J

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->k()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/google/firebase/crashlytics/h/m/d;->j:J

    sub-long/2addr v0, v2

    iget-wide v2, p0, Lcom/google/firebase/crashlytics/h/m/d;->c:J

    div-long/2addr v0, v2

    long-to-int v1, v0

    .line 4
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->i()Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x64

    .line 5
    iget v2, p0, Lcom/google/firebase/crashlytics/h/m/d;->i:I

    add-int/2addr v2, v1

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 6
    iget v2, p0, Lcom/google/firebase/crashlytics/h/m/d;->i:I

    sub-int/2addr v2, v1

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 7
    :goto_0
    iget v1, p0, Lcom/google/firebase/crashlytics/h/m/d;->i:I

    if-eq v1, v0, :cond_2

    .line 8
    iput v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->i:I

    .line 9
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->k()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/google/firebase/crashlytics/h/m/d;->j:J

    :cond_2
    return v0
.end method

.method private h()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->e:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->size()I

    move-result v0

    iget v1, p0, Lcom/google/firebase/crashlytics/h/m/d;->d:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private i()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->e:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->size()I

    move-result v0

    iget v1, p0, Lcom/google/firebase/crashlytics/h/m/d;->d:I

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method static synthetic j(Lcom/google/android/gms/tasks/f;Lcom/google/firebase/crashlytics/internal/common/s;Ljava/lang/Exception;)V
    .locals 0

    if-eqz p2, :cond_0

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/gms/tasks/f;->d(Ljava/lang/Exception;)Z

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/gms/tasks/f;->e(Ljava/lang/Object;)Z

    return-void
.end method

.method private k()J
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    return-wide v0
.end method

.method private l(Lcom/google/firebase/crashlytics/internal/common/s;Lcom/google/android/gms/tasks/f;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/crashlytics/internal/common/s;",
            "Lcom/google/android/gms/tasks/f<",
            "Lcom/google/firebase/crashlytics/internal/common/s;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Sending report through Google DataTransport: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/common/s;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->g:Lcom/google/android/datatransport/e;

    .line 4
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/common/s;->b()Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport;

    move-result-object v1

    invoke-static {v1}, Lcom/google/android/datatransport/c;->e(Ljava/lang/Object;)Lcom/google/android/datatransport/c;

    move-result-object v1

    new-instance v2, Lcom/google/firebase/crashlytics/h/m/b;

    invoke-direct {v2, p2, p1}, Lcom/google/firebase/crashlytics/h/m/b;-><init>(Lcom/google/android/gms/tasks/f;Lcom/google/firebase/crashlytics/internal/common/s;)V

    .line 5
    invoke-interface {v0, v1, v2}, Lcom/google/android/datatransport/e;->b(Lcom/google/android/datatransport/c;Lcom/google/android/datatransport/g;)V

    return-void
.end method

.method private static m(D)V
    .locals 0

    double-to-long p0, p0

    .line 1
    :try_start_0
    invoke-static {p0, p1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method


# virtual methods
.method g(Lcom/google/firebase/crashlytics/internal/common/s;Z)Lcom/google/android/gms/tasks/f;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/crashlytics/internal/common/s;",
            "Z)",
            "Lcom/google/android/gms/tasks/f<",
            "Lcom/google/firebase/crashlytics/internal/common/s;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/m/d;->e:Ljava/util/concurrent/BlockingQueue;

    monitor-enter v0

    .line 2
    :try_start_0
    new-instance v1, Lcom/google/android/gms/tasks/f;

    invoke-direct {v1}, Lcom/google/android/gms/tasks/f;-><init>()V

    if-eqz p2, :cond_1

    .line 3
    iget-object p2, p0, Lcom/google/firebase/crashlytics/h/m/d;->h:Lcom/google/firebase/crashlytics/internal/common/d0;

    invoke-virtual {p2}, Lcom/google/firebase/crashlytics/internal/common/d0;->b()V

    .line 4
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->h()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 5
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Enqueueing report: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/common/s;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Queue size: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/google/firebase/crashlytics/h/m/d;->e:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v3}, Ljava/util/concurrent/BlockingQueue;->size()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 7
    iget-object p2, p0, Lcom/google/firebase/crashlytics/h/m/d;->f:Ljava/util/concurrent/ThreadPoolExecutor;

    new-instance v2, Lcom/google/firebase/crashlytics/h/m/d$b;

    const/4 v3, 0x0

    invoke-direct {v2, p0, p1, v1, v3}, Lcom/google/firebase/crashlytics/h/m/d$b;-><init>(Lcom/google/firebase/crashlytics/h/m/d;Lcom/google/firebase/crashlytics/internal/common/s;Lcom/google/android/gms/tasks/f;Lcom/google/firebase/crashlytics/h/m/d$a;)V

    invoke-virtual {p2, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 8
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Closing task for report: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/common/s;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 9
    invoke-virtual {v1, p1}, Lcom/google/android/gms/tasks/f;->e(Ljava/lang/Object;)Z

    .line 10
    monitor-exit v0

    return-object v1

    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/m/d;->f()I

    .line 12
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p2

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Dropping report due to queue being full: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {p1}, Lcom/google/firebase/crashlytics/internal/common/s;->d()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 14
    iget-object p2, p0, Lcom/google/firebase/crashlytics/h/m/d;->h:Lcom/google/firebase/crashlytics/internal/common/d0;

    invoke-virtual {p2}, Lcom/google/firebase/crashlytics/internal/common/d0;->a()V

    .line 15
    invoke-virtual {v1, p1}, Lcom/google/android/gms/tasks/f;->e(Ljava/lang/Object;)Z

    .line 16
    monitor-exit v0

    return-object v1

    .line 17
    :cond_1
    invoke-direct {p0, p1, v1}, Lcom/google/firebase/crashlytics/h/m/d;->l(Lcom/google/firebase/crashlytics/internal/common/s;Lcom/google/android/gms/tasks/f;)V

    .line 18
    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception p1

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
