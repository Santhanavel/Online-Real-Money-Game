.class public final Landroidx/room/b0$a;
.super Ljava/lang/Object;
.source "CoroutinesRoom.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/room/b0$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/room/RoomDatabase;",
            "Z",
            "Landroid/os/CancellationSignal;",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lkotlin/t/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->t()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->n()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {p4}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-interface {p5}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    sget-object v1, Landroidx/room/y0;->b:Landroidx/room/y0$a;

    invoke-interface {v0, v1}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    check-cast v0, Landroidx/room/y0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/room/y0;->d()Lkotlin/t/e;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p2, :cond_2

    .line 4
    invoke-static {p1}, Landroidx/room/c0;->b(Landroidx/room/RoomDatabase;)Lkotlinx/coroutines/i0;

    move-result-object p1

    goto :goto_0

    :cond_2
    invoke-static {p1}, Landroidx/room/c0;->a(Landroidx/room/RoomDatabase;)Lkotlinx/coroutines/i0;

    move-result-object p1

    :goto_0
    move-object v0, p1

    .line 5
    :goto_1
    new-instance p1, Lkotlinx/coroutines/o;

    invoke-static {p5}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {p1, p2, v1}, Lkotlinx/coroutines/o;-><init>(Lkotlin/t/d;I)V

    .line 6
    invoke-virtual {p1}, Lkotlinx/coroutines/o;->z()V

    .line 7
    sget-object p2, Lkotlinx/coroutines/s1;->a:Lkotlinx/coroutines/s1;

    const/4 v7, 0x0

    new-instance v8, Landroidx/room/b0$a$a;

    const/4 v3, 0x0

    move-object v1, v8

    move-object v2, p1

    move-object v4, v0

    move-object v5, p4

    move-object v6, p3

    invoke-direct/range {v1 .. v6}, Landroidx/room/b0$a$a;-><init>(Lkotlinx/coroutines/n;Lkotlin/t/d;Lkotlin/t/e;Ljava/util/concurrent/Callable;Landroid/os/CancellationSignal;)V

    const/4 v5, 0x2

    const/4 v6, 0x0

    move-object v1, p2

    move-object v2, v0

    move-object v3, v7

    move-object v4, v8

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object p2

    .line 8
    new-instance v1, Landroidx/room/b0$a$b;

    invoke-direct {v1, p2, v0, p4, p3}, Landroidx/room/b0$a$b;-><init>(Lkotlinx/coroutines/z1;Lkotlin/t/e;Ljava/util/concurrent/Callable;Landroid/os/CancellationSignal;)V

    invoke-interface {p1, v1}, Lkotlinx/coroutines/n;->i(Lkotlin/u/c/l;)V

    .line 9
    invoke-virtual {p1}, Lkotlinx/coroutines/o;->v()Ljava/lang/Object;

    move-result-object p1

    .line 10
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_3

    invoke-static {p5}, Lkotlin/t/j/a/h;->c(Lkotlin/t/d;)V

    :cond_3
    return-object p1
.end method

.method public final b(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/room/RoomDatabase;",
            "Z",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lkotlin/t/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->t()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroidx/room/RoomDatabase;->n()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {p3}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    invoke-interface {p4}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    sget-object v1, Landroidx/room/y0;->b:Landroidx/room/y0$a;

    invoke-interface {v0, v1}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    check-cast v0, Landroidx/room/y0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/room/y0;->d()Lkotlin/t/e;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p2, :cond_2

    .line 4
    invoke-static {p1}, Landroidx/room/c0;->b(Landroidx/room/RoomDatabase;)Lkotlinx/coroutines/i0;

    move-result-object p1

    goto :goto_0

    :cond_2
    invoke-static {p1}, Landroidx/room/c0;->a(Landroidx/room/RoomDatabase;)Lkotlinx/coroutines/i0;

    move-result-object p1

    :goto_0
    move-object v0, p1

    .line 5
    :goto_1
    new-instance p1, Landroidx/room/b0$a$c;

    const/4 p2, 0x0

    invoke-direct {p1, p3, p2}, Landroidx/room/b0$a$c;-><init>(Ljava/util/concurrent/Callable;Lkotlin/t/d;)V

    invoke-static {v0, p1, p4}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
