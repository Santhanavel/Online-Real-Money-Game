.class public Lcom/visa/SensoryBrandingView;
.super Landroid/widget/RelativeLayout;


# static fields
.field private static t:I


# instance fields
.field private a:Landroid/view/View;

.field private b:Landroid/view/View;

.field private c:Landroid/view/View;

.field private d:Landroid/view/View;

.field private e:Landroid/view/View;

.field private f:Landroid/view/View;

.field private g:Landroid/view/View;

.field private h:Landroidx/appcompat/widget/AppCompatImageView;

.field private i:Landroidx/appcompat/widget/AppCompatImageView;

.field private j:Lcom/visa/Trapezoid;

.field private k:Lcom/visa/Trapezoid;

.field private l:Landroid/widget/RelativeLayout;

.field private m:Landroid/content/Context;

.field private n:Landroid/util/AttributeSet;

.field private o:Z

.field private p:I

.field private q:Z

.field private r:Z

.field private s:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/visa/SensoryBrandingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lcom/visa/SensoryBrandingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x0

    iput-boolean p3, p0, Lcom/visa/SensoryBrandingView;->o:Z

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/visa/R$color;->visa_blue:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iput v0, p0, Lcom/visa/SensoryBrandingView;->p:I

    iput-boolean p3, p0, Lcom/visa/SensoryBrandingView;->q:Z

    const/4 p3, 0x1

    iput-boolean p3, p0, Lcom/visa/SensoryBrandingView;->r:Z

    iput-boolean p3, p0, Lcom/visa/SensoryBrandingView;->s:Z

    iput-object p1, p0, Lcom/visa/SensoryBrandingView;->m:Landroid/content/Context;

    iput-object p2, p0, Lcom/visa/SensoryBrandingView;->n:Landroid/util/AttributeSet;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->a()V

    return-void
.end method

.method private a()V
    .locals 0

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->e()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->g()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->h()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->i()V

    return-void
.end method

.method private b(Landroid/view/View;Z)V
    .locals 13

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    const/4 p2, -0x2

    const/4 p2, 0x1

    const/4 v1, -0x2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    const/4 v1, 0x2

    :goto_0
    new-instance v2, Landroid/view/animation/AnimationSet;

    invoke-direct {v2, v0}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    const/4 v3, 0x0

    const/high16 v4, 0x3f800000    # 1.0f

    const/high16 v5, 0x3f800000    # 1.0f

    const/high16 v6, 0x3f800000    # 1.0f

    const/4 v7, 0x1

    int-to-float v8, p2

    const/4 v9, 0x1

    const/high16 v10, 0x3f800000    # 1.0f

    const-wide/16 v11, 0x55

    invoke-static/range {v3 .. v12}, Lcom/visa/a;->a(FFFFIFIFJ)Landroid/view/animation/Animation;

    move-result-object p2

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x1

    int-to-float v6, v1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x16e

    invoke-static/range {v3 .. v12}, Lcom/visa/a;->d(IFIFIFIFJ)Landroid/view/animation/Animation;

    move-result-object v0

    const-wide/16 v3, 0x55

    invoke-virtual {v0, v3, v4}, Landroid/view/animation/Animation;->setStartOffset(J)V

    invoke-virtual {v2, p2}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v2, v0}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    const-wide/16 v0, 0x4b

    invoke-virtual {v2, v0, v1}, Landroid/view/animation/AnimationSet;->setStartOffset(J)V

    new-instance p2, Lcom/visa/SensoryBrandingView$b;

    invoke-direct {p2, p0, p1}, Lcom/visa/SensoryBrandingView$b;-><init>(Lcom/visa/SensoryBrandingView;Landroid/view/View;)V

    invoke-virtual {v2, p2}, Landroid/view/animation/AnimationSet;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    invoke-virtual {p1, v2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    return-void
.end method

.method private c(Lcom/visa/SensoryBrandingCompletionHandler;)V
    .locals 2

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    iget v1, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-static {v0, v1}, Lcom/visa/b;->b(Landroid/content/Context;I)Z

    move-result v0

    if-nez v0, :cond_1

    if-eqz p1, :cond_0

    new-instance v0, Ljava/lang/Error;

    const-string v1, "Invalid background color selected, contrast levels are below 3:1 against #FFFFFF and #1A1F71"

    invoke-direct {v0, v1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lcom/visa/SensoryBrandingCompletionHandler;->onComplete(Ljava/lang/Error;)V

    :cond_0
    return-void

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/visa/SensoryBrandingView;->o:Z

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->l()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->i()V

    invoke-direct {p0, p1}, Lcom/visa/SensoryBrandingView;->f(Lcom/visa/SensoryBrandingCompletionHandler;)V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->o()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->j()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->r()V

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->isCheckMarkShown()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->s()V

    :cond_2
    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->isHapticFeedbackEnabled()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->n()V

    :cond_3
    return-void
.end method

.method static synthetic d(Lcom/visa/SensoryBrandingView;Z)Z
    .locals 0

    iput-boolean p1, p0, Lcom/visa/SensoryBrandingView;->o:Z

    return p1
.end method

.method private e()V
    .locals 3

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->m:Landroid/content/Context;

    const-string v1, "layout_inflater"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    if-eqz v0, :cond_0

    sget v1, Lcom/visa/R$layout;->sensory_branding:I

    const/4 v2, 0x1

    invoke-virtual {v0, v1, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    :cond_0
    return-void
.end method

.method private f(Lcom/visa/SensoryBrandingCompletionHandler;)V
    .locals 10

    const v0, 0x3f605d56

    const/high16 v1, 0x3f800000    # 1.0f

    const v2, 0x3f605d56

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x1

    const/high16 v5, 0x3f000000    # 0.5f

    const/4 v6, 0x1

    const/high16 v7, 0x3f000000    # 0.5f

    const-wide/16 v8, 0x758

    invoke-static/range {v0 .. v9}, Lcom/visa/a;->a(FFFFIFIFJ)Landroid/view/animation/Animation;

    move-result-object v0

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->l:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->startAnimation(Landroid/view/animation/Animation;)V

    new-instance v1, Lcom/visa/SensoryBrandingView$a;

    invoke-direct {v1, p0, p1}, Lcom/visa/SensoryBrandingView$a;-><init>(Lcom/visa/SensoryBrandingView;Lcom/visa/SensoryBrandingCompletionHandler;)V

    invoke-virtual {v0, v1}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    return-void
.end method

.method private g()V
    .locals 3

    sget v0, Lcom/visa/R$id;->top_flag_constrained:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->b:Landroid/view/View;

    sget v0, Lcom/visa/R$id;->top_flag_constrained_small:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->c:Landroid/view/View;

    sget v0, Lcom/visa/R$id;->bottom_flag_constrained:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->e:Landroid/view/View;

    sget v0, Lcom/visa/R$id;->bottom_flag_constrained_small:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->f:Landroid/view/View;

    sget v0, Lcom/visa/R$id;->top_flag:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    sget v0, Lcom/visa/R$id;->bottom_flag:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    sget v0, Lcom/visa/R$id;->visa_logo:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/AppCompatImageView;

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->h:Landroidx/appcompat/widget/AppCompatImageView;

    sget v0, Lcom/visa/R$id;->right_overlay:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/visa/Trapezoid;

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->k:Lcom/visa/Trapezoid;

    sget v0, Lcom/visa/R$id;->left_overlay:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/visa/Trapezoid;

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    sget v0, Lcom/visa/R$id;->container:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->l:Landroid/widget/RelativeLayout;

    sget v0, Lcom/visa/R$id;->hide_mask:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->g:Landroid/view/View;

    sget v0, Lcom/visa/R$id;->checkmark:I

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/AppCompatImageView;

    iput-object v0, p0, Lcom/visa/SensoryBrandingView;->i:Landroidx/appcompat/widget/AppCompatImageView;

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->k:Lcom/visa/Trapezoid;

    const-wide/high16 v1, 0x4051000000000000L    # 68.0

    invoke-virtual {v0, v1, v2}, Lcom/visa/Trapezoid;->b(D)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    invoke-virtual {v0, v1, v2}, Lcom/visa/Trapezoid;->b(D)V

    return-void
.end method

.method private getConfirmationImgHeight()I
    .locals 1

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getConfirmationImgWidth()I

    move-result v0

    return v0
.end method

.method private getConfirmationImgWidth()I
    .locals 1

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoHeight()I

    move-result v0

    return v0
.end method

.method private getFlagHeight()I
    .locals 4

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3fb70a3d70a3d70aL    # 0.09

    mul-double v0, v0, v2

    double-to-int v0, v0

    return v0
.end method

.method private getFlagWidth()I
    .locals 1

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoWidth()I

    move-result v0

    return v0
.end method

.method private getGradientForBottomConstrainedFlag()Landroid/graphics/drawable/GradientDrawable;
    .locals 5

    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    sget-object v1, Landroid/graphics/drawable/GradientDrawable$Orientation;->RIGHT_LEFT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const/4 v2, 0x2

    new-array v2, v2, [I

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->getBackdropColor()I

    move-result v3

    const/4 v4, 0x0

    aput v3, v2, v4

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x106000d

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    const/4 v4, 0x1

    aput v3, v2, v4

    invoke-direct {v0, v1, v2}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    return-object v0
.end method

.method private getGradientForTopConstrainedFlag()Landroid/graphics/drawable/GradientDrawable;
    .locals 5

    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    sget-object v1, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const/4 v2, 0x2

    new-array v2, v2, [I

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->getBackdropColor()I

    move-result v3

    const/4 v4, 0x0

    aput v3, v2, v4

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x106000d

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    const/4 v4, 0x1

    aput v3, v2, v4

    invoke-direct {v0, v1, v2}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    return-object v0
.end method

.method private getHideMaskParamsHeight()I
    .locals 1

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getHideMaskParamsWidth()I

    move-result v0

    return v0
.end method

.method private getHideMaskParamsWidth()I
    .locals 2

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoWidth()I

    move-result v0

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoHeight()I

    move-result v1

    mul-int v0, v0, v0

    mul-int v1, v1, v1

    add-int/2addr v0, v1

    int-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    double-to-int v0, v0

    return v0
.end method

.method private getLogoHeight()I
    .locals 4

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoWidth()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3fd47ae147ae147bL    # 0.32

    mul-double v0, v0, v2

    double-to-int v0, v0

    return v0
.end method

.method private getLogoWidth()I
    .locals 1

    sget v0, Lcom/visa/SensoryBrandingView;->t:I

    return v0
.end method

.method private getOverlayHeight()I
    .locals 1

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoWidth()I

    move-result v0

    return v0
.end method

.method private getOverlayWidth()I
    .locals 1

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    return v0
.end method

.method private getScreenWidth()I
    .locals 1

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    return v0
.end method

.method private h()V
    .locals 4

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->n:Landroid/util/AttributeSet;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->m:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->n:Landroid/util/AttributeSet;

    sget-object v2, Lcom/visa/R$styleable;->SensoryBrandingView:[I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3, v3}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    :try_start_0
    sget v1, Lcom/visa/R$styleable;->SensoryBrandingView_soundEnabled:I

    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, Lcom/visa/SensoryBrandingView;->r:Z

    sget v1, Lcom/visa/R$styleable;->SensoryBrandingView_backdropColor:I

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->getBackdropColor()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-virtual {p0, v1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    sget v1, Lcom/visa/R$styleable;->SensoryBrandingView_constrainedFlags:I

    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, Lcom/visa/SensoryBrandingView;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    throw v1

    :cond_0
    :goto_0
    return-void
.end method

.method private i()V
    .locals 3

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagWidth()I

    move-result v0

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    iput v0, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v2, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    iput v0, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v2, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->c:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v2, p0, Lcom/visa/SensoryBrandingView;->c:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->f:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v2, p0, Lcom/visa/SensoryBrandingView;->f:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->b:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    iput v0, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v2

    iput v2, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v2, p0, Lcom/visa/SensoryBrandingView;->b:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->e:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    iput v0, v1, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v0

    iput v0, v1, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->e:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->h:Landroidx/appcompat/widget/AppCompatImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoWidth()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getLogoHeight()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->topMargin:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getFlagHeight()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->bottomMargin:I

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->h:Landroidx/appcompat/widget/AppCompatImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->g:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getHideMaskParamsWidth()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getHideMaskParamsHeight()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->g:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->k:Lcom/visa/Trapezoid;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getOverlayWidth()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getOverlayHeight()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->k:Lcom/visa/Trapezoid;

    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getOverlayWidth()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getOverlayHeight()I

    move-result v1

    iput v1, v0, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->i:Landroidx/appcompat/widget/AppCompatImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getConfirmationImgWidth()I

    move-result v1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->i:Landroidx/appcompat/widget/AppCompatImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getConfirmationImgHeight()I

    move-result v1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    return-void
.end method

.method private j()V
    .locals 0

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->k()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->p()V

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->q()V

    return-void
.end method

.method private k()V
    .locals 3

    iget-boolean v0, p0, Lcom/visa/SensoryBrandingView;->q:Z

    const/4 v1, 0x4

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->b:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->e:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->c:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->f:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->b:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->e:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->c:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->f:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :goto_0
    return-void
.end method

.method private l()V
    .locals 4

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->k:Lcom/visa/Trapezoid;

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->getBackdropColor()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/visa/Trapezoid;->c(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->getBackdropColor()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/visa/Trapezoid;->c(I)V

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->hasConstrainedFlags()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->b:Landroid/view/View;

    iget v1, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->e:Landroid/view/View;

    iget v1, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->c:Landroid/view/View;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getGradientForTopConstrainedFlag()Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->f:Landroid/view/View;

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getGradientForBottomConstrainedFlag()Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/visa/R$color;->visa_blue:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget v2, Lcom/visa/R$color;->white:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lcom/visa/R$color;->dark_blue:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    iget v3, p0, Lcom/visa/SensoryBrandingView;->p:I

    if-ne v3, v0, :cond_1

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget v2, Lcom/visa/R$drawable;->gradient_orange:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget v2, Lcom/visa/R$drawable;->gradient_blue:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->h:Landroidx/appcompat/widget/AppCompatImageView;

    sget v1, Lcom/visa/R$drawable;->visa_logo_white:I

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->i:Landroidx/appcompat/widget/AppCompatImageView;

    sget v1, Lcom/visa/R$drawable;->animated_check_mark_white:I

    :goto_1
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    goto :goto_3

    :cond_1
    if-ne v3, v1, :cond_2

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/visa/R$color;->visa_gold:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    :goto_2
    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->h:Landroidx/appcompat/widget/AppCompatImageView;

    sget v1, Lcom/visa/R$drawable;->visa_logo_dark_blue:I

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->i:Landroidx/appcompat/widget/AppCompatImageView;

    sget v1, Lcom/visa/R$drawable;->animated_check_mark_dark_blue:I

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    iget v3, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-static {v0, v3}, Lcom/visa/b;->a(Landroid/content/Context;I)I

    move-result v0

    if-ne v0, v2, :cond_3

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    goto :goto_0

    :goto_3
    return-void
.end method

.method private m()V
    .locals 2

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->l:Landroid/widget/RelativeLayout;

    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->clearAnimation()V

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->l:Landroid/widget/RelativeLayout;

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->l:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->clearAnimation()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method private n()V
    .locals 3

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "vibrator"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Vibrator;

    if-eqz v0, :cond_0

    const/16 v1, 0x8

    new-array v1, v1, [J

    fill-array-data v1, :array_0

    const/4 v2, -0x1

    invoke-virtual {v0, v1, v2}, Landroid/os/Vibrator;->vibrate([JI)V

    :cond_0
    return-void

    :array_0
    .array-data 8
        0x0
        0x66
        0x30
        0x72
        0xb3
        0x54
        0x3c
        0x5a
    .end array-data
.end method

.method private o()V
    .locals 12

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->h:Landroidx/appcompat/widget/AppCompatImageView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    const/high16 v1, 0x43340000    # 180.0f

    invoke-virtual {v0, v1}, Landroid/view/View;->setRotation(F)V

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0xce

    invoke-static/range {v2 .. v11}, Lcom/visa/a;->d(IFIFIFIFJ)Landroid/view/animation/Animation;

    move-result-object v0

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->k:Lcom/visa/Trapezoid;

    invoke-virtual {v1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    const/high16 v5, -0x40800000    # -1.0f

    invoke-static/range {v2 .. v11}, Lcom/visa/a;->d(IFIFIFIFJ)Landroid/view/animation/Animation;

    move-result-object v0

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    invoke-virtual {v1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    return-void
.end method

.method private p()V
    .locals 2

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->a:Landroid/view/View;

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1}, Lcom/visa/SensoryBrandingView;->b(Landroid/view/View;Z)V

    return-void
.end method

.method private q()V
    .locals 2

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->d:Landroid/view/View;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lcom/visa/SensoryBrandingView;->b(Landroid/view/View;Z)V

    return-void
.end method

.method private r()V
    .locals 11

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->g:Landroid/view/View;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->g:Landroid/view/View;

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->getBackdropColor()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    const/4 v2, 0x0

    const/high16 v3, 0x41b00000    # 22.0f

    const/4 v4, 0x1

    const/high16 v5, 0x3f000000    # 0.5f

    const/4 v6, 0x1

    const/high16 v7, 0x3f000000    # 0.5f

    const-wide/16 v8, 0x0

    invoke-static/range {v2 .. v9}, Lcom/visa/a;->b(FFIFIFJ)Landroid/view/animation/Animation;

    move-result-object v0

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    const/high16 v3, 0x3f800000    # 1.0f

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x1

    const/high16 v6, 0x3f000000    # 0.5f

    const/4 v7, 0x1

    const/high16 v8, 0x3f000000    # 0.5f

    const-wide/16 v9, 0xf5

    invoke-static/range {v1 .. v10}, Lcom/visa/a;->a(FFFFIFIFJ)Landroid/view/animation/Animation;

    move-result-object v1

    new-instance v2, Landroid/view/animation/AnimationSet;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    invoke-virtual {v2, v1}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v2, v0}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    const-wide/16 v0, 0x2b7

    invoke-virtual {v2, v0, v1}, Landroid/view/animation/AnimationSet;->setStartOffset(J)V

    iget-object v0, p0, Lcom/visa/SensoryBrandingView;->g:Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    return-void
.end method

.method private s()V
    .locals 13

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    const-wide/16 v2, 0x1e9

    invoke-static {v0, v1, v2, v3}, Lcom/visa/a;->c(FFJ)Landroid/view/animation/Animation;

    move-result-object v2

    const-wide/16 v3, 0x2ca

    invoke-virtual {v2, v3, v4}, Landroid/view/animation/Animation;->setStartOffset(J)V

    const/high16 v5, 0x42a00000    # 80.0f

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/high16 v8, 0x3f000000    # 0.5f

    const/4 v9, 0x1

    const/high16 v10, 0x3f000000    # 0.5f

    const-wide/16 v11, 0x18b

    invoke-static/range {v5 .. v12}, Lcom/visa/a;->b(FFIFIFJ)Landroid/view/animation/Animation;

    move-result-object v3

    const-wide/16 v4, 0x328

    invoke-virtual {v3, v4, v5}, Landroid/view/animation/Animation;->setStartOffset(J)V

    new-instance v4, Landroid/view/animation/AlphaAnimation;

    invoke-direct {v4, v1, v0}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    const-wide/16 v0, 0x664

    invoke-virtual {v4, v0, v1}, Landroid/view/animation/Animation;->setStartOffset(J)V

    const-wide/16 v0, 0xf4

    invoke-virtual {v4, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    new-instance v0, Landroid/view/animation/AnimationSet;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    invoke-virtual {v0, v2}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v0, v3}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v0, v4}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/animation/AnimationSet;->setFillAfter(Z)V

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->i:Landroidx/appcompat/widget/AppCompatImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Animatable;

    invoke-interface {v1}, Landroid/graphics/drawable/Animatable;->start()V

    iget-object v1, p0, Lcom/visa/SensoryBrandingView;->i:Landroidx/appcompat/widget/AppCompatImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->startAnimation(Landroid/view/animation/Animation;)V

    return-void
.end method


# virtual methods
.method public animate()Landroid/view/ViewPropertyAnimator;
    .locals 2

    iget-boolean v0, p0, Lcom/visa/SensoryBrandingView;->o:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-direct {p0, v1}, Lcom/visa/SensoryBrandingView;->c(Lcom/visa/SensoryBrandingCompletionHandler;)V

    :cond_0
    return-object v1
.end method

.method public animate(Lcom/visa/SensoryBrandingCompletionHandler;)V
    .locals 2

    iget-boolean v0, p0, Lcom/visa/SensoryBrandingView;->o:Z

    if-nez v0, :cond_0

    invoke-direct {p0, p1}, Lcom/visa/SensoryBrandingView;->c(Lcom/visa/SensoryBrandingCompletionHandler;)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/Error;

    const-string v1, "Previous animation still in progress, cannot start a new animation."

    invoke-direct {v0, v1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, v0}, Lcom/visa/SensoryBrandingCompletionHandler;->onComplete(Ljava/lang/Error;)V

    :goto_0
    return-void
.end method

.method public getBackdropColor()I
    .locals 1

    iget v0, p0, Lcom/visa/SensoryBrandingView;->p:I

    return v0
.end method

.method public hasConstrainedFlags()Z
    .locals 1

    iget-boolean v0, p0, Lcom/visa/SensoryBrandingView;->q:Z

    return v0
.end method

.method public isCheckMarkShown()Z
    .locals 1

    iget-boolean v0, p0, Lcom/visa/SensoryBrandingView;->s:Z

    return v0
.end method

.method public isSoundEnabled()Z
    .locals 1

    iget-boolean v0, p0, Lcom/visa/SensoryBrandingView;->r:Z

    return v0
.end method

.method protected onLayout(ZIIII)V
    .locals 2

    const/4 p1, 0x0

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_0

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, p2, p3, p4, p5}, Landroid/view/View;->layout(IIII)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lcom/visa/SensoryBrandingView;->l:Landroid/widget/RelativeLayout;

    invoke-virtual {p2, p1}, Landroid/widget/RelativeLayout;->setTop(I)V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 7

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p2

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->getScreenWidth()I

    move-result v2

    int-to-double v2, v2

    iget-boolean v4, p0, Lcom/visa/SensoryBrandingView;->q:Z

    if-eqz v4, :cond_0

    const-wide v4, 0x3fc999999999999aL    # 0.2

    goto :goto_0

    :cond_0
    const-wide v4, 0x3fd6666666666666L    # 0.35

    :goto_0
    mul-double v4, v4, v2

    double-to-int v4, v4

    const-wide v5, 0x3fd999999999999aL    # 0.4

    mul-double v2, v2, v5

    double-to-int v2, v2

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    if-ge v0, v4, :cond_2

    :goto_1
    move v0, v4

    goto :goto_2

    :cond_2
    move v4, v0

    if-le v0, v2, :cond_3

    move v0, v2

    :cond_3
    :goto_2
    int-to-double v2, v0

    const-wide/high16 v5, 0x3fe8000000000000L    # 0.75

    mul-double v2, v2, v5

    double-to-int p1, v2

    const/high16 v2, -0x80000000

    const/high16 v3, 0x40000000    # 2.0f

    if-eq p2, v2, :cond_5

    if-eq p2, v3, :cond_4

    goto :goto_3

    :cond_4
    if-ge v1, p1, :cond_6

    goto :goto_3

    :cond_5
    if-ge v1, p1, :cond_6

    :goto_3
    move v1, p1

    :cond_6
    sput v0, Lcom/visa/SensoryBrandingView;->t:I

    invoke-virtual {p0, v4, v1}, Landroid/widget/RelativeLayout;->setMeasuredDimension(II)V

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getMeasuredWidth()I

    move-result p1

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getChildCount()I

    move-result p2

    div-int/2addr p1, p2

    invoke-static {p1, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getMeasuredHeight()I

    move-result p2

    invoke-static {p2, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    const/4 v0, 0x0

    :goto_4
    invoke-virtual {p0}, Landroid/widget/RelativeLayout;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_7

    invoke-virtual {p0, v0}, Landroid/widget/RelativeLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, p1, p2}, Landroid/view/View;->measure(II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_7
    return-void
.end method

.method public setBackdropColor(I)V
    .locals 2

    iput p1, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-virtual {p0, p1}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->g:Landroid/view/View;

    iget v0, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->h:Landroidx/appcompat/widget/AppCompatImageView;

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->j:Lcom/visa/Trapezoid;

    iget v1, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-virtual {p1, v1}, Lcom/visa/Trapezoid;->c(I)V

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->k:Lcom/visa/Trapezoid;

    iget v1, p0, Lcom/visa/SensoryBrandingView;->p:I

    invoke-virtual {p1, v1}, Lcom/visa/Trapezoid;->c(I)V

    invoke-virtual {p0}, Lcom/visa/SensoryBrandingView;->hasConstrainedFlags()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->b:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->e:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->c:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lcom/visa/SensoryBrandingView;->f:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_0
    iget-boolean p1, p0, Lcom/visa/SensoryBrandingView;->o:Z

    if-eqz p1, :cond_1

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->m()V

    :cond_1
    return-void
.end method

.method public setCheckMarkShown(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/visa/SensoryBrandingView;->s:Z

    iget-boolean p1, p0, Lcom/visa/SensoryBrandingView;->o:Z

    if-eqz p1, :cond_0

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->m()V

    :cond_0
    return-void
.end method

.method public setConstrainedFlags(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/visa/SensoryBrandingView;->q:Z

    iget-boolean p1, p0, Lcom/visa/SensoryBrandingView;->o:Z

    if-eqz p1, :cond_0

    invoke-direct {p0}, Lcom/visa/SensoryBrandingView;->m()V

    :cond_0
    return-void
.end method

.method public setSoundEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/visa/SensoryBrandingView;->r:Z

    return-void
.end method
