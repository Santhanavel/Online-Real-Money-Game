.class public final Lkotlinx/coroutines/android/b;
.super Lkotlinx/coroutines/android/c;
.source "HandlerDispatcher.kt"

# interfaces
.implements Lkotlinx/coroutines/x0;


# instance fields
.field private volatile _immediate:Lkotlinx/coroutines/android/b;

.field private final b:Landroid/os/Handler;

.field private final c:Ljava/lang/String;

.field private final d:Z

.field private final e:Lkotlinx/coroutines/android/b;


# direct methods
.method public constructor <init>(Landroid/os/Handler;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, p2, v0}, Lkotlinx/coroutines/android/b;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Handler;Ljava/lang/String;ILkotlin/u/d/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 9
    :cond_0
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/android/b;-><init>(Landroid/os/Handler;Ljava/lang/String;)V

    return-void
.end method

.method private constructor <init>(Landroid/os/Handler;Ljava/lang/String;Z)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lkotlinx/coroutines/android/c;-><init>(Lkotlin/u/d/g;)V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    .line 3
    iput-object p2, p0, Lkotlinx/coroutines/android/b;->c:Ljava/lang/String;

    .line 4
    iput-boolean p3, p0, Lkotlinx/coroutines/android/b;->d:Z

    if-eqz p3, :cond_0

    move-object v0, p0

    .line 5
    :cond_0
    iput-object v0, p0, Lkotlinx/coroutines/android/b;->_immediate:Lkotlinx/coroutines/android/b;

    .line 6
    iget-object p1, p0, Lkotlinx/coroutines/android/b;->_immediate:Lkotlinx/coroutines/android/b;

    if-nez p1, :cond_1

    .line 7
    new-instance p1, Lkotlinx/coroutines/android/b;

    iget-object p2, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    iget-object p3, p0, Lkotlinx/coroutines/android/b;->c:Ljava/lang/String;

    const/4 v0, 0x1

    invoke-direct {p1, p2, p3, v0}, Lkotlinx/coroutines/android/b;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    iput-object p1, p0, Lkotlinx/coroutines/android/b;->_immediate:Lkotlinx/coroutines/android/b;

    .line 8
    :cond_1
    iput-object p1, p0, Lkotlinx/coroutines/android/b;->e:Lkotlinx/coroutines/android/b;

    return-void
.end method

.method public static final synthetic j0(Lkotlinx/coroutines/android/b;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    return-object p0
.end method

.method private final m0(Lkotlin/t/g;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/CancellationException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "The task was rejected, the handler underlying the dispatcher \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "\' was closed"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-static {p1, v0}, Lkotlinx/coroutines/c2;->c(Lkotlin/t/g;Ljava/util/concurrent/CancellationException;)V

    .line 2
    invoke-static {}, Lkotlinx/coroutines/d1;->b()Lkotlinx/coroutines/i0;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lkotlinx/coroutines/i0;->N(Lkotlin/t/g;Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final x0(Lkotlinx/coroutines/android/b;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic y0(Lkotlinx/coroutines/android/b;Ljava/lang/Runnable;)V
    .locals 0

    invoke-static {p0, p1}, Lkotlinx/coroutines/android/b;->x0(Lkotlinx/coroutines/android/b;Ljava/lang/Runnable;)V

    return-void
.end method


# virtual methods
.method public N(Lkotlin/t/g;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    invoke-virtual {v0, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/android/b;->m0(Lkotlin/t/g;Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public W(Lkotlin/t/g;)Z
    .locals 1

    .line 1
    iget-boolean p1, p0, Lkotlinx/coroutines/android/b;->d:Z

    if-eqz p1, :cond_1

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    iget-object v0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public bridge synthetic a0()Lkotlinx/coroutines/k2;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/android/b;->r0()Lkotlinx/coroutines/android/b;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lkotlinx/coroutines/android/b;

    if-eqz v0, :cond_0

    check-cast p1, Lkotlinx/coroutines/android/b;

    iget-object p1, p1, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    iget-object v0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public g(JLkotlinx/coroutines/n;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlinx/coroutines/n<",
            "-",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlinx/coroutines/android/b$a;

    invoke-direct {v0, p3, p0}, Lkotlinx/coroutines/android/b$a;-><init>(Lkotlinx/coroutines/n;Lkotlinx/coroutines/android/b;)V

    .line 2
    iget-object v1, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    const-wide v2, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-static {p1, p2, v2, v3}, Lkotlin/x/g;->e(JJ)J

    move-result-wide p1

    invoke-virtual {v1, v0, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    new-instance p1, Lkotlinx/coroutines/android/b$b;

    invoke-direct {p1, p0, v0}, Lkotlinx/coroutines/android/b$b;-><init>(Lkotlinx/coroutines/android/b;Ljava/lang/Runnable;)V

    invoke-interface {p3, p1}, Lkotlinx/coroutines/n;->i(Lkotlin/u/c/l;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p3}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object p1

    invoke-direct {p0, p1, v0}, Lkotlinx/coroutines/android/b;->m0(Lkotlin/t/g;Ljava/lang/Runnable;)V

    :goto_0
    return-void
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public r0()Lkotlinx/coroutines/android/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/android/b;->e:Lkotlinx/coroutines/android/b;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/k2;->i0()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lkotlinx/coroutines/android/b;->c:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3
    :cond_0
    iget-boolean v1, p0, Lkotlinx/coroutines/android/b;->d:Z

    if-eqz v1, :cond_1

    const-string v1, ".immediate"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    return-object v0
.end method

.method public y(JLjava/lang/Runnable;Lkotlin/t/g;)Lkotlinx/coroutines/f1;
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/android/b;->b:Landroid/os/Handler;

    const-wide v1, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-static {p1, p2, v1, v2}, Lkotlin/x/g;->e(JJ)J

    move-result-wide p1

    invoke-virtual {v0, p3, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    new-instance p1, Lkotlinx/coroutines/android/a;

    invoke-direct {p1, p0, p3}, Lkotlinx/coroutines/android/a;-><init>(Lkotlinx/coroutines/android/b;Ljava/lang/Runnable;)V

    return-object p1

    .line 3
    :cond_0
    invoke-direct {p0, p4, p3}, Lkotlinx/coroutines/android/b;->m0(Lkotlin/t/g;Ljava/lang/Runnable;)V

    .line 4
    sget-object p1, Lkotlinx/coroutines/m2;->a:Lkotlinx/coroutines/m2;

    return-object p1
.end method
