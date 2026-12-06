.class final Lkotlinx/coroutines/flow/internal/h$a$a$b;
.super Lkotlin/t/j/a/d;
.source "Merge.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/internal/h$a$a;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1"
    f = "Merge.kt"
    l = {
        0x1e
    }
    m = "emit"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;

.field final synthetic e:Lkotlinx/coroutines/flow/internal/h$a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/internal/h$a$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field f:I


# direct methods
.method constructor <init>(Lkotlinx/coroutines/flow/internal/h$a$a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/internal/h$a$a<",
            "-TT;>;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlinx/coroutines/flow/internal/h$a$a$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/h$a$a$b;->e:Lkotlinx/coroutines/flow/internal/h$a$a;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/h$a$a$b;->d:Ljava/lang/Object;

    iget p1, p0, Lkotlinx/coroutines/flow/internal/h$a$a$b;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lkotlinx/coroutines/flow/internal/h$a$a$b;->f:I

    iget-object p1, p0, Lkotlinx/coroutines/flow/internal/h$a$a$b;->e:Lkotlinx/coroutines/flow/internal/h$a$a;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lkotlinx/coroutines/flow/internal/h$a$a;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
