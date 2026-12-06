.class public final Lcom/appsflyer/internal/c$a;
.super Ljava/util/HashMap;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/appsflyer/internal/c$a$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/HashMap<",
        "Ljava/lang/String;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field private static AFInAppEventParameterName:[I = null

.field private static AFInAppEventType:C = '\u0000'

.field private static AFKeystoreWrapper:C = '\u0000'

.field private static AFLogger:I = 0x1

.field private static afDebugLog:C

.field private static afInfoLog:I

.field private static afRDLog:C


# instance fields
.field private final valueOf:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final values:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x12

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/appsflyer/internal/c$a;->AFInAppEventParameterName:[I

    const v0, 0xf629

    sput-char v0, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper:C

    const/16 v0, 0xe94

    sput-char v0, Lcom/appsflyer/internal/c$a;->afDebugLog:C

    const v0, 0xe0de

    sput-char v0, Lcom/appsflyer/internal/c$a;->AFInAppEventType:C

    const/16 v0, 0x755f

    sput-char v0, Lcom/appsflyer/internal/c$a;->afRDLog:C

    return-void

    :array_0
    .array-data 4
        0x194d8084
        0x65a26a38
        0x384ab052
        -0x1800312f
        0x2a6e8870
        -0x7a55d0ed
        0x1a86c1f9
        0x7232b7ac
        0x1931d37e
        -0x5dec179d
        -0x1f80272a
        -0x798b4761
        -0x47b385c0
        0x45c16107
        0x5b859305
        -0x684d7e82
        -0x200432d0
        -0x52c2e35
    .end array-data
.end method

.method public constructor <init>(Ljava/util/Map;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/appsflyer/internal/c$a;->valueOf:Ljava/util/Map;

    .line 3
    iput-object p2, p0, Lcom/appsflyer/internal/c$a;->values:Landroid/content/Context;

    .line 4
    invoke-direct {p0}, Lcom/appsflyer/internal/c$a;->valueOf()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0}, Lcom/appsflyer/internal/c$a;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private AFInAppEventParameterName()Ljava/lang/String;
    .locals 23

    move-object/from16 v1, p0

    const-string v2, ""

    const-wide/16 v3, 0x0

    const/4 v5, 0x5

    const/16 v8, 0xb

    const/16 v10, 0x10

    const/4 v12, 0x6

    const/4 v13, 0x4

    const/4 v14, 0x3

    const/4 v15, 0x1

    const/4 v6, 0x2

    const/4 v9, 0x0

    .line 1
    :try_start_0
    iget-object v0, v1, Lcom/appsflyer/internal/c$a;->valueOf:Ljava/util/Map;

    new-array v7, v12, [I

    const v19, -0x4d8eac52

    aput v19, v7, v9

    const v19, 0x300d80f0

    aput v19, v7, v15

    const v19, -0x30426a4

    aput v19, v7, v6

    const v19, -0x695db74b

    aput v19, v7, v14

    const v19, -0x1145b4d6

    aput v19, v7, v13

    const v19, 0x56978b9

    aput v19, v7, v5

    const/16 v5, 0x30

    invoke-static {v2, v5}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;C)I

    move-result v20

    rsub-int/lit8 v11, v20, 0xb

    invoke-static {v7, v11}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v7, v1, Lcom/appsflyer/internal/c$a;->valueOf:Ljava/util/Map;

    const-string v11, "\uea54\udea6\ue17a\ue2bf\u4d39\u7769\u20d2\u83b9\uae88\u2d84\u2b53\u380b\u525c\u08ce\uddfd\u23bb"

    invoke-static {v2, v5, v9}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;CI)I

    move-result v5

    add-int/2addr v5, v10

    invoke-static {v11, v5}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v7, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    new-array v7, v13, [I

    const v11, -0x5134d19b

    aput v11, v7, v9

    const v11, -0x62740161

    aput v11, v7, v15

    const v11, -0x4014c50c

    aput v11, v7, v6

    const v11, -0x7516d7f0

    aput v11, v7, v14

    .line 3
    invoke-static {v3, v4}, Landroid/widget/ExpandableListView;->getPackedPositionChild(J)I

    move-result v11

    add-int/2addr v11, v12

    invoke-static {v7, v11}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v7

    const-string v11, "\u10d7\uf3c5\u12d4\u452c\u4cfd\u6544"

    const v20, 0x1000005

    .line 4
    invoke-static {v9, v9, v9}, Landroid/graphics/Color;->rgb(III)I

    move-result v21

    add-int v3, v21, v20

    invoke-static {v11, v3}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/ai;->AFInAppEventParameterName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 6
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    sget v3, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    add-int/lit8 v3, v3, 0x47

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/c$a;->AFLogger:I

    rem-int/2addr v3, v6

    goto :goto_0

    :catch_0
    move-exception v0

    .line 8
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v4, 0x16

    new-array v5, v4, [I

    fill-array-data v5, :array_0

    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result v7

    shr-int/2addr v7, v4

    add-int/lit8 v7, v7, 0x2c

    invoke-static {v5, v7}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0xa

    new-array v4, v3, [I

    fill-array-data v4, :array_1

    invoke-static {}, Landroid/view/ViewConfiguration;->getTouchSlop()I

    move-result v3

    const/16 v5, 0x8

    shr-int/2addr v3, v5

    const/16 v5, 0x12

    rsub-int/lit8 v3, v3, 0x12

    invoke-static {v4, v3}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    move-object v3, v0

    const/16 v4, 0x11

    .line 10
    :try_start_1
    iget-object v0, v1, Lcom/appsflyer/internal/c$a;->values:Landroid/content/Context;

    const/4 v5, 0x0

    new-instance v7, Landroid/content/IntentFilter;

    const/16 v11, 0x14

    new-array v11, v11, [I

    const v20, -0x1f3bded4

    aput v20, v11, v9

    const v20, 0x230aabdb

    aput v20, v11, v15

    const v20, -0x3760d73a

    aput v20, v11, v6

    const v20, 0x9f7ab26

    aput v20, v11, v14

    const v20, -0x6132e262

    aput v20, v11, v13

    const v20, 0x6db144f0

    const/16 v19, 0x5

    aput v20, v11, v19

    const v19, 0xb1b40b9

    aput v19, v11, v12

    const/16 v19, 0x7

    const v20, 0x78e0f26

    aput v20, v11, v19

    const v19, 0x75948a08

    const/16 v17, 0x8

    aput v19, v11, v17

    const/16 v19, 0x9

    const v20, -0x2ef7267a

    aput v20, v11, v19

    const v19, -0x6db0656e

    const/16 v18, 0xa

    aput v19, v11, v18

    const v18, 0x4b805b66    # 1.6824012E7f

    aput v18, v11, v8

    const/16 v18, 0xc

    const v19, 0x63528f31

    aput v19, v11, v18

    const/16 v18, 0xd

    const v19, -0xd851a93

    aput v19, v11, v18

    const/16 v18, 0xe

    const v19, -0x52b9ca0a

    aput v19, v11, v18

    const/16 v18, 0xf

    const v19, 0xce24e53

    aput v19, v11, v18

    const v18, -0x3f7c773

    aput v18, v11, v10

    const v18, 0x6c22da9c

    aput v18, v11, v4

    const v18, 0x44720377

    const/16 v16, 0x12

    aput v18, v11, v16

    const v16, -0x50766f8d

    const/16 v18, 0x13

    aput v16, v11, v18

    invoke-static {v9, v9}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    move-result v16

    rsub-int/lit8 v4, v16, 0x25

    invoke-static {v11, v4}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v7, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5, v7}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    const/16 v4, -0xa8c

    if-eqz v0, :cond_0

    .line 11
    sget v5, Lcom/appsflyer/internal/c$a;->AFLogger:I

    add-int/lit8 v5, v5, 0x29

    rem-int/lit16 v7, v5, 0x80

    sput v7, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    rem-int/2addr v5, v6

    :try_start_2
    const-string v5, "\u98de\ud902\u53d9\u4dd6\ub9fb\u2371\u525c\u08ce\u5f48\u970d\uddfd\u23bb"

    .line 12
    invoke-static {v2}, Landroid/view/KeyEvent;->keyCodeFromString(Ljava/lang/String;)I

    move-result v7

    add-int/2addr v7, v8

    invoke-static {v5, v7}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v4

    .line 13
    :cond_0
    iget-object v0, v1, Lcom/appsflyer/internal/c$a;->values:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->nativeLibraryDir:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    if-eqz v0, :cond_1

    const/4 v5, 0x0

    goto :goto_1

    :cond_1
    const/4 v5, 0x1

    :goto_1
    if-eqz v5, :cond_2

    goto :goto_3

    .line 14
    :cond_2
    sget v5, Lcom/appsflyer/internal/c$a;->AFLogger:I

    add-int/lit8 v5, v5, 0x29

    rem-int/lit16 v7, v5, 0x80

    sput v7, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    rem-int/2addr v5, v6

    const-string v7, "\u7dc6\u1e94\u877b\u9ad3"

    if-eqz v5, :cond_3

    :try_start_3
    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result v5

    add-int/lit8 v5, v5, -0x54

    add-int/2addr v5, v13

    invoke-static {v7, v5}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_4

    .line 15
    :cond_3
    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result v5

    const/16 v8, 0x16

    shr-int/2addr v5, v8

    add-int/2addr v5, v14

    invoke-static {v7, v5}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    if-eqz v0, :cond_4

    const/4 v0, 0x0

    goto :goto_2

    :cond_4
    const/4 v0, 0x1

    :goto_2
    if-eqz v0, :cond_6

    :cond_5
    :goto_3
    const/4 v0, 0x0

    goto :goto_5

    .line 16
    :cond_6
    :goto_4
    sget v0, Lcom/appsflyer/internal/c$a;->AFLogger:I

    add-int/lit8 v0, v0, 0x13

    rem-int/lit16 v5, v0, 0x80

    sput v5, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    rem-int/2addr v0, v6

    const/4 v0, 0x1

    .line 17
    :goto_5
    :try_start_4
    iget-object v5, v1, Lcom/appsflyer/internal/c$a;->values:Landroid/content/Context;

    new-array v7, v13, [I

    const v8, -0x7c91f5d4

    aput v8, v7, v9

    const v8, -0x317d433e

    aput v8, v7, v15

    const v8, -0x6f1dfe2f

    aput v8, v7, v6

    const v8, 0x765cb9ee

    aput v8, v7, v14

    invoke-static {v9}, Landroid/graphics/Color;->green(I)I

    move-result v8

    sub-int/2addr v12, v8

    invoke-static {v7, v12}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/hardware/SensorManager;

    const/4 v7, -0x1

    .line 18
    invoke-virtual {v5, v7}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    .line 19
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\ue086\u7b38"

    invoke-static {v9}, Landroid/graphics/Color;->blue(I)I

    move-result v11

    rsub-int/lit8 v11, v11, 0x1

    invoke-static {v8, v11}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, "\u0fb0\u844e"

    invoke-static {}, Landroid/os/Process;->getElapsedCpuTime()J

    move-result-wide v11

    const-wide/16 v21, 0x0

    cmp-long v8, v11, v21

    sub-int/2addr v14, v8

    invoke-static {v4, v14}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "\u9b82\ud729"

    invoke-static {}, Landroid/view/ViewConfiguration;->getEdgeSlop()I

    move-result v4

    shr-int/2addr v4, v10

    rsub-int/lit8 v4, v4, 0x2

    invoke-static {v0, v4}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    new-array v0, v6, [I

    const v4, 0x7f653bc0

    aput v4, v0, v9

    const v4, 0x4f56c255

    aput v4, v0, v15

    invoke-static {v9, v9}, Landroid/view/View;->resolveSize(II)I

    move-result v4

    sub-int/2addr v6, v4

    invoke-static {v0, v6}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v1, Lcom/appsflyer/internal/c$a;->valueOf:Ljava/util/Map;

    .line 20
    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 21
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/appsflyer/internal/c$a$e;->AFInAppEventType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_6

    :catch_1
    move-exception v0

    .line 22
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v5, 0x16

    new-array v5, v5, [I

    fill-array-data v5, :array_2

    invoke-static {}, Landroid/view/KeyEvent;->getModifierMetaStateMask()I

    move-result v6

    int-to-byte v6, v6

    add-int/lit8 v6, v6, 0x2d

    invoke-static {v5, v6}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x8

    new-array v3, v3, [I

    fill-array-data v3, :array_3

    invoke-static {v2}, Landroid/os/Process;->getGidForName(Ljava/lang/String;)I

    move-result v2

    const/16 v4, 0x11

    add-int/2addr v2, v4

    invoke-static {v3, v2}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_6
    return-object v0

    nop

    :array_0
    .array-data 4
        0x7e0ab9bd
        -0x2bb8a507
        -0x2ec2c52e
        0x3691b994
        -0x52e66e8f
        -0xbfebc5a
        -0x669cb574
        0x5465fcc8
        0x177260cb
        0x614e4088
        0xc53f168
        -0x32ea8ae8    # -1.5671744E8f
        0x7d6ca614    # 1.9660008E37f
        0xa4857f8
        -0x33e5b19c    # -4.0450448E7f
        -0x6e31b698
        -0x1853b242
        0x6805cf89
        -0x33b609cd    # -5.2943052E7f
        -0x575db44b
        -0x7cdfe4de
        -0x547ef780
    .end array-data

    :array_1
    .array-data 4
        0x480e9305
        -0x1b7e1f20
        -0x2dca5806
        0x4a0a2976    # 2263645.5f
        -0x131b17c7
        -0x3fbcf65c
        0x1345ec3c
        -0x391844ac
        -0x2323416c
        0xd1c27e9
    .end array-data

    :array_2
    .array-data 4
        0x7e0ab9bd
        -0x2bb8a507
        -0x2ec2c52e
        0x3691b994
        -0x52e66e8f
        -0xbfebc5a
        -0x669cb574
        0x5465fcc8
        0x177260cb
        0x614e4088
        0xc53f168
        -0x32ea8ae8    # -1.5671744E8f
        0x7d6ca614    # 1.9660008E37f
        0xa4857f8
        -0x33e5b19c    # -4.0450448E7f
        -0x6e31b698
        -0x1853b242
        0x6805cf89
        -0x33b609cd    # -5.2943052E7f
        -0x575db44b
        -0x7cdfe4de
        -0x547ef780
    .end array-data

    :array_3
    .array-data 4
        -0x6bb536b2
        0xe502cf3
        0x1cb5aaff
        -0x40ff16c
        -0x3e69bf1d
        -0x5fd4fca1
        0x1e5a44e7
        0x620cad38
    .end array-data
.end method

.method private static varargs AFInAppEventType([Ljava/lang/String;)Ljava/lang/StringBuilder;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x3

    if-ge v2, v3, :cond_0

    .line 2
    sget v3, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    add-int/lit8 v3, v3, 0x2b

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/c$a;->AFLogger:I

    rem-int/lit8 v3, v3, 0x2

    .line 3
    aget-object v3, p0, v2

    .line 4
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 6
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    sget v4, Lcom/appsflyer/internal/c$a;->AFLogger:I

    add-int/lit8 v4, v4, 0x51

    rem-int/lit16 v5, v4, 0x80

    sput v5, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    rem-int/lit8 v4, v4, 0x2

    const/4 v4, 0x0

    :goto_1
    const/16 v5, 0x40

    if-ge v4, v0, :cond_1

    const/16 v6, 0x40

    goto :goto_2

    :cond_1
    const/16 v6, 0x28

    :goto_2
    if-eq v6, v5, :cond_2

    return-object v2

    :cond_2
    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_3
    if-ge v6, v3, :cond_6

    .line 9
    sget v7, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    add-int/lit8 v7, v7, 0x79

    rem-int/lit16 v8, v7, 0x80

    sput v8, Lcom/appsflyer/internal/c$a;->AFLogger:I

    rem-int/lit8 v7, v7, 0x2

    const/16 v8, 0x8

    if-nez v7, :cond_3

    const/16 v7, 0x8

    goto :goto_4

    :cond_3
    const/16 v7, 0x1b

    :goto_4
    if-eq v7, v8, :cond_4

    .line 10
    aget-object v7, p0, v6

    .line 11
    invoke-virtual {v7, v4}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-nez v5, :cond_5

    goto :goto_5

    .line 12
    :cond_4
    aget-object v7, p0, v6

    .line 13
    invoke-virtual {v7, v4}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v8, 0xe

    .line 14
    :try_start_0
    div-int/2addr v8, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v5, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    xor-int/2addr v7, v5

    :goto_5
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :catchall_0
    move-exception p0

    .line 15
    throw p0

    .line 16
    :cond_6
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v5

    .line 17
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1
.end method

.method private static AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;
    .locals 12

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    :cond_0
    check-cast p0, [C

    .line 1
    sget-object v0, Lcom/appsflyer/internal/dr;->valueOf:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    array-length v1, p0

    new-array v1, v1, [C

    const/4 v2, 0x0

    .line 3
    sput v2, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    const/4 v3, 0x2

    new-array v4, v3, [C

    .line 4
    :goto_0
    sget v5, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    array-length v6, p0

    if-ge v5, v6, :cond_2

    .line 5
    sget v5, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    aget-char v5, p0, v5

    aput-char v5, v4, v2

    .line 6
    sget v5, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    const/4 v6, 0x1

    add-int/2addr v5, v6

    aget-char v5, p0, v5

    aput-char v5, v4, v6

    const v5, 0xe370

    const/4 v7, 0x0

    :goto_1
    const/16 v8, 0x10

    if-ge v7, v8, :cond_1

    .line 7
    aget-char v8, v4, v6

    aget-char v9, v4, v2

    add-int/2addr v9, v5

    aget-char v10, v4, v2

    shl-int/lit8 v10, v10, 0x4

    sget-char v11, Lcom/appsflyer/internal/c$a;->afRDLog:C

    add-int/2addr v10, v11

    xor-int/2addr v9, v10

    aget-char v10, v4, v2

    ushr-int/lit8 v10, v10, 0x5

    sget-char v11, Lcom/appsflyer/internal/c$a;->afDebugLog:C

    add-int/2addr v10, v11

    xor-int/2addr v9, v10

    sub-int/2addr v8, v9

    int-to-char v8, v8

    aput-char v8, v4, v6

    .line 8
    aget-char v8, v4, v2

    aget-char v9, v4, v6

    add-int/2addr v9, v5

    aget-char v10, v4, v6

    shl-int/lit8 v10, v10, 0x4

    sget-char v11, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper:C

    add-int/2addr v10, v11

    xor-int/2addr v9, v10

    aget-char v10, v4, v6

    ushr-int/lit8 v10, v10, 0x5

    sget-char v11, Lcom/appsflyer/internal/c$a;->AFInAppEventType:C

    add-int/2addr v10, v11

    xor-int/2addr v9, v10

    sub-int/2addr v8, v9

    int-to-char v8, v8

    aput-char v8, v4, v2

    const v8, 0x9e37

    sub-int/2addr v5, v8

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 9
    :cond_1
    sget v5, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    aget-char v7, v4, v2

    aput-char v7, v1, v5

    .line 10
    sget v5, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    add-int/2addr v5, v6

    aget-char v6, v4, v6

    aput-char v6, v1, v5

    .line 11
    sget v5, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    add-int/2addr v5, v3

    sput v5, Lcom/appsflyer/internal/dr;->AFKeystoreWrapper:I

    goto :goto_0

    .line 12
    :cond_2
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v1, v2, p1}, Ljava/lang/String;-><init>([CII)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 13
    monitor-exit v0

    throw p0
.end method

.method private valueOf()Ljava/lang/String;
    .locals 19

    move-object/from16 v1, p0

    .line 1
    sget v0, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    add-int/lit8 v0, v0, 0x11

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/c$a;->AFLogger:I

    const/4 v2, 0x2

    rem-int/2addr v0, v2

    const-wide/16 v3, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    .line 2
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    .line 3
    iget-object v7, v1, Lcom/appsflyer/internal/c$a;->valueOf:Ljava/util/Map;

    const/4 v8, 0x6

    new-array v8, v8, [I

    const v9, -0x4d8eac52

    aput v9, v8, v6

    const v9, 0x300d80f0

    const/4 v10, 0x1

    aput v9, v8, v10

    const v9, -0x30426a4

    aput v9, v8, v2

    const v9, -0x695db74b

    const/4 v11, 0x3

    aput v9, v8, v11

    const v9, -0x1145b4d6

    aput v9, v8, v5

    const v9, 0x56978b9

    const/4 v12, 0x5

    aput v9, v8, v12

    invoke-static {}, Landroid/view/ViewConfiguration;->getGlobalActionKeyTimeout()J

    move-result-wide v13

    cmp-long v9, v13, v3

    add-int/lit8 v9, v9, 0xb

    invoke-static {v8, v9}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    .line 4
    iget-object v8, v1, Lcom/appsflyer/internal/c$a;->valueOf:Ljava/util/Map;

    new-array v9, v5, [I

    const v13, -0x385b06b9

    aput v13, v9, v6

    const v13, -0x18a92220

    aput v13, v9, v10

    const v13, -0x1e8478e3    # -2.899918E20f

    aput v13, v9, v2

    const v13, 0x4af0fd8f    # 7896775.5f

    aput v13, v9, v11

    invoke-static {}, Landroid/view/ViewConfiguration;->getMinimumFlingVelocity()I

    move-result v13

    shr-int/lit8 v13, v13, 0x10

    add-int/2addr v13, v12

    invoke-static {v9, v13}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v8, :cond_0

    const/4 v9, 0x1

    goto :goto_0

    :cond_0
    const/4 v9, 0x0

    :goto_0
    const/16 v12, 0x30

    const/16 v13, 0x31

    if-eq v9, v10, :cond_1

    goto :goto_3

    .line 5
    :cond_1
    sget v8, Lcom/appsflyer/internal/c$a;->AFLogger:I

    add-int/lit8 v8, v8, 0x13

    rem-int/lit16 v9, v8, 0x80

    sput v9, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    rem-int/2addr v8, v2

    const/16 v9, 0x1b

    if-eqz v8, :cond_2

    const/16 v8, 0x1b

    goto :goto_1

    :cond_2
    const/16 v8, 0x31

    :goto_1
    const-string v14, ""

    const v15, -0x4e9c5ec3

    const v16, 0x5c3cabea

    const v17, -0x64477038

    const v18, -0x2d87f9a8

    if-eq v8, v9, :cond_3

    :try_start_1
    new-array v8, v5, [I

    aput v18, v8, v6

    aput v17, v8, v10

    aput v16, v8, v2

    aput v15, v8, v11

    .line 6
    invoke-static {v14, v12, v6, v6}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;CII)I

    move-result v9

    rsub-int/lit8 v9, v9, 0x7

    invoke-static {v8, v9}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v8

    :goto_2
    invoke-virtual {v8}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v8

    goto :goto_3

    :cond_3
    new-array v8, v5, [I

    aput v18, v8, v6

    aput v17, v8, v10

    aput v16, v8, v2

    aput v15, v8, v11

    const/16 v9, 0x32

    const/16 v15, 0x63

    invoke-static {v14, v15, v6, v6}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;CII)I

    move-result v14

    shr-int/2addr v9, v14

    invoke-static {v8, v9}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v8

    goto :goto_2

    .line 7
    :goto_3
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->reverse()Ljava/lang/StringBuilder;

    new-array v7, v11, [Ljava/lang/String;

    aput-object v0, v7, v6

    aput-object v8, v7, v10

    .line 9
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    aput-object v0, v7, v2

    invoke-static {v7}, Lcom/appsflyer/internal/c$a;->AFInAppEventType([Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v7
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-le v7, v5, :cond_4

    .line 11
    sget v8, Lcom/appsflyer/internal/c$a;->AFLogger:I

    add-int/lit8 v8, v8, 0x79

    rem-int/lit16 v9, v8, 0x80

    sput v9, Lcom/appsflyer/internal/c$a;->afInfoLog:I

    rem-int/2addr v8, v2

    .line 12
    :try_start_2
    invoke-virtual {v0, v5, v7}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    goto :goto_5

    :cond_4
    :goto_4
    if-ge v7, v5, :cond_5

    add-int/lit8 v7, v7, 0x1

    .line 13
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_5
    :goto_5
    new-array v2, v2, [I

    const v7, -0x2d14854f

    aput v7, v2, v6

    const v7, 0x773ed404

    aput v7, v2, v10

    .line 14
    invoke-static {v12}, Landroid/text/AndroidCharacter;->getMirror(C)C

    move-result v7

    rsub-int/lit8 v7, v7, 0x33

    invoke-static {v2, v7}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v6, v2}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v3, v4}, Landroid/widget/ExpandableListView;->getPackedPositionGroup(J)I

    move-result v3

    add-int/lit8 v3, v3, 0x2a

    const-string v4, "\uaae8\u8277\u12e8\u9ede\uf02d\u1fde\u96c2\u2834\u947b\uc2b8\ub9fb\u2371\u525c\u08ce\u457e\u7553\ucd06\uc57b\u7709\u99c5\u83d3\ua818\u7709\u99c5\uebf7\uc41f\ub231\ud21d\u417a\u8909\u09fc\u9b5e\u805f\ud019\u05d4\u14f8\u859f\u4f76\u4254\u2e0c\uba70\uc7aa"

    invoke-static {v4, v3}, Lcom/appsflyer/internal/c$a;->AFKeystoreWrapper(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    new-array v0, v5, [I

    .line 17
    fill-array-data v0, :array_0

    invoke-static {v6, v6, v6, v6}, Landroid/graphics/Color;->argb(IIII)I

    move-result v2

    rsub-int/lit8 v2, v2, 0x7

    invoke-static {v0, v2}, Lcom/appsflyer/internal/c$a;->values([II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :array_0
    .array-data 4
        -0x3e9b3d3a
        -0x5720be91
        0x160a9bb7
        0x3824cda0
    .end array-data
.end method

.method private static values([II)Ljava/lang/String;
    .locals 12

    .line 1
    sget-object v0, Lcom/appsflyer/internal/dp;->valueOf:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x4

    :try_start_0
    new-array v1, v1, [C

    .line 2
    array-length v2, p0

    const/4 v3, 0x1

    shl-int/2addr v2, v3

    new-array v2, v2, [C

    .line 3
    sget-object v4, Lcom/appsflyer/internal/c$a;->AFInAppEventParameterName:[I

    invoke-virtual {v4}, [I->clone()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [I

    const/4 v5, 0x0

    .line 4
    sput v5, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    :goto_0
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    array-length v7, p0

    if-ge v6, v7, :cond_1

    .line 5
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    aget v6, p0, v6

    const/16 v7, 0x10

    shr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v5

    .line 6
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    aget v6, p0, v6

    int-to-char v6, v6

    aput-char v6, v1, v3

    .line 7
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v3

    aget v6, p0, v6

    shr-int/2addr v6, v7

    int-to-char v6, v6

    const/4 v8, 0x2

    aput-char v6, v1, v8

    .line 8
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v3

    aget v6, p0, v6

    int-to-char v6, v6

    const/4 v9, 0x3

    aput-char v6, v1, v9

    .line 9
    aget-char v6, v1, v5

    shl-int/2addr v6, v7

    aget-char v10, v1, v3

    add-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->values:I

    .line 10
    aget-char v6, v1, v8

    shl-int/2addr v6, v7

    aget-char v10, v1, v9

    add-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 11
    invoke-static {v4}, Lcom/appsflyer/internal/dp;->valueOf([I)V

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v7, :cond_0

    .line 12
    sget v10, Lcom/appsflyer/internal/dp;->values:I

    aget v11, v4, v6

    xor-int/2addr v10, v11

    .line 13
    sput v10, Lcom/appsflyer/internal/dp;->values:I

    invoke-static {v10}, Lcom/appsflyer/internal/dp;->valueOf(I)I

    move-result v10

    sget v11, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    xor-int/2addr v10, v11

    sput v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 14
    sget v10, Lcom/appsflyer/internal/dp;->values:I

    .line 15
    sget v11, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    sput v11, Lcom/appsflyer/internal/dp;->values:I

    .line 16
    sput v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 17
    :cond_0
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    .line 18
    sget v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    sput v10, Lcom/appsflyer/internal/dp;->values:I

    .line 19
    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    aget v10, v4, v7

    xor-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 20
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    const/16 v10, 0x11

    aget v10, v4, v10

    xor-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->values:I

    .line 21
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 22
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    ushr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v5

    .line 23
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    int-to-char v6, v6

    aput-char v6, v1, v3

    .line 24
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    ushr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v8

    .line 25
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    int-to-char v6, v6

    aput-char v6, v1, v9

    .line 26
    invoke-static {v4}, Lcom/appsflyer/internal/dp;->valueOf([I)V

    .line 27
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    aget-char v7, v1, v5

    aput-char v7, v2, v6

    .line 28
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v3

    aget-char v7, v1, v3

    aput-char v7, v2, v6

    .line 29
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v8

    aget-char v7, v1, v8

    aput-char v7, v2, v6

    .line 30
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v9

    aget-char v7, v1, v9

    aput-char v7, v2, v6

    .line 31
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v8

    sput v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    goto/16 :goto_0

    .line 32
    :cond_1
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v2, v5, p1}, Ljava/lang/String;-><init>([CII)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 33
    monitor-exit v0

    throw p0
.end method
