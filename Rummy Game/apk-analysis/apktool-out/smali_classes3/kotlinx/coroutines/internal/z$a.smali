.class final Lkotlinx/coroutines/internal/z$a;
.super Lkotlin/u/d/m;
.source "OnUndeliveredElement.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/internal/z;->a(Lkotlin/u/c/l;Ljava/lang/Object;Lkotlin/t/g;)Lkotlin/u/c/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "TE;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlin/t/g;


# direct methods
.method constructor <init>(Lkotlin/u/c/l;Ljava/lang/Object;Lkotlin/t/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-TE;",
            "Lkotlin/q;",
            ">;TE;",
            "Lkotlin/t/g;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lkotlinx/coroutines/internal/z$a;->a:Lkotlin/u/c/l;

    iput-object p2, p0, Lkotlinx/coroutines/internal/z$a;->b:Ljava/lang/Object;

    iput-object p3, p0, Lkotlinx/coroutines/internal/z$a;->c:Lkotlin/t/g;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lkotlinx/coroutines/internal/z$a;->a:Lkotlin/u/c/l;

    iget-object v0, p0, Lkotlinx/coroutines/internal/z$a;->b:Ljava/lang/Object;

    iget-object v1, p0, Lkotlinx/coroutines/internal/z$a;->c:Lkotlin/t/g;

    invoke-static {p1, v0, v1}, Lkotlinx/coroutines/internal/z;->b(Lkotlin/u/c/l;Ljava/lang/Object;Lkotlin/t/g;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lkotlinx/coroutines/internal/z$a;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
