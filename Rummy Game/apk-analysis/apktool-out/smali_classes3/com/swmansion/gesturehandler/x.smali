.class public final Lcom/swmansion/gesturehandler/x;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "TapGestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/x;",
        ">;"
    }
.end annotation


# instance fields
.field private L:F

.field private M:F

.field private N:F

.field private O:J

.field private P:J

.field private Q:I

.field private R:I

.field private S:I

.field private T:F

.field private U:F

.field private V:F

.field private W:F

.field private X:F

.field private Y:F

.field private Z:Landroid/os/Handler;

.field private a0:I

.field private final b0:Ljava/lang/Runnable;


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
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->L:F

    .line 3
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->M:F

    .line 4
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->N:F

    const-wide/16 v0, 0x1f4

    .line 5
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/x;->O:J

    const-wide/16 v0, 0xc8

    .line 6
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/x;->P:J

    const/4 v0, 0x1

    .line 7
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->Q:I

    .line 8
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->R:I

    .line 9
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->S:I

    .line 10
    new-instance v1, Lcom/swmansion/gesturehandler/f;

    invoke-direct {v1, p0}, Lcom/swmansion/gesturehandler/f;-><init>(Lcom/swmansion/gesturehandler/x;)V

    iput-object v1, p0, Lcom/swmansion/gesturehandler/x;->b0:Ljava/lang/Runnable;

    .line 11
    invoke-virtual {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->y0(Z)Lcom/swmansion/gesturehandler/GestureHandler;

    return-void
.end method

.method private final J0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 4
    :goto_0
    iget v0, p0, Lcom/swmansion/gesturehandler/x;->a0:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/swmansion/gesturehandler/x;->a0:I

    iget v1, p0, Lcom/swmansion/gesturehandler/x;->Q:I

    if-ne v0, v1, :cond_1

    iget v0, p0, Lcom/swmansion/gesturehandler/x;->S:I

    iget v1, p0, Lcom/swmansion/gesturehandler/x;->R:I

    if-lt v0, v1, :cond_1

    .line 5
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    goto :goto_1

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/swmansion/gesturehandler/x;->b0:Ljava/lang/Runnable;

    iget-wide v2, p0, Lcom/swmansion/gesturehandler/x;->P:J

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :goto_1
    return-void
.end method

.method private static final K0(Lcom/swmansion/gesturehandler/x;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    return-void
.end method

.method public static synthetic L0(Lcom/swmansion/gesturehandler/x;)V
    .locals 0

    invoke-static {p0}, Lcom/swmansion/gesturehandler/x;->K0(Lcom/swmansion/gesturehandler/x;)V

    return-void
.end method

.method private final T0()Z
    .locals 7

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/x;->X:F

    iget v1, p0, Lcom/swmansion/gesturehandler/x;->T:F

    sub-float/2addr v0, v1

    iget v1, p0, Lcom/swmansion/gesturehandler/x;->V:F

    add-float/2addr v0, v1

    .line 2
    iget v1, p0, Lcom/swmansion/gesturehandler/x;->L:F

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x1

    cmpg-float v1, v1, v2

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v1

    iget v5, p0, Lcom/swmansion/gesturehandler/x;->L:F

    cmpl-float v1, v1, v5

    if-lez v1, :cond_1

    return v4

    .line 3
    :cond_1
    iget v1, p0, Lcom/swmansion/gesturehandler/x;->Y:F

    iget v5, p0, Lcom/swmansion/gesturehandler/x;->U:F

    sub-float/2addr v1, v5

    iget v5, p0, Lcom/swmansion/gesturehandler/x;->W:F

    add-float/2addr v1, v5

    .line 4
    iget v5, p0, Lcom/swmansion/gesturehandler/x;->M:F

    cmpg-float v5, v5, v2

    if-nez v5, :cond_2

    const/4 v5, 0x1

    goto :goto_1

    :cond_2
    const/4 v5, 0x0

    :goto_1
    if-nez v5, :cond_3

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v5

    iget v6, p0, Lcom/swmansion/gesturehandler/x;->M:F

    cmpl-float v5, v5, v6

    if-lez v5, :cond_3

    return v4

    :cond_3
    mul-float v1, v1, v1

    mul-float v0, v0, v0

    add-float/2addr v1, v0

    .line 5
    iget v0, p0, Lcom/swmansion/gesturehandler/x;->N:F

    cmpg-float v0, v0, v2

    if-nez v0, :cond_4

    const/4 v0, 0x1

    goto :goto_2

    :cond_4
    const/4 v0, 0x0

    :goto_2
    if-nez v0, :cond_5

    iget v0, p0, Lcom/swmansion/gesturehandler/x;->N:F

    cmpl-float v0, v1, v0

    if-lez v0, :cond_5

    const/4 v3, 0x1

    :cond_5
    return v3
.end method

.method private final U0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 4
    :goto_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/swmansion/gesturehandler/x;->b0:Ljava/lang/Runnable;

    iget-wide v2, p0, Lcom/swmansion/gesturehandler/x;->O:J

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method


# virtual methods
.method public final M0(J)Lcom/swmansion/gesturehandler/x;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/x;->P:J

    return-object p0
.end method

.method public final N0(F)Lcom/swmansion/gesturehandler/x;
    .locals 0

    mul-float p1, p1, p1

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/x;->N:F

    return-object p0
.end method

.method public final O0(J)Lcom/swmansion/gesturehandler/x;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/x;->O:J

    return-object p0
.end method

.method public final P0(F)Lcom/swmansion/gesturehandler/x;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/x;->L:F

    return-object p0
.end method

.method public final Q0(F)Lcom/swmansion/gesturehandler/x;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/x;->M:F

    return-object p0
.end method

.method public final R0(I)Lcom/swmansion/gesturehandler/x;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/x;->R:I

    return-object p0
.end method

.method public final S0(I)Lcom/swmansion/gesturehandler/x;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/x;->Q:I

    return-object p0
.end method

.method protected d0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method protected e0(Landroid/view/MotionEvent;)V
    .locals 6

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    .line 2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    if-nez v0, :cond_0

    const/4 v2, 0x0

    .line 3
    iput v2, p0, Lcom/swmansion/gesturehandler/x;->V:F

    .line 4
    iput v2, p0, Lcom/swmansion/gesturehandler/x;->W:F

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->T:F

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->U:F

    :cond_0
    const/4 v2, 0x5

    const/4 v3, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x6

    if-eq v1, v2, :cond_1

    .line 7
    sget-object v2, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    invoke-virtual {v2, p1, v3}, Lcom/swmansion/gesturehandler/l;->a(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->X:F

    .line 8
    sget-object v2, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    invoke-virtual {v2, p1, v3}, Lcom/swmansion/gesturehandler/l;->b(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->Y:F

    goto :goto_0

    .line 9
    :cond_1
    iget v2, p0, Lcom/swmansion/gesturehandler/x;->V:F

    iget v4, p0, Lcom/swmansion/gesturehandler/x;->X:F

    iget v5, p0, Lcom/swmansion/gesturehandler/x;->T:F

    sub-float/2addr v4, v5

    add-float/2addr v2, v4

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->V:F

    .line 10
    iget v2, p0, Lcom/swmansion/gesturehandler/x;->W:F

    iget v4, p0, Lcom/swmansion/gesturehandler/x;->Y:F

    iget v5, p0, Lcom/swmansion/gesturehandler/x;->U:F

    sub-float/2addr v4, v5

    add-float/2addr v2, v4

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->W:F

    .line 11
    sget-object v2, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    invoke-virtual {v2, p1, v3}, Lcom/swmansion/gesturehandler/l;->a(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->X:F

    .line 12
    sget-object v2, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    invoke-virtual {v2, p1, v3}, Lcom/swmansion/gesturehandler/l;->b(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/x;->Y:F

    .line 13
    iget v4, p0, Lcom/swmansion/gesturehandler/x;->X:F

    iput v4, p0, Lcom/swmansion/gesturehandler/x;->T:F

    .line 14
    iput v2, p0, Lcom/swmansion/gesturehandler/x;->U:F

    .line 15
    :goto_0
    iget v2, p0, Lcom/swmansion/gesturehandler/x;->S:I

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v4

    if-ge v2, v4, :cond_2

    .line 16
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p1

    iput p1, p0, Lcom/swmansion/gesturehandler/x;->S:I

    .line 17
    :cond_2
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/x;->T0()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 18
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    goto :goto_1

    :cond_3
    if-nez v0, :cond_5

    if-nez v1, :cond_4

    .line 19
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    .line 20
    :cond_4
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/x;->U0()V

    goto :goto_1

    :cond_5
    const/4 p1, 0x2

    if-ne v0, p1, :cond_8

    if-eqz v1, :cond_7

    if-eq v1, v3, :cond_6

    goto :goto_1

    .line 21
    :cond_6
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/x;->J0()V

    goto :goto_1

    .line 22
    :cond_7
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/x;->U0()V

    :cond_8
    :goto_1
    return-void
.end method

.method protected g0()V
    .locals 2

    const/4 v0, 0x0

    .line 1
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->a0:I

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->S:I

    .line 3
    iget-object v0, p0, Lcom/swmansion/gesturehandler/x;->Z:Landroid/os/Handler;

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
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->k0()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->L:F

    .line 3
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->M:F

    .line 4
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->N:F

    const-wide/16 v0, 0x1f4

    .line 5
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/x;->O:J

    const-wide/16 v0, 0xc8

    .line 6
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/x;->P:J

    const/4 v0, 0x1

    .line 7
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->Q:I

    .line 8
    iput v0, p0, Lcom/swmansion/gesturehandler/x;->R:I

    return-void
.end method
