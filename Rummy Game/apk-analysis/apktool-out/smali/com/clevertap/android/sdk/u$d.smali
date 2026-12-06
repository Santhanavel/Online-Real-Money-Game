.class Lcom/clevertap/android/sdk/u$d;
.super Ljava/lang/Object;
.source "DeviceInfo.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/clevertap/android/sdk/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "d"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:I

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:I

.field private final f:D

.field private final g:Ljava/lang/String;

.field private final h:Ljava/lang/String;

.field private final i:Ljava/lang/String;

.field private final j:Z

.field private final k:Ljava/lang/String;

.field private final l:Ljava/lang/String;

.field private final m:I

.field private final n:Ljava/lang/String;

.field private final o:D

.field private p:Ljava/lang/String;

.field final synthetic q:Lcom/clevertap/android/sdk/u;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/u;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->F()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->n:Ljava/lang/String;

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->C()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->k:Ljava/lang/String;

    .line 4
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->D()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->l:Ljava/lang/String;

    .line 5
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->y()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->g:Ljava/lang/String;

    .line 6
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->z()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->h:Ljava/lang/String;

    .line 7
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->t()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->c:Ljava/lang/String;

    .line 8
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->s()I

    move-result p1

    iput p1, p0, Lcom/clevertap/android/sdk/u$d;->b:I

    .line 9
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->A()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->i:Ljava/lang/String;

    .line 10
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->r()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->a:Ljava/lang/String;

    .line 11
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->u()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->d:Ljava/lang/String;

    .line 12
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->E()I

    move-result p1

    iput p1, p0, Lcom/clevertap/android/sdk/u$d;->m:I

    .line 13
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->w()D

    move-result-wide v0

    iput-wide v0, p0, Lcom/clevertap/android/sdk/u$d;->f:D

    .line 14
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->x()I

    .line 15
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->G()D

    move-result-wide v0

    iput-wide v0, p0, Lcom/clevertap/android/sdk/u$d;->o:D

    .line 16
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->H()I

    .line 17
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->v()I

    move-result p1

    iput p1, p0, Lcom/clevertap/android/sdk/u$d;->e:I

    .line 18
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->B()Z

    move-result p1

    iput-boolean p1, p0, Lcom/clevertap/android/sdk/u$d;->j:Z

    .line 19
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    if-lt p1, v0, :cond_0

    .line 20
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->q()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/u$d;->p:Ljava/lang/String;

    :cond_0
    return-void
.end method

.method private A()Ljava/lang/String;
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/j0;->m(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private B()Z
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroidx/core/app/l;->i(Landroid/content/Context;)Landroidx/core/app/l;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/core/app/l;->a()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "Runtime exception caused when checking whether notification are enabled or not"

    .line 2
    invoke-static {v1}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    .line 3
    invoke-virtual {v0}, Ljava/lang/RuntimeException;->printStackTrace()V

    const/4 v0, 0x1

    :goto_0
    return v0
.end method

.method private C()Ljava/lang/String;
    .locals 1

    const-string v0, "Android"

    return-object v0
.end method

.method private D()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    return-object v0
.end method

.method private E()I
    .locals 1

    const v0, 0x9dd0

    return v0
.end method

.method private F()Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v1}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    .line 2
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const-string v0, "Unable to get app version"

    .line 3
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method private G()D
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    return-wide v0

    .line 2
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_1

    .line 3
    invoke-interface {v0}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v1}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    .line 5
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getWindowInsets()Landroid/view/WindowInsets;

    move-result-object v2

    .line 6
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemGestures()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object v2

    .line 7
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    iget v3, v2, Landroid/graphics/Insets;->right:I

    sub-int/2addr v0, v3

    iget v2, v2, Landroid/graphics/Insets;->left:I

    sub-int/2addr v0, v2

    .line 8
    iget v1, v1, Landroid/content/res/Configuration;->densityDpi:I

    int-to-float v1, v1

    goto :goto_0

    .line 9
    :cond_1
    new-instance v1, Landroid/util/DisplayMetrics;

    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 10
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 11
    iget v0, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 12
    iget v1, v1, Landroid/util/DisplayMetrics;->xdpi:F

    :goto_0
    int-to-float v0, v0

    div-float/2addr v0, v1

    float-to-double v0, v0

    .line 13
    invoke-direct {p0, v0, v1}, Lcom/clevertap/android/sdk/u$d;->I(D)D

    move-result-wide v0

    return-wide v0
.end method

.method private H()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_1

    .line 3
    invoke-interface {v0}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getWindowInsets()Landroid/view/WindowInsets;

    move-result-object v1

    .line 5
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemGestures()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object v1

    .line 6
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    iget v2, v1, Landroid/graphics/Insets;->right:I

    sub-int/2addr v0, v2

    iget v1, v1, Landroid/graphics/Insets;->left:I

    sub-int/2addr v0, v1

    return v0

    .line 7
    :cond_1
    new-instance v1, Landroid/util/DisplayMetrics;

    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 8
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 9
    iget v0, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    return v0
.end method

.method private I(D)D
    .locals 2

    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    mul-double p1, p1, v0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Math;->round(D)J

    move-result-wide p1

    long-to-double p1, p1

    div-double/2addr p1, v0

    return-wide p1
.end method

.method static synthetic a(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->a:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->i:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic c(Lcom/clevertap/android/sdk/u$d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/clevertap/android/sdk/u$d;->j:Z

    return p0
.end method

.method static synthetic d(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->k:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic e(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->l:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic f(Lcom/clevertap/android/sdk/u$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/clevertap/android/sdk/u$d;->m:I

    return p0
.end method

.method static synthetic g(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->n:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic h(Lcom/clevertap/android/sdk/u$d;)D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/clevertap/android/sdk/u$d;->o:D

    return-wide v0
.end method

.method static synthetic i(Lcom/clevertap/android/sdk/u$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/clevertap/android/sdk/u$d;->b:I

    return p0
.end method

.method static synthetic j(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->c:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic k(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->d:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic l(Lcom/clevertap/android/sdk/u$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/clevertap/android/sdk/u$d;->e:I

    return p0
.end method

.method static synthetic m(Lcom/clevertap/android/sdk/u$d;)D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/clevertap/android/sdk/u$d;->f:D

    return-wide v0
.end method

.method static synthetic n(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->g:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic o(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->p:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic p(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u$d;->h:Ljava/lang/String;

    return-object p0
.end method

.method private q()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "usagestats"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/usage/UsageStatsManager;

    .line 2
    invoke-virtual {v0}, Landroid/app/usage/UsageStatsManager;->getAppStandbyBucket()I

    move-result v0

    const/16 v1, 0xa

    if-eq v0, v1, :cond_4

    const/16 v1, 0x14

    if-eq v0, v1, :cond_3

    const/16 v1, 0x1e

    if-eq v0, v1, :cond_2

    const/16 v1, 0x28

    if-eq v0, v1, :cond_1

    const/16 v1, 0x2d

    if-eq v0, v1, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    const-string v0, "restricted"

    return-object v0

    :cond_1
    const-string v0, "rare"

    return-object v0

    :cond_2
    const-string v0, "frequent"

    return-object v0

    :cond_3
    const-string v0, "working_set"

    return-object v0

    :cond_4
    const-string v0, "active"

    return-object v0
.end method

.method private r()Ljava/lang/String;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x12

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.bluetooth_le"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "ble"

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.bluetooth"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "classic"

    goto :goto_0

    :cond_1
    const-string v0, "none"

    :goto_0
    return-object v0
.end method

.method private s()I
    .locals 3

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v1}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v2}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    .line 2
    iget v0, v1, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const-string v1, "Unable to get app build"

    .line 3
    invoke-static {v1}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    return v0
.end method

.method private t()Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "phone"

    .line 2
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/telephony/TelephonyManager;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private u()Ljava/lang/String;
    .locals 3

    const-string v0, ""

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v1}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v1

    const-string v2, "phone"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/telephony/TelephonyManager;

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {v1}, Landroid/telephony/TelephonyManager;->getSimCountryIso()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    return-object v0
.end method

.method private v()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_1

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    .line 4
    iget v0, v0, Landroid/content/res/Configuration;->densityDpi:I

    return v0

    .line 5
    :cond_1
    new-instance v1, Landroid/util/DisplayMetrics;

    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 6
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 7
    iget v0, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    return v0
.end method

.method private w()D
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    return-wide v0

    .line 2
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_1

    .line 3
    invoke-interface {v0}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v1}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    .line 5
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getWindowInsets()Landroid/view/WindowInsets;

    move-result-object v2

    .line 6
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemGestures()I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object v2

    .line 7
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    iget v3, v2, Landroid/graphics/Insets;->top:I

    sub-int/2addr v0, v3

    iget v2, v2, Landroid/graphics/Insets;->bottom:I

    sub-int/2addr v0, v2

    .line 8
    iget v1, v1, Landroid/content/res/Configuration;->densityDpi:I

    int-to-float v1, v1

    goto :goto_0

    .line 9
    :cond_1
    new-instance v1, Landroid/util/DisplayMetrics;

    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 10
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 11
    iget v0, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 12
    iget v1, v1, Landroid/util/DisplayMetrics;->ydpi:F

    :goto_0
    int-to-float v0, v0

    div-float/2addr v0, v1

    float-to-double v0, v0

    .line 13
    invoke-direct {p0, v0, v1}, Lcom/clevertap/android/sdk/u$d;->I(D)D

    move-result-wide v0

    return-wide v0
.end method

.method private x()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u$d;->q:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_1

    .line 3
    invoke-interface {v0}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getWindowInsets()Landroid/view/WindowInsets;

    move-result-object v1

    .line 5
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemGestures()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    move-result-object v1

    .line 6
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    iget v2, v1, Landroid/graphics/Insets;->top:I

    sub-int/2addr v0, v2

    iget v1, v1, Landroid/graphics/Insets;->bottom:I

    sub-int/2addr v0, v1

    return v0

    .line 7
    :cond_1
    new-instance v1, Landroid/util/DisplayMetrics;

    invoke-direct {v1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 8
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 9
    iget v0, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    return v0
.end method

.method private y()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    return-object v0
.end method

.method private z()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u$d;->y()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
