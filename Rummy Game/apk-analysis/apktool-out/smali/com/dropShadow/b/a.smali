.class public Lcom/dropShadow/b/a;
.super Lcom/facebook/react/views/view/ReactViewGroup;
.source "DropShadowLayout.java"


# instance fields
.field a:I

.field b:F

.field c:F

.field d:F

.field e:F

.field f:F

.field g:F

.field h:Landroid/graphics/Bitmap;

.field i:Landroid/graphics/Bitmap;

.field final j:Landroid/graphics/Paint;

.field final k:Landroid/graphics/Paint;

.field final l:Landroid/graphics/Canvas;

.field m:Z

.field n:Z

.field o:Z

.field p:Z

.field q:Z

.field r:Z

.field s:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/views/view/ReactViewGroup;-><init>(Landroid/content/Context;)V

    .line 2
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/4 v0, 0x1

    invoke-static {v0, v0, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lcom/dropShadow/b/a;->h:Landroid/graphics/Bitmap;

    .line 3
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v0, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    .line 4
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/dropShadow/b/a;->j:Landroid/graphics/Paint;

    .line 5
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/dropShadow/b/a;->k:Landroid/graphics/Paint;

    .line 6
    new-instance p1, Landroid/graphics/Canvas;

    iget-object v0, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    invoke-direct {p1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iput-object p1, p0, Lcom/dropShadow/b/a;->l:Landroid/graphics/Canvas;

    return-void
.end method


# virtual methods
.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/dropShadow/b/a;->s:Z

    if-eqz v0, :cond_4

    .line 2
    iget-boolean v0, p0, Lcom/dropShadow/b/a;->m:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 3
    iget-boolean v0, p0, Lcom/dropShadow/b/a;->o:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    invoke-virtual {v0, v1}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/dropShadow/b/a;->l:Landroid/graphics/Canvas;

    invoke-super {p0, v0}, Lcom/facebook/react/views/view/ReactViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 5
    iput-boolean v1, p0, Lcom/dropShadow/b/a;->m:Z

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->o:Z

    .line 7
    :cond_1
    iget-boolean v0, p0, Lcom/dropShadow/b/a;->r:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lcom/dropShadow/b/a;->p:Z

    if-eqz v0, :cond_3

    .line 8
    iget-boolean v0, p0, Lcom/dropShadow/b/a;->n:Z

    if-eqz v0, :cond_2

    .line 9
    iget-object v0, p0, Lcom/dropShadow/b/a;->h:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 10
    iget-object v0, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    iget-object v3, p0, Lcom/dropShadow/b/a;->k:Landroid/graphics/Paint;

    invoke-virtual {v0, v3, v2}, Landroid/graphics/Bitmap;->extractAlpha(Landroid/graphics/Paint;[I)Landroid/graphics/Bitmap;

    move-result-object v0

    iput-object v0, p0, Lcom/dropShadow/b/a;->h:Landroid/graphics/Bitmap;

    .line 11
    iput-boolean v1, p0, Lcom/dropShadow/b/a;->n:Z

    .line 12
    :cond_2
    iget v0, p0, Lcom/dropShadow/b/a;->d:F

    iget-object v1, p0, Lcom/dropShadow/b/a;->h:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    iget-object v3, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    sub-int/2addr v1, v3

    div-int/lit8 v1, v1, 0x2

    int-to-float v1, v1

    sub-float/2addr v0, v1

    iput v0, p0, Lcom/dropShadow/b/a;->f:F

    .line 13
    iget v0, p0, Lcom/dropShadow/b/a;->e:F

    iget-object v1, p0, Lcom/dropShadow/b/a;->h:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    iget-object v3, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    sub-int/2addr v1, v3

    div-int/lit8 v1, v1, 0x2

    int-to-float v1, v1

    sub-float/2addr v0, v1

    iput v0, p0, Lcom/dropShadow/b/a;->g:F

    .line 14
    iget-object v1, p0, Lcom/dropShadow/b/a;->h:Landroid/graphics/Bitmap;

    iget v3, p0, Lcom/dropShadow/b/a;->f:F

    iget-object v4, p0, Lcom/dropShadow/b/a;->j:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v3, v0, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 15
    :cond_3
    iget-object v0, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 16
    :cond_4
    invoke-super {p0, p1}, Lcom/facebook/react/views/view/ReactViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public invalidate()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->m:Z

    .line 2
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->n:Z

    .line 3
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    return-void
.end method

.method public invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->m:Z

    .line 2
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->n:Z

    .line 3
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;

    move-result-object p1

    return-object p1
.end method

.method public onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->m:Z

    .line 2
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->n:Z

    .line 3
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    .line 4
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DrawAllocation"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    .line 2
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    .line 3
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->setMeasuredDimension(II)V

    const/4 v0, 0x0

    if-lez p1, :cond_0

    if-lez p2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 4
    :goto_0
    iput-boolean v1, p0, Lcom/dropShadow/b/a;->s:Z

    if-eqz v1, :cond_2

    .line 5
    iget-object v1, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    if-ne v1, p1, :cond_1

    iget-object v1, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    if-ne v1, p2, :cond_1

    return-void

    .line 6
    :cond_1
    iget-object v1, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 7
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->o:Z

    .line 8
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p1, p2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lcom/dropShadow/b/a;->i:Landroid/graphics/Bitmap;

    .line 9
    iget-object p2, p0, Lcom/dropShadow/b/a;->l:Landroid/graphics/Canvas;

    invoke-virtual {p2, p1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 10
    :cond_2
    invoke-virtual {p0}, Lcom/dropShadow/b/a;->invalidate()V

    return-void
.end method

.method public setShadowColor(Ljava/lang/Integer;)V
    .locals 3

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 1
    :goto_0
    iput-boolean v0, p0, Lcom/dropShadow/b/a;->r:Z

    if-eqz v0, :cond_1

    .line 2
    iget v0, p0, Lcom/dropShadow/b/a;->a:I

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq v0, v1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/dropShadow/b/a;->j:Landroid/graphics/Paint;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 4
    iget-object v0, p0, Lcom/dropShadow/b/a;->j:Landroid/graphics/Paint;

    const/high16 v1, 0x437f0000    # 255.0f

    iget v2, p0, Lcom/dropShadow/b/a;->c:F

    mul-float v2, v2, v1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/dropShadow/b/a;->a:I

    .line 6
    :cond_1
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    return-void
.end method

.method public setShadowOffset(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 4

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const-string v2, "width"

    .line 1
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v2

    double-to-float v2, v2

    iput v2, p0, Lcom/dropShadow/b/a;->d:F

    goto :goto_1

    .line 2
    :cond_1
    iput v1, p0, Lcom/dropShadow/b/a;->d:F

    :goto_1
    if-eqz v0, :cond_2

    const-string v0, "height"

    .line 3
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float p1, v0

    iput p1, p0, Lcom/dropShadow/b/a;->e:F

    goto :goto_2

    .line 4
    :cond_2
    iput v1, p0, Lcom/dropShadow/b/a;->e:F

    .line 5
    :goto_2
    iget p1, p0, Lcom/dropShadow/b/a;->d:F

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float p1, p1, v0

    iput p1, p0, Lcom/dropShadow/b/a;->d:F

    .line 6
    iget p1, p0, Lcom/dropShadow/b/a;->e:F

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float p1, p1, v0

    iput p1, p0, Lcom/dropShadow/b/a;->e:F

    .line 7
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    return-void
.end method

.method public setShadowOpacity(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 6

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->isNull()Z

    move-result v2

    if-nez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lcom/dropShadow/b/a;->p:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide v4

    double-to-float p1, v4

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    .line 3
    :goto_1
    iget-boolean v2, p0, Lcom/dropShadow/b/a;->p:Z

    cmpl-float v3, p1, v3

    if-lez v3, :cond_2

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    and-int/2addr v0, v2

    iput-boolean v0, p0, Lcom/dropShadow/b/a;->p:Z

    if-eqz v0, :cond_3

    .line 4
    iget v0, p0, Lcom/dropShadow/b/a;->c:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_3

    .line 5
    iget-object v0, p0, Lcom/dropShadow/b/a;->j:Landroid/graphics/Paint;

    iget v1, p0, Lcom/dropShadow/b/a;->a:I

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    iget-object v0, p0, Lcom/dropShadow/b/a;->j:Landroid/graphics/Paint;

    const/high16 v1, 0x437f0000    # 255.0f

    mul-float v1, v1, p1

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 7
    iput p1, p0, Lcom/dropShadow/b/a;->c:F

    .line 8
    :cond_3
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    return-void
.end method

.method public setShadowRadius(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 6

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_0

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->isNull()Z

    move-result v2

    if-nez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lcom/dropShadow/b/a;->q:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide v4

    double-to-float p1, v4

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    const/high16 v2, 0x40000000    # 2.0f

    mul-float p1, p1, v2

    .line 3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    mul-float p1, p1, v2

    .line 4
    iget-boolean v2, p0, Lcom/dropShadow/b/a;->q:Z

    cmpl-float v3, p1, v3

    if-lez v3, :cond_2

    const/4 v0, 0x1

    :cond_2
    and-int/2addr v0, v2

    iput-boolean v0, p0, Lcom/dropShadow/b/a;->q:Z

    if-eqz v0, :cond_3

    .line 5
    iget v0, p0, Lcom/dropShadow/b/a;->b:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_3

    .line 6
    iget-object v0, p0, Lcom/dropShadow/b/a;->k:Landroid/graphics/Paint;

    new-instance v2, Landroid/graphics/BlurMaskFilter;

    sget-object v3, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    invoke-direct {v2, p1, v3}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 7
    iput p1, p0, Lcom/dropShadow/b/a;->b:F

    .line 8
    iput-boolean v1, p0, Lcom/dropShadow/b/a;->n:Z

    .line 9
    :cond_3
    invoke-super {p0}, Landroid/view/ViewGroup;->invalidate()V

    return-void
.end method
