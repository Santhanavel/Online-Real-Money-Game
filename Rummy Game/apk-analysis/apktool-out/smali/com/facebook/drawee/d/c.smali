.class public Lcom/facebook/drawee/d/c;
.super Landroid/widget/ImageView;
.source "DraweeView.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DH::",
        "Lcom/facebook/drawee/c/b;",
        ">",
        "Landroid/widget/ImageView;"
    }
.end annotation


# static fields
.field private static sGlobalLegacyVisibilityHandlingEnabled:Z = false


# instance fields
.field private mAspectRatio:F

.field private mDraweeHolder:Lcom/facebook/drawee/d/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/drawee/d/b<",
            "TDH;>;"
        }
    .end annotation
.end field

.field private mInitialised:Z

.field private mLegacyVisibilityHandlingEnabled:Z

.field private final mMeasureSpec:Lcom/facebook/drawee/d/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Lcom/facebook/drawee/d/a$a;

    invoke-direct {v0}, Lcom/facebook/drawee/d/a$a;-><init>()V

    iput-object v0, p0, Lcom/facebook/drawee/d/c;->mMeasureSpec:Lcom/facebook/drawee/d/a$a;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/facebook/drawee/d/c;->mInitialised:Z

    .line 5
    iput-boolean v0, p0, Lcom/facebook/drawee/d/c;->mLegacyVisibilityHandlingEnabled:Z

    .line 6
    invoke-direct {p0, p1}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    new-instance p2, Lcom/facebook/drawee/d/a$a;

    invoke-direct {p2}, Lcom/facebook/drawee/d/a$a;-><init>()V

    iput-object p2, p0, Lcom/facebook/drawee/d/c;->mMeasureSpec:Lcom/facebook/drawee/d/a$a;

    const/4 p2, 0x0

    .line 9
    iput p2, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    const/4 p2, 0x0

    .line 10
    iput-boolean p2, p0, Lcom/facebook/drawee/d/c;->mInitialised:Z

    .line 11
    iput-boolean p2, p0, Lcom/facebook/drawee/d/c;->mLegacyVisibilityHandlingEnabled:Z

    .line 12
    invoke-direct {p0, p1}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 13
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 14
    new-instance p2, Lcom/facebook/drawee/d/a$a;

    invoke-direct {p2}, Lcom/facebook/drawee/d/a$a;-><init>()V

    iput-object p2, p0, Lcom/facebook/drawee/d/c;->mMeasureSpec:Lcom/facebook/drawee/d/a$a;

    const/4 p2, 0x0

    .line 15
    iput p2, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    const/4 p2, 0x0

    .line 16
    iput-boolean p2, p0, Lcom/facebook/drawee/d/c;->mInitialised:Z

    .line 17
    iput-boolean p2, p0, Lcom/facebook/drawee/d/c;->mLegacyVisibilityHandlingEnabled:Z

    .line 18
    invoke-direct {p0, p1}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 19
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 20
    new-instance p2, Lcom/facebook/drawee/d/a$a;

    invoke-direct {p2}, Lcom/facebook/drawee/d/a$a;-><init>()V

    iput-object p2, p0, Lcom/facebook/drawee/d/c;->mMeasureSpec:Lcom/facebook/drawee/d/a$a;

    const/4 p2, 0x0

    .line 21
    iput p2, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    const/4 p2, 0x0

    .line 22
    iput-boolean p2, p0, Lcom/facebook/drawee/d/c;->mInitialised:Z

    .line 23
    iput-boolean p2, p0, Lcom/facebook/drawee/d/c;->mLegacyVisibilityHandlingEnabled:Z

    .line 24
    invoke-direct {p0, p1}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    return-void
.end method

.method private init(Landroid/content/Context;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "DraweeView#init"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    iget-boolean v0, p0, Lcom/facebook/drawee/d/c;->mInitialised:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_2

    .line 4
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 5
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_1
    return-void

    :cond_2
    const/4 v0, 0x1

    .line 6
    :try_start_1
    iput-boolean v0, p0, Lcom/facebook/drawee/d/c;->mInitialised:Z

    const/4 v1, 0x0

    .line 7
    invoke-static {v1, p1}, Lcom/facebook/drawee/d/b;->e(Lcom/facebook/drawee/c/b;Landroid/content/Context;)Lcom/facebook/drawee/d/b;

    move-result-object v1

    iput-object v1, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    .line 8
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x15

    if-lt v1, v2, :cond_5

    .line 9
    invoke-virtual {p0}, Landroid/widget/ImageView;->getImageTintList()Landroid/content/res/ColorStateList;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_4

    .line 10
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 11
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_3
    return-void

    .line 12
    :cond_4
    :try_start_2
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    invoke-virtual {p0, v1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 13
    :cond_5
    sget-boolean v1, Lcom/facebook/drawee/d/c;->sGlobalLegacyVisibilityHandlingEnabled:Z

    if-eqz v1, :cond_6

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget p1, p1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    const/16 v1, 0x18

    if-lt p1, v1, :cond_6

    goto :goto_0

    :cond_6
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/facebook/drawee/d/c;->mLegacyVisibilityHandlingEnabled:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 15
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_7

    .line 16
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_7
    return-void

    :catchall_0
    move-exception p1

    .line 17
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 18
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 19
    :cond_8
    throw p1
.end method

.method private maybeOverrideVisibilityHandling()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/facebook/drawee/d/c;->mLegacyVisibilityHandlingEnabled:Z

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {p0}, Landroid/widget/ImageView;->getVisibility()I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    :cond_1
    return-void
.end method

.method public static setGlobalLegacyVisibilityHandlingEnabled(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/facebook/drawee/d/c;->sGlobalLegacyVisibilityHandlingEnabled:Z

    return-void
.end method


# virtual methods
.method protected doAttach()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/d/b;->l()V

    return-void
.end method

.method protected doDetach()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/d/b;->m()V

    return-void
.end method

.method public getAspectRatio()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    return v0
.end method

.method public getController()Lcom/facebook/drawee/c/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/d/b;->g()Lcom/facebook/drawee/c/a;

    move-result-object v0

    return-object v0
.end method

.method public getHierarchy()Lcom/facebook/drawee/c/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TDH;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/d/b;->h()Lcom/facebook/drawee/c/b;

    move-result-object v0

    return-object v0
.end method

.method public getTopLevelDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/d/b;->i()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public hasController()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/d/b;->g()Lcom/facebook/drawee/c/a;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hasHierarchy()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/d/b;->j()Z

    move-result v0

    return v0
.end method

.method protected onAttach()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->doAttach()V

    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onAttachedToWindow()V

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/d/c;->maybeOverrideVisibilityHandling()V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->onAttach()V

    return-void
.end method

.method protected onDetach()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->doDetach()V

    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onDetachedFromWindow()V

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/d/c;->maybeOverrideVisibilityHandling()V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->onDetach()V

    return-void
.end method

.method public onFinishTemporaryDetach()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onFinishTemporaryDetach()V

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/d/c;->maybeOverrideVisibilityHandling()V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->onAttach()V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mMeasureSpec:Lcom/facebook/drawee/d/a$a;

    iput p1, v0, Lcom/facebook/drawee/d/a$a;->a:I

    .line 2
    iput p2, v0, Lcom/facebook/drawee/d/a$a;->b:I

    .line 3
    iget p1, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    .line 4
    invoke-virtual {p0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    .line 5
    invoke-virtual {p0}, Landroid/widget/ImageView;->getPaddingLeft()I

    move-result v1

    invoke-virtual {p0}, Landroid/widget/ImageView;->getPaddingRight()I

    move-result v2

    add-int/2addr v1, v2

    .line 6
    invoke-virtual {p0}, Landroid/widget/ImageView;->getPaddingTop()I

    move-result v2

    invoke-virtual {p0}, Landroid/widget/ImageView;->getPaddingBottom()I

    move-result v3

    add-int/2addr v2, v3

    .line 7
    invoke-static {v0, p1, p2, v1, v2}, Lcom/facebook/drawee/d/a;->b(Lcom/facebook/drawee/d/a$a;FLandroid/view/ViewGroup$LayoutParams;II)V

    .line 8
    iget-object p1, p0, Lcom/facebook/drawee/d/c;->mMeasureSpec:Lcom/facebook/drawee/d/a$a;

    iget p2, p1, Lcom/facebook/drawee/d/a$a;->a:I

    iget p1, p1, Lcom/facebook/drawee/d/a$a;->b:I

    invoke-super {p0, p2, p1}, Landroid/widget/ImageView;->onMeasure(II)V

    return-void
.end method

.method public onStartTemporaryDetach()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onStartTemporaryDetach()V

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/d/c;->maybeOverrideVisibilityHandling()V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->onDetach()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/d/b;->n(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    .line 2
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/ImageView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method protected onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/ImageView;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/d/c;->maybeOverrideVisibilityHandling()V

    return-void
.end method

.method public setAspectRatio(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    cmpl-float v0, p1, v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iput p1, p0, Lcom/facebook/drawee/d/c;->mAspectRatio:F

    .line 3
    invoke-virtual {p0}, Landroid/widget/ImageView;->requestLayout()V

    return-void
.end method

.method public setController(Lcom/facebook/drawee/c/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/d/b;->p(Lcom/facebook/drawee/c/a;)V

    .line 2
    iget-object p1, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {p1}, Lcom/facebook/drawee/d/b;->i()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setHierarchy(Lcom/facebook/drawee/c/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TDH;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/d/b;->q(Lcom/facebook/drawee/c/b;)V

    .line 2
    iget-object p1, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    invoke-virtual {p1}, Lcom/facebook/drawee/d/b;->i()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setImageBitmap(Landroid/graphics/Bitmap;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/d/b;->p(Lcom/facebook/drawee/c/a;)V

    .line 3
    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/d/b;->p(Lcom/facebook/drawee/c/a;)V

    .line 3
    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setImageResource(I)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/d/b;->p(Lcom/facebook/drawee/c/a;)V

    .line 3
    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method public setImageURI(Landroid/net/Uri;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/facebook/drawee/d/c;->init(Landroid/content/Context;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/d/b;->p(Lcom/facebook/drawee/c/a;)V

    .line 3
    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageURI(Landroid/net/Uri;)V

    return-void
.end method

.method public setLegacyVisibilityHandlingEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/drawee/d/c;->mLegacyVisibilityHandlingEnabled:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0}, Lp1/b/d/c/j;->c(Ljava/lang/Object;)Lp1/b/d/c/j$b;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/drawee/d/c;->mDraweeHolder:Lcom/facebook/drawee/d/b;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {v1}, Lcom/facebook/drawee/d/b;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const-string v1, "<no holder set>"

    :goto_0
    const-string v2, "holder"

    invoke-virtual {v0, v2, v1}, Lp1/b/d/c/j$b;->b(Ljava/lang/String;Ljava/lang/Object;)Lp1/b/d/c/j$b;

    .line 3
    invoke-virtual {v0}, Lp1/b/d/c/j$b;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
