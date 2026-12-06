.class public abstract Lkotlin/t/b;
.super Ljava/lang/Object;
.source "CoroutineContextImpl.kt"

# interfaces
.implements Lkotlin/t/g$c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B::",
        "Lkotlin/t/g$b;",
        "E::TB;>",
        "Ljava/lang/Object;",
        "Lkotlin/t/g$c<",
        "TE;>;"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Lkotlin/t/g$b;",
            "TE;>;"
        }
    .end annotation
.end field

.field private final b:Lkotlin/t/g$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/g$c<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/t/g$c;Lkotlin/u/c/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g$c<",
            "TB;>;",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/g$b;",
            "+TE;>;)V"
        }
    .end annotation

    const-string v0, "baseKey"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "safeCast"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lkotlin/t/b;->a:Lkotlin/u/c/l;

    .line 3
    instance-of p2, p1, Lkotlin/t/b;

    if-eqz p2, :cond_0

    check-cast p1, Lkotlin/t/b;

    iget-object p1, p1, Lkotlin/t/b;->b:Lkotlin/t/g$c;

    :cond_0
    iput-object p1, p0, Lkotlin/t/b;->b:Lkotlin/t/g$c;

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/t/g$c;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g$c<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eq p1, p0, :cond_1

    .line 1
    iget-object v0, p0, Lkotlin/t/b;->b:Lkotlin/t/g$c;

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public final b(Lkotlin/t/g$b;)Lkotlin/t/g$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g$b;",
            ")TE;"
        }
    .end annotation

    const-string v0, "element"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lkotlin/t/b;->a:Lkotlin/u/c/l;

    invoke-interface {v0, p1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/t/g$b;

    return-object p1
.end method
