.class public final Lkotlinx/coroutines/flow/internal/s;
.super Lkotlin/t/j/a/d;
.source "SafeCollector.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/f;
.implements Lkotlin/t/j/a/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlin/t/j/a/d;",
        "Lkotlinx/coroutines/flow/f<",
        "TT;>;",
        "Lkotlin/t/j/a/e;"
    }
.end annotation


# instance fields
.field public final a:Lkotlinx/coroutines/flow/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/f<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lkotlin/t/g;

.field public final c:I

.field private d:Lkotlin/t/g;

.field private e:Lkotlin/t/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/flow/f;Lkotlin/t/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-TT;>;",
            "Lkotlin/t/g;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Lkotlinx/coroutines/flow/internal/p;->a:Lkotlinx/coroutines/flow/internal/p;

    sget-object v1, Lkotlin/t/h;->a:Lkotlin/t/h;

    invoke-direct {p0, v0, v1}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;Lkotlin/t/g;)V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/s;->a:Lkotlinx/coroutines/flow/f;

    .line 3
    iput-object p2, p0, Lkotlinx/coroutines/flow/internal/s;->b:Lkotlin/t/g;

    const/4 p1, 0x0

    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    sget-object v0, Lkotlinx/coroutines/flow/internal/s$a;->a:Lkotlinx/coroutines/flow/internal/s$a;

    invoke-interface {p2, p1, v0}, Lkotlin/t/g;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, p0, Lkotlinx/coroutines/flow/internal/s;->c:I

    return-void
.end method

.method private final a(Lkotlin/t/g;Lkotlin/t/g;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g;",
            "Lkotlin/t/g;",
            "TT;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lkotlinx/coroutines/flow/internal/k;

    if-nez v0, :cond_0

    .line 2
    invoke-static {p0, p1}, Lkotlinx/coroutines/flow/internal/u;->a(Lkotlinx/coroutines/flow/internal/s;Lkotlin/t/g;)V

    .line 3
    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/s;->d:Lkotlin/t/g;

    return-void

    .line 4
    :cond_0
    check-cast p2, Lkotlinx/coroutines/flow/internal/k;

    invoke-direct {p0, p2, p3}, Lkotlinx/coroutines/flow/internal/s;->p(Lkotlinx/coroutines/flow/internal/k;Ljava/lang/Object;)V

    const/4 p1, 0x0

    throw p1
.end method

.method private final m(Lkotlin/t/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lkotlinx/coroutines/c2;->f(Lkotlin/t/g;)V

    .line 3
    iget-object v1, p0, Lkotlinx/coroutines/flow/internal/s;->d:Lkotlin/t/g;

    if-eq v1, v0, :cond_0

    .line 4
    invoke-direct {p0, v0, v1, p2}, Lkotlinx/coroutines/flow/internal/s;->a(Lkotlin/t/g;Lkotlin/t/g;Ljava/lang/Object;)V

    .line 5
    :cond_0
    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/s;->e:Lkotlin/t/d;

    .line 6
    invoke-static {}, Lkotlinx/coroutines/flow/internal/t;->a()Lkotlin/u/c/q;

    move-result-object p1

    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/s;->a:Lkotlinx/coroutines/flow/f;

    invoke-interface {p1, v0, p2, p0}, Lkotlin/u/c/q;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method private final p(Lkotlinx/coroutines/flow/internal/k;Ljava/lang/Object;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    iget-object p1, p1, Lkotlinx/coroutines/flow/internal/k;->a:Ljava/lang/Throwable;

    .line 3
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", but then emission attempt of value \'"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-static {p1}, Lkotlin/text/g;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-direct {p0, p2, p1}, Lkotlinx/coroutines/flow/internal/s;->m(Lkotlin/t/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    invoke-static {p2}, Lkotlin/t/j/a/h;->c(Lkotlin/t/d;)V

    :cond_0
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :catchall_0
    move-exception p1

    .line 3
    new-instance p2, Lkotlinx/coroutines/flow/internal/k;

    invoke-direct {p2, p1}, Lkotlinx/coroutines/flow/internal/k;-><init>(Ljava/lang/Throwable;)V

    iput-object p2, p0, Lkotlinx/coroutines/flow/internal/s;->d:Lkotlin/t/g;

    .line 4
    throw p1
.end method

.method public getCallerFrame()Lkotlin/t/j/a/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/s;->e:Lkotlin/t/d;

    instance-of v1, v0, Lkotlin/t/j/a/e;

    if-eqz v1, :cond_0

    check-cast v0, Lkotlin/t/j/a/e;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getContext()Lkotlin/t/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/s;->e:Lkotlin/t/d;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    :goto_0
    if-nez v0, :cond_1

    sget-object v0, Lkotlin/t/h;->a:Lkotlin/t/h;

    :cond_1
    return-object v0
.end method

.method public getStackTraceElement()Ljava/lang/StackTraceElement;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p1}, Lkotlin/l;->b(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lkotlinx/coroutines/flow/internal/k;

    invoke-direct {v1, v0}, Lkotlinx/coroutines/flow/internal/k;-><init>(Ljava/lang/Throwable;)V

    iput-object v1, p0, Lkotlinx/coroutines/flow/internal/s;->d:Lkotlin/t/g;

    .line 2
    :goto_0
    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/s;->e:Lkotlin/t/d;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0, p1}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    .line 3
    :goto_1
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public releaseIntercepted()V
    .locals 0

    .line 1
    invoke-super {p0}, Lkotlin/t/j/a/d;->releaseIntercepted()V

    return-void
.end method
