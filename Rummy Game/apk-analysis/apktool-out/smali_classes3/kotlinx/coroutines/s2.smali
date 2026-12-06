.class final Lkotlinx/coroutines/s2;
.super Ljava/lang/Object;
.source "Executors.kt"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final a:Lkotlinx/coroutines/i0;

.field private final b:Lkotlinx/coroutines/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/n<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/i0;Lkotlinx/coroutines/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/i0;",
            "Lkotlinx/coroutines/n<",
            "-",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/s2;->a:Lkotlinx/coroutines/i0;

    .line 3
    iput-object p2, p0, Lkotlinx/coroutines/s2;->b:Lkotlinx/coroutines/n;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/s2;->b:Lkotlinx/coroutines/n;

    iget-object v1, p0, Lkotlinx/coroutines/s2;->a:Lkotlinx/coroutines/i0;

    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    invoke-interface {v0, v1, v2}, Lkotlinx/coroutines/n;->n(Lkotlinx/coroutines/i0;Ljava/lang/Object;)V

    return-void
.end method
