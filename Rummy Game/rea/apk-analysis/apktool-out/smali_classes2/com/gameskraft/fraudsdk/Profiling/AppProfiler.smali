.class public final Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;
.super Ljava/lang/Object;
.source "AppProfiler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

.field private static output:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

.field private static final timerObj:Ljava/util/Timer;

.field private static timerTaskObj:Ljava/util/TimerTask;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->Companion:Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

    .line 1
    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    sput-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->timerObj:Ljava/util/Timer;

    .line 2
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

    sput-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->output:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$getOutput$cp()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->output:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-object v0
.end method

.method public static final synthetic access$getTimerObj$cp()Ljava/util/Timer;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->timerObj:Ljava/util/Timer;

    return-object v0
.end method

.method public static final synthetic access$getTimerTaskObj$cp()Ljava/util/TimerTask;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->timerTaskObj:Ljava/util/TimerTask;

    return-object v0
.end method

.method public static final synthetic access$setOutput$cp(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->output:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-void
.end method

.method public static final synthetic access$setTimerTaskObj$cp(Ljava/util/TimerTask;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->timerTaskObj:Ljava/util/TimerTask;

    return-void
.end method
