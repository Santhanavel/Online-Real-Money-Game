.class public final Lkotlinx/coroutines/flow/internal/m;
.super Ljava/lang/Object;
.source "FlowCoroutine.kt"


# direct methods
.method public static final a(Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/o0;",
            "-",
            "Lkotlin/t/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/t/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlinx/coroutines/flow/internal/l;

    invoke-interface {p1}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lkotlinx/coroutines/flow/internal/l;-><init>(Lkotlin/t/g;Lkotlin/t/d;)V

    .line 2
    invoke-static {v0, v0, p0}, Lkotlinx/coroutines/f3/b;->c(Lkotlinx/coroutines/internal/c0;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    .line 3
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-ne p0, v0, :cond_0

    invoke-static {p1}, Lkotlin/t/j/a/h;->c(Lkotlin/t/d;)V

    :cond_0
    return-object p0
.end method
