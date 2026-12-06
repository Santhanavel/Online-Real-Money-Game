.class final Llive/hms/video/e/o$z;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->K0(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;)V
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
    c = "live.hms.video.sdk.SDKDelegate$roleChangeRequest$1"
    f = "SDKDelegate.kt"
    l = {
        0x33c,
        0x33e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/sdk/models/l;

.field final synthetic d:Llive/hms/video/e/o;

.field final synthetic e:Llive/hms/video/sdk/models/z/b;

.field final synthetic f:Z

.field final synthetic g:Llive/hms/video/e/d;


# direct methods
.method constructor <init>(Llive/hms/video/sdk/models/l;Llive/hms/video/e/o;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/l;",
            "Llive/hms/video/e/o;",
            "Llive/hms/video/sdk/models/z/b;",
            "Z",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$z;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$z;->c:Llive/hms/video/sdk/models/l;

    iput-object p2, p0, Llive/hms/video/e/o$z;->d:Llive/hms/video/e/o;

    iput-object p3, p0, Llive/hms/video/e/o$z;->e:Llive/hms/video/sdk/models/z/b;

    iput-boolean p4, p0, Llive/hms/video/e/o$z;->f:Z

    iput-object p5, p0, Llive/hms/video/e/o$z;->g:Llive/hms/video/e/d;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$z;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$z;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/o$z;

    iget-object v1, p0, Llive/hms/video/e/o$z;->c:Llive/hms/video/sdk/models/l;

    iget-object v2, p0, Llive/hms/video/e/o$z;->d:Llive/hms/video/e/o;

    iget-object v3, p0, Llive/hms/video/e/o$z;->e:Llive/hms/video/sdk/models/z/b;

    iget-boolean v4, p0, Llive/hms/video/e/o$z;->f:Z

    iget-object v5, p0, Llive/hms/video/e/o$z;->g:Llive/hms/video/e/d;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Llive/hms/video/e/o$z;-><init>(Llive/hms/video/sdk/models/l;Llive/hms/video/e/o;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$z;->b:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    :goto_0
    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_1
    iget-object p1, p0, Llive/hms/video/e/o$z;->c:Llive/hms/video/sdk/models/l;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->l()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 5
    iget-object p1, p0, Llive/hms/video/e/o$z;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/e/o$z;->c:Llive/hms/video/sdk/models/l;

    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Llive/hms/video/e/o$z;->e:Llive/hms/video/sdk/models/z/b;

    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v2

    iput v3, p0, Llive/hms/video/e/o$z;->b:I

    invoke-interface {p1, v1, v2, v3, p0}, Llive/hms/video/f/b;->u(Ljava/lang/String;Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    .line 6
    :cond_3
    iget-object p1, p0, Llive/hms/video/e/o$z;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/e/o$z;->c:Llive/hms/video/sdk/models/l;

    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Llive/hms/video/e/o$z;->e:Llive/hms/video/sdk/models/z/b;

    invoke-virtual {v3}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v3

    iget-boolean v4, p0, Llive/hms/video/e/o$z;->f:Z

    iput v2, p0, Llive/hms/video/e/o$z;->b:I

    invoke-interface {p1, v1, v3, v4, p0}, Llive/hms/video/f/b;->u(Ljava/lang/String;Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    .line 7
    :cond_4
    :goto_1
    iget-object p1, p0, Llive/hms/video/e/o$z;->g:Llive/hms/video/e/d;

    invoke-interface {p1}, Llive/hms/video/e/d;->onSuccess()V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_3

    .line 8
    :goto_2
    iget-object v0, p0, Llive/hms/video/e/o$z;->g:Llive/hms/video/e/d;

    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 9
    :goto_3
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$z;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
