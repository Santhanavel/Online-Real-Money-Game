.class final Llive/hms/video/e/o$b0;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->L0(Llive/hms/video/sdk/models/i;Llive/hms/video/e/f;)V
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
    c = "live.hms.video.sdk.SDKDelegate$send$1"
    f = "SDKDelegate.kt"
    l = {
        0x43d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/sdk/models/i;

.field final synthetic d:Llive/hms/video/e/o;

.field final synthetic e:Llive/hms/video/e/f;


# direct methods
.method constructor <init>(Llive/hms/video/sdk/models/i;Llive/hms/video/e/o;Llive/hms/video/e/f;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/i;",
            "Llive/hms/video/e/o;",
            "Llive/hms/video/e/f;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$b0;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$b0;->c:Llive/hms/video/sdk/models/i;

    iput-object p2, p0, Llive/hms/video/e/o$b0;->d:Llive/hms/video/e/o;

    iput-object p3, p0, Llive/hms/video/e/o$b0;->e:Llive/hms/video/e/f;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$b0;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$b0;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$b0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/o$b0;

    iget-object v0, p0, Llive/hms/video/e/o$b0;->c:Llive/hms/video/sdk/models/i;

    iget-object v1, p0, Llive/hms/video/e/o$b0;->d:Llive/hms/video/e/o;

    iget-object v2, p0, Llive/hms/video/e/o$b0;->e:Llive/hms/video/e/f;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/e/o$b0;-><init>(Llive/hms/video/sdk/models/i;Llive/hms/video/e/o;Llive/hms/video/e/f;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$b0;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_3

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
    :try_start_1
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    iget-object v1, p0, Llive/hms/video/e/o$b0;->c:Llive/hms/video/sdk/models/i;

    invoke-virtual {v1}, Llive/hms/video/sdk/models/i;->b()Llive/hms/video/sdk/models/j;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/sdk/models/j;->b()Ljava/util/List;

    move-result-object v1

    .line 6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llive/hms/video/sdk/models/z/b;

    .line 7
    invoke-virtual {v3}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v3

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_2
    new-instance v1, Llive/hms/video/signal/d/c/a$q;

    .line 9
    new-instance v3, Llive/hms/video/sdk/models/k$a;

    .line 10
    iget-object v4, p0, Llive/hms/video/e/o$b0;->c:Llive/hms/video/sdk/models/i;

    invoke-virtual {v4}, Llive/hms/video/sdk/models/i;->a()Ljava/lang/String;

    move-result-object v4

    .line 11
    iget-object v5, p0, Llive/hms/video/e/o$b0;->c:Llive/hms/video/sdk/models/i;

    invoke-virtual {v5}, Llive/hms/video/sdk/models/i;->e()Ljava/lang/String;

    move-result-object v5

    .line 12
    invoke-direct {v3, v4, v5}, Llive/hms/video/sdk/models/k$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    iget-object v4, p0, Llive/hms/video/e/o$b0;->c:Llive/hms/video/sdk/models/i;

    invoke-virtual {v4}, Llive/hms/video/sdk/models/i;->b()Llive/hms/video/sdk/models/j;

    move-result-object v4

    invoke-virtual {v4}, Llive/hms/video/sdk/models/j;->a()Llive/hms/video/sdk/models/l;

    move-result-object v4

    if-nez v4, :cond_3

    const/4 v4, 0x0

    goto :goto_1

    :cond_3
    invoke-virtual {v4}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v4

    .line 14
    :goto_1
    invoke-direct {v1, v3, v4, p1}, Llive/hms/video/signal/d/c/a$q;-><init>(Llive/hms/video/sdk/models/k$a;Ljava/lang/String;Ljava/util/List;)V

    .line 15
    iget-object p1, p0, Llive/hms/video/e/o$b0;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object p1

    iput v2, p0, Llive/hms/video/e/o$b0;->b:I

    invoke-interface {p1, v1, p0}, Llive/hms/video/f/b;->l(Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    .line 16
    :cond_4
    :goto_2
    iget-object p1, p0, Llive/hms/video/e/o$b0;->e:Llive/hms/video/e/f;

    iget-object v0, p0, Llive/hms/video/e/o$b0;->c:Llive/hms/video/sdk/models/i;

    invoke-interface {p1, v0}, Llive/hms/video/e/f;->l(Llive/hms/video/sdk/models/i;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    .line 17
    :goto_3
    iget-object v0, p0, Llive/hms/video/e/o$b0;->e:Llive/hms/video/e/f;

    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 18
    :goto_4
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$b0;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
