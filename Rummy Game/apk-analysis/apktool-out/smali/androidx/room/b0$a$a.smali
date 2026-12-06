.class final Landroidx/room/b0$a$a;
.super Lkotlin/t/j/a/k;
.source "CoroutinesRoom.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/room/b0$a;->a(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/o0;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1"
    f = "CoroutinesRoom.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Lkotlinx/coroutines/n;

.field final synthetic d:Lkotlin/t/e;

.field final synthetic e:Ljava/util/concurrent/Callable;

.field final synthetic f:Landroid/os/CancellationSignal;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/n;Lkotlin/t/d;Lkotlin/t/e;Ljava/util/concurrent/Callable;Landroid/os/CancellationSignal;)V
    .locals 0

    iput-object p1, p0, Landroidx/room/b0$a$a;->c:Lkotlinx/coroutines/n;

    iput-object p3, p0, Landroidx/room/b0$a$a;->d:Lkotlin/t/e;

    iput-object p4, p0, Landroidx/room/b0$a$a;->e:Ljava/util/concurrent/Callable;

    iput-object p5, p0, Landroidx/room/b0$a$a;->f:Landroid/os/CancellationSignal;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    const-string p1, "completion"

    invoke-static {p2, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Landroidx/room/b0$a$a;

    iget-object v1, p0, Landroidx/room/b0$a$a;->c:Lkotlinx/coroutines/n;

    iget-object v3, p0, Landroidx/room/b0$a$a;->d:Lkotlin/t/e;

    iget-object v4, p0, Landroidx/room/b0$a$a;->e:Ljava/util/concurrent/Callable;

    iget-object v5, p0, Landroidx/room/b0$a$a;->f:Landroid/os/CancellationSignal;

    move-object v0, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/room/b0$a$a;-><init>(Lkotlinx/coroutines/n;Lkotlin/t/d;Lkotlin/t/e;Ljava/util/concurrent/Callable;Landroid/os/CancellationSignal;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Landroidx/room/b0$a$a;->b:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    :try_start_0
    iget-object p1, p0, Landroidx/room/b0$a$a;->e:Ljava/util/concurrent/Callable;

    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p1

    .line 3
    iget-object v0, p0, Landroidx/room/b0$a$a;->c:Lkotlinx/coroutines/n;

    sget-object v1, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {p1}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, p1}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 4
    iget-object v0, p0, Landroidx/room/b0$a$a;->c:Lkotlinx/coroutines/n;

    sget-object v1, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {p1}, Lkotlin/m;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, p1}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    .line 5
    :goto_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Landroidx/room/b0$a$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Landroidx/room/b0$a$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Landroidx/room/b0$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
