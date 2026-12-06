.class public abstract Lkotlinx/coroutines/channels/r;
.super Lkotlinx/coroutines/internal/s;
.source "AbstractChannel.kt"

# interfaces
.implements Lkotlinx/coroutines/channels/t;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlinx/coroutines/internal/s;",
        "Lkotlinx/coroutines/channels/t<",
        "TE;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/internal/s;-><init>()V

    return-void
.end method


# virtual methods
.method public C()Lkotlinx/coroutines/internal/e0;
    .locals 1

    .line 1
    sget-object v0, Lkotlinx/coroutines/channels/b;->b:Lkotlinx/coroutines/internal/e0;

    return-object v0
.end method

.method public D(Ljava/lang/Object;)Lkotlin/u/c/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lkotlin/u/c/l<",
            "Ljava/lang/Throwable;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public abstract E(Lkotlinx/coroutines/channels/l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/l<",
            "*>;)V"
        }
    .end annotation
.end method

.method public bridge synthetic b()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/channels/r;->C()Lkotlinx/coroutines/internal/e0;

    move-result-object v0

    return-object v0
.end method
