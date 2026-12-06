.class public abstract Lkotlin/t/j/a/d;
.super Lkotlin/t/j/a/a;
.source "ContinuationImpl.kt"


# instance fields
.field private final _context:Lkotlin/t/g;

.field private transient intercepted:Lkotlin/t/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/t/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/t/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-nez p1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 3
    :cond_0
    invoke-interface {p1}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    :goto_0
    invoke-direct {p0, p1, v0}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;Lkotlin/t/g;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/t/d;Lkotlin/t/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/t/g;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lkotlin/t/j/a/a;-><init>(Lkotlin/t/d;)V

    .line 2
    iput-object p2, p0, Lkotlin/t/j/a/d;->_context:Lkotlin/t/g;

    return-void
.end method


# virtual methods
.method public getContext()Lkotlin/t/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/t/j/a/d;->_context:Lkotlin/t/g;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final intercepted()Lkotlin/t/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/t/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkotlin/t/j/a/d;->intercepted:Lkotlin/t/d;

    if-nez v0, :cond_1

    .line 2
    invoke-virtual {p0}, Lkotlin/t/j/a/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    sget-object v1, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-interface {v0, v1}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    check-cast v0, Lkotlin/t/e;

    if-nez v0, :cond_0

    move-object v0, p0

    goto :goto_0

    :cond_0
    invoke-interface {v0, p0}, Lkotlin/t/e;->f(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object v0

    .line 3
    :goto_0
    iput-object v0, p0, Lkotlin/t/j/a/d;->intercepted:Lkotlin/t/d;

    :cond_1
    return-object v0
.end method

.method protected releaseIntercepted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlin/t/j/a/d;->intercepted:Lkotlin/t/d;

    if-eqz v0, :cond_0

    if-eq v0, p0, :cond_0

    .line 2
    invoke-virtual {p0}, Lkotlin/t/j/a/d;->getContext()Lkotlin/t/g;

    move-result-object v1

    sget-object v2, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-interface {v1, v2}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v1

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast v1, Lkotlin/t/e;

    invoke-interface {v1, v0}, Lkotlin/t/e;->c(Lkotlin/t/d;)V

    .line 3
    :cond_0
    sget-object v0, Lkotlin/t/j/a/c;->a:Lkotlin/t/j/a/c;

    iput-object v0, p0, Lkotlin/t/j/a/d;->intercepted:Lkotlin/t/d;

    return-void
.end method
