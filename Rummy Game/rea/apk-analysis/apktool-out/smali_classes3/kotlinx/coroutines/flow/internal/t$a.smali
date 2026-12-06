.class final synthetic Lkotlinx/coroutines/flow/internal/t$a;
.super Lkotlin/u/d/j;
.source "SafeCollector.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/internal/t;-><clinit>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1000
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/j;",
        "Lkotlin/u/c/q<",
        "Lkotlinx/coroutines/flow/f<",
        "-",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final j:Lkotlinx/coroutines/flow/internal/t$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlinx/coroutines/flow/internal/t$a;

    invoke-direct {v0}, Lkotlinx/coroutines/flow/internal/t$a;-><init>()V

    sput-object v0, Lkotlinx/coroutines/flow/internal/t$a;->j:Lkotlinx/coroutines/flow/internal/t$a;

    return-void
.end method

.method constructor <init>()V
    .locals 6

    const-class v2, Lkotlinx/coroutines/flow/f;

    const/4 v1, 0x3

    const-string v3, "emit"

    const-string v4, "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lkotlin/u/d/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlinx/coroutines/flow/f;

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Lkotlinx/coroutines/flow/internal/t$a;->m(Lkotlinx/coroutines/flow/f;Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final m(Lkotlinx/coroutines/flow/f;Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2, p3}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
