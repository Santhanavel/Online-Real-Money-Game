.class public final Lcom/swmansion/rnscreens/Screen;
.super Lcom/swmansion/rnscreens/c;
.source "Screen.kt"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ViewConstructor"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/Screen$StackPresentation;,
        Lcom/swmansion/rnscreens/Screen$StackAnimation;,
        Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;,
        Lcom/swmansion/rnscreens/Screen$ActivityState;,
        Lcom/swmansion/rnscreens/Screen$WindowTraits;
    }
.end annotation


# instance fields
.field private a:Lcom/swmansion/rnscreens/ScreenFragment;

.field private b:Lcom/swmansion/rnscreens/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/swmansion/rnscreens/f<",
            "*>;"
        }
    .end annotation
.end field

.field private c:Lcom/swmansion/rnscreens/Screen$ActivityState;

.field private d:Z

.field private e:Lcom/swmansion/rnscreens/Screen$StackPresentation;

.field private f:Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;

.field private g:Lcom/swmansion/rnscreens/Screen$StackAnimation;

.field private h:Ljava/lang/Integer;

.field private i:Ljava/lang/String;

.field private j:Ljava/lang/Boolean;

.field private k:Ljava/lang/Boolean;

.field private l:Ljava/lang/Integer;

.field private m:Ljava/lang/Integer;

.field private n:Ljava/lang/Boolean;

.field private o:Ljava/lang/Boolean;

.field private p:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/c;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    .line 2
    sget-object p1, Lcom/swmansion/rnscreens/Screen$StackPresentation;->PUSH:Lcom/swmansion/rnscreens/Screen$StackPresentation;

    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->e:Lcom/swmansion/rnscreens/Screen$StackPresentation;

    .line 3
    sget-object p1, Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;->POP:Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;

    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->f:Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;

    .line 4
    sget-object p1, Lcom/swmansion/rnscreens/Screen$StackAnimation;->DEFAULT:Lcom/swmansion/rnscreens/Screen$StackAnimation;

    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->g:Lcom/swmansion/rnscreens/Screen$StackAnimation;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/Screen;->p:Z

    .line 6
    new-instance p1, Landroid/view/WindowManager$LayoutParams;

    const/4 v0, 0x2

    invoke-direct {p1, v0}, Landroid/view/WindowManager$LayoutParams;-><init>(I)V

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private final b(Landroid/view/ViewGroup;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    .line 2
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    .line 3
    instance-of v4, v3, Landroid/webkit/WebView;

    const/4 v5, 0x1

    if-eqz v4, :cond_0

    return v5

    .line 4
    :cond_0
    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_1

    .line 5
    check-cast v3, Landroid/view/ViewGroup;

    invoke-direct {p0, v3}, Lcom/swmansion/rnscreens/Screen;->b(Landroid/view/ViewGroup;)Z

    move-result v3

    if-eqz v3, :cond_1

    return v5

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return v1
.end method

.method private final g(II)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    .line 2
    new-instance v7, Lcom/swmansion/rnscreens/Screen$a;

    move-object v1, v7

    move-object v2, p0

    move-object v3, v0

    move v4, p1

    move v5, p2

    move-object v6, v0

    invoke-direct/range {v1 .. v6}, Lcom/swmansion/rnscreens/Screen$a;-><init>(Lcom/swmansion/rnscreens/Screen;Lcom/facebook/react/bridge/ReactContext;IILcom/facebook/react/bridge/ReactContext;)V

    .line 3
    invoke-virtual {v0, v7}, Lcom/facebook/react/bridge/ReactContext;->runOnNativeModulesQueueThread(Ljava/lang/Runnable;)V

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setImportantForAccessibility(I)V

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/Screen;->getHeaderConfig()Lcom/swmansion/rnscreens/l;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/l;->getToolbar()Lcom/swmansion/rnscreens/b;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setImportantForAccessibility(I)V

    :cond_0
    return-void
.end method

.method public final c()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->n:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final d()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->o:Ljava/lang/Boolean;

    return-object v0
.end method

.method protected dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;)V"
        }
    .end annotation

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method protected dispatchSaveInstanceState(Landroid/util/SparseArray;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;)V"
        }
    .end annotation

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final e()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->j:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final f()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->k:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final getActivityState()Lcom/swmansion/rnscreens/Screen$ActivityState;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->c:Lcom/swmansion/rnscreens/Screen$ActivityState;

    return-object v0
.end method

.method public final getContainer()Lcom/swmansion/rnscreens/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/swmansion/rnscreens/f<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->b:Lcom/swmansion/rnscreens/f;

    return-object v0
.end method

.method public final getFragment()Lcom/swmansion/rnscreens/ScreenFragment;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    return-object v0
.end method

.method public final getHeaderConfig()Lcom/swmansion/rnscreens/l;
    .locals 2

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/swmansion/rnscreens/l;

    if-eqz v1, :cond_0

    .line 3
    check-cast v0, Lcom/swmansion/rnscreens/l;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final getNativeBackButtonDismissalEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/Screen;->p:Z

    return v0
.end method

.method public final getNavigationBarColor()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->m:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getReplaceAnimation()Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->f:Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;

    return-object v0
.end method

.method public final getScreenOrientation()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->h:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getStackAnimation()Lcom/swmansion/rnscreens/Screen$StackAnimation;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->g:Lcom/swmansion/rnscreens/Screen$StackAnimation;

    return-object v0
.end method

.method public final getStackPresentation()Lcom/swmansion/rnscreens/Screen$StackPresentation;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->e:Lcom/swmansion/rnscreens/Screen$StackPresentation;

    return-object v0
.end method

.method public final getStatusBarColor()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->l:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getStatusBarStyle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->i:Ljava/lang/String;

    return-object v0
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    if-eqz p1, :cond_0

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    .line 1
    invoke-direct {p0, p4, p5}, Lcom/swmansion/rnscreens/Screen;->g(II)V

    :cond_0
    return-void
.end method

.method public final setActivityState(Lcom/swmansion/rnscreens/Screen$ActivityState;)V
    .locals 1

    const-string v0, "activityState"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen;->c:Lcom/swmansion/rnscreens/Screen$ActivityState;

    if-ne p1, v0, :cond_0

    return-void

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->c:Lcom/swmansion/rnscreens/Screen$ActivityState;

    .line 3
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->b:Lcom/swmansion/rnscreens/f;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/f;->j()V

    :cond_1
    return-void
.end method

.method public final setContainer(Lcom/swmansion/rnscreens/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/rnscreens/f<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->b:Lcom/swmansion/rnscreens/f;

    return-void
.end method

.method public final setFragment(Lcom/swmansion/rnscreens/ScreenFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    return-void
.end method

.method public final setGestureEnabled(Z)V
    .locals 0

    return-void
.end method

.method public setLayerType(ILandroid/graphics/Paint;)V
    .locals 0

    return-void
.end method

.method public final setNativeBackButtonDismissalEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/Screen;->p:Z

    return-void
.end method

.method public final setNavigationBarColor(Ljava/lang/Integer;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/n;->b()V

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->m:Ljava/lang/Integer;

    .line 3
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz p1, :cond_1

    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Lcom/swmansion/rnscreens/n;->l(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public final setNavigationBarHidden(Ljava/lang/Boolean;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/n;->b()V

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->n:Ljava/lang/Boolean;

    .line 3
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz p1, :cond_1

    .line 4
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    .line 5
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object p1

    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/swmansion/rnscreens/n;->m(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public final setReplaceAnimation(Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->f:Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;

    return-void
.end method

.method public final setScreenOrientation(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->h:Ljava/lang/Integer;

    return-void

    .line 2
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/n;->c()V

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "landscape_right"

    .line 4
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :sswitch_1
    const-string v0, "landscape_left"

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/16 p1, 0x8

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :sswitch_2
    const-string v0, "portrait_up"

    .line 6
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :sswitch_3
    const-string v0, "landscape"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x6

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :sswitch_4
    const-string v0, "portrait"

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x7

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :sswitch_5
    const-string v0, "all"

    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/16 p1, 0xa

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :sswitch_6
    const-string v0, "portrait_down"

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/16 p1, 0x9

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 12
    :goto_1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->h:Ljava/lang/Integer;

    .line 13
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz p1, :cond_2

    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Lcom/swmansion/rnscreens/n;->n(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    :cond_2
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x70f1d53a -> :sswitch_6
        0x179a1 -> :sswitch_5
        0x2b77bb9b -> :sswitch_4
        0x5545f2bb -> :sswitch_3
        0x62724dbf -> :sswitch_2
        0x6728e30b -> :sswitch_1
        0x7e49df98 -> :sswitch_0
    .end sparse-switch
.end method

.method public final setStackAnimation(Lcom/swmansion/rnscreens/Screen$StackAnimation;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->g:Lcom/swmansion/rnscreens/Screen$StackAnimation;

    return-void
.end method

.method public final setStackPresentation(Lcom/swmansion/rnscreens/Screen$StackPresentation;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->e:Lcom/swmansion/rnscreens/Screen$StackPresentation;

    return-void
.end method

.method public final setStatusBarAnimated(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->o:Ljava/lang/Boolean;

    return-void
.end method

.method public final setStatusBarColor(Ljava/lang/Integer;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/n;->d()V

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->l:Ljava/lang/Integer;

    .line 3
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz p1, :cond_1

    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    invoke-virtual {v0, p0, v1, p1}, Lcom/swmansion/rnscreens/n;->j(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    :cond_1
    return-void
.end method

.method public final setStatusBarHidden(Ljava/lang/Boolean;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/n;->d()V

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->j:Ljava/lang/Boolean;

    .line 3
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz p1, :cond_1

    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Lcom/swmansion/rnscreens/n;->k(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public final setStatusBarStyle(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/n;->d()V

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->i:Ljava/lang/String;

    .line 3
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz p1, :cond_1

    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    invoke-virtual {v0, p0, v1, p1}, Lcom/swmansion/rnscreens/n;->o(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    :cond_1
    return-void
.end method

.method public final setStatusBarTranslucent(Ljava/lang/Boolean;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/n;->d()V

    .line 2
    :cond_0
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen;->k:Ljava/lang/Boolean;

    .line 3
    iget-object p1, p0, Lcom/swmansion/rnscreens/Screen;->a:Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz p1, :cond_1

    .line 4
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    .line 5
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object v1

    .line 6
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    .line 7
    invoke-virtual {v0, p0, v1, p1}, Lcom/swmansion/rnscreens/n;->p(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    :cond_1
    return-void
.end method

.method public final setTransitioning(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/Screen;->d:Z

    if-ne v0, p1, :cond_0

    return-void

    .line 2
    :cond_0
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/Screen;->d:Z

    .line 3
    invoke-direct {p0, p0}, Lcom/swmansion/rnscreens/Screen;->b(Landroid/view/ViewGroup;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getLayerType()I

    move-result v2

    if-eq v2, v1, :cond_1

    return-void

    :cond_1
    if-eqz p1, :cond_2

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    const/4 p1, 0x0

    .line 5
    invoke-super {p0, v1, p1}, Landroid/view/ViewGroup;->setLayerType(ILandroid/graphics/Paint;)V

    return-void
.end method
