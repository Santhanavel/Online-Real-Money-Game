.class public final Lcom/swmansion/gesturehandler/react/j;
.super Lcom/facebook/react/uimanager/events/c;
.source "RNGestureHandlerTouchEvent.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/gesturehandler/react/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/events/c<",
        "Lcom/swmansion/gesturehandler/react/j;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:Lcom/swmansion/gesturehandler/react/j$a;

.field private static final d:Landroidx/core/util/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/core/util/f<",
            "Lcom/swmansion/gesturehandler/react/j;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private a:Lcom/facebook/react/bridge/WritableMap;

.field private b:S


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/gesturehandler/react/j$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/gesturehandler/react/j$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/gesturehandler/react/j;->c:Lcom/swmansion/gesturehandler/react/j$a;

    .line 1
    new-instance v0, Landroidx/core/util/f;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Landroidx/core/util/f;-><init>(I)V

    sput-object v0, Lcom/swmansion/gesturehandler/react/j;->d:Landroidx/core/util/f;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/events/c;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Lcom/swmansion/gesturehandler/react/j;-><init>()V

    return-void
.end method

.method public static final synthetic a()Landroidx/core/util/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/gesturehandler/react/j;->d:Landroidx/core/util/f;

    return-object v0
.end method

.method public static final synthetic b(Lcom/swmansion/gesturehandler/react/j;Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/react/j;->c(Lcom/swmansion/gesturehandler/GestureHandler;)V

    return-void
.end method

.method private final c(Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "TT;>;>(TT;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-super {p0, v0}, Lcom/facebook/react/uimanager/events/c;->init(I)V

    .line 2
    sget-object v0, Lcom/swmansion/gesturehandler/react/j;->c:Lcom/swmansion/gesturehandler/react/j$a;

    invoke-virtual {v0, p1}, Lcom/swmansion/gesturehandler/react/j$a;->a(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    iput-object v0, p0, Lcom/swmansion/gesturehandler/react/j;->a:Lcom/facebook/react/bridge/WritableMap;

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->F()S

    move-result p1

    iput-short p1, p0, Lcom/swmansion/gesturehandler/react/j;->b:S

    return-void
.end method


# virtual methods
.method public canCoalesce()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 3

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/events/c;->getViewTag()I

    move-result v0

    iget-object v1, p0, Lcom/swmansion/gesturehandler/react/j;->a:Lcom/facebook/react/bridge/WritableMap;

    const-string v2, "onGestureHandlerEvent"

    invoke-interface {p1, v0, v2, v1}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public getCoalescingKey()S
    .locals 1

    .line 1
    iget-short v0, p0, Lcom/swmansion/gesturehandler/react/j;->b:S

    return v0
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "onGestureHandlerEvent"

    return-object v0
.end method

.method public onDispose()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/swmansion/gesturehandler/react/j;->a:Lcom/facebook/react/bridge/WritableMap;

    .line 2
    sget-object v0, Lcom/swmansion/gesturehandler/react/j;->d:Landroidx/core/util/f;

    invoke-virtual {v0, p0}, Landroidx/core/util/f;->a(Ljava/lang/Object;)Z

    return-void
.end method
