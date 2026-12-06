.class public final Llive/hms/video/utils/j;
.super Ljava/lang/Object;
.source "HMSCoroutineScope.kt"

# interfaces
.implements Lkotlinx/coroutines/o0;


# static fields
.field public static final a:Llive/hms/video/utils/j;

.field private static final b:Ljava/util/concurrent/ScheduledExecutorService;

.field private static final c:Lkotlinx/coroutines/p1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/utils/j;

    invoke-direct {v0}, Llive/hms/video/utils/j;-><init>()V

    sput-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v0

    sput-object v0, Llive/hms/video/utils/j;->b:Ljava/util/concurrent/ScheduledExecutorService;

    const-string v1, "executor"

    .line 2
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lkotlinx/coroutines/r1;->b(Ljava/util/concurrent/ExecutorService;)Lkotlinx/coroutines/p1;

    move-result-object v0

    sput-object v0, Llive/hms/video/utils/j;->c:Lkotlinx/coroutines/p1;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Lkotlin/u/c/l;)V
    .locals 0

    invoke-static {p0}, Llive/hms/video/utils/j;->d(Lkotlin/u/c/l;)V

    return-void
.end method

.method public static synthetic b(Lkotlin/u/c/l;)V
    .locals 0

    invoke-static {p0}, Llive/hms/video/utils/j;->f(Lkotlin/u/c/l;)V

    return-void
.end method

.method private static final d(Lkotlin/u/c/l;)V
    .locals 7

    const-string v0, "$task"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/utils/j$a;

    const/4 v0, 0x0

    invoke-direct {v4, p0, v0}, Llive/hms/video/utils/j$a;-><init>(Lkotlin/u/c/l;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method private static final f(Lkotlin/u/c/l;)V
    .locals 7

    const-string v0, "$task"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/utils/j$b;

    const/4 v0, 0x0

    invoke-direct {v4, p0, v0}, Llive/hms/video/utils/j$b;-><init>(Lkotlin/u/c/l;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method


# virtual methods
.method public final c(JLjava/util/concurrent/TimeUnit;Lkotlin/u/c/l;)Ljava/util/concurrent/ScheduledFuture;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "task"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->b:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, Llive/hms/video/utils/a;

    invoke-direct {v1, p4}, Llive/hms/video/utils/a;-><init>(Lkotlin/u/c/l;)V

    invoke-interface {v0, v1, p1, p2, p3}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object p1

    const-string p2, "executor.schedule({\n    HMSCoroutineScope.launch { task() }\n  }, delay, unit)"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final e(JLjava/util/concurrent/TimeUnit;Lkotlin/u/c/l;)Ljava/util/concurrent/ScheduledFuture;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "task"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->b:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v2, Llive/hms/video/utils/b;

    invoke-direct {v2, p4}, Llive/hms/video/utils/b;-><init>(Lkotlin/u/c/l;)V

    move-wide v3, p1

    move-wide v5, p1

    move-object v7, p3

    invoke-interface/range {v1 .. v7}, Ljava/util/concurrent/ScheduledExecutorService;->scheduleWithFixedDelay(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object p1

    const-string p2, "executor.scheduleWithFixedDelay({\n    HMSCoroutineScope.launch { task() }\n  }, delay, delay, unit)"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public j()Lkotlin/t/g;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->c:Lkotlinx/coroutines/p1;

    return-object v0
.end method
