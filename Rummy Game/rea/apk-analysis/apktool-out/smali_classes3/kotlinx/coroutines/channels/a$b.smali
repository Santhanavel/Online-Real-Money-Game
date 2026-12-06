.class final Lkotlinx/coroutines/channels/a$b;
.super Lkotlinx/coroutines/channels/a$a;
.source "AbstractChannel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/channels/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlinx/coroutines/channels/a$a<",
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
.method public constructor <init>(Lkotlinx/coroutines/n;ILkotlin/u/c/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/n<",
            "Ljava/lang/Object;",
            ">;I",
            "Lkotlin/u/c/l<",
            "-TE;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/channels/a$a;-><init>(Lkotlinx/coroutines/n;I)V

    .line 2
    iput-object p3, p0, Lkotlinx/coroutines/channels/a$b;->f:Lkotlin/u/c/l;

    return-void
.end method


# virtual methods
.method public D(Ljava/lang/Object;)Lkotlin/u/c/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lkotlin/u/c/l<",
            "Ljava/lang/Throwable;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/channels/a$b;->f:Lkotlin/u/c/l;

    iget-object v1, p0, Lkotlinx/coroutines/channels/a$a;->d:Lkotlinx/coroutines/n;

    invoke-interface {v1}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lkotlinx/coroutines/internal/z;->a(Lkotlin/u/c/l;Ljava/lang/Object;Lkotlin/t/g;)Lkotlin/u/c/l;

    move-result-object p1

    return-object p1
.end method
