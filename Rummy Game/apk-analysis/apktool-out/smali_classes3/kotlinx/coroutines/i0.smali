.class public abstract Lkotlinx/coroutines/i0;
.super Lkotlin/t/a;
.source "CoroutineDispatcher.kt"

# interfaces
.implements Lkotlin/t/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/coroutines/i0$a;
    }
.end annotation


# static fields
.field public static final a:Lkotlinx/coroutines/i0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkotlinx/coroutines/i0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lkotlinx/coroutines/i0$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lkotlinx/coroutines/i0;->a:Lkotlinx/coroutines/i0$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-direct {p0, v0}, Lkotlin/t/a;-><init>(Lkotlin/t/g$c;)V

    return-void
.end method


# virtual methods
.method public abstract N(Lkotlin/t/g;Ljava/lang/Runnable;)V
.end method

.method public T(Lkotlin/t/g;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/i0;->N(Lkotlin/t/g;Ljava/lang/Runnable;)V

    return-void
.end method

.method public W(Lkotlin/t/g;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public Y(I)Lkotlinx/coroutines/i0;
    .locals 1

    .line 1
    invoke-static {p1}, Lkotlinx/coroutines/internal/p;->a(I)V

    .line 2
    new-instance v0, Lkotlinx/coroutines/internal/o;

    invoke-direct {v0, p0, p1}, Lkotlinx/coroutines/internal/o;-><init>(Lkotlinx/coroutines/i0;I)V

    return-object v0
.end method

.method public final c(Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lkotlinx/coroutines/internal/i;

    .line 2
    invoke-virtual {p1}, Lkotlinx/coroutines/internal/i;->s()V

    return-void
.end method

.method public final f(Lkotlin/t/d;)Lkotlin/t/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/t/d<",
            "-TT;>;)",
            "Lkotlin/t/d<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlinx/coroutines/internal/i;

    invoke-direct {v0, p0, p1}, Lkotlinx/coroutines/internal/i;-><init>(Lkotlinx/coroutines/i0;Lkotlin/t/d;)V

    return-object v0
.end method

.method public get(Lkotlin/t/g$c;)Lkotlin/t/g$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lkotlin/t/g$b;",
            ">(",
            "Lkotlin/t/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/e$a;->a(Lkotlin/t/e;Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p1

    return-object p1
.end method

.method public minusKey(Lkotlin/t/g$c;)Lkotlin/t/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g$c<",
            "*>;)",
            "Lkotlin/t/g;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/e$a;->b(Lkotlin/t/e;Lkotlin/t/g$c;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Lkotlinx/coroutines/s0;->a(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lkotlinx/coroutines/s0;->b(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
