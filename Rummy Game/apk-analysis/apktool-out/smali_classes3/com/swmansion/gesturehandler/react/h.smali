.class public final Lcom/swmansion/gesturehandler/react/h;
.super Ljava/lang/Object;
.source "RNGestureHandlerRootHelper.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/gesturehandler/react/h$b;,
        Lcom/swmansion/gesturehandler/react/h$a;
    }
.end annotation


# static fields
.field public static final g:Lcom/swmansion/gesturehandler/react/h$a;


# instance fields
.field private final a:Lcom/facebook/react/bridge/ReactContext;

.field private final b:Lcom/swmansion/gesturehandler/j;

.field private final c:Lcom/swmansion/gesturehandler/GestureHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;"
        }
    .end annotation
.end field

.field private final d:Landroid/view/ViewGroup;

.field private e:Z

.field private f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/gesturehandler/react/h$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/gesturehandler/react/h$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/gesturehandler/react/h;->g:Lcom/swmansion/gesturehandler/react/h$a;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;Landroid/view/ViewGroup;)V
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "wrappedView"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/react/h;->a:Lcom/facebook/react/bridge/ReactContext;

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 3
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getId()I

    move-result p1

    const/4 v0, 0x1

    if-lt p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h;->a:Lcom/facebook/react/bridge/ReactContext;

    const-class v1, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string v1, "context.getNativeModule(RNGestureHandlerModule::class.java)!!"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    .line 5
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->getRegistry()Lcom/swmansion/gesturehandler/react/g;

    move-result-object v1

    .line 6
    sget-object v2, Lcom/swmansion/gesturehandler/react/h;->g:Lcom/swmansion/gesturehandler/react/h$a;

    invoke-static {v2, p2}, Lcom/swmansion/gesturehandler/react/h$a;->a(Lcom/swmansion/gesturehandler/react/h$a;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    move-result-object v2

    iput-object v2, p0, Lcom/swmansion/gesturehandler/react/h;->d:Landroid/view/ViewGroup;

    const-string v3, "[GESTURE HANDLER] Initialize gesture handler for root view "

    .line 7
    invoke-static {v3, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "ReactNative"

    .line 8
    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    new-instance v2, Lcom/swmansion/gesturehandler/j;

    .line 10
    new-instance v3, Lcom/swmansion/gesturehandler/react/k;

    invoke-direct {v3}, Lcom/swmansion/gesturehandler/react/k;-><init>()V

    .line 11
    invoke-direct {v2, p2, v1, v3}, Lcom/swmansion/gesturehandler/j;-><init>(Landroid/view/ViewGroup;Lcom/swmansion/gesturehandler/k;Lcom/swmansion/gesturehandler/y;)V

    const p2, 0x3dcccccd    # 0.1f

    .line 12
    invoke-virtual {v2, p2}, Lcom/swmansion/gesturehandler/j;->z(F)V

    .line 13
    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    .line 14
    iput-object v2, p0, Lcom/swmansion/gesturehandler/react/h;->b:Lcom/swmansion/gesturehandler/j;

    .line 15
    new-instance p2, Lcom/swmansion/gesturehandler/react/h$b;

    invoke-direct {p2, p0}, Lcom/swmansion/gesturehandler/react/h$b;-><init>(Lcom/swmansion/gesturehandler/react/h;)V

    neg-int v2, p1

    invoke-virtual {p2, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->A0(I)V

    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    iput-object p2, p0, Lcom/swmansion/gesturehandler/react/h;->c:Lcom/swmansion/gesturehandler/GestureHandler;

    .line 16
    invoke-virtual {v1, p2}, Lcom/swmansion/gesturehandler/react/g;->j(Lcom/swmansion/gesturehandler/GestureHandler;)V

    .line 17
    iget-object p2, p0, Lcom/swmansion/gesturehandler/react/h;->c:Lcom/swmansion/gesturehandler/GestureHandler;

    invoke-virtual {p2}, Lcom/swmansion/gesturehandler/GestureHandler;->O()I

    move-result p2

    const/4 v2, 0x3

    invoke-virtual {v1, p2, p1, v2}, Lcom/swmansion/gesturehandler/react/g;->b(III)Z

    .line 18
    invoke-virtual {v0, p0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->registerRootHelper(Lcom/swmansion/gesturehandler/react/h;)V

    return-void

    :cond_1
    const-string p1, "Expect view tag to be set for "

    .line 19
    invoke-static {p1, p2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public static final synthetic a(Lcom/swmansion/gesturehandler/react/h;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/react/h;->e:Z

    return-void
.end method

.method private static final e(Lcom/swmansion/gesturehandler/react/h;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/react/h;->i()V

    return-void
.end method

.method public static synthetic f(Lcom/swmansion/gesturehandler/react/h;)V
    .locals 0

    invoke-static {p0}, Lcom/swmansion/gesturehandler/react/h;->e(Lcom/swmansion/gesturehandler/react/h;)V

    return-void
.end method

.method private final i()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h;->c:Lcom/swmansion/gesturehandler/GestureHandler;

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 3
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    .line 4
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/MotionEvent;)Z
    .locals 1

    const-string v0, "ev"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/react/h;->f:Z

    .line 2
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h;->b:Lcom/swmansion/gesturehandler/j;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, Lcom/swmansion/gesturehandler/j;->v(Landroid/view/MotionEvent;)Z

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/react/h;->f:Z

    .line 4
    iget-boolean p1, p0, Lcom/swmansion/gesturehandler/react/h;->e:Z

    return p1
.end method

.method public final c()Landroid/view/ViewGroup;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h;->d:Landroid/view/ViewGroup;

    return-object v0
.end method

.method public final d(IZ)V
    .locals 0

    if-eqz p2, :cond_0

    .line 1
    new-instance p1, Lcom/swmansion/gesturehandler/react/c;

    invoke-direct {p1, p0}, Lcom/swmansion/gesturehandler/react/c;-><init>(Lcom/swmansion/gesturehandler/react/h;)V

    invoke-static {p1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public final g(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/swmansion/gesturehandler/react/h;->b:Lcom/swmansion/gesturehandler/j;

    if-eqz p1, :cond_0

    iget-boolean p1, p0, Lcom/swmansion/gesturehandler/react/h;->f:Z

    if-nez p1, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/react/h;->i()V

    :cond_0
    return-void
.end method

.method public final h()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h;->d:Landroid/view/ViewGroup;

    const-string v1, "[GESTURE HANDLER] Tearing down gesture handler registered for root view "

    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "ReactNative"

    .line 2
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h;->a:Lcom/facebook/react/bridge/ReactContext;

    const-class v1, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string v1, "context.getNativeModule(RNGestureHandlerModule::class.java)!!"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    .line 4
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->getRegistry()Lcom/swmansion/gesturehandler/react/g;

    move-result-object v1

    iget-object v2, p0, Lcom/swmansion/gesturehandler/react/h;->c:Lcom/swmansion/gesturehandler/GestureHandler;

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lcom/swmansion/gesturehandler/GestureHandler;->O()I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/swmansion/gesturehandler/react/g;->f(I)V

    .line 5
    invoke-virtual {v0, p0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->unregisterRootHelper(Lcom/swmansion/gesturehandler/react/h;)V

    return-void
.end method
