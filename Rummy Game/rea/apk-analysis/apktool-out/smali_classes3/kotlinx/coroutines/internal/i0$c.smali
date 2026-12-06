.class final Lkotlinx/coroutines/internal/i0$c;
.super Lkotlin/u/d/m;
.source "ThreadContext.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/internal/i0;-><clinit>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/internal/l0;",
        "Lkotlin/t/g$b;",
        "Lkotlinx/coroutines/internal/l0;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lkotlinx/coroutines/internal/i0$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlinx/coroutines/internal/i0$c;

    invoke-direct {v0}, Lkotlinx/coroutines/internal/i0$c;-><init>()V

    sput-object v0, Lkotlinx/coroutines/internal/i0$c;->a:Lkotlinx/coroutines/internal/i0$c;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/internal/l0;Lkotlin/t/g$b;)Lkotlinx/coroutines/internal/l0;
    .locals 1

    .line 1
    instance-of v0, p2, Lkotlinx/coroutines/w2;

    if-eqz v0, :cond_0

    .line 2
    check-cast p2, Lkotlinx/coroutines/w2;

    iget-object v0, p1, Lkotlinx/coroutines/internal/l0;->a:Lkotlin/t/g;

    invoke-interface {p2, v0}, Lkotlinx/coroutines/w2;->J(Lkotlin/t/g;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Lkotlinx/coroutines/internal/l0;->a(Lkotlinx/coroutines/w2;Ljava/lang/Object;)V

    :cond_0
    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlinx/coroutines/internal/l0;

    check-cast p2, Lkotlin/t/g$b;

    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/internal/i0$c;->a(Lkotlinx/coroutines/internal/l0;Lkotlin/t/g$b;)Lkotlinx/coroutines/internal/l0;

    return-object p1
.end method
