.class final Lkotlinx/coroutines/k1$a;
.super Lkotlinx/coroutines/k1$c;
.source "EventLoop.common.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/k1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final d:Lkotlinx/coroutines/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/n<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlinx/coroutines/k1;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/k1;JLkotlinx/coroutines/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlinx/coroutines/n<",
            "-",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lkotlinx/coroutines/k1$a;->e:Lkotlinx/coroutines/k1;

    .line 2
    invoke-direct {p0, p2, p3}, Lkotlinx/coroutines/k1$c;-><init>(J)V

    .line 3
    iput-object p4, p0, Lkotlinx/coroutines/k1$a;->d:Lkotlinx/coroutines/n;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/k1$a;->d:Lkotlinx/coroutines/n;

    iget-object v1, p0, Lkotlinx/coroutines/k1$a;->e:Lkotlinx/coroutines/k1;

    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    invoke-interface {v0, v1, v2}, Lkotlinx/coroutines/n;->n(Lkotlinx/coroutines/i0;Ljava/lang/Object;)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-super {p0}, Lkotlinx/coroutines/k1$c;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lkotlinx/coroutines/k1$a;->d:Lkotlinx/coroutines/n;

    invoke-static {v0, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
