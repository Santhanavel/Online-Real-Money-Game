.class public final Lcom/swmansion/gesturehandler/GestureHandler$a;
.super Ljava/lang/Object;
.source "GestureHandler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/swmansion/gesturehandler/GestureHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Lcom/swmansion/gesturehandler/GestureHandler$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lcom/swmansion/gesturehandler/GestureHandler$a;F)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler$a;->c(F)Z

    move-result p0

    return p0
.end method

.method public static final synthetic b(Lcom/swmansion/gesturehandler/GestureHandler$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/GestureHandler$a;->d(I)V

    return-void
.end method

.method private final c(F)Z
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method private final d(I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/swmansion/gesturehandler/GestureHandler;->c()[Landroid/view/MotionEvent$PointerProperties;

    move-result-object v0

    if-nez v0, :cond_0

    const/16 v0, 0xc

    new-array v1, v0, [Landroid/view/MotionEvent$PointerProperties;

    .line 2
    invoke-static {v1}, Lcom/swmansion/gesturehandler/GestureHandler;->h([Landroid/view/MotionEvent$PointerProperties;)V

    new-array v0, v0, [Landroid/view/MotionEvent$PointerCoords;

    .line 3
    invoke-static {v0}, Lcom/swmansion/gesturehandler/GestureHandler;->g([Landroid/view/MotionEvent$PointerCoords;)V

    :cond_0
    :goto_0
    if-lez p1, :cond_4

    .line 4
    invoke-static {}, Lcom/swmansion/gesturehandler/GestureHandler;->c()[Landroid/view/MotionEvent$PointerProperties;

    move-result-object v0

    const-string v1, "pointerProps"

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    add-int/lit8 v3, p1, -0x1

    aget-object v0, v0, v3

    if-nez v0, :cond_4

    .line 5
    invoke-static {}, Lcom/swmansion/gesturehandler/GestureHandler;->c()[Landroid/view/MotionEvent$PointerProperties;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Landroid/view/MotionEvent$PointerProperties;

    invoke-direct {v1}, Landroid/view/MotionEvent$PointerProperties;-><init>()V

    aput-object v1, v0, v3

    .line 6
    invoke-static {}, Lcom/swmansion/gesturehandler/GestureHandler;->b()[Landroid/view/MotionEvent$PointerCoords;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Landroid/view/MotionEvent$PointerCoords;

    invoke-direct {v1}, Landroid/view/MotionEvent$PointerCoords;-><init>()V

    aput-object v1, v0, v3

    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_1
    const-string p1, "pointerCoords"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2

    .line 7
    :cond_2
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2

    .line 8
    :cond_3
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2

    :cond_4
    return-void
.end method
