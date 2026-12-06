.class public final Lcom/appsflyer/internal/bx;
.super Ljava/lang/Object;
.source ""


# static fields
.field private static AFInAppEventParameterName:C = '\u0000'

.field private static AFInAppEventType:I = 0x1

.field private static AFKeystoreWrapper:J = 0x6a69125b68317909L

.field private static valueOf:I

.field private static values:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static AFInAppEventType(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 6
    sget v0, Lcom/appsflyer/internal/bx;->AFInAppEventType:I

    add-int/lit8 v0, v0, 0x19

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/bx;->valueOf:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    const/16 v2, 0xc

    const-string v3, ""

    const/4 v4, 0x3

    const/4 v5, 0x1

    const/4 v6, 0x5

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    new-array v0, v1, [Ljava/lang/String;

    aput-object p1, v0, v7

    aput-object p2, v0, v5

    .line 7
    aput-object p3, v0, v6

    aput-object p4, v0, v1

    aput-object v3, v0, v4

    invoke-static {v0}, Lcom/appsflyer/internal/ai;->valueOf([Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    invoke-static {p1, p0}, Lcom/appsflyer/internal/ai;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const/16 p2, 0x29

    if-ge p1, p2, :cond_4

    goto :goto_1

    :cond_0
    new-array v0, v6, [Ljava/lang/String;

    aput-object p1, v0, v7

    aput-object p2, v0, v5

    aput-object p3, v0, v1

    aput-object p4, v0, v4

    const/4 p1, 0x4

    aput-object v3, v0, p1

    .line 10
    invoke-static {v0}, Lcom/appsflyer/internal/ai;->valueOf([Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 11
    invoke-static {p1, p0}, Lcom/appsflyer/internal/ai;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const/16 p2, 0x5b

    if-ge p1, v2, :cond_1

    const/4 p1, 0x2

    goto :goto_0

    :cond_1
    const/16 p1, 0x5b

    :goto_0
    if-eq p1, p2, :cond_4

    .line 13
    :goto_1
    sget p1, Lcom/appsflyer/internal/bx;->valueOf:I

    add-int/lit8 p1, p1, 0x65

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/bx;->AFInAppEventType:I

    rem-int/2addr p1, v1

    const/16 p2, 0x30

    if-nez p1, :cond_2

    const/16 p1, 0x30

    goto :goto_2

    :cond_2
    const/16 p1, 0x4c

    :goto_2
    if-eq p1, p2, :cond_3

    goto :goto_3

    :cond_3
    const/4 p1, 0x0

    .line 14
    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_3
    return-object p0

    :catchall_0
    move-exception p0

    .line 15
    throw p0

    :cond_4
    invoke-virtual {p0, v7, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static AFKeystoreWrapper(Lcom/appsflyer/internal/ae;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/am;
    .locals 6

    const/4 v0, 0x0

    if-nez p1, :cond_1

    .line 1
    new-instance p1, Lcom/appsflyer/internal/am;

    .line 2
    iget-object p0, p0, Lcom/appsflyer/internal/ae;->values:Lcom/appsflyer/internal/cy;

    .line 3
    sget-object p2, Lcom/appsflyer/internal/cy;->AFKeystoreWrapper:Lcom/appsflyer/internal/cy;

    if-ne p0, p2, :cond_0

    const/4 v0, 0x1

    :cond_0
    sget-object p0, Lcom/appsflyer/internal/da;->AFKeystoreWrapper:Lcom/appsflyer/internal/da;

    invoke-direct {p1, v0, p0}, Lcom/appsflyer/internal/am;-><init>(ZLcom/appsflyer/internal/da;)V

    return-object p1

    :cond_1
    const-string v1, ""

    .line 4
    invoke-static {v1, v1, v0, v0}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;Ljava/lang/CharSequence;II)I

    move-result v0

    int-to-char v0, v0

    invoke-static {}, Landroid/view/ViewConfiguration;->getKeyRepeatDelay()I

    move-result v2

    shr-int/lit8 v2, v2, 0x10

    const-string v3, "\u8fb4\ub81e\u8c2c\u0e71\uc798\u6ed2\ub66b\ue4de\u620c\ub124\u7dec\u5dbc\ue7f6\u67c7\u2bf7\ub49e\u6dda\u3417\ub2da\ue6f3\u0264\u642a\uc6e2\u73e7\ud606\udaea\u8f1e\u84f2\uaec3\u46bd\ub816\uce46\ucf38\u6b2f\udd8a\ud4cc\ua440\uf8c7\u9ff4\u873f\ub0a8\ub7f0\uda77\u8115\ufc73\u28bd\u9830\u7234\u4189\uc7cf\uff48\u81d5\u60ac\u6415\uc488\u2867\u2151\ua7ca\uab9b\ubc10\u5b6f\u0b37\u37d5\ubf0d"

    const-string v4, "\u7909\u6831\u125b\u6a69"

    const-string v5, "\uebdf\u47fb\u2e8f\u5899"

    invoke-static {v0, v3, v4, v2, v5}, Lcom/appsflyer/internal/bx;->values(CLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    .line 5
    iget-object v2, p0, Lcom/appsflyer/internal/ae;->values:Lcom/appsflyer/internal/cy;

    .line 6
    sget-object v3, Lcom/appsflyer/internal/cy;->values:Lcom/appsflyer/internal/cy;

    if-ne v2, v3, :cond_2

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->reverse()Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_2
    move-object p3, v0

    .line 8
    :goto_0
    iget-object p0, p0, Lcom/appsflyer/internal/ae;->AFInAppEventParameterName:Ljava/lang/String;

    .line 9
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->reverse()Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p3, "android"

    const-string v0, "v1"

    .line 10
    invoke-static {p2, p0, p3, v0, v1}, Lcom/appsflyer/internal/bx;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    .line 12
    new-instance p1, Lcom/appsflyer/internal/am;

    if-eqz p0, :cond_3

    sget-object p2, Lcom/appsflyer/internal/da;->AFInAppEventType:Lcom/appsflyer/internal/da;

    goto :goto_1

    :cond_3
    sget-object p2, Lcom/appsflyer/internal/da;->values:Lcom/appsflyer/internal/da;

    :goto_1
    invoke-direct {p1, p0, p2}, Lcom/appsflyer/internal/am;-><init>(ZLcom/appsflyer/internal/da;)V

    return-object p1
.end method

.method private static values(CLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;
    .locals 7

    if-eqz p4, :cond_0

    invoke-virtual {p4}, Ljava/lang/String;->toCharArray()[C

    move-result-object p4

    :cond_0
    check-cast p4, [C

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/String;->toCharArray()[C

    move-result-object p2

    :cond_1
    check-cast p2, [C

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    move-result-object p1

    :cond_2
    check-cast p1, [C

    .line 1
    sget-object v0, Lcom/appsflyer/internal/dn;->AFInAppEventType:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p4}, [C->clone()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, [C

    .line 3
    invoke-virtual {p2}, [C->clone()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [C

    const/4 v1, 0x0

    .line 4
    aget-char v2, p4, v1

    xor-int/2addr p0, v2

    int-to-char p0, p0

    aput-char p0, p4, v1

    const/4 p0, 0x2

    .line 5
    aget-char v2, p2, p0

    int-to-char p3, p3

    add-int/2addr v2, p3

    int-to-char p3, v2

    aput-char p3, p2, p0

    .line 6
    array-length p3, p1

    .line 7
    new-array v2, p3, [C

    .line 8
    sput v1, Lcom/appsflyer/internal/dn;->valueOf:I

    :goto_0
    sget v1, Lcom/appsflyer/internal/dn;->valueOf:I

    if-ge v1, p3, :cond_3

    .line 9
    sget v1, Lcom/appsflyer/internal/dn;->valueOf:I

    add-int/2addr v1, p0

    rem-int/lit8 v1, v1, 0x4

    .line 10
    sget v3, Lcom/appsflyer/internal/dn;->valueOf:I

    add-int/lit8 v3, v3, 0x3

    rem-int/lit8 v3, v3, 0x4

    .line 11
    sget v4, Lcom/appsflyer/internal/dn;->valueOf:I

    rem-int/lit8 v4, v4, 0x4

    aget-char v4, p4, v4

    mul-int/lit16 v4, v4, 0x7fce

    aget-char v5, p2, v1

    add-int/2addr v4, v5

    const v5, 0xffff

    rem-int/2addr v4, v5

    int-to-char v4, v4

    sput-char v4, Lcom/appsflyer/internal/dn;->AFInAppEventParameterName:C

    .line 12
    aget-char v6, p4, v3

    mul-int/lit16 v6, v6, 0x7fce

    aget-char v1, p2, v1

    add-int/2addr v6, v1

    div-int/2addr v6, v5

    int-to-char v1, v6

    aput-char v1, p2, v3

    .line 13
    aput-char v4, p4, v3

    .line 14
    sget v1, Lcom/appsflyer/internal/dn;->valueOf:I

    sget v4, Lcom/appsflyer/internal/dn;->valueOf:I

    aget-char v4, p1, v4

    aget-char v3, p4, v3

    xor-int/2addr v3, v4

    int-to-long v3, v3

    sget-wide v5, Lcom/appsflyer/internal/bx;->AFKeystoreWrapper:J

    xor-long/2addr v3, v5

    sget v5, Lcom/appsflyer/internal/bx;->values:I

    int-to-long v5, v5

    xor-long/2addr v3, v5

    sget-char v5, Lcom/appsflyer/internal/bx;->AFInAppEventParameterName:C

    int-to-long v5, v5

    xor-long/2addr v3, v5

    long-to-int v4, v3

    int-to-char v3, v4

    aput-char v3, v2, v1

    .line 15
    sget v1, Lcom/appsflyer/internal/dn;->valueOf:I

    add-int/lit8 v1, v1, 0x1

    sput v1, Lcom/appsflyer/internal/dn;->valueOf:I

    goto :goto_0

    .line 16
    :cond_3
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v2}, Ljava/lang/String;-><init>([C)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 17
    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public final AFInAppEventType(Lcom/appsflyer/internal/ae;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/am;
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/bx;->valueOf:I

    add-int/lit8 v0, v0, 0x77

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/bx;->AFInAppEventType:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v0, :cond_1

    .line 2
    :try_start_0
    invoke-super {v1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v0, 0x4f

    if-eqz p1, :cond_0

    const/16 v4, 0x2e

    goto :goto_0

    :cond_0
    const/16 v4, 0x4f

    :goto_0
    if-eq v4, v0, :cond_7

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 3
    throw p1

    :cond_1
    if-eqz p1, :cond_2

    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    if-eq v0, v2, :cond_3

    goto :goto_4

    :cond_3
    :goto_2
    const/16 v0, 0x58

    if-eqz p3, :cond_4

    const/16 v4, 0x58

    goto :goto_3

    :cond_4
    const/16 v4, 0x30

    :goto_3
    if-eq v4, v0, :cond_5

    goto :goto_4

    :cond_5
    sget v0, Lcom/appsflyer/internal/bx;->valueOf:I

    add-int/lit8 v0, v0, 0xb

    rem-int/lit16 v4, v0, 0x80

    sput v4, Lcom/appsflyer/internal/bx;->AFInAppEventType:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_6

    :try_start_1
    invoke-super {v1}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz p4, :cond_7

    goto :goto_5

    :catchall_1
    move-exception p1

    throw p1

    :cond_6
    if-eqz p4, :cond_7

    goto :goto_5

    :cond_7
    :goto_4
    sget v0, Lcom/appsflyer/internal/bx;->AFInAppEventType:I

    add-int/lit8 v0, v0, 0x17

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/bx;->valueOf:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v2, 0x0

    :goto_5
    if-nez v2, :cond_8

    .line 4
    new-instance p1, Lcom/appsflyer/internal/am;

    sget-object p2, Lcom/appsflyer/internal/da;->AFInAppEventParameterName:Lcom/appsflyer/internal/da;

    invoke-direct {p1, v3, p2}, Lcom/appsflyer/internal/am;-><init>(ZLcom/appsflyer/internal/da;)V

    return-object p1

    .line 5
    :cond_8
    invoke-static {p1, p2, p3, p4}, Lcom/appsflyer/internal/bx;->AFKeystoreWrapper(Lcom/appsflyer/internal/ae;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/am;

    move-result-object p1

    return-object p1
.end method
