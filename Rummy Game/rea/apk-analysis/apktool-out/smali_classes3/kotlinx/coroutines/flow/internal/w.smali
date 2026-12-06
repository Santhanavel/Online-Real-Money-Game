.class final Lkotlinx/coroutines/flow/internal/w;
.super Ljava/lang/Object;
.source "ChannelFlow.kt"

# interfaces
.implements Lkotlin/t/d;
.implements Lkotlin/t/j/a/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlin/t/d<",
        "TT;>;",
        "Lkotlin/t/j/a/e;"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/t/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/d<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Lkotlin/t/g;


# direct methods
.method public constructor <init>(Lkotlin/t/d;Lkotlin/t/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-TT;>;",
            "Lkotlin/t/g;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/w;->a:Lkotlin/t/d;

    iput-object p2, p0, Lkotlinx/coroutines/flow/internal/w;->b:Lkotlin/t/g;

    return-void
.end method


# virtual methods
.method public getCallerFrame()Lkotlin/t/j/a/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/w;->a:Lkotlin/t/d;

    instance-of v1, v0, Lkotlin/t/j/a/e;

    if-eqz v1, :cond_0

    check-cast v0, Lkotlin/t/j/a/e;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getContext()Lkotlin/t/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/w;->b:Lkotlin/t/g;

    return-object v0
.end method

.method public getStackTraceElement()Ljava/lang/StackTraceElement;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/w;->a:Lkotlin/t/d;

    invoke-interface {v0, p1}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
