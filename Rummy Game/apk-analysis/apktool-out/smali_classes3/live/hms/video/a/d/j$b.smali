.class final Llive/hms/video/a/d/j$b;
.super Lkotlin/t/j/a/k;
.source "SubscribeDegradationAnalyticsGenerator.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/j;->e(Lkotlin/t/d;)Ljava/lang/Object;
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
        "Ljava/lang/Integer;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.SubscribeDegradationAnalyticsGenerator$flushBlocking$2"
    f = "SubscribeDegradationAnalyticsGenerator.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/a/d/j;


# direct methods
.method constructor <init>(Llive/hms/video/a/d/j;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/j;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/j$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/j$b;->c:Llive/hms/video/a/d/j;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/j$b;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/a/d/j$b;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/a/d/j$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 1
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

    new-instance p1, Llive/hms/video/a/d/j$b;

    iget-object v0, p0, Llive/hms/video/a/d/j$b;->c:Llive/hms/video/a/d/j;

    invoke-direct {p1, v0, p2}, Llive/hms/video/a/d/j$b;-><init>(Llive/hms/video/a/d/j;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/a/d/j$b;->b:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/a/d/j$b;->c:Llive/hms/video/a/d/j;

    invoke-static {p1}, Llive/hms/video/a/d/j;->b(Llive/hms/video/a/d/j;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "Flush blocking"

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    iget-object p1, p0, Llive/hms/video/a/d/j$b;->c:Llive/hms/video/a/d/j;

    invoke-static {p1}, Llive/hms/video/a/d/j;->a(Llive/hms/video/a/d/j;)Llive/hms/video/b/f;

    move-result-object p1

    invoke-interface {p1}, Llive/hms/video/b/f;->flush()V

    .line 4
    iget-object p1, p0, Llive/hms/video/a/d/j$b;->c:Llive/hms/video/a/d/j;

    invoke-static {p1}, Llive/hms/video/a/d/j;->b(Llive/hms/video/a/d/j;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "Flush blocking complete"

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/j$b;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
