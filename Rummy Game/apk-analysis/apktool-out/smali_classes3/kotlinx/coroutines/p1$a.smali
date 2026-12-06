.class public final Lkotlinx/coroutines/p1$a;
.super Lkotlin/t/b;
.source "Executors.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/p1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/b<",
        "Lkotlinx/coroutines/i0;",
        "Lkotlinx/coroutines/p1;",
        ">;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlinx/coroutines/i0;->a:Lkotlinx/coroutines/i0$a;

    .line 2
    sget-object v1, Lkotlinx/coroutines/p1$a$a;->a:Lkotlinx/coroutines/p1$a$a;

    .line 3
    invoke-direct {p0, v0, v1}, Lkotlin/t/b;-><init>(Lkotlin/t/g$c;Lkotlin/u/c/l;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Lkotlinx/coroutines/p1$a;-><init>()V

    return-void
.end method
