.class public final Llive/hms/video/f/d;
.super Ljava/lang/Object;
.source "RetryScheduler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/f/d$a;,
        Llive/hms/video/f/d$b;
    }
.end annotation


# static fields
.field public static final f:Llive/hms/video/f/d$a;


# instance fields
.field private final a:Llive/hms/video/b/c;

.field private final b:Lkotlin/u/c/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/p<",
            "Llive/hms/video/transport/models/TransportState;",
            "Llive/hms/video/error/HMSException;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            "Lkotlinx/coroutines/w<",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;>;"
        }
    .end annotation
.end field

.field private e:Llive/hms/video/sdk/models/enums/RetrySchedulerState;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/f/d$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/f/d$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/f/d;->f:Llive/hms/video/f/d$a;

    return-void
.end method

.method public constructor <init>(Llive/hms/video/b/c;Lkotlin/u/c/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/b/c;",
            "Lkotlin/u/c/p<",
            "-",
            "Llive/hms/video/transport/models/TransportState;",
            "-",
            "Llive/hms/video/error/HMSException;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    const-string v0, "analyticsEventsService"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onStateChange"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/f/d;->a:Llive/hms/video/b/c;

    .line 3
    iput-object p2, p0, Llive/hms/video/f/d;->b:Lkotlin/u/c/p;

    .line 4
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Llive/hms/video/f/d;->c:Ljava/util/HashMap;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llive/hms/video/f/d;->d:Ljava/util/ArrayList;

    .line 6
    sget-object p1, Llive/hms/video/sdk/models/enums/RetrySchedulerState;->PREVIEW:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    iput-object p1, p0, Llive/hms/video/f/d;->e:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/f/d;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/d;->c:Ljava/util/HashMap;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/f/d;)Lkotlin/u/c/p;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/d;->b:Lkotlin/u/c/p;

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/f/d;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p10}, Llive/hms/video/f/d;->e(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final e(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            "Llive/hms/video/error/HMSException;",
            "Z",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;JJZ",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p10

    instance-of v4, v3, Llive/hms/video/f/d$c;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Llive/hms/video/f/d$c;

    iget v5, v4, Llive/hms/video/f/d$c;->q:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Llive/hms/video/f/d$c;->q:I

    goto :goto_0

    :cond_0
    new-instance v4, Llive/hms/video/f/d$c;

    invoke-direct {v4, v0, v3}, Llive/hms/video/f/d$c;-><init>(Llive/hms/video/f/d;Lkotlin/t/d;)V

    :goto_0
    iget-object v3, v4, Llive/hms/video/f/d$c;->o:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v5

    .line 1
    iget v6, v4, Llive/hms/video/f/d$c;->q:I

    const/4 v7, 0x3

    const/4 v8, 0x2

    const-string v10, "RetryScheduler"

    const/4 v11, 0x1

    if-eqz v6, :cond_4

    if-eq v6, v11, :cond_3

    if-eq v6, v8, :cond_2

    if-ne v6, v7, :cond_1

    iget-object v1, v4, Llive/hms/video/f/d$c;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/ScheduledFuture;

    iget-object v2, v4, Llive/hms/video/f/d$c;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/d;

    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_9

    .line 2
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_2
    iget v1, v4, Llive/hms/video/f/d$c;->n:I

    iget v2, v4, Llive/hms/video/f/d$c;->m:I

    iget v6, v4, Llive/hms/video/f/d$c;->l:I

    iget-wide v13, v4, Llive/hms/video/f/d$c;->k:J

    iget-wide v7, v4, Llive/hms/video/f/d$c;->j:J

    iget-boolean v15, v4, Llive/hms/video/f/d$c;->i:Z

    iget-object v9, v4, Llive/hms/video/f/d$c;->h:Ljava/lang/Object;

    check-cast v9, Lkotlinx/coroutines/w;

    iget-object v9, v4, Llive/hms/video/f/d$c;->g:Ljava/lang/Object;

    check-cast v9, Llive/hms/video/transport/models/TransportFailureCategory;

    iget-object v12, v4, Llive/hms/video/f/d$c;->f:Ljava/lang/Object;

    check-cast v12, [Llive/hms/video/transport/models/TransportFailureCategory;

    iget-object v11, v4, Llive/hms/video/f/d$c;->e:Ljava/lang/Object;

    check-cast v11, [Llive/hms/video/transport/models/TransportFailureCategory;

    move/from16 p1, v1

    iget-object v1, v4, Llive/hms/video/f/d$c;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/u/c/l;

    move-object/from16 p2, v1

    iget-object v1, v4, Llive/hms/video/f/d$c;->c:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/error/HMSException;

    move-object/from16 p3, v1

    iget-object v1, v4, Llive/hms/video/f/d$c;->b:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/transport/models/TransportFailureCategory;

    move-object/from16 p4, v1

    iget-object v1, v4, Llive/hms/video/f/d$c;->a:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/f/d;

    :try_start_0
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move/from16 v16, v2

    move/from16 v17, v6

    move-object v3, v11

    move-object v0, v12

    move/from16 v11, p1

    move-object/from16 v6, p2

    move-object/from16 v2, p3

    move-object v12, v1

    move-object/from16 v1, p4

    move/from16 v28, v15

    move-object v15, v4

    move/from16 v4, v28

    goto/16 :goto_4

    :catch_0
    move-object/from16 v2, p3

    move-object v12, v1

    move-object v0, v5

    move-object/from16 v5, p2

    move-object/from16 v1, p4

    goto/16 :goto_7

    :cond_3
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "schedule: category="

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, " error="

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v10, v3}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p9, :cond_7

    .line 5
    iget-object v3, v0, Llive/hms/video/f/d;->c:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlinx/coroutines/w;

    if-eqz v3, :cond_6

    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "schedule: Already a task for "

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " scheduled, waiting for its completion"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v10, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v6, 0x1

    .line 7
    iput v6, v4, Llive/hms/video/f/d$c;->q:I

    invoke-interface {v3, v4}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v5, :cond_5

    return-object v5

    .line 8
    :cond_5
    :goto_1
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;

    return-object v1

    :cond_6
    const/4 v6, 0x1

    .line 9
    iget-object v3, v0, Llive/hms/video/f/d;->c:Ljava/util/HashMap;

    const/4 v7, 0x0

    invoke-static {v7, v6, v7}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v8

    invoke-interface {v3, v1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v3, 0x0

    .line 10
    invoke-virtual {v2, v3}, Llive/hms/video/error/HMSException;->f(Z)V

    .line 11
    invoke-direct {v0, v2, v1}, Llive/hms/video/f/d;->h(Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;)V

    goto :goto_2

    :cond_7
    const/4 v3, 0x0

    .line 12
    :goto_2
    sget-object v6, Llive/hms/video/transport/models/TransportFailureCategory;->Companion:Llive/hms/video/transport/models/TransportFailureCategory$a;

    invoke-virtual {v6}, Llive/hms/video/transport/models/TransportFailureCategory$a;->a()Ljava/util/HashMap;

    move-result-object v6

    invoke-virtual {v6, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Llive/hms/video/transport/models/TransportFailureCategory;

    if-nez v6, :cond_8

    new-array v6, v3, [Llive/hms/video/transport/models/TransportFailureCategory;

    .line 13
    :cond_8
    array-length v7, v6

    move-wide/from16 v8, p7

    move-object v12, v0

    move-object v13, v4

    move-object/from16 p1, v5

    move-object v0, v6

    move-object v3, v0

    move v11, v7

    const/4 v14, 0x0

    const/4 v15, 0x0

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-wide/from16 v6, p5

    :goto_3
    if-ge v14, v11, :cond_b

    move/from16 p2, v11

    aget-object v11, v0, v14

    add-int/lit8 v14, v14, 0x1

    move/from16 p3, v14

    .line 14
    :try_start_1
    iget-object v14, v12, Llive/hms/video/f/d;->c:Ljava/util/HashMap;

    invoke-virtual {v14, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lkotlinx/coroutines/w;

    if-nez v14, :cond_9

    move/from16 v11, p2

    move/from16 v14, p3

    goto :goto_3

    :cond_9
    move/from16 p4, v15

    .line 15
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4

    move-wide/from16 p5, v8

    :try_start_2
    const-string v8, "schedule: Suspending retry task of "

    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v8, ", waiting for "

    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v8, " to recover"

    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v10, v8}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    iput-object v12, v13, Llive/hms/video/f/d$c;->a:Ljava/lang/Object;

    iput-object v1, v13, Llive/hms/video/f/d$c;->b:Ljava/lang/Object;

    iput-object v2, v13, Llive/hms/video/f/d$c;->c:Ljava/lang/Object;

    iput-object v5, v13, Llive/hms/video/f/d$c;->d:Ljava/lang/Object;

    iput-object v3, v13, Llive/hms/video/f/d$c;->e:Ljava/lang/Object;

    iput-object v0, v13, Llive/hms/video/f/d$c;->f:Ljava/lang/Object;

    iput-object v11, v13, Llive/hms/video/f/d$c;->g:Ljava/lang/Object;

    iput-object v14, v13, Llive/hms/video/f/d$c;->h:Ljava/lang/Object;

    iput-boolean v4, v13, Llive/hms/video/f/d$c;->i:Z

    iput-wide v6, v13, Llive/hms/video/f/d$c;->j:J
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    move-wide/from16 v8, p5

    :try_start_3
    iput-wide v8, v13, Llive/hms/video/f/d$c;->k:J

    move/from16 v15, p4

    iput v15, v13, Llive/hms/video/f/d$c;->l:I

    move-object/from16 p4, v0

    move/from16 v0, p3

    iput v0, v13, Llive/hms/video/f/d$c;->m:I

    move/from16 p3, v0

    move/from16 v0, p2

    iput v0, v13, Llive/hms/video/f/d$c;->n:I

    move/from16 p2, v0

    const/4 v0, 0x2

    iput v0, v13, Llive/hms/video/f/d$c;->q:I

    invoke-interface {v14, v13}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v14
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    move-object/from16 v0, p1

    if-ne v14, v0, :cond_a

    return-object v0

    :cond_a
    move/from16 v16, p3

    move/from16 v17, v15

    move-object v15, v13

    move-wide v13, v8

    move-object v9, v11

    move/from16 v11, p2

    move-wide v7, v6

    move-object v6, v5

    move-object v5, v0

    move-object/from16 v0, p4

    :goto_4
    move-object/from16 p1, v0

    .line 17
    :try_start_4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    move-object/from16 p2, v2

    :try_start_5
    const-string v2, "schedule: Resuming retry task of "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " as "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " is recovered"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 p1, v5

    move-object v5, v6

    move-wide v6, v7

    move-wide v8, v13

    move-object v13, v15

    move/from16 v14, v16

    move/from16 v15, v17

    goto/16 :goto_3

    :catch_1
    move-object/from16 v2, p2

    goto :goto_5

    :catch_2
    move-object/from16 p2, v2

    :goto_5
    move-object v11, v3

    move-object v0, v5

    move-object v5, v6

    move-object/from16 v28, v15

    move v15, v4

    move-object/from16 v4, v28

    goto :goto_7

    :catch_3
    move-object/from16 v0, p1

    move-wide/from16 v8, p5

    goto :goto_6

    :catch_4
    move-object/from16 v0, p1

    :goto_6
    move v15, v4

    move-object v4, v13

    move-wide v13, v8

    move-object v9, v11

    move-object v11, v3

    move-wide v7, v6

    .line 18
    :goto_7
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "schedule: Stopping retry task of "

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, " as it\'s dependency "

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, " failed to recover"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v10, v3}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v17, v5

    move-object v3, v11

    move-wide/from16 v20, v13

    move/from16 v22, v15

    const/4 v6, 0x1

    move-object v14, v0

    move-object v0, v2

    move-object v13, v4

    move-object v2, v12

    goto :goto_8

    :cond_b
    move-object/from16 v0, p1

    move-object v14, v0

    move-object v0, v2

    move/from16 v22, v4

    move-object/from16 v17, v5

    move-wide/from16 v20, v8

    move-object v2, v12

    move-wide v7, v6

    move v6, v15

    .line 19
    :goto_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long v4, v4, v20

    cmp-long v9, v4, v7

    if-gez v9, :cond_f

    if-eqz v6, :cond_c

    goto/16 :goto_a

    :cond_c
    if-eqz v22, :cond_d

    .line 20
    iget-object v3, v2, Llive/hms/video/f/d;->b:Lkotlin/u/c/p;

    sget-object v4, Llive/hms/video/transport/models/TransportState;->Reconnecting:Llive/hms/video/transport/models/TransportState;

    invoke-interface {v3, v4, v0}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    :cond_d
    sget-object v3, Llive/hms/video/f/d;->f:Llive/hms/video/f/d$a;

    invoke-static {v3, v1}, Llive/hms/video/f/d$a;->a(Llive/hms/video/f/d$a;Llive/hms/video/transport/models/TransportFailureCategory;)J

    move-result-wide v3

    .line 22
    sget-object v5, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 23
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "schedule: ["

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v9, "] Scheduling retry task in "

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v9, "ms"

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 24
    invoke-virtual {v5, v10, v6}, Llive/hms/video/utils/HMSLogger;->e(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v5, 0x1

    const/4 v6, 0x0

    .line 25
    invoke-static {v6, v5, v6}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v5

    .line 26
    sget-object v6, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-static {}, Llive/hms/video/utils/i;->b()Ljava/util/concurrent/TimeUnit;

    move-result-object v9

    new-instance v10, Llive/hms/video/f/d$d;

    const/16 v27, 0x0

    move-object/from16 v16, v10

    move-object/from16 v18, v1

    move-object/from16 v19, v2

    move-object/from16 v23, v0

    move-wide/from16 v24, v7

    move-object/from16 v26, v5

    invoke-direct/range {v16 .. v27}, Llive/hms/video/f/d$d;-><init>(Lkotlin/u/c/l;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/f/d;JZLlive/hms/video/error/HMSException;JLkotlinx/coroutines/w;Lkotlin/t/d;)V

    invoke-virtual {v6, v3, v4, v9, v10}, Llive/hms/video/utils/j;->c(JLjava/util/concurrent/TimeUnit;Lkotlin/u/c/l;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object v1

    .line 27
    iget-object v0, v2, Llive/hms/video/f/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    iput-object v2, v13, Llive/hms/video/f/d$c;->a:Ljava/lang/Object;

    iput-object v1, v13, Llive/hms/video/f/d$c;->b:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, v13, Llive/hms/video/f/d$c;->c:Ljava/lang/Object;

    iput-object v0, v13, Llive/hms/video/f/d$c;->d:Ljava/lang/Object;

    iput-object v0, v13, Llive/hms/video/f/d$c;->e:Ljava/lang/Object;

    iput-object v0, v13, Llive/hms/video/f/d$c;->f:Ljava/lang/Object;

    iput-object v0, v13, Llive/hms/video/f/d$c;->g:Ljava/lang/Object;

    iput-object v0, v13, Llive/hms/video/f/d$c;->h:Ljava/lang/Object;

    const/4 v0, 0x3

    iput v0, v13, Llive/hms/video/f/d$c;->q:I

    invoke-interface {v5, v13}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v14, :cond_e

    return-object v14

    .line 29
    :cond_e
    :goto_9
    iget-object v0, v2, Llive/hms/video/f/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 30
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0

    .line 31
    :cond_f
    :goto_a
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Llive/hms/video/error/HMSException;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ". ["

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, "] Could not recover in "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, " milli seconds."

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Llive/hms/video/error/HMSException;->e(Ljava/lang/String;)V

    if-eqz v6, :cond_11

    .line 32
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Llive/hms/video/error/HMSException;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " Could not recover all of it\'s required dependencies - ["

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    new-instance v5, Ljava/util/ArrayList;

    array-length v6, v3

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    array-length v6, v3

    const/4 v9, 0x0

    :goto_b
    if-ge v9, v6, :cond_10

    aget-object v7, v3, v9

    add-int/lit8 v9, v9, 0x1

    .line 35
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_b

    .line 36
    :cond_10
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v3, 0x5d

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Llive/hms/video/error/HMSException;->e(Ljava/lang/String;)V

    .line 37
    :cond_11
    iget-object v3, v2, Llive/hms/video/f/d;->c:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast v3, Lkotlinx/coroutines/w;

    invoke-interface {v3, v0}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    const/4 v3, 0x1

    .line 38
    invoke-virtual {v0, v3}, Llive/hms/video/error/HMSException;->f(Z)V

    .line 39
    invoke-direct {v2, v0, v1}, Llive/hms/video/f/d;->h(Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;)V

    if-eqz v22, :cond_12

    .line 40
    iget-object v1, v2, Llive/hms/video/f/d;->b:Lkotlin/u/c/p;

    sget-object v2, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    invoke-interface {v1, v2, v0}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0

    .line 42
    :cond_12
    throw v0
.end method

.method public static synthetic g(Llive/hms/video/f/d;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JLkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 10

    and-int/lit8 v0, p8, 0x10

    if-eqz v0, :cond_0

    const-wide/32 v0, 0xea60

    move-wide v7, v0

    goto :goto_0

    :cond_0
    move-wide v7, p5

    :goto_0
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    move-object v6, p4

    move-object/from16 v9, p7

    .line 1
    invoke-virtual/range {v2 .. v9}, Llive/hms/video/f/d;->f(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private final h(Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;)V
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/f/d$b;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_4

    const/4 v0, 0x2

    if-eq p2, v0, :cond_3

    const/4 v0, 0x3

    if-eq p2, v0, :cond_2

    const/4 v0, 0x4

    if-eq p2, v0, :cond_1

    const/4 p1, 0x5

    if-ne p2, p1, :cond_0

    .line 2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 3
    :cond_1
    sget-object p2, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    iget-object v0, p0, Llive/hms/video/f/d;->e:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    invoke-virtual {p2, p1, v0}, Llive/hms/video/b/b;->c(Llive/hms/video/error/HMSException;Llive/hms/video/sdk/models/enums/RetrySchedulerState;)Llive/hms/video/b/a;

    move-result-object p1

    goto :goto_0

    .line 4
    :cond_2
    sget-object p2, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {p2, p1}, Llive/hms/video/b/b;->o(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_3
    sget-object p2, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {p2, p1}, Llive/hms/video/b/b;->l(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_4
    sget-object p2, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    iget-object v0, p0, Llive/hms/video/f/d;->e:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    invoke-virtual {p2, p1, v0}, Llive/hms/video/b/b;->e(Llive/hms/video/error/HMSException;Llive/hms/video/sdk/models/enums/RetrySchedulerState;)Llive/hms/video/b/a;

    move-result-object p1

    .line 7
    :goto_0
    instance-of p2, p1, Llive/hms/video/b/a;

    if-eqz p2, :cond_5

    .line 8
    iget-object p2, p0, Llive/hms/video/f/d;->a:Llive/hms/video/b/c;

    check-cast p1, Llive/hms/video/b/a;

    invoke-virtual {p2, p1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {p2}, Llive/hms/video/b/c;->d()V

    :cond_5
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/f/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/ScheduledFuture;

    const/4 v2, 0x1

    .line 2
    invoke-interface {v1, v2}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Llive/hms/video/f/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public final f(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JLkotlin/t/d;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            "Llive/hms/video/error/HMSException;",
            "Z",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;J",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    const/4 v9, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move-wide/from16 v5, p5

    move-object/from16 v10, p7

    invoke-direct/range {v0 .. v10}, Llive/hms/video/f/d;->e(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0
.end method

.method public final i(Llive/hms/video/sdk/models/enums/RetrySchedulerState;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/f/d;->e:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    return-void
.end method
