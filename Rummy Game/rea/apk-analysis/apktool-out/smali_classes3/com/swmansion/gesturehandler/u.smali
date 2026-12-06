.class public final Lcom/swmansion/gesturehandler/u;
.super Ljava/lang/Object;
.source "RotationGestureDetector.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/gesturehandler/u$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/swmansion/gesturehandler/u$a;

.field private b:J

.field private c:J

.field private d:D

.field private e:D

.field private f:F

.field private g:F

.field private h:Z

.field private final i:[I


# direct methods
.method public constructor <init>(Lcom/swmansion/gesturehandler/u$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/gesturehandler/u;->a:Lcom/swmansion/gesturehandler/u$a;

    const/4 p1, 0x2

    new-array p1, p1, [I

    .line 2
    iput-object p1, p0, Lcom/swmansion/gesturehandler/u;->i:[I

    return-void
.end method

.method private final a()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/u;->h:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/u;->h:Z

    .line 3
    iget-object v0, p0, Lcom/swmansion/gesturehandler/u;->a:Lcom/swmansion/gesturehandler/u$a;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0, p0}, Lcom/swmansion/gesturehandler/u$a;->a(Lcom/swmansion/gesturehandler/u;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private final g(Landroid/view/MotionEvent;)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/u;->b:J

    iput-wide v0, p0, Lcom/swmansion/gesturehandler/u;->c:J

    .line 2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/swmansion/gesturehandler/u;->b:J

    .line 3
    iget-object v0, p0, Lcom/swmansion/gesturehandler/u;->i:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v0

    .line 4
    iget-object v1, p0, Lcom/swmansion/gesturehandler/u;->i:[I

    const/4 v2, 0x1

    aget v1, v1, v2

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v1

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    move-result v2

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    move-result v0

    .line 7
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v3

    .line 8
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    sub-float v1, v3, v2

    sub-float v4, p1, v0

    add-float/2addr v2, v3

    const/high16 v3, 0x3f000000    # 0.5f

    mul-float v2, v2, v3

    .line 9
    iput v2, p0, Lcom/swmansion/gesturehandler/u;->f:F

    add-float/2addr v0, p1

    mul-float v0, v0, v3

    .line 10
    iput v0, p0, Lcom/swmansion/gesturehandler/u;->g:F

    float-to-double v2, v4

    float-to-double v0, v1

    .line 11
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v0

    neg-double v0, v0

    .line 12
    iget-wide v2, p0, Lcom/swmansion/gesturehandler/u;->d:D

    invoke-static {v2, v3}, Ljava/lang/Double;->isNaN(D)Z

    move-result p1

    if-eqz p1, :cond_0

    const-wide/16 v2, 0x0

    goto :goto_0

    .line 13
    :cond_0
    iget-wide v2, p0, Lcom/swmansion/gesturehandler/u;->d:D

    sub-double/2addr v2, v0

    .line 14
    :goto_0
    iput-wide v2, p0, Lcom/swmansion/gesturehandler/u;->e:D

    .line 15
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/u;->d:D

    const-wide v0, 0x400921fb54442d18L    # Math.PI

    cmpl-double p1, v2, v0

    if-lez p1, :cond_1

    sub-double/2addr v2, v0

    .line 16
    iput-wide v2, p0, Lcom/swmansion/gesturehandler/u;->e:D

    goto :goto_1

    :cond_1
    const-wide v4, -0x3ff6de04abbbd2e8L    # -3.141592653589793

    cmpg-double p1, v2, v4

    if-gez p1, :cond_2

    add-double/2addr v2, v0

    .line 17
    iput-wide v2, p0, Lcom/swmansion/gesturehandler/u;->e:D

    .line 18
    :cond_2
    :goto_1
    iget-wide v2, p0, Lcom/swmansion/gesturehandler/u;->e:D

    const-wide v4, 0x3ff921fb54442d18L    # 1.5707963267948966

    cmpl-double p1, v2, v4

    if-lez p1, :cond_3

    sub-double/2addr v2, v0

    .line 19
    iput-wide v2, p0, Lcom/swmansion/gesturehandler/u;->e:D

    goto :goto_2

    :cond_3
    const-wide v4, -0x4006de04abbbd2e8L    # -1.5707963267948966

    cmpg-double p1, v2, v4

    if-gez p1, :cond_4

    add-double/2addr v2, v0

    .line 20
    iput-wide v2, p0, Lcom/swmansion/gesturehandler/u;->e:D

    :cond_4
    :goto_2
    return-void
.end method


# virtual methods
.method public final b()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/u;->f:F

    return v0
.end method

.method public final c()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/u;->g:F

    return v0
.end method

.method public final d()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/u;->e:D

    return-wide v0
.end method

.method public final e()J
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/swmansion/gesturehandler/u;->b:J

    iget-wide v2, p0, Lcom/swmansion/gesturehandler/u;->c:J

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method public final f(Landroid/view/MotionEvent;)Z
    .locals 4

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_7

    if-eq v0, v2, :cond_6

    const/4 v3, 0x2

    if-eq v0, v3, :cond_4

    const/4 v3, 0x5

    if-eq v0, v3, :cond_2

    const/4 v3, 0x6

    if-eq v0, v3, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/u;->h:Z

    if-eqz v0, :cond_8

    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p1

    .line 4
    iget-object v0, p0, Lcom/swmansion/gesturehandler/u;->i:[I

    aget v1, v0, v1

    if-eq p1, v1, :cond_1

    aget v0, v0, v2

    if-ne p1, v0, :cond_8

    .line 5
    :cond_1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/u;->a()V

    goto :goto_0

    .line 6
    :cond_2
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/u;->h:Z

    if-nez v0, :cond_8

    .line 7
    iget-object v0, p0, Lcom/swmansion/gesturehandler/u;->i:[I

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    aput v1, v0, v2

    .line 8
    iput-boolean v2, p0, Lcom/swmansion/gesturehandler/u;->h:Z

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/swmansion/gesturehandler/u;->c:J

    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    .line 10
    iput-wide v0, p0, Lcom/swmansion/gesturehandler/u;->d:D

    .line 11
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/u;->g(Landroid/view/MotionEvent;)V

    .line 12
    iget-object p1, p0, Lcom/swmansion/gesturehandler/u;->a:Lcom/swmansion/gesturehandler/u$a;

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-interface {p1, p0}, Lcom/swmansion/gesturehandler/u$a;->c(Lcom/swmansion/gesturehandler/u;)Z

    goto :goto_0

    .line 13
    :cond_4
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/u;->h:Z

    if-eqz v0, :cond_8

    .line 14
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/u;->g(Landroid/view/MotionEvent;)V

    .line 15
    iget-object p1, p0, Lcom/swmansion/gesturehandler/u;->a:Lcom/swmansion/gesturehandler/u$a;

    if-nez p1, :cond_5

    goto :goto_0

    :cond_5
    invoke-interface {p1, p0}, Lcom/swmansion/gesturehandler/u$a;->b(Lcom/swmansion/gesturehandler/u;)Z

    goto :goto_0

    .line 16
    :cond_6
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/u;->a()V

    goto :goto_0

    .line 17
    :cond_7
    iput-boolean v1, p0, Lcom/swmansion/gesturehandler/u;->h:Z

    .line 18
    iget-object v0, p0, Lcom/swmansion/gesturehandler/u;->i:[I

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v3

    invoke-virtual {p1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p1

    aput p1, v0, v1

    .line 19
    iget-object p1, p0, Lcom/swmansion/gesturehandler/u;->i:[I

    const/4 v0, -0x1

    aput v0, p1, v2

    :cond_8
    :goto_0
    return v2
.end method
