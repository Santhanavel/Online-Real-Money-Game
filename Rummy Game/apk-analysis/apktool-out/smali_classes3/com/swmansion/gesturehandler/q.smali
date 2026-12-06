.class public final Lcom/swmansion/gesturehandler/q;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "PanGestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/gesturehandler/q$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/q;",
        ">;"
    }
.end annotation


# static fields
.field public static final n0:Lcom/swmansion/gesturehandler/q$a;


# instance fields
.field private L:F

.field private M:F

.field private final N:F

.field private O:F

.field private P:F

.field private Q:F

.field private R:F

.field private S:F

.field private T:F

.field private U:F

.field private V:F

.field private W:F

.field private X:F

.field private Y:F

.field private Z:F

.field private a0:I

.field private b0:I

.field private c0:F

.field private d0:F

.field private e0:F

.field private f0:F

.field private g0:F

.field private h0:F

.field private i0:Landroid/view/VelocityTracker;

.field private j0:Z

.field private k0:J

.field private final l0:Ljava/lang/Runnable;

.field private m0:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/gesturehandler/q$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/gesturehandler/q$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/gesturehandler/q;->n0:Lcom/swmansion/gesturehandler/q$a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->O:F

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->P:F

    .line 4
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->Q:F

    .line 5
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->R:F

    .line 6
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->S:F

    .line 7
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->T:F

    .line 8
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->U:F

    .line 9
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->V:F

    .line 10
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->W:F

    .line 11
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->X:F

    .line 12
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->Y:F

    .line 13
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->Z:F

    const/4 v0, 0x1

    .line 14
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->a0:I

    const/16 v0, 0xa

    .line 15
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->b0:I

    .line 16
    new-instance v0, Lcom/swmansion/gesturehandler/e;

    invoke-direct {v0, p0}, Lcom/swmansion/gesturehandler/e;-><init>(Lcom/swmansion/gesturehandler/q;)V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/q;->l0:Ljava/lang/Runnable;

    .line 17
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    mul-int p1, p1, p1

    int-to-float p1, p1

    .line 19
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->N:F

    .line 20
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->O:F

    return-void
.end method

.method private static final J0(Lcom/swmansion/gesturehandler/q;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    return-void
.end method

.method public static synthetic O0(Lcom/swmansion/gesturehandler/q;)V
    .locals 0

    invoke-static {p0}, Lcom/swmansion/gesturehandler/q;->J0(Lcom/swmansion/gesturehandler/q;)V

    return-void
.end method

.method private final f1()Z
    .locals 8

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->c0:F

    sub-float/2addr v0, v1

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->e0:F

    add-float/2addr v0, v1

    .line 2
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->P:F

    const v2, 0x7f7fffff    # Float.MAX_VALUE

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

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->P:F

    cmpg-float v1, v0, v1

    if-gez v1, :cond_1

    return v4

    .line 3
    :cond_1
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->Q:F

    const/4 v5, 0x1

    cmpg-float v1, v1, v5

    if-nez v1, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_3

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->Q:F

    cmpl-float v1, v0, v1

    if-lez v1, :cond_3

    return v4

    .line 4
    :cond_3
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->h0:F

    iget v6, p0, Lcom/swmansion/gesturehandler/q;->d0:F

    sub-float/2addr v1, v6

    iget v6, p0, Lcom/swmansion/gesturehandler/q;->f0:F

    add-float/2addr v1, v6

    .line 5
    iget v6, p0, Lcom/swmansion/gesturehandler/q;->T:F

    cmpg-float v6, v6, v2

    if-nez v6, :cond_4

    const/4 v6, 0x1

    goto :goto_2

    :cond_4
    const/4 v6, 0x0

    :goto_2
    if-nez v6, :cond_5

    iget v6, p0, Lcom/swmansion/gesturehandler/q;->T:F

    cmpg-float v6, v1, v6

    if-gez v6, :cond_5

    return v4

    .line 6
    :cond_5
    iget v6, p0, Lcom/swmansion/gesturehandler/q;->U:F

    cmpg-float v5, v6, v5

    if-nez v5, :cond_6

    const/4 v5, 0x1

    goto :goto_3

    :cond_6
    const/4 v5, 0x0

    :goto_3
    if-nez v5, :cond_7

    iget v5, p0, Lcom/swmansion/gesturehandler/q;->U:F

    cmpl-float v5, v1, v5

    if-lez v5, :cond_7

    return v4

    :cond_7
    mul-float v0, v0, v0

    mul-float v1, v1, v1

    add-float/2addr v0, v1

    .line 7
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->O:F

    cmpg-float v1, v1, v2

    if-nez v1, :cond_8

    const/4 v1, 0x1

    goto :goto_4

    :cond_8
    const/4 v1, 0x0

    :goto_4
    if-nez v1, :cond_9

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->O:F

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_9

    return v4

    .line 8
    :cond_9
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->L:F

    .line 9
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->X:F

    cmpg-float v1, v1, v2

    if-nez v1, :cond_a

    const/4 v1, 0x1

    goto :goto_5

    :cond_a
    const/4 v1, 0x0

    :goto_5
    const/4 v5, 0x0

    if-nez v1, :cond_e

    .line 10
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->X:F

    cmpg-float v6, v1, v5

    if-gez v6, :cond_b

    cmpg-float v1, v0, v1

    if-lez v1, :cond_d

    :cond_b
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->X:F

    cmpg-float v6, v5, v1

    if-gtz v6, :cond_c

    cmpg-float v1, v1, v0

    if-gtz v1, :cond_c

    const/4 v1, 0x1

    goto :goto_6

    :cond_c
    const/4 v1, 0x0

    :goto_6
    if-eqz v1, :cond_e

    :cond_d
    return v4

    .line 11
    :cond_e
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->M:F

    .line 12
    iget v6, p0, Lcom/swmansion/gesturehandler/q;->Y:F

    cmpg-float v6, v6, v2

    if-nez v6, :cond_f

    const/4 v6, 0x1

    goto :goto_7

    :cond_f
    const/4 v6, 0x0

    :goto_7
    if-nez v6, :cond_13

    .line 13
    iget v6, p0, Lcom/swmansion/gesturehandler/q;->Y:F

    cmpg-float v7, v6, v5

    if-gez v7, :cond_10

    cmpg-float v6, v0, v6

    if-lez v6, :cond_12

    :cond_10
    iget v6, p0, Lcom/swmansion/gesturehandler/q;->Y:F

    cmpg-float v5, v5, v6

    if-gtz v5, :cond_11

    cmpg-float v5, v6, v0

    if-gtz v5, :cond_11

    const/4 v5, 0x1

    goto :goto_8

    :cond_11
    const/4 v5, 0x0

    :goto_8
    if-eqz v5, :cond_13

    :cond_12
    return v4

    :cond_13
    mul-float v0, v0, v0

    mul-float v1, v1, v1

    add-float/2addr v0, v1

    .line 14
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->Z:F

    cmpg-float v1, v1, v2

    if-nez v1, :cond_14

    const/4 v1, 0x1

    goto :goto_9

    :cond_14
    const/4 v1, 0x0

    :goto_9
    if-nez v1, :cond_15

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->Z:F

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_15

    const/4 v3, 0x1

    :cond_15
    return v3
.end method

.method private final g1()Z
    .locals 8

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->c0:F

    sub-float/2addr v0, v1

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->e0:F

    add-float/2addr v0, v1

    .line 2
    iget v1, p0, Lcom/swmansion/gesturehandler/q;->h0:F

    iget v2, p0, Lcom/swmansion/gesturehandler/q;->d0:F

    sub-float/2addr v1, v2

    iget v2, p0, Lcom/swmansion/gesturehandler/q;->f0:F

    add-float/2addr v1, v2

    .line 3
    iget-wide v2, p0, Lcom/swmansion/gesturehandler/q;->k0:J

    const/4 v4, 0x1

    const-wide/16 v5, 0x0

    cmp-long v7, v2, v5

    if-lez v7, :cond_1

    mul-float v2, v0, v0

    mul-float v3, v1, v1

    add-float/2addr v2, v3

    iget v3, p0, Lcom/swmansion/gesturehandler/q;->N:F

    cmpl-float v2, v2, v3

    if-lez v2, :cond_1

    .line 4
    iget-object v0, p0, Lcom/swmansion/gesturehandler/q;->m0:Landroid/os/Handler;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_0
    return v4

    .line 5
    :cond_1
    iget v2, p0, Lcom/swmansion/gesturehandler/q;->R:F

    const/4 v3, 0x1

    const/4 v5, 0x0

    cmpg-float v2, v2, v3

    if-nez v2, :cond_2

    const/4 v2, 0x1

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    if-nez v2, :cond_3

    iget v2, p0, Lcom/swmansion/gesturehandler/q;->R:F

    cmpg-float v2, v0, v2

    if-gez v2, :cond_3

    return v4

    .line 6
    :cond_3
    iget v2, p0, Lcom/swmansion/gesturehandler/q;->S:F

    const v6, 0x7f7fffff    # Float.MAX_VALUE

    cmpg-float v2, v2, v6

    if-nez v2, :cond_4

    const/4 v2, 0x1

    goto :goto_2

    :cond_4
    const/4 v2, 0x0

    :goto_2
    if-nez v2, :cond_5

    iget v2, p0, Lcom/swmansion/gesturehandler/q;->S:F

    cmpl-float v0, v0, v2

    if-lez v0, :cond_5

    return v4

    .line 7
    :cond_5
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->V:F

    cmpg-float v0, v0, v3

    if-nez v0, :cond_6

    const/4 v0, 0x1

    goto :goto_3

    :cond_6
    const/4 v0, 0x0

    :goto_3
    if-nez v0, :cond_7

    iget v0, p0, Lcom/swmansion/gesturehandler/q;->V:F

    cmpg-float v0, v1, v0

    if-gez v0, :cond_7

    return v4

    .line 8
    :cond_7
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->W:F

    cmpg-float v0, v0, v6

    if-nez v0, :cond_8

    const/4 v0, 0x1

    goto :goto_4

    :cond_8
    const/4 v0, 0x0

    :goto_4
    if-nez v0, :cond_9

    iget v0, p0, Lcom/swmansion/gesturehandler/q;->W:F

    cmpl-float v0, v1, v0

    if-lez v0, :cond_9

    goto :goto_5

    :cond_9
    const/4 v4, 0x0

    :goto_5
    return v4
.end method


# virtual methods
.method public final K0()F
    .locals 2

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->c0:F

    sub-float/2addr v0, v1

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->e0:F

    add-float/2addr v0, v1

    return v0
.end method

.method public final L0()F
    .locals 2

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->h0:F

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->d0:F

    sub-float/2addr v0, v1

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->f0:F

    add-float/2addr v0, v1

    return v0
.end method

.method public final M0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->L:F

    return v0
.end method

.method public final N0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->M:F

    return v0
.end method

.method public final P0(J)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/q;->k0:J

    return-object p0
.end method

.method public final Q0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->Q:F

    return-object p0
.end method

.method public final R0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->P:F

    return-object p0
.end method

.method public final S0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->U:F

    return-object p0
.end method

.method public final T0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->T:F

    return-object p0
.end method

.method public final U0(Z)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/q;->j0:Z

    return-object p0
.end method

.method public final V0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->S:F

    return-object p0
.end method

.method public final W0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->R:F

    return-object p0
.end method

.method public final X0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->W:F

    return-object p0
.end method

.method public final Y0(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->V:F

    return-object p0
.end method

.method public final Z0(I)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->b0:I

    return-object p0
.end method

.method public final a1(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    mul-float p1, p1, p1

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->O:F

    return-object p0
.end method

.method public final b1(I)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->a0:I

    return-object p0
.end method

.method public final c1(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    mul-float p1, p1, p1

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->Z:F

    return-object p0
.end method

.method protected d0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/q;->m0:Landroid/os/Handler;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public final d1(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->X:F

    return-object p0
.end method

.method protected e0(Landroid/view/MotionEvent;)V
    .locals 9

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    .line 2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v2, 0x6

    const/4 v3, 0x5

    if-eq v1, v3, :cond_0

    if-eq v1, v2, :cond_0

    .line 3
    sget-object v4, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    iget-boolean v5, p0, Lcom/swmansion/gesturehandler/q;->j0:Z

    invoke-virtual {v4, p1, v5}, Lcom/swmansion/gesturehandler/l;->a(Landroid/view/MotionEvent;Z)F

    move-result v4

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    .line 4
    sget-object v4, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    iget-boolean v5, p0, Lcom/swmansion/gesturehandler/q;->j0:Z

    invoke-virtual {v4, p1, v5}, Lcom/swmansion/gesturehandler/l;->b(Landroid/view/MotionEvent;Z)F

    move-result v4

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->h0:F

    goto :goto_0

    .line 5
    :cond_0
    iget v4, p0, Lcom/swmansion/gesturehandler/q;->e0:F

    iget v5, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    iget v6, p0, Lcom/swmansion/gesturehandler/q;->c0:F

    sub-float/2addr v5, v6

    add-float/2addr v4, v5

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->e0:F

    .line 6
    iget v4, p0, Lcom/swmansion/gesturehandler/q;->f0:F

    iget v5, p0, Lcom/swmansion/gesturehandler/q;->h0:F

    iget v6, p0, Lcom/swmansion/gesturehandler/q;->d0:F

    sub-float/2addr v5, v6

    add-float/2addr v4, v5

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->f0:F

    .line 7
    sget-object v4, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    iget-boolean v5, p0, Lcom/swmansion/gesturehandler/q;->j0:Z

    invoke-virtual {v4, p1, v5}, Lcom/swmansion/gesturehandler/l;->a(Landroid/view/MotionEvent;Z)F

    move-result v4

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    .line 8
    sget-object v4, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    iget-boolean v5, p0, Lcom/swmansion/gesturehandler/q;->j0:Z

    invoke-virtual {v4, p1, v5}, Lcom/swmansion/gesturehandler/l;->b(Landroid/view/MotionEvent;Z)F

    move-result v4

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->h0:F

    .line 9
    iget v5, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    iput v5, p0, Lcom/swmansion/gesturehandler/q;->c0:F

    .line 10
    iput v4, p0, Lcom/swmansion/gesturehandler/q;->d0:F

    :goto_0
    if-nez v0, :cond_2

    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v4

    iget v5, p0, Lcom/swmansion/gesturehandler/q;->a0:I

    if-lt v4, v5, :cond_2

    .line 12
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/q;->l0()V

    const/4 v4, 0x0

    .line 13
    iput v4, p0, Lcom/swmansion/gesturehandler/q;->e0:F

    .line 14
    iput v4, p0, Lcom/swmansion/gesturehandler/q;->f0:F

    .line 15
    iput v4, p0, Lcom/swmansion/gesturehandler/q;->L:F

    .line 16
    iput v4, p0, Lcom/swmansion/gesturehandler/q;->M:F

    .line 17
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v4

    iput-object v4, p0, Lcom/swmansion/gesturehandler/q;->i0:Landroid/view/VelocityTracker;

    .line 18
    sget-object v5, Lcom/swmansion/gesturehandler/q;->n0:Lcom/swmansion/gesturehandler/q$a;

    invoke-static {v5, v4, p1}, Lcom/swmansion/gesturehandler/q$a;->a(Lcom/swmansion/gesturehandler/q$a;Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 19
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    .line 20
    iget-wide v4, p0, Lcom/swmansion/gesturehandler/q;->k0:J

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-lez v8, :cond_3

    .line 21
    iget-object v4, p0, Lcom/swmansion/gesturehandler/q;->m0:Landroid/os/Handler;

    if-nez v4, :cond_1

    .line 22
    new-instance v4, Landroid/os/Handler;

    invoke-direct {v4}, Landroid/os/Handler;-><init>()V

    iput-object v4, p0, Lcom/swmansion/gesturehandler/q;->m0:Landroid/os/Handler;

    .line 23
    :cond_1
    iget-object v4, p0, Lcom/swmansion/gesturehandler/q;->m0:Landroid/os/Handler;

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iget-object v5, p0, Lcom/swmansion/gesturehandler/q;->l0:Ljava/lang/Runnable;

    iget-wide v6, p0, Lcom/swmansion/gesturehandler/q;->k0:J

    invoke-virtual {v4, v5, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    .line 24
    :cond_2
    iget-object v4, p0, Lcom/swmansion/gesturehandler/q;->i0:Landroid/view/VelocityTracker;

    if-eqz v4, :cond_3

    .line 25
    sget-object v5, Lcom/swmansion/gesturehandler/q;->n0:Lcom/swmansion/gesturehandler/q$a;

    invoke-static {v5, v4, p1}, Lcom/swmansion/gesturehandler/q$a;->a(Lcom/swmansion/gesturehandler/q$a;Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 26
    iget-object v4, p0, Lcom/swmansion/gesturehandler/q;->i0:Landroid/view/VelocityTracker;

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/16 v5, 0x3e8

    invoke-virtual {v4, v5}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    .line 27
    iget-object v4, p0, Lcom/swmansion/gesturehandler/q;->i0:Landroid/view/VelocityTracker;

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v4}, Landroid/view/VelocityTracker;->getXVelocity()F

    move-result v4

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->L:F

    .line 28
    iget-object v4, p0, Lcom/swmansion/gesturehandler/q;->i0:Landroid/view/VelocityTracker;

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v4}, Landroid/view/VelocityTracker;->getYVelocity()F

    move-result v4

    iput v4, p0, Lcom/swmansion/gesturehandler/q;->M:F

    :cond_3
    :goto_1
    const/4 v4, 0x1

    const/4 v5, 0x4

    if-ne v1, v4, :cond_5

    if-ne v0, v5, :cond_4

    .line 29
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    goto :goto_2

    .line 30
    :cond_4
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    goto :goto_2

    :cond_5
    if-ne v1, v3, :cond_7

    .line 31
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v3

    iget v4, p0, Lcom/swmansion/gesturehandler/q;->b0:I

    if-le v3, v4, :cond_7

    if-ne v0, v5, :cond_6

    .line 32
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    goto :goto_2

    .line 33
    :cond_6
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    goto :goto_2

    :cond_7
    if-ne v1, v2, :cond_8

    if-ne v0, v5, :cond_8

    .line 34
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p1

    iget v1, p0, Lcom/swmansion/gesturehandler/q;->a0:I

    if-ge p1, v1, :cond_8

    .line 35
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    goto :goto_2

    :cond_8
    const/4 p1, 0x2

    if-ne v0, p1, :cond_a

    .line 36
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/q;->g1()Z

    move-result p1

    if-eqz p1, :cond_9

    .line 37
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    goto :goto_2

    .line 38
    :cond_9
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/q;->f1()Z

    move-result p1

    if-eqz p1, :cond_a

    .line 39
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i()V

    :cond_a
    :goto_2
    return-void
.end method

.method public final e1(F)Lcom/swmansion/gesturehandler/q;
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/q;->Y:F

    return-object p0
.end method

.method protected g0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/q;->m0:Landroid/os/Handler;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 2
    :goto_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/q;->i0:Landroid/view/VelocityTracker;

    if-nez v0, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 4
    iput-object v1, p0, Lcom/swmansion/gesturehandler/q;->i0:Landroid/view/VelocityTracker;

    :goto_1
    return-void
.end method

.method public j(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/q;->l0()V

    .line 3
    :cond_0
    invoke-super {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->j(Z)V

    return-void
.end method

.method public k0()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->k0()V

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->P:F

    const/4 v1, 0x1

    .line 3
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->Q:F

    .line 4
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->R:F

    .line 5
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->S:F

    .line 6
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->T:F

    .line 7
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->U:F

    .line 8
    iput v1, p0, Lcom/swmansion/gesturehandler/q;->V:F

    .line 9
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->W:F

    .line 10
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->X:F

    .line 11
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->Y:F

    .line 12
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->Z:F

    .line 13
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->N:F

    iput v0, p0, Lcom/swmansion/gesturehandler/q;->O:F

    const/4 v0, 0x1

    .line 14
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->a0:I

    const/16 v0, 0xa

    .line 15
    iput v0, p0, Lcom/swmansion/gesturehandler/q;->b0:I

    const-wide/16 v0, 0x0

    .line 16
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/q;->k0:J

    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/q;->j0:Z

    return-void
.end method

.method public l0()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->g0:F

    iput v0, p0, Lcom/swmansion/gesturehandler/q;->c0:F

    .line 2
    iget v0, p0, Lcom/swmansion/gesturehandler/q;->h0:F

    iput v0, p0, Lcom/swmansion/gesturehandler/q;->d0:F

    return-void
.end method
