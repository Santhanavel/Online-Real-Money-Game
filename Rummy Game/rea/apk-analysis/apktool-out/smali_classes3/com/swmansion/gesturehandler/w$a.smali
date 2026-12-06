.class Lcom/swmansion/gesturehandler/w$a;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "ScaleGestureDetector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/gesturehandler/w;->k(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/gesturehandler/w;


# direct methods
.method constructor <init>(Lcom/swmansion/gesturehandler/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/gesturehandler/w$a;->a:Lcom/swmansion/gesturehandler/w;

    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    return-void
.end method


# virtual methods
.method public onDoubleTap(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/w$a;->a:Lcom/swmansion/gesturehandler/w;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-static {v0, v1}, Lcom/swmansion/gesturehandler/w;->a(Lcom/swmansion/gesturehandler/w;F)F

    .line 2
    iget-object v0, p0, Lcom/swmansion/gesturehandler/w$a;->a:Lcom/swmansion/gesturehandler/w;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-static {v0, p1}, Lcom/swmansion/gesturehandler/w;->b(Lcom/swmansion/gesturehandler/w;F)F

    .line 3
    iget-object p1, p0, Lcom/swmansion/gesturehandler/w$a;->a:Lcom/swmansion/gesturehandler/w;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/swmansion/gesturehandler/w;->c(Lcom/swmansion/gesturehandler/w;I)I

    return v0
.end method
