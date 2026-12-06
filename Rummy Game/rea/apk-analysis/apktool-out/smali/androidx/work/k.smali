.class public final Landroidx/work/k;
.super Ljava/lang/Object;
.source "ListenableFuture.kt"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lkotlinx/coroutines/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/n<",
            "TR;>;"
        }
    .end annotation
.end field

.field final synthetic b:Lp1/c/b/a/a/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/c/b/a/a/a<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/n;Lp1/c/b/a/a/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/n<",
            "-TR;>;",
            "Lp1/c/b/a/a/a<",
            "TR;>;)V"
        }
    .end annotation

    iput-object p1, p0, Landroidx/work/k;->a:Lkotlinx/coroutines/n;

    iput-object p2, p0, Landroidx/work/k;->b:Lp1/c/b/a/a/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/work/k;->a:Lkotlinx/coroutines/n;

    iget-object v1, p0, Landroidx/work/k;->b:Lp1/c/b/a/a/a;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {v1}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, v1}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_0

    move-object v1, v0

    .line 3
    :cond_0
    instance-of v0, v0, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/work/k;->a:Lkotlinx/coroutines/n;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/n;->q(Ljava/lang/Throwable;)Z

    goto :goto_0

    .line 4
    :cond_1
    iget-object v0, p0, Landroidx/work/k;->a:Lkotlinx/coroutines/n;

    sget-object v2, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {v1}, Lkotlin/m;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, v1}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
