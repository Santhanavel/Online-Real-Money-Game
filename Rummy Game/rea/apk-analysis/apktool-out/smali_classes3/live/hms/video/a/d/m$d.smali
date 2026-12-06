.class final Llive/hms/video/a/d/m$d;
.super Lkotlin/t/j/a/k;
.source "TrackDegradation.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/m;->W(JLkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;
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
        "Lkotlinx/coroutines/z1;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3"
    f = "TrackDegradation.kt"
    l = {
        0x90,
        0x92
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Llive/hms/video/a/d/m;

.field final synthetic e:J

.field final synthetic f:Lkotlin/u/c/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/a<",
            "Llive/hms/video/sdk/managers/DegradationRunState;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Llive/hms/video/a/d/m;JLkotlin/u/c/a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/m;",
            "J",
            "Lkotlin/u/c/a<",
            "+",
            "Llive/hms/video/sdk/managers/DegradationRunState;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/m$d;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    iput-wide p2, p0, Llive/hms/video/a/d/m$d;->e:J

    iput-object p4, p0, Llive/hms/video/a/d/m$d;->f:Lkotlin/u/c/a;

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
            "Lkotlinx/coroutines/z1;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/m$d;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/a/d/m$d;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/a/d/m$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/a/d/m$d;

    iget-object v1, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    iget-wide v2, p0, Llive/hms/video/a/d/m$d;->e:J

    iget-object v4, p0, Llive/hms/video/a/d/m$d;->f:Lkotlin/u/c/a;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Llive/hms/video/a/d/m$d;-><init>(Llive/hms/video/a/d/m;JLkotlin/u/c/a;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/a/d/m$d;->c:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/a/d/m$d;->b:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/flow/e;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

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

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->p(Llive/hms/video/a/d/m;)J

    move-result-wide v4

    iput v3, p0, Llive/hms/video/a/d/m$d;->c:I

    invoke-static {v4, v5, p0}, Lkotlinx/coroutines/y0;->a(JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    .line 5
    :cond_3
    :goto_0
    iget-object p1, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    iget-wide v3, p0, Llive/hms/video/a/d/m$d;->e:J

    iget-object v1, p0, Llive/hms/video/a/d/m$d;->f:Lkotlin/u/c/a;

    invoke-virtual {p1, v3, v4, v1}, Llive/hms/video/a/d/m;->Y(JLkotlin/u/c/a;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 6
    iget-object v1, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    iput-object p1, p0, Llive/hms/video/a/d/m$d;->b:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/a/d/m$d;->c:I

    invoke-static {v1, p0}, Llive/hms/video/a/d/m;->w(Llive/hms/video/a/d/m;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, p1

    move-object p1, v1

    :goto_1
    new-instance v1, Llive/hms/video/a/d/m$d$a;

    iget-object v2, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Llive/hms/video/a/d/m$d$a;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    invoke-static {v0, p1, v1}, Lkotlinx/coroutines/flow/g;->x(Lkotlinx/coroutines/flow/e;Ljava/lang/Object;Lkotlin/u/c/q;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 7
    iget-object v0, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    invoke-static {v0}, Llive/hms/video/a/d/m;->E(Llive/hms/video/a/d/m;)Lkotlinx/coroutines/flow/e;

    move-result-object v0

    .line 8
    new-instance v1, Llive/hms/video/a/d/m$d$b;

    invoke-direct {v1, v3}, Llive/hms/video/a/d/m$d$b;-><init>(Lkotlin/t/d;)V

    .line 9
    invoke-static {p1, v0, v1}, Lkotlinx/coroutines/flow/g;->n(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/e;Lkotlin/u/c/q;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 10
    new-instance v0, Llive/hms/video/sdk/managers/r$a;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x64

    const/4 v8, 0x3

    const/4 v9, 0x0

    move-object v4, v0

    invoke-direct/range {v4 .. v9}, Llive/hms/video/sdk/managers/r$a;-><init>(Llive/hms/video/sdk/managers/r$b;Ljava/lang/Long;IILkotlin/u/d/g;)V

    new-instance v1, Llive/hms/video/a/d/m$d$c;

    iget-object v2, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    invoke-direct {v1, v2, v3}, Llive/hms/video/a/d/m$d$c;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    invoke-static {p1, v0, v1}, Lkotlinx/coroutines/flow/g;->x(Lkotlinx/coroutines/flow/e;Ljava/lang/Object;Lkotlin/u/c/q;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 11
    new-instance v0, Llive/hms/video/a/d/m$d$d;

    iget-object v1, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    invoke-direct {v0, v1, v3}, Llive/hms/video/a/d/m$d$d;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    invoke-static {p1, v0}, Lkotlinx/coroutines/flow/g;->v(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 12
    iget-object v0, p0, Llive/hms/video/a/d/m$d;->d:Llive/hms/video/a/d/m;

    invoke-static {v0}, Llive/hms/video/a/d/m;->g(Llive/hms/video/a/d/m;)Lkotlinx/coroutines/o0;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlinx/coroutines/flow/g;->p(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/o0;)Lkotlinx/coroutines/z1;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/m$d;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
