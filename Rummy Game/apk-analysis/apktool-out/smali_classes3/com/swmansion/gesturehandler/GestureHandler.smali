.class public Lcom/swmansion/gesturehandler/GestureHandler;
.super Ljava/lang/Object;
.source "GestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/gesturehandler/GestureHandler$AdaptEventException;,
        Lcom/swmansion/gesturehandler/GestureHandler$a;,
        Lcom/swmansion/gesturehandler/GestureHandler$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ConcreteGestureHandlerT:",
        "Lcom/swmansion/gesturehandler/GestureHandler<",
        "TConcreteGestureHandlerT;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final H:Lcom/swmansion/gesturehandler/GestureHandler$a;

.field private static I:[Landroid/view/MotionEvent$PointerProperties;

.field private static J:[Landroid/view/MotionEvent$PointerCoords;

.field private static K:S


# instance fields
.field private A:Lcom/swmansion/gesturehandler/j;

.field private B:Lcom/swmansion/gesturehandler/p;

.field private C:Lcom/swmansion/gesturehandler/i;

.field private D:I

.field private E:Z

.field private F:Z

.field private G:Z

.field private final a:[I

.field private b:I

.field private final c:[I

.field private d:I

.field private e:Landroid/view/View;

.field private f:I

.field private g:F

.field private h:F

.field private i:Z

.field private j:Z

.field private k:I

.field private l:Lcom/facebook/react/bridge/WritableArray;

.field private m:Lcom/facebook/react/bridge/WritableArray;

.field private n:I

.field private o:I

.field private final p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

.field private q:Z

.field private r:[F

.field private s:S

.field private t:F

.field private u:F

.field private v:Z

.field private w:F

.field private x:F

.field private y:Z

.field private z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/gesturehandler/GestureHandler$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/gesturehandler/GestureHandler$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0xc

    new-array v1, v0, [I

    .line 2
    iput-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    const/4 v1, 0x2

    new-array v2, v1, [I

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_0

    .line 3
    aput v3, v2, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    iput-object v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->j:Z

    new-array v1, v0, [Lcom/swmansion/gesturehandler/GestureHandler$b;

    :goto_1
    if-ge v3, v0, :cond_1

    const/4 v2, 0x0

    .line 5
    aput-object v2, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    iput-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    return-void
.end method

.method private final A()V
    .locals 4

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->m:Lcom/facebook/react/bridge/WritableArray;

    .line 2
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    array-length v1, v0

    const/4 v2, 0x0

    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    add-int/lit8 v2, v2, 0x1

    if-eqz v3, :cond_0

    .line 3
    invoke-direct {p0, v3}, Lcom/swmansion/gesturehandler/GestureHandler;->m(Lcom/swmansion/gesturehandler/GestureHandler$b;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method private final C()I
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    :goto_0
    iget v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    if-ge v1, v2, :cond_3

    const/4 v2, 0x0

    .line 2
    :goto_1
    iget-object v3, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    array-length v4, v3

    if-ge v2, v4, :cond_1

    .line 3
    aget v3, v3, v2

    if-ne v3, v1, :cond_0

    goto :goto_2

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 4
    :cond_1
    :goto_2
    iget-object v3, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    array-length v3, v3

    if-ne v2, v3, :cond_2

    return v1

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return v1
.end method

.method private final S(Landroid/content/Context;)Landroid/view/Window;
    .locals 2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 1
    :cond_0
    instance-of v1, p1, Landroid/app/Activity;

    if-eqz v1, :cond_1

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    return-object p1

    .line 2
    :cond_1
    instance-of v1, p1, Landroid/content/ContextWrapper;

    if-eqz v1, :cond_2

    check-cast p1, Landroid/content/ContextWrapper;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->S(Landroid/content/Context;)Landroid/view/Window;

    move-result-object p1

    return-object p1

    :cond_2
    return-object v0
.end method

.method public static final synthetic a(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/swmansion/gesturehandler/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->A:Lcom/swmansion/gesturehandler/j;

    return-object p0
.end method

.method public static synthetic a0(Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 0

    invoke-static {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->s0(Lcom/swmansion/gesturehandler/GestureHandler;)V

    return-void
.end method

.method public static final synthetic b()[Landroid/view/MotionEvent$PointerCoords;
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->J:[Landroid/view/MotionEvent$PointerCoords;

    return-object v0
.end method

.method private final b0(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    if-ne v0, p1, :cond_0

    return-void

    .line 3
    :cond_0
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    if-lez v0, :cond_2

    const/4 v0, 0x5

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_2

    .line 4
    :cond_1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->p()V

    .line 5
    :cond_2
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    .line 6
    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    const/4 v1, 0x4

    if-ne p1, v1, :cond_3

    .line 7
    sget-short v1, Lcom/swmansion/gesturehandler/GestureHandler;->K:S

    add-int/lit8 v2, v1, 0x1

    int-to-short v2, v2

    sput-short v2, Lcom/swmansion/gesturehandler/GestureHandler;->K:S

    iput-short v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->s:S

    .line 8
    :cond_3
    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->A:Lcom/swmansion/gesturehandler/j;

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v1, p0, p1, v0}, Lcom/swmansion/gesturehandler/j;->u(Lcom/swmansion/gesturehandler/GestureHandler;II)V

    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->h0(II)V

    return-void
.end method

.method public static final synthetic c()[Landroid/view/MotionEvent$PointerProperties;
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->I:[Landroid/view/MotionEvent$PointerProperties;

    return-object v0
.end method

.method private final c0(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p1

    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    const/4 v1, 0x1

    if-eq p1, v0, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    array-length p1, p1

    const/4 v0, -0x1

    add-int/2addr p1, v0

    const/4 v2, 0x0

    if-ltz p1, :cond_3

    const/4 v3, 0x0

    :goto_0
    add-int/lit8 v4, v3, 0x1

    .line 3
    iget-object v5, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v5, v5, v3

    if-eq v5, v0, :cond_1

    if-eq v5, v3, :cond_1

    return v1

    :cond_1
    if-le v4, p1, :cond_2

    goto :goto_1

    :cond_2
    move v3, v4

    goto :goto_0

    :cond_3
    :goto_1
    return v2
.end method

.method public static final synthetic d(Lcom/swmansion/gesturehandler/GestureHandler;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    return-object p0
.end method

.method public static final synthetic e(Lcom/swmansion/gesturehandler/GestureHandler;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    return p0
.end method

.method public static final synthetic f(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->m0()Lcom/swmansion/gesturehandler/GestureHandler;

    return-object p0
.end method

.method public static final synthetic g([Landroid/view/MotionEvent$PointerCoords;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/swmansion/gesturehandler/GestureHandler;->J:[Landroid/view/MotionEvent$PointerCoords;

    return-void
.end method

.method public static final synthetic h([Landroid/view/MotionEvent$PointerProperties;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/swmansion/gesturehandler/GestureHandler;->I:[Landroid/view/MotionEvent$PointerProperties;

    return-void
.end method

.method private final k(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;
    .locals 26

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 1
    invoke-direct/range {p0 .. p1}, Lcom/swmansion/gesturehandler/GestureHandler;->c0(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    return-object v2

    .line 2
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v3, 0x2

    const/4 v4, 0x5

    const/4 v5, -0x1

    const/4 v7, 0x1

    if-eqz v0, :cond_3

    const/4 v8, 0x6

    if-eq v0, v7, :cond_1

    if-eq v0, v4, :cond_3

    if-eq v0, v8, :cond_1

    move v3, v0

    const/4 v0, -0x1

    goto :goto_0

    .line 3
    :cond_1
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    .line 4
    invoke-virtual {v2, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v4

    .line 5
    iget-object v9, v1, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v4, v9, v4

    if-eq v4, v5, :cond_5

    .line 6
    iget v3, v1, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    if-ne v3, v7, :cond_2

    const/4 v3, 0x1

    goto :goto_0

    :cond_2
    const/4 v3, 0x6

    goto :goto_0

    .line 7
    :cond_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    .line 8
    invoke-virtual {v2, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v8

    .line 9
    iget-object v9, v1, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v8, v9, v8

    if-eq v8, v5, :cond_5

    .line 10
    iget v3, v1, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    if-ne v3, v7, :cond_4

    const/4 v3, 0x0

    goto :goto_0

    :cond_4
    const/4 v3, 0x5

    .line 11
    :cond_5
    :goto_0
    sget-object v4, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    iget v8, v1, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    invoke-static {v4, v8}, Lcom/swmansion/gesturehandler/GestureHandler$a;->b(Lcom/swmansion/gesturehandler/GestureHandler$a;I)V

    .line 12
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v4

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v8

    sub-float/2addr v4, v8

    .line 13
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v8

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v9

    sub-float/2addr v8, v9

    .line 14
    invoke-virtual {v2, v4, v8}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 15
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v9

    move v14, v3

    const/4 v3, 0x0

    const/4 v15, 0x0

    :goto_1
    const-string v10, "pointerCoords"

    const-string v11, "pointerProps"

    const/4 v12, 0x0

    if-ge v3, v9, :cond_b

    .line 16
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v13

    .line 17
    iget-object v6, v1, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v6, v6, v13

    if-eq v6, v5, :cond_a

    .line 18
    sget-object v6, Lcom/swmansion/gesturehandler/GestureHandler;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v6, :cond_9

    aget-object v6, v6, v15

    invoke-virtual {v2, v3, v6}, Landroid/view/MotionEvent;->getPointerProperties(ILandroid/view/MotionEvent$PointerProperties;)V

    .line 19
    sget-object v6, Lcom/swmansion/gesturehandler/GestureHandler;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v6, :cond_8

    aget-object v6, v6, v15

    invoke-static {v6}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iget-object v11, v1, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v11, v11, v13

    iput v11, v6, Landroid/view/MotionEvent$PointerProperties;->id:I

    .line 20
    sget-object v6, Lcom/swmansion/gesturehandler/GestureHandler;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v6, :cond_7

    aget-object v6, v6, v15

    invoke-virtual {v2, v3, v6}, Landroid/view/MotionEvent;->getPointerCoords(ILandroid/view/MotionEvent$PointerCoords;)V

    if-ne v3, v0, :cond_6

    shl-int/lit8 v6, v15, 0x8

    or-int/2addr v14, v6

    :cond_6
    add-int/lit8 v15, v15, 0x1

    goto :goto_2

    :cond_7
    invoke-static {v10}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v12

    .line 21
    :cond_8
    invoke-static {v11}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v12

    .line 22
    :cond_9
    invoke-static {v11}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v12

    :cond_a
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .line 23
    :cond_b
    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v0, :cond_15

    array-length v0, v0

    if-nez v0, :cond_c

    const/4 v0, 0x1

    goto :goto_3

    :cond_c
    const/4 v0, 0x0

    :goto_3
    if-nez v0, :cond_12

    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v0, :cond_11

    array-length v0, v0

    if-nez v0, :cond_d

    const/4 v6, 0x1

    goto :goto_4

    :cond_d
    const/4 v6, 0x0

    :goto_4
    if-eqz v6, :cond_e

    goto :goto_5

    .line 24
    :cond_e
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v5

    .line 25
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v16

    .line 26
    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-eqz v0, :cond_10

    .line 27
    sget-object v3, Lcom/swmansion/gesturehandler/GestureHandler;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v3, :cond_f

    .line 28
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getMetaState()I

    move-result v18

    .line 29
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v19

    .line 30
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getXPrecision()F

    move-result v20

    .line 31
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getYPrecision()F

    move-result v21

    .line 32
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getDeviceId()I

    move-result v22

    .line 33
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEdgeFlags()I

    move-result v23

    .line 34
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getSource()I

    move-result v24

    .line 35
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getFlags()I

    move-result v25

    move-wide v10, v5

    move-wide/from16 v12, v16

    move-object/from16 v16, v0

    move-object/from16 v17, v3

    .line 36
    invoke-static/range {v10 .. v25}, Landroid/view/MotionEvent;->obtain(JJII[Landroid/view/MotionEvent$PointerProperties;[Landroid/view/MotionEvent$PointerCoords;IIFFIIII)Landroid/view/MotionEvent;

    move-result-object v0

    const-string v3, "obtain(\n        event.downTime,\n        event.eventTime,\n        action,\n        count,\n        pointerProps,  /* props are copied and hence it is safe to use static array here */\n        pointerCoords,  /* same applies to coords */\n        event.metaState,\n        event.buttonState,\n        event.xPrecision,\n        event.yPrecision,\n        event.deviceId,\n        event.edgeFlags,\n        event.source,\n        event.flags\n      )"

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    neg-float v3, v4

    neg-float v4, v8

    .line 37
    invoke-virtual {v2, v3, v4}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 38
    invoke-virtual {v0, v3, v4}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    return-object v0

    .line 39
    :cond_f
    :try_start_1
    invoke-static {v10}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    throw v12

    .line 40
    :cond_10
    :try_start_2
    invoke-static {v11}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0

    throw v12

    :catch_0
    move-exception v0

    .line 41
    new-instance v3, Lcom/swmansion/gesturehandler/GestureHandler$AdaptEventException;

    invoke-direct {v3, v1, v2, v0}, Lcom/swmansion/gesturehandler/GestureHandler$AdaptEventException;-><init>(Lcom/swmansion/gesturehandler/GestureHandler;Landroid/view/MotionEvent;Ljava/lang/IllegalArgumentException;)V

    throw v3

    .line 42
    :cond_11
    invoke-static {v10}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v12

    .line 43
    :cond_12
    :goto_5
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "pointerCoords.size="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v3, Lcom/swmansion/gesturehandler/GestureHandler;->J:[Landroid/view/MotionEvent$PointerCoords;

    if-eqz v3, :cond_14

    array-length v3, v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", pointerProps.size="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v3, Lcom/swmansion/gesturehandler/GestureHandler;->I:[Landroid/view/MotionEvent$PointerProperties;

    if-nez v3, :cond_13

    invoke-static {v11}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v12

    :cond_13
    array-length v3, v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_14
    invoke-static {v10}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v12

    .line 44
    :cond_15
    invoke-static {v11}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v12
.end method

.method private final l(Lcom/swmansion/gesturehandler/GestureHandler$b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->s(Lcom/swmansion/gesturehandler/GestureHandler$b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method private final m(Lcom/swmansion/gesturehandler/GestureHandler$b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->m:Lcom/facebook/react/bridge/WritableArray;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->m:Lcom/facebook/react/bridge/WritableArray;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->m:Lcom/facebook/react/bridge/WritableArray;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->s(Lcom/swmansion/gesturehandler/GestureHandler$b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method private final p()V
    .locals 11

    const/4 v0, 0x4

    .line 1
    iput v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->n:I

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    .line 3
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->A()V

    .line 4
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, v0, v3

    add-int/lit8 v3, v3, 0x1

    if-nez v4, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0, v4}, Lcom/swmansion/gesturehandler/GestureHandler;->l(Lcom/swmansion/gesturehandler/GestureHandler$b;)V

    goto :goto_0

    .line 6
    :cond_1
    iput v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    .line 7
    iget-object v5, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x6

    const/4 v10, 0x0

    invoke-static/range {v5 .. v10}, Lkotlin/collections/f;->j([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 8
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->w()V

    return-void
.end method

.method private final s(Lcom/swmansion/gesturehandler/GestureHandler$b;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    .line 2
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler$b;->c()I

    move-result v1

    const-string v2, "id"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler$b;->d()F

    move-result v1

    invoke-static {v1}, Lcom/facebook/react/uimanager/o;->a(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "x"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 4
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler$b;->e()F

    move-result v1

    invoke-static {v1}, Lcom/facebook/react/uimanager/o;->a(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "y"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 5
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler$b;->a()F

    move-result v1

    invoke-static {v1}, Lcom/facebook/react/uimanager/o;->a(F)F

    move-result v1

    float-to-double v1, v1

    const-string v3, "absoluteX"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 6
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler$b;->b()F

    move-result p1

    invoke-static {p1}, Lcom/facebook/react/uimanager/o;->a(F)F

    move-result p1

    float-to-double v1, p1

    const-string p1, "absoluteY"

    invoke-interface {v0, p1, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0
.end method

.method private static final s0(Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 1

    const-string v0, "$this_applySelf"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    return-void
.end method

.method private final v(Landroid/view/MotionEvent;)V
    .locals 10

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->n:I

    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    .line 4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    sub-float/2addr v2, v3

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    sub-float/2addr v3, v4

    .line 6
    iget-object v8, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    new-instance v9, Lcom/swmansion/gesturehandler/GestureHandler$b;

    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v4

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v4

    .line 8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v5

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v6

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getX(I)F

    move-result v6

    add-float/2addr v6, v2

    iget-object v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    const/4 v7, 0x0

    aget v2, v2, v7

    int-to-float v2, v2

    sub-float/2addr v6, v2

    .line 10
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    add-float/2addr p1, v3

    iget-object v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    aget v2, v2, v0

    int-to-float v2, v2

    sub-float v7, p1, v2

    move-object v2, v9

    move v3, v1

    .line 11
    invoke-direct/range {v2 .. v7}, Lcom/swmansion/gesturehandler/GestureHandler$b;-><init>(IFFFF)V

    aput-object v9, v8, v1

    .line 12
    iget p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    add-int/2addr p1, v0

    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    .line 13
    iget-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    aget-object p1, p1, v1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->l(Lcom/swmansion/gesturehandler/GestureHandler$b;)V

    .line 14
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->A()V

    .line 15
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->w()V

    return-void
.end method

.method private final x(Landroid/view/MotionEvent;)V
    .locals 11

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->n:I

    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    sub-float/2addr v0, v1

    .line 4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    sub-float/2addr v1, v2

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v2

    const/4 v3, 0x0

    if-lez v2, :cond_6

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    add-int/lit8 v6, v4, 0x1

    .line 6
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v7

    .line 7
    iget-object v8, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    aget-object v7, v8, v7

    if-nez v7, :cond_0

    goto :goto_3

    .line 8
    :cond_0
    invoke-virtual {v7}, Lcom/swmansion/gesturehandler/GestureHandler$b;->d()F

    move-result v8

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v9

    const/4 v10, 0x1

    cmpg-float v8, v8, v9

    if-nez v8, :cond_1

    const/4 v8, 0x1

    goto :goto_1

    :cond_1
    const/4 v8, 0x0

    :goto_1
    if-eqz v8, :cond_3

    invoke-virtual {v7}, Lcom/swmansion/gesturehandler/GestureHandler$b;->e()F

    move-result v8

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    move-result v9

    cmpg-float v8, v8, v9

    if-nez v8, :cond_2

    const/4 v8, 0x1

    goto :goto_2

    :cond_2
    const/4 v8, 0x0

    :goto_2
    if-nez v8, :cond_4

    .line 9
    :cond_3
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v8

    invoke-virtual {v7, v8}, Lcom/swmansion/gesturehandler/GestureHandler$b;->h(F)V

    .line 10
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    move-result v8

    invoke-virtual {v7, v8}, Lcom/swmansion/gesturehandler/GestureHandler$b;->i(F)V

    .line 11
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v8

    add-float/2addr v8, v0

    iget-object v9, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    aget v9, v9, v3

    int-to-float v9, v9

    sub-float/2addr v8, v9

    invoke-virtual {v7, v8}, Lcom/swmansion/gesturehandler/GestureHandler$b;->f(F)V

    .line 12
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    move-result v4

    add-float/2addr v4, v1

    iget-object v8, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    aget v8, v8, v10

    int-to-float v8, v8

    sub-float/2addr v4, v8

    invoke-virtual {v7, v4}, Lcom/swmansion/gesturehandler/GestureHandler$b;->g(F)V

    .line 13
    invoke-direct {p0, v7}, Lcom/swmansion/gesturehandler/GestureHandler;->l(Lcom/swmansion/gesturehandler/GestureHandler$b;)V

    add-int/lit8 v5, v5, 0x1

    :cond_4
    :goto_3
    if-lt v6, v2, :cond_5

    move v3, v5

    goto :goto_4

    :cond_5
    move v4, v6

    goto :goto_0

    :cond_6
    :goto_4
    if-lez v3, :cond_7

    .line 14
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->A()V

    .line 15
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->w()V

    :cond_7
    return-void
.end method

.method private final y(Landroid/view/MotionEvent;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->A()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    const/4 v1, 0x3

    .line 3
    iput v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->n:I

    .line 4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    sub-float/2addr v2, v3

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    sub-float/2addr v3, v4

    .line 7
    iget-object v8, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    new-instance v9, Lcom/swmansion/gesturehandler/GestureHandler$b;

    .line 8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v4

    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    move-result v4

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v5

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    .line 10
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v6

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getX(I)F

    move-result v6

    add-float/2addr v6, v2

    iget-object v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    const/4 v7, 0x0

    aget v2, v2, v7

    int-to-float v2, v2

    sub-float/2addr v6, v2

    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    add-float/2addr p1, v3

    iget-object v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    const/4 v3, 0x1

    aget v2, v2, v3

    int-to-float v2, v2

    sub-float v7, p1, v2

    move-object v2, v9

    move v3, v1

    .line 12
    invoke-direct/range {v2 .. v7}, Lcom/swmansion/gesturehandler/GestureHandler$b;-><init>(IFFFF)V

    aput-object v9, v8, v1

    .line 13
    iget-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    aget-object p1, p1, v1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->l(Lcom/swmansion/gesturehandler/GestureHandler$b;)V

    .line 14
    iget-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    aput-object v0, p1, v1

    .line 15
    iget p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    .line 16
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->w()V

    return-void
.end method


# virtual methods
.method public final A0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->d:I

    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    if-eqz v0, :cond_0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->b0(I)V

    :cond_1
    return-void
.end method

.method public B0(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "handler"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-ne p1, p0, :cond_0

    return v0

    .line 1
    :cond_0
    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->C:Lcom/swmansion/gesturehandler/i;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v1, p0, p1}, Lcom/swmansion/gesturehandler/i;->a(Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v0

    :goto_0
    return v0
.end method

.method public C0(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "handler"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->C:Lcom/swmansion/gesturehandler/i;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    invoke-interface {v0, p0, p1}, Lcom/swmansion/gesturehandler/i;->b(Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result p1

    :goto_0
    return p1
.end method

.method public final D()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->k:I

    return v0
.end method

.method public D0(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "handler"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-ne p1, p0, :cond_0

    return v0

    .line 1
    :cond_0
    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->C:Lcom/swmansion/gesturehandler/i;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v1, p0, p1}, Lcom/swmansion/gesturehandler/i;->d(Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v0

    :goto_0
    return v0
.end method

.method public final E()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->D:I

    return v0
.end method

.method public final E0(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "handler"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-ne p1, p0, :cond_0

    return v0

    .line 1
    :cond_0
    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->C:Lcom/swmansion/gesturehandler/i;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v1, p0, p1}, Lcom/swmansion/gesturehandler/i;->c(Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v0

    :goto_0
    return v0
.end method

.method public final F()S
    .locals 1

    .line 1
    iget-short v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->s:S

    return v0
.end method

.method public final F0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v1, v0, p1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->C()I

    move-result v1

    aput v1, v0, p1

    .line 3
    iget p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    :cond_0
    return-void
.end method

.method public final G()F
    .locals 3

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->t:F

    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    const/4 v2, 0x0

    aget v1, v1, v2

    int-to-float v1, v1

    sub-float/2addr v0, v1

    return v0
.end method

.method public final G0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v1, v0, p1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    .line 2
    aput v2, v0, p1

    .line 3
    iget p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    add-int/2addr p1, v2

    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    :cond_0
    return-void
.end method

.method public final H()F
    .locals 3

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->u:F

    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    const/4 v2, 0x1

    aget v1, v1, v2

    int-to-float v1, v1

    sub-float/2addr v0, v1

    return v0
.end method

.method public final H0(Landroid/view/MotionEvent;)V
    .locals 2

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x6

    if-ne v0, v1, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_4

    .line 4
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->x(Landroid/view/MotionEvent;)V

    goto :goto_2

    .line 5
    :cond_2
    :goto_0
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->x(Landroid/view/MotionEvent;)V

    .line 6
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->y(Landroid/view/MotionEvent;)V

    goto :goto_2

    .line 7
    :cond_3
    :goto_1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->v(Landroid/view/MotionEvent;)V

    .line 8
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->x(Landroid/view/MotionEvent;)V

    :cond_4
    :goto_2
    return-void
.end method

.method public final I()F
    .locals 2

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->t:F

    iget v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->w:F

    sub-float/2addr v0, v1

    return v0
.end method

.method public final I0()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->j:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 2
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    if-eq v0, v1, :cond_0

    const/4 v2, 0x3

    if-eq v0, v2, :cond_0

    const/4 v2, 0x5

    if-eq v0, v2, :cond_0

    .line 3
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public final J()F
    .locals 2

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->u:F

    iget v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->x:F

    sub-float/2addr v0, v1

    return v0
.end method

.method public final K()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->q:Z

    return v0
.end method

.method public final L()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->z:I

    return v0
.end method

.method public final M()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->G:Z

    return v0
.end method

.method public final N()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    return v0
.end method

.method public final O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->d:I

    return v0
.end method

.method public final P()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->n:I

    return v0
.end method

.method public final Q()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    return v0
.end method

.method public final R()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->e:Landroid/view/View;

    return-object v0
.end method

.method public final T(Landroid/view/MotionEvent;)V
    .locals 5

    const-string v0, "origEvent"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->j:Z

    if-eqz v0, :cond_5

    .line 2
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    const/4 v1, 0x3

    if-eq v0, v1, :cond_5

    const/4 v1, 0x1

    if-eq v0, v1, :cond_5

    const/4 v2, 0x5

    if-eq v0, v2, :cond_5

    .line 3
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    if-ge v0, v1, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    :try_start_0
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->k(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v0
    :try_end_0
    .catch Lcom/swmansion/gesturehandler/GestureHandler$AdaptEventException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->g:F

    .line 6
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->h:F

    .line 7
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->z:I

    .line 8
    iget-object v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->e:Landroid/view/View;

    iget v3, p0, Lcom/swmansion/gesturehandler/GestureHandler;->g:F

    iget v4, p0, Lcom/swmansion/gesturehandler/GestureHandler;->h:F

    invoke-virtual {p0, v2, v3, v4}, Lcom/swmansion/gesturehandler/GestureHandler;->Z(Landroid/view/View;FF)Z

    move-result v2

    iput-boolean v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->i:Z

    .line 9
    iget-boolean v3, p0, Lcom/swmansion/gesturehandler/GestureHandler;->y:Z

    if-eqz v3, :cond_3

    if-nez v2, :cond_3

    .line 10
    iget p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    .line 11
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    goto :goto_0

    :cond_1
    const/4 v0, 0x2

    if-ne p1, v0, :cond_2

    .line 12
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    :cond_2
    :goto_0
    return-void

    .line 13
    :cond_3
    sget-object v2, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    invoke-virtual {v2, v0, v1}, Lcom/swmansion/gesturehandler/l;->a(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->t:F

    .line 14
    sget-object v2, Lcom/swmansion/gesturehandler/l;->a:Lcom/swmansion/gesturehandler/l;

    invoke-virtual {v2, v0, v1}, Lcom/swmansion/gesturehandler/l;->b(Landroid/view/MotionEvent;Z)F

    move-result v1

    iput v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->u:F

    .line 15
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawX()F

    move-result v1

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    sub-float/2addr v1, v2

    iput v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->w:F

    .line 16
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawY()F

    move-result v1

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    sub-float/2addr v1, v2

    iput v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->x:F

    .line 17
    invoke-virtual {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->e0(Landroid/view/MotionEvent;)V

    .line 18
    invoke-static {v0, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    .line 19
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    :cond_4
    return-void

    .line 20
    :catch_0
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->B()V

    :cond_5
    :goto_1
    return-void
.end method

.method public final U(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    const-string v0, "other"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    array-length v0, v0

    const/4 v1, -0x1

    add-int/2addr v0, v1

    const/4 v2, 0x0

    if-ltz v0, :cond_2

    const/4 v3, 0x0

    :goto_0
    add-int/lit8 v4, v3, 0x1

    .line 2
    iget-object v5, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v5, v5, v3

    if-eq v5, v1, :cond_0

    iget-object v5, p1, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    aget v3, v5, v3

    if-eq v3, v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-le v4, v0, :cond_1

    goto :goto_1

    :cond_1
    move v3, v4

    goto :goto_0

    :cond_2
    :goto_1
    return v2
.end method

.method public final V()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->E:Z

    return v0
.end method

.method public final W()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->F:Z

    return v0
.end method

.method public final X()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->j:Z

    return v0
.end method

.method public final Y()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->i:Z

    return v0
.end method

.method public final Z(Landroid/view/View;FF)Z
    .locals 12

    .line 1
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    .line 3
    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_8

    .line 4
    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    aget v1, v1, v4

    .line 5
    iget-object v5, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v5}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    aget v5, v5, v3

    .line 6
    iget-object v6, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v6}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v7, 0x2

    aget v6, v6, v7

    .line 7
    iget-object v7, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v7}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v8, 0x3

    aget v7, v7, v8

    .line 8
    sget-object v8, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v8, v1}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v8

    if-eqz v8, :cond_0

    sub-float v8, v2, v1

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    .line 9
    :goto_0
    sget-object v9, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v9, v5}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v9

    if-eqz v9, :cond_1

    sub-float/2addr v2, v5

    .line 10
    :cond_1
    sget-object v9, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v9, v6}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v9

    if-eqz v9, :cond_2

    add-float/2addr v0, v6

    .line 11
    :cond_2
    sget-object v9, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v9, v7}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v9

    if-eqz v9, :cond_3

    add-float/2addr p1, v7

    .line 12
    :cond_3
    iget-object v9, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v9}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v10, 0x4

    aget v9, v9, v10

    .line 13
    iget-object v10, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v10}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v11, 0x5

    aget v10, v10, v11

    .line 14
    sget-object v11, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v11, v9}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v11

    if-eqz v11, :cond_5

    .line 15
    sget-object v11, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v11, v1}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v1

    if-nez v1, :cond_4

    sub-float v1, v0, v9

    move v8, v1

    goto :goto_1

    .line 16
    :cond_4
    sget-object v1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v1, v6}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v1

    if-nez v1, :cond_5

    add-float/2addr v9, v8

    move v0, v9

    .line 17
    :cond_5
    :goto_1
    sget-object v1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v1, v10}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 18
    sget-object v1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v1, v5}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v1

    if-nez v1, :cond_6

    sub-float v2, p1, v10

    goto :goto_2

    .line 19
    :cond_6
    sget-object v1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v1, v7}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v1

    if-nez v1, :cond_7

    add-float p1, v2, v10

    :cond_7
    :goto_2
    move v1, v2

    move v2, v8

    goto :goto_3

    :cond_8
    const/4 v1, 0x0

    :goto_3
    cmpg-float v2, v2, p2

    if-gtz v2, :cond_9

    cmpg-float p2, p2, v0

    if-gtz p2, :cond_9

    const/4 p2, 0x1

    goto :goto_4

    :cond_9
    const/4 p2, 0x0

    :goto_4
    if-eqz p2, :cond_b

    cmpg-float p2, v1, p3

    if-gtz p2, :cond_a

    cmpg-float p1, p3, p1

    if-gtz p1, :cond_a

    const/4 p1, 0x1

    goto :goto_5

    :cond_a
    const/4 p1, 0x0

    :goto_5
    if-eqz p1, :cond_b

    goto :goto_6

    :cond_b
    const/4 v3, 0x0

    :goto_6
    return v3
.end method

.method protected d0()V
    .locals 0

    return-void
.end method

.method protected e0(Landroid/view/MotionEvent;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->b0(I)V

    return-void
.end method

.method protected f0()V
    .locals 0

    return-void
.end method

.method protected g0()V
    .locals 0

    return-void
.end method

.method protected h0(II)V
    .locals 0

    return-void
.end method

.method public final i()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->j(Z)V

    return-void
.end method

.method public final i0(Landroid/view/View;Lcom/swmansion/gesturehandler/j;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->e:Landroid/view/View;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->A:Lcom/swmansion/gesturehandler/j;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_4

    .line 2
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    const/4 v3, -0x1

    invoke-static {v0, v3}, Ljava/util/Arrays;->fill([II)V

    .line 3
    iput v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    .line 4
    iput v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    .line 5
    iput-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->e:Landroid/view/View;

    .line 6
    iput-object p2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->A:Lcom/swmansion/gesturehandler/j;

    const/4 p2, 0x0

    if-nez p1, :cond_1

    move-object p1, p2

    goto :goto_1

    .line 7
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    :goto_1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->S(Landroid/content/Context;)Landroid/view/Window;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p2

    :goto_2
    if-eqz p2, :cond_3

    .line 8
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 10
    iget-object p2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    iget v0, p1, Landroid/graphics/Rect;->left:I

    aput v0, p2, v2

    .line 11
    iget p1, p1, Landroid/graphics/Rect;->top:I

    aput p1, p2, v1

    goto :goto_3

    .line 12
    :cond_3
    iget-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->c:[I

    aput v2, p1, v2

    .line 13
    aput v2, p1, v1

    .line 14
    :goto_3
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->f0()V

    return-void

    .line 15
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already prepared or hasn\'t been reset"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public j(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->v:Z

    if-eqz v0, :cond_0

    if-eqz p1, :cond_2

    :cond_0
    iget p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    if-eqz p1, :cond_1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_2

    :cond_1
    const/4 p1, 0x4

    .line 2
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler;->b0(I)V

    :cond_2
    return-void
.end method

.method public final j0()V
    .locals 7

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->e:Landroid/view/View;

    .line 2
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->A:Lcom/swmansion/gesturehandler/j;

    .line 3
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->a:[I

    const/4 v1, -0x1

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->b:I

    .line 5
    iput v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->o:I

    .line 6
    iget-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->p:[Lcom/swmansion/gesturehandler/GestureHandler$b;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x6

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlin/collections/f;->j([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 7
    iput v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->n:I

    .line 8
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->g0()V

    return-void
.end method

.method public k0()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->q:Z

    .line 2
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->v:Z

    .line 3
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->y:Z

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->j:Z

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    return-void
.end method

.method public l0()V
    .locals 0

    return-void
.end method

.method protected final m0()Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TConcreteGestureHandlerT;"
        }
    .end annotation

    return-object p0
.end method

.method public final n()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    if-nez v0, :cond_0

    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->b0(I)V

    :cond_0
    return-void
.end method

.method public final n0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->k:I

    return-void
.end method

.method public final o()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    if-eqz v0, :cond_0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->d0()V

    const/4 v0, 0x3

    .line 3
    invoke-direct {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->b0(I)V

    :cond_1
    return-void
.end method

.method public final o0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->D:I

    return-void
.end method

.method public final p0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->E:Z

    return-void
.end method

.method public final q()Lcom/facebook/react/bridge/WritableArray;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->m:Lcom/facebook/react/bridge/WritableArray;

    const/4 v1, 0x0

    .line 2
    iput-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->m:Lcom/facebook/react/bridge/WritableArray;

    return-object v0
.end method

.method public final q0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->F:Z

    return-void
.end method

.method public final r()Lcom/facebook/react/bridge/WritableArray;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    const/4 v1, 0x0

    .line 2
    iput-object v1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    return-object v0
.end method

.method public final r0(Z)Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TConcreteGestureHandlerT;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->f(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/swmansion/gesturehandler/GestureHandler;

    .line 2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->X()Z

    move-result v0

    if-eq v0, p1, :cond_0

    .line 3
    new-instance v0, Lcom/swmansion/gesturehandler/b;

    invoke-direct {v0, p0}, Lcom/swmansion/gesturehandler/b;-><init>(Lcom/swmansion/gesturehandler/GestureHandler;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 4
    :cond_0
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->j:Z

    return-object p0
.end method

.method public t(Landroid/view/MotionEvent;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->B:Lcom/swmansion/gesturehandler/p;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->m0()Lcom/swmansion/gesturehandler/GestureHandler;

    invoke-interface {v0, p0, p1}, Lcom/swmansion/gesturehandler/p;->c(Lcom/swmansion/gesturehandler/GestureHandler;Landroid/view/MotionEvent;)V

    :goto_0
    return-void
.end method

.method public final t0(FFFFFF)Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFFFFF)TConcreteGestureHandlerT;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->f(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/swmansion/gesturehandler/GestureHandler;

    .line 2
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    if-nez v0, :cond_0

    const/4 v0, 0x6

    new-array v0, v0, [F

    .line 3
    iput-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v1, 0x0

    aput p1, v0, v1

    .line 5
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v2, 0x1

    aput p2, v0, v2

    .line 6
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v3, 0x2

    aput p3, v0, v3

    .line 7
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v3, 0x3

    aput p4, v0, v3

    .line 8
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v3, 0x4

    aput p5, v0, v3

    .line 9
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->r:[F

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const/4 v3, 0x5

    aput p6, v0, v3

    .line 10
    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v0, p5}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v0, p1}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v0, p3}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_c

    .line 11
    sget-object v0, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {v0, p5}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p5

    if-eqz p5, :cond_4

    sget-object p5, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p5, p1}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-nez p1, :cond_4

    sget-object p1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p1, p3}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    goto :goto_3

    :cond_4
    :goto_2
    const/4 p1, 0x1

    :goto_3
    if-eqz p1, :cond_b

    .line 12
    sget-object p1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p1, p6}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-eqz p1, :cond_6

    sget-object p1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p1, p4}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-eqz p1, :cond_6

    sget-object p1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p1, p2}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_4

    :cond_5
    const/4 p1, 0x0

    goto :goto_5

    :cond_6
    :goto_4
    const/4 p1, 0x1

    :goto_5
    if-eqz p1, :cond_a

    .line 13
    sget-object p1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p1, p6}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-eqz p1, :cond_7

    sget-object p1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p1, p4}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-nez p1, :cond_7

    sget-object p1, Lcom/swmansion/gesturehandler/GestureHandler;->H:Lcom/swmansion/gesturehandler/GestureHandler$a;

    invoke-static {p1, p2}, Lcom/swmansion/gesturehandler/GestureHandler$a;->a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z

    move-result p1

    if-eqz p1, :cond_8

    :cond_7
    const/4 v1, 0x1

    :cond_8
    if-eqz v1, :cond_9

    return-object p0

    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "When height is set one of top or bottom pads need to be defined"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 14
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot have all of top, bottom and height defined"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "When width is set one of left or right pads need to be defined"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot have all of left, right and width defined"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->e:Landroid/view/View;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    .line 2
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "@["

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/swmansion/gesturehandler/GestureHandler;->d:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "]:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->B:Lcom/swmansion/gesturehandler/p;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->m0()Lcom/swmansion/gesturehandler/GestureHandler;

    invoke-interface {v0, p0, p1, p2}, Lcom/swmansion/gesturehandler/p;->b(Lcom/swmansion/gesturehandler/GestureHandler;II)V

    :goto_0
    return-void
.end method

.method public final u0(Lcom/swmansion/gesturehandler/i;)Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/i;",
            ")TConcreteGestureHandlerT;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->f(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/swmansion/gesturehandler/GestureHandler;

    .line 2
    iput-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->C:Lcom/swmansion/gesturehandler/i;

    return-object p0
.end method

.method public final v0(Z)Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TConcreteGestureHandlerT;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->f(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/swmansion/gesturehandler/GestureHandler;

    .line 2
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->v:Z

    return-object p0
.end method

.method public w()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->l:Lcom/facebook/react/bridge/WritableArray;

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->B:Lcom/swmansion/gesturehandler/p;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->m0()Lcom/swmansion/gesturehandler/GestureHandler;

    invoke-interface {v0, p0}, Lcom/swmansion/gesturehandler/p;->a(Lcom/swmansion/gesturehandler/GestureHandler;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final w0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->q:Z

    return-void
.end method

.method public final x0(Lcom/swmansion/gesturehandler/p;)Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/p;",
            ")",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->B:Lcom/swmansion/gesturehandler/p;

    return-object p0
.end method

.method public final y0(Z)Lcom/swmansion/gesturehandler/GestureHandler;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TConcreteGestureHandlerT;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->f(Lcom/swmansion/gesturehandler/GestureHandler;)Lcom/swmansion/gesturehandler/GestureHandler;

    .line 2
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->y:Z

    return-object p0
.end method

.method public final z()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/GestureHandler;->f:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->b0(I)V

    :cond_1
    return-void
.end method

.method public final z0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/GestureHandler;->G:Z

    return-void
.end method
