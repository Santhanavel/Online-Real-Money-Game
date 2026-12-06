.class public final Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;
.super Ljava/lang/Object;
.source "AppProfiler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$getCurrentHeap(Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;)Ljava/lang/Long;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->getCurrentHeap()Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getMemoryUsage(Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;Landroid/content/Context;)Ljava/lang/Double;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->getMemoryUsage(Landroid/content/Context;)Ljava/lang/Double;

    move-result-object p0

    return-object p0
.end method

.method private final getCurrentHeap()Ljava/lang/Long;
    .locals 7

    .line 1
    :try_start_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    move-result-wide v1

    .line 3
    invoke-virtual {v0}, Ljava/lang/Runtime;->totalMemory()J

    move-result-wide v3

    invoke-virtual {v0}, Ljava/lang/Runtime;->freeMemory()J

    move-result-wide v5

    sub-long/2addr v3, v5

    sub-long/2addr v1, v3

    .line 4
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    .line 5
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method private final getMemoryUsage(Landroid/content/Context;)Ljava/lang/Double;
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v0}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    const-string v1, "activity"

    .line 2
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/ActivityManager;

    .line 3
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 4
    iget-wide v0, v0, Landroid/app/ActivityManager$MemoryInfo;->availMem:J

    long-to-double v0, v0

    const/high16 p1, 0x40000000    # 2.0f

    int-to-double v2, p1

    div-double/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 6
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method


# virtual methods
.method public final start(Landroid/content/Context;Ljava/lang/String;)V
    .locals 11

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getTimerTaskObj$cp()Ljava/util/TimerTask;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getTimerObj$cp()Ljava/util/Timer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 3
    new-instance v0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x1f

    const/4 v10, 0x0

    move-object v1, v0

    invoke-direct/range {v1 .. v10}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILkotlin/u/d/g;)V

    invoke-static {v0}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$setOutput$cp(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V

    .line 4
    :cond_0
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->setStartTime(J)V

    .line 5
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v0

    invoke-virtual {v0, p2}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->setInstallationId(Ljava/lang/String;)V

    .line 6
    new-instance p2, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion$start$1;

    invoke-direct {p2, p1}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion$start$1;-><init>(Landroid/content/Context;)V

    invoke-static {p2}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$setTimerTaskObj$cp(Ljava/util/TimerTask;)V

    .line 7
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getTimerObj$cp()Ljava/util/Timer;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 8
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getTimerObj$cp()Ljava/util/Timer;

    move-result-object v0

    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getTimerTaskObj$cp()Ljava/util/TimerTask;

    move-result-object v1

    const-wide/16 v2, 0xa

    const-wide/16 v4, 0x28

    invoke-virtual/range {v0 .. v5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;JJ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 9
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final stop()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 12

    .line 1
    :try_start_0
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getTimerObj$cp()Ljava/util/Timer;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getTimerObj$cp()Ljava/util/Timer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 3
    :cond_0
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v3

    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->getStartTime()J

    move-result-wide v3

    sub-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->setMaxDuration(J)V

    .line 4
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    .line 5
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 7
    new-instance v0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x1f

    const/4 v11, 0x0

    move-object v2, v0

    invoke-direct/range {v2 .. v11}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILkotlin/u/d/g;)V

    return-object v0
.end method
