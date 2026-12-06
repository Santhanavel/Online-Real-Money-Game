.class public Landroidx/transition/v;
.super Landroidx/transition/u0;
.source "Slide.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/v$i;,
        Landroidx/transition/v$h;,
        Landroidx/transition/v$g;
    }
.end annotation


# static fields
.field private static final b0:Landroid/animation/TimeInterpolator;

.field private static final c0:Landroid/animation/TimeInterpolator;

.field private static final d0:Landroidx/transition/v$g;

.field private static final e0:Landroidx/transition/v$g;

.field private static final f0:Landroidx/transition/v$g;

.field private static final g0:Landroidx/transition/v$g;

.field private static final h0:Landroidx/transition/v$g;

.field private static final i0:Landroidx/transition/v$g;


# instance fields
.field private a0:Landroidx/transition/v$g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    sput-object v0, Landroidx/transition/v;->b0:Landroid/animation/TimeInterpolator;

    .line 2
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    sput-object v0, Landroidx/transition/v;->c0:Landroid/animation/TimeInterpolator;

    .line 3
    new-instance v0, Landroidx/transition/v$a;

    invoke-direct {v0}, Landroidx/transition/v$a;-><init>()V

    sput-object v0, Landroidx/transition/v;->d0:Landroidx/transition/v$g;

    .line 4
    new-instance v0, Landroidx/transition/v$b;

    invoke-direct {v0}, Landroidx/transition/v$b;-><init>()V

    sput-object v0, Landroidx/transition/v;->e0:Landroidx/transition/v$g;

    .line 5
    new-instance v0, Landroidx/transition/v$c;

    invoke-direct {v0}, Landroidx/transition/v$c;-><init>()V

    sput-object v0, Landroidx/transition/v;->f0:Landroidx/transition/v$g;

    .line 6
    new-instance v0, Landroidx/transition/v$d;

    invoke-direct {v0}, Landroidx/transition/v$d;-><init>()V

    sput-object v0, Landroidx/transition/v;->g0:Landroidx/transition/v$g;

    .line 7
    new-instance v0, Landroidx/transition/v$e;

    invoke-direct {v0}, Landroidx/transition/v$e;-><init>()V

    sput-object v0, Landroidx/transition/v;->h0:Landroidx/transition/v$g;

    .line 8
    new-instance v0, Landroidx/transition/v$f;

    invoke-direct {v0}, Landroidx/transition/v$f;-><init>()V

    sput-object v0, Landroidx/transition/v;->i0:Landroidx/transition/v$g;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/transition/u0;-><init>()V

    .line 2
    sget-object v0, Landroidx/transition/v;->i0:Landroidx/transition/v$g;

    iput-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/transition/v;->t0(I)V

    return-void
.end method

.method private l0(Landroidx/transition/c0;)V
    .locals 2

    .line 1
    iget-object v0, p1, Landroidx/transition/c0;->b:Landroid/view/View;

    const/4 v1, 0x2

    new-array v1, v1, [I

    .line 2
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 3
    iget-object p1, p1, Landroidx/transition/c0;->a:Ljava/util/Map;

    const-string v0, "android:slide:screenPosition"

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public f(Landroidx/transition/c0;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/u0;->f(Landroidx/transition/c0;)V

    .line 2
    invoke-direct {p0, p1}, Landroidx/transition/v;->l0(Landroidx/transition/c0;)V

    return-void
.end method

.method public i(Landroidx/transition/c0;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/u0;->i(Landroidx/transition/c0;)V

    .line 2
    invoke-direct {p0, p1}, Landroidx/transition/v;->l0(Landroidx/transition/c0;)V

    return-void
.end method

.method public o0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/c0;Landroidx/transition/c0;)Landroid/animation/Animator;
    .locals 10

    if-nez p4, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    iget-object p3, p4, Landroidx/transition/c0;->a:Ljava/util/Map;

    const-string v0, "android:slide:screenPosition"

    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [I

    .line 2
    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    move-result v6

    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    move-result v7

    .line 4
    iget-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    invoke-interface {v0, p1, p2}, Landroidx/transition/v$g;->b(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v4

    .line 5
    iget-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    invoke-interface {v0, p1, p2}, Landroidx/transition/v$g;->a(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v5

    const/4 p1, 0x0

    .line 6
    aget v2, p3, p1

    const/4 p1, 0x1

    aget v3, p3, p1

    sget-object v8, Landroidx/transition/v;->b0:Landroid/animation/TimeInterpolator;

    move-object v0, p2

    move-object v1, p4

    move-object v9, p0

    .line 7
    invoke-static/range {v0 .. v9}, Landroidx/transition/e0;->a(Landroid/view/View;Landroidx/transition/c0;IIFFFFLandroid/animation/TimeInterpolator;Landroidx/transition/w;)Landroid/animation/Animator;

    move-result-object p1

    return-object p1
.end method

.method public q0(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/c0;Landroidx/transition/c0;)Landroid/animation/Animator;
    .locals 10

    if-nez p3, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    iget-object p4, p3, Landroidx/transition/c0;->a:Ljava/util/Map;

    const-string v0, "android:slide:screenPosition"

    invoke-interface {p4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, [I

    .line 2
    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    move-result v4

    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    move-result v5

    .line 4
    iget-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    invoke-interface {v0, p1, p2}, Landroidx/transition/v$g;->b(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v6

    .line 5
    iget-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    invoke-interface {v0, p1, p2}, Landroidx/transition/v$g;->a(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v7

    const/4 p1, 0x0

    .line 6
    aget v2, p4, p1

    const/4 p1, 0x1

    aget v3, p4, p1

    sget-object v8, Landroidx/transition/v;->c0:Landroid/animation/TimeInterpolator;

    move-object v0, p2

    move-object v1, p3

    move-object v9, p0

    .line 7
    invoke-static/range {v0 .. v9}, Landroidx/transition/e0;->a(Landroid/view/View;Landroidx/transition/c0;IIFFFFLandroid/animation/TimeInterpolator;Landroidx/transition/w;)Landroid/animation/Animator;

    move-result-object p1

    return-object p1
.end method

.method public t0(I)V
    .locals 1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_5

    const/4 v0, 0x5

    if-eq p1, v0, :cond_4

    const/16 v0, 0x30

    if-eq p1, v0, :cond_3

    const/16 v0, 0x50

    if-eq p1, v0, :cond_2

    const v0, 0x800003

    if-eq p1, v0, :cond_1

    const v0, 0x800005

    if-ne p1, v0, :cond_0

    .line 1
    sget-object v0, Landroidx/transition/v;->h0:Landroidx/transition/v$g;

    iput-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    goto :goto_0

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Invalid slide direction"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    sget-object v0, Landroidx/transition/v;->e0:Landroidx/transition/v$g;

    iput-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    goto :goto_0

    .line 4
    :cond_2
    sget-object v0, Landroidx/transition/v;->i0:Landroidx/transition/v$g;

    iput-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    goto :goto_0

    .line 5
    :cond_3
    sget-object v0, Landroidx/transition/v;->f0:Landroidx/transition/v$g;

    iput-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    goto :goto_0

    .line 6
    :cond_4
    sget-object v0, Landroidx/transition/v;->g0:Landroidx/transition/v$g;

    iput-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    goto :goto_0

    .line 7
    :cond_5
    sget-object v0, Landroidx/transition/v;->d0:Landroidx/transition/v$g;

    iput-object v0, p0, Landroidx/transition/v;->a0:Landroidx/transition/v$g;

    .line 8
    :goto_0
    new-instance v0, Landroidx/transition/u;

    invoke-direct {v0}, Landroidx/transition/u;-><init>()V

    .line 9
    invoke-virtual {v0, p1}, Landroidx/transition/u;->j(I)V

    .line 10
    invoke-virtual {p0, v0}, Landroidx/transition/w;->f0(Landroidx/transition/z;)V

    return-void
.end method
