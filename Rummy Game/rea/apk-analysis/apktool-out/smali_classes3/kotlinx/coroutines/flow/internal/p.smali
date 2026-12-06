.class final Lkotlinx/coroutines/flow/internal/p;
.super Ljava/lang/Object;
.source "SafeCollector.kt"

# interfaces
.implements Lkotlin/t/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/t/d<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lkotlinx/coroutines/flow/internal/p;

.field private static final b:Lkotlin/t/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlinx/coroutines/flow/internal/p;

    invoke-direct {v0}, Lkotlinx/coroutines/flow/internal/p;-><init>()V

    sput-object v0, Lkotlinx/coroutines/flow/internal/p;->a:Lkotlinx/coroutines/flow/internal/p;

    .line 1
    sget-object v0, Lkotlin/t/h;->a:Lkotlin/t/h;

    sput-object v0, Lkotlinx/coroutines/flow/internal/p;->b:Lkotlin/t/g;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getContext()Lkotlin/t/g;
    .locals 1

    .line 1
    sget-object v0, Lkotlinx/coroutines/flow/internal/p;->b:Lkotlin/t/g;

    return-object v0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method
