.class final Lkotlinx/coroutines/flow/internal/s$a;
.super Lkotlin/u/d/m;
.source "SafeCollector.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/internal/s;-><init>(Lkotlinx/coroutines/flow/f;Lkotlin/t/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/p<",
        "Ljava/lang/Integer;",
        "Lkotlin/t/g$b;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lkotlinx/coroutines/flow/internal/s$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlinx/coroutines/flow/internal/s$a;

    invoke-direct {v0}, Lkotlinx/coroutines/flow/internal/s$a;-><init>()V

    sput-object v0, Lkotlinx/coroutines/flow/internal/s$a;->a:Lkotlinx/coroutines/flow/internal/s$a;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(ILkotlin/t/g$b;)Ljava/lang/Integer;
    .locals 0

    add-int/lit8 p1, p1, 0x1

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Lkotlin/t/g$b;

    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/flow/internal/s$a;->a(ILkotlin/t/g$b;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
