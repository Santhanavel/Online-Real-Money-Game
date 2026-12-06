.class public final Lcom/swmansion/rnscreens/l;
.super Landroid/view/ViewGroup;
.source "ScreenStackHeaderConfig.kt"


# instance fields
.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lcom/swmansion/rnscreens/b;

.field private c:Ljava/lang/Integer;

.field private d:Ljava/lang/String;

.field private e:I

.field private f:Ljava/lang/String;

.field private g:Ljava/lang/String;

.field private h:F

.field private i:I

.field private j:Ljava/lang/Integer;

.field private k:Z

.field private l:Z

.field private m:Z

.field private n:Z

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:I

.field private s:Z

.field private final t:I

.field private final u:I

.field private final v:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/l;->p:Z

    .line 4
    new-instance v1, Lcom/swmansion/rnscreens/l$a;

    invoke-direct {v1, p0}, Lcom/swmansion/rnscreens/l$a;-><init>(Lcom/swmansion/rnscreens/l;)V

    iput-object v1, p0, Lcom/swmansion/rnscreens/l;->v:Landroid/view/View$OnClickListener;

    const/16 v1, 0x8

    .line 5
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setVisibility(I)V

    .line 6
    new-instance v1, Lcom/swmansion/rnscreens/b;

    invoke-direct {v1, p1, p0}, Lcom/swmansion/rnscreens/b;-><init>(Landroid/content/Context;Lcom/swmansion/rnscreens/l;)V

    iput-object v1, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    .line 7
    invoke-virtual {v1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStart()I

    move-result v1

    iput v1, p0, Lcom/swmansion/rnscreens/l;->t:I

    .line 8
    iget-object v1, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStartWithNavigation()I

    move-result v1

    iput v1, p0, Lcom/swmansion/rnscreens/l;->u:I

    .line 9
    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    sget v2, Lcom/swmansion/rnscreens/R$attr;->colorPrimary:I

    invoke-virtual {p1, v2, v1, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    iget v0, v1, Landroid/util/TypedValue;->data:I

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setBackgroundColor(I)V

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    return-void
.end method

.method public static final synthetic a(Lcom/swmansion/rnscreens/l;)Lcom/swmansion/rnscreens/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->getScreenStack()Lcom/swmansion/rnscreens/h;

    move-result-object p0

    return-object p0
.end method

.method private final e()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/swmansion/rnscreens/l;->n:Z

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->f()V

    :cond_0
    return-void
.end method

.method private final getScreen()Lcom/swmansion/rnscreens/Screen;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/swmansion/rnscreens/Screen;

    if-eqz v1, :cond_0

    .line 3
    check-cast v0, Lcom/swmansion/rnscreens/Screen;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method private final getScreenStack()Lcom/swmansion/rnscreens/h;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->getScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object v0

    .line 3
    instance-of v1, v0, Lcom/swmansion/rnscreens/h;

    if-eqz v1, :cond_0

    .line 4
    check-cast v0, Lcom/swmansion/rnscreens/h;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final getTitleTextView()Landroid/widget/TextView;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    .line 2
    iget-object v2, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 3
    instance-of v3, v2, Landroid/widget/TextView;

    if-eqz v3, :cond_0

    .line 4
    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4}, Landroidx/appcompat/widget/Toolbar;->getTitle()Ljava/lang/CharSequence;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    return-object v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method private final i(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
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


# virtual methods
.method public final b(Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;I)V
    .locals 1

    const-string v0, "child"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->e()V

    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/l;->n:Z

    return-void
.end method

.method public final d(I)Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "mConfigSubviews[index]"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;

    return-object p1
.end method

.method public final f()V
    .locals 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ObsoleteSdkInt"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->getScreenStack()Lcom/swmansion/rnscreens/h;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/h;->getTopScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    invoke-static {v0, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 3
    :goto_1
    iget-boolean v3, p0, Lcom/swmansion/rnscreens/l;->s:Z

    if-eqz v3, :cond_25

    if-eqz v0, :cond_25

    iget-boolean v0, p0, Lcom/swmansion/rnscreens/l;->n:Z

    if-eqz v0, :cond_2

    goto/16 :goto_c

    .line 4
    :cond_2
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    goto :goto_2

    :cond_3
    move-object v0, v3

    :goto_2
    check-cast v0, Landroidx/appcompat/app/AppCompatActivity;

    if-eqz v0, :cond_25

    .line 5
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x11

    if-lt v4, v5, :cond_5

    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->g:Ljava/lang/String;

    if-eqz v4, :cond_5

    const-string v5, "rtl"

    .line 6
    invoke-static {v4, v5}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    .line 7
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4, v1}, Landroid/view/ViewGroup;->setLayoutDirection(I)V

    goto :goto_3

    .line 8
    :cond_4
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->g:Ljava/lang/String;

    const-string v5, "ltr"

    invoke-static {v4, v5}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 9
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4, v2}, Landroid/view/ViewGroup;->setLayoutDirection(I)V

    .line 10
    :cond_5
    :goto_3
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->getScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v4

    if-eqz v4, :cond_9

    .line 11
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v5

    instance-of v5, v5, Lcom/facebook/react/bridge/ReactContext;

    if-eqz v5, :cond_7

    .line 12
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v5

    if-eqz v5, :cond_6

    check-cast v5, Lcom/facebook/react/bridge/ReactContext;

    goto :goto_4

    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 13
    :cond_7
    invoke-virtual {v4}, Lcom/swmansion/rnscreens/Screen;->getFragment()Lcom/swmansion/rnscreens/ScreenFragment;

    move-result-object v5

    if-eqz v5, :cond_8

    invoke-virtual {v5}, Lcom/swmansion/rnscreens/ScreenFragment;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v5

    goto :goto_4

    :cond_8
    move-object v5, v3

    .line 14
    :goto_4
    sget-object v6, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-virtual {v6, v4, v0, v5}, Lcom/swmansion/rnscreens/n;->q(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 15
    :cond_9
    iget-boolean v4, p0, Lcom/swmansion/rnscreens/l;->k:Z

    if-eqz v4, :cond_b

    .line 16
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_a

    .line 17
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/j;->F()V

    :cond_a
    return-void

    .line 18
    :cond_b
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-nez v4, :cond_c

    .line 19
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v4

    if-eqz v4, :cond_c

    iget-object v5, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4, v5}, Lcom/swmansion/rnscreens/j;->H(Landroidx/appcompat/widget/Toolbar;)V

    .line 20
    :cond_c
    iget-boolean v4, p0, Lcom/swmansion/rnscreens/l;->p:Z

    if-eqz v4, :cond_e

    .line 21
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->c:Ljava/lang/Integer;

    .line 22
    iget-object v5, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_5

    :cond_d
    const/4 v4, 0x0

    :goto_5
    invoke-virtual {v5, v2, v4, v2, v2}, Landroid/view/ViewGroup;->setPadding(IIII)V

    goto :goto_6

    .line 23
    :cond_e
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getPaddingTop()I

    move-result v4

    if-lez v4, :cond_f

    .line 24
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4, v2, v2, v2, v2}, Landroid/view/ViewGroup;->setPadding(IIII)V

    .line 25
    :cond_f
    :goto_6
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v0, v4}, Landroidx/appcompat/app/AppCompatActivity;->setSupportActionBar(Landroidx/appcompat/widget/Toolbar;)V

    .line 26
    invoke-virtual {v0}, Landroidx/appcompat/app/AppCompatActivity;->getSupportActionBar()Landroidx/appcompat/app/a;

    move-result-object v0

    if-eqz v0, :cond_24

    .line 27
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    iget v5, p0, Lcom/swmansion/rnscreens/l;->u:I

    invoke-virtual {v4, v5}, Landroidx/appcompat/widget/Toolbar;->setContentInsetStartWithNavigation(I)V

    .line 28
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    iget v5, p0, Lcom/swmansion/rnscreens/l;->t:I

    invoke-virtual {v4, v5, v5}, Landroidx/appcompat/widget/Toolbar;->H(II)V

    .line 29
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v4

    if-eqz v4, :cond_10

    invoke-virtual {v4}, Lcom/swmansion/rnscreens/j;->B()Z

    move-result v4

    if-ne v4, v1, :cond_10

    iget-boolean v4, p0, Lcom/swmansion/rnscreens/l;->l:Z

    if-nez v4, :cond_10

    const/4 v4, 0x1

    goto :goto_7

    :cond_10
    const/4 v4, 0x0

    .line 30
    :goto_7
    invoke-virtual {v0, v4}, Landroidx/appcompat/app/a;->s(Z)V

    .line 31
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    iget-object v5, p0, Lcom/swmansion/rnscreens/l;->v:Landroid/view/View$OnClickListener;

    invoke-virtual {v4, v5}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v4

    if-eqz v4, :cond_11

    iget-boolean v5, p0, Lcom/swmansion/rnscreens/l;->m:Z

    invoke-virtual {v4, v5}, Lcom/swmansion/rnscreens/j;->I(Z)V

    .line 33
    :cond_11
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object v4

    if-eqz v4, :cond_12

    iget-boolean v5, p0, Lcom/swmansion/rnscreens/l;->q:Z

    invoke-virtual {v4, v5}, Lcom/swmansion/rnscreens/j;->J(Z)V

    .line 34
    :cond_12
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->d:Ljava/lang/String;

    invoke-virtual {v0, v4}, Landroidx/appcompat/app/a;->w(Ljava/lang/CharSequence;)V

    .line 35
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->d:Ljava/lang/String;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_13

    .line 36
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4, v2}, Landroidx/appcompat/widget/Toolbar;->setContentInsetStartWithNavigation(I)V

    .line 37
    :cond_13
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->getTitleTextView()Landroid/widget/TextView;

    move-result-object v4

    .line 38
    iget v5, p0, Lcom/swmansion/rnscreens/l;->e:I

    if-eqz v5, :cond_14

    .line 39
    iget-object v6, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v6, v5}, Landroidx/appcompat/widget/Toolbar;->setTitleTextColor(I)V

    :cond_14
    if-eqz v4, :cond_17

    .line 40
    iget-object v5, p0, Lcom/swmansion/rnscreens/l;->f:Ljava/lang/String;

    if-nez v5, :cond_15

    iget v5, p0, Lcom/swmansion/rnscreens/l;->i:I

    if-lez v5, :cond_16

    .line 41
    :cond_15
    iget v5, p0, Lcom/swmansion/rnscreens/l;->i:I

    iget-object v6, p0, Lcom/swmansion/rnscreens/l;->f:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v7

    const-string v8, "context"

    invoke-static {v7, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v7

    .line 42
    invoke-static {v3, v2, v5, v6, v7}, Lcom/facebook/react/views/text/ReactTypefaceUtils;->applyStyles(Landroid/graphics/Typeface;IILjava/lang/String;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object v5

    .line 43
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 44
    :cond_16
    iget v5, p0, Lcom/swmansion/rnscreens/l;->h:F

    int-to-float v6, v2

    cmpl-float v6, v5, v6

    if-lez v6, :cond_17

    .line 45
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 46
    :cond_17
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->j:Ljava/lang/Integer;

    if-eqz v4, :cond_18

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    iget-object v5, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->setBackgroundColor(I)V

    .line 47
    :cond_18
    iget v4, p0, Lcom/swmansion/rnscreens/l;->r:I

    if-eqz v4, :cond_19

    .line 48
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_19

    .line 49
    iget v5, p0, Lcom/swmansion/rnscreens/l;->r:I

    sget-object v6, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v4, v5, v6}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 50
    :cond_19
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    sub-int/2addr v4, v1

    :goto_8
    if-ltz v4, :cond_1b

    .line 51
    iget-object v5, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    instance-of v5, v5, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;

    if-eqz v5, :cond_1a

    .line 52
    iget-object v5, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->removeViewAt(I)V

    :cond_1a
    add-int/lit8 v4, v4, -0x1

    goto :goto_8

    .line 53
    :cond_1b
    iget-object v4, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_9
    if-ge v5, v4, :cond_23

    .line 54
    iget-object v6, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "mConfigSubviews[i]"

    invoke-static {v6, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;

    .line 55
    invoke-virtual {v6}, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;->getType()Lcom/swmansion/rnscreens/ScreenStackHeaderSubview$Type;

    move-result-object v7

    .line 56
    sget-object v8, Lcom/swmansion/rnscreens/ScreenStackHeaderSubview$Type;->BACK:Lcom/swmansion/rnscreens/ScreenStackHeaderSubview$Type;

    if-ne v7, v8, :cond_1e

    .line 57
    invoke-virtual {v6, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    instance-of v7, v6, Landroid/widget/ImageView;

    if-nez v7, :cond_1c

    move-object v6, v3

    :cond_1c
    check-cast v6, Landroid/widget/ImageView;

    if-eqz v6, :cond_1d

    .line 58
    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v6

    invoke-virtual {v0, v6}, Landroidx/appcompat/app/a;->u(Landroid/graphics/drawable/Drawable;)V

    goto :goto_b

    .line 59
    :cond_1d
    new-instance v0, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    const-string v1, "Back button header config view should have Image as first child"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 60
    :cond_1e
    new-instance v8, Landroidx/appcompat/widget/Toolbar$e;

    const/4 v9, -0x2

    const/4 v10, -0x1

    invoke-direct {v8, v9, v10}, Landroidx/appcompat/widget/Toolbar$e;-><init>(II)V

    .line 61
    sget-object v9, Lcom/swmansion/rnscreens/k;->a:[I

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v7, v9, v7

    if-eq v7, v1, :cond_21

    const/4 v9, 0x2

    if-eq v7, v9, :cond_20

    const/4 v9, 0x3

    if-eq v7, v9, :cond_1f

    goto :goto_a

    .line 62
    :cond_1f
    iput v10, v8, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 63
    iput v1, v8, Landroidx/appcompat/app/a$a;->a:I

    .line 64
    iget-object v7, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v7, v3}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    goto :goto_a

    :cond_20
    const v7, 0x800005

    .line 65
    iput v7, v8, Landroidx/appcompat/app/a$a;->a:I

    goto :goto_a

    .line 66
    :cond_21
    iget-boolean v7, p0, Lcom/swmansion/rnscreens/l;->o:Z

    if-nez v7, :cond_22

    .line 67
    iget-object v7, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v7, v3}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    .line 68
    :cond_22
    iget-object v7, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v7, v3}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    const v7, 0x800003

    .line 69
    iput v7, v8, Landroidx/appcompat/app/a$a;->a:I

    .line 70
    :goto_a
    invoke-virtual {v6, v8}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    iget-object v7, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :goto_b
    add-int/lit8 v5, v5, 0x1

    goto :goto_9

    :cond_23
    return-void

    .line 72
    :cond_24
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Required value was null."

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_25
    :goto_c
    return-void
.end method

.method public final g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->e()V

    return-void
.end method

.method public final getConfigSubviewsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public final getScreenFragment()Lcom/swmansion/rnscreens/j;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/swmansion/rnscreens/Screen;

    if-eqz v1, :cond_0

    .line 3
    check-cast v0, Lcom/swmansion/rnscreens/Screen;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getFragment()Lcom/swmansion/rnscreens/ScreenFragment;

    move-result-object v0

    .line 4
    instance-of v1, v0, Lcom/swmansion/rnscreens/j;

    if-eqz v1, :cond_0

    .line 5
    check-cast v0, Lcom/swmansion/rnscreens/j;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getToolbar()Lcom/swmansion/rnscreens/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->b:Lcom/swmansion/rnscreens/b;

    return-object v0
.end method

.method public final h(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/l;->e()V

    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/l;->s:Z

    const-string v0, "onAttached"

    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, v0, v1}, Lcom/swmansion/rnscreens/l;->i(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    .line 4
    iget-object v0, p0, Lcom/swmansion/rnscreens/l;->c:Ljava/lang/Integer;

    if-nez v0, :cond_1

    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    const-string v1, "rootWindowInsets"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/16 v0, 0x19

    int-to-float v0, v0

    .line 7
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "resources"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float v0, v0, v1

    float-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 8
    :goto_0
    iput-object v0, p0, Lcom/swmansion/rnscreens/l;->c:Ljava/lang/Integer;

    .line 9
    :cond_1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/l;->f()V

    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/l;->s:Z

    const-string v0, "onDetached"

    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, v0, v1}, Lcom/swmansion/rnscreens/l;->i(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setBackButtonInCustomView(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/l;->o:Z

    return-void
.end method

.method public final setBackgroundColor(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/l;->j:Ljava/lang/Integer;

    return-void
.end method

.method public final setDirection(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/l;->g:Ljava/lang/String;

    return-void
.end method

.method public final setHidden(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/l;->k:Z

    return-void
.end method

.method public final setHideBackButton(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/l;->l:Z

    return-void
.end method

.method public final setHideShadow(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/l;->m:Z

    return-void
.end method

.method public final setTintColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/rnscreens/l;->r:I

    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/l;->d:Ljava/lang/String;

    return-void
.end method

.method public final setTitleColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/rnscreens/l;->e:I

    return-void
.end method

.method public final setTitleFontFamily(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/l;->f:Ljava/lang/String;

    return-void
.end method

.method public final setTitleFontSize(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/rnscreens/l;->h:F

    return-void
.end method

.method public final setTitleFontWeight(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/facebook/react/views/text/ReactTypefaceUtils;->parseFontWeight(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lcom/swmansion/rnscreens/l;->i:I

    return-void
.end method

.method public final setTopInsetEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/l;->p:Z

    return-void
.end method

.method public final setTranslucent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/l;->q:Z

    return-void
.end method
