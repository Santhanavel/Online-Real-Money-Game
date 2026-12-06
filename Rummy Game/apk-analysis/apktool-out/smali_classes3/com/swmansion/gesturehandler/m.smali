.class public final Lcom/swmansion/gesturehandler/m;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "LongPressGestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/m;",
        ">;"
    }
.end annotation


# instance fields
.field private L:J

.field private final M:F

.field private N:F

.field private O:F

.field private P:F

.field private Q:J

.field private R:J

.field private S:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;-><init>()V

    const-wide/16 v0, 0x1f4

    .line 2
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/m;->L:J

    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->y0(Z)Lcom/swmansion/gesturehandler/GestureHandler;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x41200000    # 10.0f

    mul-float p1, p1, v0

    iput p1, p0, Lcom/swmansion/gesturehandler/m;->M:F

    .line 5
    iput p1, p0, Lcom/swmansion/gesturehandler/m;->N:F

    return-void
.end method

.method public static synthetic K0(Lcom/swmansion/gesturehandler/m;)V
    .locals 0

    invoke-static {p0}, Lcom/swmansion/gesturehandler/m;->L0(Lcom/swmansion/gesturehandler/m;)V

    return-void
.end method

.method private static final L0(Lcom/swmansion/gesturehandler/m;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    return-void
.end method


# virtual methods
.method public final J0()I
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/m;->R:J

    iget-wide v2, p0, Lcom/swmansion/gesturehandler/m;->Q:J

    sub-long/2addr v0, v2

    long-to-int v1, v0

    return v1
.end method

.method public final M0(F)Lcom/swmansion/gesturehandler/m;
    .locals 0

    mul-float p1, p1, p1

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/m;->N:F

    return-object p0
.end method

.method public final N0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/m;->L:J

    return-void
.end method

.method protected e0(Landroid/view/MotionEvent;)V
    .locals 6

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    if-nez v0, :cond_1

    .line 2
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/swmansion/gesturehandler/m;->R:J

    .line 3
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/m;->Q:J

    .line 4
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iput v0, p0, Lcom/swmansion/gesturehandler/m;->O:F

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    iput v0, p0, Lcom/swmansion/gesturehandler/m;->P:F

    .line 7
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/m;->S:Landroid/os/Handler;

    .line 8
    iget-wide v1, p0, Lcom/swmansion/gesturehandler/m;->L:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_0

    .line 9
    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    new-instance v1, Lcom/swmansion/gesturehandler/d;

    invoke-direct {v1, p0}, Lcom/swmansion/gesturehandler/d;-><init>(Lcom/swmansion/gesturehandler/m;)V

    iget-wide v2, p0, Lcom/swmansion/gesturehandler/m;->L:J

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    :cond_0
    cmp-long v0, v1, v3

    if-nez v0, :cond_1

    .line 10
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    .line 11
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-ne v0, v1, :cond_4

    .line 12
    iget-object p1, p0, Lcom/swmansion/gesturehandler/m;->S:Landroid/os/Handler;

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 14
    iput-object v0, p0, Lcom/swmansion/gesturehandler/m;->S:Landroid/os/Handler;

    .line 15
    :goto_1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result p1

    if-ne p1, v2, :cond_3

    .line 16
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    goto :goto_2

    .line 17
    :cond_3
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    goto :goto_2

    .line 18
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iget v1, p0, Lcom/swmansion/gesturehandler/m;->O:F

    sub-float/2addr v0, v1

    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iget v1, p0, Lcom/swmansion/gesturehandler/m;->P:F

    sub-float/2addr p1, v1

    mul-float v0, v0, v0

    mul-float p1, p1, p1

    add-float/2addr v0, p1

    .line 20
    iget p1, p0, Lcom/swmansion/gesturehandler/m;->N:F

    cmpl-float p1, v0, p1

    if-lez p1, :cond_6

    .line 21
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result p1

    if-ne p1, v2, :cond_5

    .line 22
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    goto :goto_2

    .line 23
    :cond_5
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    :cond_6
    :goto_2
    return-void
.end method

.method protected h0(II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/swmansion/gesturehandler/m;->S:Landroid/os/Handler;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    .line 2
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 3
    iput-object p2, p0, Lcom/swmansion/gesturehandler/m;->S:Landroid/os/Handler;

    :goto_0
    return-void
.end method

.method public k0()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->k0()V

    const-wide/16 v0, 0x1f4

    .line 2
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/m;->L:J

    .line 3
    iget v0, p0, Lcom/swmansion/gesturehandler/m;->M:F

    iput v0, p0, Lcom/swmansion/gesturehandler/m;->N:F

    return-void
.end method

.method public t(Landroid/view/MotionEvent;)V
    .locals 2

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/swmansion/gesturehandler/m;->R:J

    .line 2
    invoke-super {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->t(Landroid/view/MotionEvent;)V

    return-void
.end method

.method public u(II)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/swmansion/gesturehandler/m;->R:J

    .line 2
    invoke-super {p0, p1, p2}, Lcom/swmansion/gesturehandler/GestureHandler;->u(II)V

    return-void
.end method
