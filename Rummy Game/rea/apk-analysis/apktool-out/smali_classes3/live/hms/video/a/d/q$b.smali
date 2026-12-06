.class final Llive/hms/video/a/d/q$b;
.super Lkotlin/t/j/a/k;
.source "WebRtcStatsMonitor.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/q;-><init>(Llive/hms/video/f/b;JLkotlinx/coroutines/o0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/flow/f<",
        "-",
        "Llive/hms/video/a/d/i;",
        ">;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.WebRtcStatsMonitor$statsFlow$1"
    f = "WebRtcStatsMonitor.kt"
    l = {
        0x1b,
        0x1b,
        0x1c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Llive/hms/video/a/d/q;


# direct methods
.method constructor <init>(Llive/hms/video/a/d/q;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/q;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/q$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/q$b;->e:Llive/hms/video/a/d/q;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-",
            "Llive/hms/video/a/d/i;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/q$b;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/a/d/q$b;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/a/d/q$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance v0, Llive/hms/video/a/d/q$b;

    iget-object v1, p0, Llive/hms/video/a/d/q$b;->e:Llive/hms/video/a/d/q;

    invoke-direct {v0, v1, p2}, Llive/hms/video/a/d/q$b;-><init>(Llive/hms/video/a/d/q;Lkotlin/t/d;)V

    iput-object p1, v0, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/a/d/q$b;->c:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/flow/f;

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
    iget-object v1, p0, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/flow/f;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object v6, v1

    move-object v1, v0

    move-object v0, p0

    goto :goto_3

    :cond_2
    iget-object v1, p0, Llive/hms/video/a/d/q$b;->b:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/flow/f;

    iget-object v5, p0, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    check-cast v5, Lkotlinx/coroutines/flow/f;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object v6, v5

    move-object v5, v1

    move-object v1, v0

    move-object v0, p0

    goto :goto_2

    :cond_3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/flow/f;

    move-object v1, p1

    :goto_0
    move-object p1, p0

    .line 4
    :goto_1
    iget-object v5, p1, Llive/hms/video/a/d/q$b;->e:Llive/hms/video/a/d/q;

    iput-object v1, p1, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    iput-object v1, p1, Llive/hms/video/a/d/q$b;->b:Ljava/lang/Object;

    iput v4, p1, Llive/hms/video/a/d/q$b;->c:I

    invoke-static {v5, p1}, Llive/hms/video/a/d/q;->b(Llive/hms/video/a/d/q;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v0, :cond_4

    return-object v0

    :cond_4
    move-object v6, v1

    move-object v1, v0

    move-object v0, p1

    move-object p1, v5

    move-object v5, v6

    :goto_2
    iput-object v6, v0, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    const/4 v7, 0x0

    iput-object v7, v0, Llive/hms/video/a/d/q$b;->b:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/a/d/q$b;->c:I

    invoke-interface {v5, p1, v0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    .line 5
    :cond_5
    :goto_3
    iget-object p1, v0, Llive/hms/video/a/d/q$b;->e:Llive/hms/video/a/d/q;

    invoke-static {p1}, Llive/hms/video/a/d/q;->a(Llive/hms/video/a/d/q;)J

    move-result-wide v7

    iput-object v6, v0, Llive/hms/video/a/d/q$b;->d:Ljava/lang/Object;

    iput v2, v0, Llive/hms/video/a/d/q$b;->c:I

    invoke-static {v7, v8, v0}, Lkotlinx/coroutines/y0;->a(JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    return-object v1

    :cond_6
    move-object p1, v0

    move-object v0, v1

    move-object v1, v6

    goto :goto_1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/flow/f;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/q$b;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
