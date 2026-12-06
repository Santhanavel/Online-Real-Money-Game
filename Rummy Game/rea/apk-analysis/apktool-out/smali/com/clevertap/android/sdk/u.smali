.class public Lcom/clevertap/android/sdk/u;
.super Ljava/lang/Object;
.source "DeviceInfo.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/clevertap/android/sdk/u$d;
    }
.end annotation


# static fields
.field static m:I = -0x1


# instance fields
.field private final a:Ljava/lang/Object;

.field private b:Z

.field private c:Lcom/clevertap/android/sdk/u$d;

.field private final d:Lcom/clevertap/android/sdk/n;

.field private final e:Landroid/content/Context;

.field private final f:Ljava/lang/Object;

.field private g:Z

.field private h:Ljava/lang/String;

.field private i:Ljava/lang/String;

.field private j:Z

.field private final k:Lcom/clevertap/android/sdk/s;

.field private final l:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/validation/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;Lcom/clevertap/android/sdk/s;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/u;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/u;->b:Z

    .line 4
    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lcom/clevertap/android/sdk/u;->f:Ljava/lang/Object;

    .line 5
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/u;->g:Z

    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/clevertap/android/sdk/u;->h:Ljava/lang/String;

    .line 7
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/u;->j:Z

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/u;->l:Ljava/util/ArrayList;

    .line 9
    iput-object p1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    .line 11
    iput-object v1, p0, Lcom/clevertap/android/sdk/u;->i:Ljava/lang/String;

    .line 12
    iput-object p4, p0, Lcom/clevertap/android/sdk/u;->k:Lcom/clevertap/android/sdk/s;

    .line 13
    invoke-virtual {p0, p3}, Lcom/clevertap/android/sdk/u;->W(Ljava/lang/String;)V

    .line 14
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ":async_deviceID"

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p3, "DeviceInfo() called"

    invoke-virtual {p1, p2, p3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private A()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "deviceId:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static B(Landroid/content/Context;)I
    .locals 2

    .line 1
    sget v0, Lcom/clevertap/android/sdk/u;->m:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_2

    :try_start_0
    const-string v0, "uimode"

    .line 2
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/UiModeManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/UiModeManager;->getCurrentModeType()I

    move-result v0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    const/4 v0, 0x3

    .line 4
    sput v0, Lcom/clevertap/android/sdk/u;->m:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    move-exception v0

    const-string v1, "Failed to decide whether device is a TV!"

    .line 5
    invoke-static {v1}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    .line 7
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Lcom/clevertap/android/sdk/R$bool;->ctIsTablet:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x2

    goto :goto_0

    :cond_1
    const/4 p0, 0x1

    :goto_0
    sput p0, Lcom/clevertap/android/sdk/u;->m:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p0

    const-string v0, "Failed to decide whether device is a smart phone or tablet!"

    .line 8
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    .line 9
    invoke-virtual {p0}, Ljava/lang/Exception;->printStackTrace()V

    const/4 p0, 0x0

    .line 10
    sput p0, Lcom/clevertap/android/sdk/u;->m:I

    .line 11
    :cond_2
    :goto_1
    sget p0, Lcom/clevertap/android/sdk/u;->m:I

    return p0
.end method

.method private C()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->D()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/clevertap/android/sdk/g0;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private D()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "fallbackId:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private R(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Called initDeviceID()"

    invoke-virtual {v0, v1, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->j()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    if-nez p1, :cond_1

    const/16 v0, 0x12

    new-array v3, v1, [Ljava/lang/String;

    .line 3
    invoke-direct {p0, v0, v3}, Lcom/clevertap/android/sdk/u;->Y(I[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 4
    iget-object v3, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v3

    invoke-virtual {v3, v0}, Lcom/clevertap/android/sdk/d0;->l(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    const/16 v0, 0x13

    new-array v3, v1, [Ljava/lang/String;

    .line 5
    invoke-direct {p0, v0, v3}, Lcom/clevertap/android/sdk/u;->Y(I[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 6
    iget-object v3, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v3

    invoke-virtual {v3, v0}, Lcom/clevertap/android/sdk/d0;->l(Ljava/lang/String;)V

    .line 7
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Calling _getDeviceID"

    invoke-virtual {v0, v3, v4}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->a()Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "Called _getDeviceID"

    invoke-virtual {v3, v4, v5}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v0, :cond_3

    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x2

    if-le v3, v4, :cond_3

    .line 11
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v5, "CleverTap ID already present for profile"

    invoke-virtual {v2, v3, v5}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p1, :cond_2

    const/16 v2, 0x14

    new-array v3, v4, [Ljava/lang/String;

    aput-object v0, v3, v1

    const/4 v0, 0x1

    aput-object p1, v3, v0

    .line 12
    invoke-direct {p0, v2, v3}, Lcom/clevertap/android/sdk/u;->Y(I[Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 13
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void

    .line 14
    :cond_3
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->j()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 15
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/u;->j(Ljava/lang/String;)V

    return-void

    .line 16
    :cond_4
    iget-object p1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->w()Z

    move-result p1

    if-nez p1, :cond_5

    .line 17
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Calling generateDeviceID()"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->l()V

    .line 19
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Called generateDeviceID()"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 20
    :cond_5
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->h()V

    .line 21
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->l()V

    .line 22
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "initDeviceID() done executing!"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private varargs Y(I[Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const/16 v0, 0x202

    .line 1
    invoke-static {v0, p1, p2}, Lcom/clevertap/android/sdk/validation/c;->b(II[Ljava/lang/String;)Lcom/clevertap/android/sdk/validation/b;

    move-result-object p1

    .line 2
    iget-object p2, p0, Lcom/clevertap/android/sdk/u;->l:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/validation/b;->b()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private Z()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->A()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->s(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method private a()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->f:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->s()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->A()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3, v2}, Lcom/clevertap/android/sdk/g0;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    const-string v3, "deviceId"

    invoke-static {v1, v3, v2}, Lcom/clevertap/android/sdk/g0;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_0
    monitor-exit v0

    return-object v1

    .line 5
    :cond_1
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->A()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3, v2}, Lcom/clevertap/android/sdk/g0;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic c(Lcom/clevertap/android/sdk/u;)Lcom/clevertap/android/sdk/u$d;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object p0

    return-object p0
.end method

.method static synthetic d(Lcom/clevertap/android/sdk/u;)Lcom/clevertap/android/sdk/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    return-object p0
.end method

.method private declared-synchronized d0()V
    .locals 5

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->C()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->f:Ljava/lang/Object;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "__i"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "-"

    const-string v4, ""

    .line 4
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x2

    if-le v2, v3, :cond_0

    .line 6
    invoke-direct {p0, v1}, Lcom/clevertap/android/sdk/u;->e0(Ljava/lang/String;)V

    goto :goto_0

    .line 7
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    .line 8
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Unable to generate fallback error device ID"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    :goto_0
    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 10
    :cond_1
    :goto_1
    monitor-exit p0

    return-void

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method static synthetic e(Lcom/clevertap/android/sdk/u;)Lcom/clevertap/android/sdk/d0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object p0

    return-object p0
.end method

.method private e0(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Updating the fallback id - "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->D()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lcom/clevertap/android/sdk/g0;->q(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic f(Lcom/clevertap/android/sdk/u;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/u;->R(Ljava/lang/String;)V

    return-void
.end method

.method private declared-synchronized h()V
    .locals 8

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "fetchGoogleAdID() called!"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->E()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    iget-boolean v0, p0, Lcom/clevertap/android/sdk/u;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    if-nez v0, :cond_5

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 3
    :try_start_1
    iput-boolean v1, p0, Lcom/clevertap/android/sdk/u;->b:Z

    const-string v2, "com.google.android.gms.ads.identifier.AdvertisingIdClient"

    .line 4
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v3, "getAdvertisingIdInfo"

    new-array v4, v1, [Ljava/lang/Class;

    .line 5
    const-class v5, Landroid/content/Context;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v3, v1, [Ljava/lang/Object;

    .line 6
    iget-object v4, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    aput-object v4, v3, v6

    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "isLimitAdTrackingEnabled"

    new-array v5, v6, [Ljava/lang/Class;

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    new-array v4, v6, [Ljava/lang/Object;

    .line 8
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    .line 9
    iget-object v4, p0, Lcom/clevertap/android/sdk/u;->a:Ljava/lang/Object;

    monitor-enter v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v3, :cond_0

    .line 10
    :try_start_2
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-boolean v1, p0, Lcom/clevertap/android/sdk/u;->j:Z

    .line 11
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ":async_deviceID"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "limitAdTracking = "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v7, p0, Lcom/clevertap/android/sdk/u;->j:Z

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v3, v5}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    iget-boolean v1, p0, Lcom/clevertap/android/sdk/u;->j:Z

    if-eqz v1, :cond_1

    .line 13
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Device user has opted out of sharing Advertising ID, falling back to random UUID for CleverTap ID generation"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    .line 15
    :cond_1
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 16
    :try_start_4
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v3, "getId"

    new-array v4, v6, [Ljava/lang/Class;

    invoke-virtual {v1, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v3, v6, [Ljava/lang/Object;

    .line 17
    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move-object v0, v1

    goto :goto_2

    .line 18
    :goto_1
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :catchall_1
    move-exception v1

    .line 19
    :try_start_7
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 20
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Failed to get Advertising ID: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 22
    invoke-virtual {v2, v3, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    .line 23
    :cond_2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Failed to get Advertising ID: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v3, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    if-eqz v0, :cond_4

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x2

    if-le v1, v2, :cond_4

    .line 25
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->a:Ljava/lang/Object;

    monitor-enter v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :try_start_8
    const-string v2, "00000000"

    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 27
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Device user has opted out of sharing Advertising ID, falling back to random UUID for CleverTap ID generation"

    invoke-virtual {v0, v2, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    monitor-exit p0

    return-void

    :cond_3
    :try_start_9
    const-string v2, "-"

    const-string v3, ""

    .line 29
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/clevertap/android/sdk/u;->h:Ljava/lang/String;

    .line 30
    monitor-exit v1

    goto :goto_3

    :catchall_2
    move-exception v0

    monitor-exit v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :try_start_a
    throw v0

    .line 31
    :cond_4
    :goto_3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "fetchGoogleAdID() done executing!"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 32
    :cond_5
    monitor-exit p0

    return-void

    :catchall_3
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private declared-synchronized l()V
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "generateDeviceID() called!"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->E()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "__g"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->f:Ljava/lang/Object;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->m()Ljava/lang/String;

    move-result-object v1

    .line 6
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v0, v1

    .line 7
    :goto_0
    :try_start_2
    invoke-virtual {p0, v0}, Lcom/clevertap/android/sdk/u;->k(Ljava/lang/String;)V

    .line 8
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "generateDeviceID() done executing!"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 9
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v1

    .line 10
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private m()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "__"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "-"

    const-string v3, ""

    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static o(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p0

    .line 2
    iget p0, p0, Landroid/content/pm/ApplicationInfo;->icon:I

    return p0
.end method

.method private u()Lcom/clevertap/android/sdk/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    return-object v0
.end method

.method private y()Lcom/clevertap/android/sdk/u$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->c:Lcom/clevertap/android/sdk/u$d;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/u$d;

    invoke-direct {v0, p0}, Lcom/clevertap/android/sdk/u$d;-><init>(Lcom/clevertap/android/sdk/u;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/u;->c:Lcom/clevertap/android/sdk/u$d;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->c:Lcom/clevertap/android/sdk/u$d;

    return-object v0
.end method


# virtual methods
.method public E()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->h:Ljava/lang/String;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public F()D
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->m(Lcom/clevertap/android/sdk/u$d;)D

    move-result-wide v0

    return-wide v0
.end method

.method public G()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->i:Ljava/lang/String;

    return-object v0
.end method

.method public H()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->n(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public I()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->p(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public J()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->b(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public K()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->c(Lcom/clevertap/android/sdk/u$d;)Z

    move-result v0

    return v0
.end method

.method public L()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->d(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public M()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->e(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public N()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->f(Lcom/clevertap/android/sdk/u$d;)I

    move-result v0

    return v0
.end method

.method public O()Ljava/util/ArrayList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/validation/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->l:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    return-object v0
.end method

.method public P()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->g(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public Q()D
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->h(Lcom/clevertap/android/sdk/u$d;)D

    move-result-wide v0

    return-wide v0
.end method

.method public S()Ljava/lang/Boolean;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    const-string v2, "android.permission.BLUETOOTH"

    .line 2
    iget-object v3, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_0

    .line 3
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    return-object v0
.end method

.method public T()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    const-string v1, "__i"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public U()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Lcom/clevertap/android/sdk/u;->j:Z

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public V()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    const-string v1, "android.permission.ACCESS_NETWORK_STATE"

    .line 2
    invoke-virtual {v0, v1}, Landroid/content/Context;->checkCallingOrSelfPermission(Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    const-string v1, "connectivity"

    .line 4
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/net/ConnectivityManager;

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getType()I

    move-result v2

    if-ne v2, v1, :cond_0

    .line 7
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return-object v0
.end method

.method W(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->a()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/u$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/u$a;-><init>(Lcom/clevertap/android/sdk/u;)V

    const-string v2, "getDeviceCachedInfo"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->a()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 4
    new-instance v1, Lcom/clevertap/android/sdk/u$b;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/u$b;-><init>(Lcom/clevertap/android/sdk/u;)V

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/task/Task;->b(Lcom/clevertap/android/sdk/task/g;)Lcom/clevertap/android/sdk/task/Task;

    .line 5
    new-instance v1, Lcom/clevertap/android/sdk/u$c;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/u$c;-><init>(Lcom/clevertap/android/sdk/u;Ljava/lang/String;)V

    const-string p1, "initDeviceID"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method X()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 2
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "OptOut:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public a0()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->X()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Unable to set current user OptOut state from storage: storage key is null"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-static {v1, v2, v0}, Lcom/clevertap/android/sdk/g0;->b(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Z

    move-result v1

    .line 4
    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->k:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2, v1}, Lcom/clevertap/android/sdk/s;->O(Z)V

    .line 5
    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Set current user OptOut state from storage to: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, " for key: "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method b0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    const-string v2, "NetworkInfo"

    invoke-static {v0, v1, v2}, Lcom/clevertap/android/sdk/g0;->b(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Z

    move-result v0

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    .line 3
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Setting device network info reporting state from storage to "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iput-boolean v0, p0, Lcom/clevertap/android/sdk/u;->g:Z

    return-void
.end method

.method c0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/u;->i:Ljava/lang/String;

    return-void
.end method

.method g(Z)V
    .locals 3

    .line 1
    iput-boolean p1, p0, Lcom/clevertap/android/sdk/u;->g:Z

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    const-string v1, "NetworkInfo"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-boolean v1, p0, Lcom/clevertap/android/sdk/u;->g:Z

    invoke-static {p1, v0, v1}, Lcom/clevertap/android/sdk/g0;->n(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 3
    iget-object p1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Device Network Information reporting set to "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lcom/clevertap/android/sdk/u;->g:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public i()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->m()Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-virtual {p0, v0}, Lcom/clevertap/android/sdk/u;->k(Ljava/lang/String;)V

    return-void
.end method

.method public j(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/clevertap/android/sdk/j0;->x(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    .line 3
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Setting CleverTap ID to custom CleverTap ID : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "__h"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/u;->k(Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->d0()V

    .line 6
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->Z()V

    const/16 v0, 0x15

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const/4 p1, 0x1

    .line 7
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->C()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, p1

    invoke-direct {p0, v0, v1}, Lcom/clevertap/android/sdk/u;->Y(I[Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->m(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CommitPrefEdits"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->u()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Force updating the device ID to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->f:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->A()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, p1}, Lcom/clevertap/android/sdk/g0;->q(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->o(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public p()Lorg/json/JSONObject;
    .locals 4

    const/4 v0, 0x0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->E()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/m0/g;

    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-direct {v0, v1, v2, p0}, Lcom/clevertap/android/sdk/m0/g;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;)V

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/m0/g;->b()Z

    move-result v0

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->k:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->n()Landroid/location/Location;

    move-result-object v1

    iget-boolean v2, p0, Lcom/clevertap/android/sdk/u;->g:Z

    invoke-static {p0, v1, v2, v0}, Lcom/clevertap/android/sdk/p0/a;->b(Lcom/clevertap/android/sdk/u;Landroid/location/Location;ZZ)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/u;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Failed to construct App Launched event"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    return-object v0
.end method

.method q()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->a(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public s()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->i(Lcom/clevertap/android/sdk/u$d;)I

    move-result v0

    return v0
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->j(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public v()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/u;->e:Landroid/content/Context;

    return-object v0
.end method

.method public w()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->k(Lcom/clevertap/android/sdk/u$d;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public x()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->y()Lcom/clevertap/android/sdk/u$d;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/u$d;->l(Lcom/clevertap/android/sdk/u$d;)I

    move-result v0

    return v0
.end method

.method public z()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->a()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->a()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/u;->C()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0
.end method
