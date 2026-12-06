.class public Lcom/swmansion/rnscreens/ScreenFragment;
.super Landroidx/fragment/app/Fragment;
.source "ScreenFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;,
        Lcom/swmansion/rnscreens/ScreenFragment$b;,
        Lcom/swmansion/rnscreens/ScreenFragment$a;
    }
.end annotation


# static fields
.field public static final h:Lcom/swmansion/rnscreens/ScreenFragment$a;


# instance fields
.field public a:Lcom/swmansion/rnscreens/Screen;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/swmansion/rnscreens/f<",
            "*>;>;"
        }
    .end annotation
.end field

.field private c:Z

.field private d:F

.field private e:Z

.field private f:Z

.field private g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/rnscreens/ScreenFragment$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/rnscreens/ScreenFragment$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/rnscreens/ScreenFragment;->h:Lcom/swmansion/rnscreens/ScreenFragment$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->b:Ljava/util/List;

    const/high16 v0, -0x40800000    # -1.0f

    .line 3
    iput v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->d:F

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->e:Z

    .line 5
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->f:Z

    .line 6
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity."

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

    .line 7
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->b:Ljava/util/List;

    const/high16 v0, -0x40800000    # -1.0f

    .line 9
    iput v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->d:F

    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->e:Z

    .line 11
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->f:Z

    .line 12
    iput-object p1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    return-void
.end method

.method private final A()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->c:Z

    return-void

    .line 3
    :cond_0
    sget-object v1, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    iget-object v2, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v3

    invoke-virtual {v1, v2, v0, v3}, Lcom/swmansion/rnscreens/n;->q(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    return-void

    :cond_1
    const-string v0, "screen"

    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public static final synthetic e(Lcom/swmansion/rnscreens/ScreenFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->k()V

    return-void
.end method

.method public static final synthetic f(Lcom/swmansion/rnscreens/ScreenFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->m()V

    return-void
.end method

.method private final g(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;)Z
    .locals 3

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/g;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, v1, :cond_3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_2

    const/4 v2, 0x3

    if-eq p1, v2, :cond_1

    const/4 v2, 0x4

    if-ne p1, v2, :cond_0

    .line 2
    iget-boolean p1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->f:Z

    if-nez p1, :cond_4

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 3
    :cond_1
    iget-boolean p1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->e:Z

    if-nez p1, :cond_4

    :goto_0
    const/4 v0, 0x1

    goto :goto_1

    .line 4
    :cond_2
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->f:Z

    goto :goto_1

    .line 5
    :cond_3
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->e:Z

    :cond_4
    :goto_1
    return v0
.end method

.method private final h(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;Lcom/swmansion/rnscreens/ScreenFragment;)V
    .locals 3

    .line 1
    instance-of v0, p2, Lcom/swmansion/rnscreens/j;

    if-eqz v0, :cond_7

    invoke-direct {p2, p1}, Lcom/swmansion/rnscreens/ScreenFragment;->g(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 2
    iget-object v0, p2, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_6

    .line 3
    invoke-direct {p2, p1}, Lcom/swmansion/rnscreens/ScreenFragment;->w(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;)V

    .line 4
    sget-object v1, Lcom/swmansion/rnscreens/g;->c:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-eq v1, v2, :cond_2

    const/4 v2, 0x3

    if-eq v1, v2, :cond_1

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    .line 5
    new-instance v1, Lcom/swmansion/rnscreens/r/c;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getId()I

    move-result v2

    invoke-direct {v1, v2}, Lcom/swmansion/rnscreens/r/c;-><init>(I)V

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 6
    :cond_1
    new-instance v1, Lcom/swmansion/rnscreens/r/g;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getId()I

    move-result v2

    invoke-direct {v1, v2}, Lcom/swmansion/rnscreens/r/g;-><init>(I)V

    goto :goto_0

    .line 7
    :cond_2
    new-instance v1, Lcom/swmansion/rnscreens/r/b;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getId()I

    move-result v2

    invoke-direct {v1, v2}, Lcom/swmansion/rnscreens/r/b;-><init>(I)V

    goto :goto_0

    .line 8
    :cond_3
    new-instance v1, Lcom/swmansion/rnscreens/r/f;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getId()I

    move-result v2

    invoke-direct {v1, v2}, Lcom/swmansion/rnscreens/r/f;-><init>(I)V

    .line 9
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_5

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    .line 10
    const-class v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/facebook/react/uimanager/UIManagerModule;->getEventDispatcher()Lcom/facebook/react/uimanager/events/d;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 11
    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/events/d;->c(Lcom/facebook/react/uimanager/events/c;)V

    .line 12
    :cond_4
    invoke-direct {p2, p1}, Lcom/swmansion/rnscreens/ScreenFragment;->i(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;)V

    goto :goto_1

    .line 13
    :cond_5
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    const-string p1, "screen"

    .line 14
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_7
    :goto_1
    return-void
.end method

.method private final i(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/swmansion/rnscreens/f;

    .line 2
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/f;->getScreenCount()I

    move-result v2

    if-lez v2, :cond_0

    .line 3
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/f;->getTopScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/f;->getTopScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/swmansion/rnscreens/Screen;->getFragment()Lcom/swmansion/rnscreens/ScreenFragment;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-direct {p0, p1, v1}, Lcom/swmansion/rnscreens/ScreenFragment;->h(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;Lcom/swmansion/rnscreens/ScreenFragment;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method private final k()V
    .locals 2

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;->Appear:Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;

    invoke-direct {p0, v0, p0}, Lcom/swmansion/rnscreens/ScreenFragment;->h(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;Lcom/swmansion/rnscreens/ScreenFragment;)V

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p0, v0, v1}, Lcom/swmansion/rnscreens/ScreenFragment;->o(FZ)V

    return-void
.end method

.method private final l()V
    .locals 2

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;->Disappear:Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;

    invoke-direct {p0, v0, p0}, Lcom/swmansion/rnscreens/ScreenFragment;->h(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;Lcom/swmansion/rnscreens/ScreenFragment;)V

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v1, 0x1

    .line 2
    invoke-virtual {p0, v0, v1}, Lcom/swmansion/rnscreens/ScreenFragment;->o(FZ)V

    return-void
.end method

.method private final m()V
    .locals 2

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;->WillAppear:Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;

    invoke-direct {p0, v0, p0}, Lcom/swmansion/rnscreens/ScreenFragment;->h(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;Lcom/swmansion/rnscreens/ScreenFragment;)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p0, v0, v1}, Lcom/swmansion/rnscreens/ScreenFragment;->o(FZ)V

    return-void
.end method

.method private final n()V
    .locals 2

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;->WillDisappear:Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;

    invoke-direct {p0, v0, p0}, Lcom/swmansion/rnscreens/ScreenFragment;->h(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;Lcom/swmansion/rnscreens/ScreenFragment;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-virtual {p0, v0, v1}, Lcom/swmansion/rnscreens/ScreenFragment;->o(FZ)V

    return-void
.end method

.method private final p(Z)V
    .locals 2

    xor-int/lit8 v0, p1, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->g:Z

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    instance-of v1, v0, Lcom/swmansion/rnscreens/ScreenFragment;

    if-eqz v1, :cond_3

    check-cast v0, Lcom/swmansion/rnscreens/ScreenFragment;

    iget-boolean v0, v0, Lcom/swmansion/rnscreens/ScreenFragment;->g:Z

    if-nez v0, :cond_3

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isResumed()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    new-instance v0, Lcom/swmansion/rnscreens/ScreenFragment$c;

    invoke-direct {v0, p0, p1}, Lcom/swmansion/rnscreens/ScreenFragment$c;-><init>(Lcom/swmansion/rnscreens/ScreenFragment;Z)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    .line 6
    invoke-direct {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->l()V

    goto :goto_0

    :cond_2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->n()V

    :cond_3
    :goto_0
    return-void
.end method

.method private final w(Lcom/swmansion/rnscreens/ScreenFragment$ScreenLifecycleEvent;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/g;->b:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, v1, :cond_3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_2

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    const/4 v0, 0x4

    if-eq p1, v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iput-boolean v1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->f:Z

    goto :goto_0

    .line 3
    :cond_1
    iput-boolean v1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->e:Z

    goto :goto_0

    .line 4
    :cond_2
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->f:Z

    goto :goto_0

    .line 5
    :cond_3
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->e:Z

    :goto_0
    return-void
.end method


# virtual methods
.method public final j()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    const/4 v1, 0x0

    const-string v2, "screen"

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    .line 2
    const-class v3, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v3}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/facebook/react/uimanager/UIManagerModule;->getEventDispatcher()Lcom/facebook/react/uimanager/events/d;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    new-instance v3, Lcom/swmansion/rnscreens/r/a;

    iget-object v4, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    invoke-direct {v3, v1}, Lcom/swmansion/rnscreens/r/a;-><init>(I)V

    invoke-interface {v0, v3}, Lcom/facebook/react/uimanager/events/d;->c(Lcom/facebook/react/uimanager/events/c;)V

    goto :goto_0

    :cond_0
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    return-void

    .line 4
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1
.end method

.method public final o(FZ)V
    .locals 7

    .line 1
    instance-of v0, p0, Lcom/swmansion/rnscreens/j;

    if-eqz v0, :cond_7

    .line 2
    iget v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->d:F

    cmpg-float v0, v0, p1

    if-eqz v0, :cond_7

    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    const/4 v1, 0x0

    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    iput p1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->d:F

    cmpg-float v1, p1, v1

    if-nez v1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    cmpg-float p1, p1, v0

    if-nez p1, :cond_1

    const/4 p1, 0x2

    goto :goto_0

    :cond_1
    const/4 p1, 0x3

    :goto_0
    int-to-short v5, p1

    .line 4
    iget-object p1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    const/4 v0, 0x0

    const-string v1, "screen"

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object p1

    .line 5
    instance-of v2, p1, Lcom/swmansion/rnscreens/h;

    if-eqz v2, :cond_2

    check-cast p1, Lcom/swmansion/rnscreens/h;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/h;->getGoingForward()Z

    move-result p1

    move v4, p1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    const/4 v4, 0x0

    .line 6
    :goto_1
    iget-object p1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_4

    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    .line 7
    const-class v2, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {p1, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/facebook/react/uimanager/UIManagerModule;->getEventDispatcher()Lcom/facebook/react/uimanager/events/d;

    move-result-object p1

    if-eqz p1, :cond_7

    .line 8
    new-instance v6, Lcom/swmansion/rnscreens/r/e;

    .line 9
    iget-object v2, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    iget v2, p0, Lcom/swmansion/rnscreens/ScreenFragment;->d:F

    move-object v0, v6

    move v3, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/swmansion/rnscreens/r/e;-><init>(IFZZS)V

    .line 11
    invoke-interface {p1, v6}, Lcom/facebook/react/uimanager/events/d;->c(Lcom/facebook/react/uimanager/events/c;)V

    goto :goto_2

    .line 12
    :cond_3
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v0

    .line 13
    :cond_4
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v0

    .line 14
    :cond_6
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v0

    :cond_7
    :goto_2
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

    new-instance p3, Lcom/swmansion/rnscreens/ScreenFragment$b;

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p3, p1}, Lcom/swmansion/rnscreens/ScreenFragment$b;-><init>(Landroid/content/Context;)V

    goto :goto_0

    :cond_0
    move-object p3, p2

    .line 2
    :goto_0
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v0, -0x1

    invoke-direct {p1, v0, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 3
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    const-string v1, "screen"

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p3, :cond_2

    .line 4
    sget-object p1, Lcom/swmansion/rnscreens/ScreenFragment;->h:Lcom/swmansion/rnscreens/ScreenFragment$a;

    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0}, Lcom/swmansion/rnscreens/ScreenFragment$a;->a(Landroid/view/View;)Landroid/view/View;

    invoke-virtual {p3, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    goto :goto_1

    :cond_1
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw p2

    :cond_2
    :goto_1
    return-object p3

    .line 5
    :cond_3
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw p2
.end method

.method public onDestroy()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    const/4 v1, 0x0

    const-string v2, "screen"

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p0}, Lcom/swmansion/rnscreens/f;->i(Lcom/swmansion/rnscreens/ScreenFragment;)Z

    move-result v0

    if-nez v0, :cond_4

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v0, :cond_4

    .line 5
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    .line 6
    const-class v3, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v3}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/facebook/react/uimanager/UIManagerModule;->getEventDispatcher()Lcom/facebook/react/uimanager/events/d;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 7
    new-instance v3, Lcom/swmansion/rnscreens/r/d;

    iget-object v4, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    invoke-direct {v3, v1}, Lcom/swmansion/rnscreens/r/d;-><init>(I)V

    invoke-interface {v0, v3}, Lcom/facebook/react/uimanager/events/d;->c(Lcom/facebook/react/uimanager/events/c;)V

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1

    .line 8
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1

    .line 9
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void

    .line 10
    :cond_5
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1

    .line 11
    :cond_6
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->c:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->c:Z

    .line 4
    sget-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    iget-object v1, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->x()Landroid/app/Activity;

    move-result-object v2

    invoke-virtual {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, Lcom/swmansion/rnscreens/n;->q(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    goto :goto_0

    :cond_0
    const-string v0, "screen"

    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_1
    :goto_0
    return-void
.end method

.method public final q()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/swmansion/rnscreens/f<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->b:Ljava/util/List;

    return-object v0
.end method

.method public final r()Lcom/swmansion/rnscreens/Screen;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "screen"

    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public s()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/ScreenFragment;->A()V

    return-void
.end method

.method public t()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0}, Lcom/swmansion/rnscreens/ScreenFragment;->p(Z)V

    return-void
.end method

.method public final u()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/swmansion/rnscreens/ScreenFragment;->p(Z)V

    return-void
.end method

.method public final v(Lcom/swmansion/rnscreens/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/rnscreens/f<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "screenContainer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->b:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final x()Landroid/app/Activity;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    const-string v1, "screen"

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 3
    instance-of v3, v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v3, :cond_1

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v3

    if-eqz v3, :cond_1

    .line 4
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    return-object v0

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_3

    .line 6
    instance-of v1, v0, Lcom/swmansion/rnscreens/Screen;

    if-eqz v1, :cond_2

    .line 7
    move-object v1, v0

    check-cast v1, Lcom/swmansion/rnscreens/Screen;

    invoke-virtual {v1}, Lcom/swmansion/rnscreens/Screen;->getFragment()Lcom/swmansion/rnscreens/ScreenFragment;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 8
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    if-eqz v1, :cond_2

    return-object v1

    .line 9
    :cond_2
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_3
    return-object v2

    .line 10
    :cond_4
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2

    .line 11
    :cond_5
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2
.end method

.method public final y()Lcom/facebook/react/bridge/ReactContext;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, Lcom/facebook/react/bridge/ReactContext;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    const-string v2, "screen"

    const/4 v3, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v0, :cond_4

    .line 4
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0

    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v3

    .line 5
    :cond_4
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->a:Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_7

    .line 6
    instance-of v2, v0, Lcom/swmansion/rnscreens/Screen;

    if-eqz v2, :cond_6

    .line 7
    move-object v2, v0

    check-cast v2, Lcom/swmansion/rnscreens/Screen;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v4

    instance-of v4, v4, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v4, :cond_6

    .line 8
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_5

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0

    :cond_5
    new-instance v0, Ljava/lang/NullPointerException;

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 9
    :cond_6
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_7
    return-object v3

    .line 10
    :cond_8
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v3

    .line 11
    :cond_9
    invoke-static {v2}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v3
.end method

.method public final z(Lcom/swmansion/rnscreens/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/rnscreens/f<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "screenContainer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/ScreenFragment;->b:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-void
.end method
