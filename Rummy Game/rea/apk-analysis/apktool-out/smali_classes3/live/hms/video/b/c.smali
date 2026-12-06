.class public final Llive/hms/video/b/c;
.super Ljava/lang/Object;
.source "AnalyticsEventsService.kt"


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

.field private final c:Llive/hms/video/g/a;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:Ljava/lang/String;

.field private final g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Llive/hms/video/b/e;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Ljava/util/Deque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Deque<",
            "Llive/hms/video/b/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "level"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/b/c;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Llive/hms/video/b/c;->b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 4
    new-instance p2, Llive/hms/video/g/a;

    invoke-direct {p2, p1}, Llive/hms/video/g/a;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Llive/hms/video/b/c;->c:Llive/hms/video/g/a;

    const-string p1, ""

    .line 5
    iput-object p1, p0, Llive/hms/video/b/c;->d:Ljava/lang/String;

    .line 6
    iput-object p1, p0, Llive/hms/video/b/c;->e:Ljava/lang/String;

    .line 7
    iput-object p1, p0, Llive/hms/video/b/c;->f:Ljava/lang/String;

    .line 8
    invoke-direct {p0}, Llive/hms/video/b/c;->e()V

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llive/hms/video/b/c;->g:Ljava/util/ArrayList;

    .line 10
    new-instance p1, Ljava/util/LinkedList;

    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    iput-object p1, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/b/c;)Llive/hms/video/g/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/b/c;->c:Llive/hms/video/g/a;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/b/c;)Ljava/util/Deque;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    return-object p0
.end method

.method private final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/b/c;->c:Llive/hms/video/g/a;

    iget-object v1, p0, Llive/hms/video/b/c;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Llive/hms/video/g/a;->c(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public final c(Llive/hms/video/b/e;)Z
    .locals 1

    const-string v0, "transport"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/b/c;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final declared-synchronized d()V
    .locals 15
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HardwareIds"
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->isEmpty()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_0

    .line 2
    monitor-exit p0

    return-void

    .line 3
    :cond_0
    :try_start_1
    iget-object v0, p0, Llive/hms/video/b/c;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 4
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v2, "AnalyticsEventsService"

    const-string v3, "No valid signalling api found to flush analytics, trying to send via REST API"

    invoke-virtual {v0, v2, v3}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->peekFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/b/a;

    if-nez v0, :cond_1

    goto/16 :goto_2

    .line 6
    :cond_1
    invoke-virtual {v0}, Llive/hms/video/b/a;->d()J

    move-result-wide v3

    .line 7
    sget-object v2, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    const-string v5, "event"

    invoke-static {v0, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Llive/hms/video/utils/l;->e(Llive/hms/video/b/a;)Ljava/lang/String;

    move-result-object v5

    .line 8
    sget-object v2, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    iget-object v6, p0, Llive/hms/video/b/c;->a:Landroid/content/Context;

    invoke-virtual {v2, v6}, Llive/hms/video/utils/l;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    .line 9
    invoke-virtual {v0}, Llive/hms/video/b/a;->b()Ljava/lang/String;

    move-result-object v9

    .line 10
    iget-object v10, p0, Llive/hms/video/b/c;->d:Ljava/lang/String;

    .line 11
    iget-object v11, p0, Llive/hms/video/b/c;->f:Ljava/lang/String;

    .line 12
    invoke-virtual {v0}, Llive/hms/video/b/a;->c()Ljava/util/HashMap;

    move-result-object v8

    .line 13
    iget-object v12, p0, Llive/hms/video/b/c;->e:Ljava/lang/String;

    .line 14
    new-instance v0, Llive/hms/video/database/d/a;

    const/4 v7, 0x0

    const/16 v13, 0x8

    const/4 v14, 0x0

    move-object v2, v0

    invoke-direct/range {v2 .. v14}, Llive/hms/video/database/d/a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 15
    invoke-static {}, Lkotlinx/coroutines/d1;->b()Lkotlinx/coroutines/i0;

    move-result-object v2

    invoke-static {v2}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    new-instance v6, Llive/hms/video/b/c$a;

    invoke-direct {v6, p0, v0, v1}, Llive/hms/video/b/c$a;-><init>(Llive/hms/video/b/c;Llive/hms/video/database/d/a;Lkotlin/t/d;)V

    const/4 v7, 0x3

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_2

    :cond_2
    const-string v0, "AnalyticsEventsService"

    const-string v2, "Sending analytics via websocket"

    .line 16
    invoke-static {v0, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    iget-object v0, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 18
    :goto_0
    :try_start_2
    iget-object v2, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    if-eqz v2, :cond_4

    .line 19
    iget-object v2, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    invoke-interface {v2}, Ljava/util/Deque;->removeFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/b/a;

    .line 20
    iget-object v3, p0, Llive/hms/video/b/c;->g:Ljava/util/ArrayList;

    .line 21
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llive/hms/video/b/e;

    const-string v5, "event"

    .line 22
    invoke-static {v2, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v4, v2}, Llive/hms/video/b/e;->t(Llive/hms/video/b/a;)V

    goto :goto_1

    .line 23
    :cond_3
    invoke-static {}, Lkotlinx/coroutines/d1;->b()Lkotlinx/coroutines/i0;

    move-result-object v3

    invoke-static {v3}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x0

    new-instance v7, Llive/hms/video/b/c$b;

    invoke-direct {v7, p0, v2, v1}, Llive/hms/video/b/c$b;-><init>(Llive/hms/video/b/c;Llive/hms/video/b/a;Lkotlin/t/d;)V

    const/4 v8, 0x3

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_0

    .line 24
    :cond_4
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 26
    :goto_2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v1

    .line 27
    :try_start_4
    monitor-exit v0

    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized f(Llive/hms/video/b/a;)Llive/hms/video/b/c;
    .locals 3

    monitor-enter p0

    :try_start_0
    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/b/a;->a()Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v1, p0, Llive/hms/video/b/c;->b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-gt v0, v1, :cond_0

    const-string v0, "AnalyticsEventsService"

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " queued"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    invoke-interface {v0, p1}, Ljava/util/Deque;->addLast(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    invoke-interface {p1}, Ljava/util/Deque;->size()I

    move-result p1

    const/16 v0, 0x64

    if-le p1, v0, :cond_0

    .line 5
    iget-object p1, p0, Llive/hms/video/b/c;->h:Ljava/util/Deque;

    invoke-interface {p1}, Ljava/util/Deque;->removeFirst()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Llive/hms/video/b/a;

    const-string v0, "AnalyticsEventsService"

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Max buffer size reached, removing "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " to accommodate new events"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    :cond_0
    monitor-exit p0

    return-object p0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final g(Llive/hms/video/b/e;)Z
    .locals 1

    const-string v0, "transport"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/b/c;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    if-nez p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    iput-object p1, p0, Llive/hms/video/b/c;->e:Ljava/lang/String;

    :goto_0
    if-nez p2, :cond_1

    goto :goto_1

    .line 2
    :cond_1
    iput-object p2, p0, Llive/hms/video/b/c;->d:Ljava/lang/String;

    :goto_1
    if-nez p3, :cond_2

    goto :goto_2

    .line 3
    :cond_2
    iput-object p3, p0, Llive/hms/video/b/c;->f:Ljava/lang/String;

    :goto_2
    return-void
.end method
