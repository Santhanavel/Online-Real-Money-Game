.class public final Lkotlinx/coroutines/flow/o$a;
.super Ljava/lang/Object;
.source "SafeCollector.common.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/o;->a(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/e<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/flow/e;

.field final synthetic b:Lkotlin/u/c/p;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;)V
    .locals 0

    iput-object p1, p0, Lkotlinx/coroutines/flow/o$a;->a:Lkotlinx/coroutines/flow/e;

    iput-object p2, p0, Lkotlinx/coroutines/flow/o$a;->b:Lkotlin/u/c/p;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-TT;>;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/u/d/u;

    invoke-direct {v0}, Lkotlin/u/d/u;-><init>()V

    .line 2
    iget-object v1, p0, Lkotlinx/coroutines/flow/o$a;->a:Lkotlinx/coroutines/flow/e;

    new-instance v2, Lkotlinx/coroutines/flow/o$b;

    iget-object v3, p0, Lkotlinx/coroutines/flow/o$a;->b:Lkotlin/u/c/p;

    invoke-direct {v2, v0, p1, v3}, Lkotlinx/coroutines/flow/o$b;-><init>(Lkotlin/u/d/u;Lkotlinx/coroutines/flow/f;Lkotlin/u/c/p;)V

    invoke-interface {v1, v2, p2}, Lkotlinx/coroutines/flow/e;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    .line 3
    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
