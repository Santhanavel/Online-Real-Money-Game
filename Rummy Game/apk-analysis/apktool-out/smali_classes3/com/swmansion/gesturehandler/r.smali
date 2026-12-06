.class public final Lcom/swmansion/gesturehandler/r;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "PinchGestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/r;",
        ">;"
    }
.end annotation


# instance fields
.field private L:D

.field private M:D

.field private N:Lcom/swmansion/gesturehandler/w;

.field private O:F

.field private P:F

.field private final Q:Lcom/swmansion/gesturehandler/w$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;-><init>()V

    .line 2
    new-instance v0, Lcom/swmansion/gesturehandler/r$a;

    invoke-direct {v0, p0}, Lcom/swmansion/gesturehandler/r$a;-><init>(Lcom/swmansion/gesturehandler/r;)V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/r;->Q:Lcom/swmansion/gesturehandler/w$b;

    return-void
.end method

.method public static final synthetic J0(Lcom/swmansion/gesturehandler/r;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/swmansion/gesturehandler/r;->P:F

    return p0
.end method

.method public static final synthetic K0(Lcom/swmansion/gesturehandler/r;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/swmansion/gesturehandler/r;->O:F

    return p0
.end method

.method public static final synthetic L0(Lcom/swmansion/gesturehandler/r;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/r;->L:D

    return-void
.end method

.method public static final synthetic M0(Lcom/swmansion/gesturehandler/r;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/r;->O:F

    return-void
.end method

.method public static final synthetic N0(Lcom/swmansion/gesturehandler/r;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/r;->M:D

    return-void
.end method


# virtual methods
.method public final O0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/r;->N:Lcom/swmansion/gesturehandler/w;

    if-nez v0, :cond_0

    const/high16 v0, 0x7fc00000    # Float.NaN

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/w;->e()F

    move-result v0

    :goto_0
    return v0
.end method

.method public final P0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/r;->N:Lcom/swmansion/gesturehandler/w;

    if-nez v0, :cond_0

    const/high16 v0, 0x7fc00000    # Float.NaN

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/w;->f()F

    move-result v0

    :goto_0
    return v0
.end method

.method public final Q0()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/r;->L:D

    return-wide v0
.end method

.method public final R0()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/r;->M:D

    return-wide v0
.end method

.method protected e0(Landroid/view/MotionEvent;)V
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/r;->l0()V

    .line 4
    new-instance v1, Lcom/swmansion/gesturehandler/w;

    iget-object v2, p0, Lcom/swmansion/gesturehandler/r;->Q:Lcom/swmansion/gesturehandler/w$b;

    invoke-direct {v1, v0, v2}, Lcom/swmansion/gesturehandler/w;-><init>(Landroid/content/Context;Lcom/swmansion/gesturehandler/w$b;)V

    iput-object v1, p0, Lcom/swmansion/gesturehandler/r;->N:Lcom/swmansion/gesturehandler/w;

    .line 5
    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v0

    int-to-float v0, v0

    iput v0, p0, Lcom/swmansion/gesturehandler/r;->P:F

    .line 7
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/r;->N:Lcom/swmansion/gesturehandler/w;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1}, Lcom/swmansion/gesturehandler/w;->j(Landroid/view/MotionEvent;)Z

    .line 9
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    .line 10
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v2, 0x6

    if-ne v1, v2, :cond_2

    add-int/lit8 v0, v0, -0x1

    .line 11
    :cond_2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    const/4 v2, 0x4

    if-ne v1, v2, :cond_3

    const/4 v1, 0x2

    if-ge v0, v1, :cond_3

    .line 12
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    goto :goto_1

    .line 13
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_4

    .line 14
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    :cond_4
    :goto_1
    return-void
.end method

.method protected g0()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/swmansion/gesturehandler/r;->N:Lcom/swmansion/gesturehandler/w;

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/r;->l0()V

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
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/r;->l0()V

    .line 3
    :cond_0
    invoke-super {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->j(Z)V

    return-void
.end method

.method public l0()V
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/r;->M:D

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/r;->L:D

    return-void
.end method
