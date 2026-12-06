.class final Landroidx/room/b0$a$c;
.super Lkotlin/t/j/a/k;
.source "CoroutinesRoom.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/room/b0$a;->b(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/t/d;)Ljava/lang/Object;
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
        "-TR;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "androidx.room.CoroutinesRoom$Companion$execute$2"
    f = "CoroutinesRoom.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Ljava/util/concurrent/Callable;


# direct methods
.method constructor <init>(Ljava/util/concurrent/Callable;Lkotlin/t/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/room/b0$a$c;->c:Ljava/util/concurrent/Callable;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 1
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

    new-instance p1, Landroidx/room/b0$a$c;

    iget-object v0, p0, Landroidx/room/b0$a$c;->c:Ljava/util/concurrent/Callable;

    invoke-direct {p1, v0, p2}, Landroidx/room/b0$a$c;-><init>(Ljava/util/concurrent/Callable;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Landroidx/room/b0$a$c;->b:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Landroidx/room/b0$a$c;->c:Ljava/util/concurrent/Callable;

    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p1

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

    invoke-virtual {p0, p1, p2}, Landroidx/room/b0$a$c;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Landroidx/room/b0$a$c;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Landroidx/room/b0$a$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
