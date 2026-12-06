.class public final Lkotlinx/coroutines/internal/o;
.super Lkotlinx/coroutines/i0;
.source "LimitedDispatcher.kt"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lkotlinx/coroutines/x0;


# instance fields
.field private final b:Lkotlinx/coroutines/i0;

.field private final c:I

.field private final synthetic d:Lkotlinx/coroutines/x0;

.field private final e:Lkotlinx/coroutines/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/internal/t<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private volatile runningWorkers:I


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/i0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/i0;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/internal/o;->b:Lkotlinx/coroutines/i0;

    .line 3
    iput p2, p0, Lkotlinx/coroutines/internal/o;->c:I

    .line 4
    instance-of p2, p1, Lkotlinx/coroutines/x0;

    if-eqz p2, :cond_0

    check-cast p1, Lkotlinx/coroutines/x0;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    invoke-static {}, Lkotlinx/coroutines/u0;->a()Lkotlinx/coroutines/x0;

    move-result-object p1

    :cond_1
    iput-object p1, p0, Lkotlinx/coroutines/internal/o;->d:Lkotlinx/coroutines/x0;

    .line 5
    new-instance p1, Lkotlinx/coroutines/internal/t;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Lkotlinx/coroutines/internal/t;-><init>(Z)V

    iput-object p1, p0, Lkotlinx/coroutines/internal/o;->e:Lkotlinx/coroutines/internal/t;

    return-void
.end method

.method private final a0(Ljava/lang/Runnable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/internal/o;->e:Lkotlinx/coroutines/internal/t;

    invoke-virtual {v0, p1}, Lkotlinx/coroutines/internal/t;->a(Ljava/lang/Object;)Z

    .line 2
    iget p1, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I

    iget v0, p0, Lkotlinx/coroutines/internal/o;->c:I

    if-lt p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private final i0()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I

    iget v1, p0, Lkotlinx/coroutines/internal/o;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lt v0, v1, :cond_0

    const/4 v0, 0x0

    monitor-exit p0

    return v0

    .line 3
    :cond_0
    :try_start_1
    iget v0, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 4
    monitor-exit p0

    return v1

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method


# virtual methods
.method public N(Lkotlin/t/g;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lkotlinx/coroutines/internal/o;->a0(Ljava/lang/Runnable;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-direct {p0}, Lkotlinx/coroutines/internal/o;->i0()Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    iget-object p1, p0, Lkotlinx/coroutines/internal/o;->b:Lkotlinx/coroutines/i0;

    invoke-virtual {p1, p0, p0}, Lkotlinx/coroutines/i0;->N(Lkotlin/t/g;Ljava/lang/Runnable;)V

    :goto_0
    return-void
.end method

.method public T(Lkotlin/t/g;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lkotlinx/coroutines/internal/o;->a0(Ljava/lang/Runnable;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-direct {p0}, Lkotlinx/coroutines/internal/o;->i0()Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    iget-object p1, p0, Lkotlinx/coroutines/internal/o;->b:Lkotlinx/coroutines/i0;

    invoke-virtual {p1, p0, p0}, Lkotlinx/coroutines/i0;->T(Lkotlin/t/g;Ljava/lang/Runnable;)V

    :goto_0
    return-void
.end method

.method public Y(I)Lkotlinx/coroutines/i0;
    .locals 1

    .line 1
    invoke-static {p1}, Lkotlinx/coroutines/internal/p;->a(I)V

    .line 2
    iget v0, p0, Lkotlinx/coroutines/internal/o;->c:I

    if-lt p1, v0, :cond_0

    return-object p0

    .line 3
    :cond_0
    invoke-super {p0, p1}, Lkotlinx/coroutines/i0;->Y(I)Lkotlinx/coroutines/i0;

    move-result-object p1

    return-object p1
.end method

.method public g(JLkotlinx/coroutines/n;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlinx/coroutines/n<",
            "-",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lkotlinx/coroutines/internal/o;->d:Lkotlinx/coroutines/x0;

    invoke-interface {v0, p1, p2, p3}, Lkotlinx/coroutines/x0;->g(JLkotlinx/coroutines/n;)V

    return-void
.end method

.method public run()V
    .locals 4

    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    .line 1
    :cond_0
    iget-object v2, p0, Lkotlinx/coroutines/internal/o;->e:Lkotlinx/coroutines/internal/t;

    invoke-virtual {v2}, Lkotlinx/coroutines/internal/t;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Runnable;

    if-eqz v2, :cond_1

    .line 2
    :try_start_0
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v2

    .line 3
    sget-object v3, Lkotlin/t/h;->a:Lkotlin/t/h;

    invoke-static {v3, v2}, Lkotlinx/coroutines/l0;->a(Lkotlin/t/g;Ljava/lang/Throwable;)V

    :goto_1
    add-int/lit8 v1, v1, 0x1

    const/16 v2, 0x10

    if-lt v1, v2, :cond_0

    .line 4
    iget-object v2, p0, Lkotlinx/coroutines/internal/o;->b:Lkotlinx/coroutines/i0;

    invoke-virtual {v2, p0}, Lkotlinx/coroutines/i0;->W(Lkotlin/t/g;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    iget-object v0, p0, Lkotlinx/coroutines/internal/o;->b:Lkotlinx/coroutines/i0;

    invoke-virtual {v0, p0, p0}, Lkotlinx/coroutines/i0;->N(Lkotlin/t/g;Ljava/lang/Runnable;)V

    return-void

    .line 6
    :cond_1
    monitor-enter p0

    .line 7
    :try_start_1
    iget v1, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I

    .line 8
    iget-object v1, p0, Lkotlinx/coroutines/internal/o;->e:Lkotlinx/coroutines/internal/t;

    invoke-virtual {v1}, Lkotlinx/coroutines/internal/t;->c()I

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v1, :cond_2

    monitor-exit p0

    return-void

    .line 9
    :cond_2
    :try_start_2
    iget v1, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lkotlinx/coroutines/internal/o;->runningWorkers:I

    .line 10
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit p0

    goto :goto_0

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public y(JLjava/lang/Runnable;Lkotlin/t/g;)Lkotlinx/coroutines/f1;
    .locals 1

    iget-object v0, p0, Lkotlinx/coroutines/internal/o;->d:Lkotlinx/coroutines/x0;

    invoke-interface {v0, p1, p2, p3, p4}, Lkotlinx/coroutines/x0;->y(JLjava/lang/Runnable;Lkotlin/t/g;)Lkotlinx/coroutines/f1;

    move-result-object p1

    return-object p1
.end method
