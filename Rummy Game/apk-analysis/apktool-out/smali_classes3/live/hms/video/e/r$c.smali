.class final Llive/hms/video/e/r$c;
.super Lkotlin/t/j/a/k;
.source "SpeedTestUseCase.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/r;->c(Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlinx/coroutines/o0;)V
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
    c = "live.hms.video.sdk.SpeedTestUseCase$speedTestAndNotify$1"
    f = "SpeedTestUseCase.kt"
    l = {
        0x19
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/r;

.field final synthetic d:Llive/hms/video/sdk/models/b;

.field final synthetic e:Llive/hms/video/signal/c/d;

.field final synthetic f:Llive/hms/video/e/p;

.field final synthetic g:Llive/hms/video/e/g;

.field final synthetic h:Llive/hms/video/b/c;

.field final synthetic i:Lkotlin/u/c/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/r;",
            "Llive/hms/video/sdk/models/b;",
            "Llive/hms/video/signal/c/d;",
            "Llive/hms/video/e/p;",
            "Llive/hms/video/e/g;",
            "Llive/hms/video/b/c;",
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/r$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/r$c;->c:Llive/hms/video/e/r;

    iput-object p2, p0, Llive/hms/video/e/r$c;->d:Llive/hms/video/sdk/models/b;

    iput-object p3, p0, Llive/hms/video/e/r$c;->e:Llive/hms/video/signal/c/d;

    iput-object p4, p0, Llive/hms/video/e/r$c;->f:Llive/hms/video/e/p;

    iput-object p5, p0, Llive/hms/video/e/r$c;->g:Llive/hms/video/e/g;

    iput-object p6, p0, Llive/hms/video/e/r$c;->h:Llive/hms/video/b/c;

    iput-object p7, p0, Llive/hms/video/e/r$c;->i:Lkotlin/u/c/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/r$c;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/r$c;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/r$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 9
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

    new-instance p1, Llive/hms/video/e/r$c;

    iget-object v1, p0, Llive/hms/video/e/r$c;->c:Llive/hms/video/e/r;

    iget-object v2, p0, Llive/hms/video/e/r$c;->d:Llive/hms/video/sdk/models/b;

    iget-object v3, p0, Llive/hms/video/e/r$c;->e:Llive/hms/video/signal/c/d;

    iget-object v4, p0, Llive/hms/video/e/r$c;->f:Llive/hms/video/e/p;

    iget-object v5, p0, Llive/hms/video/e/r$c;->g:Llive/hms/video/e/g;

    iget-object v6, p0, Llive/hms/video/e/r$c;->h:Llive/hms/video/b/c;

    iget-object v7, p0, Llive/hms/video/e/r$c;->i:Lkotlin/u/c/a;

    move-object v0, p1

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Llive/hms/video/e/r$c;-><init>(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/r$c;->b:I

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
    iget-object v1, p0, Llive/hms/video/e/r$c;->c:Llive/hms/video/e/r;

    .line 5
    iget-object p1, p0, Llive/hms/video/e/r$c;->d:Llive/hms/video/sdk/models/b;

    .line 6
    iget-object v3, p0, Llive/hms/video/e/r$c;->e:Llive/hms/video/signal/c/d;

    .line 7
    iget-object v4, p0, Llive/hms/video/e/r$c;->f:Llive/hms/video/e/p;

    .line 8
    iget-object v5, p0, Llive/hms/video/e/r$c;->g:Llive/hms/video/e/g;

    .line 9
    iget-object v6, p0, Llive/hms/video/e/r$c;->h:Llive/hms/video/b/c;

    .line 10
    iget-object v7, p0, Llive/hms/video/e/r$c;->i:Lkotlin/u/c/a;

    .line 11
    iput v2, p0, Llive/hms/video/e/r$c;->b:I

    move-object v2, p1

    move-object v8, p0

    invoke-static/range {v1 .. v8}, Llive/hms/video/e/r;->a(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 12
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/r$c;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
