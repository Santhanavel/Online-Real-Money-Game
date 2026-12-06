.class public final Llive/hms/video/e/l;
.super Ljava/lang/Object;
.source "NetworkObserverUseCase.kt"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private final a:Lkotlinx/coroutines/flow/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Llive/hms/video/e/p;

.field private c:Llive/hms/video/a/g/j/a;

.field private d:Lkotlinx/coroutines/o0;

.field private e:Lkotlinx/coroutines/z1;

.field private final f:Lkotlin/f;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lkotlinx/coroutines/flow/x;Llive/hms/video/e/p;Lkotlin/u/c/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;",
            "Llive/hms/video/e/p;",
            "Lkotlin/u/c/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    const-string v0, "statsFlow"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hasJoined"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/e/l;->a:Lkotlinx/coroutines/flow/x;

    .line 3
    iput-object p2, p0, Llive/hms/video/e/l;->b:Llive/hms/video/e/p;

    const/4 p1, 0x0

    const/4 p2, 0x1

    .line 4
    invoke-static {p1, p2, p1}, Lkotlinx/coroutines/v2;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/z;

    move-result-object p1

    invoke-static {p1}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/e/l;->d:Lkotlinx/coroutines/o0;

    .line 5
    sget-object p1, Llive/hms/video/e/l$a;->a:Llive/hms/video/e/l$a;

    invoke-static {p1}, Lkotlin/g;->a(Lkotlin/u/c/a;)Lkotlin/f;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/e/l;->f:Lkotlin/f;

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/a/g/j/c;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/l;->f:Lkotlin/f;

    invoke-interface {v0}, Lkotlin/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/a/g/j/c;

    return-object v0
.end method

.method public final b()Lkotlinx/coroutines/flow/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/e/l;->a:Lkotlinx/coroutines/flow/x;

    return-object v0
.end method

.method public final c()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/l;->b:Llive/hms/video/e/p;

    return-object v0
.end method

.method public close()V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/e/l;->e:Lkotlinx/coroutines/z1;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 2
    :goto_0
    iget-object v0, p0, Llive/hms/video/e/l;->d:Lkotlinx/coroutines/o0;

    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/p0;->c(Lkotlinx/coroutines/o0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 3
    iput-object v2, p0, Llive/hms/video/e/l;->c:Llive/hms/video/a/g/j/a;

    .line 4
    invoke-static {v2, v1, v2}, Lkotlinx/coroutines/v2;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/z;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/e/l;->d:Lkotlinx/coroutines/o0;

    return-void
.end method

.method public final f()V
    .locals 10

    .line 1
    iget-object v0, p0, Llive/hms/video/e/l;->c:Llive/hms/video/a/g/j/a;

    if-eqz v0, :cond_1

    .line 2
    iget-object v1, p0, Llive/hms/video/e/l;->e:Lkotlinx/coroutines/z1;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x1

    invoke-static {v1, v2, v3, v2}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 3
    :goto_0
    iget-object v4, p0, Llive/hms/video/e/l;->d:Lkotlinx/coroutines/o0;

    const/4 v5, 0x0

    const/4 v6, 0x0

    new-instance v7, Llive/hms/video/e/l$b;

    invoke-direct {v7, p0, v0, v2}, Llive/hms/video/e/l$b;-><init>(Llive/hms/video/e/l;Llive/hms/video/a/g/j/a;Lkotlin/t/d;)V

    const/4 v8, 0x3

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/e/l;->e:Lkotlinx/coroutines/z1;

    :cond_1
    return-void
.end method
