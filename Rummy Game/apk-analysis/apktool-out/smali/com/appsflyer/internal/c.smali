.class public final Lcom/appsflyer/internal/c;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/appsflyer/internal/c$a;
    }
.end annotation


# static fields
.field private static AFInAppEventParameterName:I = 0x0

.field private static AFInAppEventType:[C = null

.field private static AFKeystoreWrapper:C = '\u0000'

.field private static valueOf:J = -0x15a3e2cbecba3d19L

.field private static values:I = 0x1


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x24

    new-array v0, v0, [C

    fill-array-data v0, :array_0

    sput-object v0, Lcom/appsflyer/internal/c;->AFInAppEventType:[C

    const/4 v0, 0x6

    sput-char v0, Lcom/appsflyer/internal/c;->AFKeystoreWrapper:C

    return-void

    nop

    :array_0
    .array-data 2
        0x30s
        0x62s
        0x61s
        0x65s
        0x35s
        0x39s
        0x64s
        0x33s
        0x34s
        0x66s
        0x31s
        0x32s
        0x6es
        0x72s
        0x6fs
        0x69s
        0x2es
        0x74s
        0x55s
        0x5cs
        0x6as
        0x76s
        0x6ds
        0x70s
        0x2fs
        0x63s
        0x68s
        0x36s
        0x37s
        0x38s
        0x3as
        0x3bs
        0x3cs
        0x3ds
        0x3es
        0x3fs
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static AFInAppEventParameterName(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 23
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    .line 25
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    sget v0, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v0, v0, 0x1b

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    sget v0, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v0, v0, 0x7

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, v2, :cond_1

    return-object p0

    :cond_1
    const/16 v0, 0x5b

    :try_start_1
    div-int/2addr v0, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method static AFInAppEventParameterName(Landroid/content/Context;J)Ljava/lang/String;
    .locals 11

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    invoke-static {}, Landroid/view/ViewConfiguration;->getJumpTapTimeout()I

    move-result v3

    shr-int/lit8 v3, v3, 0x10

    add-int/lit16 v3, v3, 0x3c35

    const-string v4, "\uc286\ufebc\ubae9\u760a\u325c\uef87\uabbd\u67ba\u233b\udf5f\u9899\u54c5\u10eb\ucc3e\u886e\u4592\u01ce\u3d4c\uf909\ub56d\u76af\u32db\uee19\uaa4c\u6670\u23a4\udffc\u9b3d\u574a\u1088\uccb0\u88eb\u4422@"

    invoke-static {v4, v3}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;)Z

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v3, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-eq v3, v4, :cond_1

    invoke-static {v5}, Landroid/graphics/Color;->green(I)I

    move-result v3

    add-int/2addr v3, v4

    const-string v4, ""

    invoke-static {v4}, Landroid/view/MotionEvent;->axisFromString(Ljava/lang/String;)I

    move-result v4

    add-int/lit8 v4, v4, 0x63

    int-to-byte v4, v4

    const-string v6, "\u0092"

    invoke-static {v3, v4, v6}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    .line 5
    sget v4, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v4, v4, 0x31

    rem-int/lit16 v6, v4, 0x80

    sput v6, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v4, v4, 0x2

    goto :goto_2

    :cond_1
    sget v3, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v3, v3, 0x3b

    rem-int/lit16 v6, v3, 0x80

    sput v6, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v3, v3, 0x2

    const/16 v6, 0x8

    if-eqz v3, :cond_2

    const/16 v3, 0x8

    goto :goto_1

    :cond_2
    const/16 v3, 0x50

    :goto_1
    const-wide/16 v7, 0x0

    const v9, 0xc277

    const-string v10, "\uc2d6"

    if-eq v3, v6, :cond_3

    .line 6
    invoke-static {v5}, Landroid/widget/ExpandableListView;->getPackedPositionForGroup(I)J

    move-result-wide v3

    cmp-long v6, v3, v7

    sub-int/2addr v9, v6

    invoke-static {v10, v9}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    goto :goto_2

    .line 7
    :cond_3
    invoke-static {v4}, Landroid/widget/ExpandableListView;->getPackedPositionForGroup(I)J

    move-result-wide v3

    cmp-long v6, v3, v7

    rem-int/2addr v9, v6

    invoke-static {v10, v9}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    .line 8
    :goto_2
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    invoke-static {p0, v1}, Lcom/appsflyer/internal/c;->AFInAppEventParameterName(Landroid/content/Context;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    .line 11
    iget-wide v3, p0, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    const-string p0, "\uc29e\u20c9\u0630\u659b\u4b96\ua919\u8ca0\uf2ab\ud03b\u378c\u15de\u7b12\u5ebb\ubce1\ua248\u818d\ue7e4\uc57a"

    const v5, 0xe258

    .line 12
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    move-result v6

    const/4 v7, 0x0

    cmpl-float v6, v6, v7

    sub-int/2addr v5, v6

    invoke-static {p0, v5}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object p0

    .line 13
    new-instance v5, Ljava/text/SimpleDateFormat;

    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v5, p0, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 14
    new-instance p0, Ljava/util/Date;

    invoke-direct {p0, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 15
    invoke-virtual {v5, p0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 18
    invoke-static {v2}, Lcom/appsflyer/internal/c;->AFInAppEventType(Ljava/lang/StringBuilder;)V

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/internal/c;->AFInAppEventType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x11

    invoke-static {p0, v0, v1}, Lcom/appsflyer/internal/c;->valueOf(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    .line 20
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x1b

    invoke-static {p0, v0, v1}, Lcom/appsflyer/internal/c;->valueOf(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    .line 21
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/appsflyer/internal/c;->AFKeystoreWrapper(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 22
    :catch_0
    invoke-static {}, Landroid/view/ViewConfiguration;->getKeyRepeatTimeout()I

    move-result p0

    shr-int/lit8 p0, p0, 0x10

    add-int/lit8 p0, p0, 0x20

    invoke-static {}, Landroid/view/ViewConfiguration;->getKeyRepeatDelay()I

    move-result p1

    shr-int/lit8 p1, p1, 0x10

    add-int/lit8 p1, p1, 0x17

    int-to-byte p1, p1

    const-string p2, "\u0002\u0003\u0002\u0004\u0003\u0004\u0001\u0005\u0000\u000b\u0001\n\u0003\u0002\u0001\u000b\t\n\t\u0002\t\u0002\u0006\u0002\u000b\u0000\u000b\n\u0006\u0005HH"

    invoke-static {p0, p1, p2}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static AFInAppEventParameterName(Landroid/content/Context;Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 9

    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 29
    invoke-static {v1}, Lcom/appsflyer/internal/c;->AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    .line 30
    invoke-static {v3, v3}, Landroid/graphics/drawable/Drawable;->resolveOpacity(II)I

    move-result v4

    const v5, 0xc277

    add-int/2addr v4, v5

    const-string v6, "\uc2d6"

    invoke-static {v6, v4}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-static {p0}, Lcom/appsflyer/internal/c;->AFInAppEventType(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x4a

    if-nez v2, :cond_0

    const/16 v2, 0x4a

    goto :goto_0

    :cond_0
    const/16 v2, 0x5c

    :goto_0
    const-string v7, "\u0092"

    const/4 v8, 0x1

    if-eq v2, v4, :cond_1

    .line 33
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollBarSize()I

    move-result v2

    shr-int/lit8 v2, v2, 0x8

    add-int/2addr v2, v5

    invoke-static {v6, v2}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    .line 35
    :cond_1
    sget v2, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v2, v2, 0x45

    rem-int/lit16 v4, v2, 0x80

    sput v4, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v2, v2, 0x2

    .line 36
    invoke-static {}, Landroid/view/ViewConfiguration;->getFadingEdgeLength()I

    move-result v2

    shr-int/lit8 v2, v2, 0x10

    add-int/2addr v2, v8

    invoke-static {v3, v3, v3}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result v4

    add-int/lit8 v4, v4, 0x62

    int-to-byte v4, v4

    invoke-static {v2, v4, v7}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    :goto_1
    invoke-static {p0}, Lcom/appsflyer/internal/c;->AFInAppEventParameterName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_2

    const/4 v3, 0x1

    :cond_2
    if-eqz v3, :cond_3

    .line 39
    sget p0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 p0, p0, 0x51

    rem-int/lit16 v2, p0, 0x80

    sput v2, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 p0, p0, 0x2

    .line 40
    invoke-static {}, Landroid/os/SystemClock;->currentThreadTimeMillis()J

    move-result-wide v2

    const-wide/16 v4, -0x1

    const-string p0, ""

    cmp-long v6, v2, v4

    const/16 v2, 0x30

    invoke-static {p0, v2}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;C)I

    move-result p0

    add-int/lit8 p0, p0, 0x63

    int-to-byte p0, p0

    invoke-static {v6, p0, v7}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_3
    const v1, 0xc278

    .line 42
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    move-result v2

    const/4 v3, 0x0

    cmpl-float v2, v2, v3

    sub-int/2addr v1, v2

    invoke-static {v6, v1}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    :goto_2
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static AFInAppEventType(Landroid/content/Context;)Ljava/lang/String;
    .locals 7

    .line 14
    invoke-static {}, Ljava/lang/System;->getProperties()Ljava/util/Properties;

    move-result-object v0

    const-string v1, ""

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroid/text/TextUtils;->getOffsetBefore(Ljava/lang/CharSequence;I)I

    move-result v3

    rsub-int/lit8 v3, v3, 0xe

    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollBarFadeDuration()I

    move-result v4

    shr-int/lit8 v4, v4, 0x10

    rsub-int/lit8 v4, v4, 0x7b

    int-to-byte v4, v4

    const-string v5, "\u001a\u0008\u0014\u0003\u0011\u0010\u000f\u0011\u0010\u0017\u0012\u000b\u0010\u000e"

    invoke-static {v3, v4, v5}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const/16 v3, 0x2a

    if-eqz v0, :cond_0

    const/16 v0, 0x19

    goto :goto_0

    :cond_0
    const/16 v0, 0x2a

    :goto_0
    const/4 v4, 0x0

    if-eq v0, v3, :cond_3

    .line 15
    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x6f

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v0, v0, 0x2

    .line 16
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p0

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p0

    .line 17
    invoke-static {}, Landroid/view/ViewConfiguration;->getMinimumFlingVelocity()I

    move-result v0

    shr-int/lit8 v0, v0, 0x10

    add-int/lit8 v0, v0, 0x6

    invoke-static {}, Landroid/view/ViewConfiguration;->getKeyRepeatDelay()I

    move-result v3

    shr-int/lit8 v3, v3, 0x10

    add-int/lit8 v3, v3, 0x61

    int-to-byte v3, v3

    const-string v5, "\u0019\u001a\u0001\u001a\u001b\u0002"

    invoke-static {v0, v3, v5}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "\uc2c9\u32ba\u2226\u13de\u0348\u709e\u6005\u5188\u4175\ub6e1"

    const v1, 0xf077

    .line 18
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollBarSize()I

    move-result v3

    shr-int/lit8 v3, v3, 0x8

    add-int/2addr v3, v1

    invoke-static {v0, v3}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    .line 19
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 20
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    const/16 v1, 0xc

    if-eqz v0, :cond_1

    const/16 v0, 0x21

    goto :goto_1

    :cond_1
    const/16 v0, 0xc

    :goto_1
    if-eq v0, v1, :cond_2

    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    sget v0, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v0, v0, 0x11

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    move-object v4, p0

    :cond_2
    sget p0, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 p0, p0, 0x7d

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 p0, p0, 0x2

    goto :goto_2

    :catch_0
    move-exception p0

    .line 23
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const v1, 0xc9cb

    invoke-static {v2, v2}, Landroid/view/View;->resolveSize(II)I

    move-result v2

    sub-int/2addr v1, v2

    const-string v2, "\uc2a4\u0b44\u5114\u9fe5\ue5a0\u3263\u7850\u4607\u8cfa\udabc\u236a\u693b\ub713\ufddc\ucb94\u106d\u5e39"

    invoke-static {v2, v1}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    move-result v3

    const/4 v5, 0x0

    const-string v6, "\uc2a1\ua7f7\u086c\uf2d8\u5746\u39b6\ua261\u0484\ue900\u523e\u34ea\u9959\u03df\ue47a\u4eaa\u3319\u9594\u7e0e\ue370\u45a4\u2e43\u90c3\u7525\udfa8\u405f\u2a99\u8ff4\u7078\udad3\ubf0a\u21bc\u8a30\u6ca4\ud113\ubb95\u1ce0\u816a\u6bdd\ucc4f\ub6ea\u1b6f"

    cmpl-float v3, v3, v5

    add-int/lit16 v3, v3, 0x6570

    invoke-static {v6, v3}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_2
    return-object v4
.end method

.method private static AFInAppEventType(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 9
    sget v0, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v0, v0, 0x47

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x17

    if-eqz v0, :cond_0

    const/16 v0, 0x53

    goto :goto_0

    :cond_0
    const/16 v0, 0x17

    :goto_0
    if-eq v0, v1, :cond_1

    .line 10
    invoke-static {p0}, Lcom/appsflyer/internal/ai;->AFInAppEventParameterName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/appsflyer/internal/ai;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/16 v0, 0x49

    :try_start_0
    div-int/lit8 v0, v0, 0x0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    .line 12
    :cond_1
    invoke-static {p0}, Lcom/appsflyer/internal/ai;->AFInAppEventParameterName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 13
    invoke-static {p0}, Lcom/appsflyer/internal/ai;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_1
    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x1d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v0, v0, 0x2

    return-object p0
.end method

.method private static AFInAppEventType(Ljava/lang/StringBuilder;)V
    .locals 13

    const v0, 0xd709

    const/4 v1, 0x0

    .line 1
    invoke-static {v1}, Landroid/util/TypedValue;->complexToFloat(I)F

    move-result v2

    const/16 v3, 0x9

    const/4 v4, 0x0

    const-string v5, "\uc286\u1580\u6c91\u478e\u9eac\uf1a3\uc8b5\u23f6\u7ac0\u4dc5\ua493\uffc6\ud6ea\u29e6\u00ed\u5b05\ub205\u8507\udc08\u372d\u0e3d\u613b\ub846\u934d\uea4d"

    cmpl-float v2, v2, v4

    sub-int/2addr v0, v2

    invoke-static {v5, v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x2e

    goto :goto_0

    :cond_0
    const/16 v0, 0x9

    :goto_0
    const v2, 0xc276

    const-string v5, "\u0092"

    const-string v6, "\uc2d6"

    const-string v7, ""

    const/4 v8, 0x1

    if-eq v0, v3, :cond_1

    const/16 v0, 0x30

    invoke-static {v7, v0}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;C)I

    move-result v0

    sub-int v0, v2, v0

    invoke-static {v6, v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    invoke-static {v7, v7}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)I

    move-result v0

    add-int/2addr v0, v8

    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    move-result v3

    cmpl-float v3, v3, v4

    add-int/lit8 v3, v3, 0x61

    int-to-byte v3, v3

    invoke-static {v0, v3, v5}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_1
    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-static {}, Landroid/view/ViewConfiguration;->getZoomControlsTimeout()J

    move-result-wide v9

    const-wide/16 v11, 0x0

    const-string v0, "\uc286\ufea0\ubad1\u76ee\u322c\uee43\uaa75\u67d6\u23c7\udff7\u9b0f\u5740\u137c\ucc93\u88ab\u44e5Y\u3c0d\uf860\ub582\u71a0\u2dd5\ue913"

    cmp-long v3, v9, v11

    add-int/lit16 v3, v3, 0x3c28

    invoke-static {v0, v3}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    goto :goto_2

    :cond_2
    const/4 v0, 0x1

    :goto_2
    const v3, 0xc277

    if-eq v0, v8, :cond_3

    .line 3
    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x7b

    rem-int/lit16 v9, v0, 0x80

    sput v9, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v0, v0, 0x2

    .line 4
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollBarSize()I

    move-result v0

    shr-int/lit8 v0, v0, 0x8

    sub-int v0, v3, v0

    invoke-static {v6, v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    goto :goto_3

    :cond_3
    invoke-static {}, Landroid/view/ViewConfiguration;->getTouchSlop()I

    move-result v0

    shr-int/lit8 v0, v0, 0x8

    rsub-int/lit8 v0, v0, 0x1

    invoke-static {}, Landroid/view/ViewConfiguration;->getFadingEdgeLength()I

    move-result v9

    shr-int/lit8 v9, v9, 0x10

    rsub-int/lit8 v9, v9, 0x62

    int-to-byte v9, v9

    invoke-static {v0, v9, v5}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    .line 5
    sget v9, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v9, v9, 0x59

    rem-int/lit16 v10, v9, 0x80

    sput v10, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v9, v9, 0x2

    .line 6
    :goto_3
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v0, 0xf359

    .line 7
    invoke-static {}, Landroid/view/ViewConfiguration;->getKeyRepeatTimeout()I

    move-result v9

    shr-int/lit8 v9, v9, 0x10

    sub-int/2addr v0, v9

    const-string v9, "\uc286\u31d0\u2431\u189e\u0fec\u0233\u7695\u65a6\u5840\u4cb5\u43b3\ub675\uaab8\u991b\u8c57\u80b3\uf723\uea6f\uded6\ucd17"

    invoke-static {v9, v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, Landroid/view/KeyEvent;->getModifierMetaStateMask()I

    move-result v0

    int-to-byte v0, v0

    sub-int/2addr v2, v0

    invoke-static {v6, v2}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    goto :goto_4

    :cond_4
    invoke-static {v1, v4, v4}, Landroid/util/TypedValue;->complexToFraction(IFF)F

    move-result v0

    cmpl-float v0, v0, v4

    rsub-int/lit8 v0, v0, 0x1

    invoke-static {v1, v1}, Landroid/view/KeyEvent;->getDeadChar(II)I

    move-result v1

    add-int/lit8 v1, v1, 0x62

    int-to-byte v1, v1

    invoke-static {v0, v1, v5}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_4
    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    invoke-static {v7}, Landroid/os/Process;->getGidForName(Ljava/lang/String;)I

    move-result v0

    add-int/lit8 v0, v0, 0x10

    invoke-static {v7}, Landroid/view/MotionEvent;->axisFromString(Ljava/lang/String;)I

    move-result v1

    add-int/lit8 v1, v1, 0x77

    int-to-byte v1, v1

    const-string v2, "\u0000\u000e\u0007\u000c\u000f\u0010\n\u000c\u000f\u0000\u000c\u0011\u0013\u000c\u00df"

    invoke-static {v0, v1, v2}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x59

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_5

    invoke-static {}, Landroid/view/ViewConfiguration;->getMinimumFlingVelocity()I

    move-result v0

    add-int/lit8 v0, v0, -0x40

    div-int/2addr v3, v0

    goto :goto_5

    :cond_5
    invoke-static {}, Landroid/view/ViewConfiguration;->getMinimumFlingVelocity()I

    move-result v0

    shr-int/lit8 v0, v0, 0x10

    sub-int/2addr v3, v0

    :goto_5
    invoke-static {v6, v3}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    goto :goto_6

    :cond_6
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollDefaultDelay()I

    move-result v0

    shr-int/lit8 v0, v0, 0x10

    sub-int/2addr v8, v0

    invoke-static {}, Landroid/view/ViewConfiguration;->getDoubleTapTimeout()I

    move-result v0

    shr-int/lit8 v0, v0, 0x10

    rsub-int/lit8 v0, v0, 0x62

    int-to-byte v0, v0

    invoke-static {v8, v0, v5}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_6
    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method private static AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;
    .locals 10

    .line 19
    sget v0, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v0, v0, 0xb

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    const-string v1, "\uc2c9"

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_1

    .line 20
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v0

    mul-int/lit16 v0, v0, 0x7250

    invoke-static {v1, v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_5

    goto :goto_2

    :cond_1
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v0

    rsub-int v0, v0, 0x18b3

    invoke-static {v1, v0}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_5

    :goto_2
    const-string v0, ""

    const/16 v4, 0x30

    .line 21
    invoke-static {v0, v4}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;C)I

    move-result v5

    rsub-int/lit8 v5, v5, 0x1

    invoke-static {}, Landroid/view/ViewConfiguration;->getMinimumFlingVelocity()I

    move-result v6

    shr-int/lit8 v6, v6, 0x10

    rsub-int/lit8 v6, v6, 0x52

    int-to-byte v6, v6

    const-string v7, "\u0016\r"

    invoke-static {v5, v6, v7}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    .line 22
    array-length v5, p0

    .line 23
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    sub-int/2addr v5, v3

    .line 24
    aget-object v7, p0, v5

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/view/ViewConfiguration;->getMaximumDrawingCacheSize()I

    move-result v7

    shr-int/lit8 v7, v7, 0x18

    add-int/lit16 v7, v7, 0x18b3

    invoke-static {v1, v7}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :goto_3
    if-ge v7, v5, :cond_3

    const/4 v8, 0x0

    goto :goto_4

    :cond_3
    const/4 v8, 0x1

    :goto_4
    if-eq v8, v3, :cond_4

    .line 25
    sget v8, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v8, v8, 0x13

    rem-int/lit16 v9, v8, 0x80

    sput v9, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v8, v8, 0x2

    .line 26
    aget-object v8, p0, v7

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0, v4, v2}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;CI)I

    move-result v8

    add-int/lit16 v8, v8, 0x18b4

    invoke-static {v1, v8}, Lcom/appsflyer/internal/c;->values(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    .line 27
    :cond_4
    aget-object p0, p0, v2

    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_5
    sget v0, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x39

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_6

    const/4 v0, 0x0

    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0

    :cond_6
    return-object p0
.end method

.method private static AFKeystoreWrapper(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/String;
    .locals 10

    const/16 v0, 0x20

    const-string v1, ""

    const/4 v2, 0x0

    if-eqz p0, :cond_8

    if-eqz p1, :cond_8

    .line 1
    sget v3, Lcom/appsflyer/internal/c;->values:I

    add-int/lit8 v3, v3, 0x59

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    rem-int/lit8 v3, v3, 0x2

    const/16 v4, 0x5c

    if-eqz v3, :cond_0

    const/16 v3, 0x5c

    goto :goto_0

    :cond_0
    const/16 v3, 0x3f

    :goto_0
    if-eq v3, v4, :cond_1

    .line 2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ne v3, v0, :cond_8

    goto :goto_1

    .line 3
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    const/16 v4, 0x33

    if-ne v3, v4, :cond_8

    .line 4
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    const/4 v3, 0x0

    .line 6
    :goto_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v5, 0x1

    if-ge p1, v4, :cond_2

    const/4 v4, 0x0

    goto :goto_3

    :cond_2
    const/4 v4, 0x1

    :goto_3
    if-eq v4, v5, :cond_3

    .line 7
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4}, Ljava/lang/Character;->getNumericValue(C)I

    move-result v4

    add-int/2addr v3, v4

    add-int/lit8 p1, p1, 0x1

    goto :goto_2

    .line 8
    :cond_3
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v3, 0x7

    add-int/2addr p1, v3

    invoke-virtual {v0, v3, p1, p0}, Ljava/lang/StringBuilder;->replace(IILjava/lang/String;)Ljava/lang/StringBuilder;

    const-wide/16 p0, 0x0

    move-wide v6, p0

    const/4 v3, 0x0

    .line 10
    :goto_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    if-ge v3, v4, :cond_4

    .line 11
    sget v4, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v4, v4, 0x77

    rem-int/lit16 v8, v4, 0x80

    sput v8, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v4, v4, 0x2

    .line 12
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result v4

    invoke-static {v4}, Ljava/lang/Character;->getNumericValue(C)I

    move-result v4

    int-to-long v8, v4

    add-long/2addr v6, v8

    add-int/lit8 v3, v3, 0x1

    .line 13
    sget v4, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v4, v4, 0x4d

    rem-int/lit16 v8, v4, 0x80

    sput v8, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v4, v4, 0x2

    goto :goto_4

    :cond_4
    :goto_5
    const-wide/16 v3, 0x64

    cmp-long v8, v6, v3

    if-lez v8, :cond_5

    const/4 v8, 0x0

    goto :goto_6

    :cond_5
    const/4 v8, 0x1

    :goto_6
    if-eq v8, v5, :cond_6

    .line 14
    rem-long/2addr v6, v3

    goto :goto_5

    :cond_6
    long-to-int v3, v6

    const/16 v4, 0x17

    .line 15
    invoke-virtual {v0, v4, v3}, Ljava/lang/StringBuilder;->insert(II)Ljava/lang/StringBuilder;

    const-wide/16 v8, 0xa

    cmp-long v3, v6, v8

    if-gez v3, :cond_7

    .line 16
    invoke-static {v2, v2}, Landroid/widget/ExpandableListView;->getPackedPositionForChild(II)J

    move-result-wide v2

    const-string v5, "\u0092"

    cmp-long v6, v2, p0

    neg-int p0, v6

    invoke-static {v1}, Landroid/text/TextUtils;->getTrimmedLength(Ljava/lang/CharSequence;)I

    move-result p1

    add-int/lit8 p1, p1, 0x62

    int-to-byte p1, p1

    invoke-static {p0, p1, v5}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, v4, p0}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 18
    :cond_8
    invoke-static {v1, v1, v2}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;Ljava/lang/CharSequence;I)I

    move-result p0

    sub-int/2addr v0, p0

    const/16 p0, 0x30

    invoke-static {v1, p0, v2, v2}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;CII)I

    move-result p0

    rsub-int/lit8 p0, p0, 0x16

    int-to-byte p0, p0

    const-string p1, "\u0002\u0003\u0002\u0004\u0003\u0004\u0001\u0005\u0000\u000b\u0001\n\u0003\u0002\u0001\u000b\t\n\t\u0002\t\u0002\u0006\u0002\u000b\u0000\u000b\n\u0006\u0005HH"

    invoke-static {v0, p0, p1}, Lcom/appsflyer/internal/c;->valueOf(IBLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static valueOf(IBLjava/lang/String;)Ljava/lang/String;
    .locals 8

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/String;->toCharArray()[C

    move-result-object p2

    :cond_0
    check-cast p2, [C

    .line 7
    sget-object v0, Lcom/appsflyer/internal/dt;->AFLogger:Ljava/lang/Object;

    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/appsflyer/internal/c;->AFInAppEventType:[C

    .line 9
    sget-char v2, Lcom/appsflyer/internal/c;->AFKeystoreWrapper:C

    .line 10
    new-array v3, p0, [C

    .line 11
    rem-int/lit8 v4, p0, 0x2

    if-eqz v4, :cond_1

    add-int/lit8 p0, p0, -0x1

    .line 12
    aget-char v4, p2, p0

    sub-int/2addr v4, p1

    int-to-char v4, v4

    aput-char v4, v3, p0

    :cond_1
    const/4 v4, 0x1

    if-le p0, v4, :cond_5

    const/4 v5, 0x0

    .line 13
    sput v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    :goto_0
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    if-ge v5, p0, :cond_5

    .line 14
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, p2, v5

    sput-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    .line 15
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v5, p2, v5

    sput-char v5, Lcom/appsflyer/internal/dt;->values:C

    .line 16
    sget-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    sget-char v6, Lcom/appsflyer/internal/dt;->values:C

    if-ne v5, v6, :cond_2

    .line 17
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    sget-char v6, Lcom/appsflyer/internal/dt;->valueOf:C

    sub-int/2addr v6, p1

    int-to-char v6, v6

    aput-char v6, v3, v5

    .line 18
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    sget-char v6, Lcom/appsflyer/internal/dt;->values:C

    sub-int/2addr v6, p1

    int-to-char v6, v6

    aput-char v6, v3, v5

    goto/16 :goto_1

    .line 19
    :cond_2
    sget-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    div-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    .line 20
    sget-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    .line 21
    sget-char v5, Lcom/appsflyer/internal/dt;->values:C

    div-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    .line 22
    sget-char v5, Lcom/appsflyer/internal/dt;->values:C

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afErrorLog:I

    .line 23
    sget v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    sget v6, Lcom/appsflyer/internal/dt;->afErrorLog:I

    if-ne v5, v6, :cond_3

    .line 24
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    .line 25
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    .line 26
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    mul-int v5, v5, v2

    sget v6, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v5, v6

    .line 27
    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    mul-int v6, v6, v2

    sget v7, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v6, v7

    .line 28
    sget v7, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, v1, v5

    aput-char v5, v3, v7

    .line 29
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v6, v1, v6

    aput-char v6, v3, v5

    goto :goto_1

    .line 30
    :cond_3
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    if-ne v5, v6, :cond_4

    .line 31
    sget v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    .line 32
    sget v5, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afErrorLog:I

    .line 33
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    mul-int v5, v5, v2

    sget v6, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v5, v6

    .line 34
    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    mul-int v6, v6, v2

    sget v7, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v6, v7

    .line 35
    sget v7, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, v1, v5

    aput-char v5, v3, v7

    .line 36
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v6, v1, v6

    aput-char v6, v3, v5

    goto :goto_1

    .line 37
    :cond_4
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    mul-int v5, v5, v2

    sget v6, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v5, v6

    .line 38
    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    mul-int v6, v6, v2

    sget v7, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v6, v7

    .line 39
    sget v7, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, v1, v5

    aput-char v5, v3, v7

    .line 40
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v6, v1, v6

    aput-char v6, v3, v5

    .line 41
    :goto_1
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/lit8 v5, v5, 0x2

    sput v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    goto/16 :goto_0

    .line 42
    :cond_5
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v3}, Ljava/lang/String;-><init>([C)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 43
    monitor-exit v0

    throw p0
.end method

.method private static valueOf(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 4
    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x25

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->values:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    .line 5
    invoke-static {p0, v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result p0

    const/16 v0, 0x10

    .line 6
    invoke-static {p0, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    move-result-object p0

    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/c;->values:I

    rem-int/2addr v0, v1

    const/16 v1, 0x3f

    if-nez v0, :cond_0

    const/16 v0, 0x3f

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eq v0, v1, :cond_1

    return-object p0

    :cond_1
    const/4 v0, 0x0

    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method private static valueOf(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lcom/appsflyer/internal/c;->valueOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result p0

    invoke-virtual {v0, p2, p0}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    sget p2, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 p2, p2, 0x17

    rem-int/lit16 v0, p2, 0x80

    sput v0, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 p2, p2, 0x2

    if-nez p2, :cond_0

    const/4 p1, 0x1

    :cond_0
    if-eqz p1, :cond_1

    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    return-object p0
.end method

.method private static values(Ljava/lang/String;I)Ljava/lang/String;
    .locals 6

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    :cond_0
    check-cast p0, [C

    .line 4
    sget-object v0, Lcom/appsflyer/internal/do;->values:Ljava/lang/Object;

    monitor-enter v0

    .line 5
    :try_start_0
    sput p1, Lcom/appsflyer/internal/do;->valueOf:I

    .line 6
    array-length p1, p0

    new-array p1, p1, [C

    const/4 v1, 0x0

    .line 7
    sput v1, Lcom/appsflyer/internal/do;->AFKeystoreWrapper:I

    :goto_0
    sget v1, Lcom/appsflyer/internal/do;->AFKeystoreWrapper:I

    array-length v2, p0

    if-ge v1, v2, :cond_1

    .line 8
    sget v1, Lcom/appsflyer/internal/do;->AFKeystoreWrapper:I

    sget v2, Lcom/appsflyer/internal/do;->AFKeystoreWrapper:I

    aget-char v2, p0, v2

    sget v3, Lcom/appsflyer/internal/do;->AFKeystoreWrapper:I

    sget v4, Lcom/appsflyer/internal/do;->valueOf:I

    mul-int v3, v3, v4

    xor-int/2addr v2, v3

    int-to-long v2, v2

    sget-wide v4, Lcom/appsflyer/internal/c;->valueOf:J

    xor-long/2addr v2, v4

    long-to-int v3, v2

    int-to-char v2, v3

    aput-char v2, p1, v1

    .line 9
    sget v1, Lcom/appsflyer/internal/do;->AFKeystoreWrapper:I

    add-int/lit8 v1, v1, 0x1

    sput v1, Lcom/appsflyer/internal/do;->AFKeystoreWrapper:I

    goto :goto_0

    .line 10
    :cond_1
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, p1}, Ljava/lang/String;-><init>([C)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 11
    monitor-exit v0

    throw p0
.end method

.method private static values(Ljava/lang/String;)Z
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x4f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x32

    if-nez v0, :cond_0

    const/16 v0, 0x32

    goto :goto_0

    :cond_0
    const/16 v0, 0x16

    :goto_0
    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v1, :cond_1

    .line 2
    :try_start_0
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    const/4 p0, 0x1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x0

    .line 3
    :goto_1
    sget v0, Lcom/appsflyer/internal/c;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x6d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c;->values:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    if-eqz v2, :cond_3

    const/4 v0, 0x0

    :try_start_1
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return p0

    :catchall_0
    move-exception p0

    throw p0

    :cond_3
    return p0

    :catch_0
    return v3
.end method
