.class public final Llive/hms/video/utils/d;
.super Ljava/lang/Object;
.source "AuthTokenUtils.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/utils/d$a;
    }
.end annotation


# static fields
.field public static final a:Llive/hms/video/utils/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/utils/d;

    invoke-direct {v0}, Llive/hms/video/utils/d;-><init>()V

    sput-object v0, Llive/hms/video/utils/d;->a:Llive/hms/video/utils/d;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Llive/hms/video/utils/d$a;
    .locals 12

    const-string v0, "token"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getJWTPayload: token="

    .line 1
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "AuthTokenUtils"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_3

    const-string v0, "."

    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    move-object v4, p1

    invoke-static/range {v4 .. v9}, Lkotlin/text/g;->o0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 4
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v4, 0x3

    if-eq v0, v4, :cond_1

    sget-object v5, Llive/hms/video/error/ErrorFactory$b;->a:Llive/hms/video/error/ErrorFactory$b;

    .line 5
    sget-object v6, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0xc

    const/4 v11, 0x0

    const-string v7, "Expected 3 \'.\' separate fields - header, payload and signature respectively"

    .line 6
    invoke-static/range {v5 .. v11}, Llive/hms/video/error/ErrorFactory$b;->f(Llive/hms/video/error/ErrorFactory$b;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    .line 7
    :cond_1
    :try_start_0
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1, v3}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object p1

    const-string v0, "payloadBytes"

    .line 8
    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    const-string v2, "UTF_8"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, p1, v0}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 9
    sget-object p1, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {p1}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object p1

    const-class v0, Llive/hms/video/utils/d$a;

    invoke-virtual {p1, v2, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "GsonUtils.gson.fromJson(payloadStr, AuthToken::class.java)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Llive/hms/video/utils/d$a;
    :try_end_0
    .catch Lcom/google/gson/JsonSyntaxException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 10
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v2, "Error not parsing json"

    invoke-virtual {v0, v1, v2, p1}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 11
    sget-object v3, Llive/hms/video/error/ErrorFactory$b;->a:Llive/hms/video/error/ErrorFactory$b;

    .line 12
    sget-object v4, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    const-string p1, ""

    :cond_2
    move-object v5, p1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xc

    const/4 v9, 0x0

    .line 14
    invoke-static/range {v3 .. v9}, Llive/hms/video/error/ErrorFactory$b;->f(Llive/hms/video/error/ErrorFactory$b;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    .line 15
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v2, "Error parsing json"

    invoke-virtual {v0, v1, v2, p1}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    sget-object v3, Llive/hms/video/error/ErrorFactory$b;->a:Llive/hms/video/error/ErrorFactory$b;

    .line 17
    sget-object v4, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xc

    const/4 v9, 0x0

    const-string v5, "Token is missing room id"

    .line 18
    invoke-static/range {v3 .. v9}, Llive/hms/video/error/ErrorFactory$b;->f(Llive/hms/video/error/ErrorFactory$b;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    throw p1

    .line 19
    :cond_3
    sget-object v0, Llive/hms/video/error/ErrorFactory$b;->a:Llive/hms/video/error/ErrorFactory$b;

    .line 20
    sget-object v1, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    const-string v2, "Token cannot be an empty string"

    .line 21
    invoke-static/range {v0 .. v6}, Llive/hms/video/error/ErrorFactory$b;->f(Llive/hms/video/error/ErrorFactory$b;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    throw p1
.end method
