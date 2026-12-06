.class public final Lkotlin/coroutines/intrinsics/b$b;
.super Lkotlin/t/j/a/d;
.source "IntrinsicsJvm.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlin/coroutines/intrinsics/b;->a(Lkotlin/u/c/l;Lkotlin/t/d;)Lkotlin/t/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private a:I

.field final synthetic b:Lkotlin/u/c/l;


# direct methods
.method public constructor <init>(Lkotlin/t/d;Lkotlin/t/g;Lkotlin/u/c/l;)V
    .locals 0

    iput-object p3, p0, Lkotlin/coroutines/intrinsics/b$b;->b:Lkotlin/u/c/l;

    .line 1
    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;Lkotlin/t/g;)V

    return-void
.end method


# virtual methods
.method protected invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lkotlin/coroutines/intrinsics/b$b;->a:I

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lkotlin/coroutines/intrinsics/b$b;->a:I

    .line 3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This coroutine had already completed"

    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 5
    :cond_1
    iput v1, p0, Lkotlin/coroutines/intrinsics/b$b;->a:I

    .line 6
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 7
    iget-object p1, p0, Lkotlin/coroutines/intrinsics/b$b;->b:Lkotlin/u/c/l;

    invoke-static {p1, v1}, Lkotlin/u/d/b0;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    check-cast p1, Lkotlin/u/c/l;

    invoke-interface {p1, p0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_0
    return-object p1
.end method
