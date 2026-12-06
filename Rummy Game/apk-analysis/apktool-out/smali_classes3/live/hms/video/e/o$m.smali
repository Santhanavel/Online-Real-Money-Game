.class final Llive/hms/video/e/o$m;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->A0(Llive/hms/video/sdk/models/b;Llive/hms/video/e/i;Lkotlin/t/d;)Ljava/lang/Object;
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
    c = "live.hms.video.sdk.SDKDelegate$join$2"
    f = "SDKDelegate.kt"
    l = {
        0x2f7,
        0x2ff
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Llive/hms/video/e/o;

.field final synthetic e:Llive/hms/video/e/i;

.field final synthetic f:Llive/hms/video/sdk/models/b;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Llive/hms/video/e/i;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Llive/hms/video/e/i;",
            "Llive/hms/video/sdk/models/b;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$m;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    iput-object p2, p0, Llive/hms/video/e/o$m;->e:Llive/hms/video/e/i;

    iput-object p3, p0, Llive/hms/video/e/o$m;->f:Llive/hms/video/sdk/models/b;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$m;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$m;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 3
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

    new-instance p1, Llive/hms/video/e/o$m;

    iget-object v0, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    iget-object v1, p0, Llive/hms/video/e/o$m;->e:Llive/hms/video/e/i;

    iget-object v2, p0, Llive/hms/video/e/o$m;->f:Llive/hms/video/sdk/models/b;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/e/o$m;-><init>(Llive/hms/video/e/o;Llive/hms/video/e/i;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$m;->c:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/e/o$m;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/sdk/models/h;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_1

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    iget-object v0, p0, Llive/hms/video/e/o$m;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/error/HMSException;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->h(Llive/hms/video/e/o;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 5
    sget-object v5, Llive/hms/video/error/ErrorFactory$e;->a:Llive/hms/video/error/ErrorFactory$e;

    .line 6
    sget-object v6, Llive/hms/video/error/ErrorFactory$Action;->JOIN:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0xe

    const/4 v11, 0x0

    invoke-static/range {v5 .. v11}, Llive/hms/video/error/ErrorFactory$e;->b(Llive/hms/video/error/ErrorFactory$e;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 7
    iget-object v0, p0, Llive/hms/video/e/o$m;->e:Llive/hms/video/e/i;

    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 8
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 9
    :cond_3
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object p1

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {p1, v1}, Llive/hms/video/sdk/models/w;->m(Llive/hms/video/sdk/models/EVENT_TYPE;)V

    .line 10
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->q(Llive/hms/video/e/o;)Lkotlinx/coroutines/v0;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_0

    :cond_4
    invoke-static {p1, v4, v3, v4}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 11
    :goto_0
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->I(Llive/hms/video/e/o;)Llive/hms/video/e/r;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/r;->close()V

    .line 12
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    iget-object v1, p0, Llive/hms/video/e/o$m;->e:Llive/hms/video/e/i;

    invoke-static {p1, v1}, Llive/hms/video/e/o;->a0(Llive/hms/video/e/o;Llive/hms/video/e/j;)V

    .line 13
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    iget-object v1, p0, Llive/hms/video/e/o$m;->e:Llive/hms/video/e/i;

    invoke-static {p1, v1}, Llive/hms/video/e/o;->d0(Llive/hms/video/e/o;Llive/hms/video/e/i;)V

    .line 14
    :try_start_0
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/e/o$m;->f:Llive/hms/video/sdk/models/b;

    invoke-virtual {p1, v1}, Llive/hms/video/e/p;->C(Llive/hms/video/sdk/models/b;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p1

    if-nez p1, :cond_5

    move-object v0, p1

    move-object p1, v4

    goto :goto_1

    .line 16
    :cond_5
    iget-object v6, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    iget-object v7, p0, Llive/hms/video/e/o$m;->f:Llive/hms/video/sdk/models/b;

    iget-object v9, p0, Llive/hms/video/e/o$m;->e:Llive/hms/video/e/i;

    .line 17
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-virtual {v1}, Llive/hms/video/utils/j;->j()Lkotlin/t/g;

    move-result-object v1

    new-instance v3, Llive/hms/video/e/o$m$a;

    const/4 v10, 0x0

    move-object v5, v3

    move-object v8, p1

    invoke-direct/range {v5 .. v10}, Llive/hms/video/e/o$m$a;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/b;Llive/hms/video/sdk/models/h;Llive/hms/video/e/i;Lkotlin/t/d;)V

    iput-object p1, p0, Llive/hms/video/e/o$m;->b:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/e/o$m;->c:I

    invoke-static {v1, v3, p0}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_6

    return-object v0

    :cond_6
    move-object v0, p1

    move-object p1, v1

    :goto_1
    if-nez p1, :cond_7

    const-string p1, "SDKDelegate"

    const-string v1, "Local Peer is null"

    .line 18
    invoke-static {p1, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    :cond_7
    iget-object p1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v5

    iget-object p1, p0, Llive/hms/video/e/o$m;->f:Llive/hms/video/sdk/models/b;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/b;->a()Ljava/lang/String;

    move-result-object v6

    if-nez v0, :cond_8

    goto :goto_2

    :cond_8
    invoke-virtual {v0}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v4

    :goto_2
    move-object v7, v4

    const/4 v8, 0x0

    const/4 v9, 0x4

    const/4 v10, 0x0

    invoke-static/range {v5 .. v10}, Llive/hms/video/f/b$a;->b(Llive/hms/video/f/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 20
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :catch_0
    move-exception p1

    .line 21
    iget-object v1, p0, Llive/hms/video/e/o$m;->d:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object v1

    sget-object v2, Llive/hms/video/sdk/models/EVENT_TYPE;->JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    const/4 v2, 0x0

    iput-object p1, p0, Llive/hms/video/e/o$m;->b:Ljava/lang/Object;

    iput v3, p0, Llive/hms/video/e/o$m;->c:I

    invoke-virtual {v1, v2, p0}, Llive/hms/video/sdk/models/w;->l(ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_9

    return-object v0

    :cond_9
    move-object v0, p1

    .line 22
    :goto_3
    iget-object p1, p0, Llive/hms/video/e/o$m;->e:Llive/hms/video/e/i;

    invoke-interface {p1, v0}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 23
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$m;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
