.class public final Lcom/swmansion/rnscreens/a;
.super Landroidx/appcompat/widget/SearchView;
.source "CustomSearchView.kt"


# instance fields
.field private G0:Landroidx/appcompat/widget/SearchView$k;

.field private H0:Landroid/view/View$OnClickListener;

.field private I0:Landroidx/activity/b;

.field private final J0:Lcom/swmansion/rnscreens/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/fragment/app/Fragment;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fragment"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Landroidx/appcompat/widget/SearchView;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Lcom/swmansion/rnscreens/a$c;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Lcom/swmansion/rnscreens/a$c;-><init>(Lcom/swmansion/rnscreens/a;Z)V

    iput-object p1, p0, Lcom/swmansion/rnscreens/a;->I0:Landroidx/activity/b;

    .line 3
    new-instance v0, Lcom/swmansion/rnscreens/d;

    invoke-direct {v0, p2, p1}, Lcom/swmansion/rnscreens/d;-><init>(Landroidx/fragment/app/Fragment;Landroidx/activity/b;)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/a;->J0:Lcom/swmansion/rnscreens/d;

    .line 4
    new-instance p1, Lcom/swmansion/rnscreens/a$a;

    invoke-direct {p1, p0}, Lcom/swmansion/rnscreens/a$a;-><init>(Lcom/swmansion/rnscreens/a;)V

    invoke-super {p0, p1}, Landroidx/appcompat/widget/SearchView;->setOnSearchClickListener(Landroid/view/View$OnClickListener;)V

    .line 5
    new-instance p1, Lcom/swmansion/rnscreens/a$b;

    invoke-direct {p1, p0}, Lcom/swmansion/rnscreens/a$b;-><init>(Lcom/swmansion/rnscreens/a;)V

    invoke-super {p0, p1}, Landroidx/appcompat/widget/SearchView;->setOnCloseListener(Landroidx/appcompat/widget/SearchView$k;)V

    const p1, 0x7fffffff

    .line 6
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/SearchView;->setMaxWidth(I)V

    return-void
.end method

.method public static final synthetic m0(Lcom/swmansion/rnscreens/a;)Lcom/swmansion/rnscreens/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/swmansion/rnscreens/a;->J0:Lcom/swmansion/rnscreens/d;

    return-object p0
.end method

.method public static final synthetic n0(Lcom/swmansion/rnscreens/a;)Landroidx/appcompat/widget/SearchView$k;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/swmansion/rnscreens/a;->G0:Landroidx/appcompat/widget/SearchView$k;

    return-object p0
.end method

.method public static final synthetic o0(Lcom/swmansion/rnscreens/a;)Landroid/view/View$OnClickListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/swmansion/rnscreens/a;->H0:Landroid/view/View$OnClickListener;

    return-object p0
.end method


# virtual methods
.method public final getOverrideBackAction()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/a;->J0:Lcom/swmansion/rnscreens/d;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/d;->a()Z

    move-result v0

    return v0
.end method

.method protected onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->L()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/swmansion/rnscreens/a;->J0:Lcom/swmansion/rnscreens/d;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/d;->b()V

    :cond_0
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/appcompat/widget/SearchView;->onDetachedFromWindow()V

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/a;->J0:Lcom/swmansion/rnscreens/d;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/d;->c()V

    return-void
.end method

.method public final p0()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/SearchView;->setIconified(Z)V

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->requestFocusFromTouch()Z

    return-void
.end method

.method public setOnCloseListener(Landroidx/appcompat/widget/SearchView$k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/a;->G0:Landroidx/appcompat/widget/SearchView$k;

    return-void
.end method

.method public setOnSearchClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/a;->H0:Landroid/view/View$OnClickListener;

    return-void
.end method

.method public final setOverrideBackAction(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/a;->J0:Lcom/swmansion/rnscreens/d;

    invoke-virtual {v0, p1}, Lcom/swmansion/rnscreens/d;->d(Z)V

    return-void
.end method
