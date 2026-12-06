.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a;
.super Ljava/lang/Object;
.source "SafeCollector.common.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->g(Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;Lkotlin/u/c/a;Lkotlinx/coroutines/flow/e;Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/e<",
        "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/flow/e;

.field final synthetic b:Lkotlin/u/c/a;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a;->a:Lkotlinx/coroutines/flow/e;

    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a;->b:Lkotlin/u/c/a;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a;->a:Lkotlinx/coroutines/flow/e;

    new-instance v1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;

    iget-object v2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a;->b:Lkotlin/u/c/a;

    invoke-direct {v1, p1, v2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;-><init>(Lkotlinx/coroutines/flow/f;Lkotlin/u/c/a;)V

    invoke-interface {v0, v1, p2}, Lkotlinx/coroutines/flow/e;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    .line 2
    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
