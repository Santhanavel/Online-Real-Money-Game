.class public final Lcom/swmansion/gesturehandler/v;
.super Lcom/swmansion/gesturehandler/GestureHandler;
.source "RotationGestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "Lcom/swmansion/gesturehandler/v;",
        ">;"
    }
.end annotation


# instance fields
.field private L:Lcom/swmansion/gesturehandler/u;

.field private M:D

.field private N:D

.field private final O:Lcom/swmansion/gesturehandler/u$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;-><init>()V

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->y0(Z)Lcom/swmansion/gesturehandler/GestureHandler;

    .line 3
    new-instance v0, Lcom/swmansion/gesturehandler/v$a;

    invoke-direct {v0, p0}, Lcom/swmansion/gesturehandler/v$a;-><init>(Lcom/swmansion/gesturehandler/v;)V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/v;->O:Lcom/swmansion/gesturehandler/u$a;

    return-void
.end method

.method public static final synthetic J0(Lcom/swmansion/gesturehandler/v;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/v;->M:D

    return-void
.end method

.method public static final synthetic K0(Lcom/swmansion/gesturehandler/v;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/swmansion/gesturehandler/v;->N:D

    return-void
.end method


# virtual methods
.method public final L0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/v;->L:Lcom/swmansion/gesturehandler/u;

    if-nez v0, :cond_0

    const/high16 v0, 0x7fc00000    # Float.NaN

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/u;->b()F

    move-result v0

    :goto_0
    return v0
.end method

.method public final M0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/v;->L:Lcom/swmansion/gesturehandler/u;

    if-nez v0, :cond_0

    const/high16 v0, 0x7fc00000    # Float.NaN

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/u;->c()F

    move-result v0

    :goto_0
    return v0
.end method

.method public final N0()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/v;->M:D

    return-wide v0
.end method

.method public final O0()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/v;->N:D

    return-wide v0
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
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/v;->l0()V

    .line 3
    new-instance v0, Lcom/swmansion/gesturehandler/u;

    iget-object v1, p0, Lcom/swmansion/gesturehandler/v;->O:Lcom/swmansion/gesturehandler/u$a;

    invoke-direct {v0, v1}, Lcom/swmansion/gesturehandler/u;-><init>(Lcom/swmansion/gesturehandler/u$a;)V

    iput-object v0, p0, Lcom/swmansion/gesturehandler/v;->L:Lcom/swmansion/gesturehandler/u;

    .line 4
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->n()V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/v;->L:Lcom/swmansion/gesturehandler/u;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1}, Lcom/swmansion/gesturehandler/u;->f(Landroid/view/MotionEvent;)Z

    .line 6
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_3

    .line 7
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result p1

    const/4 v0, 0x4

    if-ne p1, v0, :cond_2

    .line 8
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->z()V

    goto :goto_1

    .line 9
    :cond_2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    :cond_3
    :goto_1
    return-void
.end method

.method protected g0()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/swmansion/gesturehandler/v;->L:Lcom/swmansion/gesturehandler/u;

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/v;->l0()V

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
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/v;->l0()V

    .line 3
    :cond_0
    invoke-super {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->j(Z)V

    return-void
.end method

.method public l0()V
    .locals 2

    const-wide/16 v0, 0x0

    .line 1
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/v;->N:D

    .line 2
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/v;->M:D

    return-void
.end method
