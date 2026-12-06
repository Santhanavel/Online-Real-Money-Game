.class final Llive/hms/video/media/tracks/e$a;
.super Lkotlin/t/j/a/k;
.source "HMSLocalVideoTrack.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/media/tracks/e;->y(Z)V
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
    c = "live.hms.video.media.tracks.HMSLocalVideoTrack$setMute$1"
    f = "HMSLocalVideoTrack.kt"
    l = {
        0x70
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/media/tracks/e;

.field final synthetic d:Z


# direct methods
.method constructor <init>(Llive/hms/video/media/tracks/e;ZLkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/e;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/media/tracks/e$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    iput-boolean p2, p0, Llive/hms/video/media/tracks/e$a;->d:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/media/tracks/e$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/media/tracks/e$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/media/tracks/e$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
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

    new-instance p1, Llive/hms/video/media/tracks/e$a;

    iget-object v0, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    iget-boolean v1, p0, Llive/hms/video/media/tracks/e$a;->d:Z

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/media/tracks/e$a;-><init>(Llive/hms/video/media/tracks/e;ZLkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/media/tracks/e$a;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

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
    iget-object p1, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    iget-boolean v1, p0, Llive/hms/video/media/tracks/e$a;->d:Z

    xor-int/2addr v1, v2

    iput v2, p0, Llive/hms/video/media/tracks/e$a;->b:I

    invoke-virtual {p1, v1, p0}, Llive/hms/video/media/tracks/i;->k(ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 5
    :cond_2
    :goto_0
    iget-object p1, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/e;->v()Llive/hms/video/signal/a;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    sget-object v0, Llive/hms/video/sdk/models/k$z;->h:Llive/hms/video/sdk/models/k$z$a;

    iget-object v1, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    invoke-virtual {v0, v1}, Llive/hms/video/sdk/models/k$z$a;->a(Llive/hms/video/media/tracks/i;)Llive/hms/video/sdk/models/k$z;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v0}, Llive/hms/video/signal/a;->u(Ljava/util/List;)V

    :goto_1
    const-wide/16 v0, 0x64

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 7
    iget-boolean p1, p0, Llive/hms/video/media/tracks/e$a;->d:Z

    if-eqz p1, :cond_4

    iget-object p1, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    invoke-static {p1}, Llive/hms/video/media/tracks/e;->s(Llive/hms/video/media/tracks/e;)Llive/hms/video/media/tracks/b;

    move-result-object p1

    invoke-interface {p1}, Llive/hms/video/media/tracks/b;->stop()V

    goto :goto_2

    .line 8
    :cond_4
    iget-object p1, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    invoke-static {p1}, Llive/hms/video/media/tracks/e;->s(Llive/hms/video/media/tracks/e;)Llive/hms/video/media/tracks/b;

    move-result-object p1

    invoke-interface {p1}, Llive/hms/video/media/tracks/b;->start()V

    .line 9
    :goto_2
    iget-object p1, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/e;->t()Lkotlin/u/c/l;

    move-result-object p1

    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    iget-object v0, p0, Llive/hms/video/media/tracks/e$a;->c:Llive/hms/video/media/tracks/e;

    invoke-interface {p1, v0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    :goto_3
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/media/tracks/e$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
