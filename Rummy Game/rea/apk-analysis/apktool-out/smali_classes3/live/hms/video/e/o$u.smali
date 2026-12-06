.class final Llive/hms/video/e/o$u;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->F0(Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;Lkotlin/t/d;)Ljava/lang/Object;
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
    c = "live.hms.video.sdk.SDKDelegate$preview$2"
    f = "SDKDelegate.kt"
    l = {
        0x2bb
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/o;

.field final synthetic d:Llive/hms/video/e/g;

.field final synthetic e:Llive/hms/video/sdk/models/b;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Llive/hms/video/e/g;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Llive/hms/video/e/g;",
            "Llive/hms/video/sdk/models/b;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$u;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    iput-object p2, p0, Llive/hms/video/e/o$u;->d:Llive/hms/video/e/g;

    iput-object p3, p0, Llive/hms/video/e/o$u;->e:Llive/hms/video/sdk/models/b;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$u;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$u;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$u;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/o$u;

    iget-object v0, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    iget-object v1, p0, Llive/hms/video/e/o$u;->d:Llive/hms/video/e/g;

    iget-object v2, p0, Llive/hms/video/e/o$u;->e:Llive/hms/video/sdk/models/b;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/e/o$u;-><init>(Llive/hms/video/e/o;Llive/hms/video/e/g;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$u;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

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
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->h(Llive/hms/video/e/o;)Z

    move-result p1

    if-nez p1, :cond_2

    .line 5
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    iget-object v1, p0, Llive/hms/video/e/o$u;->d:Llive/hms/video/e/g;

    invoke-static {p1, v1}, Llive/hms/video/e/o;->a0(Llive/hms/video/e/o;Llive/hms/video/e/j;)V

    .line 6
    :cond_2
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/w;->p()V

    .line 7
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object p1

    invoke-interface {p1}, Llive/hms/video/f/b;->o()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 8
    sget-object v3, Llive/hms/video/error/ErrorFactory$e;->a:Llive/hms/video/error/ErrorFactory$e;

    .line 9
    sget-object v4, Llive/hms/video/error/ErrorFactory$Action;->PREVIEW:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xe

    const/4 v9, 0x0

    invoke-static/range {v3 .. v9}, Llive/hms/video/error/ErrorFactory$e;->d(Llive/hms/video/error/ErrorFactory$e;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 10
    iget-object v0, p0, Llive/hms/video/e/o$u;->d:Llive/hms/video/e/g;

    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 11
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 12
    :cond_3
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    const/4 v1, 0x0

    invoke-static {p1, v1}, Llive/hms/video/e/o;->g0(Llive/hms/video/e/o;Z)V

    .line 13
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/e/o$u;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {p1, v1}, Llive/hms/video/e/p;->C(Llive/hms/video/sdk/models/b;)V

    .line 14
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v4

    .line 15
    iget-object p1, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v5

    iget-object p1, p0, Llive/hms/video/e/o$u;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/b;->a()Ljava/lang/String;

    move-result-object v6

    if-nez v4, :cond_4

    const/4 p1, 0x0

    goto :goto_0

    :cond_4
    invoke-virtual {v4}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object p1

    :goto_0
    move-object v7, p1

    const/4 v8, 0x0

    const/4 v9, 0x4

    const/4 v10, 0x0

    invoke-static/range {v5 .. v10}, Llive/hms/video/f/b$a;->b(Llive/hms/video/f/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 16
    sget-object p1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-virtual {p1}, Llive/hms/video/utils/j;->j()Lkotlin/t/g;

    move-result-object p1

    new-instance v1, Llive/hms/video/e/o$u$a;

    iget-object v5, p0, Llive/hms/video/e/o$u;->c:Llive/hms/video/e/o;

    iget-object v6, p0, Llive/hms/video/e/o$u;->d:Llive/hms/video/e/g;

    iget-object v7, p0, Llive/hms/video/e/o$u;->e:Llive/hms/video/sdk/models/b;

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, Llive/hms/video/e/o$u$a;-><init>(Llive/hms/video/sdk/models/h;Llive/hms/video/e/o;Llive/hms/video/e/g;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    iput v2, p0, Llive/hms/video/e/o$u;->b:I

    invoke-static {p1, v1, p0}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    .line 17
    :cond_5
    :goto_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$u;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
