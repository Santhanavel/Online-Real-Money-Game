.class public final Lkotlinx/coroutines/u0;
.super Ljava/lang/Object;
.source "DefaultExecutor.kt"


# static fields
.field private static final a:Z

.field private static final b:Lkotlinx/coroutines/x0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "kotlinx.coroutines.main.delay"

    const/4 v1, 0x1

    .line 1
    invoke-static {v0, v1}, Lkotlinx/coroutines/internal/f0;->e(Ljava/lang/String;Z)Z

    move-result v0

    sput-boolean v0, Lkotlinx/coroutines/u0;->a:Z

    .line 2
    invoke-static {}, Lkotlinx/coroutines/u0;->b()Lkotlinx/coroutines/x0;

    move-result-object v0

    sput-object v0, Lkotlinx/coroutines/u0;->b:Lkotlinx/coroutines/x0;

    return-void
.end method

.method public static final a()Lkotlinx/coroutines/x0;
    .locals 1

    .line 1
    sget-object v0, Lkotlinx/coroutines/u0;->b:Lkotlinx/coroutines/x0;

    return-object v0
.end method

.method private static final b()Lkotlinx/coroutines/x0;
    .locals 2

    .line 1
    sget-boolean v0, Lkotlinx/coroutines/u0;->a:Z

    if-nez v0, :cond_0

    sget-object v0, Lkotlinx/coroutines/t0;->g:Lkotlinx/coroutines/t0;

    return-object v0

    .line 2
    :cond_0
    invoke-static {}, Lkotlinx/coroutines/d1;->c()Lkotlinx/coroutines/k2;

    move-result-object v0

    .line 3
    invoke-static {v0}, Lkotlinx/coroutines/internal/x;->c(Lkotlinx/coroutines/k2;)Z

    move-result v1

    if-nez v1, :cond_2

    instance-of v1, v0, Lkotlinx/coroutines/x0;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    check-cast v0, Lkotlinx/coroutines/x0;

    goto :goto_1

    :cond_2
    :goto_0
    sget-object v0, Lkotlinx/coroutines/t0;->g:Lkotlinx/coroutines/t0;

    :goto_1
    return-object v0
.end method
