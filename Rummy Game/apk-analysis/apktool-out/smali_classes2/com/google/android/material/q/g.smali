.class public Lcom/google/android/material/q/g;
.super Landroid/graphics/drawable/Drawable;
.source "MaterialShapeDrawable.java"

# interfaces
.implements Landroidx/core/graphics/drawable/b;
.implements Lcom/google/android/material/q/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/q/g$c;
    }
.end annotation


# static fields
.field private static final v:Landroid/graphics/Paint;


# instance fields
.field private a:Lcom/google/android/material/q/g$c;

.field private final b:[Lcom/google/android/material/q/m$g;

.field private final c:[Lcom/google/android/material/q/m$g;

.field private d:Z

.field private final e:Landroid/graphics/Matrix;

.field private final f:Landroid/graphics/Path;

.field private final g:Landroid/graphics/Path;

.field private final h:Landroid/graphics/RectF;

.field private final i:Landroid/graphics/RectF;

.field private final j:Landroid/graphics/Region;

.field private final k:Landroid/graphics/Region;

.field private l:Lcom/google/android/material/q/k;

.field private final m:Landroid/graphics/Paint;

.field private final n:Landroid/graphics/Paint;

.field private final o:Lcom/google/android/material/p/a;

.field private final p:Lcom/google/android/material/q/l$a;

.field private final q:Lcom/google/android/material/q/l;

.field private r:Landroid/graphics/PorterDuffColorFilter;

.field private s:Landroid/graphics/PorterDuffColorFilter;

.field private t:Landroid/graphics/Rect;

.field private final u:Landroid/graphics/RectF;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    sput-object v0, Lcom/google/android/material/q/g;->v:Landroid/graphics/Paint;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 2
    new-instance v0, Lcom/google/android/material/q/k;

    invoke-direct {v0}, Lcom/google/android/material/q/k;-><init>()V

    invoke-direct {p0, v0}, Lcom/google/android/material/q/g;-><init>(Lcom/google/android/material/q/k;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-static {p1, p2, p3, p4}, Lcom/google/android/material/q/k;->e(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/google/android/material/q/k$b;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/q/k$b;->m()Lcom/google/android/material/q/k;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;-><init>(Lcom/google/android/material/q/k;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/android/material/q/g$c;)V
    .locals 2

    .line 5
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    const/4 v0, 0x4

    new-array v1, v0, [Lcom/google/android/material/q/m$g;

    .line 6
    iput-object v1, p0, Lcom/google/android/material/q/g;->b:[Lcom/google/android/material/q/m$g;

    new-array v0, v0, [Lcom/google/android/material/q/m$g;

    .line 7
    iput-object v0, p0, Lcom/google/android/material/q/g;->c:[Lcom/google/android/material/q/m$g;

    .line 8
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->e:Landroid/graphics/Matrix;

    .line 9
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    .line 10
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->g:Landroid/graphics/Path;

    .line 11
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->h:Landroid/graphics/RectF;

    .line 12
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->i:Landroid/graphics/RectF;

    .line 13
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->j:Landroid/graphics/Region;

    .line 14
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->k:Landroid/graphics/Region;

    .line 15
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    .line 16
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    .line 17
    new-instance v0, Lcom/google/android/material/p/a;

    invoke-direct {v0}, Lcom/google/android/material/p/a;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->o:Lcom/google/android/material/p/a;

    .line 18
    new-instance v0, Lcom/google/android/material/q/l;

    invoke-direct {v0}, Lcom/google/android/material/q/l;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->q:Lcom/google/android/material/q/l;

    .line 19
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/q/g;->u:Landroid/graphics/RectF;

    .line 20
    iput-object p1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    .line 21
    iget-object p1, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 22
    iget-object p1, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 23
    sget-object p1, Lcom/google/android/material/q/g;->v:Landroid/graphics/Paint;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 24
    sget-object p1, Lcom/google/android/material/q/g;->v:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/PorterDuffXfermode;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v0, v1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 25
    invoke-direct {p0}, Lcom/google/android/material/q/g;->e0()Z

    .line 26
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;->d0([I)Z

    .line 27
    new-instance p1, Lcom/google/android/material/q/g$a;

    invoke-direct {p1, p0}, Lcom/google/android/material/q/g$a;-><init>(Lcom/google/android/material/q/g;)V

    iput-object p1, p0, Lcom/google/android/material/q/g;->p:Lcom/google/android/material/q/l$a;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/material/q/g$c;Lcom/google/android/material/q/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;-><init>(Lcom/google/android/material/q/g$c;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/q/k;)V
    .locals 2

    .line 4
    new-instance v0, Lcom/google/android/material/q/g$c;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/google/android/material/q/g$c;-><init>(Lcom/google/android/material/q/k;Lcom/google/android/material/j/a;)V

    invoke-direct {p0, v0}, Lcom/google/android/material/q/g;-><init>(Lcom/google/android/material/q/g$c;)V

    return-void
.end method

.method private C()F
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/q/g;->K()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method private I()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->q:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_0

    iget v0, v0, Lcom/google/android/material/q/g$c;->r:I

    if-lez v0, :cond_0

    const/4 v0, 0x2

    if-eq v1, v0, :cond_1

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->R()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    return v2
.end method

.method private J()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->v:Landroid/graphics/Paint$Style;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    if-eq v0, v1, :cond_1

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method private K()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->v:Landroid/graphics/Paint$Style;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    if-eq v0, v1, :cond_0

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    if-ne v0, v1, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    .line 2
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private M()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method private static P(II)I
    .locals 1

    ushr-int/lit8 v0, p1, 0x7

    add-int/2addr p1, v0

    mul-int p0, p0, p1

    ushr-int/lit8 p0, p0, 0x8

    return p0
.end method

.method private Q(Landroid/graphics/Canvas;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->y()I

    move-result v0

    .line 2
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->z()I

    move-result v1

    .line 3
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x15

    if-ge v2, v3, :cond_0

    .line 4
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getClipBounds()Landroid/graphics/Rect;

    move-result-object v2

    .line 5
    iget-object v3, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v3, v3, Lcom/google/android/material/q/g$c;->r:I

    neg-int v4, v3

    neg-int v3, v3

    invoke-virtual {v2, v4, v3}, Landroid/graphics/Rect;->inset(II)V

    .line 6
    invoke-virtual {v2, v0, v1}, Landroid/graphics/Rect;->offset(II)V

    .line 7
    sget-object v3, Landroid/graphics/Region$Op;->REPLACE:Landroid/graphics/Region$Op;

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/Rect;Landroid/graphics/Region$Op;)Z

    :cond_0
    int-to-float v0, v0

    int-to-float v1, v1

    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    return-void
.end method

.method private R()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-lt v0, v1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/q/g;->O()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->isConvex()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method static synthetic b(Lcom/google/android/material/q/g;)[Lcom/google/android/material/q/m$g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/q/g;->b:[Lcom/google/android/material/q/m$g;

    return-object p0
.end method

.method static synthetic c(Lcom/google/android/material/q/g;)[Lcom/google/android/material/q/m$g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/q/g;->c:[Lcom/google/android/material/q/m$g;

    return-object p0
.end method

.method static synthetic d(Lcom/google/android/material/q/g;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/q/g;->d:Z

    return p1
.end method

.method private d0([I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->d:Landroid/content/res/ColorStateList;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    move-result v0

    .line 3
    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v2, v2, Lcom/google/android/material/q/g$c;->d:Landroid/content/res/ColorStateList;

    invoke-virtual {v2, p1, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v2

    if-eq v0, v2, :cond_0

    .line 4
    iget-object v0, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v2, v2, Lcom/google/android/material/q/g$c;->e:Landroid/content/res/ColorStateList;

    if-eqz v2, :cond_1

    .line 6
    iget-object v2, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    move-result v2

    .line 7
    iget-object v3, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v3, v3, Lcom/google/android/material/q/g$c;->e:Landroid/content/res/ColorStateList;

    .line 8
    invoke-virtual {v3, p1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result p1

    if-eq v2, p1, :cond_1

    .line 9
    iget-object v0, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_1

    :cond_1
    move v1, v0

    :goto_1
    return v1
.end method

.method private e(Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;
    .locals 1

    if-eqz p2, :cond_0

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    move-result p1

    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;->k(I)I

    move-result p2

    if-eq p2, p1, :cond_0

    .line 3
    new-instance p1, Landroid/graphics/PorterDuffColorFilter;

    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p1, p2, v0}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private e0()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->r:Landroid/graphics/PorterDuffColorFilter;

    .line 2
    iget-object v1, p0, Lcom/google/android/material/q/g;->s:Landroid/graphics/PorterDuffColorFilter;

    .line 3
    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v3, v2, Lcom/google/android/material/q/g$c;->g:Landroid/content/res/ColorStateList;

    iget-object v2, v2, Lcom/google/android/material/q/g$c;->h:Landroid/graphics/PorterDuff$Mode;

    iget-object v4, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    const/4 v5, 0x1

    .line 4
    invoke-direct {p0, v3, v2, v4, v5}, Lcom/google/android/material/q/g;->j(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;

    move-result-object v2

    iput-object v2, p0, Lcom/google/android/material/q/g;->r:Landroid/graphics/PorterDuffColorFilter;

    .line 5
    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v3, v2, Lcom/google/android/material/q/g$c;->f:Landroid/content/res/ColorStateList;

    iget-object v2, v2, Lcom/google/android/material/q/g$c;->h:Landroid/graphics/PorterDuff$Mode;

    iget-object v4, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    const/4 v6, 0x0

    .line 6
    invoke-direct {p0, v3, v2, v4, v6}, Lcom/google/android/material/q/g;->j(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;

    move-result-object v2

    iput-object v2, p0, Lcom/google/android/material/q/g;->s:Landroid/graphics/PorterDuffColorFilter;

    .line 7
    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-boolean v3, v2, Lcom/google/android/material/q/g$c;->u:Z

    if-eqz v3, :cond_0

    .line 8
    iget-object v3, p0, Lcom/google/android/material/q/g;->o:Lcom/google/android/material/p/a;

    iget-object v2, v2, Lcom/google/android/material/q/g$c;->g:Landroid/content/res/ColorStateList;

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v4

    invoke-virtual {v2, v4, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v2

    .line 10
    invoke-virtual {v3, v2}, Lcom/google/android/material/p/a;->d(I)V

    .line 11
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/q/g;->r:Landroid/graphics/PorterDuffColorFilter;

    invoke-static {v0, v2}, Landroidx/core/util/c;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/q/g;->s:Landroid/graphics/PorterDuffColorFilter;

    .line 12
    invoke-static {v1, v0}, Landroidx/core/util/c;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v5, 0x0

    :cond_2
    :goto_0
    return v5
.end method

.method private f(Landroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/q/g;->g(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 2
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v0, v0, Lcom/google/android/material/q/g$c;->j:F

    const/high16 v1, 0x3f800000    # 1.0f

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/google/android/material/q/g;->e:Landroid/graphics/Matrix;

    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/q/g;->e:Landroid/graphics/Matrix;

    iget-object v1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v1, Lcom/google/android/material/q/g$c;->j:F

    .line 5
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    move-result v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    move-result p1

    div-float/2addr p1, v3

    .line 6
    invoke-virtual {v0, v1, v1, v2, p1}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 7
    iget-object p1, p0, Lcom/google/android/material/q/g;->e:Landroid/graphics/Matrix;

    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/q/g;->u:Landroid/graphics/RectF;

    const/4 v0, 0x1

    invoke-virtual {p2, p1, v0}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    return-void
.end method

.method private f0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->H()F

    move-result v0

    .line 2
    iget-object v1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    const/high16 v2, 0x3f400000    # 0.75f

    mul-float v2, v2, v0

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int v2, v2

    iput v2, v1, Lcom/google/android/material/q/g$c;->r:I

    .line 3
    iget-object v1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    const/high16 v2, 0x3e800000    # 0.25f

    mul-float v0, v0, v2

    float-to-double v2, v0

    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int v0, v2

    iput v0, v1, Lcom/google/android/material/q/g$c;->s:I

    .line 4
    invoke-direct {p0}, Lcom/google/android/material/q/g;->e0()Z

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/q/g;->M()V

    return-void
.end method

.method private h()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/q/g;->C()F

    move-result v0

    neg-float v0, v0

    .line 2
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->B()Lcom/google/android/material/q/k;

    move-result-object v1

    new-instance v2, Lcom/google/android/material/q/g$b;

    invoke-direct {v2, p0, v0}, Lcom/google/android/material/q/g$b;-><init>(Lcom/google/android/material/q/g;F)V

    .line 3
    invoke-virtual {v1, v2}, Lcom/google/android/material/q/k;->x(Lcom/google/android/material/q/k$c;)Lcom/google/android/material/q/k;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/q/g;->l:Lcom/google/android/material/q/k;

    .line 4
    iget-object v1, p0, Lcom/google/android/material/q/g;->q:Lcom/google/android/material/q/l;

    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v2, v2, Lcom/google/android/material/q/g$c;->k:F

    .line 5
    invoke-direct {p0}, Lcom/google/android/material/q/g;->u()Landroid/graphics/RectF;

    move-result-object v3

    iget-object v4, p0, Lcom/google/android/material/q/g;->g:Landroid/graphics/Path;

    .line 6
    invoke-virtual {v1, v0, v2, v3, v4}, Lcom/google/android/material/q/l;->d(Lcom/google/android/material/q/k;FLandroid/graphics/RectF;Landroid/graphics/Path;)V

    return-void
.end method

.method private i(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Z)Landroid/graphics/PorterDuffColorFilter;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result p1

    if-eqz p3, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;->k(I)I

    move-result p1

    .line 3
    :cond_0
    new-instance p3, Landroid/graphics/PorterDuffColorFilter;

    invoke-direct {p3, p1, p2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    return-object p3
.end method

.method private j(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;
    .locals 0

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p4}, Lcom/google/android/material/q/g;->i(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Z)Landroid/graphics/PorterDuffColorFilter;

    move-result-object p1

    goto :goto_1

    .line 2
    :cond_1
    :goto_0
    invoke-direct {p0, p3, p4}, Lcom/google/android/material/q/g;->e(Landroid/graphics/Paint;Z)Landroid/graphics/PorterDuffColorFilter;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method private k(I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->H()F

    move-result v0

    invoke-virtual {p0}, Lcom/google/android/material/q/g;->x()F

    move-result v1

    add-float/2addr v0, v1

    .line 2
    iget-object v1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v1, v1, Lcom/google/android/material/q/g$c;->b:Lcom/google/android/material/j/a;

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v1, p1, v0}, Lcom/google/android/material/j/a;->c(IF)I

    move-result p1

    :cond_0
    return p1
.end method

.method public static l(Landroid/content/Context;F)Lcom/google/android/material/q/g;
    .locals 2

    .line 1
    sget v0, Lcom/google/android/material/R$attr;->colorSurface:I

    const-class v1, Lcom/google/android/material/q/g;

    .line 2
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-static {p0, v0, v1}, Lcom/google/android/material/g/a;->b(Landroid/content/Context;ILjava/lang/String;)I

    move-result v0

    .line 4
    new-instance v1, Lcom/google/android/material/q/g;

    invoke-direct {v1}, Lcom/google/android/material/q/g;-><init>()V

    .line 5
    invoke-virtual {v1, p0}, Lcom/google/android/material/q/g;->L(Landroid/content/Context;)V

    .line 6
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    invoke-virtual {v1, p0}, Lcom/google/android/material/q/g;->U(Landroid/content/res/ColorStateList;)V

    .line 7
    invoke-virtual {v1, p1}, Lcom/google/android/material/q/g;->T(F)V

    return-object v1
.end method

.method private m(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v0, v0, Lcom/google/android/material/q/g$c;->s:I

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/google/android/material/q/g;->o:Lcom/google/android/material/p/a;

    invoke-virtual {v1}, Lcom/google/android/material/p/a;->c()Landroid/graphics/Paint;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x4

    if-ge v0, v1, :cond_1

    .line 3
    iget-object v1, p0, Lcom/google/android/material/q/g;->b:[Lcom/google/android/material/q/m$g;

    aget-object v1, v1, v0

    iget-object v2, p0, Lcom/google/android/material/q/g;->o:Lcom/google/android/material/p/a;

    iget-object v3, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v3, v3, Lcom/google/android/material/q/g$c;->r:I

    invoke-virtual {v1, v2, v3, p1}, Lcom/google/android/material/q/m$g;->b(Lcom/google/android/material/p/a;ILandroid/graphics/Canvas;)V

    .line 4
    iget-object v1, p0, Lcom/google/android/material/q/g;->c:[Lcom/google/android/material/q/m$g;

    aget-object v1, v1, v0

    iget-object v2, p0, Lcom/google/android/material/q/g;->o:Lcom/google/android/material/p/a;

    iget-object v3, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v3, v3, Lcom/google/android/material/q/g$c;->r:I

    invoke-virtual {v1, v2, v3, p1}, Lcom/google/android/material/q/m$g;->b(Lcom/google/android/material/p/a;ILandroid/graphics/Canvas;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->y()I

    move-result v0

    .line 6
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->z()I

    move-result v1

    neg-int v2, v0

    int-to-float v2, v2

    neg-int v3, v1

    int-to-float v3, v3

    .line 7
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 8
    iget-object v2, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    sget-object v3, Lcom/google/android/material/q/g;->v:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    int-to-float v0, v0

    int-to-float v1, v1

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    return-void
.end method

.method private n(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v2, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    iget-object v3, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v4, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/q/g;->p(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/q/k;Landroid/graphics/RectF;)V

    return-void
.end method

.method private p(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/q/k;Landroid/graphics/RectF;)V
    .locals 1

    .line 1
    invoke-virtual {p4, p5}, Lcom/google/android/material/q/k;->u(Landroid/graphics/RectF;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p4}, Lcom/google/android/material/q/k;->t()Lcom/google/android/material/q/c;

    move-result-object p3

    invoke-interface {p3, p5}, Lcom/google/android/material/q/c;->a(Landroid/graphics/RectF;)F

    move-result p3

    .line 3
    invoke-virtual {p1, p5, p3, p3, p2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1, p3, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :goto_0
    return-void
.end method

.method private q(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v2, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    iget-object v3, p0, Lcom/google/android/material/q/g;->g:Landroid/graphics/Path;

    iget-object v4, p0, Lcom/google/android/material/q/g;->l:Lcom/google/android/material/q/k;

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->u()Landroid/graphics/RectF;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    .line 3
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/q/g;->p(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/q/k;Landroid/graphics/RectF;)V

    return-void
.end method

.method private u()Landroid/graphics/RectF;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v0

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->C()F

    move-result v1

    .line 3
    iget-object v2, p0, Lcom/google/android/material/q/g;->i:Landroid/graphics/RectF;

    iget v3, v0, Landroid/graphics/RectF;->left:F

    add-float/2addr v3, v1

    iget v4, v0, Landroid/graphics/RectF;->top:F

    add-float/2addr v4, v1

    iget v5, v0, Landroid/graphics/RectF;->right:F

    sub-float/2addr v5, v1

    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v0, v1

    invoke-virtual {v2, v3, v4, v5, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/q/g;->i:Landroid/graphics/RectF;

    return-object v0
.end method


# virtual methods
.method public A()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v0, v0, Lcom/google/android/material/q/g$c;->r:I

    return v0
.end method

.method public B()Lcom/google/android/material/q/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    return-object v0
.end method

.method public D()Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->g:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public E()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/material/q/k;->r()Lcom/google/android/material/q/c;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/google/android/material/q/c;->a(Landroid/graphics/RectF;)F

    move-result v0

    return v0
.end method

.method public F()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/material/q/k;->t()Lcom/google/android/material/q/c;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/google/android/material/q/c;->a(Landroid/graphics/RectF;)F

    move-result v0

    return v0
.end method

.method public G()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v0, v0, Lcom/google/android/material/q/g$c;->p:F

    return v0
.end method

.method public H()F
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->v()F

    move-result v0

    invoke-virtual {p0}, Lcom/google/android/material/q/g;->G()F

    move-result v1

    add-float/2addr v0, v1

    return v0
.end method

.method public L(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    new-instance v1, Lcom/google/android/material/j/a;

    invoke-direct {v1, p1}, Lcom/google/android/material/j/a;-><init>(Landroid/content/Context;)V

    iput-object v1, v0, Lcom/google/android/material/q/g$c;->b:Lcom/google/android/material/j/a;

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->f0()V

    return-void
.end method

.method public N()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->b:Lcom/google/android/material/j/a;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/google/android/material/j/a;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public O()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/material/q/k;->u(Landroid/graphics/RectF;)Z

    move-result v0

    return v0
.end method

.method public S(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    invoke-virtual {v0, p1}, Lcom/google/android/material/q/k;->w(F)Lcom/google/android/material/q/k;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/q/g;->setShapeAppearanceModel(Lcom/google/android/material/q/k;)V

    return-void
.end method

.method public T(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->o:F

    cmpl-float v1, v1, p1

    if-eqz v1, :cond_0

    .line 2
    iput p1, v0, Lcom/google/android/material/q/g$c;->o:F

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/q/g;->f0()V

    :cond_0
    return-void
.end method

.method public U(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v1, v0, Lcom/google/android/material/q/g$c;->d:Landroid/content/res/ColorStateList;

    if-eq v1, p1, :cond_0

    .line 2
    iput-object p1, v0, Lcom/google/android/material/q/g$c;->d:Landroid/content/res/ColorStateList;

    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/q/g;->onStateChange([I)Z

    :cond_0
    return-void
.end method

.method public V(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->k:F

    cmpl-float v1, v1, p1

    if-eqz v1, :cond_0

    .line 2
    iput p1, v0, Lcom/google/android/material/q/g$c;->k:F

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/google/android/material/q/g;->d:Z

    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->invalidateSelf()V

    :cond_0
    return-void
.end method

.method public W(IIII)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v1, v0, Lcom/google/android/material/q/g$c;->i:Landroid/graphics/Rect;

    if-nez v1, :cond_0

    .line 2
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, v0, Lcom/google/android/material/q/g$c;->i:Landroid/graphics/Rect;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->i:Landroid/graphics/Rect;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 4
    iget-object p1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object p1, p1, Lcom/google/android/material/q/g$c;->i:Landroid/graphics/Rect;

    iput-object p1, p0, Lcom/google/android/material/q/g;->t:Landroid/graphics/Rect;

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->invalidateSelf()V

    return-void
.end method

.method public X(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->n:F

    cmpl-float v1, v1, p1

    if-eqz v1, :cond_0

    .line 2
    iput p1, v0, Lcom/google/android/material/q/g$c;->n:F

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/q/g;->f0()V

    :cond_0
    return-void
.end method

.method public Y(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->t:I

    if-eq v1, p1, :cond_0

    .line 2
    iput p1, v0, Lcom/google/android/material/q/g$c;->t:I

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/q/g;->M()V

    :cond_0
    return-void
.end method

.method public Z(FI)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/q/g;->c0(F)V

    .line 2
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/q/g;->b0(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public a0(FLandroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/q/g;->c0(F)V

    .line 2
    invoke-virtual {p0, p2}, Lcom/google/android/material/q/g;->b0(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public b0(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v1, v0, Lcom/google/android/material/q/g$c;->e:Landroid/content/res/ColorStateList;

    if-eq v1, p1, :cond_0

    .line 2
    iput-object p1, v0, Lcom/google/android/material/q/g$c;->e:Landroid/content/res/ColorStateList;

    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/q/g;->onStateChange([I)Z

    :cond_0
    return-void
.end method

.method public c0(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iput p1, v0, Lcom/google/android/material/q/g$c;->l:F

    .line 2
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->invalidateSelf()V

    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    iget-object v1, p0, Lcom/google/android/material/q/g;->r:Landroid/graphics/PorterDuffColorFilter;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 2
    iget-object v0, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    move-result v0

    .line 3
    iget-object v1, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v2, v2, Lcom/google/android/material/q/g$c;->m:I

    invoke-static {v0, v2}, Lcom/google/android/material/q/g;->P(II)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 4
    iget-object v1, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    iget-object v2, p0, Lcom/google/android/material/q/g;->s:Landroid/graphics/PorterDuffColorFilter;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 5
    iget-object v1, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    iget-object v2, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v2, v2, Lcom/google/android/material/q/g$c;->l:F

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 6
    iget-object v1, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getAlpha()I

    move-result v1

    .line 7
    iget-object v2, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    iget-object v3, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v3, v3, Lcom/google/android/material/q/g$c;->m:I

    invoke-static {v1, v3}, Lcom/google/android/material/q/g;->P(II)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 8
    iget-boolean v2, p0, Lcom/google/android/material/q/g;->d:Z

    if-eqz v2, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/google/android/material/q/g;->h()V

    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v2

    iget-object v3, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    invoke-direct {p0, v2, v3}, Lcom/google/android/material/q/g;->f(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    const/4 v2, 0x0

    .line 11
    iput-boolean v2, p0, Lcom/google/android/material/q/g;->d:Z

    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/q/g;->I()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 13
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 14
    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;->Q(Landroid/graphics/Canvas;)V

    .line 15
    iget-object v2, p0, Lcom/google/android/material/q/g;->u:Landroid/graphics/RectF;

    invoke-virtual {v2}, Landroid/graphics/RectF;->width()F

    move-result v2

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v3

    int-to-float v3, v3

    sub-float/2addr v2, v3

    float-to-int v2, v2

    .line 16
    iget-object v3, p0, Lcom/google/android/material/q/g;->u:Landroid/graphics/RectF;

    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    move-result v3

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v4

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v4

    int-to-float v4, v4

    sub-float/2addr v3, v4

    float-to-int v3, v3

    .line 17
    iget-object v4, p0, Lcom/google/android/material/q/g;->u:Landroid/graphics/RectF;

    .line 18
    invoke-virtual {v4}, Landroid/graphics/RectF;->width()F

    move-result v4

    float-to-int v4, v4

    iget-object v5, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v5, v5, Lcom/google/android/material/q/g$c;->r:I

    mul-int/lit8 v5, v5, 0x2

    add-int/2addr v4, v5

    add-int/2addr v4, v2

    iget-object v5, p0, Lcom/google/android/material/q/g;->u:Landroid/graphics/RectF;

    .line 19
    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    move-result v5

    float-to-int v5, v5

    iget-object v6, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v6, v6, Lcom/google/android/material/q/g$c;->r:I

    mul-int/lit8 v6, v6, 0x2

    add-int/2addr v5, v6

    add-int/2addr v5, v3

    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 20
    invoke-static {v4, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v4

    .line 21
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 22
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    iget v6, v6, Landroid/graphics/Rect;->left:I

    iget-object v7, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v7, v7, Lcom/google/android/material/q/g$c;->r:I

    sub-int/2addr v6, v7

    sub-int/2addr v6, v2

    int-to-float v2, v6

    .line 23
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    iget v6, v6, Landroid/graphics/Rect;->top:I

    iget-object v7, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v7, v7, Lcom/google/android/material/q/g$c;->r:I

    sub-int/2addr v6, v7

    sub-int/2addr v6, v3

    int-to-float v3, v6

    neg-float v6, v2

    neg-float v7, v3

    .line 24
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->translate(FF)V

    .line 25
    invoke-direct {p0, v5}, Lcom/google/android/material/q/g;->m(Landroid/graphics/Canvas;)V

    const/4 v5, 0x0

    .line 26
    invoke-virtual {p1, v4, v2, v3, v5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 27
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 28
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 29
    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/q/g;->J()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 30
    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;->n(Landroid/graphics/Canvas;)V

    .line 31
    :cond_2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->K()Z

    move-result v2

    if-eqz v2, :cond_3

    .line 32
    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;->q(Landroid/graphics/Canvas;)V

    .line 33
    :cond_3
    iget-object p1, p0, Lcom/google/android/material/q/g;->m:Landroid/graphics/Paint;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 34
    iget-object p1, p0, Lcom/google/android/material/q/g;->n:Landroid/graphics/Paint;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    return-void
.end method

.method protected final g(Landroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->q:Lcom/google/android/material/q/l;

    iget-object v1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v2, v1, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    iget v3, v1, Lcom/google/android/material/q/g$c;->k:F

    iget-object v4, p0, Lcom/google/android/material/q/g;->p:Lcom/google/android/material/q/l$a;

    move-object v1, v2

    move v2, v3

    move-object v3, p1

    move-object v5, p2

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/q/l;->e(Lcom/google/android/material/q/k;FLandroid/graphics/RectF;Lcom/google/android/material/q/l$a;Landroid/graphics/Path;)V

    return-void
.end method

.method public getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    return-object v0
.end method

.method public getOpacity()I
    .locals 1

    const/4 v0, -0x3

    return v0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v0, v0, Lcom/google/android/material/q/g$c;->q:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->O()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->E()F

    move-result v0

    .line 4
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/graphics/Outline;->setRoundRect(Landroid/graphics/Rect;F)V

    return-void

    .line 5
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    invoke-direct {p0, v0, v1}, Lcom/google/android/material/q/g;->f(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->isConvex()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    :cond_2
    return-void
.end method

.method public getPadding(Landroid/graphics/Rect;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->t:Landroid/graphics/Rect;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    const/4 p1, 0x1

    return p1

    .line 3
    :cond_0
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    move-result p1

    return p1
.end method

.method public getTransparentRegion()Landroid/graphics/Region;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/google/android/material/q/g;->j:Landroid/graphics/Region;

    invoke-virtual {v1, v0}, Landroid/graphics/Region;->set(Landroid/graphics/Rect;)Z

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    invoke-direct {p0, v0, v1}, Lcom/google/android/material/q/g;->f(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 4
    iget-object v0, p0, Lcom/google/android/material/q/g;->k:Landroid/graphics/Region;

    iget-object v1, p0, Lcom/google/android/material/q/g;->f:Landroid/graphics/Path;

    iget-object v2, p0, Lcom/google/android/material/q/g;->j:Landroid/graphics/Region;

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 5
    iget-object v0, p0, Lcom/google/android/material/q/g;->j:Landroid/graphics/Region;

    iget-object v1, p0, Lcom/google/android/material/q/g;->k:Landroid/graphics/Region;

    sget-object v2, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 6
    iget-object v0, p0, Lcom/google/android/material/q/g;->j:Landroid/graphics/Region;

    return-object v0
.end method

.method public invalidateSelf()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/google/android/material/q/g;->d:Z

    .line 2
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public isStateful()Z
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->g:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    move-result v0

    if-nez v0, :cond_4

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->f:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    move-result v0

    if-nez v0, :cond_4

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->e:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_2

    .line 4
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    move-result v0

    if-nez v0, :cond_4

    :cond_2
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->d:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_3

    .line 5
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    goto :goto_1

    :cond_4
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/material/q/g$c;

    iget-object v1, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    invoke-direct {v0, v1}, Lcom/google/android/material/q/g$c;-><init>(Lcom/google/android/material/q/g$c;)V

    .line 2
    iput-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    return-object p0
.end method

.method protected o(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Landroid/graphics/RectF;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v5, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/q/g;->p(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lcom/google/android/material/q/k;Landroid/graphics/RectF;)V

    return-void
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/google/android/material/q/g;->d:Z

    .line 2
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    return-void
.end method

.method protected onStateChange([I)Z
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/q/g;->d0([I)Z

    move-result p1

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->e0()Z

    move-result v0

    if-nez p1, :cond_1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    if-eqz p1, :cond_2

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->invalidateSelf()V

    :cond_2
    return p1
.end method

.method public r()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/material/q/k;->j()Lcom/google/android/material/q/c;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/google/android/material/q/c;->a(Landroid/graphics/RectF;)F

    move-result v0

    return v0
.end method

.method public s()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/material/q/k;->l()Lcom/google/android/material/q/c;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->t()Landroid/graphics/RectF;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/google/android/material/q/c;->a(Landroid/graphics/RectF;)F

    move-result v0

    return v0
.end method

.method public setAlpha(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->m:I

    if-eq v1, p1, :cond_0

    .line 2
    iput p1, v0, Lcom/google/android/material/q/g$c;->m:I

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/q/g;->M()V

    :cond_0
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iput-object p1, v0, Lcom/google/android/material/q/g$c;->c:Landroid/graphics/ColorFilter;

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->M()V

    return-void
.end method

.method public setShapeAppearanceModel(Lcom/google/android/material/q/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iput-object p1, v0, Lcom/google/android/material/q/g$c;->a:Lcom/google/android/material/q/k;

    .line 2
    invoke-virtual {p0}, Lcom/google/android/material/q/g;->invalidateSelf()V

    return-void
.end method

.method public setTint(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/q/g;->setTintList(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iput-object p1, v0, Lcom/google/android/material/q/g$c;->g:Landroid/content/res/ColorStateList;

    .line 2
    invoke-direct {p0}, Lcom/google/android/material/q/g;->e0()Z

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/q/g;->M()V

    return-void
.end method

.method public setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v1, v0, Lcom/google/android/material/q/g$c;->h:Landroid/graphics/PorterDuff$Mode;

    if-eq v1, p1, :cond_0

    .line 2
    iput-object p1, v0, Lcom/google/android/material/q/g$c;->h:Landroid/graphics/PorterDuff$Mode;

    .line 3
    invoke-direct {p0}, Lcom/google/android/material/q/g;->e0()Z

    .line 4
    invoke-direct {p0}, Lcom/google/android/material/q/g;->M()V

    :cond_0
    return-void
.end method

.method protected t()Landroid/graphics/RectF;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/google/android/material/q/g;->h:Landroid/graphics/RectF;

    iget v2, v0, Landroid/graphics/Rect;->left:I

    int-to-float v2, v2

    iget v3, v0, Landroid/graphics/Rect;->top:I

    int-to-float v3, v3

    iget v4, v0, Landroid/graphics/Rect;->right:I

    int-to-float v4, v4

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    int-to-float v0, v0

    invoke-virtual {v1, v2, v3, v4, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 3
    iget-object v0, p0, Lcom/google/android/material/q/g;->h:Landroid/graphics/RectF;

    return-object v0
.end method

.method public v()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v0, v0, Lcom/google/android/material/q/g$c;->o:F

    return v0
.end method

.method public w()Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget-object v0, v0, Lcom/google/android/material/q/g$c;->d:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public x()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v0, v0, Lcom/google/android/material/q/g$c;->n:F

    return v0
.end method

.method public y()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->s:I

    int-to-double v1, v1

    iget v0, v0, Lcom/google/android/material/q/g$c;->t:I

    int-to-double v3, v0

    .line 2
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    mul-double v1, v1, v3

    double-to-int v0, v1

    return v0
.end method

.method public z()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g;->a:Lcom/google/android/material/q/g$c;

    iget v1, v0, Lcom/google/android/material/q/g$c;->s:I

    int-to-double v1, v1

    iget v0, v0, Lcom/google/android/material/q/g$c;->t:I

    int-to-double v3, v0

    .line 2
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    mul-double v1, v1, v3

    double-to-int v0, v1

    return v0
.end method
