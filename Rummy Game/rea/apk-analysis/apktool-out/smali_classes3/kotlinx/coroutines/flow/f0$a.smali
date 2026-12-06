.class final Lkotlinx/coroutines/flow/f0$a;
.super Lkotlin/t/j/a/k;
.source "SharingStarted.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/f0;->a(Lkotlinx/coroutines/flow/g0;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/q<",
        "Lkotlinx/coroutines/flow/f<",
        "-",
        "Lkotlinx/coroutines/flow/SharingCommand;",
        ">;",
        "Ljava/lang/Integer;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1"
    f = "SharingStarted.kt"
    l = {
        0xb2,
        0xb4,
        0xb6,
        0xb7,
        0xb9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field synthetic d:I

.field final synthetic e:Lkotlinx/coroutines/flow/f0;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/flow/f0;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f0;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlinx/coroutines/flow/f0$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lkotlinx/coroutines/flow/f0$a;->e:Lkotlinx/coroutines/flow/f0;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/flow/f;ILkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-",
            "Lkotlinx/coroutines/flow/SharingCommand;",
            ">;I",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lkotlinx/coroutines/flow/f0$a;

    iget-object v1, p0, Lkotlinx/coroutines/flow/f0$a;->e:Lkotlinx/coroutines/flow/f0;

    invoke-direct {v0, v1, p3}, Lkotlinx/coroutines/flow/f0$a;-><init>(Lkotlinx/coroutines/flow/f0;Lkotlin/t/d;)V

    iput-object p1, v0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    iput p2, v0, Lkotlinx/coroutines/flow/f0$a;->d:I

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {v0, p1}, Lkotlinx/coroutines/flow/f0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/flow/f;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Lkotlinx/coroutines/flow/f0$a;->a(Lkotlinx/coroutines/flow/f;ILkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Lkotlinx/coroutines/flow/f0$a;->b:I

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v1, :cond_5

    if-eq v1, v6, :cond_4

    if-eq v1, v5, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    iget-object v1, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/flow/f;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_3

    :cond_2
    iget-object v1, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/flow/f;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object v1, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/flow/f;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    :goto_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_4

    :cond_5
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lkotlinx/coroutines/flow/f;

    iget p1, p0, Lkotlinx/coroutines/flow/f0$a;->d:I

    if-lez p1, :cond_6

    .line 4
    sget-object p1, Lkotlinx/coroutines/flow/SharingCommand;->START:Lkotlinx/coroutines/flow/SharingCommand;

    iput v6, p0, Lkotlinx/coroutines/flow/f0$a;->b:I

    invoke-interface {v1, p1, p0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    return-object v0

    .line 5
    :cond_6
    iget-object p1, p0, Lkotlinx/coroutines/flow/f0$a;->e:Lkotlinx/coroutines/flow/f0;

    invoke-static {p1}, Lkotlinx/coroutines/flow/f0;->c(Lkotlinx/coroutines/flow/f0;)J

    move-result-wide v6

    iput-object v1, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    iput v5, p0, Lkotlinx/coroutines/flow/f0$a;->b:I

    invoke-static {v6, v7, p0}, Lkotlinx/coroutines/y0;->a(JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    .line 6
    :cond_7
    :goto_1
    iget-object p1, p0, Lkotlinx/coroutines/flow/f0$a;->e:Lkotlinx/coroutines/flow/f0;

    invoke-static {p1}, Lkotlinx/coroutines/flow/f0;->b(Lkotlinx/coroutines/flow/f0;)J

    move-result-wide v5

    const-wide/16 v7, 0x0

    cmp-long p1, v5, v7

    if-lez p1, :cond_9

    .line 7
    sget-object p1, Lkotlinx/coroutines/flow/SharingCommand;->STOP:Lkotlinx/coroutines/flow/SharingCommand;

    iput-object v1, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    iput v4, p0, Lkotlinx/coroutines/flow/f0$a;->b:I

    invoke-interface {v1, p1, p0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    return-object v0

    .line 8
    :cond_8
    :goto_2
    iget-object p1, p0, Lkotlinx/coroutines/flow/f0$a;->e:Lkotlinx/coroutines/flow/f0;

    invoke-static {p1}, Lkotlinx/coroutines/flow/f0;->b(Lkotlinx/coroutines/flow/f0;)J

    move-result-wide v4

    iput-object v1, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    iput v3, p0, Lkotlinx/coroutines/flow/f0$a;->b:I

    invoke-static {v4, v5, p0}, Lkotlinx/coroutines/y0;->a(JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    return-object v0

    .line 9
    :cond_9
    :goto_3
    sget-object p1, Lkotlinx/coroutines/flow/SharingCommand;->STOP_AND_RESET_REPLAY_CACHE:Lkotlinx/coroutines/flow/SharingCommand;

    const/4 v3, 0x0

    iput-object v3, p0, Lkotlinx/coroutines/flow/f0$a;->c:Ljava/lang/Object;

    iput v2, p0, Lkotlinx/coroutines/flow/f0$a;->b:I

    invoke-interface {v1, p1, p0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    return-object v0

    .line 10
    :cond_a
    :goto_4
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
