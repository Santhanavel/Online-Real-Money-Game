.class final Llive/hms/video/e/o$e;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->o0(Llive/hms/video/media/tracks/i;ZLlive/hms/video/e/d;)V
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
    c = "live.hms.video.sdk.SDKDelegate$changeTrackState$1"
    f = "SDKDelegate.kt"
    l = {
        0x462
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Llive/hms/video/e/o;

.field final synthetic e:Llive/hms/video/media/tracks/i;

.field final synthetic f:Llive/hms/video/e/d;

.field final synthetic g:Z


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;ZLkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Llive/hms/video/media/tracks/i;",
            "Llive/hms/video/e/d;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$e;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$e;->d:Llive/hms/video/e/o;

    iput-object p2, p0, Llive/hms/video/e/o$e;->e:Llive/hms/video/media/tracks/i;

    iput-object p3, p0, Llive/hms/video/e/o$e;->f:Llive/hms/video/e/d;

    iput-boolean p4, p0, Llive/hms/video/e/o$e;->g:Z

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$e;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$e;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 6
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

    new-instance p1, Llive/hms/video/e/o$e;

    iget-object v1, p0, Llive/hms/video/e/o$e;->d:Llive/hms/video/e/o;

    iget-object v2, p0, Llive/hms/video/e/o$e;->e:Llive/hms/video/media/tracks/i;

    iget-object v3, p0, Llive/hms/video/e/o$e;->f:Llive/hms/video/e/d;

    iget-boolean v4, p0, Llive/hms/video/e/o$e;->g:Z

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Llive/hms/video/e/o$e;-><init>(Llive/hms/video/e/o;Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;ZLkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$e;->c:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/e/o$e;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/e/d;

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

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
    iget-object p1, p0, Llive/hms/video/e/o$e;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/e/o$e;->e:Llive/hms/video/media/tracks/i;

    invoke-virtual {v1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Llive/hms/video/e/p;->r(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    iget-object v1, p0, Llive/hms/video/e/o$e;->d:Llive/hms/video/e/o;

    iget-object v3, p0, Llive/hms/video/e/o$e;->e:Llive/hms/video/media/tracks/i;

    iget-boolean v4, p0, Llive/hms/video/e/o$e;->g:Z

    iget-object v5, p0, Llive/hms/video/e/o$e;->f:Llive/hms/video/e/d;

    .line 5
    invoke-static {v1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object p1

    if-eqz v4, :cond_3

    const/4 v4, 0x1

    goto :goto_0

    :cond_3
    const/4 v4, 0x0

    :goto_0
    iput-object v5, p0, Llive/hms/video/e/o$e;->b:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/e/o$e;->c:I

    invoke-interface {v1, v3, p1, v4, p0}, Llive/hms/video/f/b;->b(Llive/hms/video/media/tracks/i;Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, v5

    .line 6
    :goto_1
    invoke-interface {v0}, Llive/hms/video/e/d;->onSuccess()V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    .line 7
    iget-object v0, p0, Llive/hms/video/e/o$e;->f:Llive/hms/video/e/d;

    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 8
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$e;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
