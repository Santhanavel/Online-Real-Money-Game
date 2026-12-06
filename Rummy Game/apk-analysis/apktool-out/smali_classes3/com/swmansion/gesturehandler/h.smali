.class public final Lcom/swmansion/gesturehandler/h;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "FlingGestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/h;",
        ">;"
    }
.end annotation


# instance fields
.field private L:I

.field private M:I

.field private final N:J

.field private final O:J

.field private P:F

.field private Q:F

.field private R:Landroid/os/Handler;

.field private S:I

.field private final T:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/h;->L:I

    .line 3
    iput v0, p0, Lcom/swmansion/gesturehandler/h;->M:I

    const-wide/16 v0, 0x320

    .line 4
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/h;->N:J

    const-wide/16 v0, 0xa0

    .line 5
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/h;->O:J

    .line 6
    new-instance v0, Lcom/swmansion/gesturehandler/a;

    invoke-direct {v0, p0}, Lcom/swmansion/gesturehandler/a;-><init>(Lcom/swmansion/gesturehandler/h;)V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/h;->T:Ljava/lang/Runnable;

    return-void
.end method

.method private final J0(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/h;->P0(Landroid/view/MotionEvent;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    :cond_0
    return-void
.end method

.method private static final K0(Lcom/swmansion/gesturehandler/h;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    return-void
.end method

.method public static synthetic L0(Lcom/swmansion/gesturehandler/h;)V
    .locals 0

    invoke-static {p0}, Lcom/swmansion/gesturehandler/h;->K0(Lcom/swmansion/gesturehandler/h;)V

    return-void
.end method

.method private final O0(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iput v0, p0, Lcom/swmansion/gesturehandler/h;->P:F

    .line 2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iput p1, p0, Lcom/swmansion/gesturehandler/h;->Q:F

    .line 3
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    const/4 p1, 0x1

    .line 4
    iput p1, p0, Lcom/swmansion/gesturehandler/h;->S:I

    .line 5
    iget-object p1, p0, Lcom/swmansion/gesturehandler/h;->R:Landroid/os/Handler;

    if-nez p1, :cond_0

    .line 6
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/h;->R:Landroid/os/Handler;

    goto :goto_0

    .line 7
    :cond_0
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 8
    :goto_0
    iget-object p1, p0, Lcom/swmansion/gesturehandler/h;->R:Landroid/os/Handler;

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/swmansion/gesturehandler/h;->T:Ljava/lang/Runnable;

    iget-wide v1, p0, Lcom/swmansion/gesturehandler/h;->N:J

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private final P0(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/h;->S:I

    iget v1, p0, Lcom/swmansion/gesturehandler/h;->L:I

    const/4 v2, 0x1

    if-ne v0, v1, :cond_4

    .line 2
    iget v0, p0, Lcom/swmansion/gesturehandler/h;->M:I

    and-int/2addr v0, v2

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iget v1, p0, Lcom/swmansion/gesturehandler/h;->P:F

    sub-float/2addr v0, v1

    iget-wide v3, p0, Lcom/swmansion/gesturehandler/h;->O:J

    long-to-float v1, v3

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_3

    .line 4
    :cond_0
    iget v0, p0, Lcom/swmansion/gesturehandler/h;->M:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_1

    .line 5
    iget v0, p0, Lcom/swmansion/gesturehandler/h;->P:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v1

    sub-float/2addr v0, v1

    iget-wide v3, p0, Lcom/swmansion/gesturehandler/h;->O:J

    long-to-float v1, v3

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_3

    .line 6
    :cond_1
    iget v0, p0, Lcom/swmansion/gesturehandler/h;->M:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_2

    .line 7
    iget v0, p0, Lcom/swmansion/gesturehandler/h;->Q:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v1

    sub-float/2addr v0, v1

    iget-wide v3, p0, Lcom/swmansion/gesturehandler/h;->O:J

    long-to-float v1, v3

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_3

    .line 8
    :cond_2
    iget v0, p0, Lcom/swmansion/gesturehandler/h;->M:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_4

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iget v0, p0, Lcom/swmansion/gesturehandler/h;->Q:F

    sub-float/2addr p1, v0

    iget-wide v0, p0, Lcom/swmansion/gesturehandler/h;->O:J

    long-to-float v0, v0

    cmpl-float p1, p1, v0

    if-lez p1, :cond_4

    .line 10
    :cond_3
    iget-object p1, p0, Lcom/swmansion/gesturehandler/h;->R:Landroid/os/Handler;

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    goto :goto_0

    :cond_4
    const/4 v2, 0x0

    :goto_0
    return v2
.end method


# virtual methods
.method public final M0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/h;->M:I

    return-void
.end method

.method public final N0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/h;->L:I

    return-void
.end method

.method protected d0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/h;->R:Landroid/os/Handler;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_0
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
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/h;->O0(Landroid/view/MotionEvent;)V

    :cond_0
    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    .line 3
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/h;->P0(Landroid/view/MotionEvent;)Z

    .line 4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    iget v1, p0, Lcom/swmansion/gesturehandler/h;->S:I

    if-le v0, v1, :cond_1

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    iput v0, p0, Lcom/swmansion/gesturehandler/h;->S:I

    .line 6
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    .line 7
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/h;->J0(Landroid/view/MotionEvent;)V

    :cond_2
    return-void
.end method

.method protected g0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/h;->R:Landroid/os/Handler;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public j(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->j(Z)V

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    return-void
.end method

.method public k0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->k0()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/h;->L:I

    .line 3
    iput v0, p0, Lcom/swmansion/gesturehandler/h;->M:I

    return-void
.end method
