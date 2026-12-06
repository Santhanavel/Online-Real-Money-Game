.class final Lkotlinx/coroutines/j2;
.super Lkotlinx/coroutines/t2;
.source "Builders.common.kt"


# instance fields
.field private final c:Lkotlin/t/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/t/g;Lkotlin/u/c/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g;",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/o0;",
            "-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lkotlinx/coroutines/t2;-><init>(Lkotlin/t/g;Z)V

    .line 2
    invoke-static {p2, p0, p0}, Lkotlin/coroutines/intrinsics/a;->b(Lkotlin/u/c/p;Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    iput-object p1, p0, Lkotlinx/coroutines/j2;->c:Lkotlin/t/d;

    return-void
.end method


# virtual methods
.method protected x0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/j2;->c:Lkotlin/t/d;

    invoke-static {v0, p0}, Lkotlinx/coroutines/f3/a;->b(Lkotlin/t/d;Lkotlin/t/d;)V

    return-void
.end method
