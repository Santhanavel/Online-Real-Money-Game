.class final Llive/hms/video/e/n$a;
.super Lkotlin/t/j/a/k;
.source "RtcStatsObserverUseCase.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/n;->c()V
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
    c = "live.hms.video.sdk.RtcStatsObserverUseCase$startStatsObserver$1"
    f = "RtcStatsObserverUseCase.kt"
    l = {
        0x21
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/n;

.field final synthetic d:Llive/hms/video/a/g/i;


# direct methods
.method constructor <init>(Llive/hms/video/e/n;Llive/hms/video/a/g/i;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/n;",
            "Llive/hms/video/a/g/i;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/n$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/n$a;->c:Llive/hms/video/e/n;

    iput-object p2, p0, Llive/hms/video/e/n$a;->d:Llive/hms/video/a/g/i;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/n$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/n$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/n$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/n$a;

    iget-object v0, p0, Llive/hms/video/e/n$a;->c:Llive/hms/video/e/n;

    iget-object v1, p0, Llive/hms/video/e/n$a;->d:Llive/hms/video/a/g/i;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/e/n$a;-><init>(Llive/hms/video/e/n;Llive/hms/video/a/g/i;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/n$a;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    .line 2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    new-instance p1, Llive/hms/video/e/c;

    invoke-direct {p1}, Llive/hms/video/e/c;-><init>()V

    .line 5
    iget-object v1, p0, Llive/hms/video/e/n$a;->c:Llive/hms/video/e/n;

    invoke-static {v1}, Llive/hms/video/e/n;->a(Llive/hms/video/e/n;)Lkotlinx/coroutines/flow/x;

    move-result-object v1

    .line 6
    new-instance v3, Llive/hms/video/e/n$a$a;

    iget-object v4, p0, Llive/hms/video/e/n$a;->d:Llive/hms/video/a/g/i;

    iget-object v5, p0, Llive/hms/video/e/n$a;->c:Llive/hms/video/e/n;

    invoke-direct {v3, p1, v4, v5}, Llive/hms/video/e/n$a$a;-><init>(Llive/hms/video/e/c;Llive/hms/video/a/g/i;Llive/hms/video/e/n;)V

    iput v2, p0, Llive/hms/video/e/n$a;->b:I

    invoke-interface {v1, v3, p0}, Lkotlinx/coroutines/flow/x;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/n$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
