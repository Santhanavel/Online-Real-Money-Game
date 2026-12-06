.class final Lkotlinx/coroutines/g2$a;
.super Lkotlinx/coroutines/o;
.source "JobSupport.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/g2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlinx/coroutines/o<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final i:Lkotlinx/coroutines/g2;


# direct methods
.method public constructor <init>(Lkotlin/t/d;Lkotlinx/coroutines/g2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-TT;>;",
            "Lkotlinx/coroutines/g2;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0}, Lkotlinx/coroutines/o;-><init>(Lkotlin/t/d;I)V

    .line 2
    iput-object p2, p0, Lkotlinx/coroutines/g2$a;->i:Lkotlinx/coroutines/g2;

    return-void
.end method


# virtual methods
.method protected F()Ljava/lang/String;
    .locals 1

    const-string v0, "AwaitContinuation"

    return-object v0
.end method

.method public u(Lkotlinx/coroutines/z1;)Ljava/lang/Throwable;
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/g2$a;->i:Lkotlinx/coroutines/g2;

    invoke-virtual {v0}, Lkotlinx/coroutines/g2;->g0()Ljava/lang/Object;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lkotlinx/coroutines/g2$c;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, Lkotlinx/coroutines/g2$c;

    invoke-virtual {v1}, Lkotlinx/coroutines/g2$c;->e()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    return-object v1

    .line 3
    :cond_1
    :goto_0
    instance-of v1, v0, Lkotlinx/coroutines/b0;

    if-eqz v1, :cond_2

    check-cast v0, Lkotlinx/coroutines/b0;

    iget-object p1, v0, Lkotlinx/coroutines/b0;->a:Ljava/lang/Throwable;

    return-object p1

    .line 4
    :cond_2
    invoke-interface {p1}, Lkotlinx/coroutines/z1;->p()Ljava/util/concurrent/CancellationException;

    move-result-object p1

    return-object p1
.end method
