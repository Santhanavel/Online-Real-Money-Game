.class public Landroidx/cardview/a/a;
.super Landroid/widget/FrameLayout;
.source "CardView.java"


# static fields
.field private static final e:Landroidx/cardview/a/f;


# instance fields
.field private a:Z

.field private b:Z

.field final c:Landroid/graphics/Rect;

.field private final d:Landroidx/cardview/a/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-lt v0, v1, :cond_0

    .line 2
    new-instance v0, Landroidx/cardview/a/c;

    invoke-direct {v0}, Landroidx/cardview/a/c;-><init>()V

    sput-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    goto :goto_0

    :cond_0
    const/16 v1, 0x11

    if-lt v0, v1, :cond_1

    .line 3
    new-instance v0, Landroidx/cardview/a/b;

    invoke-direct {v0}, Landroidx/cardview/a/b;-><init>()V

    sput-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    goto :goto_0

    .line 4
    :cond_1
    new-instance v0, Landroidx/cardview/a/d;

    invoke-direct {v0}, Landroidx/cardview/a/d;-><init>()V

    sput-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    .line 5
    :goto_0
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    invoke-interface {v0}, Landroidx/cardview/a/f;->h()V

    return-void
.end method


# virtual methods
.method public getCardBackgroundColor()Landroid/content/res/ColorStateList;
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1}, Landroidx/cardview/a/f;->g(Landroidx/cardview/a/e;)Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getCardElevation()F
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1}, Landroidx/cardview/a/f;->b(Landroidx/cardview/a/e;)F

    move-result v0

    return v0
.end method

.method public getContentPaddingBottom()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/a/a;->c:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    return v0
.end method

.method public getContentPaddingLeft()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/a/a;->c:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->left:I

    return v0
.end method

.method public getContentPaddingRight()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/a/a;->c:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->right:I

    return v0
.end method

.method public getContentPaddingTop()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/a/a;->c:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->top:I

    return v0
.end method

.method public getMaxCardElevation()F
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1}, Landroidx/cardview/a/f;->f(Landroidx/cardview/a/e;)F

    move-result v0

    return v0
.end method

.method public getPreventCornerOverlap()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/cardview/a/a;->b:Z

    return v0
.end method

.method public getRadius()F
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1}, Landroidx/cardview/a/f;->c(Landroidx/cardview/a/e;)F

    move-result v0

    return v0
.end method

.method public getUseCompatPadding()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/cardview/a/a;->a:Z

    return v0
.end method

.method protected onMeasure(II)V
    .locals 5

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    instance-of v0, v0, Landroidx/cardview/a/c;

    if-nez v0, :cond_2

    .line 2
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    const/high16 v2, -0x80000000

    if-eq v0, v2, :cond_0

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    sget-object v3, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v4, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v3, v4}, Landroidx/cardview/a/f;->j(Landroidx/cardview/a/e;)F

    move-result v3

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v3

    double-to-int v3, v3

    .line 4
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    .line 5
    invoke-static {v3, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    .line 6
    :goto_0
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    if-eq v0, v2, :cond_1

    if-eq v0, v1, :cond_1

    goto :goto_1

    .line 7
    :cond_1
    sget-object v1, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v2, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v1, v2}, Landroidx/cardview/a/f;->i(Landroidx/cardview/a/e;)F

    move-result v1

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v1

    double-to-int v1, v1

    .line 8
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    .line 9
    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    .line 10
    :goto_1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    goto :goto_2

    .line 11
    :cond_2
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    :goto_2
    return-void
.end method

.method public setCardBackgroundColor(I)V
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Landroidx/cardview/a/f;->l(Landroidx/cardview/a/e;Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCardBackgroundColor(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 2
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1, p1}, Landroidx/cardview/a/f;->l(Landroidx/cardview/a/e;Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCardElevation(F)V
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1, p1}, Landroidx/cardview/a/f;->e(Landroidx/cardview/a/e;F)V

    return-void
.end method

.method public setMaxCardElevation(F)V
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1, p1}, Landroidx/cardview/a/f;->m(Landroidx/cardview/a/e;F)V

    return-void
.end method

.method public setMinimumHeight(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setMinimumHeight(I)V

    return-void
.end method

.method public setMinimumWidth(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setMinimumWidth(I)V

    return-void
.end method

.method public setPadding(IIII)V
    .locals 0

    return-void
.end method

.method public setPaddingRelative(IIII)V
    .locals 0

    return-void
.end method

.method public setPreventCornerOverlap(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/cardview/a/a;->b:Z

    if-eq p1, v0, :cond_0

    .line 2
    iput-boolean p1, p0, Landroidx/cardview/a/a;->b:Z

    .line 3
    sget-object p1, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v0, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {p1, v0}, Landroidx/cardview/a/f;->k(Landroidx/cardview/a/e;)V

    :cond_0
    return-void
.end method

.method public setRadius(F)V
    .locals 2

    .line 1
    sget-object v0, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v1, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {v0, v1, p1}, Landroidx/cardview/a/f;->a(Landroidx/cardview/a/e;F)V

    return-void
.end method

.method public setUseCompatPadding(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/cardview/a/a;->a:Z

    if-eq v0, p1, :cond_0

    .line 2
    iput-boolean p1, p0, Landroidx/cardview/a/a;->a:Z

    .line 3
    sget-object p1, Landroidx/cardview/a/a;->e:Landroidx/cardview/a/f;

    iget-object v0, p0, Landroidx/cardview/a/a;->d:Landroidx/cardview/a/e;

    invoke-interface {p1, v0}, Landroidx/cardview/a/f;->d(Landroidx/cardview/a/e;)V

    :cond_0
    return-void
.end method
