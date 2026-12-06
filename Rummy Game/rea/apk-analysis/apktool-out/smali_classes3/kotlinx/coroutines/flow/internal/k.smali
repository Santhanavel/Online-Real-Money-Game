.class public final Lkotlinx/coroutines/flow/internal/k;
.super Ljava/lang/Object;
.source "SafeCollector.kt"

# interfaces
.implements Lkotlin/t/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/coroutines/flow/internal/k$a;
    }
.end annotation


# static fields
.field public static final c:Lkotlinx/coroutines/flow/internal/k$a;


# instance fields
.field public final a:Ljava/lang/Throwable;

.field private final b:Lkotlin/t/g$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/g$c<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkotlinx/coroutines/flow/internal/k$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lkotlinx/coroutines/flow/internal/k$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lkotlinx/coroutines/flow/internal/k;->c:Lkotlinx/coroutines/flow/internal/k$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/k;->a:Ljava/lang/Throwable;

    .line 2
    sget-object p1, Lkotlinx/coroutines/flow/internal/k;->c:Lkotlinx/coroutines/flow/internal/k$a;

    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/k;->b:Lkotlin/t/g$c;

    return-void
.end method


# virtual methods
.method public fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lkotlin/u/c/p<",
            "-TR;-",
            "Lkotlin/t/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lkotlin/t/g$b$a;->a(Lkotlin/t/g$b;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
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
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->b(Lkotlin/t/g$b;Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p1

    return-object p1
.end method

.method public getKey()Lkotlin/t/g$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/t/g$c<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/flow/internal/k;->b:Lkotlin/t/g$c;

    return-object v0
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
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->c(Lkotlin/t/g$b;Lkotlin/t/g$c;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method

.method public plus(Lkotlin/t/g;)Lkotlin/t/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->d(Lkotlin/t/g$b;Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method
