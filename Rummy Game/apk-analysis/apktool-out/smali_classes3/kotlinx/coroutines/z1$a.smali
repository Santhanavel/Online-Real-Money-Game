.class public final Lkotlinx/coroutines/z1$a;
.super Ljava/lang/Object;
.source "Job.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/z1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static synthetic a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    .locals 0

    if-nez p3, :cond_1

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 1
    :cond_0
    invoke-interface {p0, p1}, Lkotlinx/coroutines/z1;->b(Ljava/util/concurrent/CancellationException;)V

    return-void

    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: cancel"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static b(Lkotlinx/coroutines/z1;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/z1;",
            "TR;",
            "Lkotlin/u/c/p<",
            "-TR;-",
            "Lkotlin/t/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lkotlin/t/g$b$a;->a(Lkotlin/t/g$b;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static c(Lkotlinx/coroutines/z1;Lkotlin/t/g$c;)Lkotlin/t/g$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lkotlin/t/g$b;",
            ">(",
            "Lkotlinx/coroutines/z1;",
            "Lkotlin/t/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->b(Lkotlin/t/g$b;Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lkotlinx/coroutines/z1;ZZLkotlin/u/c/l;ILjava/lang/Object;)Lkotlinx/coroutines/f1;
    .locals 0

    if-nez p5, :cond_2

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    const/4 p2, 0x1

    .line 1
    :cond_1
    invoke-interface {p0, p1, p2, p3}, Lkotlinx/coroutines/z1;->m(ZZLkotlin/u/c/l;)Lkotlinx/coroutines/f1;

    move-result-object p0

    return-object p0

    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: invokeOnCompletion"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static e(Lkotlinx/coroutines/z1;Lkotlin/t/g$c;)Lkotlin/t/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/z1;",
            "Lkotlin/t/g$c<",
            "*>;)",
            "Lkotlin/t/g;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->c(Lkotlin/t/g$b;Lkotlin/t/g$c;)Lkotlin/t/g;

    move-result-object p0

    return-object p0
.end method

.method public static f(Lkotlinx/coroutines/z1;Lkotlin/t/g;)Lkotlin/t/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$b$a;->d(Lkotlin/t/g$b;Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p0

    return-object p0
.end method
