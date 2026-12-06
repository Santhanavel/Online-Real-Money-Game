.class final Llive/hms/video/f/d$d;
.super Lkotlin/t/j/a/k;
.source "RetryScheduler.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/d;->e(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/l<",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.transport.RetryScheduler$schedule$future$1"
    f = "RetryScheduler.kt"
    l = {
        0xc3,
        0xd5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Llive/hms/video/transport/models/TransportFailureCategory;

.field final synthetic e:Llive/hms/video/f/d;

.field final synthetic f:J

.field final synthetic g:Z

.field final synthetic h:Llive/hms/video/error/HMSException;

.field final synthetic i:J

.field final synthetic j:Lkotlinx/coroutines/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/w<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/u/c/l;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/f/d;JZLlive/hms/video/error/HMSException;JLkotlinx/coroutines/w;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            "Llive/hms/video/f/d;",
            "JZ",
            "Llive/hms/video/error/HMSException;",
            "J",
            "Lkotlinx/coroutines/w<",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/d$d;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/d$d;->c:Lkotlin/u/c/l;

    iput-object p2, p0, Llive/hms/video/f/d$d;->d:Llive/hms/video/transport/models/TransportFailureCategory;

    iput-object p3, p0, Llive/hms/video/f/d$d;->e:Llive/hms/video/f/d;

    iput-wide p4, p0, Llive/hms/video/f/d$d;->f:J

    iput-boolean p6, p0, Llive/hms/video/f/d$d;->g:Z

    iput-object p7, p0, Llive/hms/video/f/d$d;->h:Llive/hms/video/error/HMSException;

    iput-wide p8, p0, Llive/hms/video/f/d$d;->i:J

    iput-object p10, p0, Llive/hms/video/f/d$d;->j:Lkotlinx/coroutines/w;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p11}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Llive/hms/video/f/d$d;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/f/d$d;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, v0}, Llive/hms/video/f/d$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Lkotlin/t/d;)Lkotlin/t/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance v12, Llive/hms/video/f/d$d;

    iget-object v1, p0, Llive/hms/video/f/d$d;->c:Lkotlin/u/c/l;

    iget-object v2, p0, Llive/hms/video/f/d$d;->d:Llive/hms/video/transport/models/TransportFailureCategory;

    iget-object v3, p0, Llive/hms/video/f/d$d;->e:Llive/hms/video/f/d;

    iget-wide v4, p0, Llive/hms/video/f/d$d;->f:J

    iget-boolean v6, p0, Llive/hms/video/f/d$d;->g:Z

    iget-object v7, p0, Llive/hms/video/f/d$d;->h:Llive/hms/video/error/HMSException;

    iget-wide v8, p0, Llive/hms/video/f/d$d;->i:J

    iget-object v10, p0, Llive/hms/video/f/d$d;->j:Lkotlinx/coroutines/w;

    move-object v0, v12

    move-object v11, p1

    invoke-direct/range {v0 .. v11}, Llive/hms/video/f/d$d;-><init>(Lkotlin/u/c/l;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/f/d;JZLlive/hms/video/error/HMSException;JLkotlinx/coroutines/w;Lkotlin/t/d;)V

    return-object v12
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/t/d;

    invoke-virtual {p0, p1}, Llive/hms/video/f/d$d;->a(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/f/d$d;->b:I

    const-string v2, "RetryScheduler"

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto/16 :goto_3

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    :try_start_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_2
    iget-object p1, p0, Llive/hms/video/f/d$d;->c:Lkotlin/u/c/l;

    iput v4, p0, Llive/hms/video/f/d$d;->b:I

    invoke-interface {p1, p0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_2

    .line 5
    :goto_1
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v5, 0x5b

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v5, p0, Llive/hms/video/f/d$d;->d:Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, "] Un-caught exception "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " in retry-task, initiating retry"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v4, p1}, Llive/hms/video/utils/HMSLogger;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    :goto_2
    if-eqz p1, :cond_5

    .line 6
    iget-object p1, p0, Llive/hms/video/f/d$d;->e:Llive/hms/video/f/d;

    invoke-static {p1}, Llive/hms/video/f/d;->a(Llive/hms/video/f/d;)Ljava/util/HashMap;

    move-result-object p1

    iget-object v0, p0, Llive/hms/video/f/d$d;->d:Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast p1, Lkotlinx/coroutines/w;

    iget-wide v0, p0, Llive/hms/video/f/d$d;->f:J

    invoke-static {v0, v1}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    .line 7
    iget-boolean p1, p0, Llive/hms/video/f/d$d;->g:Z

    if-eqz p1, :cond_4

    iget-object p1, p0, Llive/hms/video/f/d$d;->e:Llive/hms/video/f/d;

    invoke-static {p1}, Llive/hms/video/f/d;->b(Llive/hms/video/f/d;)Lkotlin/u/c/p;

    move-result-object p1

    sget-object v0, Llive/hms/video/transport/models/TransportState;->Joined:Llive/hms/video/transport/models/TransportState;

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_4
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "schedule: ["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/f/d$d;->d:Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "] [failedRetryCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p0, Llive/hms/video/f/d$d;->f:J

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "] Recovered \u267b\ufe0f"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-virtual {p1, v2, v0}, Llive/hms/video/utils/HMSLogger;->e(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_4

    .line 11
    :cond_5
    :try_start_3
    iget-object p1, p0, Llive/hms/video/f/d$d;->e:Llive/hms/video/f/d;

    iget-object v4, p0, Llive/hms/video/f/d$d;->d:Llive/hms/video/transport/models/TransportFailureCategory;

    iget-object v5, p0, Llive/hms/video/f/d$d;->h:Llive/hms/video/error/HMSException;

    iget-boolean v6, p0, Llive/hms/video/f/d$d;->g:Z

    iget-object v7, p0, Llive/hms/video/f/d$d;->c:Lkotlin/u/c/l;

    iget-wide v8, p0, Llive/hms/video/f/d$d;->i:J

    iget-wide v10, p0, Llive/hms/video/f/d$d;->f:J

    const/4 v12, 0x0

    iput v3, p0, Llive/hms/video/f/d$d;->b:I

    move-object v3, p1

    move-object v13, p0

    invoke-static/range {v3 .. v13}, Llive/hms/video/f/d;->c(Llive/hms/video/f/d;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    if-ne p1, v0, :cond_6

    return-object v0

    .line 12
    :goto_3
    iget-object v0, p0, Llive/hms/video/f/d$d;->j:Lkotlinx/coroutines/w;

    invoke-interface {v0, p1}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    .line 13
    :cond_6
    :goto_4
    iget-object p1, p0, Llive/hms/video/f/d$d;->j:Lkotlinx/coroutines/w;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-interface {p1, v0}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    .line 14
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
