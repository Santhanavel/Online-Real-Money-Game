.class final Lkotlinx/coroutines/c1;
.super Ljava/lang/Object;
.source "Executors.kt"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final a:Lkotlinx/coroutines/i0;


# virtual methods
.method public execute(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/c1;->a:Lkotlinx/coroutines/i0;

    sget-object v1, Lkotlin/t/h;->a:Lkotlin/t/h;

    invoke-virtual {v0, v1, p1}, Lkotlinx/coroutines/i0;->N(Lkotlin/t/g;Ljava/lang/Runnable;)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/c1;->a:Lkotlinx/coroutines/i0;

    invoke-virtual {v0}, Lkotlinx/coroutines/i0;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
