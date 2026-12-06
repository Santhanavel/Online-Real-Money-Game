.class public final Lcom/swmansion/gesturehandler/o$a;
.super Ljava/lang/Object;
.source "NativeViewGestureHandler.kt"

# interfaces
.implements Lcom/swmansion/gesturehandler/o$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/gesturehandler/o;-><clinit>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/o$d$a;->d(Lcom/swmansion/gesturehandler/o$d;)Z

    move-result v0

    return v0
.end method

.method public b(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/swmansion/gesturehandler/o$d$a;->e(Lcom/swmansion/gesturehandler/o$d;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result p1

    return p1
.end method

.method public c()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/o$d$a;->b(Lcom/swmansion/gesturehandler/o$d;)Z

    move-result v0

    return v0
.end method

.method public d()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/o$d$a;->f(Lcom/swmansion/gesturehandler/o$d;)Z

    move-result v0

    return v0
.end method

.method public e(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/swmansion/gesturehandler/o$d$a;->c(Lcom/swmansion/gesturehandler/o$d;Landroid/view/MotionEvent;)V

    return-void
.end method

.method public f(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/swmansion/gesturehandler/o$d$a;->a(Lcom/swmansion/gesturehandler/o$d;Landroid/view/MotionEvent;)V

    return-void
.end method
