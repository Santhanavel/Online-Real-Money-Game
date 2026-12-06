.class public final Lkotlinx/coroutines/channels/y;
.super Lkotlinx/coroutines/channels/x;
.source "AbstractChannel.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlinx/coroutines/channels/x<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final f:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "TE;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lkotlinx/coroutines/n;Lkotlin/u/c/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lkotlinx/coroutines/n<",
            "-",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/u/c/l<",
            "-TE;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/channels/x;-><init>(Ljava/lang/Object;Lkotlinx/coroutines/n;)V

    .line 2
    iput-object p3, p0, Lkotlinx/coroutines/channels/y;->f:Lkotlin/u/c/l;

    return-void
.end method


# virtual methods
.method public G()V
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/channels/y;->f:Lkotlin/u/c/l;

    invoke-virtual {p0}, Lkotlinx/coroutines/channels/x;->D()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lkotlinx/coroutines/channels/x;->e:Lkotlinx/coroutines/n;

    invoke-interface {v2}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lkotlinx/coroutines/internal/z;->b(Lkotlin/u/c/l;Ljava/lang/Object;Lkotlin/t/g;)V

    return-void
.end method

.method public x()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lkotlinx/coroutines/internal/s;->x()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    invoke-virtual {p0}, Lkotlinx/coroutines/channels/y;->G()V

    const/4 v0, 0x1

    return v0
.end method
