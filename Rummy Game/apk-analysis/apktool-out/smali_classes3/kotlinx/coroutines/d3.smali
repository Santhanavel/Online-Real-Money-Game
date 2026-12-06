.class public final Lkotlinx/coroutines/d3;
.super Lkotlin/t/a;
.source "Unconfined.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/coroutines/d3$a;
    }
.end annotation


# static fields
.field public static final b:Lkotlinx/coroutines/d3$a;


# instance fields
.field public a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkotlinx/coroutines/d3$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lkotlinx/coroutines/d3$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lkotlinx/coroutines/d3;->b:Lkotlinx/coroutines/d3$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lkotlinx/coroutines/d3;->b:Lkotlinx/coroutines/d3$a;

    invoke-direct {p0, v0}, Lkotlin/t/a;-><init>(Lkotlin/t/g$c;)V

    return-void
.end method
