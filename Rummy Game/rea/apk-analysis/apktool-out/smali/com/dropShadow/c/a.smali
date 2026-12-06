.class public Lcom/dropShadow/c/a;
.super Ljava/lang/Object;
.source "DropShadowListener.java"

# interfaces
.implements Lcom/facebook/react/uimanager/events/f;


# instance fields
.field private a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/dropShadow/b/a;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/dropShadow/b/a;",
            ">;"
        }
    .end annotation
.end field

.field private c:Lcom/facebook/react/uimanager/events/d;

.field private d:Landroid/os/CountDownTimer;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/dropShadow/c/a;->a:Ljava/util/Map;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/dropShadow/c/a;->b:Ljava/util/List;

    .line 4
    const-class v0, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {p1}, Lcom/facebook/react/uimanager/UIManagerModule;->getEventDispatcher()Lcom/facebook/react/uimanager/events/d;

    move-result-object p1

    iput-object p1, p0, Lcom/dropShadow/c/a;->c:Lcom/facebook/react/uimanager/events/d;

    .line 5
    invoke-interface {p1, p0}, Lcom/facebook/react/uimanager/events/d;->b(Lcom/facebook/react/uimanager/events/f;)V

    return-void
.end method

.method static synthetic b(Lcom/dropShadow/c/a;Lcom/facebook/react/uimanager/events/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/dropShadow/c/a;->d(Lcom/facebook/react/uimanager/events/c;)V

    return-void
.end method

.method static synthetic c(Lcom/dropShadow/c/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/dropShadow/c/a;->b:Ljava/util/List;

    return-object p0
.end method

.method private d(Lcom/facebook/react/uimanager/events/c;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/facebook/react/uimanager/events/c;->getEventName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "topLoadEnd"

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lcom/dropShadow/c/a;->a:Ljava/util/Map;

    invoke-virtual {p1}, Lcom/facebook/react/uimanager/events/c;->getViewTag()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/dropShadow/c/a;->a:Ljava/util/Map;

    invoke-virtual {p1}, Lcom/facebook/react/uimanager/events/c;->getViewTag()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/dropShadow/b/a;

    .line 3
    iget-object v0, p0, Lcom/dropShadow/c/a;->b:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    iget-object p1, p0, Lcom/dropShadow/c/a;->d:Landroid/os/CountDownTimer;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/os/CountDownTimer;->cancel()V

    .line 5
    :cond_0
    new-instance p1, Lcom/dropShadow/c/a$b;

    const-wide/16 v2, 0x1f4

    const-wide/16 v4, 0x21

    move-object v0, p1

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, Lcom/dropShadow/c/a$b;-><init>(Lcom/dropShadow/c/a;JJ)V

    .line 6
    invoke-virtual {p1}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;

    move-result-object p1

    iput-object p1, p0, Lcom/dropShadow/c/a;->d:Landroid/os/CountDownTimer;

    :cond_1
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/react/uimanager/events/c;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->isOnUiThread()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/dropShadow/c/a;->d(Lcom/facebook/react/uimanager/events/c;)V

    goto :goto_0

    .line 3
    :cond_0
    new-instance v0, Lcom/dropShadow/c/a$a;

    invoke-direct {v0, p0, p1}, Lcom/dropShadow/c/a$a;-><init>(Lcom/dropShadow/c/a;Lcom/facebook/react/uimanager/events/c;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    :goto_0
    return-void
.end method

.method public e(Lcom/dropShadow/b/a;Landroid/view/View;)V
    .locals 3

    .line 1
    instance-of v0, p2, Lcom/facebook/react/views/image/ReactImageView;

    if-eqz v0, :cond_0

    .line 2
    move-object v0, p2

    check-cast v0, Lcom/facebook/react/views/image/ReactImageView;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/facebook/react/views/image/ReactImageView;->setShouldNotifyLoadEvents(Z)V

    .line 3
    iget-object v0, p0, Lcom/dropShadow/c/a;->a:Ljava/util/Map;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p2, Lcom/facebook/react/views/view/ReactViewGroup;

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    .line 5
    :goto_0
    move-object v1, p2

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v0, v2, :cond_1

    .line 6
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 7
    invoke-virtual {p0, p1, v1}, Lcom/dropShadow/c/a;->e(Lcom/dropShadow/b/a;Landroid/view/View;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/dropShadow/c/a;->c:Lcom/facebook/react/uimanager/events/d;

    invoke-interface {v0, p0}, Lcom/facebook/react/uimanager/events/d;->e(Lcom/facebook/react/uimanager/events/f;)V

    return-void
.end method
