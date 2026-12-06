.class final Lkotlinx/coroutines/c3;
.super Ljava/lang/Object;
.source "CoroutineContext.kt"

# interfaces
.implements Lkotlin/t/g$b;
.implements Lkotlin/t/g$c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/t/g$b;",
        "Lkotlin/t/g$c<",
        "Lkotlinx/coroutines/c3;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lkotlinx/coroutines/c3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlinx/coroutines/c3;

    invoke-direct {v0}, Lkotlinx/coroutines/c3;-><init>()V

    sput-object v0, Lkotlinx/coroutines/c3;->a:Lkotlinx/coroutines/c3;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/t/g$c<",
            "*>;"
        }
    .end annotation

    return-object p0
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
