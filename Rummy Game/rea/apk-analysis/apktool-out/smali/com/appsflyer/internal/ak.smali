.class public final Lcom/appsflyer/internal/ak;
.super Ljava/lang/Object;
.source ""


# instance fields
.field AFInAppEventParameterName:I

.field AFInAppEventType:Ljava/lang/String;

.field AFKeystoreWrapper:J

.field afErrorLog:Ljava/lang/Throwable;

.field afInfoLog:Lcom/appsflyer/internal/da;

.field valueOf:J

.field values:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JJILcom/appsflyer/internal/da;Ljava/lang/Throwable;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/appsflyer/internal/ak;->values:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/appsflyer/internal/ak;->AFInAppEventType:Ljava/lang/String;

    .line 5
    iput-wide p3, p0, Lcom/appsflyer/internal/ak;->valueOf:J

    .line 6
    iput-wide p5, p0, Lcom/appsflyer/internal/ak;->AFKeystoreWrapper:J

    .line 7
    iput p7, p0, Lcom/appsflyer/internal/ak;->AFInAppEventParameterName:I

    .line 8
    iput-object p8, p0, Lcom/appsflyer/internal/ak;->afInfoLog:Lcom/appsflyer/internal/da;

    .line 9
    iput-object p9, p0, Lcom/appsflyer/internal/ak;->afErrorLog:Ljava/lang/Throwable;

    return-void
.end method

.method public static valueOf(Ljava/util/Map;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "utf-8"

    .line 1
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 3
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 4
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 5
    :try_start_0
    invoke-static {v3, v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-static {v2, v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 7
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    .line 8
    invoke-static {v2}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    return-object v1
.end method
