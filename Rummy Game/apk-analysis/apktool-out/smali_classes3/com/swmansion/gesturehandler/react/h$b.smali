.class final Lcom/swmansion/gesturehandler/react/h$b;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "RNGestureHandlerRootHelper.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/swmansion/gesturehandler/react/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/react/h$b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic L:Lcom/swmansion/gesturehandler/react/h;


# direct methods
.method public constructor <init>(Lcom/swmansion/gesturehandler/react/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/swmansion/gesturehandler/react/h$b;->L:Lcom/swmansion/gesturehandler/react/h;

    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;-><init>()V

    return-void
.end method


# virtual methods
.method protected d0()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h$b;->L:Lcom/swmansion/gesturehandler/react/h;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/swmansion/gesturehandler/react/h;->a(Lcom/swmansion/gesturehandler/react/h;Z)V

    .line 2
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v4

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-wide v2, v4

    .line 3
    invoke-static/range {v2 .. v9}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/MotionEvent;->setAction(I)V

    .line 5
    iget-object v1, p0, Lcom/swmansion/gesturehandler/react/h$b;->L:Lcom/swmansion/gesturehandler/react/h;

    invoke-virtual {v1}, Lcom/swmansion/gesturehandler/react/h;->c()Landroid/view/ViewGroup;

    move-result-object v1

    instance-of v1, v1, Lcom/facebook/react/uimanager/b0;

    if-eqz v1, :cond_0

    .line 6
    iget-object v1, p0, Lcom/swmansion/gesturehandler/react/h$b;->L:Lcom/swmansion/gesturehandler/react/h;

    invoke-virtual {v1}, Lcom/swmansion/gesturehandler/react/h;->c()Landroid/view/ViewGroup;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/uimanager/b0;

    invoke-interface {v1, v0}, Lcom/facebook/react/uimanager/b0;->onChildStartedNativeGesture(Landroid/view/MotionEvent;)V

    :cond_0
    return-void
.end method

.method protected e0(Landroid/view/MotionEvent;)V
    .locals 2

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    .line 3
    iget-object v0, p0, Lcom/swmansion/gesturehandler/react/h$b;->L:Lcom/swmansion/gesturehandler/react/h;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/swmansion/gesturehandler/react/h;->a(Lcom/swmansion/gesturehandler/react/h;Z)V

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    .line 5
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    :cond_1
    return-void
.end method
