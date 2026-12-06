.class public final Lkotlinx/coroutines/i0$a;
.super Lkotlin/t/b;
.source "CoroutineDispatcher.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/i0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/b<",
        "Lkotlin/t/e;",
        "Lkotlinx/coroutines/i0;",
        ">;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    .line 2
    sget-object v1, Lkotlinx/coroutines/i0$a$a;->a:Lkotlinx/coroutines/i0$a$a;

    .line 3
    invoke-direct {p0, v0, v1}, Lkotlin/t/b;-><init>(Lkotlin/t/g$c;Lkotlin/u/c/l;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Lkotlinx/coroutines/i0$a;-><init>()V

    return-void
.end method
