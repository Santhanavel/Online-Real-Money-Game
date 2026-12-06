.class final Llive/hms/video/e/k$c;
.super Lkotlin/t/j/a/k;
.source "InconsistencyDetector.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/k;->h(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/l<",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.InconsistencyDetector$start$1"
    f = "InconsistencyDetector.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/k;


# direct methods
.method constructor <init>(Llive/hms/video/e/k;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/k;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/k$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/k$c;->c:Llive/hms/video/e/k;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Llive/hms/video/e/k$c;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/k$c;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, v0}, Llive/hms/video/e/k$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance v0, Llive/hms/video/e/k$c;

    iget-object v1, p0, Llive/hms/video/e/k$c;->c:Llive/hms/video/e/k;

    invoke-direct {v0, v1, p1}, Llive/hms/video/e/k$c;-><init>(Llive/hms/video/e/k;Lkotlin/t/d;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/t/d;

    invoke-virtual {p0, p1}, Llive/hms/video/e/k$c;->a(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/e/k$c;->b:I

    if-nez v0, :cond_2

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/e/k$c;->c:Llive/hms/video/e/k;

    invoke-static {p1}, Llive/hms/video/e/k;->a(Llive/hms/video/e/k;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 3
    iget-object p1, p0, Llive/hms/video/e/k$c;->c:Llive/hms/video/e/k;

    invoke-static {p1}, Llive/hms/video/e/k;->d(Llive/hms/video/e/k;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    move-result p1

    invoke-static {p1}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    .line 4
    :cond_1
    :goto_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
