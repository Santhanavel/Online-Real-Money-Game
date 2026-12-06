.class final Llive/hms/video/e/o$u$a;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o$u;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/o0;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.SDKDelegate$preview$2$1"
    f = "SDKDelegate.kt"
    l = {
        0x2d0
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field private synthetic e:Ljava/lang/Object;

.field final synthetic f:Llive/hms/video/sdk/models/h;

.field final synthetic g:Llive/hms/video/e/o;

.field final synthetic h:Llive/hms/video/e/g;

.field final synthetic i:Llive/hms/video/sdk/models/b;


# direct methods
.method constructor <init>(Llive/hms/video/sdk/models/h;Llive/hms/video/e/o;Llive/hms/video/e/g;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/h;",
            "Llive/hms/video/e/o;",
            "Llive/hms/video/e/g;",
            "Llive/hms/video/sdk/models/b;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$u$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$u$a;->f:Llive/hms/video/sdk/models/h;

    iput-object p2, p0, Llive/hms/video/e/o$u$a;->g:Llive/hms/video/e/o;

    iput-object p3, p0, Llive/hms/video/e/o$u$a;->h:Llive/hms/video/e/g;

    iput-object p4, p0, Llive/hms/video/e/o$u$a;->i:Llive/hms/video/sdk/models/b;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$u$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$u$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$u$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance v6, Llive/hms/video/e/o$u$a;

    iget-object v1, p0, Llive/hms/video/e/o$u$a;->f:Llive/hms/video/sdk/models/h;

    iget-object v2, p0, Llive/hms/video/e/o$u$a;->g:Llive/hms/video/e/o;

    iget-object v3, p0, Llive/hms/video/e/o$u$a;->h:Llive/hms/video/e/g;

    iget-object v4, p0, Llive/hms/video/e/o$u$a;->i:Llive/hms/video/sdk/models/b;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Llive/hms/video/e/o$u$a;-><init>(Llive/hms/video/sdk/models/h;Llive/hms/video/e/o;Llive/hms/video/e/g;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    iput-object p1, v6, Llive/hms/video/e/o$u$a;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v8, p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, v8, Llive/hms/video/e/o$u$a;->d:I

    const/4 v2, 0x1

    const/4 v9, 0x0

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, v8, Llive/hms/video/e/o$u$a;->c:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/e/o;

    iget-object v1, v8, Llive/hms/video/e/o$u$a;->b:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/sdk/models/b;

    iget-object v2, v8, Llive/hms/video/e/o$u$a;->e:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/e/o;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v11, v1

    move-object/from16 v1, p1

    goto/16 :goto_1

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object v1, v8, Llive/hms/video/e/o$u$a;->e:Ljava/lang/Object;

    move-object v10, v1

    check-cast v10, Lkotlinx/coroutines/o0;

    .line 4
    :try_start_1
    iget-object v1, v8, Llive/hms/video/e/o$u$a;->f:Llive/hms/video/sdk/models/h;

    if-nez v1, :cond_2

    move-object v0, v9

    goto/16 :goto_4

    :cond_2
    iget-object v7, v8, Llive/hms/video/e/o$u$a;->g:Llive/hms/video/e/o;

    iget-object v1, v8, Llive/hms/video/e/o$u$a;->h:Llive/hms/video/e/g;

    iget-object v6, v8, Llive/hms/video/e/o$u$a;->i:Llive/hms/video/sdk/models/b;

    iget-object v3, v8, Llive/hms/video/e/o$u$a;->f:Llive/hms/video/sdk/models/h;

    .line 5
    invoke-static {v7, v1}, Llive/hms/video/e/o;->c0(Llive/hms/video/e/o;Llive/hms/video/e/g;)V

    .line 6
    invoke-static {v7}, Llive/hms/video/e/o;->q(Llive/hms/video/e/o;)Lkotlinx/coroutines/v0;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {v1, v9, v2, v9}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 7
    :goto_0
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object v11

    const/4 v12, 0x0

    new-instance v13, Llive/hms/video/e/o$u$a$a;

    invoke-direct {v13, v7, v9}, Llive/hms/video/e/o$u$a$a;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    const/4 v14, 0x2

    const/4 v15, 0x0

    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/h;->b(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/v0;

    move-result-object v1

    invoke-static {v7, v1}, Llive/hms/video/e/o;->f0(Llive/hms/video/e/o;Lkotlinx/coroutines/v0;)V

    .line 8
    invoke-static {v7}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v1

    invoke-virtual {v6}, Llive/hms/video/sdk/models/b;->a()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v6}, Llive/hms/video/sdk/models/b;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v10

    sget-object v11, Llive/hms/video/sdk/models/enums/RetrySchedulerState;->PREVIEW:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    invoke-static {v7}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object v12

    iput-object v7, v8, Llive/hms/video/e/o$u$a;->e:Ljava/lang/Object;

    iput-object v6, v8, Llive/hms/video/e/o$u$a;->b:Ljava/lang/Object;

    iput-object v7, v8, Llive/hms/video/e/o$u$a;->c:Ljava/lang/Object;

    iput v2, v8, Llive/hms/video/e/o$u$a;->d:I

    move-object v2, v4

    move-object v3, v5

    move-object v4, v10

    move-object v5, v11

    move-object v10, v6

    move-object v6, v12

    move-object v11, v7

    move-object/from16 v7, p0

    invoke-interface/range {v1 .. v7}, Llive/hms/video/f/b;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/enums/RetrySchedulerState;Llive/hms/video/sdk/models/w;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, v11

    move-object v2, v0

    move-object v11, v10

    :goto_1
    check-cast v1, Llive/hms/video/signal/c/b;

    invoke-static {v0, v1}, Llive/hms/video/e/o;->e0(Llive/hms/video/e/o;Llive/hms/video/signal/c/b;)V

    .line 9
    invoke-static {v2}, Llive/hms/video/e/o;->I(Llive/hms/video/e/o;)Llive/hms/video/e/r;

    move-result-object v10

    .line 10
    invoke-static {v2}, Llive/hms/video/e/o;->n(Llive/hms/video/e/o;)Llive/hms/video/signal/c/b;

    move-result-object v0

    if-nez v0, :cond_5

    :goto_2
    move-object v12, v9

    goto :goto_3

    :cond_5
    invoke-virtual {v0}, Llive/hms/video/signal/c/b;->c()Llive/hms/video/signal/c/g;

    move-result-object v0

    if-nez v0, :cond_6

    goto :goto_2

    :cond_6
    invoke-virtual {v0}, Llive/hms/video/signal/c/g;->b()Llive/hms/video/signal/c/d;

    move-result-object v0

    move-object v12, v0

    .line 11
    :goto_3
    invoke-static {v2}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v13

    .line 12
    invoke-static {v2}, Llive/hms/video/e/o;->j(Llive/hms/video/e/o;)Llive/hms/video/e/g;

    move-result-object v14

    .line 13
    invoke-static {v2}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v0

    invoke-interface {v0}, Llive/hms/video/f/b;->v()Llive/hms/video/b/c;

    move-result-object v15

    .line 14
    new-instance v0, Llive/hms/video/e/o$u$a$b;

    invoke-direct {v0, v2}, Llive/hms/video/e/o$u$a$b;-><init>(Llive/hms/video/e/o;)V

    const/16 v17, 0x0

    const/16 v18, 0x40

    const/16 v19, 0x0

    move-object/from16 v16, v0

    .line 15
    invoke-static/range {v10 .. v19}, Llive/hms/video/e/r;->f(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlinx/coroutines/o0;ILjava/lang/Object;)V

    .line 16
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    :goto_4
    if-nez v0, :cond_7

    const-string v0, "SDKDelegate"

    const-string v1, "Local Peer is null"

    .line 17
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_5

    :catch_0
    move-exception v0

    .line 18
    iget-object v1, v8, Llive/hms/video/e/o$u$a;->g:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/w;->g(Z)V

    .line 19
    iget-object v1, v8, Llive/hms/video/e/o$u$a;->h:Llive/hms/video/e/g;

    invoke-interface {v1, v0}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 20
    iget-object v0, v8, Llive/hms/video/e/o$u$a;->g:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0, v9}, Llive/hms/video/e/p;->L(Llive/hms/video/sdk/models/q;)V

    .line 21
    :cond_7
    :goto_5
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$u$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
