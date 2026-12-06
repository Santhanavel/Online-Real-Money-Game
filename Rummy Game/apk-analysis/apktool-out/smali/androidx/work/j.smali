.class public final Landroidx/work/j;
.super Ljava/lang/Object;
.source "ListenableFuture.kt"

# interfaces
.implements Lp1/c/b/a/a/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lp1/c/b/a/a/a<",
        "TR;>;"
    }
.end annotation


# instance fields
.field private final a:Lkotlinx/coroutines/z1;

.field private final b:Landroidx/work/impl/utils/futures/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/work/impl/utils/futures/b<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/z1;Landroidx/work/impl/utils/futures/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/z1;",
            "Landroidx/work/impl/utils/futures/b<",
            "TR;>;)V"
        }
    .end annotation

    const-string v0, "job"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "underlying"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/work/j;->a:Lkotlinx/coroutines/z1;

    .line 3
    iput-object p2, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    .line 4
    new-instance p2, Landroidx/work/j$a;

    invoke-direct {p2, p0}, Landroidx/work/j$a;-><init>(Landroidx/work/j;)V

    invoke-interface {p1, p2}, Lkotlinx/coroutines/z1;->x(Lkotlin/u/c/l;)Lkotlinx/coroutines/f1;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlinx/coroutines/z1;Landroidx/work/impl/utils/futures/b;ILkotlin/u/d/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 5
    invoke-static {}, Landroidx/work/impl/utils/futures/b;->t()Landroidx/work/impl/utils/futures/b;

    move-result-object p2

    const-string p3, "create()"

    invoke-static {p2, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/work/j;-><init>(Lkotlinx/coroutines/z1;Landroidx/work/impl/utils/futures/b;)V

    return-void
.end method

.method public static final synthetic a(Landroidx/work/j;)Landroidx/work/impl/utils/futures/b;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    invoke-virtual {v0, p1}, Landroidx/work/impl/utils/futures/b;->p(Ljava/lang/Object;)Z

    return-void
.end method

.method public cancel(Z)Z
    .locals 1

    iget-object v0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    invoke-virtual {v0, p1}, Landroidx/work/impl/utils/futures/a;->cancel(Z)Z

    move-result p1

    return p1
.end method

.method public e(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 1

    iget-object v0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    invoke-virtual {v0, p1, p2}, Landroidx/work/impl/utils/futures/a;->e(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TR;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    invoke-virtual {v0}, Landroidx/work/impl/utils/futures/a;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TR;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/work/impl/utils/futures/a;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isCancelled()Z
    .locals 1

    iget-object v0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    invoke-virtual {v0}, Landroidx/work/impl/utils/futures/a;->isCancelled()Z

    move-result v0

    return v0
.end method

.method public isDone()Z
    .locals 1

    iget-object v0, p0, Landroidx/work/j;->b:Landroidx/work/impl/utils/futures/b;

    invoke-virtual {v0}, Landroidx/work/impl/utils/futures/a;->isDone()Z

    move-result v0

    return v0
.end method
