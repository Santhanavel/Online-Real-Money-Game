.class public Lkotlinx/coroutines/internal/c0;
.super Lkotlinx/coroutines/a;
.source "Scopes.kt"

# interfaces
.implements Lkotlin/t/j/a/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlinx/coroutines/a<",
        "TT;>;",
        "Lkotlin/t/j/a/e;"
    }
.end annotation


# instance fields
.field public final c:Lkotlin/t/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/d<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/t/g;Lkotlin/t/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g;",
            "Lkotlin/t/d<",
            "-TT;>;)V"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0, v0}, Lkotlinx/coroutines/a;-><init>(Lkotlin/t/g;ZZ)V

    .line 2
    iput-object p2, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    return-void
.end method


# virtual methods
.method protected K(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    invoke-static {v0}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object v0

    iget-object v1, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    invoke-static {p1, v1}, Lkotlinx/coroutines/e0;->a(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, p1, v1, v2, v1}, Lkotlinx/coroutines/internal/j;->c(Lkotlin/t/d;Ljava/lang/Object;Lkotlin/u/c/l;ILjava/lang/Object;)V

    return-void
.end method

.method protected M0(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    invoke-static {p1, v0}, Lkotlinx/coroutines/e0;->a(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method

.method public final Q0()Lkotlinx/coroutines/z1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/g2;->f0()Lkotlinx/coroutines/t;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lkotlinx/coroutines/t;->getParent()Lkotlinx/coroutines/z1;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public final getCallerFrame()Lkotlin/t/j/a/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    instance-of v1, v0, Lkotlin/t/j/a/e;

    if-eqz v1, :cond_0

    check-cast v0, Lkotlin/t/j/a/e;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final getStackTraceElement()Ljava/lang/StackTraceElement;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected final k0()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
