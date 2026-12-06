.class final Llive/hms/video/e/o$f;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->p0(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;)V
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
    c = "live.hms.video.sdk.SDKDelegate$changeTrackState$2"
    f = "SDKDelegate.kt"
    l = {
        0x472
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/o;

.field final synthetic d:Z

.field final synthetic e:Llive/hms/video/media/tracks/HMSTrackType;

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Llive/hms/video/e/d;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Z",
            "Llive/hms/video/media/tracks/HMSTrackType;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$f;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$f;->c:Llive/hms/video/e/o;

    iput-boolean p2, p0, Llive/hms/video/e/o$f;->d:Z

    iput-object p3, p0, Llive/hms/video/e/o$f;->e:Llive/hms/video/media/tracks/HMSTrackType;

    iput-object p4, p0, Llive/hms/video/e/o$f;->f:Ljava/lang/String;

    iput-object p5, p0, Llive/hms/video/e/o$f;->g:Ljava/util/List;

    iput-object p6, p0, Llive/hms/video/e/o$f;->h:Llive/hms/video/e/d;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$f;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$f;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 8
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

    new-instance p1, Llive/hms/video/e/o$f;

    iget-object v1, p0, Llive/hms/video/e/o$f;->c:Llive/hms/video/e/o;

    iget-boolean v2, p0, Llive/hms/video/e/o$f;->d:Z

    iget-object v3, p0, Llive/hms/video/e/o$f;->e:Llive/hms/video/media/tracks/HMSTrackType;

    iget-object v4, p0, Llive/hms/video/e/o$f;->f:Ljava/lang/String;

    iget-object v5, p0, Llive/hms/video/e/o$f;->g:Ljava/util/List;

    iget-object v6, p0, Llive/hms/video/e/o$f;->h:Llive/hms/video/e/d;

    move-object v0, p1

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Llive/hms/video/e/o$f;-><init>(Llive/hms/video/e/o;ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$f;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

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
    iget-object p1, p0, Llive/hms/video/e/o$f;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v3

    iget-boolean v4, p0, Llive/hms/video/e/o$f;->d:Z

    iget-object v5, p0, Llive/hms/video/e/o$f;->e:Llive/hms/video/media/tracks/HMSTrackType;

    iget-object v6, p0, Llive/hms/video/e/o$f;->f:Ljava/lang/String;

    iget-object v7, p0, Llive/hms/video/e/o$f;->g:Ljava/util/List;

    iget-object p1, p0, Llive/hms/video/e/o$f;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->o()Ljava/lang/String;

    move-result-object v8

    iput v2, p0, Llive/hms/video/e/o$f;->b:I

    move-object v9, p0

    invoke-interface/range {v3 .. v9}, Llive/hms/video/f/b;->e(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 5
    :cond_2
    :goto_0
    iget-object p1, p0, Llive/hms/video/e/o$f;->h:Llive/hms/video/e/d;

    invoke-interface {p1}, Llive/hms/video/e/d;->onSuccess()V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    .line 6
    :goto_1
    iget-object v0, p0, Llive/hms/video/e/o$f;->h:Llive/hms/video/e/d;

    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 7
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$f;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
