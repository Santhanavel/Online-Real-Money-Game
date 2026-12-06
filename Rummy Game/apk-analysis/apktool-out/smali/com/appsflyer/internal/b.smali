.class public Lcom/appsflyer/internal/b;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static AppsFlyer2dXConversionCallback:[B = null

.field public static getLevel:[B = null

.field private static onAppOpenAttributionNative:Ljava/lang/Object; = null

.field private static onAttributionFailureNative:Ljava/lang/Object; = null

.field public static final onConversionDataFail:[B = null

.field public static final onDeepLinkingNative:I = 0x0

.field private static onInstallConversionDataLoadedNative:I = 0x0

.field private static onInstallConversionFailureNative:J = 0x0L

.field private static onResponseErrorNative:I = 0x0

.field private static onResponseNative:I = 0x1


# direct methods
.method private static $$c(III)Ljava/lang/String;
    .locals 8

    sget v0, Lcom/appsflyer/internal/b;->onResponseNative:I

    and-int/lit8 v1, v0, 0x5

    or-int/lit8 v0, v0, 0x5

    add-int/2addr v1, v0

    rem-int/lit16 v0, v1, 0x80

    sput v0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    rem-int/lit8 v1, v1, 0x2

    xor-int/lit8 v0, p1, -0x34

    and-int/lit8 p1, p1, -0x34

    const/4 v1, 0x1

    shl-int/2addr p1, v1

    add-int/2addr v0, p1

    or-int/lit8 p1, v0, 0x38

    shl-int/2addr p1, v1

    xor-int/lit8 v0, v0, 0x38

    sub-int/2addr p1, v0

    xor-int/lit8 v0, p2, 0x68

    and-int/lit8 p2, p2, 0x68

    shl-int/2addr p2, v1

    add-int/2addr v0, p2

    or-int/lit8 p2, v0, -0x3f

    shl-int/2addr p2, v1

    xor-int/lit8 v0, v0, -0x3f

    sub-int/2addr p2, v0

    add-int/2addr p0, v1

    sget-object v0, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    new-array v2, p0, [B

    add-int/lit8 p0, p0, 0x6a

    sub-int/2addr p0, v1

    xor-int/lit8 v3, p0, -0x6a

    and-int/lit8 p0, p0, -0x6a

    shl-int/2addr p0, v1

    add-int/2addr v3, p0

    const/16 p0, 0x20

    if-nez v0, :cond_0

    const/16 v4, 0x20

    goto :goto_0

    :cond_0
    const/16 v4, 0x3c

    :goto_0
    const/4 v5, 0x0

    if-eq v4, p0, :cond_1

    const/4 v4, 0x0

    goto :goto_4

    :cond_1
    sget p0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    or-int/lit8 v4, p0, 0x3b

    shl-int/2addr v4, v1

    xor-int/lit8 p0, p0, 0x3b

    sub-int/2addr v4, p0

    rem-int/lit16 p0, v4, 0x80

    sput p0, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 v4, v4, 0x2

    const/16 p0, 0x1a

    if-nez v4, :cond_2

    const/16 v4, 0x52

    goto :goto_1

    :cond_2
    const/16 v4, 0x1a

    :goto_1
    if-eq v4, p0, :cond_3

    const/4 p0, 0x0

    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    throw p0

    :cond_3
    :goto_2
    sget p0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    and-int/lit8 v4, p0, 0x77

    or-int/lit8 p0, p0, 0x77

    add-int/2addr v4, p0

    rem-int/lit16 p0, v4, 0x80

    sput p0, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 v4, v4, 0x2

    move p0, p1

    const/4 v4, 0x0

    :goto_3
    not-int p1, p1

    sub-int/2addr p2, p1

    sub-int/2addr p2, v1

    or-int/lit8 p1, p2, -0x3

    shl-int/2addr p1, v1

    xor-int/lit8 p2, p2, -0x3

    sub-int p2, p1, p2

    move p1, p0

    :goto_4
    int-to-byte p0, p2

    aput-byte p0, v2, v4

    add-int/lit8 p0, v4, 0x2

    sub-int/2addr p0, v1

    or-int/lit8 v6, p1, -0x12

    shl-int/2addr v6, v1

    xor-int/lit8 p1, p1, -0x12

    sub-int/2addr v6, p1

    add-int/lit8 v6, v6, 0x14

    add-int/lit8 p1, v6, -0x1

    if-ne v4, v3, :cond_6

    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v2, v5}, Ljava/lang/String;-><init>([BI)V

    sget p1, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    xor-int/lit8 p2, p1, 0x9

    and-int/lit8 p1, p1, 0x9

    shl-int/2addr p1, v1

    add-int/2addr p2, p1

    rem-int/lit16 p1, p2, 0x80

    sput p1, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 p2, p2, 0x2

    if-nez p2, :cond_4

    const/4 p1, 0x0

    goto :goto_5

    :cond_4
    const/4 p1, 0x1

    :goto_5
    if-eq p1, v1, :cond_5

    const/16 p1, 0x29

    :try_start_1
    div-int/2addr p1, v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-object p0

    :catchall_1
    move-exception p0

    throw p0

    :cond_5
    return-object p0

    :cond_6
    aget-byte v4, v0, p1

    move v7, v4

    move v4, p0

    move p0, p1

    move p1, v7

    goto :goto_3
.end method

.method static constructor <clinit>()V
    .locals 51

    const-class v1, [B

    const-class v2, Ljava/lang/String;

    invoke-static {}, Lcom/appsflyer/internal/b;->init$0()V

    const/4 v3, -0x2

    .line 1
    sput v3, Lcom/appsflyer/internal/b;->onInstallConversionDataLoadedNative:I

    const-wide v3, -0x24a6de08e728e962L    # -1.1149537741395448E132

    sput-wide v3, Lcom/appsflyer/internal/b;->onInstallConversionFailureNative:J

    .line 2
    :try_start_0
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xee

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    const/16 v5, 0x25e

    int-to-short v5, v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v7, 0x47

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    invoke-static {v3, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    .line 3
    sget-object v5, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    const/4 v6, 0x0

    if-nez v5, :cond_0

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x31

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    const/16 v8, 0x3a0

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v9, v9, v7

    int-to-byte v9, v9

    invoke-static {v5, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_10

    goto :goto_0

    :cond_0
    move-object v5, v6

    :goto_0
    const/16 v8, 0x23a

    const/16 v9, 0x8

    const/4 v10, 0x2

    const/4 v11, 0x0

    const/4 v12, 0x1

    .line 4
    :try_start_1
    sget-object v13, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v13, v13, v4

    int-to-byte v13, v13

    const/16 v14, 0x2d1

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v8

    int-to-byte v15, v15

    invoke-static {v13, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v13

    .line 5
    invoke-static {v13}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v13

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x52

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v16, 0x14

    aget-byte v15, v15, v16

    int-to-short v15, v15

    sget-object v16, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v4, v16, v7

    int-to-byte v4, v4

    invoke-static {v14, v15, v4}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    new-array v14, v11, [Ljava/lang/Class;

    .line 6
    invoke-virtual {v13, v4, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    .line 7
    invoke-virtual {v4, v6, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz v4, :cond_1

    const/16 v13, 0x41

    goto :goto_1

    :cond_1
    const/16 v13, 0x4e

    :goto_1
    const/16 v14, 0x41

    if-eq v13, v14, :cond_2

    goto :goto_3

    .line 8
    :cond_2
    sget v13, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    add-int/lit8 v13, v13, 0x5d

    rem-int/lit16 v14, v13, 0x80

    sput v14, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/2addr v13, v10

    if-nez v13, :cond_3

    const/4 v13, 0x1

    goto :goto_2

    :cond_3
    const/4 v13, 0x0

    :goto_2
    if-eqz v13, :cond_4

    .line 9
    :try_start_2
    array-length v13, v6
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    move-object v1, v0

    .line 10
    throw v1

    :catch_0
    move-object v4, v6

    .line 11
    :catch_1
    :goto_3
    :try_start_3
    sget-object v13, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x2d

    aget-byte v13, v13, v14

    int-to-byte v13, v13

    or-int/lit16 v14, v13, 0x162

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v8

    int-to-byte v15, v15

    invoke-static {v13, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v13

    .line 12
    invoke-static {v13}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v13

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x15c

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    xor-int/lit16 v15, v14, 0x328

    and-int/lit16 v8, v14, 0x328

    or-int/2addr v8, v15

    int-to-short v8, v8

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v9

    int-to-byte v15, v15

    invoke-static {v14, v8, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    new-array v14, v11, [Ljava/lang/Class;

    .line 13
    invoke-virtual {v13, v8, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 14
    invoke-virtual {v8, v6, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_4

    :catch_2
    nop

    :cond_4
    :goto_4
    if-eqz v4, :cond_7

    .line 15
    sget v8, Lcom/appsflyer/internal/b;->onResponseNative:I

    add-int/lit8 v8, v8, 0x7a

    sub-int/2addr v8, v12

    rem-int/lit16 v13, v8, 0x80

    sput v13, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    rem-int/2addr v8, v10

    if-eqz v8, :cond_5

    const/16 v8, 0x52

    goto :goto_5

    :cond_5
    const/16 v8, 0x4e

    :goto_5
    const/16 v13, 0x52

    if-eq v8, v13, :cond_6

    .line 16
    :try_start_4
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    sget-object v13, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x96

    aget-byte v13, v13, v14

    int-to-byte v13, v13

    const/16 v14, 0xc1

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v9

    int-to-byte v15, v15

    invoke-static {v13, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v13

    .line 17
    :goto_6
    invoke-virtual {v8, v13, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v8

    .line 18
    invoke-virtual {v8, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    goto :goto_7

    .line 19
    :cond_6
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    sget-object v13, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x4baf

    aget-byte v13, v13, v14

    int-to-byte v13, v13

    const/16 v14, 0x3756

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v17, 0x30

    aget-byte v15, v15, v17

    int-to-byte v15, v15

    invoke-static {v13, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v13
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_6

    :catch_3
    :cond_7
    move-object v8, v6

    :goto_7
    const/16 v13, 0x15

    if-eqz v4, :cond_8

    const/16 v14, 0x49

    goto :goto_8

    :cond_8
    const/16 v14, 0x15

    :goto_8
    if-eq v14, v13, :cond_9

    .line 20
    :try_start_5
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v17, 0x83

    aget-byte v15, v15, v17

    int-to-byte v15, v15

    const/16 v13, 0x118

    int-to-short v13, v13

    sget-object v18, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v10, v18, v9

    int-to-byte v10, v10

    invoke-static {v15, v13, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v10

    .line 21
    invoke-virtual {v14, v10, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    .line 22
    invoke-virtual {v10, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_9

    :catch_4
    :cond_9
    move-object v10, v6

    :goto_9
    if-eqz v4, :cond_a

    .line 23
    :try_start_6
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v13

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x96

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    xor-int/lit16 v15, v14, 0xc5

    and-int/lit16 v7, v14, 0xc5

    or-int/2addr v7, v15

    int-to-short v7, v7

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v9

    int-to-byte v15, v15

    invoke-static {v14, v7, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v7

    .line 24
    invoke-virtual {v13, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 25
    invoke-virtual {v7, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_a

    :catch_5
    :cond_a
    move-object v4, v6

    :goto_a
    const/16 v7, 0x2c

    const/16 v13, 0x22

    if-eqz v8, :cond_b

    goto :goto_b

    :cond_b
    if-nez v5, :cond_c

    move-object v8, v6

    goto :goto_b

    .line 26
    :cond_c
    :try_start_7
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x96

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    const/16 v15, 0x235

    int-to-short v15, v15

    sget-object v20, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v21, 0x5d

    aget-byte v6, v20, v21

    int-to-byte v6, v6

    invoke-static {v14, v15, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_10

    :try_start_8
    new-array v6, v12, [Ljava/lang/Object;

    aput-object v5, v6, v11

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v5, v5, v7

    int-to-byte v5, v5

    const/16 v8, 0x350

    int-to-short v8, v8

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v14, v14, v13

    int-to-byte v14, v14

    invoke-static {v5, v8, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    new-array v8, v12, [Ljava/lang/Class;

    aput-object v2, v8, v11

    invoke-virtual {v5, v8}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v5

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4e

    :goto_b
    if-eqz v4, :cond_d

    const/4 v5, 0x0

    goto :goto_c

    :cond_d
    const/4 v5, 0x1

    :goto_c
    if-eqz v5, :cond_10

    .line 27
    :try_start_9
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v4, v4, v11

    int-to-byte v4, v4

    const/16 v5, 0x2ac

    int-to-short v5, v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v13

    int-to-byte v6, v6

    invoke-static {v4, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_10

    :try_start_a
    new-array v5, v12, [Ljava/lang/Object;

    aput-object v4, v5, v11

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x1d

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0xee

    aget-byte v6, v6, v14

    int-to-short v6, v6

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v14, v14, v13

    int-to-byte v14, v14

    invoke-static {v4, v6, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x96

    aget-byte v6, v6, v14

    int-to-byte v6, v6

    const/16 v14, 0x2b9

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v9

    int-to-byte v15, v15

    invoke-static {v6, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    new-array v14, v12, [Ljava/lang/Class;

    aput-object v2, v14, v11

    invoke-virtual {v4, v6, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    const/4 v6, 0x0

    invoke-virtual {v4, v6, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    :try_start_b
    new-array v5, v12, [Ljava/lang/Object;

    aput-object v4, v5, v11

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v4, v4, v7

    int-to-byte v4, v4

    const/16 v6, 0x350

    int-to-short v6, v6

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v14, v14, v13

    int-to-byte v14, v14

    invoke-static {v4, v6, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    new-array v6, v12, [Ljava/lang/Class;

    aput-object v2, v6, v11

    invoke-virtual {v4, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    goto :goto_d

    :catchall_1
    move-exception v0

    move-object v1, v0

    :try_start_c
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_e

    throw v2

    :cond_e
    throw v1

    :catchall_2
    move-exception v0

    move-object v1, v0

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_f

    throw v2

    :cond_f
    throw v1

    :cond_10
    :goto_d
    const/16 v5, 0x9

    if-nez v10, :cond_12

    if-eqz v8, :cond_12

    .line 28
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v5

    int-to-byte v6, v6

    const/16 v10, 0xf0

    int-to-short v10, v10

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x47

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    invoke-static {v6, v10, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_10

    const/4 v10, 0x2

    :try_start_d
    new-array v14, v10, [Ljava/lang/Object;

    aput-object v6, v14, v12

    aput-object v8, v14, v11

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    const/16 v10, 0x350

    int-to-short v10, v10

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v13

    int-to-byte v15, v15

    invoke-static {v6, v10, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v15, 0x2

    new-array v5, v15, [Ljava/lang/Class;

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v15, v15, v7

    int-to-byte v15, v15

    sget-object v21, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v7, v21, v13

    int-to-byte v7, v7

    invoke-static {v15, v10, v7}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v7

    aput-object v7, v5, v11

    aput-object v2, v5, v12

    invoke-virtual {v6, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v5

    invoke-virtual {v5, v14}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    goto :goto_e

    :catchall_3
    move-exception v0

    move-object v1, v0

    :try_start_e
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_11

    throw v2

    :cond_11
    throw v1
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_10

    .line 29
    :cond_12
    :goto_e
    sget v5, Lcom/appsflyer/internal/b;->onResponseNative:I

    or-int/lit8 v6, v5, 0x79

    shl-int/2addr v6, v12

    xor-int/lit8 v5, v5, 0x79

    sub-int/2addr v6, v5

    rem-int/lit16 v5, v6, 0x80

    sput v5, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v5, 0x2

    rem-int/2addr v6, v5

    .line 30
    :try_start_f
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x2d

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    const/16 v6, 0x210

    int-to-short v6, v6

    sget-object v7, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x23a

    aget-byte v7, v7, v14

    int-to-byte v7, v7

    invoke-static {v5, v6, v7}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v7, 0x21f

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    const/16 v7, 0x18c

    int-to-short v7, v7

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v14, v14, v9

    int-to-byte v14, v14

    invoke-static {v6, v7, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    invoke-virtual {v5, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v7, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_4d

    .line 31
    :try_start_10
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v7, 0x2c

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    const/16 v7, 0x350

    int-to-short v7, v7

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v14, v14, v13

    int-to-byte v14, v14

    invoke-static {v6, v7, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/16 v14, 0x9

    invoke-static {v6, v14}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Ljava/lang/Object;

    const/4 v14, 0x0

    aput-object v14, v6, v11

    aput-object v10, v6, v12

    const/4 v14, 0x2

    aput-object v8, v6, v14

    const/4 v14, 0x3

    aput-object v4, v6, v14

    const/4 v15, 0x4

    aput-object v5, v6, v15

    const/16 v21, 0x5

    aput-object v10, v6, v21

    const/4 v10, 0x6

    aput-object v8, v6, v10

    const/4 v8, 0x7

    aput-object v4, v6, v8

    aput-object v5, v6, v9

    const/16 v4, 0x9

    new-array v5, v4, [Z

    aput-boolean v11, v5, v11

    aput-boolean v12, v5, v12

    const/4 v4, 0x2

    aput-boolean v12, v5, v4

    aput-boolean v12, v5, v14

    aput-boolean v12, v5, v15

    aput-boolean v12, v5, v21

    const/4 v4, 0x6

    aput-boolean v12, v5, v4

    const/4 v4, 0x7

    aput-boolean v12, v5, v4

    aput-boolean v12, v5, v9

    const/16 v4, 0x9

    new-array v8, v4, [Z

    aput-boolean v11, v8, v11

    aput-boolean v11, v8, v12

    const/4 v4, 0x2

    aput-boolean v11, v8, v4

    aput-boolean v11, v8, v14

    aput-boolean v11, v8, v15

    aput-boolean v12, v8, v21

    const/4 v4, 0x6

    aput-boolean v12, v8, v4

    const/4 v4, 0x7

    aput-boolean v12, v8, v4

    aput-boolean v12, v8, v9

    const/16 v4, 0x9

    new-array v10, v4, [Z

    aput-boolean v11, v10, v11

    aput-boolean v11, v10, v12

    const/4 v4, 0x2

    aput-boolean v12, v10, v4

    aput-boolean v12, v10, v14

    aput-boolean v11, v10, v15

    aput-boolean v11, v10, v21

    const/4 v4, 0x6

    aput-boolean v12, v10, v4

    const/4 v4, 0x7

    aput-boolean v12, v10, v4

    aput-boolean v11, v10, v9
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_10

    .line 32
    :try_start_11
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v23, 0xb

    aget-byte v4, v4, v23

    int-to-byte v4, v4

    const/16 v14, 0x4b

    int-to-short v14, v14

    sget-object v24, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v16, 0x23a

    aget-byte v13, v24, v16

    int-to-byte v13, v13

    invoke-static {v4, v14, v13}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 33
    sget-object v13, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x5d

    aget-byte v13, v13, v14

    int-to-byte v13, v13

    const/16 v14, 0x258

    int-to-short v14, v14

    sget-object v24, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v26, 0x28d

    aget-byte v9, v24, v26

    int-to-byte v9, v9

    invoke-static {v13, v14, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    invoke-virtual {v9, v4}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v4

    const/16 v9, 0x1d

    if-ne v4, v9, :cond_13

    goto :goto_f

    :cond_13
    const/16 v9, 0x1a

    if-lt v4, v9, :cond_14

    const/4 v9, 0x1

    goto :goto_10

    :cond_14
    :goto_f
    const/4 v9, 0x0

    :goto_10
    aput-boolean v9, v10, v11

    const/16 v9, 0x15

    if-lt v4, v9, :cond_15

    const/4 v13, 0x1

    goto :goto_11

    :cond_15
    const/4 v13, 0x0

    :goto_11
    aput-boolean v13, v10, v12

    if-lt v4, v9, :cond_16

    const/4 v9, 0x7

    goto :goto_12

    :cond_16
    const/16 v9, 0x3b

    :goto_12
    const/4 v13, 0x7

    if-eq v9, v13, :cond_17

    const/4 v9, 0x0

    goto :goto_13

    :cond_17
    const/4 v9, 0x1

    :goto_13
    aput-boolean v9, v10, v21

    const/16 v9, 0x10

    if-ge v4, v9, :cond_18

    const/4 v9, 0x1

    goto :goto_14

    :cond_18
    const/4 v9, 0x0

    :goto_14
    aput-boolean v9, v10, v15

    const/16 v9, 0x10

    if-ge v4, v9, :cond_19

    const/4 v4, 0x0

    goto :goto_15

    :cond_19
    const/4 v4, 0x1

    :goto_15
    xor-int/2addr v4, v12

    const/16 v9, 0x8

    aput-boolean v4, v10, v9
    :try_end_11
    .catch Ljava/lang/ClassNotFoundException; {:try_start_11 .. :try_end_11} :catch_6
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_10

    :catch_6
    const/4 v4, 0x0

    const/4 v9, 0x0

    :goto_16
    if-nez v4, :cond_1a

    const/4 v13, 0x0

    goto :goto_17

    :cond_1a
    const/4 v13, 0x1

    :goto_17
    if-eqz v13, :cond_1b

    goto/16 :goto_5c

    :cond_1b
    const/16 v13, 0x9

    if-ge v9, v13, :cond_7a

    .line 34
    :try_start_12
    aget-boolean v13, v10, v9
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_10

    if-eqz v13, :cond_79

    .line 35
    :try_start_13
    aget-boolean v24, v5, v9

    aget-object v15, v6, v9

    aget-boolean v27, v8, v9
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4b

    const/16 v28, 0x2a

    if-eqz v24, :cond_20

    if-eqz v15, :cond_1c

    const/4 v11, 0x1

    :cond_1c
    if-ne v11, v12, :cond_1e

    .line 36
    :try_start_14
    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v22, 0x2c

    aget-byte v11, v11, v22

    int-to-byte v11, v11

    sget-object v30, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v12, v30, v25

    int-to-byte v12, v12

    invoke-static {v11, v7, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v30, 0x58

    aget-byte v12, v12, v30

    int-to-byte v12, v12

    xor-int/lit16 v14, v12, 0x300

    and-int/lit16 v13, v12, 0x300

    or-int/2addr v13, v14

    int-to-short v13, v13

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v18, 0x47

    aget-byte v14, v14, v18

    int-to-byte v14, v14

    invoke-static {v12, v13, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x0

    invoke-virtual {v11, v12, v13}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v11

    invoke-virtual {v11, v15, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_4

    if-eqz v11, :cond_1e

    goto/16 :goto_18

    :catchall_4
    move-exception v0

    move-object v11, v0

    :try_start_15
    invoke-virtual {v11}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v12

    if-eqz v12, :cond_1d

    throw v12

    :cond_1d
    throw v11

    .line 37
    :cond_1e
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v12, v12, v28

    int-to-byte v12, v12

    xor-int/lit16 v13, v12, 0x13b

    and-int/lit16 v14, v12, 0x13b

    or-int/2addr v13, v14

    int-to-short v13, v13

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v24, 0x335

    aget-byte v14, v14, v24

    neg-int v14, v14

    int-to-byte v14, v14

    invoke-static {v12, v13, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v13, 0x2e

    aget-byte v12, v12, v13

    int-to-byte v12, v12

    xor-int/lit16 v14, v12, 0xdc

    and-int/lit16 v15, v12, 0xdc

    or-int/2addr v14, v15

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v13, v15, v13

    int-to-byte v13, v13

    invoke-static {v12, v14, v13}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4b

    const/4 v12, 0x1

    :try_start_16
    new-array v13, v12, [Ljava/lang/Object;

    const/4 v12, 0x0

    aput-object v11, v13, v12

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0xa9

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    const/16 v12, 0x30e

    int-to-short v12, v12

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x22

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    invoke-static {v11, v12, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11

    const/4 v12, 0x1

    new-array v14, v12, [Ljava/lang/Class;

    const/4 v12, 0x0

    aput-object v2, v14, v12

    invoke-virtual {v11, v14}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v11

    invoke-virtual {v11, v13}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Throwable;

    throw v11
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    :catchall_5
    move-exception v0

    move-object v11, v0

    :try_start_17
    invoke-virtual {v11}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v12

    if-eqz v12, :cond_1f

    throw v12

    :cond_1f
    throw v11
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4b

    :cond_20
    :goto_18
    if-eqz v24, :cond_36

    .line 38
    :try_start_18
    new-instance v11, Ljava/util/Random;

    invoke-direct {v11}, Ljava/util/Random;-><init>()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_14

    .line 39
    :try_start_19
    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v13, 0x1d

    aget-byte v12, v12, v13

    int-to-byte v12, v12

    sget-object v13, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0xee

    aget-byte v13, v13, v14

    int-to-short v13, v13

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v14, v14, v25

    int-to-byte v14, v14

    invoke-static {v12, v13, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    sget-object v13, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x10

    aget-byte v13, v13, v14

    int-to-byte v13, v13

    const/16 v14, 0x369

    int-to-short v14, v14

    sget-object v32, Lcom/appsflyer/internal/b;->onConversionDataFail:[B
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_12

    move-object/from16 v33, v3

    const/16 v18, 0x47

    :try_start_1a
    aget-byte v3, v32, v18

    int-to-byte v3, v3

    invoke-static {v13, v14, v3}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    const/4 v13, 0x0

    invoke-virtual {v12, v3, v13}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v13, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v12
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_11

    const-wide/32 v34, 0x3a9680df

    xor-long v12, v12, v34

    :try_start_1b
    invoke-virtual {v11, v12, v13}, Ljava/util/Random;->setSeed(J)V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_10

    const/4 v3, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_19
    if-nez v3, :cond_34

    if-nez v12, :cond_21

    const/16 v32, 0x6

    move-object/from16 v32, v3

    move/from16 v34, v4

    const/4 v3, 0x6

    goto :goto_1b

    :cond_21
    if-nez v13, :cond_22

    move-object/from16 v32, v3

    move/from16 v34, v4

    const/4 v3, 0x5

    goto :goto_1b

    :cond_22
    if-nez v14, :cond_23

    move-object/from16 v32, v3

    move/from16 v34, v4

    const/4 v3, 0x0

    goto :goto_1a

    :cond_23
    move-object/from16 v32, v3

    move/from16 v34, v4

    const/4 v3, 0x1

    :goto_1a
    const/4 v4, 0x1

    if-eq v3, v4, :cond_24

    .line 40
    sget v3, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    add-int/lit8 v3, v3, 0x2b

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v4, 0x2

    rem-int/2addr v3, v4

    const/4 v3, 0x4

    goto :goto_1b

    :cond_24
    const/4 v3, 0x3

    .line 41
    :goto_1b
    :try_start_1c
    new-instance v4, Ljava/lang/StringBuilder;
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_f

    add-int/lit8 v35, v3, 0x2

    move-object/from16 v36, v5

    const/16 v31, 0x1

    add-int/lit8 v5, v35, -0x1

    :try_start_1d
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v5, 0x2e

    .line 42
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    const/4 v5, 0x0

    :goto_1c
    if-ge v5, v3, :cond_28

    .line 43
    sget v35, Lcom/appsflyer/internal/b;->onResponseNative:I

    xor-int/lit8 v37, v35, 0x63

    and-int/lit8 v35, v35, 0x63

    const/16 v31, 0x1

    shl-int/lit8 v35, v35, 0x1

    move/from16 v38, v3

    add-int v3, v37, v35

    move-object/from16 v35, v6

    rem-int/lit16 v6, v3, 0x80

    sput v6, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v6, 0x2

    rem-int/2addr v3, v6

    if-eqz v27, :cond_25

    const/4 v3, 0x1

    goto :goto_1d

    :cond_25
    const/4 v3, 0x0

    :goto_1d
    const/4 v6, 0x1

    if-eq v3, v6, :cond_26

    const/16 v3, 0xc

    .line 44
    :try_start_1e
    invoke-virtual {v11, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v3
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_6

    neg-int v3, v3

    neg-int v3, v3

    move-object/from16 v37, v8

    xor-int/lit16 v8, v3, 0x2000

    and-int/lit16 v3, v3, 0x2000

    shl-int/2addr v3, v6

    add-int/2addr v8, v3

    int-to-char v3, v8

    .line 45
    :try_start_1f
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1f

    :catchall_6
    move-exception v0

    goto/16 :goto_27

    :cond_26
    move-object/from16 v37, v8

    const/16 v3, 0x1a

    .line 46
    invoke-virtual {v11, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v3

    .line 47
    invoke-virtual {v11}, Ljava/util/Random;->nextBoolean()Z

    move-result v6

    if-eqz v6, :cond_27

    and-int/lit8 v6, v3, 0x41

    or-int/lit8 v3, v3, 0x41

    add-int/2addr v6, v3

    goto :goto_1e

    :cond_27
    neg-int v3, v3

    neg-int v3, v3

    or-int/lit8 v6, v3, 0x60

    const/4 v8, 0x1

    shl-int/2addr v6, v8

    xor-int/lit8 v3, v3, 0x60

    sub-int/2addr v6, v3

    :goto_1e
    int-to-char v3, v6

    .line 48
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :goto_1f
    add-int/lit8 v5, v5, 0x1

    move-object/from16 v6, v35

    move-object/from16 v8, v37

    move/from16 v3, v38

    goto :goto_1c

    :cond_28
    move-object/from16 v35, v6

    move-object/from16 v37, v8

    .line 49
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_13

    if-nez v12, :cond_29

    const/16 v4, 0x14

    goto :goto_20

    :cond_29
    const/16 v4, 0x56

    :goto_20
    const/16 v5, 0x56

    if-eq v4, v5, :cond_2b

    const/4 v4, 0x2

    :try_start_20
    new-array v5, v4, [Ljava/lang/Object;

    const/4 v4, 0x1

    aput-object v3, v5, v4

    const/4 v3, 0x0

    aput-object v15, v5, v3

    .line 50
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0x2c

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x22

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    invoke-static {v3, v7, v4}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x2

    new-array v6, v4, [Ljava/lang/Class;

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x2c

    aget-byte v4, v4, v8

    int-to-byte v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x22

    aget-byte v8, v8, v12

    int-to-byte v8, v8

    invoke-static {v4, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v8, 0x0

    aput-object v4, v6, v8

    const/4 v4, 0x1

    aput-object v2, v6, v4

    invoke-virtual {v3, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_7

    move-object v12, v3

    :goto_21
    move-object/from16 v38, v11

    move-object/from16 v3, v32

    goto/16 :goto_22

    :catchall_7
    move-exception v0

    move-object v3, v0

    :try_start_21
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_2a

    throw v4

    :cond_2a
    throw v3
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_13

    :cond_2b
    if-nez v13, :cond_2d

    const/4 v4, 0x2

    :try_start_22
    new-array v5, v4, [Ljava/lang/Object;

    const/4 v4, 0x1

    aput-object v3, v5, v4

    const/4 v3, 0x0

    aput-object v15, v5, v3

    .line 51
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0x2c

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x22

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    invoke-static {v3, v7, v4}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x2

    new-array v6, v4, [Ljava/lang/Class;

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x2c

    aget-byte v4, v4, v8

    int-to-byte v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v13, 0x22

    aget-byte v8, v8, v13

    int-to-byte v8, v8

    invoke-static {v4, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v8, 0x0

    aput-object v4, v6, v8

    const/4 v4, 0x1

    aput-object v2, v6, v4

    invoke-virtual {v3, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_8

    move-object v13, v3

    goto :goto_21

    :catchall_8
    move-exception v0

    move-object v3, v0

    :try_start_23
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_2c

    throw v4

    :cond_2c
    throw v3
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_13

    :cond_2d
    if-nez v14, :cond_2f

    .line 52
    sget v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    xor-int/lit8 v5, v4, 0x2d

    and-int/lit8 v4, v4, 0x2d

    const/4 v6, 0x1

    shl-int/2addr v4, v6

    add-int/2addr v5, v4

    rem-int/lit16 v4, v5, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v4, 0x2

    rem-int/2addr v5, v4

    :try_start_24
    new-array v5, v4, [Ljava/lang/Object;

    const/4 v4, 0x1

    aput-object v3, v5, v4

    const/4 v3, 0x0

    aput-object v15, v5, v3

    .line 53
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0x2c

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x22

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    invoke-static {v3, v7, v4}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x2

    new-array v6, v4, [Ljava/lang/Class;

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x2c

    aget-byte v4, v4, v8

    int-to-byte v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x22

    aget-byte v8, v8, v14

    int-to-byte v8, v8

    invoke-static {v4, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v8, 0x0

    aput-object v4, v6, v8

    const/4 v4, 0x1

    aput-object v2, v6, v4

    invoke-virtual {v3, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_9

    move-object v14, v3

    goto/16 :goto_21

    :catchall_9
    move-exception v0

    move-object v3, v0

    :try_start_25
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_2e

    throw v4

    :cond_2e
    throw v3
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_13

    :cond_2f
    const/4 v4, 0x2

    :try_start_26
    new-array v5, v4, [Ljava/lang/Object;

    const/4 v4, 0x1

    aput-object v3, v5, v4

    const/4 v3, 0x0

    aput-object v15, v5, v3

    .line 54
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0x2c

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x22

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    invoke-static {v3, v7, v4}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x2

    new-array v6, v4, [Ljava/lang/Class;

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x2c

    aget-byte v4, v4, v8

    int-to-byte v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v8, v8, v25

    int-to-byte v8, v8

    invoke-static {v4, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v8, 0x0

    aput-object v4, v6, v8

    const/4 v4, 0x1

    aput-object v2, v6, v4

    invoke-virtual {v3, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_d

    :try_start_27
    new-array v5, v4, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v3, v5, v4

    .line 55
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0xb

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    const/16 v6, 0x2f0

    int-to-short v6, v6

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v8, v8, v25

    int-to-byte v8, v8

    invoke-static {v4, v6, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    move-object/from16 v38, v11

    const/4 v8, 0x1

    new-array v11, v8, [Ljava/lang/Class;

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v22, 0x2c

    aget-byte v8, v8, v22

    int-to-byte v8, v8

    sget-object v32, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    move-object/from16 v39, v12

    const/16 v25, 0x22

    aget-byte v12, v32, v25

    int-to-byte v12, v12

    invoke-static {v8, v7, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const/4 v12, 0x0

    aput-object v8, v11, v12

    invoke-virtual {v4, v11}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_b

    :try_start_28
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0xb

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x22

    aget-byte v8, v8, v11

    int-to-byte v8, v8

    invoke-static {v5, v6, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v28

    int-to-byte v6, v6

    xor-int/lit16 v8, v6, 0x28b

    and-int/lit16 v11, v6, 0x28b

    or-int/2addr v8, v11

    int-to-short v8, v8

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x47

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    invoke-static {v6, v8, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x0

    invoke-virtual {v5, v6, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_a

    move-object/from16 v12, v39

    :goto_22
    move/from16 v4, v34

    move-object/from16 v6, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v11, v38

    goto/16 :goto_19

    :catchall_a
    move-exception v0

    move-object v4, v0

    :try_start_29
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v5

    if-eqz v5, :cond_30

    throw v5

    :cond_30
    throw v4

    :catchall_b
    move-exception v0

    move-object v4, v0

    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v5

    if-eqz v5, :cond_31

    throw v5

    :cond_31
    throw v4
    :try_end_29
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_7
    .catchall {:try_start_29 .. :try_end_29} :catchall_13

    :catch_7
    move-exception v0

    move-object v4, v0

    .line 56
    :try_start_2a
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v28

    int-to-byte v6, v6

    xor-int/lit16 v8, v6, 0x361

    and-int/lit16 v11, v6, 0x361

    or-int/2addr v8, v11

    int-to-short v8, v8

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x335

    aget-byte v11, v11, v12

    neg-int v11, v11

    int-to-byte v11, v11

    invoke-static {v6, v8, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x2e

    aget-byte v3, v3, v6

    int-to-byte v3, v3

    xor-int/lit16 v8, v3, 0xdc

    and-int/lit16 v11, v3, 0xdc

    or-int/2addr v8, v11

    int-to-short v8, v8

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v11, v6

    int-to-byte v6, v6

    invoke-static {v3, v8, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_13

    const/4 v5, 0x2

    :try_start_2b
    new-array v6, v5, [Ljava/lang/Object;

    const/4 v5, 0x1

    aput-object v4, v6, v5

    const/4 v4, 0x0

    aput-object v3, v6, v4

    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xa9

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    const/16 v4, 0x30e

    int-to-short v4, v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x22

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    invoke-static {v3, v4, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x2

    new-array v5, v4, [Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object v2, v5, v4

    const-class v4, Ljava/lang/Throwable;

    const/4 v8, 0x1

    aput-object v4, v5, v8

    invoke-virtual {v3, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Throwable;

    throw v3
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_c

    :catchall_c
    move-exception v0

    move-object v3, v0

    :try_start_2c
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_32

    throw v4

    :cond_32
    throw v3

    :catchall_d
    move-exception v0

    move-object v3, v0

    .line 57
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_33

    throw v4

    :cond_33
    throw v3

    :catchall_e
    move-exception v0

    goto :goto_26

    :catchall_f
    move-exception v0

    goto :goto_25

    :cond_34
    move-object/from16 v32, v3

    move/from16 v34, v4

    move-object/from16 v36, v5

    move-object/from16 v35, v6

    move-object/from16 v37, v8

    move-object/from16 v39, v12

    move-object/from16 v6, v39

    goto :goto_29

    :catchall_10
    move-exception v0

    goto :goto_24

    :catchall_11
    move-exception v0

    goto :goto_23

    :catchall_12
    move-exception v0

    move-object/from16 v33, v3

    :goto_23
    move/from16 v34, v4

    move-object/from16 v36, v5

    move-object/from16 v35, v6

    move-object/from16 v37, v8

    move-object v3, v0

    .line 58
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_35

    throw v4

    :cond_35
    throw v3
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_13

    :catchall_13
    move-exception v0

    goto :goto_28

    :catchall_14
    move-exception v0

    move-object/from16 v33, v3

    :goto_24
    move/from16 v34, v4

    :goto_25
    move-object/from16 v36, v5

    :goto_26
    move-object/from16 v35, v6

    :goto_27
    move-object/from16 v37, v8

    :goto_28
    move-object v3, v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    const/16 v16, 0x23a

    goto/16 :goto_58

    :cond_36
    move-object/from16 v33, v3

    move/from16 v34, v4

    move-object/from16 v36, v5

    move-object/from16 v35, v6

    move-object/from16 v37, v8

    const/4 v6, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v32, 0x0

    :goto_29
    const/16 v3, 0x1ae8

    :try_start_2d
    new-array v3, v3, [B

    .line 59
    const-class v4, Lcom/appsflyer/internal/b;

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0xee

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    const/16 v8, 0x293

    int-to-short v8, v8

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x5d

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    invoke-static {v5, v8, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    .line 60
    invoke-virtual {v4, v5}, Ljava/lang/Class;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v4
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_4a

    const/4 v5, 0x1

    :try_start_2e
    new-array v8, v5, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v4, v8, v5

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x3a

    aget-byte v4, v4, v5

    int-to-byte v4, v4

    xor-int/lit16 v5, v4, 0x1a9

    and-int/lit16 v11, v4, 0x1a9

    or-int/2addr v5, v11

    int-to-short v5, v5

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x22

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    invoke-static {v4, v5, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v5, 0x1

    new-array v11, v5, [Ljava/lang/Class;

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0xa9

    aget-byte v5, v5, v12

    int-to-byte v5, v5

    const/16 v12, 0x3c6

    int-to-short v12, v12

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v15, v15, v25

    int-to-byte v15, v15

    invoke-static {v5, v12, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const/4 v12, 0x0

    aput-object v5, v11, v12

    invoke-virtual {v4, v11}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    invoke-virtual {v4, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_49

    const/4 v5, 0x1

    :try_start_2f
    new-array v8, v5, [Ljava/lang/Object;

    aput-object v3, v8, v12

    .line 61
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x3a

    aget-byte v5, v5, v11

    int-to-byte v5, v5

    or-int/lit16 v11, v5, 0x1a9

    int-to-short v11, v11

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x22

    aget-byte v12, v12, v15

    int-to-byte v12, v12

    invoke-static {v5, v11, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x16

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    xor-int/lit16 v12, v11, 0xb1

    and-int/lit16 v15, v11, 0xb1

    or-int/2addr v12, v15

    int-to-short v12, v12

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v27, 0x132

    aget-byte v15, v15, v27

    int-to-byte v15, v15

    invoke-static {v11, v12, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x1

    new-array v15, v12, [Ljava/lang/Class;

    const/4 v12, 0x0

    aput-object v1, v15, v12

    invoke-virtual {v5, v11, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_48

    .line 62
    :try_start_30
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x3a

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    xor-int/lit16 v8, v5, 0x1a9

    and-int/lit16 v11, v5, 0x1a9

    or-int/2addr v8, v11

    int-to-short v8, v8

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x22

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    invoke-static {v5, v8, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v8, v8, v28

    int-to-byte v8, v8

    xor-int/lit16 v11, v8, 0x28b

    and-int/lit16 v12, v8, 0x28b

    or-int/2addr v11, v12

    int-to-short v11, v11

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x47

    aget-byte v12, v12, v15

    int-to-byte v12, v12

    invoke-static {v8, v11, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    const/4 v11, 0x0

    invoke-virtual {v5, v8, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_47

    const/16 v4, 0x10

    const/16 v8, 0x1ac4

    move-object/from16 v12, v33

    const/4 v8, 0x0

    const/16 v11, 0x1ac4

    :goto_2a
    add-int/lit8 v15, v4, 0xa

    or-int/lit16 v5, v4, 0x1ad7

    const/16 v31, 0x1

    shl-int/lit8 v5, v5, 0x1

    move-object/from16 v38, v6

    xor-int/lit16 v6, v4, 0x1ad7

    sub-int/2addr v5, v6

    .line 63
    :try_start_31
    aget-byte v5, v3, v5

    add-int/lit8 v5, v5, -0x7f

    add-int/lit8 v5, v5, -0x1

    int-to-byte v5, v5

    aput-byte v5, v3, v15

    .line 64
    array-length v5, v3
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_4a

    neg-int v6, v4

    xor-int v15, v5, v6

    and-int/2addr v5, v6

    shl-int/lit8 v5, v5, 0x1

    add-int/2addr v15, v5

    .line 65
    sget v5, Lcom/appsflyer/internal/b;->onResponseNative:I

    and-int/lit8 v6, v5, 0x5

    or-int/lit8 v5, v5, 0x5

    add-int/2addr v6, v5

    rem-int/lit16 v5, v6, 0x80

    sput v5, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v5, 0x2

    rem-int/2addr v6, v5

    const/4 v6, 0x3

    :try_start_32
    new-array v5, v6, [Ljava/lang/Object;

    .line 66
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v15, 0x2

    aput-object v6, v5, v15

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v15, 0x1

    aput-object v6, v5, v15

    const/4 v6, 0x0

    aput-object v3, v5, v6

    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x76

    aget-byte v3, v3, v6

    int-to-byte v3, v3

    const/16 v6, 0x62

    int-to-short v6, v6

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v15, v15, v25

    int-to-byte v15, v15

    invoke-static {v3, v6, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v6, 0x3

    new-array v15, v6, [Ljava/lang/Class;

    const/4 v6, 0x0

    aput-object v1, v15, v6

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v31, 0x1

    aput-object v6, v15, v31

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v19, 0x2

    aput-object v6, v15, v19

    invoke-virtual {v3, v15}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v40, v3

    check-cast v40, Ljava/io/InputStream;
    :try_end_32
    .catchall {:try_start_32 .. :try_end_32} :catchall_45

    .line 67
    :try_start_33
    sget-object v3, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;
    :try_end_33
    .catchall {:try_start_33 .. :try_end_33} :catchall_4a

    if-nez v3, :cond_37

    .line 68
    :try_start_34
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    move-result v3

    const/4 v5, 0x0

    cmpl-float v3, v3, v5

    or-int/lit8 v5, v3, 0x1

    const/4 v6, 0x1

    shl-int/2addr v5, v6

    xor-int/2addr v3, v6

    sub-int v45, v5, v3

    const v3, -0x53173c0b

    const/4 v5, 0x0

    invoke-static {v5}, Landroid/graphics/Color;->red(I)I

    move-result v15

    neg-int v15, v15

    neg-int v15, v15

    xor-int v29, v15, v3

    and-int/2addr v3, v15

    shl-int/2addr v3, v6

    add-int v3, v29, v3

    const/16 v15, 0x8

    new-array v6, v15, [B

    const/16 v15, 0x59

    aput-byte v15, v6, v5

    const/16 v5, 0x7a

    const/4 v15, 0x1

    aput-byte v5, v6, v15

    const/16 v5, -0x2e

    const/4 v15, 0x2

    aput-byte v5, v6, v15

    const/16 v5, -0x77

    const/4 v15, 0x3

    aput-byte v5, v6, v15

    const/16 v5, -0xb

    const/4 v15, 0x4

    aput-byte v5, v6, v15

    const/16 v5, -0x33

    aput-byte v5, v6, v21

    const/4 v5, 0x6

    const/16 v15, 0x78

    aput-byte v15, v6, v5

    const/4 v5, 0x7

    const/16 v15, 0x44

    aput-byte v15, v6, v5

    const/4 v5, 0x2

    new-array v15, v5, [I

    .line 69
    sget-wide v41, Lcom/appsflyer/internal/b;->onInstallConversionFailureNative:J

    const/16 v5, 0x20

    move-object/from16 v46, v13

    move-object/from16 v47, v14

    ushr-long v13, v41, v5

    long-to-int v5, v13

    not-int v13, v3

    and-int/2addr v13, v5

    not-int v5, v5

    and-int/2addr v5, v3

    or-int/2addr v5, v13

    const/4 v13, 0x0

    aput v5, v15, v13

    sget-wide v13, Lcom/appsflyer/internal/b;->onInstallConversionFailureNative:J

    long-to-int v5, v13

    and-int v13, v5, v3

    not-int v13, v13

    or-int/2addr v3, v5

    and-int/2addr v3, v13

    const/4 v5, 0x1

    aput v3, v15, v5

    .line 70
    new-instance v3, Lcom/appsflyer/internal/di;

    sget v43, Lcom/appsflyer/internal/b;->onInstallConversionDataLoadedNative:I

    const/16 v44, 0x0

    move-object/from16 v39, v3

    move-object/from16 v41, v15

    move-object/from16 v42, v6

    invoke-direct/range {v39 .. v45}, Lcom/appsflyer/internal/di;-><init>(Ljava/io/InputStream;[I[BIZI)V
    :try_end_34
    .catchall {:try_start_34 .. :try_end_34} :catchall_13

    move-object/from16 v39, v10

    move/from16 v41, v11

    const/16 v5, 0x10

    const/16 v16, 0x23a

    goto/16 :goto_2b

    :cond_37
    move-object/from16 v46, v13

    move-object/from16 v47, v14

    .line 71
    :try_start_35
    sget-object v3, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    const v5, 0x26adeaf5

    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollBarSize()I

    move-result v6
    :try_end_35
    .catchall {:try_start_35 .. :try_end_35} :catchall_4a

    const/16 v13, 0x8

    shr-int/2addr v6, v13

    neg-int v6, v6

    and-int v14, v6, v5

    or-int/2addr v5, v6

    add-int/2addr v14, v5

    :try_start_36
    new-array v5, v13, [B
    :try_end_36
    .catchall {:try_start_36 .. :try_end_36} :catchall_44

    const/16 v6, 0x5a

    const/4 v13, 0x0

    :try_start_37
    aput-byte v6, v5, v13

    const/16 v6, -0x76

    const/4 v13, 0x1

    aput-byte v6, v5, v13

    const/16 v6, -0x2f

    const/4 v13, 0x2

    aput-byte v6, v5, v13

    const/16 v6, -0x4e

    const/4 v13, 0x3

    aput-byte v6, v5, v13

    const/16 v6, -0x20

    const/4 v13, 0x4

    aput-byte v6, v5, v13

    const/16 v6, 0x5d

    aput-byte v6, v5, v21

    const/4 v6, 0x6

    const/16 v13, -0x3b

    aput-byte v13, v5, v6

    const/4 v6, 0x7

    const/4 v13, 0x2

    aput-byte v13, v5, v6

    const-string v6, ""
    :try_end_37
    .catchall {:try_start_37 .. :try_end_37} :catchall_4a

    const/4 v15, 0x3

    :try_start_38
    new-array v13, v15, [Ljava/lang/Object;

    const/4 v15, 0x0

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v29

    const/16 v19, 0x2

    aput-object v29, v13, v19

    const/16 v29, 0x30

    invoke-static/range {v29 .. v29}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v29

    const/16 v31, 0x1

    aput-object v29, v13, v31

    aput-object v6, v13, v15

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x2d

    aget-byte v6, v6, v15

    int-to-byte v6, v6

    const/16 v15, 0x320

    int-to-short v15, v15

    sget-object v39, Lcom/appsflyer/internal/b;->onConversionDataFail:[B
    :try_end_38
    .catchall {:try_start_38 .. :try_end_38} :catchall_43

    move/from16 v41, v11

    const/16 v16, 0x23a

    :try_start_39
    aget-byte v11, v39, v16

    int-to-byte v11, v11

    invoke-static {v6, v15, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x96

    aget-byte v11, v11, v15
    :try_end_39
    .catchall {:try_start_39 .. :try_end_39} :catchall_42

    int-to-byte v11, v11

    xor-int/lit16 v15, v11, 0x351

    move-object/from16 v39, v10

    and-int/lit16 v10, v11, 0x351

    or-int/2addr v10, v15

    int-to-short v10, v10

    :try_start_3a
    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v42, 0x42

    aget-byte v15, v15, v42

    int-to-byte v15, v15

    invoke-static {v11, v10, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x3

    new-array v15, v11, [Ljava/lang/Class;

    const-class v11, Ljava/lang/CharSequence;

    const/16 v29, 0x0

    aput-object v11, v15, v29

    sget-object v11, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    const/16 v31, 0x1

    aput-object v11, v15, v31

    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v19, 0x2

    aput-object v11, v15, v19

    invoke-virtual {v6, v10, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    const/4 v10, 0x0

    invoke-virtual {v6, v10, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6
    :try_end_3a
    .catchall {:try_start_3a .. :try_end_3a} :catchall_41

    and-int/lit8 v10, v6, 0x3

    const/4 v11, 0x3

    or-int/2addr v6, v11

    add-int/2addr v10, v6

    const/4 v6, 0x4

    :try_start_3b
    new-array v13, v6, [Ljava/lang/Object;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v13, v11

    const/4 v6, 0x2

    aput-object v5, v13, v6

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v6, 0x1

    aput-object v5, v13, v6

    const/4 v5, 0x0

    aput-object v40, v13, v5

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0xee

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    xor-int/lit16 v6, v5, 0x1c2

    and-int/lit16 v10, v5, 0x1c2

    or-int/2addr v6, v10

    int-to-short v6, v6

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x47

    aget-byte v10, v10, v11

    int-to-byte v10, v10

    invoke-static {v5, v6, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    check-cast v6, Ljava/lang/ClassLoader;

    const/4 v10, 0x1

    invoke-static {v5, v10, v6}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v21

    int-to-byte v6, v6

    const/16 v10, 0x14b

    int-to-short v10, v10

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v11, v11, v21

    int-to-byte v11, v11

    invoke-static {v6, v10, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    const/4 v10, 0x4

    new-array v11, v10, [Ljava/lang/Class;

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0xa9

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    const/16 v15, 0x3c6

    int-to-short v15, v15

    sget-object v26, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v10, v26, v25

    int-to-byte v10, v10

    invoke-static {v14, v15, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v10

    const/4 v14, 0x0

    aput-object v10, v11, v14

    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v14, 0x1

    aput-object v10, v11, v14

    const/4 v10, 0x2

    aput-object v1, v11, v10

    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v14, 0x3

    aput-object v10, v11, v14

    invoke-virtual {v5, v6, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v3, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/InputStream;
    :try_end_3b
    .catchall {:try_start_3b .. :try_end_3b} :catchall_40

    const/16 v5, 0x10

    :goto_2b
    int-to-long v10, v5

    const/4 v6, 0x1

    :try_start_3c
    new-array v13, v6, [Ljava/lang/Object;

    .line 72
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    const/4 v10, 0x0

    aput-object v6, v13, v10

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0xa9

    aget-byte v6, v6, v10

    int-to-byte v6, v6

    const/16 v10, 0x3c6

    int-to-short v10, v10

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x22

    aget-byte v11, v11, v14

    int-to-byte v11, v11

    invoke-static {v6, v10, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0xe

    aget-byte v11, v11, v14

    int-to-byte v11, v11

    const/16 v14, 0x225

    int-to-short v14, v14

    sget v15, Lcom/appsflyer/internal/b;->onDeepLinkingNative:I

    const/4 v5, 0x1

    ushr-int/2addr v15, v5

    int-to-byte v15, v15

    invoke-static {v11, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v11

    new-array v14, v5, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const/4 v15, 0x0

    aput-object v5, v14, v15

    invoke-virtual {v6, v11, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v3, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J
    :try_end_3c
    .catchall {:try_start_3c .. :try_end_3c} :catchall_3f

    if-eqz v24, :cond_4d

    .line 73
    :try_start_3d
    sget-object v5, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    if-nez v5, :cond_38

    move-object/from16 v5, v38

    goto :goto_2c

    :cond_38
    move-object/from16 v5, v46

    .line 74
    :goto_2c
    sget-object v6, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;
    :try_end_3d
    .catchall {:try_start_3d .. :try_end_3d} :catchall_27

    if-nez v6, :cond_39

    const/16 v6, 0x3a

    goto :goto_2d

    :cond_39
    const/16 v6, 0x5b

    :goto_2d
    const/16 v11, 0x5b

    if-eq v6, v11, :cond_3a

    move-object/from16 v6, v47

    goto :goto_2e

    :cond_3a
    move-object/from16 v6, v32

    :goto_2e
    const/4 v11, 0x1

    :try_start_3e
    new-array v13, v11, [Ljava/lang/Object;

    const/4 v11, 0x0

    aput-object v5, v13, v11

    .line 75
    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0xb

    aget-byte v11, v11, v14

    int-to-byte v11, v11

    const/16 v14, 0x2f0

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v15, v15, v25

    int-to-byte v15, v15

    invoke-static {v11, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v11
    :try_end_3e
    .catchall {:try_start_3e .. :try_end_3e} :catchall_20

    move/from16 v26, v9

    const/4 v15, 0x1

    :try_start_3f
    new-array v9, v15, [Ljava/lang/Class;

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v22, 0x2c

    aget-byte v15, v15, v22

    int-to-byte v15, v15

    sget-object v42, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    move-object/from16 v43, v8

    const/16 v25, 0x22

    aget-byte v8, v42, v25

    int-to-byte v8, v8

    invoke-static {v15, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const/4 v15, 0x0

    aput-object v8, v9, v15

    invoke-virtual {v11, v9}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v8

    invoke-virtual {v8, v13}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8
    :try_end_3f
    .catchall {:try_start_3f .. :try_end_3f} :catchall_1f

    const/16 v9, 0x400

    :try_start_40
    new-array v11, v9, [B

    move/from16 v13, v41

    :goto_2f
    if-lez v13, :cond_3b

    const/16 v15, 0x23

    const/16 v9, 0x9

    goto :goto_30

    :cond_3b
    const/16 v9, 0x9

    const/16 v15, 0x9

    :goto_30
    if-eq v15, v9, :cond_3e

    const/16 v9, 0x400

    .line 76
    invoke-static {v9, v13}, Ljava/lang/Math;->min(II)I

    move-result v15
    :try_end_40
    .catchall {:try_start_40 .. :try_end_40} :catchall_21

    move/from16 v42, v4

    const/4 v9, 0x3

    :try_start_41
    new-array v4, v9, [Ljava/lang/Object;

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v15, 0x2

    aput-object v9, v4, v15

    const/4 v9, 0x0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v29, 0x1

    aput-object v15, v4, v29

    aput-object v11, v4, v9

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0xa9

    aget-byte v9, v9, v15

    int-to-byte v9, v9

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v25, 0x22

    aget-byte v15, v15, v25

    int-to-byte v15, v15

    invoke-static {v9, v10, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v44, 0xe

    aget-byte v15, v15, v44

    int-to-byte v15, v15

    move-object/from16 v44, v12

    const/16 v12, 0xd9

    int-to-short v12, v12

    sget-object v45, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v48, 0x132

    move/from16 v49, v10

    aget-byte v10, v45, v48

    int-to-byte v10, v10

    invoke-static {v15, v12, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v10

    const/4 v12, 0x3

    new-array v15, v12, [Ljava/lang/Class;

    const/4 v12, 0x0

    aput-object v1, v15, v12

    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v31, 0x1

    aput-object v12, v15, v31

    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v19, 0x2

    aput-object v12, v15, v19

    invoke-virtual {v9, v10, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    invoke-virtual {v9, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4
    :try_end_41
    .catchall {:try_start_41 .. :try_end_41} :catchall_16

    const/4 v9, -0x1

    if-eq v4, v9, :cond_3f

    .line 77
    sget v9, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    add-int/lit8 v9, v9, 0x50

    const/4 v10, 0x1

    sub-int/2addr v9, v10

    rem-int/lit16 v10, v9, 0x80

    sput v10, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v10, 0x2

    rem-int/2addr v9, v10

    .line 78
    sget v9, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    or-int/lit8 v10, v9, 0x13

    const/4 v12, 0x1

    shl-int/2addr v10, v12

    xor-int/lit8 v9, v9, 0x13

    sub-int/2addr v10, v9

    rem-int/lit16 v9, v10, 0x80

    sput v9, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v9, 0x2

    rem-int/2addr v10, v9

    const/4 v10, 0x3

    :try_start_42
    new-array v12, v10, [Ljava/lang/Object;

    .line 79
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    aput-object v10, v12, v9

    const/4 v9, 0x0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const/4 v15, 0x1

    aput-object v10, v12, v15

    aput-object v11, v12, v9

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0xb

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x22

    aget-byte v10, v10, v15

    int-to-byte v10, v10

    invoke-static {v9, v14, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v10, v10, v28

    int-to-byte v10, v10

    const/16 v15, 0xcb

    int-to-short v15, v15

    sget-object v45, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v48, 0x13f

    aget-byte v45, v45, v48

    or-int/lit8 v48, v45, -0x1

    const/16 v31, 0x1

    shl-int/lit8 v48, v48, 0x1

    xor-int/lit8 v45, v45, -0x1

    move-object/from16 v50, v11

    sub-int v11, v48, v45

    int-to-byte v11, v11

    invoke-static {v10, v15, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x3

    new-array v15, v11, [Ljava/lang/Class;

    const/4 v11, 0x0

    aput-object v1, v15, v11

    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v31, 0x1

    aput-object v11, v15, v31

    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v19, 0x2

    aput-object v11, v15, v19

    invoke-virtual {v9, v10, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    invoke-virtual {v9, v8, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_42
    .catchall {:try_start_42 .. :try_end_42} :catchall_15

    neg-int v4, v4

    or-int v9, v13, v4

    const/4 v10, 0x1

    shl-int/2addr v9, v10

    xor-int/2addr v4, v13

    sub-int v13, v9, v4

    move/from16 v4, v42

    move-object/from16 v12, v44

    move/from16 v10, v49

    move-object/from16 v11, v50

    const/16 v9, 0x400

    goto/16 :goto_2f

    :catchall_15
    move-exception v0

    move-object v3, v0

    :try_start_43
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_3c

    throw v4

    :cond_3c
    throw v3

    :catchall_16
    move-exception v0

    move-object v3, v0

    .line 80
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_3d

    throw v4

    :cond_3d
    throw v3
    :try_end_43
    .catchall {:try_start_43 .. :try_end_43} :catchall_21

    :cond_3e
    move/from16 v42, v4

    move/from16 v49, v10

    move-object/from16 v44, v12

    .line 81
    :cond_3f
    :try_start_44
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xb

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x22

    aget-byte v4, v4, v9

    int-to-byte v4, v4

    invoke-static {v3, v14, v4}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v4, v4, v28

    int-to-byte v4, v4

    xor-int/lit16 v9, v4, 0x240

    and-int/lit16 v10, v4, 0x240

    or-int/2addr v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x8

    aget-byte v10, v10, v11

    int-to-byte v10, v10

    invoke-static {v4, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    const/4 v9, 0x0

    invoke-virtual {v3, v4, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v8, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_44
    .catchall {:try_start_44 .. :try_end_44} :catchall_1e

    :try_start_45
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x2d

    aget-byte v4, v4, v9

    int-to-byte v4, v4

    const/16 v9, 0x379

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x22

    aget-byte v10, v10, v11

    int-to-byte v10, v10

    invoke-static {v4, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0xe

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    const/16 v10, 0x126

    int-to-short v10, v10

    sget v11, Lcom/appsflyer/internal/b;->onDeepLinkingNative:I

    const/4 v12, 0x1

    ushr-int/2addr v11, v12

    int-to-byte v11, v11

    invoke-static {v9, v10, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    invoke-virtual {v4, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v3, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_45
    .catchall {:try_start_45 .. :try_end_45} :catchall_1d

    .line 82
    :try_start_46
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xb

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x22

    aget-byte v4, v4, v9

    int-to-byte v4, v4

    invoke-static {v3, v14, v4}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v4, v4, v28

    int-to-byte v4, v4

    xor-int/lit16 v9, v4, 0x28b

    and-int/lit16 v10, v4, 0x28b

    or-int/2addr v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x47

    aget-byte v10, v10, v11

    int-to-byte v10, v10

    invoke-static {v4, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    const/4 v9, 0x0

    invoke-virtual {v3, v4, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v8, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_46
    .catchall {:try_start_46 .. :try_end_46} :catchall_1c

    .line 83
    :try_start_47
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0x15c

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    xor-int/lit16 v4, v3, 0xc8

    and-int/lit16 v8, v3, 0xc8

    or-int/2addr v4, v8

    int-to-short v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0xa7

    aget-byte v8, v8, v9

    neg-int v8, v8

    int-to-byte v8, v8

    invoke-static {v3, v4, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    .line 84
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x5d

    aget-byte v4, v4, v8

    int-to-byte v4, v4

    sget v8, Lcom/appsflyer/internal/b;->onDeepLinkingNative:I

    xor-int/lit16 v9, v8, 0x140

    and-int/lit16 v8, v8, 0x140

    or-int/2addr v8, v9

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x42

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v4, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x3

    new-array v9, v8, [Ljava/lang/Class;

    const/4 v8, 0x0

    aput-object v2, v9, v8

    const/4 v8, 0x1

    aput-object v2, v9, v8

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v10, 0x2

    aput-object v8, v9, v10

    invoke-virtual {v3, v4, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    const/4 v4, 0x3

    new-array v8, v4, [Ljava/lang/Object;
    :try_end_47
    .catchall {:try_start_47 .. :try_end_47} :catchall_21

    .line 85
    :try_start_48
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x2c

    aget-byte v4, v4, v9

    int-to-byte v4, v4

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x22

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v4, v7, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x83

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    const/16 v10, 0x2c3

    int-to-short v10, v10

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x8

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    invoke-static {v9, v10, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    const/4 v11, 0x0

    invoke-virtual {v4, v9, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v5, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_48
    .catchall {:try_start_48 .. :try_end_48} :catchall_1b

    const/4 v9, 0x0

    :try_start_49
    aput-object v4, v8, v9
    :try_end_49
    .catchall {:try_start_49 .. :try_end_49} :catchall_21

    .line 86
    sget v4, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    or-int/lit8 v9, v4, 0x3

    const/4 v11, 0x1

    shl-int/2addr v9, v11

    const/4 v11, 0x3

    xor-int/2addr v4, v11

    sub-int/2addr v9, v4

    rem-int/lit16 v4, v9, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v4, 0x2

    rem-int/2addr v9, v4

    .line 87
    :try_start_4a
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x2c

    aget-byte v4, v4, v9

    int-to-byte v4, v4

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x22

    aget-byte v9, v9, v11

    int-to-byte v9, v9

    invoke-static {v4, v7, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x83

    aget-byte v9, v9, v11

    int-to-byte v9, v9

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x8

    aget-byte v11, v11, v12

    int-to-byte v11, v11

    invoke-static {v9, v10, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    invoke-virtual {v4, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v6, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_4a
    .catchall {:try_start_4a .. :try_end_4a} :catchall_1a

    const/4 v9, 0x1

    :try_start_4b
    aput-object v4, v8, v9

    const/4 v4, 0x0

    .line 88
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v4, 0x2

    aput-object v9, v8, v4

    .line 89
    invoke-virtual {v3, v10, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_4b
    .catchall {:try_start_4b .. :try_end_4b} :catchall_21

    .line 90
    :try_start_4c
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x2c

    aget-byte v4, v4, v8

    int-to-byte v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x22

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    invoke-static {v4, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x15

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    xor-int/lit16 v9, v8, 0x23a

    and-int/lit16 v10, v8, 0x23a

    or-int/2addr v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0xa7

    aget-byte v10, v10, v11

    neg-int v10, v10

    int-to-byte v10, v10

    invoke-static {v8, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    invoke-virtual {v4, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v5, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_4c
    .catchall {:try_start_4c .. :try_end_4c} :catchall_19

    .line 91
    :try_start_4d
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x2c

    aget-byte v4, v4, v5

    int-to-byte v4, v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x22

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    invoke-static {v4, v7, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x15

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    xor-int/lit16 v8, v5, 0x23a

    and-int/lit16 v9, v5, 0x23a

    or-int/2addr v8, v9

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0xa7

    aget-byte v9, v9, v10

    neg-int v9, v9

    int-to-byte v9, v9

    invoke-static {v5, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    invoke-virtual {v4, v5, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v6, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_4d
    .catchall {:try_start_4d .. :try_end_4d} :catchall_18

    .line 92
    sget v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    xor-int/lit8 v5, v4, 0x15

    const/16 v6, 0x15

    and-int/2addr v4, v6

    const/4 v6, 0x1

    shl-int/2addr v4, v6

    add-int/2addr v5, v4

    rem-int/lit16 v4, v5, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v4, 0x2

    rem-int/2addr v5, v4

    .line 93
    :try_start_4e
    sget-object v4, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    if-nez v4, :cond_41

    .line 94
    const-class v4, Lcom/appsflyer/internal/b;
    :try_end_4e
    .catchall {:try_start_4e .. :try_end_4e} :catchall_26

    :try_start_4f
    const-class v5, Ljava/lang/Class;

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/4 v8, 0x0

    aget-byte v6, v6, v8

    int-to-byte v6, v6

    const/16 v8, 0x228

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x8

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v6, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x0

    invoke-virtual {v5, v6, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_4f
    .catchall {:try_start_4f .. :try_end_4f} :catchall_17

    :try_start_50
    sput-object v4, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;
    :try_end_50
    .catchall {:try_start_50 .. :try_end_50} :catchall_26

    .line 95
    sget v4, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    xor-int/lit8 v5, v4, 0x59

    and-int/lit8 v4, v4, 0x59

    const/4 v6, 0x1

    shl-int/2addr v4, v6

    add-int/2addr v5, v4

    rem-int/lit16 v4, v5, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v4, 0x2

    rem-int/2addr v5, v4

    goto :goto_31

    :catchall_17
    move-exception v0

    move-object v3, v0

    .line 96
    :try_start_51
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_40

    throw v4

    :cond_40
    throw v3

    :cond_41
    :goto_31
    move/from16 v22, v7

    move/from16 v11, v49

    goto/16 :goto_44

    :catchall_18
    move-exception v0

    move-object v3, v0

    .line 97
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_42

    throw v4

    :cond_42
    throw v3

    :catchall_19
    move-exception v0

    move-object v3, v0

    .line 98
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_43

    throw v4

    :cond_43
    throw v3
    :try_end_51
    .catchall {:try_start_51 .. :try_end_51} :catchall_26

    :catchall_1a
    move-exception v0

    move-object v3, v0

    .line 99
    :try_start_52
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_44

    throw v4

    :cond_44
    throw v3

    :catchall_1b
    move-exception v0

    move-object v3, v0

    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_45

    throw v4

    :cond_45
    throw v3

    :catchall_1c
    move-exception v0

    move-object v3, v0

    .line 100
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_46

    throw v4

    :cond_46
    throw v3

    :catchall_1d
    move-exception v0

    move-object v3, v0

    .line 101
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_47

    throw v4

    :cond_47
    throw v3

    :catchall_1e
    move-exception v0

    move-object v3, v0

    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_48

    throw v4

    :cond_48
    throw v3
    :try_end_52
    .catchall {:try_start_52 .. :try_end_52} :catchall_21

    :catchall_1f
    move-exception v0

    goto :goto_32

    :catchall_20
    move-exception v0

    move/from16 v26, v9

    :goto_32
    move-object v3, v0

    .line 102
    :try_start_53
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_49

    throw v4

    :cond_49
    throw v3
    :try_end_53
    .catch Ljava/lang/Exception; {:try_start_53 .. :try_end_53} :catch_8
    .catchall {:try_start_53 .. :try_end_53} :catchall_21

    :catchall_21
    move-exception v0

    move-object v3, v0

    goto/16 :goto_33

    :catch_8
    move-exception v0

    move-object v3, v0

    .line 103
    :try_start_54
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v8, v8, v28

    int-to-byte v8, v8

    const/16 v9, 0x143

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x335

    aget-byte v10, v10, v11

    neg-int v10, v10

    int-to-byte v10, v10

    invoke-static {v8, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x2e

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    xor-int/lit16 v10, v8, 0xdc

    and-int/lit16 v11, v8, 0xdc

    or-int/2addr v10, v11

    int-to-short v10, v10

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v9, v11, v9

    int-to-byte v9, v9

    invoke-static {v8, v10, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4
    :try_end_54
    .catchall {:try_start_54 .. :try_end_54} :catchall_21

    const/4 v8, 0x2

    :try_start_55
    new-array v9, v8, [Ljava/lang/Object;

    const/4 v8, 0x1

    aput-object v3, v9, v8

    const/4 v3, 0x0

    aput-object v4, v9, v3

    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xa9

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    const/16 v4, 0x30e

    int-to-short v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x22

    aget-byte v8, v8, v10

    int-to-byte v8, v8

    invoke-static {v3, v4, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x2

    new-array v8, v4, [Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object v2, v8, v4

    const-class v4, Ljava/lang/Throwable;

    const/4 v10, 0x1

    aput-object v4, v8, v10

    invoke-virtual {v3, v8}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v9}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Throwable;

    throw v3
    :try_end_55
    .catchall {:try_start_55 .. :try_end_55} :catchall_22

    :catchall_22
    move-exception v0

    move-object v3, v0

    :try_start_56
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_4a

    throw v4

    :cond_4a
    throw v3
    :try_end_56
    .catchall {:try_start_56 .. :try_end_56} :catchall_21

    .line 104
    :goto_33
    :try_start_57
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x2c

    aget-byte v4, v4, v8

    int-to-byte v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x22

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    invoke-static {v4, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x15

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    xor-int/lit16 v9, v8, 0x23a

    and-int/lit16 v10, v8, 0x23a

    or-int/2addr v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0xa7

    aget-byte v10, v10, v11

    neg-int v10, v10

    int-to-byte v10, v10

    invoke-static {v8, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    invoke-virtual {v4, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v5, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_57
    .catchall {:try_start_57 .. :try_end_57} :catchall_25

    .line 105
    :try_start_58
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B
    :try_end_58
    .catchall {:try_start_58 .. :try_end_58} :catchall_24

    const/16 v5, 0x2c

    :try_start_59
    aget-byte v4, v4, v5

    int-to-byte v4, v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x22

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    invoke-static {v4, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x15

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    xor-int/lit16 v9, v8, 0x23a

    and-int/lit16 v10, v8, 0x23a

    or-int/2addr v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0xa7

    aget-byte v10, v10, v11

    neg-int v10, v10

    int-to-byte v10, v10

    invoke-static {v8, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    invoke-virtual {v4, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v6, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_59
    .catchall {:try_start_59 .. :try_end_59} :catchall_23

    .line 106
    :try_start_5a
    throw v3

    :catchall_23
    move-exception v0

    goto :goto_34

    :catchall_24
    move-exception v0

    const/16 v5, 0x2c

    :goto_34
    move-object v3, v0

    .line 107
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_4b

    throw v4

    :cond_4b
    throw v3

    :catchall_25
    move-exception v0

    const/16 v5, 0x2c

    move-object v3, v0

    .line 108
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_4c

    throw v4

    :cond_4c
    throw v3
    :try_end_5a
    .catchall {:try_start_5a .. :try_end_5a} :catchall_26

    :catchall_26
    move-exception v0

    goto :goto_35

    :catchall_27
    move-exception v0

    move/from16 v26, v9

    :goto_35
    move-object v3, v0

    move/from16 v22, v7

    :goto_36
    const/16 v7, 0xee

    const/16 v13, 0x8

    :goto_37
    const/16 v14, 0x47

    goto/16 :goto_58

    :cond_4d
    move/from16 v42, v4

    move-object/from16 v43, v8

    move/from16 v26, v9

    move/from16 v49, v10

    move-object/from16 v44, v12

    const/16 v5, 0x2c

    .line 109
    :try_start_5b
    new-instance v4, Ljava/util/zip/ZipInputStream;

    invoke-direct {v4, v3}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    .line 110
    invoke-virtual {v4}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v3
    :try_end_5b
    .catchall {:try_start_5b .. :try_end_5b} :catchall_3e

    const/4 v6, 0x1

    :try_start_5c
    new-array v8, v6, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v4, v8, v6

    .line 111
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x21f

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x1c

    aget-byte v6, v6, v9

    int-to-short v6, v6

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x22

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v4, v6, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const/4 v6, 0x1

    new-array v9, v6, [Ljava/lang/Class;

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0xa9

    aget-byte v6, v6, v10

    int-to-byte v6, v6

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x22

    aget-byte v10, v10, v11

    int-to-byte v10, v10

    move/from16 v11, v49

    invoke-static {v6, v11, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v10, 0x0

    aput-object v6, v9, v10

    invoke-virtual {v4, v9}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    invoke-virtual {v4, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_5c
    .catchall {:try_start_5c .. :try_end_5c} :catchall_3d

    .line 112
    sget v6, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    add-int/lit8 v6, v6, 0x54

    const/4 v8, 0x1

    sub-int/2addr v6, v8

    rem-int/lit16 v8, v6, 0x80

    sput v8, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v8, 0x2

    rem-int/2addr v6, v8

    .line 113
    :try_start_5d
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x335

    aget-byte v6, v6, v8

    neg-int v6, v6

    int-to-byte v6, v6

    const/16 v8, 0x1f4

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x22

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v6, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v9, 0x0

    invoke-virtual {v6, v9}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v6

    invoke-virtual {v6, v9}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6
    :try_end_5d
    .catchall {:try_start_5d .. :try_end_5d} :catchall_3c

    const/16 v9, 0x400

    :try_start_5e
    new-array v9, v9, [B
    :try_end_5e
    .catchall {:try_start_5e .. :try_end_5e} :catchall_3e

    const/4 v10, 0x0

    :goto_38
    const/4 v12, 0x1

    :try_start_5f
    new-array v13, v12, [Ljava/lang/Object;

    const/4 v12, 0x0

    aput-object v9, v13, v12

    .line 114
    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x21f

    aget-byte v12, v12, v14

    int-to-byte v12, v12

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x1c

    aget-byte v14, v14, v15

    int-to-short v14, v14

    sget-object v15, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v22, 0x22

    aget-byte v15, v15, v22

    int-to-byte v15, v15

    invoke-static {v12, v14, v15}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0xe

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    const/16 v15, 0xd9

    int-to-short v15, v15

    sget-object v22, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v41, 0x132

    aget-byte v5, v22, v41

    int-to-byte v5, v5

    invoke-static {v14, v15, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    const/4 v14, 0x1

    new-array v15, v14, [Ljava/lang/Class;

    const/4 v14, 0x0

    aput-object v1, v15, v14

    invoke-virtual {v12, v5, v15}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5
    :try_end_5f
    .catchall {:try_start_5f .. :try_end_5f} :catchall_3b

    if-lez v5, :cond_53

    .line 115
    sget v12, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    and-int/lit8 v13, v12, 0x1f

    or-int/lit8 v12, v12, 0x1f

    add-int/2addr v13, v12

    rem-int/lit16 v12, v13, 0x80

    sput v12, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v12, 0x2

    rem-int/2addr v13, v12

    if-nez v13, :cond_4e

    const/16 v12, 0x1d

    goto :goto_39

    :cond_4e
    const/16 v12, 0x15

    :goto_39
    const/16 v13, 0x15

    if-eq v12, v13, :cond_4f

    int-to-long v14, v10

    .line 116
    :try_start_60
    invoke-virtual {v3}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v48

    cmp-long v12, v14, v48

    const/4 v14, 0x0

    invoke-super {v14}, Ljava/lang/Object;->hashCode()I

    if-gez v12, :cond_53

    goto :goto_3b

    :cond_4f
    int-to-long v14, v10

    invoke-virtual {v3}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v48
    :try_end_60
    .catchall {:try_start_60 .. :try_end_60} :catchall_26

    cmp-long v12, v14, v48

    if-gez v12, :cond_50

    const/4 v12, 0x0

    goto :goto_3a

    :cond_50
    const/4 v12, 0x1

    :goto_3a
    if-eqz v12, :cond_51

    goto/16 :goto_3d

    .line 117
    :cond_51
    :goto_3b
    sget v12, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    and-int/lit8 v14, v12, 0x1f

    or-int/lit8 v12, v12, 0x1f

    add-int/2addr v14, v12

    rem-int/lit16 v12, v14, 0x80

    sput v12, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v12, 0x2

    rem-int/2addr v14, v12

    const/4 v14, 0x3

    :try_start_61
    new-array v15, v14, [Ljava/lang/Object;

    .line 118
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    aput-object v14, v15, v12

    const/4 v12, 0x0

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    const/16 v17, 0x1

    aput-object v14, v15, v17

    aput-object v9, v15, v12

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x335

    aget-byte v12, v12, v14

    neg-int v12, v12

    int-to-byte v12, v12

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v17, 0x22

    aget-byte v14, v14, v17

    int-to-byte v14, v14

    invoke-static {v12, v8, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v12

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v14, v14, v28

    int-to-byte v14, v14

    const/16 v13, 0xcb

    int-to-short v13, v13

    sget-object v22, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v41, 0x13f

    aget-byte v22, v22, v41

    xor-int/lit8 v41, v22, -0x1

    and-int/lit8 v22, v22, -0x1

    const/16 v31, 0x1

    shl-int/lit8 v22, v22, 0x1

    move-object/from16 v48, v3

    add-int v3, v41, v22

    int-to-byte v3, v3

    invoke-static {v14, v13, v3}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3
    :try_end_61
    .catchall {:try_start_61 .. :try_end_61} :catchall_29

    const/4 v13, 0x3

    :try_start_62
    new-array v14, v13, [Ljava/lang/Class;

    const/16 v22, 0x0

    aput-object v1, v14, v22

    sget-object v22, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v23, 0x1

    aput-object v22, v14, v23

    sget-object v22, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/16 v19, 0x2

    aput-object v22, v14, v19

    invoke-virtual {v12, v3, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v6, v15}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_62
    .catchall {:try_start_62 .. :try_end_62} :catchall_28

    xor-int v3, v10, v5

    and-int/2addr v5, v10

    const/4 v10, 0x1

    shl-int/2addr v5, v10

    add-int v10, v3, v5

    move-object/from16 v3, v48

    const/16 v5, 0x2c

    goto/16 :goto_38

    :catchall_28
    move-exception v0

    goto :goto_3c

    :catchall_29
    move-exception v0

    const/4 v13, 0x3

    :goto_3c
    move-object v3, v0

    :try_start_63
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_52

    throw v4

    :cond_52
    throw v3
    :try_end_63
    .catchall {:try_start_63 .. :try_end_63} :catchall_26

    :cond_53
    :goto_3d
    const/4 v13, 0x3

    .line 119
    sget v3, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    and-int/lit8 v5, v3, 0x6b

    or-int/lit8 v3, v3, 0x6b

    add-int/2addr v5, v3

    rem-int/lit16 v3, v5, 0x80

    sput v3, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v3, 0x2

    rem-int/2addr v5, v3

    .line 120
    :try_start_64
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x335

    aget-byte v3, v3, v5

    neg-int v3, v3

    int-to-byte v3, v3

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x22

    aget-byte v5, v5, v9

    int-to-byte v5, v5

    invoke-static {v3, v8, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x96

    aget-byte v5, v5, v9

    int-to-byte v5, v5

    xor-int/lit16 v9, v5, 0x384

    and-int/lit16 v10, v5, 0x384

    or-int/2addr v9, v10

    int-to-short v9, v9

    const/16 v10, 0x4b

    int-to-byte v10, v10

    invoke-static {v5, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    const/4 v9, 0x0

    invoke-virtual {v3, v5, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, v6, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_64
    .catchall {:try_start_64 .. :try_end_64} :catchall_3a

    .line 121
    :try_start_65
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x21f

    aget-byte v5, v5, v9

    int-to-byte v5, v5

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x1c

    aget-byte v9, v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x22

    aget-byte v10, v10, v12

    int-to-byte v10, v10

    invoke-static {v5, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v9, v9, v28

    int-to-byte v9, v9

    xor-int/lit16 v10, v9, 0x28b

    and-int/lit16 v12, v9, 0x28b

    or-int/2addr v10, v12

    int-to-short v10, v10

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x47

    aget-byte v12, v12, v14

    int-to-byte v12, v12

    invoke-static {v9, v10, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    invoke-virtual {v5, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_65
    .catchall {:try_start_65 .. :try_end_65} :catchall_2a

    goto :goto_3e

    :catchall_2a
    move-exception v0

    move-object v4, v0

    :try_start_66
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v5

    if-eqz v5, :cond_54

    throw v5

    :cond_54
    throw v4
    :try_end_66
    .catch Ljava/io/IOException; {:try_start_66 .. :try_end_66} :catch_9
    .catchall {:try_start_66 .. :try_end_66} :catchall_26

    .line 122
    :catch_9
    :goto_3e
    :try_start_67
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x335

    aget-byte v4, v4, v5

    neg-int v4, v4

    int-to-byte v4, v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x22

    aget-byte v5, v5, v9

    int-to-byte v5, v5

    invoke-static {v4, v8, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v5, v5, v28

    int-to-byte v5, v5

    xor-int/lit16 v8, v5, 0x28b

    and-int/lit16 v9, v5, 0x28b

    or-int/2addr v8, v9

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x47

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v5, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    invoke-virtual {v4, v5, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    invoke-virtual {v4, v6, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_67
    .catchall {:try_start_67 .. :try_end_67} :catchall_2b

    goto :goto_3f

    :catchall_2b
    move-exception v0

    move-object v4, v0

    :try_start_68
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v5

    if-eqz v5, :cond_55

    throw v5

    :cond_55
    throw v4
    :try_end_68
    .catch Ljava/io/IOException; {:try_start_68 .. :try_end_68} :catch_a
    .catchall {:try_start_68 .. :try_end_68} :catchall_26

    .line 123
    :catch_a
    :goto_3f
    :try_start_69
    const-class v4, Lcom/appsflyer/internal/b;
    :try_end_69
    .catchall {:try_start_69 .. :try_end_69} :catchall_3e

    :try_start_6a
    const-class v5, Ljava/lang/Class;

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/4 v8, 0x0

    aget-byte v6, v6, v8

    int-to-byte v6, v6

    const/16 v8, 0x228

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x8

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v6, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x0

    invoke-virtual {v5, v6, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_6a
    .catchall {:try_start_6a .. :try_end_6a} :catchall_39

    .line 124
    :try_start_6b
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/4 v6, 0x1

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    const/16 v6, 0x7d

    int-to-short v6, v6

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0xa7

    aget-byte v8, v8, v9

    neg-int v8, v8

    int-to-byte v8, v8

    invoke-static {v5, v6, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const/4 v6, 0x2

    new-array v8, v6, [Ljava/lang/Class;

    .line 125
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0xa9

    aget-byte v6, v6, v9

    int-to-byte v6, v6

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x1f6

    aget-byte v9, v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x22

    aget-byte v10, v10, v12

    int-to-byte v10, v10

    invoke-static {v6, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v9, 0x0

    aput-object v6, v8, v9

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x15c

    aget-byte v6, v6, v9

    int-to-byte v6, v6

    const/16 v9, 0x163

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x22

    aget-byte v10, v10, v12

    int-to-byte v10, v10

    invoke-static {v6, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v9, 0x1

    aput-object v6, v8, v9

    invoke-virtual {v5, v8}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v5

    const/4 v6, 0x2

    new-array v8, v6, [Ljava/lang/Object;
    :try_end_6b
    .catchall {:try_start_6b .. :try_end_6b} :catchall_3e

    :try_start_6c
    new-array v6, v9, [Ljava/lang/Object;

    const/4 v9, 0x0

    aput-object v3, v6, v9

    .line 126
    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0xa9

    aget-byte v3, v3, v9

    int-to-byte v3, v3

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x1f6

    aget-byte v9, v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v12, 0x22

    aget-byte v10, v10, v12

    int-to-byte v10, v10

    invoke-static {v3, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0xe

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    const/16 v10, 0x3ac

    int-to-short v10, v10

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x13f

    aget-byte v12, v12, v14

    xor-int/lit8 v14, v12, -0x1

    and-int/lit8 v12, v12, -0x1

    const/4 v15, 0x1

    shl-int/2addr v12, v15

    add-int/2addr v14, v12

    int-to-byte v12, v14

    invoke-static {v9, v10, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    new-array v10, v15, [Ljava/lang/Class;

    const/4 v12, 0x0

    aput-object v1, v10, v12

    invoke-virtual {v3, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    const/4 v9, 0x0

    invoke-virtual {v3, v9, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_6c
    .catchall {:try_start_6c .. :try_end_6c} :catchall_38

    :try_start_6d
    aput-object v3, v8, v12

    aput-object v4, v8, v15

    invoke-virtual {v5, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_6d
    .catchall {:try_start_6d .. :try_end_6d} :catchall_3e

    .line 127
    :try_start_6e
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x379

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    const/16 v6, 0xf9

    int-to-short v6, v6

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0xa7

    aget-byte v8, v8, v9

    neg-int v8, v8

    int-to-byte v8, v8

    invoke-static {v5, v6, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    .line 128
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x58

    aget-byte v6, v6, v8

    int-to-byte v6, v6

    const/16 v8, 0x335

    int-to-short v9, v8

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x88

    aget-byte v8, v8, v10

    or-int/lit8 v10, v8, -0x1

    const/4 v12, 0x1

    shl-int/2addr v10, v12

    xor-int/lit8 v8, v8, -0x1

    sub-int/2addr v10, v8

    int-to-byte v8, v10

    invoke-static {v6, v9, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    .line 129
    invoke-virtual {v5, v12}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 130
    invoke-virtual {v5, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 131
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    .line 132
    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0xb

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    const/16 v10, 0x3af

    int-to-short v10, v10

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x57

    aget-byte v12, v12, v14

    xor-int/lit8 v14, v12, 0x1

    const/4 v15, 0x1

    and-int/2addr v12, v15

    shl-int/2addr v12, v15

    add-int/2addr v14, v12

    int-to-byte v12, v14

    invoke-static {v9, v10, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    .line 133
    invoke-virtual {v9, v15}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 134
    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v10, v10, v21

    int-to-byte v10, v10

    const/16 v12, 0x277

    int-to-short v12, v12

    and-int/lit16 v14, v12, 0x1cd

    int-to-byte v14, v14

    invoke-static {v10, v12, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    const/4 v10, 0x1

    .line 135
    invoke-virtual {v8, v10}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 136
    invoke-virtual {v9, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    .line 137
    invoke-virtual {v8, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 138
    invoke-virtual {v5, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 139
    new-instance v12, Ljava/util/ArrayList;

    check-cast v10, Ljava/util/List;

    invoke-direct {v12, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 140
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v10

    .line 141
    invoke-virtual {v10}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object v10

    .line 142
    invoke-static {v6}, Ljava/lang/reflect/Array;->getLength(Ljava/lang/Object;)I

    move-result v14

    .line 143
    invoke-static {v10, v14}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object v10
    :try_end_6e
    .catch Ljava/lang/Exception; {:try_start_6e .. :try_end_6e} :catch_f
    .catchall {:try_start_6e .. :try_end_6e} :catchall_3e

    const/4 v15, 0x0

    :goto_40
    if-ge v15, v14, :cond_56

    const/16 v22, 0x61

    move/from16 v22, v7

    const/16 v13, 0x61

    goto :goto_41

    :cond_56
    const/16 v22, 0x4e

    move/from16 v22, v7

    const/16 v13, 0x4e

    :goto_41
    const/16 v7, 0x4e

    if-eq v13, v7, :cond_57

    .line 144
    :try_start_6f
    invoke-static {v6, v15}, Ljava/lang/reflect/Array;->get(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v10, v15, v7}, Ljava/lang/reflect/Array;->set(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_6f
    .catch Ljava/lang/Exception; {:try_start_6f .. :try_end_6f} :catch_b
    .catchall {:try_start_6f .. :try_end_6f} :catchall_2c

    add-int/lit8 v15, v15, 0x1

    move/from16 v7, v22

    const/4 v13, 0x3

    goto :goto_40

    :catch_b
    move-exception v0

    move-object v3, v0

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    goto/16 :goto_50

    .line 145
    :cond_57
    :try_start_70
    invoke-virtual {v9, v5, v12}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 146
    invoke-virtual {v8, v5, v10}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_70
    .catch Ljava/lang/Exception; {:try_start_70 .. :try_end_70} :catch_e
    .catchall {:try_start_70 .. :try_end_70} :catchall_36

    .line 147
    sget v4, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    xor-int/lit8 v5, v4, 0x6f

    and-int/lit8 v4, v4, 0x6f

    const/4 v6, 0x1

    shl-int/2addr v4, v6

    add-int/2addr v5, v4

    rem-int/lit16 v4, v5, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v4, 0x2

    rem-int/2addr v5, v4

    if-nez v5, :cond_58

    const/4 v4, 0x1

    goto :goto_42

    :cond_58
    const/4 v4, 0x0

    :goto_42
    if-eqz v4, :cond_59

    .line 148
    :try_start_71
    sget-object v4, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    const/4 v5, 0x0

    array-length v6, v5
    :try_end_71
    .catchall {:try_start_71 .. :try_end_71} :catchall_2c

    if-nez v4, :cond_5a

    goto :goto_43

    :cond_59
    :try_start_72
    sget-object v4, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;
    :try_end_72
    .catchall {:try_start_72 .. :try_end_72} :catchall_36

    if-nez v4, :cond_5a

    .line 149
    :goto_43
    :try_start_73
    sput-object v3, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    :cond_5a
    :goto_44
    if-eqz v24, :cond_5b

    const/16 v4, 0x21

    goto :goto_45

    :cond_5b
    const/16 v4, 0x45

    :goto_45
    const/16 v5, 0x21

    if-eq v4, v5, :cond_5c

    .line 150
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x15c

    aget-byte v4, v4, v5

    int-to-byte v4, v4

    const/16 v5, 0x163

    int-to-short v5, v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v7, 0x22

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    invoke-static {v4, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 151
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x16

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    xor-int/lit16 v6, v5, 0x390

    and-int/lit16 v7, v5, 0x390

    or-int/2addr v6, v7

    int-to-short v6, v6

    sget-object v7, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x42

    aget-byte v7, v7, v8

    int-to-byte v7, v7

    invoke-static {v5, v6, v7}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x1

    new-array v7, v6, [Ljava/lang/Class;

    const/4 v8, 0x0

    aput-object v2, v7, v8

    invoke-virtual {v4, v5, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4
    :try_end_73
    .catchall {:try_start_73 .. :try_end_73} :catchall_2c

    :try_start_74
    new-array v5, v6, [Ljava/lang/Object;

    aput-object v44, v5, v8

    .line 152
    invoke-virtual {v4, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_74
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_74 .. :try_end_74} :catch_c
    .catchall {:try_start_74 .. :try_end_74} :catchall_2c

    :goto_46
    const/16 v13, 0x8

    goto/16 :goto_48

    :catch_c
    move-exception v0

    move-object v4, v0

    .line 153
    :try_start_75
    invoke-virtual {v4}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    check-cast v4, Ljava/lang/Exception;

    throw v4
    :try_end_75
    .catch Ljava/lang/ClassNotFoundException; {:try_start_75 .. :try_end_75} :catch_d
    .catchall {:try_start_75 .. :try_end_75} :catchall_2c

    :catch_d
    const/4 v4, 0x0

    goto :goto_46

    :catchall_2c
    move-exception v0

    move-object v3, v0

    goto/16 :goto_36

    .line 154
    :cond_5c
    sget v4, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    or-int/lit8 v5, v4, 0x59

    const/4 v6, 0x1

    shl-int/2addr v5, v6

    xor-int/lit8 v4, v4, 0x59

    sub-int/2addr v5, v4

    rem-int/lit16 v4, v5, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    const/4 v4, 0x2

    rem-int/2addr v5, v4

    .line 155
    :try_start_76
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x15c

    aget-byte v4, v4, v5

    int-to-byte v4, v4

    xor-int/lit16 v5, v4, 0xc8

    and-int/lit16 v6, v4, 0xc8

    or-int/2addr v5, v6

    int-to-short v5, v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v7, 0xa7

    aget-byte v6, v6, v7

    neg-int v6, v6

    int-to-byte v6, v6

    invoke-static {v4, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 156
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x16

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    or-int/lit16 v6, v5, 0x390

    int-to-short v6, v6

    sget-object v7, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x42

    aget-byte v7, v7, v8

    int-to-byte v7, v7

    invoke-static {v5, v6, v7}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    new-array v7, v6, [Ljava/lang/Class;

    const/4 v6, 0x0

    aput-object v2, v7, v6

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x15c

    aget-byte v6, v6, v8

    int-to-byte v6, v6

    const/16 v8, 0x163

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x22

    aget-byte v9, v9, v10

    int-to-byte v9, v9

    invoke-static {v6, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v8, 0x1

    aput-object v6, v7, v8

    invoke-virtual {v4, v5, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    const/4 v6, 0x2

    new-array v7, v6, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v44, v7, v6

    .line 157
    const-class v8, Lcom/appsflyer/internal/b;
    :try_end_76
    .catchall {:try_start_76 .. :try_end_76} :catchall_36

    :try_start_77
    const-class v9, Ljava/lang/Class;

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v10, v10, v6

    int-to-byte v6, v10

    const/16 v10, 0x228

    int-to-short v10, v10

    sget-object v12, Lcom/appsflyer/internal/b;->onConversionDataFail:[B
    :try_end_77
    .catchall {:try_start_77 .. :try_end_77} :catchall_35

    const/16 v13, 0x8

    :try_start_78
    aget-byte v12, v12, v13

    int-to-byte v12, v12

    invoke-static {v6, v10, v12}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    const/4 v10, 0x0

    invoke-virtual {v9, v6, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    invoke-virtual {v6, v8, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6
    :try_end_78
    .catchall {:try_start_78 .. :try_end_78} :catchall_34

    const/4 v8, 0x1

    :try_start_79
    aput-object v6, v7, v8

    invoke-virtual {v5, v3, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5
    :try_end_79
    .catchall {:try_start_79 .. :try_end_79} :catchall_33

    if-eqz v5, :cond_5d

    .line 158
    :try_start_7a
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v28

    int-to-byte v6, v6

    or-int/lit16 v7, v6, 0x28b

    int-to-short v7, v7

    sget-object v8, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x47

    aget-byte v8, v8, v9

    int-to-byte v8, v8

    invoke-static {v6, v7, v8}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    new-array v8, v7, [Ljava/lang/Class;

    invoke-virtual {v4, v6, v8}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    new-array v6, v7, [Ljava/lang/Object;

    .line 159
    invoke-virtual {v4, v3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7a
    .catchall {:try_start_7a .. :try_end_7a} :catchall_2d

    goto :goto_47

    :catchall_2d
    move-exception v0

    move-object v3, v0

    const/16 v7, 0xee

    goto/16 :goto_37

    :cond_5d
    :goto_47
    move-object v4, v5

    :goto_48
    if-eqz v4, :cond_63

    .line 160
    :try_start_7b
    move-object v8, v4

    check-cast v8, Ljava/lang/Class;

    .line 161
    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0xee

    aget-byte v4, v4, v5

    int-to-byte v4, v4

    const/16 v5, 0xa0

    int-to-short v5, v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v7, 0x47

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    invoke-static {v4, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v12

    const/4 v4, 0x2

    new-array v5, v4, [Ljava/lang/Class;

    .line 162
    const-class v4, Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v4, v5, v6

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v6, 0x1

    aput-object v4, v5, v6

    .line 163
    invoke-virtual {v8, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    .line 164
    invoke-virtual {v4, v6}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    const/4 v5, 0x2

    new-array v6, v5, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v3, v6, v5
    :try_end_7b
    .catchall {:try_start_7b .. :try_end_7b} :catchall_33

    if-nez v24, :cond_5f

    .line 165
    sget v3, Lcom/appsflyer/internal/b;->onResponseNative:I

    or-int/lit8 v5, v3, 0x3b

    const/4 v7, 0x1

    shl-int/2addr v5, v7

    xor-int/lit8 v3, v3, 0x3b

    sub-int/2addr v5, v3

    rem-int/lit16 v3, v5, 0x80

    sput v3, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v3, 0x2

    rem-int/2addr v5, v3

    if-eqz v5, :cond_5e

    goto :goto_49

    :cond_5e
    const/4 v3, 0x1

    goto :goto_4a

    :cond_5f
    :goto_49
    const/4 v3, 0x0

    .line 166
    :goto_4a
    :try_start_7c
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/4 v5, 0x1

    aput-object v3, v6, v5

    invoke-virtual {v4, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sput-object v3, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    const/16 v3, 0x30db

    const/16 v4, 0x3100

    new-array v4, v4, [B

    .line 167
    const-class v5, Lcom/appsflyer/internal/b;

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B
    :try_end_7c
    .catchall {:try_start_7c .. :try_end_7c} :catchall_33

    const/16 v7, 0xee

    :try_start_7d
    aget-byte v6, v6, v7

    int-to-byte v6, v6

    const/16 v9, 0x1a6

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x5d

    aget-byte v10, v10, v14

    int-to-byte v10, v10

    invoke-static {v6, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    .line 168
    invoke-virtual {v5, v6}, Ljava/lang/Class;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v5
    :try_end_7d
    .catchall {:try_start_7d .. :try_end_7d} :catchall_32

    .line 169
    sget v6, Lcom/appsflyer/internal/b;->onResponseNative:I

    or-int/lit8 v9, v6, 0x67

    const/4 v10, 0x1

    shl-int/2addr v9, v10

    xor-int/lit8 v6, v6, 0x67

    sub-int/2addr v9, v6

    rem-int/lit16 v6, v9, 0x80

    sput v6, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v6, 0x2

    rem-int/2addr v9, v6

    :try_start_7e
    new-array v6, v10, [Ljava/lang/Object;

    const/4 v9, 0x0

    aput-object v5, v6, v9

    .line 170
    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x3a

    aget-byte v5, v5, v9

    int-to-byte v5, v5

    xor-int/lit16 v9, v5, 0x1a9

    and-int/lit16 v10, v5, 0x1a9

    or-int/2addr v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x22

    aget-byte v10, v10, v14

    int-to-byte v10, v10

    invoke-static {v5, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const/4 v9, 0x1

    new-array v10, v9, [Ljava/lang/Class;

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0xa9

    aget-byte v9, v9, v14

    int-to-byte v9, v9

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x22

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    invoke-static {v9, v11, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v9

    const/4 v11, 0x0

    aput-object v9, v10, v11

    invoke-virtual {v5, v10}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v5

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5
    :try_end_7e
    .catchall {:try_start_7e .. :try_end_7e} :catchall_31

    const/4 v6, 0x1

    :try_start_7f
    new-array v9, v6, [Ljava/lang/Object;

    aput-object v4, v9, v11

    .line 171
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x3a

    aget-byte v6, v6, v10

    int-to-byte v6, v6

    xor-int/lit16 v10, v6, 0x1a9

    and-int/lit16 v11, v6, 0x1a9

    or-int/2addr v10, v11

    int-to-short v10, v10

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v14, 0x22

    aget-byte v11, v11, v14

    int-to-byte v11, v11

    invoke-static {v6, v10, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x16

    aget-byte v10, v10, v11

    int-to-byte v10, v10

    or-int/lit16 v11, v10, 0xb1

    int-to-short v11, v11

    sget-object v14, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v15, 0x132

    aget-byte v14, v14, v15

    int-to-byte v14, v14

    invoke-static {v10, v11, v14}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x1

    new-array v14, v11, [Ljava/lang/Class;

    const/4 v11, 0x0

    aput-object v1, v14, v11

    invoke-virtual {v6, v10, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    invoke-virtual {v6, v5, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7f
    .catchall {:try_start_7f .. :try_end_7f} :catchall_30

    .line 172
    sget v6, Lcom/appsflyer/internal/b;->onResponseNative:I

    or-int/lit8 v9, v6, 0xf

    const/4 v10, 0x1

    shl-int/2addr v9, v10

    xor-int/lit8 v6, v6, 0xf

    sub-int/2addr v9, v6

    rem-int/lit16 v6, v9, 0x80

    sput v6, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v6, 0x2

    rem-int/2addr v9, v6

    .line 173
    :try_start_80
    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v9, 0x3a

    aget-byte v6, v6, v9

    int-to-byte v6, v6

    xor-int/lit16 v9, v6, 0x1a9

    and-int/lit16 v10, v6, 0x1a9

    or-int/2addr v9, v10

    int-to-short v9, v9

    sget-object v10, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v11, 0x22

    aget-byte v10, v10, v11

    int-to-byte v10, v10

    invoke-static {v6, v9, v10}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v9, v9, v28

    int-to-byte v9, v9

    xor-int/lit16 v10, v9, 0x28b

    and-int/lit16 v11, v9, 0x28b

    or-int/2addr v10, v11

    int-to-short v10, v10

    sget-object v11, Lcom/appsflyer/internal/b;->onConversionDataFail:[B
    :try_end_80
    .catchall {:try_start_80 .. :try_end_80} :catchall_2f

    const/16 v14, 0x47

    :try_start_81
    aget-byte v11, v11, v14

    int-to-byte v11, v11

    invoke-static {v9, v10, v11}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    invoke-virtual {v6, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    invoke-virtual {v6, v5, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_81
    .catchall {:try_start_81 .. :try_end_81} :catchall_2e

    .line 174
    :try_start_82
    invoke-static/range {v42 .. v42}, Ljava/lang/Math;->abs(I)I

    move-result v5

    move-object v3, v4

    move v4, v5

    move/from16 v7, v22

    move/from16 v9, v26

    move-object/from16 v6, v38

    move-object/from16 v10, v39

    move-object/from16 v13, v46

    move-object/from16 v14, v47

    const/16 v11, 0x30db

    goto/16 :goto_2a

    :catchall_2e
    move-exception v0

    goto :goto_4b

    :catchall_2f
    move-exception v0

    const/16 v14, 0x47

    :goto_4b
    move-object v3, v0

    .line 175
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_60

    throw v4

    :cond_60
    throw v3

    :catchall_30
    move-exception v0

    const/16 v14, 0x47

    move-object v3, v0

    .line 176
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_61

    throw v4

    :cond_61
    throw v3

    :catchall_31
    move-exception v0

    const/16 v14, 0x47

    move-object v3, v0

    .line 177
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_62

    throw v4

    :cond_62
    throw v3

    :catchall_32
    move-exception v0

    goto/16 :goto_52

    :catchall_33
    move-exception v0

    const/16 v7, 0xee

    goto/16 :goto_52

    :cond_63
    const/16 v7, 0xee

    const/16 v14, 0x47

    const/4 v4, 0x2

    new-array v5, v4, [Ljava/lang/Class;

    .line 178
    const-class v4, Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v4, v5, v6

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v6, 0x1

    aput-object v4, v5, v6

    move-object/from16 v8, v43

    .line 179
    invoke-virtual {v8, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    .line 180
    invoke-virtual {v4, v6}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    const/4 v5, 0x2

    new-array v6, v5, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v3, v6, v5

    if-nez v24, :cond_64

    const/16 v3, 0x3f

    goto :goto_4c

    :cond_64
    const/16 v3, 0x37

    :goto_4c
    const/16 v5, 0x3f

    if-eq v3, v5, :cond_65

    const/4 v3, 0x0

    goto :goto_4d

    :cond_65
    const/4 v3, 0x1

    .line 181
    :goto_4d
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/4 v5, 0x1

    aput-object v3, v6, v5

    invoke-virtual {v4, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sput-object v3, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;
    :try_end_82
    .catchall {:try_start_82 .. :try_end_82} :catchall_46

    .line 182
    sget v3, Lcom/appsflyer/internal/b;->onResponseNative:I

    or-int/lit8 v4, v3, 0x63

    shl-int/2addr v4, v5

    xor-int/lit8 v3, v3, 0x63

    sub-int/2addr v4, v3

    rem-int/lit16 v3, v4, 0x80

    sput v3, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v3, 0x2

    rem-int/2addr v4, v3

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/16 v5, 0x9

    const/16 v6, 0x22

    const/4 v8, 0x0

    const/16 v34, 0x1

    goto/16 :goto_5b

    :catchall_34
    move-exception v0

    const/16 v7, 0xee

    goto :goto_4e

    :catchall_35
    move-exception v0

    const/16 v7, 0xee

    const/16 v13, 0x8

    :goto_4e
    const/16 v14, 0x47

    move-object v3, v0

    .line 183
    :try_start_83
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_66

    throw v4

    :cond_66
    throw v3

    :catchall_36
    move-exception v0

    goto/16 :goto_51

    :catch_e
    move-exception v0

    goto :goto_4f

    :catch_f
    move-exception v0

    move/from16 v22, v7

    :goto_4f
    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 184
    :goto_50
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v6, v28

    int-to-byte v6, v6

    xor-int/lit16 v8, v6, 0x143

    and-int/lit16 v9, v6, 0x143

    or-int/2addr v8, v9

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v10, 0x335

    aget-byte v9, v9, v10

    neg-int v9, v9

    int-to-byte v9, v9

    invoke-static {v6, v8, v9}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x2e

    aget-byte v4, v4, v6

    int-to-byte v4, v4

    xor-int/lit16 v8, v4, 0xdc

    and-int/lit16 v9, v4, 0xdc

    or-int/2addr v8, v9

    int-to-short v8, v8

    sget-object v9, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    aget-byte v6, v9, v6

    int-to-byte v6, v6

    invoke-static {v4, v8, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4
    :try_end_83
    .catchall {:try_start_83 .. :try_end_83} :catchall_46

    const/4 v5, 0x2

    :try_start_84
    new-array v6, v5, [Ljava/lang/Object;

    const/4 v5, 0x1

    aput-object v3, v6, v5

    const/4 v3, 0x0

    aput-object v4, v6, v3

    sget-object v3, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xa9

    aget-byte v3, v3, v4

    int-to-byte v3, v3

    const/16 v4, 0x30e

    int-to-short v4, v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v8, 0x22

    aget-byte v5, v5, v8

    int-to-byte v5, v5

    invoke-static {v3, v4, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x2

    new-array v5, v4, [Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object v2, v5, v4

    const-class v4, Ljava/lang/Throwable;

    const/4 v8, 0x1

    aput-object v4, v5, v8

    invoke-virtual {v3, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Throwable;

    throw v3
    :try_end_84
    .catchall {:try_start_84 .. :try_end_84} :catchall_37

    :catchall_37
    move-exception v0

    move-object v3, v0

    :try_start_85
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_67

    throw v4

    :cond_67
    throw v3

    :catchall_38
    move-exception v0

    move/from16 v22, v7

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 185
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_68

    throw v4

    :cond_68
    throw v3

    :catchall_39
    move-exception v0

    move/from16 v22, v7

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 186
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_69

    throw v4

    :cond_69
    throw v3

    :catchall_3a
    move-exception v0

    move/from16 v22, v7

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 187
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_6a

    throw v4

    :cond_6a
    throw v3

    :catchall_3b
    move-exception v0

    move/from16 v22, v7

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 188
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_6b

    throw v4

    :cond_6b
    throw v3

    :catchall_3c
    move-exception v0

    move/from16 v22, v7

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 189
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_6c

    throw v4

    :cond_6c
    throw v3

    :catchall_3d
    move-exception v0

    move/from16 v22, v7

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_6d

    throw v4

    :cond_6d
    throw v3

    :catchall_3e
    move-exception v0

    move/from16 v22, v7

    :goto_51
    const/16 v7, 0xee

    const/16 v13, 0x8

    :goto_52
    const/16 v14, 0x47

    goto/16 :goto_57

    :catchall_3f
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 190
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_6e

    throw v4

    :cond_6e
    throw v3

    :catchall_40
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    move-object v3, v0

    .line 191
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_6f

    throw v4

    :cond_6f
    throw v3

    :catchall_41
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    goto :goto_53

    :catchall_42
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    :goto_53
    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    goto :goto_54

    :catchall_43
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    const/16 v16, 0x23a

    :goto_54
    move-object v3, v0

    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_70

    throw v4

    :cond_70
    throw v3

    :catchall_44
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    goto/16 :goto_56

    :catchall_45
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    const/16 v16, 0x23a

    move-object v3, v0

    .line 192
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_71

    throw v4

    :cond_71
    throw v3

    :catchall_46
    move-exception v0

    goto/16 :goto_57

    :catchall_47
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    const/16 v16, 0x23a

    move-object v3, v0

    .line 193
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_72

    throw v4

    :cond_72
    throw v3

    :catchall_48
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    const/16 v16, 0x23a

    move-object v3, v0

    .line 194
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_73

    throw v4

    :cond_73
    throw v3

    :catchall_49
    move-exception v0

    move/from16 v22, v7

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    const/16 v13, 0x8

    const/16 v14, 0x47

    const/16 v16, 0x23a

    move-object v3, v0

    .line 195
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_74

    throw v4

    :cond_74
    throw v3
    :try_end_85
    .catchall {:try_start_85 .. :try_end_85} :catchall_46

    :catchall_4a
    move-exception v0

    move/from16 v22, v7

    goto :goto_55

    :catchall_4b
    move-exception v0

    move-object/from16 v33, v3

    move/from16 v34, v4

    move-object/from16 v36, v5

    move-object/from16 v35, v6

    move/from16 v22, v7

    move-object/from16 v37, v8

    :goto_55
    move/from16 v26, v9

    move-object/from16 v39, v10

    const/16 v7, 0xee

    const/16 v13, 0x8

    :goto_56
    const/16 v14, 0x47

    const/16 v16, 0x23a

    :goto_57
    move-object v3, v0

    :goto_58
    or-int/lit8 v4, v26, 0x1

    const/4 v5, 0x1

    shl-int/2addr v4, v5

    xor-int/lit8 v5, v26, 0x1

    sub-int/2addr v4, v5

    :goto_59
    const/16 v5, 0x9

    if-ge v4, v5, :cond_76

    .line 196
    :try_start_86
    aget-boolean v6, v39, v4
    :try_end_86
    .catch Ljava/lang/Exception; {:try_start_86 .. :try_end_86} :catch_10

    if-eqz v6, :cond_75

    const/4 v4, 0x1

    goto :goto_5a

    :cond_75
    add-int/lit8 v4, v4, -0x5

    const/4 v6, 0x1

    sub-int/2addr v4, v6

    add-int/lit8 v4, v4, 0x8

    sub-int/2addr v4, v6

    goto :goto_59

    :cond_76
    const/4 v4, 0x0

    :goto_5a
    if-nez v4, :cond_78

    .line 197
    sget v1, Lcom/appsflyer/internal/b;->onResponseNative:I

    xor-int/lit8 v4, v1, 0x59

    and-int/lit8 v1, v1, 0x59

    const/4 v5, 0x1

    shl-int/2addr v1, v5

    add-int/2addr v4, v1

    rem-int/lit16 v1, v4, 0x80

    sput v1, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v1, 0x2

    rem-int/2addr v4, v1

    .line 198
    :try_start_87
    sget-object v1, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0x3a

    aget-byte v1, v1, v4

    int-to-byte v1, v1

    const/16 v4, 0x129

    int-to-short v4, v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x335

    aget-byte v5, v5, v6

    neg-int v5, v5

    int-to-byte v5, v5

    invoke-static {v1, v4, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v1
    :try_end_87
    .catch Ljava/lang/Exception; {:try_start_87 .. :try_end_87} :catch_10

    .line 199
    sget v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    add-int/lit8 v4, v4, 0x64

    const/4 v5, 0x1

    sub-int/2addr v4, v5

    rem-int/lit16 v6, v4, 0x80

    sput v6, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v6, 0x2

    rem-int/2addr v4, v6

    :try_start_88
    new-array v4, v6, [Ljava/lang/Object;

    aput-object v3, v4, v5

    const/4 v3, 0x0

    aput-object v1, v4, v3

    .line 200
    sget-object v1, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v3, 0xa9

    aget-byte v1, v1, v3

    int-to-byte v1, v1

    const/16 v3, 0x30e

    int-to-short v3, v3

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x22

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    invoke-static {v1, v3, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Class;

    const/4 v8, 0x0

    aput-object v2, v3, v8

    const-class v2, Ljava/lang/Throwable;

    const/4 v5, 0x1

    aput-object v2, v3, v5

    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Throwable;

    throw v1
    :try_end_88
    .catchall {:try_start_88 .. :try_end_88} :catchall_4c

    :catchall_4c
    move-exception v0

    move-object v1, v0

    :try_start_89
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_77

    throw v2

    :cond_77
    throw v1

    :cond_78
    const/4 v3, 0x2

    const/16 v6, 0x22

    const/4 v8, 0x0

    const/4 v4, 0x0

    .line 201
    sput-object v4, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    .line 202
    sput-object v4, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    goto :goto_5b

    :cond_79
    move-object/from16 v33, v3

    move/from16 v34, v4

    move-object/from16 v36, v5

    move-object/from16 v35, v6

    move/from16 v22, v7

    move-object/from16 v37, v8

    move/from16 v26, v9

    move-object/from16 v39, v10

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/16 v5, 0x9

    const/16 v6, 0x22

    const/16 v7, 0xee

    const/4 v8, 0x0

    const/16 v13, 0x8

    const/16 v14, 0x47

    const/16 v16, 0x23a

    :goto_5b
    xor-int/lit8 v9, v26, 0x1

    and-int/lit8 v10, v26, 0x1

    const/4 v11, 0x1

    shl-int/2addr v10, v11

    add-int/2addr v9, v10

    move/from16 v7, v22

    move-object/from16 v3, v33

    move/from16 v4, v34

    move-object/from16 v6, v35

    move-object/from16 v5, v36

    move-object/from16 v8, v37

    move-object/from16 v10, v39

    const/4 v11, 0x0

    const/4 v12, 0x1

    const/4 v15, 0x4

    goto/16 :goto_16

    :cond_7a
    :goto_5c
    return-void

    :catchall_4d
    move-exception v0

    move-object v1, v0

    .line 203
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_7b

    throw v2

    :cond_7b
    throw v1

    :catchall_4e
    move-exception v0

    move-object v1, v0

    .line 204
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_7c

    throw v2

    :cond_7c
    throw v1
    :try_end_89
    .catch Ljava/lang/Exception; {:try_start_89 .. :try_end_89} :catch_10

    :catch_10
    move-exception v0

    move-object v1, v0

    .line 205
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v2
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static AFInAppEventParameterName(CII)Ljava/lang/Object;
    .locals 8

    sget v0, Lcom/appsflyer/internal/b;->onResponseNative:I

    xor-int/lit8 v1, v0, 0x27

    and-int/lit8 v0, v0, 0x27

    const/4 v2, 0x1

    shl-int/2addr v0, v2

    add-int/2addr v1, v0

    rem-int/lit16 v0, v1, 0x80

    sput v0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    const/4 v0, 0x2

    rem-int/2addr v1, v0

    sget-object v1, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    sget v3, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    add-int/lit8 v3, v3, 0x71

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/2addr v3, v0

    const/4 v3, 0x3

    :try_start_0
    new-array v4, v3, [Ljava/lang/Object;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v4, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aput-object p1, v4, v2

    invoke-static {p0}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object p0

    const/4 p1, 0x0

    aput-object p0, v4, p1

    sget-object p0, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 p2, 0xee

    aget-byte p0, p0, p2

    int-to-byte p0, p0

    xor-int/lit16 p2, p0, 0x1c2

    and-int/lit16 v5, p0, 0x1c2

    or-int/2addr p2, v5

    int-to-short p2, p2

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x47

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    invoke-static {p0, p2, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object p0

    sget-object p2, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    check-cast p2, Ljava/lang/ClassLoader;

    invoke-static {p0, v2, p2}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p0

    sget-object p2, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x10

    aget-byte p2, p2, v5

    int-to-byte p2, p2

    const/16 v5, 0x248

    int-to-short v5, v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/4 v7, 0x5

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    invoke-static {p2, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object p2

    new-array v3, v3, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    aput-object v5, v3, p1

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v5, v3, v2

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v5, v3, v0

    invoke-virtual {p0, p2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    invoke-virtual {p0, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    sget p2, Lcom/appsflyer/internal/b;->onResponseNative:I

    or-int/lit8 v1, p2, 0x4d

    shl-int/2addr v1, v2

    xor-int/lit8 p2, p2, 0x4d

    sub-int/2addr v1, p2

    rem-int/lit16 p2, v1, 0x80

    sput p2, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    rem-int/2addr v1, v0

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_1

    return-object p0

    :cond_1
    const/4 p1, 0x0

    :try_start_1
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0

    :catchall_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_2

    throw p1

    :cond_2
    throw p0
.end method

.method static init$0()V
    .locals 4

    sget v0, Lcom/appsflyer/internal/b;->onResponseNative:I

    and-int/lit8 v1, v0, 0x3d

    or-int/lit8 v0, v0, 0x3d

    add-int/2addr v1, v0

    rem-int/lit16 v0, v1, 0x80

    sput v0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v0, 0x3dd

    new-array v1, v0, [B

    const-string v2, "\r#\u00aez\u00fa\u0018\u00ee\u00d0>\t\u00c2\u00176\u00f4\u0003\u0002\u0010\u00f6\u0002\u00e8(\u0005\u0008\u0002\u00e2$\u0001\u00f6\u00ff\u000f\u00fa\u0018\u00ee\u00d0A\u00f8\u0010\u00fc\u00ca()\u00fd\u0004\u00f4\u000b\u0015\u0000\u0003\u00f6\u000c\t\u00d02\u0003\u00ff\u0000\u00fd\u0001\u0016\u00f8\t\u0002\u00fa\u0018\u00ee\u00d0C\u00fe\t\u00c2\u0017:\u00fe\u00f4\u00e06\u00f4\u0003\u0002\u0010\u0010\u00f9\u0011\u0000\u00fd\u00fe\u00cdD\u0007\u00be\u00176\u00f7\u0006\u00fb\u00c35\u00f2\u0010\u0004\u00f9\t\u0002\u00fa\u0018\u00ee\u00d0>\t\u00c2\u0017:\u00fe\u00f4\u00df4\u0003\u00f2\u001b\u00d3(\u0005\u0008\u0002\u00e2$\u0001\u00f6\u00ff\u000f\u0000\u000e\r\u00f6\u0005\u00c6H\t\u00fd\u0004\u00f4\u000b\u00c4\u001e(\u00e2\u001b\u000b\u0005\u0006\n\u00ce$\u0016\u00ce,\u00f8\u0015\u0003\u00dc&\u00f5\u0006\u0004\u0010\u000f\u0001\u00c55\u0012\u0003\u0006\u00f6\t\u0010\u00ef\u0010\u00c0=\u0008\t\u00f4\u0010\u00ff\u00f6\u000e\u00c66\u00c5P\u00f6\u00ff\u0006\u00e52\u00fa\u0003\u0010\u0001\u0012\u00d5&\u0006\u00fc\u0011\u00d4(\u000c\u00fe\u00fa\u000e\u00f4\u0001\u0012\u00d2!\u0005\u0008\u0000\u00e2(\u000c\u00f6\u00ff\u0006\u0000\u000e\r\u00f6\u0005\u00c6H\t\u00fd\u0004\u00f4\u000b\u00c4\u0019$\u0016\u00d1&\u0006\u00fc\u000f\u00f8\u0004\u00fd\u0007\u0001\u0005\u0008\u0000\u0000\u000e\r\u00f6\u0005\u00c6H\t\u00fd\u0004\u00f4\u000b\u00c4\u0017\"\u0015\u00f5\u00e2$\u0016\u00ce,\u00f8\u0015\u0003\u00dc&\u00f5\u0006\u0004\u0010\u0001\u0012\u00d2/\u00f8\u0004\u00e1!\u0005\u0008\u0000\u00e2(\u000c\t\u00f8\u00f8\u00ee\n\u00ec\u000bI\u0004\u00b4I\u00fe\u000e\u0003\u00f9\u0002\u0005\u000b\u000b\u00b0O\u00fc\u0004\u0011\u00b8\u00ee\t\u00ed\u000b\u00ee\u0007\u00ef\u000b\u00ee\u000b\u00eb\u000b\u0008\u0006(\u00d62\u0003\u00d84\u00f2\u000c\t\u00df\u0014\u0014\u00f2\u000f\u00fb\u0012\u00f4\u0010\u00df\u0016\u000f\u00fb\u00fa\u0018\u00ee\u00d0A\u00f8\u0010\u00fc\u00ca\u0018,\u00f8\u0015\u0003\u00dc&\u00f5\u0006\u0004\u0010\u0010\u00f9\u0011\u0000\u00fd\u00fe\u00cd6\u0012\u0003\u00c1\u00162\u0003\u00da(\u0006\u00f6\u0002\u000e\n\u0001\u0012\u00d46\u00ff\u00f4\u0010\u00ff\u00f6\u000e\u00ea$\u00fe\u0006\u00f2\t\u0001\u00e2(\u000c\u00f6\u0001\u0014\u00fe\u0006\n7\u000f\u0001\u00c55\u0012\u0003\u0006\u00f6\t\u0010\u00ef\u0010\u00c0=\u0008\t\u00f4\u0010\u00ff\u00f6\u000e\u00c66\u00ce\u00fa\u0018\u00ee\u00d0>\t\u00c2\u0019 \u0016\u00f0\u00eb(\u0005\u0008\u0002\u00e2$\u0001\u00f6\u00ff\u000f\u0006\u00f5\u0006\u00e3$\u0016\u000f\u0001\u00c46\u0012\u0003\u0006\u00f6\t\u0010\u00ef\u0010\u00bf>\u0008\t\u00f4\u0010\u00ff\u00f6\u000e\u00c59\u00c3\u0003\u00fa\u0018\u00ee\u00d0>\t\u00c2\u0017:\u00fe\u00f4\u00df4\u0003\u00f2\u001b\u00d9)\u0002\u00ff\u0008\u0002\u00e2$\u0001\u00f6\u00ff\u000f\u0010\u00f9\u0011\u0000\u00fd\u00fe\u00cdD\u0007\u00be\u001a,\u000b\u00f6\u000c\u0000\u0002\u0002\u00fb\u000c\t\u00fb\u0001\n\u0001\u0012\u00d2,\u00f8\u0015\u0003\u00dc&\u00f5\u0006\u0004\u00108\u0000\u0016\u00f0\u00d18\u0000\u0016\u00f0\u00d1\u0004\n\u00fc\u0012\u00f4\u0001\u0012\u00d5\u0001\u0008\u0008\u001d\u0017\u00fd\u0004\u00fe\u0006\u00f6\u00f5\u001e\u00f2\u0012\u0003\u00f8\u0010\u00f4\n\u0017\u00ed\u0008\t\u000f\u0001\u00c55\u0012\u0003\u0006\u00f6\t\u0010\u00ef\u0010\u00c0=\u0008\t\u00f4\u0010\u00ff\u00f6\u000e\u00c68\u00c3\u0003\u00f6\u0016\u00f8\u0010\u00f2\u00ea \u00fc\u0013\u00f2\u0014\n\u00da\u0014\u0016\u00f7\u00e0*\u00fc\u000b\u00fb\u000c\t\u0002\u000c\u0006\u0007\u00f57\u000f\u0001\u00c55\u0012\u0003\u0006\u00f6\t\u0010\u00ef\u0010\u00c0=\u0008\t\u00f4\u0010\u00ff\u00f6\u000e\u00c65\u00cf\u00fa\u0018\u00ee\u00d0>\t\u00c2I\u00fc\u0006\u00f7\u0008\u000c\u0001\u0012\u00df%\u0000\u0004\u00f8\u0010\u0005\u0008\u0001\u0012\u00d0$\u0014\u00ff\u0000\u000c\u0002\u00f4\u00ee\u0014\u0016\u00f7\u0010\u00f9\u0011\u0000\u00fd\u00fe\u00cd6\u0012\u0003\u00c1\u0016%\u0014\u00f8\u0010\u00f6\u000e\u0008\u00de\u0017\r\u00f6\u00ff\u0006\u00ee\u000e\u000c\u00f3\u00ed\u001a\u00fa\u0018\u00ee\u00d0>\t\u00c2\u001b&\u0006\u00fc\u00ed)\u0002\u00ff\u0008\u0002\u00e2$\u0001\u00f6\u00ff\u000f\u0001\u0010\u00ec\u001e\u00fa\u000e\u00f4\u00fa\u0018\u00ee\u00d0>\t\u00c2\u001e\t\u00f96\u00ee\u0005\u000e\u0007\u00f8\t\u0002\u0010\u00f9\u0011\u0000\u00fd\u00fe\u00cdI\u00f4\u0016\u00ff\u00bd)\u0014\u0016\u00ff\u00e4\"\u00f8\u0006\n\u00f4\u0016\u00f7\u00e7 \r\u0004\u0001\u0012\u00d8(\u00fe\u000e\u00f8\u00fb\u000e\u00d82\u0003\u00ff\u0000\u00fd\u0001\u0016\u00f8\t\u0002\u00fa\u0018\u00ee\u00d0>\t\u00c2\u001b&\u0006\u00fc\u00f8\u0015\u0004\u00d8(\u00f9\u0004\u0016\u00da\u001a\u00ee\u0006\u00f0\u000b\u0015\u0000\u0003\u00f6\u000c\t\u00e3\u0018\u0007\u00fb\u00eb\u001f\u0006\u0003\u0000\r\u00fa\u0018\u00ee\u00d0>\t\u00c2\u001b&\u0006\u00fc\u00e2$\u0011\u00f3\u0012\u00fa\n\u0007\u00fe\u0006\u00fe\u00d6:\u00fe\u00f4\u00df4\u0003\u00f2\u001b\u0006\u00f5\u0006\u00e2,\u00f8\u0015\u0003\u000f\u0001\u00c46\u0012\u0003\u0006\u00f6\t\u0010\u00ef\u0010\u00fe\u00f2\u0012\u00f6\u0016\u00f8\u0010\u00f2\u00ea \u00fc\u0013\u00f2\u0014\n\u00ce(\u000c\u00f6\u0001\u0014\u00fe\u0006\u00fa\u00ff\u0011\u00fa\u0018\u00ee\u00d0>\t\u00c2\u001e(\u0005\u0008\u0002\u00e2$\u0001\u00f6\u00ff\u000f"

    const-string v3, "ISO-8859-1"

    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    sput-object v1, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v0, 0x95

    sput v0, Lcom/appsflyer/internal/b;->onDeepLinkingNative:I

    sget v0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    add-int/lit8 v0, v0, 0x17

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x35

    if-nez v0, :cond_0

    const/16 v0, 0x35

    goto :goto_0

    :cond_0
    const/16 v0, 0x8

    :goto_0
    if-eq v0, v1, :cond_1

    return-void

    :cond_1
    const/16 v0, 0x57

    :try_start_0
    div-int/2addr v0, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    throw v0
.end method

.method public static valueOf(Ljava/lang/Object;)I
    .locals 8

    sget v0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    xor-int/lit8 v1, v0, 0x15

    and-int/lit8 v0, v0, 0x15

    const/4 v2, 0x1

    shl-int/2addr v0, v2

    add-int/2addr v1, v0

    rem-int/lit16 v0, v1, 0x80

    sput v0, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 v1, v1, 0x2

    const/4 v0, 0x0

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    sget-object v1, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    const/4 v3, 0x0

    :try_start_0
    array-length v3, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    sget-object v1, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    :goto_1
    sget v3, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    or-int/lit8 v4, v3, 0x3d

    shl-int/2addr v4, v2

    xor-int/lit8 v3, v3, 0x3d

    sub-int/2addr v4, v3

    rem-int/lit16 v3, v4, 0x80

    sput v3, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 v4, v4, 0x2

    :try_start_1
    new-array v3, v2, [Ljava/lang/Object;

    aput-object p0, v3, v0

    sget-object p0, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xee

    aget-byte p0, p0, v4

    int-to-byte p0, p0

    xor-int/lit16 v4, p0, 0x1c2

    and-int/lit16 v5, p0, 0x1c2

    or-int/2addr v4, v5

    int-to-short v4, v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x47

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    invoke-static {p0, v4, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object p0

    sget-object v4, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    check-cast v4, Ljava/lang/ClassLoader;

    invoke-static {p0, v2, v4}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p0

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x10

    aget-byte v4, v4, v5

    int-to-byte v4, v4

    const/16 v5, 0x248

    int-to-short v5, v5

    sget-object v6, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/4 v7, 0x5

    aget-byte v6, v6, v7

    int-to-byte v6, v6

    invoke-static {v4, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    new-array v2, v2, [Ljava/lang/Class;

    const-class v5, Ljava/lang/Object;

    aput-object v5, v2, v0

    invoke-virtual {p0, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    invoke-virtual {p0, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return p0

    :catchall_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_2

    throw v0

    :cond_2
    throw p0
.end method

.method public static values(I)I
    .locals 7

    sget v0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    xor-int/lit8 v1, v0, 0x51

    and-int/lit8 v0, v0, 0x51

    const/4 v2, 0x1

    shl-int/2addr v0, v2

    add-int/2addr v1, v0

    rem-int/lit16 v0, v1, 0x80

    sput v0, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 v1, v1, 0x2

    sget-object v0, Lcom/appsflyer/internal/b;->onAttributionFailureNative:Ljava/lang/Object;

    sget v1, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    or-int/lit8 v3, v1, 0x7

    shl-int/2addr v3, v2

    xor-int/lit8 v1, v1, 0x7

    sub-int/2addr v3, v1

    rem-int/lit16 v1, v3, 0x80

    sput v1, Lcom/appsflyer/internal/b;->onResponseNative:I

    rem-int/lit8 v3, v3, 0x2

    :try_start_0
    new-array v1, v2, [Ljava/lang/Object;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    const/4 v3, 0x0

    aput-object p0, v1, v3

    sget-object p0, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v4, 0xee

    aget-byte p0, p0, v4

    int-to-byte p0, p0

    xor-int/lit16 v4, p0, 0x1c2

    and-int/lit16 v5, p0, 0x1c2

    or-int/2addr v4, v5

    int-to-short v4, v4

    sget-object v5, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v6, 0x47

    aget-byte v5, v5, v6

    int-to-byte v5, v5

    invoke-static {p0, v4, v5}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object p0

    sget-object v4, Lcom/appsflyer/internal/b;->onAppOpenAttributionNative:Ljava/lang/Object;

    check-cast v4, Ljava/lang/ClassLoader;

    invoke-static {p0, v2, v4}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p0

    sget-object v4, Lcom/appsflyer/internal/b;->onConversionDataFail:[B

    const/16 v5, 0x5d

    aget-byte v4, v4, v5

    int-to-byte v4, v4

    const/16 v5, 0x2ea

    int-to-short v5, v5

    const/16 v6, 0x4d

    int-to-byte v6, v6

    invoke-static {v4, v5, v6}, Lcom/appsflyer/internal/b;->$$c(III)Ljava/lang/String;

    move-result-object v4

    new-array v5, v2, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v3

    invoke-virtual {p0, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget v0, Lcom/appsflyer/internal/b;->onResponseNative:I

    xor-int/lit8 v1, v0, 0x53

    and-int/lit8 v0, v0, 0x53

    shl-int/2addr v0, v2

    add-int/2addr v1, v0

    rem-int/lit16 v0, v1, 0x80

    sput v0, Lcom/appsflyer/internal/b;->onResponseErrorNative:I

    rem-int/lit8 v1, v1, 0x2

    return p0

    :catchall_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    throw v0

    :cond_0
    throw p0
.end method
