.class public final Lcom/swmansion/rnscreens/j;
.super Lcom/swmansion/rnscreens/ScreenFragment;
.source "ScreenStackFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/j$b;,
        Lcom/swmansion/rnscreens/j$a;
    }
.end annotation


# instance fields
.field private i:Lcom/google/android/material/appbar/AppBarLayout;

.field private j:Landroidx/appcompat/widget/Toolbar;

.field private k:Z

.field private l:Z

.field private m:Lcom/swmansion/rnscreens/a;

.field private n:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "-",
            "Lcom/swmansion/rnscreens/a;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/ScreenFragment;-><init>()V

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>(Lcom/swmansion/rnscreens/Screen;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ValidFragment"
        }
    .end annotation

    const-string v0, "screenView"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/ScreenFragment;-><init>(Lcom/swmansion/rnscreens/Screen;)V

    return-void
.end method

.method private final E()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 2
    :goto_0
    instance-of v1, v0, Lcom/swmansion/rnscreens/h;

    if-eqz v1, :cond_1

    .line 3
    check-cast v0, Lcom/swmansion/rnscreens/h;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/h;->z()V

    :cond_1
    return-void
.end method

.method private final K()Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getHeaderConfig()Lcom/swmansion/rnscreens/l;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/l;->getConfigSubviewsCount()I

    move-result v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v0, :cond_2

    if-lez v2, :cond_2

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_2

    .line 3
    invoke-virtual {v0, v3}, Lcom/swmansion/rnscreens/l;->d(I)Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;

    move-result-object v4

    .line 4
    invoke-virtual {v4}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;->getType()Lcom/swmansion/rnscreens/ScreenStackHeaderSubview$Type;

    move-result-object v4

    sget-object v5, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview$Type;->SEARCH_BAR:Lcom/swmansion/rnscreens/ScreenStackHeaderSubview$Type;

    if-ne v4, v5, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    return v1
.end method

.method private final L(Landroid/view/Menu;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/j;->K()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/swmansion/rnscreens/j;->m:Lcom/swmansion/rnscreens/a;

    if-nez v1, :cond_0

    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Lcom/swmansion/rnscreens/a;

    invoke-direct {v1, v0, p0}, Lcom/swmansion/rnscreens/a;-><init>(Landroid/content/Context;Landroidx/fragment/app/Fragment;)V

    .line 6
    iput-object v1, p0, Lcom/swmansion/rnscreens/j;->m:Lcom/swmansion/rnscreens/a;

    .line 7
    iget-object v0, p0, Lcom/swmansion/rnscreens/j;->n:Lkotlin/u/c/l;

    if-eqz v0, :cond_0

    invoke-interface {v0, v1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/q;

    :cond_0
    const-string v0, ""

    .line 8
    invoke-interface {p1, v0}, Landroid/view/Menu;->add(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    move-result-object p1

    const/4 v0, 0x2

    .line 9
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    const-string v0, "item"

    .line 10
    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/swmansion/rnscreens/j;->m:Lcom/swmansion/rnscreens/a;

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    :cond_1
    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/swmansion/rnscreens/h;

    if-eqz v1, :cond_2

    .line 3
    check-cast v0, Lcom/swmansion/rnscreens/h;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/h;->getRootScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/swmansion/rnscreens/j;

    if-eqz v1, :cond_0

    .line 6
    check-cast v0, Lcom/swmansion/rnscreens/j;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/j;->B()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    :goto_0
    return v0

    .line 7
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ScreenStackFragment added into a non-stack container"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final C()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/swmansion/rnscreens/h;

    if-eqz v1, :cond_0

    .line 3
    check-cast v0, Lcom/swmansion/rnscreens/h;

    invoke-virtual {v0, p0}, Lcom/swmansion/rnscreens/h;->v(Lcom/swmansion/rnscreens/j;)V

    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ScreenStackFragment added into a non-stack container"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final D()Lcom/swmansion/rnscreens/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/j;->m:Lcom/swmansion/rnscreens/a;

    return-object v0
.end method

.method public final F()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, p0, Lcom/swmansion/rnscreens/j;->j:Landroidx/appcompat/widget/Toolbar;

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-ne v2, v0, :cond_0

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->removeView(Landroid/view/View;)V

    :cond_0
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/swmansion/rnscreens/j;->j:Landroidx/appcompat/widget/Toolbar;

    return-void
.end method

.method public final G(Lkotlin/u/c/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-",
            "Lcom/swmansion/rnscreens/a;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/j;->n:Lkotlin/u/c/l;

    return-void
.end method

.method public final H(Landroidx/appcompat/widget/Toolbar;)V
    .locals 3

    const-string v0, "toolbar"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 2
    :cond_0
    new-instance v0, Lcom/google/android/material/appbar/AppBarLayout$d;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Lcom/google/android/material/appbar/AppBarLayout$d;-><init>(II)V

    const/4 v1, 0x0

    .line 3
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout$d;->d(I)V

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 5
    iput-object p1, p0, Lcom/swmansion/rnscreens/j;->j:Landroidx/appcompat/widget/Toolbar;

    return-void
.end method

.method public final I(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/j;->k:Z

    if-eq v0, p1, :cond_2

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/high16 v1, 0x40800000    # 4.0f

    invoke-static {v1}, Lcom/facebook/react/uimanager/o;->c(F)F

    move-result v1

    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout;->setTargetElevation(F)V

    .line 3
    :cond_1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/j;->k:Z

    :cond_2
    return-void
.end method

.method public final J(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/j;->l:Z

    if-eq v0, p1, :cond_2

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    if-eqz p1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;

    invoke-direct {v1}, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;-><init>()V

    :goto_0
    invoke-virtual {v0, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->o(Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;)V

    .line 4
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/j;->l:Z

    goto :goto_1

    .line 5
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_1
    return-void
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 1

    const-string v0, "menu"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inflater"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/j;->L(Landroid/view/Menu;)V

    .line 2
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    const-string p2, "inflater"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object p1

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    new-instance p3, Lcom/swmansion/rnscreens/j$b;

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p3, p1, p0}, Lcom/swmansion/rnscreens/j$b;-><init>(Landroid/content/Context;Lcom/swmansion/rnscreens/ScreenFragment;)V

    goto :goto_0

    :cond_0
    move-object p3, p2

    .line 2
    :goto_0
    new-instance p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    const/4 v0, -0x1

    invoke-direct {p1, v0, v0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;-><init>(II)V

    .line 3
    iget-boolean v1, p0, Lcom/swmansion/rnscreens/j;->l:Z

    if-eqz v1, :cond_1

    move-object v1, p2

    goto :goto_1

    :cond_1
    new-instance v1, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;

    invoke-direct {v1}, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;-><init>()V

    :goto_1
    invoke-virtual {p1, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->o(Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;)V

    .line 4
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p3, :cond_2

    .line 5
    sget-object p1, Lcom/swmansion/rnscreens/ScreenFragment;->h:Lcom/swmansion/rnscreens/ScreenFragment$a;

    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/swmansion/rnscreens/ScreenFragment$a;->a(Landroid/view/View;)Landroid/view/View;

    invoke-virtual {p3, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 6
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_3

    new-instance p2, Lcom/google/android/material/appbar/AppBarLayout;

    invoke-direct {p2, p1}, Lcom/google/android/material/appbar/AppBarLayout;-><init>(Landroid/content/Context;)V

    :cond_3
    iput-object p2, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz p2, :cond_4

    const/4 p1, 0x0

    .line 7
    invoke-virtual {p2, p1}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 8
    :cond_4
    iget-object p1, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz p1, :cond_5

    new-instance p2, Lcom/google/android/material/appbar/AppBarLayout$d;

    const/4 v1, -0x2

    invoke-direct {p2, v0, v1}, Lcom/google/android/material/appbar/AppBarLayout$d;-><init>(II)V

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_5
    if-eqz p3, :cond_6

    .line 9
    iget-object p1, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    invoke-virtual {p3, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 10
    :cond_6
    iget-boolean p1, p0, Lcom/swmansion/rnscreens/j;->k:Z

    if-eqz p1, :cond_7

    .line 11
    iget-object p1, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz p1, :cond_7

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lcom/google/android/material/appbar/AppBarLayout;->setTargetElevation(F)V

    .line 12
    :cond_7
    iget-object p1, p0, Lcom/swmansion/rnscreens/j;->j:Landroidx/appcompat/widget/Toolbar;

    if-eqz p1, :cond_8

    iget-object p2, p0, Lcom/swmansion/rnscreens/j;->i:Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz p2, :cond_8

    sget-object v0, Lcom/swmansion/rnscreens/ScreenFragment;->h:Lcom/swmansion/rnscreens/ScreenFragment$a;

    invoke-virtual {v0, p1}, Lcom/swmansion/rnscreens/ScreenFragment$a;->a(Landroid/view/View;)Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    :cond_8
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->setHasOptionsMenu(Z)V

    return-object p3
.end method

.method public onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 1

    const-string v0, "menu"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/j;->L(Landroid/view/Menu;)V

    .line 2
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onPrepareOptionsMenu(Landroid/view/Menu;)V

    return-void
.end method

.method public s()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getHeaderConfig()Lcom/swmansion/rnscreens/l;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/l;->f()V

    :cond_0
    return-void
.end method

.method public t()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->t()V

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/j;->E()V

    return-void
.end method
