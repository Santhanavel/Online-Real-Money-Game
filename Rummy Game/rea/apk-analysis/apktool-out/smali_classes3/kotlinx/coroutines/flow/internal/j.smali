.class public final Lkotlinx/coroutines/flow/internal/j;
.super Ljava/lang/Object;
.source "Combine.kt"


# direct methods
.method public static final a(Lkotlinx/coroutines/flow/f;[Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;Lkotlin/u/c/q;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;[",
            "Lkotlinx/coroutines/flow/e<",
            "+TT;>;",
            "Lkotlin/u/c/a<",
            "[TT;>;",
            "Lkotlin/u/c/q<",
            "-",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;-[TT;-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v6, Lkotlinx/coroutines/flow/internal/j$a;

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p0

    invoke-direct/range {v0 .. v5}, Lkotlinx/coroutines/flow/internal/j$a;-><init>([Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;Lkotlin/u/c/q;Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)V

    invoke-static {v6, p4}, Lkotlinx/coroutines/flow/internal/m;->a(Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, Lkotlin/q;->a:Lkotlin/q;

    return-object p0
.end method
