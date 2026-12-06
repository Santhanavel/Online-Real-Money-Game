.class public final Lcom/swmansion/rnscreens/n;
.super Ljava/lang/Object;
.source "ScreenWindowTraits.kt"


# static fields
.field private static a:Z

.field private static b:Z

.field private static c:Z

.field private static d:Ljava/lang/Integer;

.field public static final e:Lcom/swmansion/rnscreens/n;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/swmansion/rnscreens/n;

    invoke-direct {v0}, Lcom/swmansion/rnscreens/n;-><init>()V

    sput-object v0, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lcom/swmansion/rnscreens/n;I)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/n;->i(I)Z

    move-result p0

    return p0
.end method

.method private final e(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/m;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    const/4 v1, 0x0

    packed-switch p2, :pswitch_data_0

    .line 2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->c()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 3
    :pswitch_1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getNavigationBarColor()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 4
    :pswitch_2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->d()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 5
    :pswitch_3
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->e()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 6
    :pswitch_4
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->f()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 7
    :pswitch_5
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getStatusBarStyle()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 8
    :pswitch_6
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getStatusBarColor()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 9
    :pswitch_7
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getScreenOrientation()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final f(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;
    .locals 2

    if-eqz p1, :cond_2

    .line 1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getFragment()Lcom/swmansion/rnscreens/ScreenFragment;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->q()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/swmansion/rnscreens/f;

    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/f;->getTopScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    .line 4
    sget-object v1, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-direct {v1, v0, p2}, Lcom/swmansion/rnscreens/n;->f(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object v1

    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    invoke-direct {v1, v0, p2}, Lcom/swmansion/rnscreens/n;->e(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method private final g(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getContainer()Lcom/swmansion/rnscreens/f;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_1

    .line 2
    instance-of v0, p1, Lcom/swmansion/rnscreens/Screen;

    if-eqz v0, :cond_0

    .line 3
    move-object v0, p1

    check-cast v0, Lcom/swmansion/rnscreens/Screen;

    invoke-direct {p0, v0, p2}, Lcom/swmansion/rnscreens/n;->e(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    .line 4
    :cond_0
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private final h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/n;->f(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/n;->e(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/n;->g(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method private final i(I)Z
    .locals 9

    const/4 v0, 0x1

    int-to-double v1, v0

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    move-result v3

    int-to-double v3, v3

    const-wide v5, 0x3fd322d0e5604189L    # 0.299

    mul-double v3, v3, v5

    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    move-result v5

    int-to-double v5, v5

    const-wide v7, 0x3fe2c8b439581062L    # 0.587

    mul-double v5, v5, v7

    add-double/2addr v3, v5

    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    move-result p1

    int-to-double v5, p1

    const-wide v7, 0x3fbd2f1a9fbe76c9L    # 0.114

    mul-double v5, v5, v7

    add-double/2addr v3, v5

    const/16 p1, 0xff

    int-to-double v5, p1

    div-double/2addr v3, v5

    sub-double/2addr v1, v3

    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    cmpg-double p1, v1, v3

    if-gez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method


# virtual methods
.method public final b()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    sput-boolean v0, Lcom/swmansion/rnscreens/n;->c:Z

    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    sput-boolean v0, Lcom/swmansion/rnscreens/n;->a:Z

    return-void
.end method

.method public final d()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    sput-boolean v0, Lcom/swmansion/rnscreens/n;->b:Z

    return-void
.end method

.method public final j(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ObsoleteSdkInt"
        }
    .end annotation

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_4

    if-eqz p3, :cond_4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-ge v0, v1, :cond_0

    goto :goto_2

    .line 2
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/n;->d:Ljava/lang/Integer;

    if-nez v0, :cond_1

    .line 3
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const-string v1, "activity.window"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/view/Window;->getStatusBarColor()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sput-object v0, Lcom/swmansion/rnscreens/n;->d:Ljava/lang/Integer;

    .line 4
    :cond_1
    sget-object v0, Lcom/swmansion/rnscreens/Screen$WindowTraits;->COLOR:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    .line 5
    sget-object v1, Lcom/swmansion/rnscreens/Screen$WindowTraits;->ANIMATED:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, v1}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    if-eqz v0, :cond_2

    .line 6
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getStatusBarColor()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    sget-object v0, Lcom/swmansion/rnscreens/n;->d:Ljava/lang/Integer;

    :goto_0
    move-object v3, v0

    if-eqz p1, :cond_3

    .line 7
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->d()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    move v4, p1

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    const/4 v4, 0x0

    .line 8
    :goto_1
    new-instance p1, Lcom/swmansion/rnscreens/n$a;

    move-object v1, p1

    move-object v2, p2

    move-object v5, p3

    move-object v6, p3

    invoke-direct/range {v1 .. v6}, Lcom/swmansion/rnscreens/n$a;-><init>(Landroid/app/Activity;Ljava/lang/Integer;ZLcom/facebook/react/bridge/ReactContext;Lcom/facebook/react/bridge/ReactContext;)V

    .line 9
    invoke-static {p1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_4
    :goto_2
    return-void
.end method

.method public final k(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    return-void

    .line 1
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/Screen$WindowTraits;->HIDDEN:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->e()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 3
    :goto_0
    new-instance v0, Lcom/swmansion/rnscreens/n$b;

    invoke-direct {v0, p1, p2}, Lcom/swmansion/rnscreens/n$b;-><init>(ZLandroid/app/Activity;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final l(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V
    .locals 2

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p2

    .line 2
    sget-object v0, Lcom/swmansion/rnscreens/Screen$WindowTraits;->NAVIGATION_BAR_COLOR:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    const-string v0, "window"

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getNavigationBarColor()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_1
    invoke-static {p2, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/view/Window;->getNavigationBarColor()I

    move-result p1

    .line 4
    :goto_0
    new-instance v1, Lcom/swmansion/rnscreens/n$c;

    invoke-direct {v1, p2, p1}, Lcom/swmansion/rnscreens/n$c;-><init>(Landroid/view/Window;I)V

    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 5
    invoke-static {p2, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    return-void
.end method

.method public final m(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p2

    .line 2
    sget-object v0, Lcom/swmansion/rnscreens/Screen$WindowTraits;->NAVIGATION_BAR_HIDDEN:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->c()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 4
    :goto_0
    invoke-static {p2, p1}, Landroidx/core/view/f0;->a(Landroid/view/Window;Z)V

    const-string v0, "window"

    if-eqz p1, :cond_2

    .line 5
    new-instance p1, Landroidx/core/view/h0;

    invoke-static {p2, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Landroidx/core/view/h0;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 6
    invoke-static {}, Landroidx/core/view/g0$m;->b()I

    move-result p2

    invoke-virtual {p1, p2}, Landroidx/core/view/h0;->a(I)V

    const/4 p2, 0x2

    .line 7
    invoke-virtual {p1, p2}, Landroidx/core/view/h0;->c(I)V

    goto :goto_1

    .line 8
    :cond_2
    new-instance p1, Landroidx/core/view/h0;

    .line 9
    invoke-static {p2, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    .line 10
    invoke-direct {p1, p2, v0}, Landroidx/core/view/h0;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 11
    invoke-static {}, Landroidx/core/view/g0$m;->b()I

    move-result p2

    invoke-virtual {p1, p2}, Landroidx/core/view/h0;->d(I)V

    :goto_1
    return-void
.end method

.method public final n(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    return-void

    .line 1
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/Screen$WindowTraits;->ORIENTATION:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getScreenOrientation()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, -0x1

    .line 3
    :goto_0
    invoke-virtual {p2, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    return-void
.end method

.method public final o(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_2

    if-eqz p3, :cond_2

    .line 1
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x17

    if-ge p3, v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    sget-object p3, Lcom/swmansion/rnscreens/Screen$WindowTraits;->STYLE:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, p3}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->getStatusBarStyle()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const-string p1, "light"

    .line 4
    :goto_0
    new-instance p3, Lcom/swmansion/rnscreens/n$d;

    invoke-direct {p3, p2, p1}, Lcom/swmansion/rnscreens/n$d;-><init>(Landroid/app/Activity;Ljava/lang/String;)V

    invoke-static {p3}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public final p(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_2

    if-nez p3, :cond_0

    goto :goto_1

    .line 1
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/Screen$WindowTraits;->TRANSLUCENT:Lcom/swmansion/rnscreens/Screen$WindowTraits;

    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/n;->h(Lcom/swmansion/rnscreens/Screen;Lcom/swmansion/rnscreens/Screen$WindowTraits;)Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/Screen;->f()Ljava/lang/Boolean;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 3
    :goto_0
    new-instance v0, Lcom/swmansion/rnscreens/n$e;

    invoke-direct {v0, p2, p1, p3, p3}, Lcom/swmansion/rnscreens/n$e;-><init>(Landroid/app/Activity;ZLcom/facebook/react/bridge/ReactContext;Lcom/facebook/react/bridge/ReactContext;)V

    .line 4
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public final q(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-boolean v0, Lcom/swmansion/rnscreens/n;->a:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/n;->n(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    .line 3
    :cond_0
    sget-boolean v0, Lcom/swmansion/rnscreens/n;->b:Z

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/n;->j(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/n;->o(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/n;->p(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/n;->k(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    .line 8
    :cond_1
    sget-boolean p3, Lcom/swmansion/rnscreens/n;->c:Z

    if-eqz p3, :cond_2

    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/n;->l(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/n;->m(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V

    :cond_2
    return-void
.end method
