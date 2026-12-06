.class final Lcom/appsflyer/internal/c$a$e;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/c$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "e"
.end annotation


# static fields
.field private static AFInAppEventParameterName:I = 0x1

.field private static AFKeystoreWrapper:I

.field private static values:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x12

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/appsflyer/internal/c$a$e;->values:[I

    return-void

    :array_0
    .array-data 4
        -0x4bc4b7ba
        -0x67dec64d
        0x5b8bb886
        0x25536762
        -0x1b1d8120
        -0x354263d1    # -6213143.5f
        -0x150694d2
        -0x1e7343eb
        -0x4345e623
        0x51ca4ff1
        0xa63fe59
        0x7eaef0d5
        0x18b6bac3
        -0x6a609298
        -0x487f2f33
        0x23048f66
        -0x6321cd00
        -0xe108a31
    .end array-data
.end method

.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static AFInAppEventParameterName(Ljava/lang/String;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    add-int/lit8 v0, v0, 0x5f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object p0

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :try_start_0
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    sget v0, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    add-int/lit8 v0, v0, 0x1b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    rem-int/lit8 v0, v0, 0x2

    return-object p0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method static AFInAppEventType(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x21

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {p0}, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName(Ljava/lang/String;)[B

    move-result-object p0

    if-eq v0, v1, :cond_1

    invoke-static {p0}, Lcom/appsflyer/internal/c$a$e;->values([B)[B

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper([B)Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    :cond_1
    invoke-static {p0}, Lcom/appsflyer/internal/c$a$e;->values([B)[B

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper([B)Ljava/lang/String;

    move-result-object p0

    const/4 v0, 0x0

    :try_start_0
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-object p0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method private static AFKeystoreWrapper([B)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    const/16 v4, 0x53

    if-ge v3, v1, :cond_0

    const/16 v5, 0x25

    goto :goto_1

    :cond_0
    const/16 v5, 0x53

    :goto_1
    if-eq v5, v4, :cond_4

    .line 3
    sget v4, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    add-int/lit8 v4, v4, 0x47

    rem-int/lit16 v5, v4, 0x80

    sput v5, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    const/4 v5, 0x2

    rem-int/2addr v4, v5

    const/4 v6, 0x1

    if-eqz v4, :cond_1

    const/4 v4, 0x1

    goto :goto_2

    :cond_1
    const/4 v4, 0x0

    :goto_2
    if-eqz v4, :cond_2

    aget-byte v4, p0, v3

    .line 4
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v4

    .line 5
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v7

    if-ne v7, v6, :cond_3

    goto :goto_3

    .line 6
    :cond_2
    aget-byte v4, p0, v3

    .line 7
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v4

    .line 8
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v7

    if-ne v7, v6, :cond_3

    .line 9
    :goto_3
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    new-array v8, v5, [I

    fill-array-data v8, :array_0

    invoke-static {v2, v2}, Landroid/view/KeyEvent;->getDeadChar(II)I

    move-result v9

    sub-int/2addr v6, v9

    invoke-static {v8, v6}, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper([II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 10
    sget v6, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    add-int/lit8 v6, v6, 0x75

    rem-int/lit16 v7, v6, 0x80

    sput v7, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    rem-int/2addr v6, v5

    .line 11
    :cond_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 12
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    nop

    :array_0
    .array-data 4
        -0x442739dd
        -0x23b3a87e
    .end array-data
.end method

.method private static AFKeystoreWrapper([II)Ljava/lang/String;
    .locals 12

    .line 13
    sget-object v0, Lcom/appsflyer/internal/dp;->valueOf:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x4

    :try_start_0
    new-array v1, v1, [C

    .line 14
    array-length v2, p0

    const/4 v3, 0x1

    shl-int/2addr v2, v3

    new-array v2, v2, [C

    .line 15
    sget-object v4, Lcom/appsflyer/internal/c$a$e;->values:[I

    invoke-virtual {v4}, [I->clone()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [I

    const/4 v5, 0x0

    .line 16
    sput v5, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    :goto_0
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    array-length v7, p0

    if-ge v6, v7, :cond_1

    .line 17
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    aget v6, p0, v6

    const/16 v7, 0x10

    shr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v5

    .line 18
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    aget v6, p0, v6

    int-to-char v6, v6

    aput-char v6, v1, v3

    .line 19
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v3

    aget v6, p0, v6

    shr-int/2addr v6, v7

    int-to-char v6, v6

    const/4 v8, 0x2

    aput-char v6, v1, v8

    .line 20
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v3

    aget v6, p0, v6

    int-to-char v6, v6

    const/4 v9, 0x3

    aput-char v6, v1, v9

    .line 21
    aget-char v6, v1, v5

    shl-int/2addr v6, v7

    aget-char v10, v1, v3

    add-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->values:I

    .line 22
    aget-char v6, v1, v8

    shl-int/2addr v6, v7

    aget-char v10, v1, v9

    add-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 23
    invoke-static {v4}, Lcom/appsflyer/internal/dp;->valueOf([I)V

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v7, :cond_0

    .line 24
    sget v10, Lcom/appsflyer/internal/dp;->values:I

    aget v11, v4, v6

    xor-int/2addr v10, v11

    .line 25
    sput v10, Lcom/appsflyer/internal/dp;->values:I

    invoke-static {v10}, Lcom/appsflyer/internal/dp;->valueOf(I)I

    move-result v10

    sget v11, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    xor-int/2addr v10, v11

    sput v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 26
    sget v10, Lcom/appsflyer/internal/dp;->values:I

    .line 27
    sget v11, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    sput v11, Lcom/appsflyer/internal/dp;->values:I

    .line 28
    sput v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 29
    :cond_0
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    .line 30
    sget v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    sput v10, Lcom/appsflyer/internal/dp;->values:I

    .line 31
    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    aget v10, v4, v7

    xor-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 32
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    const/16 v10, 0x11

    aget v10, v4, v10

    xor-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->values:I

    .line 33
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 34
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    ushr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v5

    .line 35
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    int-to-char v6, v6

    aput-char v6, v1, v3

    .line 36
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    ushr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v8

    .line 37
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    int-to-char v6, v6

    aput-char v6, v1, v9

    .line 38
    invoke-static {v4}, Lcom/appsflyer/internal/dp;->valueOf([I)V

    .line 39
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    aget-char v7, v1, v5

    aput-char v7, v2, v6

    .line 40
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v3

    aget-char v7, v1, v3

    aput-char v7, v2, v6

    .line 41
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v8

    aget-char v7, v1, v8

    aput-char v7, v2, v6

    .line 42
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v9

    aget-char v7, v1, v9

    aput-char v7, v2, v6

    .line 43
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v8

    sput v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    goto/16 :goto_0

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v2, v5, p1}, Ljava/lang/String;-><init>([CII)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 45
    monitor-exit v0

    throw p0
.end method

.method private static values([B)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    add-int/lit8 v0, v0, 0x35

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    :goto_0
    array-length v2, p0

    if-ge v1, v2, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_2

    .line 3
    sget v2, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    add-int/lit8 v2, v2, 0x1f

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    rem-int/lit8 v2, v2, 0x2

    if-nez v2, :cond_1

    .line 4
    aget-byte v2, p0, v1

    const/16 v3, 0x48

    mul-int/lit8 v4, v1, 0x2

    div-int/2addr v3, v4

    xor-int/2addr v2, v3

    int-to-byte v2, v2

    aput-byte v2, p0, v1

    add-int/lit8 v1, v1, 0x3c

    goto :goto_0

    :cond_1
    aget-byte v2, p0, v1

    rem-int/lit8 v3, v1, 0x2

    add-int/lit8 v3, v3, 0x2a

    xor-int/2addr v2, v3

    int-to-byte v2, v2

    aput-byte v2, p0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 5
    :cond_2
    sget v1, Lcom/appsflyer/internal/c$a$e;->AFKeystoreWrapper:I

    add-int/lit8 v1, v1, 0x3

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/c$a$e;->AFInAppEventParameterName:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v2, 0x3f

    if-nez v1, :cond_3

    const/16 v1, 0x3f

    goto :goto_2

    :cond_3
    const/16 v1, 0x3c

    :goto_2
    if-eq v1, v2, :cond_4

    return-object p0

    :cond_4
    const/16 v1, 0x5d

    :try_start_0
    div-int/2addr v1, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0
.end method
