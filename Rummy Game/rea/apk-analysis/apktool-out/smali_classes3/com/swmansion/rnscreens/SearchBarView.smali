.class public final Lcom/swmansion/rnscreens/SearchBarView;
.super Lcom/facebook/react/views/view/ReactViewGroup;
.source "SearchBarView.kt"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ViewConstructor"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;,
        Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;
    }
.end annotation


# instance fields
.field private a:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

.field private b:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

.field private c:Ljava/lang/Integer;

.field private d:Ljava/lang/Integer;

.field private e:Ljava/lang/Integer;

.field private f:Ljava/lang/Integer;

.field private g:Ljava/lang/String;

.field private h:Z

.field private i:Z

.field private j:Z

.field private k:Lcom/swmansion/rnscreens/q;

.field private l:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/views/view/ReactViewGroup;-><init>(Landroid/content/Context;)V

    .line 2
    sget-object p1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->TEXT:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->a:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    .line 3
    sget-object p1, Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;->NONE:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->b:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    const-string p1, ""

    .line 4
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->g:Ljava/lang/String;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->h:Z

    .line 6
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->j:Z

    return-void
.end method

.method public static final synthetic a(Lcom/swmansion/rnscreens/SearchBarView;)Lcom/swmansion/rnscreens/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/swmansion/rnscreens/SearchBarView;->k:Lcom/swmansion/rnscreens/q;

    return-object p0
.end method

.method public static final synthetic b(Lcom/swmansion/rnscreens/SearchBarView;)Lcom/swmansion/rnscreens/j;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/SearchBarView;->getScreenStackFragment()Lcom/swmansion/rnscreens/j;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic c(Lcom/swmansion/rnscreens/SearchBarView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/SearchBarView;->j()V

    return-void
.end method

.method public static final synthetic d(Lcom/swmansion/rnscreens/SearchBarView;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/SearchBarView;->k(Z)V

    return-void
.end method

.method public static final synthetic e(Lcom/swmansion/rnscreens/SearchBarView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/SearchBarView;->l()V

    return-void
.end method

.method public static final synthetic f(Lcom/swmansion/rnscreens/SearchBarView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/SearchBarView;->m(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic g(Lcom/swmansion/rnscreens/SearchBarView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/SearchBarView;->n(Ljava/lang/String;)V

    return-void
.end method

.method private final getScreenStackFragment()Lcom/swmansion/rnscreens/j;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 3
    check-cast v0, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;->getConfig()Lcom/swmansion/rnscreens/l;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v2

    :cond_0
    return-object v2
.end method

.method public static final synthetic h(Lcom/swmansion/rnscreens/SearchBarView;Lcom/swmansion/rnscreens/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->k:Lcom/swmansion/rnscreens/q;

    return-void
.end method

.method public static final synthetic i(Lcom/swmansion/rnscreens/SearchBarView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/SearchBarView;->q()V

    return-void
.end method

.method private final j()V
    .locals 2

    const-string v0, "onClose"

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Lcom/swmansion/rnscreens/SearchBarView;->p(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method private final k(Z)V
    .locals 1

    if-eqz p1, :cond_0

    const-string p1, "onFocus"

    goto :goto_0

    :cond_0
    const-string p1, "onBlur"

    :goto_0
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/SearchBarView;->p(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method private final l()V
    .locals 2

    const-string v0, "onOpen"

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Lcom/swmansion/rnscreens/SearchBarView;->p(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method private final m(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "text"

    .line 2
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "onChangeText"

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/SearchBarView;->p(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method private final n(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "text"

    .line 2
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "onSearchButtonPress"

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/SearchBarView;->p(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method private final p(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_1

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    const-class v1, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    invoke-interface {v0, v1, p1, p2}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_0
    return-void

    .line 3
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final q()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/SearchBarView;->getScreenStackFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/j;->D()Lcom/swmansion/rnscreens/a;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_7

    .line 2
    iget-boolean v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->l:Z

    if-nez v1, :cond_1

    .line 3
    invoke-direct {p0, v0}, Lcom/swmansion/rnscreens/SearchBarView;->setSearchViewListeners(Landroidx/appcompat/widget/SearchView;)V

    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->l:Z

    .line 5
    :cond_1
    iget-object v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->a:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    iget-object v2, p0, Lcom/swmansion/rnscreens/SearchBarView;->b:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    invoke-virtual {v1, v2}, Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;->toAndroidInputType(Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/SearchView;->setInputType(I)V

    .line 6
    iget-object v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->k:Lcom/swmansion/rnscreens/q;

    if-eqz v1, :cond_2

    iget-object v2, p0, Lcom/swmansion/rnscreens/SearchBarView;->c:Ljava/lang/Integer;

    invoke-virtual {v1, v2}, Lcom/swmansion/rnscreens/q;->h(Ljava/lang/Integer;)V

    .line 7
    :cond_2
    iget-object v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->k:Lcom/swmansion/rnscreens/q;

    if-eqz v1, :cond_3

    iget-object v2, p0, Lcom/swmansion/rnscreens/SearchBarView;->d:Ljava/lang/Integer;

    invoke-virtual {v1, v2}, Lcom/swmansion/rnscreens/q;->i(Ljava/lang/Integer;)V

    .line 8
    :cond_3
    iget-object v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->k:Lcom/swmansion/rnscreens/q;

    if-eqz v1, :cond_4

    iget-object v2, p0, Lcom/swmansion/rnscreens/SearchBarView;->e:Ljava/lang/Integer;

    invoke-virtual {v1, v2}, Lcom/swmansion/rnscreens/q;->e(Ljava/lang/Integer;)V

    .line 9
    :cond_4
    iget-object v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->k:Lcom/swmansion/rnscreens/q;

    if-eqz v1, :cond_5

    iget-object v2, p0, Lcom/swmansion/rnscreens/SearchBarView;->f:Ljava/lang/Integer;

    invoke-virtual {v1, v2}, Lcom/swmansion/rnscreens/q;->f(Ljava/lang/Integer;)V

    .line 10
    :cond_5
    iget-object v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->k:Lcom/swmansion/rnscreens/q;

    if-eqz v1, :cond_6

    iget-object v2, p0, Lcom/swmansion/rnscreens/SearchBarView;->g:Ljava/lang/String;

    iget-boolean v3, p0, Lcom/swmansion/rnscreens/SearchBarView;->j:Z

    invoke-virtual {v1, v2, v3}, Lcom/swmansion/rnscreens/q;->g(Ljava/lang/String;Z)V

    .line 11
    :cond_6
    iget-boolean v1, p0, Lcom/swmansion/rnscreens/SearchBarView;->h:Z

    invoke-virtual {v0, v1}, Lcom/swmansion/rnscreens/a;->setOverrideBackAction(Z)V

    :cond_7
    return-void
.end method

.method private final setSearchViewListeners(Landroidx/appcompat/widget/SearchView;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/swmansion/rnscreens/SearchBarView$b;

    invoke-direct {v0, p0}, Lcom/swmansion/rnscreens/SearchBarView$b;-><init>(Lcom/swmansion/rnscreens/SearchBarView;)V

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextListener(Landroidx/appcompat/widget/SearchView$l;)V

    .line 2
    new-instance v0, Lcom/swmansion/rnscreens/SearchBarView$c;

    invoke-direct {v0, p0}, Lcom/swmansion/rnscreens/SearchBarView$c;-><init>(Lcom/swmansion/rnscreens/SearchBarView;)V

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 3
    new-instance v0, Lcom/swmansion/rnscreens/SearchBarView$d;

    invoke-direct {v0, p0}, Lcom/swmansion/rnscreens/SearchBarView$d;-><init>(Lcom/swmansion/rnscreens/SearchBarView;)V

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SearchView;->setOnCloseListener(Landroidx/appcompat/widget/SearchView$k;)V

    .line 4
    new-instance v0, Lcom/swmansion/rnscreens/SearchBarView$e;

    invoke-direct {v0, p0}, Lcom/swmansion/rnscreens/SearchBarView$e;-><init>(Lcom/swmansion/rnscreens/SearchBarView;)V

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SearchView;->setOnSearchClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method public final getAutoCapitalize()Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->b:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    return-object v0
.end method

.method public final getAutoFocus()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->i:Z

    return v0
.end method

.method public final getHeaderIconColor()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->e:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getHintTextColor()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->f:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getInputType()Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->a:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    return-object v0
.end method

.method public final getPlaceholder()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->g:Ljava/lang/String;

    return-object v0
.end method

.method public final getShouldOverrideBackButton()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->h:Z

    return v0
.end method

.method public final getShouldShowHintSearchIcon()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->j:Z

    return v0
.end method

.method public final getTextColor()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->c:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTintColor()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView;->d:Ljava/lang/Integer;

    return-object v0
.end method

.method public final o()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/SearchBarView;->q()V

    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/facebook/react/views/view/ReactViewGroup;->onAttachedToWindow()V

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/SearchBarView;->getScreenStackFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/swmansion/rnscreens/SearchBarView$a;

    invoke-direct {v1, p0}, Lcom/swmansion/rnscreens/SearchBarView$a;-><init>(Lcom/swmansion/rnscreens/SearchBarView;)V

    invoke-virtual {v0, v1}, Lcom/swmansion/rnscreens/j;->G(Lkotlin/u/c/l;)V

    :cond_0
    return-void
.end method

.method public final setAutoCapitalize(Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->b:Lcom/swmansion/rnscreens/SearchBarView$SearchBarAutoCapitalize;

    return-void
.end method

.method public final setAutoFocus(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->i:Z

    return-void
.end method

.method public final setHeaderIconColor(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->e:Ljava/lang/Integer;

    return-void
.end method

.method public final setHintTextColor(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->f:Ljava/lang/Integer;

    return-void
.end method

.method public final setInputType(Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->a:Lcom/swmansion/rnscreens/SearchBarView$SearchBarInputTypes;

    return-void
.end method

.method public final setPlaceholder(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->g:Ljava/lang/String;

    return-void
.end method

.method public final setShouldOverrideBackButton(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->h:Z

    return-void
.end method

.method public final setShouldShowHintSearchIcon(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->j:Z

    return-void
.end method

.method public final setTextColor(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->c:Ljava/lang/Integer;

    return-void
.end method

.method public final setTintColor(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView;->d:Ljava/lang/Integer;

    return-void
.end method
