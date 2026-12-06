.class public final Lkotlinx/coroutines/internal/i0;
.super Ljava/lang/Object;
.source "ThreadContext.kt"


# static fields
.field public static final a:Lkotlinx/coroutines/internal/e0;

.field private static final b:Lkotlin/u/c/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/p<",
            "Ljava/lang/Object;",
            "Lkotlin/t/g$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final c:Lkotlin/u/c/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/p<",
            "Lkotlinx/coroutines/w2<",
            "*>;",
            "Lkotlin/t/g$b;",
            "Lkotlinx/coroutines/w2<",
            "*>;>;"
        }
    .end annotation
.end field

.field private static final d:Lkotlin/u/c/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/p<",
            "Lkotlinx/coroutines/internal/l0;",
            "Lkotlin/t/g$b;",
            "Lkotlinx/coroutines/internal/l0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lkotlinx/coroutines/internal/e0;

    const-string v1, "NO_THREAD_ELEMENTS"

    invoke-direct {v0, v1}, Lkotlinx/coroutines/internal/e0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lkotlinx/coroutines/internal/i0;->a:Lkotlinx/coroutines/internal/e0;

    .line 2
    sget-object v0, Lkotlinx/coroutines/internal/i0$a;->a:Lkotlinx/coroutines/internal/i0$a;

    sput-object v0, Lkotlinx/coroutines/internal/i0;->b:Lkotlin/u/c/p;

    .line 3
    sget-object v0, Lkotlinx/coroutines/internal/i0$b;->a:Lkotlinx/coroutines/internal/i0$b;

    sput-object v0, Lkotlinx/coroutines/internal/i0;->c:Lkotlin/u/c/p;

    .line 4
    sget-object v0, Lkotlinx/coroutines/internal/i0$c;->a:Lkotlinx/coroutines/internal/i0$c;

    sput-object v0, Lkotlinx/coroutines/internal/i0;->d:Lkotlin/u/c/p;

    return-void
.end method

.method public static final a(Lkotlin/t/g;Ljava/lang/Object;)V
    .locals 2

    .line 1
    sget-object v0, Lkotlinx/coroutines/internal/i0;->a:Lkotlinx/coroutines/internal/e0;

    if-ne p1, v0, :cond_0

    return-void

    .line 2
    :cond_0
    instance-of v0, p1, Lkotlinx/coroutines/internal/l0;

    if-eqz v0, :cond_1

    .line 3
    check-cast p1, Lkotlinx/coroutines/internal/l0;

    invoke-virtual {p1, p0}, Lkotlinx/coroutines/internal/l0;->b(Lkotlin/t/g;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 4
    sget-object v1, Lkotlinx/coroutines/internal/i0;->c:Lkotlin/u/c/p;

    invoke-interface {p0, v0, v1}, Lkotlin/t/g;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    check-cast v0, Lkotlinx/coroutines/w2;

    .line 5
    invoke-interface {v0, p0, p1}, Lkotlinx/coroutines/w2;->z(Lkotlin/t/g;Ljava/lang/Object;)V

    :goto_0
    return-void

    .line 6
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final b(Lkotlin/t/g;)Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    .line 1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, Lkotlinx/coroutines/internal/i0;->b:Lkotlin/u/c/p;

    invoke-interface {p0, v0, v1}, Lkotlin/t/g;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final c(Lkotlin/t/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-nez p1, :cond_0

    .line 1
    invoke-static {p0}, Lkotlinx/coroutines/internal/i0;->b(Lkotlin/t/g;)Ljava/lang/Object;

    move-result-object p1

    :cond_0
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    if-ne p1, v0, :cond_1

    sget-object p0, Lkotlinx/coroutines/internal/i0;->a:Lkotlinx/coroutines/internal/e0;

    goto :goto_0

    .line 3
    :cond_1
    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_2

    .line 4
    new-instance v0, Lkotlinx/coroutines/internal/l0;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-direct {v0, p0, p1}, Lkotlinx/coroutines/internal/l0;-><init>(Lkotlin/t/g;I)V

    sget-object p1, Lkotlinx/coroutines/internal/i0;->d:Lkotlin/u/c/p;

    invoke-interface {p0, v0, p1}, Lkotlin/t/g;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    .line 5
    :cond_2
    check-cast p1, Lkotlinx/coroutines/w2;

    .line 6
    invoke-interface {p1, p0}, Lkotlinx/coroutines/w2;->J(Lkotlin/t/g;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    return-object p0
.end method
