.class public final Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion$start$1;
.super Ljava/util/TimerTask;
.source "AppProfiler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->start(Landroid/content/Context;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion$start$1;->$context:Landroid/content/Context;

    .line 1
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v0

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->getMemUsageVector()Ljava/util/Vector;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->Companion:Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion$start$1;->$context:Landroid/content/Context;

    invoke-static {v1, v2}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->access$getMemoryUsage(Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;Landroid/content/Context;)Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z

    .line 2
    :goto_0
    invoke-static {}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v0

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->getHeapUsageVector()Ljava/util/Vector;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    sget-object v1, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->Companion:Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

    invoke-static {v1}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->access$getCurrentHeap(Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z

    :goto_1
    return-void
.end method
