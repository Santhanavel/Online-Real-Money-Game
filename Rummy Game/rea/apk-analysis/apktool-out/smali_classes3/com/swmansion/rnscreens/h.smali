.class public final Lcom/swmansion/rnscreens/h;
.super Lcom/swmansion/rnscreens/f;
.source "ScreenStack.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/h$b;,
        Lcom/swmansion/rnscreens/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/rnscreens/f<",
        "Lcom/swmansion/rnscreens/j;",
        ">;"
    }
.end annotation


# static fields
.field public static final r:Lcom/swmansion/rnscreens/h$a;


# instance fields
.field private final h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/swmansion/rnscreens/j;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/swmansion/rnscreens/j;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/swmansion/rnscreens/h$b;",
            ">;"
        }
    .end annotation
.end field

.field private final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/swmansion/rnscreens/h$b;",
            ">;"
        }
    .end annotation
.end field

.field private l:Lcom/swmansion/rnscreens/j;

.field private m:Z

.field private n:Z

.field private o:Z

.field private p:I

.field private q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/rnscreens/h$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/rnscreens/h$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/rnscreens/h;->r:Lcom/swmansion/rnscreens/h$a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/f;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/h;->h:Ljava/util/ArrayList;

    .line 3
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/h;->j:Ljava/util/List;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    return-void
.end method

.method private final A(Lcom/swmansion/rnscreens/h$b;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/h$b;->b()Landroid/graphics/Canvas;

    move-result-object v0

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/h$b;->c()Landroid/view/View;

    move-result-object v1

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/h$b;->d()J

    move-result-wide v2

    invoke-super {p0, v0, v1, v2, v3}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    return-void
.end method

.method private final B(Lcom/swmansion/rnscreens/j;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-le v0, v2, :cond_1

    if-eqz p1, :cond_1

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    if-eqz v0, :cond_1

    .line 3
    sget-object v3, Lcom/swmansion/rnscreens/h;->r:Lcom/swmansion/rnscreens/h$a;

    invoke-static {v3, v0}, Lcom/swmansion/rnscreens/h$a;->a(Lcom/swmansion/rnscreens/h$a;Lcom/swmansion/rnscreens/j;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    sub-int/2addr v3, v2

    invoke-static {v1, v3}, Lkotlin/x/g;->i(II)Lkotlin/x/f;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/collections/m;->W(Ljava/util/List;Lkotlin/x/f;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/m;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/swmansion/rnscreens/j;

    .line 6
    invoke-virtual {v2}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v3

    const/4 v4, 0x4

    invoke-virtual {v3, v4}, Lcom/swmansion/rnscreens/Screen;->a(I)V

    .line 7
    invoke-static {v2, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 8
    :cond_1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/h;->getTopScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, v1}, Lcom/swmansion/rnscreens/Screen;->a(I)V

    :cond_2
    return-void
.end method

.method public static final synthetic t(Lcom/swmansion/rnscreens/h;Lcom/swmansion/rnscreens/h$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/h;->A(Lcom/swmansion/rnscreens/h$b;)V

    return-void
.end method

.method private final w()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_1

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    .line 2
    const-class v1, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/react/uimanager/UIManagerModule;->getEventDispatcher()Lcom/facebook/react/uimanager/events/d;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    new-instance v1, Lcom/swmansion/rnscreens/r/h;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getId()I

    move-result v2

    invoke-direct {v1, v2}, Lcom/swmansion/rnscreens/r/h;-><init>(I)V

    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/events/d;->c(Lcom/facebook/react/uimanager/events/c;)V

    :cond_0
    return-void

    .line 4
    :cond_1
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final x()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 2
    iget-object v2, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/swmansion/rnscreens/h$b;

    .line 3
    invoke-virtual {v2}, Lcom/swmansion/rnscreens/h$b;->a()V

    .line 4
    iget-object v3, p0, Lcom/swmansion/rnscreens/h;->j:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method private final y()Lcom/swmansion/rnscreens/h$b;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lcom/swmansion/rnscreens/h$b;

    invoke-direct {v0, p0}, Lcom/swmansion/rnscreens/h$b;-><init>(Lcom/swmansion/rnscreens/h;)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/swmansion/rnscreens/h$b;

    :goto_0
    return-object v0
.end method


# virtual methods
.method public bridge synthetic b(Lcom/swmansion/rnscreens/Screen;)Lcom/swmansion/rnscreens/ScreenFragment;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/h;->u(Lcom/swmansion/rnscreens/Screen;)Lcom/swmansion/rnscreens/j;

    move-result-object p1

    return-object p1
.end method

.method protected dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 3

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    iget-object p1, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    iget v0, p0, Lcom/swmansion/rnscreens/h;->p:I

    if-ge p1, v0, :cond_0

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/h;->o:Z

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    iput p1, p0, Lcom/swmansion/rnscreens/h;->p:I

    .line 5
    iget-boolean p1, p0, Lcom/swmansion/rnscreens/h;->o:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    const/4 v0, 0x2

    if-lt p1, v0, :cond_1

    .line 6
    iget-object p1, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    iget-object v2, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    sub-int/2addr v2, v0

    invoke-static {p1, v1, v2}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    .line 7
    :cond_1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/h;->x()V

    return-void
.end method

.method protected drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 2

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "child"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->k:Ljava/util/List;

    invoke-direct {p0}, Lcom/swmansion/rnscreens/h;->y()Lcom/swmansion/rnscreens/h$b;

    move-result-object v1

    invoke-virtual {v1, p1, p2, p3, p4}, Lcom/swmansion/rnscreens/h$b;->e(Landroid/graphics/Canvas;Landroid/view/View;J)Lcom/swmansion/rnscreens/h$b;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public endViewTransition(Landroid/view/View;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 2
    iget-boolean p1, p0, Lcom/swmansion/rnscreens/h;->m:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/h;->m:Z

    .line 4
    invoke-direct {p0}, Lcom/swmansion/rnscreens/h;->w()V

    :cond_0
    return-void
.end method

.method public final getGoingForward()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/h;->q:Z

    return v0
.end method

.method public final getRootScreen()Lcom/swmansion/rnscreens/Screen;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/f;->getScreenCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    .line 2
    invoke-virtual {p0, v1}, Lcom/swmansion/rnscreens/f;->h(I)Lcom/swmansion/rnscreens/Screen;

    move-result-object v2

    .line 3
    iget-object v3, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-virtual {v2}, Lcom/swmansion/rnscreens/Screen;->getFragment()Lcom/swmansion/rnscreens/ScreenFragment;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/collections/m;->B(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    return-object v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 4
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Stack has no root screen set"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public getTopScreen()Lcom/swmansion/rnscreens/Screen;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public i(Lcom/swmansion/rnscreens/ScreenFragment;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/swmansion/rnscreens/f;->i(Lcom/swmansion/rnscreens/ScreenFragment;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-static {v0, p1}, Lkotlin/collections/m;->B(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method protected k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/swmansion/rnscreens/j;

    .line 2
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/j;->s()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public m()V
    .locals 8

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/h;->n:Z

    .line 2
    iget-object v1, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    const/4 v2, 0x0

    move-object v3, v2

    move-object v4, v3

    :goto_0
    if-ltz v1, :cond_2

    .line 3
    iget-object v5, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "mScreenFragments[i]"

    invoke-static {v5, v6}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Lcom/swmansion/rnscreens/j;

    .line 4
    iget-object v6, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-interface {v6, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    if-nez v3, :cond_0

    move-object v3, v5

    goto :goto_1

    :cond_0
    move-object v4, v5

    .line 5
    :goto_1
    sget-object v6, Lcom/swmansion/rnscreens/h;->r:Lcom/swmansion/rnscreens/h$a;

    invoke-static {v6, v5}, Lcom/swmansion/rnscreens/h$a;->a(Lcom/swmansion/rnscreens/h$a;Lcom/swmansion/rnscreens/j;)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    .line 6
    :cond_2
    :goto_2
    iget-object v1, p0, Lcom/swmansion/rnscreens/h;->h:Ljava/util/ArrayList;

    invoke-static {v1, v3}, Lkotlin/collections/m;->B(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v1

    const/4 v5, 0x1

    if-nez v1, :cond_9

    .line 7
    iget-object v1, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    if-eqz v1, :cond_8

    if-eqz v3, :cond_8

    if-eqz v1, :cond_3

    .line 8
    iget-object v6, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-ne v1, v5, :cond_3

    const/4 v1, 0x1

    goto :goto_3

    :cond_3
    const/4 v1, 0x0

    .line 9
    :goto_3
    invoke-virtual {v3}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v6

    invoke-virtual {v6}, Lcom/swmansion/rnscreens/Screen;->getReplaceAnimation()Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;

    move-result-object v6

    sget-object v7, Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;->PUSH:Lcom/swmansion/rnscreens/Screen$ReplaceAnimation;

    if-ne v6, v7, :cond_4

    const/4 v6, 0x1

    goto :goto_4

    :cond_4
    const/4 v6, 0x0

    :goto_4
    if-nez v1, :cond_6

    if-eqz v6, :cond_5

    goto :goto_5

    :cond_5
    const/4 v1, 0x0

    goto :goto_6

    :cond_6
    :goto_5
    const/4 v1, 0x1

    :goto_6
    if-eqz v1, :cond_7

    .line 10
    invoke-virtual {v3}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v2

    invoke-virtual {v2}, Lcom/swmansion/rnscreens/Screen;->getStackAnimation()Lcom/swmansion/rnscreens/Screen$StackAnimation;

    move-result-object v2

    goto :goto_8

    :cond_7
    iget-object v6, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    if-eqz v6, :cond_c

    invoke-virtual {v6}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v6

    if-eqz v6, :cond_c

    invoke-virtual {v6}, Lcom/swmansion/rnscreens/Screen;->getStackAnimation()Lcom/swmansion/rnscreens/Screen$StackAnimation;

    move-result-object v2

    goto :goto_8

    .line 11
    :cond_8
    iget-object v1, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    if-nez v1, :cond_b

    if-eqz v3, :cond_b

    .line 12
    sget-object v2, Lcom/swmansion/rnscreens/Screen$StackAnimation;->NONE:Lcom/swmansion/rnscreens/Screen$StackAnimation;

    .line 13
    iput-boolean v5, p0, Lcom/swmansion/rnscreens/h;->q:Z

    goto :goto_7

    .line 14
    :cond_9
    iget-object v1, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    if-eqz v1, :cond_b

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    xor-int/2addr v1, v5

    if-eqz v1, :cond_b

    .line 15
    iget-object v1, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v1

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Lcom/swmansion/rnscreens/Screen;->getStackAnimation()Lcom/swmansion/rnscreens/Screen$StackAnimation;

    move-result-object v1

    move-object v2, v1

    :cond_a
    const/4 v1, 0x0

    goto :goto_8

    :cond_b
    :goto_7
    const/4 v1, 0x1

    .line 16
    :cond_c
    :goto_8
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/f;->e()Landroidx/fragment/app/w;

    move-result-object v6

    if-eqz v2, :cond_10

    if-eqz v1, :cond_e

    if-nez v2, :cond_d

    goto/16 :goto_9

    .line 17
    :cond_d
    sget-object v7, Lcom/swmansion/rnscreens/i;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v7, v2

    packed-switch v2, :pswitch_data_0

    goto/16 :goto_9

    .line 18
    :pswitch_0
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_fade_from_bottom:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_no_animation_350:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto/16 :goto_9

    .line 19
    :pswitch_1
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_slide_in_from_bottom:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_no_animation_medium:I

    .line 20
    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto/16 :goto_9

    .line 21
    :pswitch_2
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_slide_in_from_left:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_slide_out_to_right:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 22
    :pswitch_3
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_slide_in_from_right:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_slide_out_to_left:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 23
    :pswitch_4
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_fade_in:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_fade_out:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 24
    :pswitch_5
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_no_animation_20:I

    invoke-virtual {v6, v2, v2}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 25
    :pswitch_6
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_default_enter_in:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_default_enter_out:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    :cond_e
    if-nez v2, :cond_f

    goto :goto_9

    .line 26
    :cond_f
    sget-object v7, Lcom/swmansion/rnscreens/i;->b:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v7, v2

    packed-switch v2, :pswitch_data_1

    goto :goto_9

    .line 27
    :pswitch_7
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_no_animation_250:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_fade_to_bottom:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 28
    :pswitch_8
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_no_animation_medium:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_slide_out_to_bottom:I

    .line 29
    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 30
    :pswitch_9
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_slide_in_from_right:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_slide_out_to_left:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 31
    :pswitch_a
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_slide_in_from_left:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_slide_out_to_right:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 32
    :pswitch_b
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_fade_in:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_fade_out:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 33
    :pswitch_c
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_no_animation_20:I

    invoke-virtual {v6, v2, v2}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    goto :goto_9

    .line 34
    :pswitch_d
    sget v2, Lcom/swmansion/rnscreens/R$anim;->rns_default_exit_in:I

    sget v7, Lcom/swmansion/rnscreens/R$anim;->rns_default_exit_out:I

    invoke-virtual {v6, v2, v7}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    .line 35
    :cond_10
    :goto_9
    iput-boolean v1, p0, Lcom/swmansion/rnscreens/h;->q:Z

    if-eqz v1, :cond_11

    if-eqz v3, :cond_11

    .line 36
    sget-object v1, Lcom/swmansion/rnscreens/h;->r:Lcom/swmansion/rnscreens/h$a;

    .line 37
    invoke-static {v1, v3}, Lcom/swmansion/rnscreens/h$a;->b(Lcom/swmansion/rnscreens/h$a;Lcom/swmansion/rnscreens/j;)Z

    move-result v1

    if-eqz v1, :cond_11

    if-nez v4, :cond_11

    .line 38
    iput-boolean v5, p0, Lcom/swmansion/rnscreens/h;->n:Z

    .line 39
    :cond_11
    iget-object v1, p0, Lcom/swmansion/rnscreens/h;->h:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_12
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_14

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/swmansion/rnscreens/j;

    .line 40
    iget-object v7, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_13

    iget-object v7, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-interface {v7, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_12

    .line 41
    :cond_13
    invoke-virtual {v6, v2}, Landroidx/fragment/app/w;->o(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/w;

    goto :goto_a

    .line 42
    :cond_14
    iget-object v1, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_15
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/swmansion/rnscreens/j;

    if-ne v2, v4, :cond_16

    goto :goto_c

    :cond_16
    if-eq v2, v3, :cond_15

    .line 43
    iget-object v7, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-interface {v7, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_15

    .line 44
    invoke-virtual {v6, v2}, Landroidx/fragment/app/w;->o(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/w;

    goto :goto_b

    :cond_17
    :goto_c
    if-eqz v4, :cond_1a

    .line 45
    invoke-virtual {v4}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v1

    if-nez v1, :cond_1a

    .line 46
    iget-object v1, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_18
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/swmansion/rnscreens/j;

    if-eqz v5, :cond_19

    if-ne v2, v4, :cond_18

    const/4 v5, 0x0

    .line 47
    :cond_19
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getId()I

    move-result v7

    invoke-virtual {v6, v7, v2}, Landroidx/fragment/app/w;->b(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/w;

    new-instance v2, Lcom/swmansion/rnscreens/h$c;

    invoke-direct {v2, v3}, Lcom/swmansion/rnscreens/h$c;-><init>(Lcom/swmansion/rnscreens/j;)V

    invoke-virtual {v6, v2}, Landroidx/fragment/app/w;->r(Ljava/lang/Runnable;)Landroidx/fragment/app/w;

    goto :goto_d

    :cond_1a
    if-eqz v3, :cond_1b

    .line 48
    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-nez v0, :cond_1b

    .line 49
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getId()I

    move-result v0

    invoke-virtual {v6, v0, v3}, Landroidx/fragment/app/w;->b(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/w;

    .line 50
    :cond_1b
    iput-object v3, p0, Lcom/swmansion/rnscreens/h;->l:Lcom/swmansion/rnscreens/j;

    .line 51
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 52
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->h:Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/swmansion/rnscreens/f;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 53
    invoke-direct {p0, v4}, Lcom/swmansion/rnscreens/h;->B(Lcom/swmansion/rnscreens/j;)V

    .line 54
    invoke-virtual {v6}, Landroidx/fragment/app/w;->k()V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch
.end method

.method public p()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 2
    invoke-super {p0}, Lcom/swmansion/rnscreens/f;->p()V

    return-void
.end method

.method public r(I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/swmansion/rnscreens/f;->h(I)Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getFragment()Lcom/swmansion/rnscreens/ScreenFragment;

    move-result-object v0

    if-eqz v1, :cond_0

    invoke-static {v1}, Lkotlin/u/d/b0;->a(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 3
    invoke-super {p0, p1}, Lcom/swmansion/rnscreens/f;->r(I)V

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type kotlin.collections.MutableCollection<T>"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public removeView(Landroid/view/View;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/h;->n:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/h;->n:Z

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/h;->o:Z

    .line 4
    :cond_0
    invoke-super {p0, p1}, Lcom/swmansion/rnscreens/f;->removeView(Landroid/view/View;)V

    return-void
.end method

.method public final setGoingForward(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/h;->q:Z

    return-void
.end method

.method public startViewTransition(Landroid/view/View;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/h;->m:Z

    return-void
.end method

.method protected u(Lcom/swmansion/rnscreens/Screen;)Lcom/swmansion/rnscreens/j;
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/swmansion/rnscreens/j;

    invoke-direct {v0, p1}, Lcom/swmansion/rnscreens/j;-><init>(Lcom/swmansion/rnscreens/Screen;)V

    return-object v0
.end method

.method public final v(Lcom/swmansion/rnscreens/j;)V
    .locals 1

    const-string v0, "screenFragment"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h;->i:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/rnscreens/f;->o()V

    return-void
.end method

.method public final z()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/h;->m:Z

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/swmansion/rnscreens/h;->w()V

    :cond_0
    return-void
.end method
