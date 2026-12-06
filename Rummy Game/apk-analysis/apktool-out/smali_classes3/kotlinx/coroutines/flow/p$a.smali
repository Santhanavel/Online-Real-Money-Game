.class final Lkotlinx/coroutines/flow/p$a;
.super Lkotlin/t/j/a/k;
.source "Merge.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/p;->a(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;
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
        "-TR;>;TT;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1"
    f = "Merge.kt"
    l = {
        0xd6,
        0xd6
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;

.field final synthetic e:Lkotlin/u/c/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/p<",
            "TT;",
            "Lkotlin/t/d<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/u/c/p;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/p<",
            "-TT;-",
            "Lkotlin/t/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlinx/coroutines/flow/p$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lkotlinx/coroutines/flow/p$a;->e:Lkotlin/u/c/p;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/flow/f;Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;TT;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lkotlinx/coroutines/flow/p$a;

    iget-object v1, p0, Lkotlinx/coroutines/flow/p$a;->e:Lkotlin/u/c/p;

    invoke-direct {v0, v1, p3}, Lkotlinx/coroutines/flow/p$a;-><init>(Lkotlin/u/c/p;Lkotlin/t/d;)V

    iput-object p1, v0, Lkotlinx/coroutines/flow/p$a;->c:Ljava/lang/Object;

    iput-object p2, v0, Lkotlinx/coroutines/flow/p$a;->d:Ljava/lang/Object;

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {v0, p1}, Lkotlinx/coroutines/flow/p$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/flow/f;

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Lkotlinx/coroutines/flow/p$a;->a(Lkotlinx/coroutines/flow/f;Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Lkotlinx/coroutines/flow/p$a;->b:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lkotlinx/coroutines/flow/p$a;->c:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/flow/f;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lkotlinx/coroutines/flow/p$a;->c:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lkotlinx/coroutines/flow/f;

    iget-object p1, p0, Lkotlinx/coroutines/flow/p$a;->d:Ljava/lang/Object;

    iget-object v4, p0, Lkotlinx/coroutines/flow/p$a;->e:Lkotlin/u/c/p;

    iput-object v1, p0, Lkotlinx/coroutines/flow/p$a;->c:Ljava/lang/Object;

    iput v3, p0, Lkotlinx/coroutines/flow/p$a;->b:I

    invoke-interface {v4, p1, p0}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    const/4 v3, 0x0

    iput-object v3, p0, Lkotlinx/coroutines/flow/p$a;->c:Ljava/lang/Object;

    iput v2, p0, Lkotlinx/coroutines/flow/p$a;->b:I

    invoke-interface {v1, p1, p0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
