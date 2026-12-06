.class final Lkotlinx/coroutines/h0$a;
.super Lkotlin/u/d/m;
.source "CoroutineContext.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/h0;->a(Lkotlin/t/g;)Lkotlin/t/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/p<",
        "Lkotlin/t/g;",
        "Lkotlin/t/g$b;",
        "Lkotlin/t/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lkotlinx/coroutines/h0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlinx/coroutines/h0$a;

    invoke-direct {v0}, Lkotlinx/coroutines/h0$a;-><init>()V

    sput-object v0, Lkotlinx/coroutines/h0$a;->a:Lkotlinx/coroutines/h0$a;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/t/g;Lkotlin/t/g$b;)Lkotlin/t/g;
    .locals 1

    .line 1
    instance-of v0, p2, Lkotlinx/coroutines/f0;

    if-eqz v0, :cond_0

    check-cast p2, Lkotlinx/coroutines/f0;

    invoke-interface {p2}, Lkotlinx/coroutines/f0;->F()Lkotlinx/coroutines/f0;

    move-result-object p2

    :cond_0
    invoke-interface {p1, p2}, Lkotlin/t/g;->plus(Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/t/g;

    check-cast p2, Lkotlin/t/g$b;

    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/h0$a;->a(Lkotlin/t/g;Lkotlin/t/g$b;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method
