.class final Llive/hms/video/b/c$a;
.super Lkotlin/t/j/a/k;
.source "AnalyticsEventsService.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/b/c;->d()V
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
    c = "live.hms.video.events.AnalyticsEventsService$flush$1$1"
    f = "AnalyticsEventsService.kt"
    l = {
        0x75
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/b/c;

.field final synthetic d:Llive/hms/video/database/d/a;


# direct methods
.method constructor <init>(Llive/hms/video/b/c;Llive/hms/video/database/d/a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/b/c;",
            "Llive/hms/video/database/d/a;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/b/c$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/b/c$a;->c:Llive/hms/video/b/c;

    iput-object p2, p0, Llive/hms/video/b/c$a;->d:Llive/hms/video/database/d/a;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/b/c$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/b/c$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/b/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/b/c$a;

    iget-object v0, p0, Llive/hms/video/b/c$a;->c:Llive/hms/video/b/c;

    iget-object v1, p0, Llive/hms/video/b/c$a;->d:Llive/hms/video/database/d/a;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/b/c$a;-><init>(Llive/hms/video/b/c;Llive/hms/video/database/d/a;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/b/c$a;->b:I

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
    iget-object p1, p0, Llive/hms/video/b/c$a;->c:Llive/hms/video/b/c;

    invoke-static {p1}, Llive/hms/video/b/c;->a(Llive/hms/video/b/c;)Llive/hms/video/g/a;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/b/c$a;->d:Llive/hms/video/database/d/a;

    iput v2, p0, Llive/hms/video/b/c$a;->b:I

    invoke-virtual {p1, v1, p0}, Llive/hms/video/g/a;->d(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 5
    iget-object p1, p0, Llive/hms/video/b/c$a;->c:Llive/hms/video/b/c;

    invoke-static {p1}, Llive/hms/video/b/c;->b(Llive/hms/video/b/c;)Ljava/util/Deque;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    xor-int/2addr p1, v2

    if-eqz p1, :cond_3

    .line 6
    iget-object p1, p0, Llive/hms/video/b/c$a;->c:Llive/hms/video/b/c;

    invoke-static {p1}, Llive/hms/video/b/c;->b(Llive/hms/video/b/c;)Ljava/util/Deque;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Deque;->removeFirst()Ljava/lang/Object;

    goto :goto_1

    .line 7
    :cond_3
    iget-object p1, p0, Llive/hms/video/b/c$a;->c:Llive/hms/video/b/c;

    invoke-static {p1}, Llive/hms/video/b/c;->a(Llive/hms/video/b/c;)Llive/hms/video/g/a;

    move-result-object p1

    iget-object v0, p0, Llive/hms/video/b/c$a;->d:Llive/hms/video/database/d/a;

    invoke-virtual {p1, v0}, Llive/hms/video/g/a;->e(Llive/hms/video/database/d/a;)V

    .line 8
    :goto_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/b/c$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
