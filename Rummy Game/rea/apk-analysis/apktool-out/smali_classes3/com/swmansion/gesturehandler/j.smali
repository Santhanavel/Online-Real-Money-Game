.class public final Lcom/swmansion/gesturehandler/j;
.super Ljava/lang/Object;
.source "GestureHandlerOrchestrator.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/gesturehandler/j$a;,
        Lcom/swmansion/gesturehandler/j$b;
    }
.end annotation


# static fields
.field public static final o:Lcom/swmansion/gesturehandler/j$a;

.field private static final p:Landroid/graphics/PointF;

.field private static final q:[F

.field private static final r:Landroid/graphics/Matrix;

.field private static final s:[F

.field private static final t:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;>;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Landroid/view/ViewGroup;

.field private final b:Lcom/swmansion/gesturehandler/k;

.field private final c:Lcom/swmansion/gesturehandler/y;

.field private d:F

.field private final e:[Lcom/swmansion/gesturehandler/GestureHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;"
        }
    .end annotation
.end field

.field private final f:[Lcom/swmansion/gesturehandler/GestureHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;"
        }
    .end annotation
.end field

.field private final g:[Lcom/swmansion/gesturehandler/GestureHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;"
        }
    .end annotation
.end field

.field private final h:[Lcom/swmansion/gesturehandler/GestureHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;"
        }
    .end annotation
.end field

.field private i:I

.field private j:I

.field private k:Z

.field private l:I

.field private m:Z

.field private n:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/swmansion/gesturehandler/j$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/swmansion/gesturehandler/j$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    .line 1
    new-instance v0, Landroid/graphics/PointF;

    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    sput-object v0, Lcom/swmansion/gesturehandler/j;->p:Landroid/graphics/PointF;

    const/4 v0, 0x2

    new-array v1, v0, [F

    .line 2
    sput-object v1, Lcom/swmansion/gesturehandler/j;->q:[F

    .line 3
    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    sput-object v1, Lcom/swmansion/gesturehandler/j;->r:Landroid/graphics/Matrix;

    new-array v0, v0, [F

    .line 4
    sput-object v0, Lcom/swmansion/gesturehandler/j;->s:[F

    .line 5
    sget-object v0, Lcom/swmansion/gesturehandler/c;->a:Lcom/swmansion/gesturehandler/c;

    sput-object v0, Lcom/swmansion/gesturehandler/j;->t:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup;Lcom/swmansion/gesturehandler/k;Lcom/swmansion/gesturehandler/y;)V
    .locals 1

    const-string v0, "wrapperView"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handlerRegistry"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfigHelper"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/swmansion/gesturehandler/j;->a:Landroid/view/ViewGroup;

    .line 3
    iput-object p2, p0, Lcom/swmansion/gesturehandler/j;->b:Lcom/swmansion/gesturehandler/k;

    .line 4
    iput-object p3, p0, Lcom/swmansion/gesturehandler/j;->c:Lcom/swmansion/gesturehandler/y;

    const/16 p1, 0x14

    new-array p2, p1, [Lcom/swmansion/gesturehandler/GestureHandler;

    .line 5
    iput-object p2, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    new-array p2, p1, [Lcom/swmansion/gesturehandler/GestureHandler;

    .line 6
    iput-object p2, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    new-array p2, p1, [Lcom/swmansion/gesturehandler/GestureHandler;

    .line 7
    iput-object p2, p0, Lcom/swmansion/gesturehandler/j;->g:[Lcom/swmansion/gesturehandler/GestureHandler;

    new-array p1, p1, [Lcom/swmansion/gesturehandler/GestureHandler;

    .line 8
    iput-object p1, p0, Lcom/swmansion/gesturehandler/j;->h:[Lcom/swmansion/gesturehandler/GestureHandler;

    return-void
.end method

.method private final A(Landroid/view/View;[FI)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->c:Lcom/swmansion/gesturehandler/y;

    invoke-interface {v0, p1}, Lcom/swmansion/gesturehandler/y;->a(Landroid/view/View;)Lcom/swmansion/gesturehandler/PointerEventsConfig;

    move-result-object v0

    sget-object v1, Lcom/swmansion/gesturehandler/j$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_4

    const/4 v3, 0x2

    if-eq v0, v3, :cond_3

    const/4 v3, 0x3

    if-eq v0, v3, :cond_2

    const/4 v3, 0x4

    if-ne v0, v3, :cond_1

    .line 2
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    .line 3
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-direct {p0, v0, p2, p3}, Lcom/swmansion/gesturehandler/j;->m(Landroid/view/ViewGroup;[FI)Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    invoke-direct {p0, p1, p2, p3}, Lcom/swmansion/gesturehandler/j;->x(Landroid/view/View;[FI)Z

    move-result p3

    if-nez p3, :cond_5

    if-nez v0, :cond_5

    .line 5
    sget-object p3, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-static {p3, p1, p2}, Lcom/swmansion/gesturehandler/j$a;->e(Lcom/swmansion/gesturehandler/j$a;Landroid/view/View;[F)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 6
    :cond_2
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_4

    .line 7
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-direct {p0, v0, p2, p3}, Lcom/swmansion/gesturehandler/j;->m(Landroid/view/ViewGroup;[FI)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 8
    invoke-direct {p0, p1, p2, p3}, Lcom/swmansion/gesturehandler/j;->x(Landroid/view/View;[FI)Z

    goto :goto_1

    .line 9
    :cond_3
    invoke-direct {p0, p1, p2, p3}, Lcom/swmansion/gesturehandler/j;->x(Landroid/view/View;[FI)Z

    move-result p3

    if-nez p3, :cond_5

    .line 10
    sget-object p3, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-static {p3, p1, p2}, Lcom/swmansion/gesturehandler/j$a;->e(Lcom/swmansion/gesturehandler/j$a;Landroid/view/View;[F)Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_1

    :cond_4
    const/4 v1, 0x0

    :cond_5
    :goto_1
    return v1
.end method

.method private final B(Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/j;->o(Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/j;->c(Lcom/swmansion/gesturehandler/GestureHandler;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/j;->t(Lcom/swmansion/gesturehandler/GestureHandler;)V

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->q0(Z)V

    :goto_0
    return-void
.end method

.method public static final synthetic a()Landroid/graphics/Matrix;
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/gesturehandler/j;->r:Landroid/graphics/Matrix;

    return-object v0
.end method

.method public static final synthetic b()[F
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/gesturehandler/j;->q:[F

    return-object v0
.end method

.method private final c(Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->j:I

    const/4 v1, 0x0

    if-lez v0, :cond_2

    const/4 v2, 0x0

    :goto_0
    add-int/lit8 v3, v2, 0x1

    .line 2
    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v2, v4, v2

    if-ne v2, p1, :cond_0

    return-void

    :cond_0
    if-lt v3, v0, :cond_1

    goto :goto_1

    :cond_1
    move v2, v3

    goto :goto_0

    .line 3
    :cond_2
    :goto_1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->j:I

    iget-object v2, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    array-length v2, v2

    const/4 v3, 0x1

    if-ge v0, v2, :cond_3

    const/4 v1, 0x1

    :cond_3
    if-eqz v1, :cond_4

    .line 4
    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    iget v1, p0, Lcom/swmansion/gesturehandler/j;->j:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/swmansion/gesturehandler/j;->j:I

    aput-object p1, v0, v1

    .line 5
    invoke-virtual {p1, v3}, Lcom/swmansion/gesturehandler/GestureHandler;->q0(Z)V

    .line 6
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->n:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lcom/swmansion/gesturehandler/j;->n:I

    invoke-virtual {p1, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->o0(I)V

    return-void

    .line 7
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Too many recognizers"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final d(Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    move-result p1

    iget v0, p0, Lcom/swmansion/gesturehandler/j;->d:F

    cmpl-float p1, p1, v0

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private final e()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->j:I

    add-int/lit8 v0, v0, -0x1

    if-ltz v0, :cond_1

    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 2
    iget-object v2, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v0, v2, v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    if-gez v1, :cond_0

    goto :goto_1

    :cond_0
    move v0, v1

    goto :goto_0

    .line 3
    :cond_1
    :goto_1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->i:I

    const/4 v1, 0x0

    if-lez v0, :cond_3

    :goto_2
    add-int/lit8 v2, v1, 0x1

    .line 4
    iget-object v3, p0, Lcom/swmansion/gesturehandler/j;->g:[Lcom/swmansion/gesturehandler/GestureHandler;

    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v4, v4, v1

    aput-object v4, v3, v1

    if-lt v2, v0, :cond_2

    goto :goto_3

    :cond_2
    move v1, v2

    goto :goto_2

    :cond_3
    :goto_3
    add-int/lit8 v0, v0, -0x1

    if-ltz v0, :cond_5

    :goto_4
    add-int/lit8 v1, v0, -0x1

    .line 5
    iget-object v2, p0, Lcom/swmansion/gesturehandler/j;->g:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v0, v2, v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    if-gez v1, :cond_4

    goto :goto_5

    :cond_4
    move v0, v1

    goto :goto_4

    :cond_5
    :goto_5
    return-void
.end method

.method private final f()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    iget v1, p0, Lcom/swmansion/gesturehandler/j;->j:I

    const/4 v2, 0x0

    if-lez v1, :cond_2

    const/4 v3, 0x0

    :goto_0
    add-int/lit8 v4, v2, 0x1

    .line 2
    aget-object v5, v0, v2

    .line 3
    invoke-static {v5}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v5}, Lcom/swmansion/gesturehandler/GestureHandler;->W()Z

    move-result v5

    if-eqz v5, :cond_0

    add-int/lit8 v5, v3, 0x1

    .line 4
    aget-object v2, v0, v2

    aput-object v2, v0, v3

    move v3, v5

    :cond_0
    if-lt v4, v1, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    move v2, v4

    goto :goto_0

    .line 5
    :cond_2
    :goto_1
    iput v2, p0, Lcom/swmansion/gesturehandler/j;->j:I

    return-void
.end method

.method private final g()V
    .locals 8

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->i:I

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-ltz v0, :cond_2

    :goto_0
    add-int/lit8 v4, v0, -0x1

    .line 2
    iget-object v5, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v5, v5, v0

    invoke-static {v5}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 3
    sget-object v6, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-virtual {v5}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v7

    invoke-static {v6, v7}, Lcom/swmansion/gesturehandler/j$a;->a(Lcom/swmansion/gesturehandler/j$a;I)Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-virtual {v5}, Lcom/swmansion/gesturehandler/GestureHandler;->W()Z

    move-result v6

    if-nez v6, :cond_0

    .line 4
    iget-object v3, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    const/4 v6, 0x0

    aput-object v6, v3, v0

    .line 5
    invoke-virtual {v5}, Lcom/swmansion/gesturehandler/GestureHandler;->j0()V

    .line 6
    invoke-virtual {v5, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->p0(Z)V

    .line 7
    invoke-virtual {v5, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->q0(Z)V

    const v0, 0x7fffffff

    .line 8
    invoke-virtual {v5, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->o0(I)V

    const/4 v3, 0x1

    :cond_0
    if-gez v4, :cond_1

    goto :goto_1

    :cond_1
    move v0, v4

    goto :goto_0

    :cond_2
    :goto_1
    if-eqz v3, :cond_7

    .line 9
    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    iget v3, p0, Lcom/swmansion/gesturehandler/j;->i:I

    if-lez v3, :cond_6

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_2
    add-int/lit8 v6, v4, 0x1

    .line 10
    aget-object v7, v0, v4

    if-eqz v7, :cond_3

    const/4 v7, 0x1

    goto :goto_3

    :cond_3
    const/4 v7, 0x0

    :goto_3
    if-eqz v7, :cond_4

    add-int/lit8 v7, v5, 0x1

    .line 11
    aget-object v4, v0, v4

    aput-object v4, v0, v5

    move v5, v7

    :cond_4
    if-lt v6, v3, :cond_5

    goto :goto_4

    :cond_5
    move v4, v6

    goto :goto_2

    :cond_6
    const/4 v5, 0x0

    .line 12
    :goto_4
    iput v5, p0, Lcom/swmansion/gesturehandler/j;->i:I

    .line 13
    :cond_7
    iput-boolean v2, p0, Lcom/swmansion/gesturehandler/j;->m:Z

    return-void
.end method

.method private final h(Lcom/swmansion/gesturehandler/GestureHandler;Landroid/view/MotionEvent;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;",
            "Landroid/view/MotionEvent;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/swmansion/gesturehandler/j;->q(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    return-void

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->I0()Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    .line 4
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    .line 5
    sget-object v1, Lcom/swmansion/gesturehandler/j;->s:[F

    .line 6
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->R()Landroid/view/View;

    move-result-object v2

    invoke-direct {p0, v2, p2, v1}, Lcom/swmansion/gesturehandler/j;->k(Landroid/view/View;Landroid/view/MotionEvent;[F)V

    .line 7
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    .line 8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    const/4 v4, 0x0

    .line 9
    aget v5, v1, v4

    const/4 v6, 0x1

    aget v1, v1, v6

    invoke-virtual {p2, v5, v1}, Landroid/view/MotionEvent;->setLocation(FF)V

    .line 10
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->K()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    if-eqz v1, :cond_2

    .line 11
    invoke-virtual {p1, p2}, Lcom/swmansion/gesturehandler/GestureHandler;->H0(Landroid/view/MotionEvent;)V

    .line 12
    :cond_2
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->W()Z

    move-result v1

    if-eqz v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_9

    .line 13
    :cond_3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v1

    if-nez v1, :cond_4

    const/4 v1, 0x1

    goto :goto_0

    :cond_4
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-virtual {p1, p2}, Lcom/swmansion/gesturehandler/GestureHandler;->T(Landroid/view/MotionEvent;)V

    .line 15
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->V()Z

    move-result v5

    if-eqz v5, :cond_6

    .line 16
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->M()Z

    move-result v5

    if-eqz v5, :cond_5

    .line 17
    invoke-virtual {p1, v4}, Lcom/swmansion/gesturehandler/GestureHandler;->z0(Z)V

    .line 18
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->l0()V

    .line 19
    :cond_5
    invoke-virtual {p1, p2}, Lcom/swmansion/gesturehandler/GestureHandler;->t(Landroid/view/MotionEvent;)V

    .line 20
    :cond_6
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->K()Z

    move-result v4

    if-eqz v4, :cond_7

    if-eqz v1, :cond_7

    .line 21
    invoke-virtual {p1, p2}, Lcom/swmansion/gesturehandler/GestureHandler;->H0(Landroid/view/MotionEvent;)V

    :cond_7
    if-eq v0, v6, :cond_8

    const/4 v1, 0x6

    if-eq v0, v1, :cond_8

    goto :goto_1

    .line 22
    :cond_8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {p2, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v0

    .line 23
    invoke-virtual {p1, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->G0(I)V

    .line 24
    :cond_9
    :goto_1
    invoke-virtual {p2, v2, v3}, Landroid/view/MotionEvent;->setLocation(FF)V

    return-void
.end method

.method private final i(Landroid/view/MotionEvent;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->i:I

    .line 2
    iget-object v1, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    iget-object v2, p0, Lcom/swmansion/gesturehandler/j;->g:[Lcom/swmansion/gesturehandler/GestureHandler;

    const/4 v3, 0x0

    invoke-static {v1, v2, v3, v3, v0}, Lkotlin/collections/f;->d([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Lcom/swmansion/gesturehandler/j;->g:[Lcom/swmansion/gesturehandler/GestureHandler;

    sget-object v2, Lcom/swmansion/gesturehandler/j;->t:Ljava/util/Comparator;

    invoke-static {v1, v2, v3, v0}, Lkotlin/collections/f;->l([Ljava/lang/Object;Ljava/util/Comparator;II)V

    if-lez v0, :cond_1

    :goto_0
    add-int/lit8 v1, v3, 0x1

    .line 4
    iget-object v2, p0, Lcom/swmansion/gesturehandler/j;->g:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v2, v2, v3

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {p0, v2, p1}, Lcom/swmansion/gesturehandler/j;->h(Lcom/swmansion/gesturehandler/GestureHandler;Landroid/view/MotionEvent;)V

    if-lt v1, v0, :cond_0

    goto :goto_1

    :cond_0
    move v3, v1

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method private final j(Landroid/view/View;[FI)Z
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-eqz v0, :cond_4

    .line 2
    instance-of v3, v0, Landroid/view/ViewGroup;

    if-eqz v3, :cond_3

    .line 3
    move-object v3, v0

    check-cast v3, Landroid/view/ViewGroup;

    .line 4
    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->b:Lcom/swmansion/gesturehandler/k;

    move-object v5, v0

    check-cast v5, Landroid/view/View;

    invoke-interface {v4, v5}, Lcom/swmansion/gesturehandler/k;->a(Landroid/view/View;)Ljava/util/ArrayList;

    move-result-object v4

    if-nez v4, :cond_0

    goto :goto_2

    .line 5
    :cond_0
    monitor-enter v4

    .line 6
    :try_start_0
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v6, 0x1

    :cond_1
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/swmansion/gesturehandler/GestureHandler;

    .line 7
    invoke-virtual {v7}, Lcom/swmansion/gesturehandler/GestureHandler;->X()Z

    move-result v8

    if-eqz v8, :cond_1

    aget v8, p2, v1

    aget v9, p2, v6

    invoke-virtual {v7, p1, v8, v9}, Lcom/swmansion/gesturehandler/GestureHandler;->Z(Landroid/view/View;FF)Z

    move-result v8

    if-eqz v8, :cond_1

    const-string v2, "handler"

    .line 8
    invoke-static {v7, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v7, v3}, Lcom/swmansion/gesturehandler/j;->w(Lcom/swmansion/gesturehandler/GestureHandler;Landroid/view/View;)V

    .line 9
    invoke-virtual {v7, p3}, Lcom/swmansion/gesturehandler/GestureHandler;->F0(I)V

    const/4 v2, 0x1

    goto :goto_1

    .line 10
    :cond_2
    sget-object v3, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit v4

    goto :goto_2

    :catchall_0
    move-exception p1

    monitor-exit v4

    throw p1

    .line 12
    :cond_3
    :goto_2
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_4
    return v2
.end method

.method private final k(Landroid/view/View;Landroid/view/MotionEvent;[F)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->a:Landroid/view/ViewGroup;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne p1, v0, :cond_0

    .line 2
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    aput p1, p3, v2

    .line 3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    aput p1, p3, v1

    return-void

    :cond_0
    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_2

    move-object v6, v0

    check-cast v6, Landroid/view/ViewGroup;

    .line 6
    invoke-direct {p0, v6, p2, p3}, Lcom/swmansion/gesturehandler/j;->k(Landroid/view/View;Landroid/view/MotionEvent;[F)V

    .line 7
    sget-object p2, Lcom/swmansion/gesturehandler/j;->p:Landroid/graphics/PointF;

    .line 8
    sget-object v3, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    aget v4, p3, v2

    aget v5, p3, v1

    move-object v7, p1

    move-object v8, p2

    invoke-static/range {v3 .. v8}, Lcom/swmansion/gesturehandler/j$a;->f(Lcom/swmansion/gesturehandler/j$a;FFLandroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/PointF;)V

    .line 9
    iget p1, p2, Landroid/graphics/PointF;->x:F

    aput p1, p3, v2

    .line 10
    iget p1, p2, Landroid/graphics/PointF;->y:F

    aput p1, p3, v1

    return-void

    .line 11
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 12
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Parent is null? View is no longer in the tree"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final l(Landroid/view/MotionEvent;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    .line 3
    sget-object v2, Lcom/swmansion/gesturehandler/j;->s:[F

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    move-result v3

    const/4 v4, 0x0

    aput v3, v2, v4

    .line 4
    sget-object v2, Lcom/swmansion/gesturehandler/j;->s:[F

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    const/4 v0, 0x1

    aput p1, v2, v0

    .line 5
    iget-object p1, p0, Lcom/swmansion/gesturehandler/j;->a:Landroid/view/ViewGroup;

    sget-object v0, Lcom/swmansion/gesturehandler/j;->s:[F

    invoke-direct {p0, p1, v0, v1}, Lcom/swmansion/gesturehandler/j;->A(Landroid/view/View;[FI)Z

    .line 6
    iget-object p1, p0, Lcom/swmansion/gesturehandler/j;->a:Landroid/view/ViewGroup;

    sget-object v0, Lcom/swmansion/gesturehandler/j;->s:[F

    invoke-direct {p0, p1, v0, v1}, Lcom/swmansion/gesturehandler/j;->m(Landroid/view/ViewGroup;[FI)Z

    return-void
.end method

.method private final m(Landroid/view/ViewGroup;[FI)Z
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    if-ltz v0, :cond_4

    :goto_0
    add-int/lit8 v3, v0, -0x1

    .line 2
    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->c:Lcom/swmansion/gesturehandler/y;

    invoke-interface {v4, p1, v0}, Lcom/swmansion/gesturehandler/y;->c(Landroid/view/ViewGroup;I)Landroid/view/View;

    move-result-object v0

    .line 3
    invoke-direct {p0, v0}, Lcom/swmansion/gesturehandler/j;->d(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 4
    sget-object v4, Lcom/swmansion/gesturehandler/j;->p:Landroid/graphics/PointF;

    .line 5
    sget-object v5, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    aget v6, p2, v2

    aget v7, p2, v1

    move-object v8, p1

    move-object v9, v0

    move-object v10, v4

    invoke-static/range {v5 .. v10}, Lcom/swmansion/gesturehandler/j$a;->f(Lcom/swmansion/gesturehandler/j$a;FFLandroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/PointF;)V

    .line 6
    aget v5, p2, v2

    .line 7
    aget v6, p2, v1

    .line 8
    iget v7, v4, Landroid/graphics/PointF;->x:F

    aput v7, p2, v2

    .line 9
    iget v4, v4, Landroid/graphics/PointF;->y:F

    aput v4, p2, v1

    .line 10
    invoke-direct {p0, v0}, Lcom/swmansion/gesturehandler/j;->p(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_1

    sget-object v4, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    aget v7, p2, v2

    aget v8, p2, v1

    invoke-static {v4, v7, v8, v0}, Lcom/swmansion/gesturehandler/j$a;->b(Lcom/swmansion/gesturehandler/j$a;FFLandroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_2

    .line 11
    :cond_1
    :goto_1
    invoke-direct {p0, v0, p2, p3}, Lcom/swmansion/gesturehandler/j;->A(Landroid/view/View;[FI)Z

    move-result v0

    .line 12
    :goto_2
    aput v5, p2, v2

    .line 13
    aput v6, p2, v1

    if-eqz v0, :cond_2

    return v1

    :cond_2
    if-gez v3, :cond_3

    goto :goto_3

    :cond_3
    move v0, v3

    goto :goto_0

    :cond_4
    :goto_3
    return v2
.end method

.method private static final n(Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->V()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, -0x1

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->V()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->W()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->W()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 2
    :cond_1
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->E()I

    move-result p1

    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->E()I

    move-result p0

    sub-int/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Integer;->signum(I)I

    move-result v1

    goto :goto_1

    .line 3
    :cond_2
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->V()Z

    move-result v0

    if-eqz v0, :cond_3

    :goto_0
    const/4 v1, -0x1

    goto :goto_1

    .line 4
    :cond_3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->V()Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_1

    .line 5
    :cond_4
    invoke-virtual {p0}, Lcom/swmansion/gesturehandler/GestureHandler;->W()Z

    move-result p0

    if-eqz p0, :cond_5

    goto :goto_0

    .line 6
    :cond_5
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->W()Z

    move-result p0

    if-eqz p0, :cond_6

    goto :goto_1

    :cond_6
    const/4 v1, 0x0

    :goto_1
    return v1
.end method

.method private final o(Lcom/swmansion/gesturehandler/GestureHandler;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->i:I

    const/4 v1, 0x0

    if-lez v0, :cond_2

    const/4 v2, 0x0

    :goto_0
    add-int/lit8 v3, v2, 0x1

    .line 2
    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v2, v4, v2

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 3
    sget-object v4, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-virtual {v2}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v5

    invoke-static {v4, v5}, Lcom/swmansion/gesturehandler/j$a;->a(Lcom/swmansion/gesturehandler/j$a;I)Z

    move-result v4

    if-nez v4, :cond_0

    sget-object v4, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-static {v4, p1, v2}, Lcom/swmansion/gesturehandler/j$a;->d(Lcom/swmansion/gesturehandler/j$a;Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-lt v3, v0, :cond_1

    goto :goto_1

    :cond_1
    move v2, v3

    goto :goto_0

    :cond_2
    :goto_1
    return v1
.end method

.method private final p(Landroid/view/View;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->c:Lcom/swmansion/gesturehandler/y;

    check-cast p1, Landroid/view/ViewGroup;

    invoke-interface {v0, p1}, Lcom/swmansion/gesturehandler/y;->b(Landroid/view/ViewGroup;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method private final q(Landroid/view/View;)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    .line 1
    :cond_0
    iget-object v1, p0, Lcom/swmansion/gesturehandler/j;->a:Landroid/view/ViewGroup;

    const/4 v2, 0x1

    if-ne p1, v1, :cond_1

    return v2

    .line 2
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_2

    .line 3
    iget-object v1, p0, Lcom/swmansion/gesturehandler/j;->a:Landroid/view/ViewGroup;

    if-eq p1, v1, :cond_2

    .line 4
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_2
    iget-object v1, p0, Lcom/swmansion/gesturehandler/j;->a:Landroid/view/ViewGroup;

    if-ne p1, v1, :cond_3

    const/4 v0, 0x1

    :cond_3
    return v0
.end method

.method private final r(Landroid/view/View;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    .line 2
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v2

    .line 3
    sget-object v3, Lcom/swmansion/gesturehandler/j;->q:[F

    const/4 v4, 0x0

    .line 4
    aput v4, v3, v1

    const/4 v5, 0x1

    .line 5
    aput v4, v3, v5

    .line 6
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 7
    aget v2, v3, v1

    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v6

    int-to-float v6, v6

    add-float/2addr v2, v6

    .line 8
    aget v3, v3, v5

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v6

    int-to-float v6, v6

    add-float/2addr v3, v6

    cmpg-float v6, v2, v4

    if-ltz v6, :cond_2

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v6

    int-to-float v6, v6

    add-float/2addr v2, v6

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getWidth()I

    move-result v6

    int-to-float v6, v6

    cmpl-float v2, v2, v6

    if-gtz v2, :cond_2

    cmpg-float v2, v3, v4

    if-ltz v2, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    add-float/2addr v3, p1

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getHeight()I

    move-result p1

    int-to-float p1, p1

    cmpl-float p1, v3, p1

    if-lez p1, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    return v1
.end method

.method public static synthetic s(Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)I
    .locals 0

    invoke-static {p0, p1}, Lcom/swmansion/gesturehandler/j;->n(Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)I

    move-result p0

    return p0
.end method

.method private final t(Lcom/swmansion/gesturehandler/GestureHandler;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->N()I

    move-result v0

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p1, v1}, Lcom/swmansion/gesturehandler/GestureHandler;->q0(Z)V

    const/4 v2, 0x1

    .line 3
    invoke-virtual {p1, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->p0(Z)V

    .line 4
    invoke-virtual {p1, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->z0(Z)V

    .line 5
    iget v3, p0, Lcom/swmansion/gesturehandler/j;->n:I

    add-int/lit8 v4, v3, 0x1

    iput v4, p0, Lcom/swmansion/gesturehandler/j;->n:I

    invoke-virtual {p1, v3}, Lcom/swmansion/gesturehandler/GestureHandler;->o0(I)V

    .line 6
    iget v3, p0, Lcom/swmansion/gesturehandler/j;->i:I

    if-lez v3, :cond_2

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    add-int/lit8 v6, v4, 0x1

    .line 7
    iget-object v7, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v4, v7, v4

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 8
    sget-object v7, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-static {v7, v4, p1}, Lcom/swmansion/gesturehandler/j$a;->c(Lcom/swmansion/gesturehandler/j$a;Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 9
    iget-object v7, p0, Lcom/swmansion/gesturehandler/j;->h:[Lcom/swmansion/gesturehandler/GestureHandler;

    add-int/lit8 v8, v5, 0x1

    aput-object v4, v7, v5

    move v5, v8

    :cond_0
    if-lt v6, v3, :cond_1

    goto :goto_1

    :cond_1
    move v4, v6

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    :goto_1
    sub-int/2addr v5, v2

    if-ltz v5, :cond_4

    :goto_2
    add-int/lit8 v3, v5, -0x1

    .line 10
    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->h:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v4, v4, v5

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v4}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    if-gez v3, :cond_3

    goto :goto_3

    :cond_3
    move v5, v3

    goto :goto_2

    .line 11
    :cond_4
    :goto_3
    iget v3, p0, Lcom/swmansion/gesturehandler/j;->j:I

    sub-int/2addr v3, v2

    if-ltz v3, :cond_7

    :goto_4
    add-int/lit8 v2, v3, -0x1

    .line 12
    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v3, v4, v3

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 13
    sget-object v4, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-static {v4, v3, p1}, Lcom/swmansion/gesturehandler/j$a;->c(Lcom/swmansion/gesturehandler/j$a;Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 14
    invoke-virtual {v3}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    .line 15
    invoke-virtual {v3, v1}, Lcom/swmansion/gesturehandler/GestureHandler;->q0(Z)V

    :cond_5
    if-gez v2, :cond_6

    goto :goto_5

    :cond_6
    move v3, v2

    goto :goto_4

    .line 16
    :cond_7
    :goto_5
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/j;->f()V

    const/4 v2, 0x2

    const/4 v3, 0x4

    .line 17
    invoke-virtual {p1, v3, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->u(II)V

    if-eq v0, v3, :cond_8

    const/4 v2, 0x5

    .line 18
    invoke-virtual {p1, v2, v3}, Lcom/swmansion/gesturehandler/GestureHandler;->u(II)V

    if-eq v0, v2, :cond_8

    .line 19
    invoke-virtual {p1, v1, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->u(II)V

    :cond_8
    return-void
.end method

.method private final w(Lcom/swmansion/gesturehandler/GestureHandler;Landroid/view/View;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->i:I

    const/4 v1, 0x0

    if-lez v0, :cond_2

    const/4 v2, 0x0

    :goto_0
    add-int/lit8 v3, v2, 0x1

    .line 2
    iget-object v4, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v2, v4, v2

    if-ne v2, p1, :cond_0

    return-void

    :cond_0
    if-lt v3, v0, :cond_1

    goto :goto_1

    :cond_1
    move v2, v3

    goto :goto_0

    .line 3
    :cond_2
    :goto_1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->i:I

    iget-object v2, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    array-length v2, v2

    if-ge v0, v2, :cond_3

    const/4 v0, 0x1

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_4

    .line 4
    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->e:[Lcom/swmansion/gesturehandler/GestureHandler;

    iget v2, p0, Lcom/swmansion/gesturehandler/j;->i:I

    add-int/lit8 v3, v2, 0x1

    iput v3, p0, Lcom/swmansion/gesturehandler/j;->i:I

    aput-object p1, v0, v2

    .line 5
    invoke-virtual {p1, v1}, Lcom/swmansion/gesturehandler/GestureHandler;->p0(Z)V

    .line 6
    invoke-virtual {p1, v1}, Lcom/swmansion/gesturehandler/GestureHandler;->q0(Z)V

    const v0, 0x7fffffff

    .line 7
    invoke-virtual {p1, v0}, Lcom/swmansion/gesturehandler/GestureHandler;->o0(I)V

    .line 8
    invoke-virtual {p1, p2, p0}, Lcom/swmansion/gesturehandler/GestureHandler;->i0(Landroid/view/View;Lcom/swmansion/gesturehandler/j;)V

    return-void

    .line 9
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Too many recognizers"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final x(Landroid/view/View;[FI)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/swmansion/gesturehandler/j;->b:Lcom/swmansion/gesturehandler/k;

    invoke-interface {v0, p1}, Lcom/swmansion/gesturehandler/k;->a(Landroid/view/View;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    const/4 v4, 0x0

    goto :goto_1

    .line 2
    :cond_0
    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/swmansion/gesturehandler/GestureHandler;

    .line 4
    invoke-virtual {v5}, Lcom/swmansion/gesturehandler/GestureHandler;->X()Z

    move-result v6

    if-eqz v6, :cond_1

    aget v6, p2, v2

    aget v7, p2, v1

    invoke-virtual {v5, p1, v6, v7}, Lcom/swmansion/gesturehandler/GestureHandler;->Z(Landroid/view/View;FF)Z

    move-result v6

    if-eqz v6, :cond_1

    const-string v4, "handler"

    .line 5
    invoke-static {v5, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v5, p1}, Lcom/swmansion/gesturehandler/j;->w(Lcom/swmansion/gesturehandler/GestureHandler;Landroid/view/View;)V

    .line 6
    invoke-virtual {v5, p3}, Lcom/swmansion/gesturehandler/GestureHandler;->F0(I)V

    const/4 v4, 0x1

    goto :goto_0

    .line 7
    :cond_2
    sget-object v3, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit v0

    .line 9
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    aget v3, p2, v2

    const/4 v5, 0x0

    cmpg-float v6, v5, v3

    if-gtz v6, :cond_3

    cmpg-float v0, v3, v0

    if-gtz v0, :cond_3

    const/4 v0, 0x1

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    aget v3, p2, v1

    cmpg-float v5, v5, v3

    if-gtz v5, :cond_4

    cmpg-float v0, v3, v0

    if-gtz v0, :cond_4

    const/4 v2, 0x1

    :cond_4
    if-eqz v2, :cond_5

    .line 10
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/j;->r(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-direct {p0, p1, p2, p3}, Lcom/swmansion/gesturehandler/j;->j(Landroid/view/View;[FI)Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_3

    :cond_5
    move v1, v4

    :goto_3
    return v1

    :catchall_0
    move-exception p1

    .line 11
    monitor-exit v0

    throw p1
.end method

.method private final y()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/gesturehandler/j;->k:Z

    if-nez v0, :cond_1

    iget v0, p0, Lcom/swmansion/gesturehandler/j;->l:I

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/j;->g()V

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/j;->m:Z

    :goto_1
    return-void
.end method


# virtual methods
.method public final u(Lcom/swmansion/gesturehandler/GestureHandler;II)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/swmansion/gesturehandler/GestureHandler<",
            "*>;II)V"
        }
    .end annotation

    const-string v0, "handler"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->l:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/swmansion/gesturehandler/j;->l:I

    .line 2
    sget-object v0, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-static {v0, p2}, Lcom/swmansion/gesturehandler/j$a;->a(Lcom/swmansion/gesturehandler/j$a;I)Z

    move-result v0

    const/4 v1, 0x5

    if-eqz v0, :cond_4

    .line 3
    iget v0, p0, Lcom/swmansion/gesturehandler/j;->j:I

    if-lez v0, :cond_3

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    add-int/lit8 v4, v3, 0x1

    .line 4
    iget-object v5, p0, Lcom/swmansion/gesturehandler/j;->f:[Lcom/swmansion/gesturehandler/GestureHandler;

    aget-object v3, v5, v3

    .line 5
    sget-object v5, Lcom/swmansion/gesturehandler/j;->o:Lcom/swmansion/gesturehandler/j$a;

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-static {v5, v3, p1}, Lcom/swmansion/gesturehandler/j$a;->d(Lcom/swmansion/gesturehandler/j$a;Lcom/swmansion/gesturehandler/GestureHandler;Lcom/swmansion/gesturehandler/GestureHandler;)Z

    move-result v5

    if-eqz v5, :cond_1

    if-ne p2, v1, :cond_0

    .line 6
    invoke-virtual {v3}, Lcom/swmansion/gesturehandler/GestureHandler;->o()V

    .line 7
    invoke-virtual {v3, v2}, Lcom/swmansion/gesturehandler/GestureHandler;->q0(Z)V

    goto :goto_1

    .line 8
    :cond_0
    invoke-direct {p0, v3}, Lcom/swmansion/gesturehandler/j;->B(Lcom/swmansion/gesturehandler/GestureHandler;)V

    :cond_1
    :goto_1
    if-lt v4, v0, :cond_2

    goto :goto_2

    :cond_2
    move v3, v4

    goto :goto_0

    .line 9
    :cond_3
    :goto_2
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/j;->f()V

    :cond_4
    const/4 v0, 0x4

    if-ne p2, v0, :cond_5

    .line 10
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/j;->B(Lcom/swmansion/gesturehandler/GestureHandler;)V

    goto :goto_4

    :cond_5
    if-eq p3, v0, :cond_8

    if-ne p3, v1, :cond_6

    goto :goto_3

    :cond_6
    if-nez p3, :cond_7

    const/4 v0, 0x3

    if-eq p2, v0, :cond_a

    .line 11
    :cond_7
    invoke-virtual {p1, p2, p3}, Lcom/swmansion/gesturehandler/GestureHandler;->u(II)V

    goto :goto_4

    .line 12
    :cond_8
    :goto_3
    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/GestureHandler;->V()Z

    move-result v1

    if-eqz v1, :cond_9

    .line 13
    invoke-virtual {p1, p2, p3}, Lcom/swmansion/gesturehandler/GestureHandler;->u(II)V

    goto :goto_4

    :cond_9
    if-ne p3, v0, :cond_a

    const/4 p3, 0x2

    .line 14
    invoke-virtual {p1, p2, p3}, Lcom/swmansion/gesturehandler/GestureHandler;->u(II)V

    .line 15
    :cond_a
    :goto_4
    iget p1, p0, Lcom/swmansion/gesturehandler/j;->l:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lcom/swmansion/gesturehandler/j;->l:I

    .line 16
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/j;->y()V

    return-void
.end method

.method public final v(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/swmansion/gesturehandler/j;->k:Z

    .line 2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    if-eqz v1, :cond_1

    const/4 v2, 0x3

    if-eq v1, v2, :cond_0

    const/4 v2, 0x5

    if-eq v1, v2, :cond_1

    goto :goto_0

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/j;->e()V

    goto :goto_0

    .line 4
    :cond_1
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/j;->l(Landroid/view/MotionEvent;)V

    .line 5
    :goto_0
    invoke-direct {p0, p1}, Lcom/swmansion/gesturehandler/j;->i(Landroid/view/MotionEvent;)V

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/swmansion/gesturehandler/j;->k:Z

    .line 7
    iget-boolean p1, p0, Lcom/swmansion/gesturehandler/j;->m:Z

    if-eqz p1, :cond_2

    iget p1, p0, Lcom/swmansion/gesturehandler/j;->l:I

    if-nez p1, :cond_2

    .line 8
    invoke-direct {p0}, Lcom/swmansion/gesturehandler/j;->g()V

    :cond_2
    return v0
.end method

.method public final z(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/swmansion/gesturehandler/j;->d:F

    return-void
.end method
