.class final Lcom/swmansion/rnscreens/SearchBarView$a;
.super Lkotlin/u/d/m;
.source "SearchBarView.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/SearchBarView;->onAttachedToWindow()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/l<",
        "Lcom/swmansion/rnscreens/a;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/SearchBarView;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/SearchBarView;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView$a;->a:Lcom/swmansion/rnscreens/SearchBarView;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/swmansion/rnscreens/a;)V
    .locals 2

    const-string v0, "newSearchView"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView$a;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-static {v0}, Lcom/swmansion/rnscreens/SearchBarView;->a(Lcom/swmansion/rnscreens/SearchBarView;)Lcom/swmansion/rnscreens/q;

    move-result-object v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView$a;->a:Lcom/swmansion/rnscreens/SearchBarView;

    new-instance v1, Lcom/swmansion/rnscreens/q;

    invoke-direct {v1, p1}, Lcom/swmansion/rnscreens/q;-><init>(Landroidx/appcompat/widget/SearchView;)V

    invoke-static {v0, v1}, Lcom/swmansion/rnscreens/SearchBarView;->h(Lcom/swmansion/rnscreens/SearchBarView;Lcom/swmansion/rnscreens/q;)V

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView$a;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-static {p1}, Lcom/swmansion/rnscreens/SearchBarView;->i(Lcom/swmansion/rnscreens/SearchBarView;)V

    .line 4
    iget-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView$a;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/SearchBarView;->getAutoFocus()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 5
    iget-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView$a;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-static {p1}, Lcom/swmansion/rnscreens/SearchBarView;->b(Lcom/swmansion/rnscreens/SearchBarView;)Lcom/swmansion/rnscreens/j;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/j;->D()Lcom/swmansion/rnscreens/a;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/a;->p0()V

    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/swmansion/rnscreens/a;

    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/SearchBarView$a;->a(Lcom/swmansion/rnscreens/a;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
