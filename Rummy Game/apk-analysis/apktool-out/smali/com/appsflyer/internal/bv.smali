.class public abstract Lcom/appsflyer/internal/bv;
.super Lcom/appsflyer/internal/bq;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Result:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/appsflyer/internal/bq<",
        "Lcom/appsflyer/internal/bl<",
        "TResult;>;>;"
    }
.end annotation


# instance fields
.field private AFInAppEventParameterName:Lcom/appsflyer/internal/o;

.field private AFInAppEventType:Lcom/appsflyer/internal/cd;

.field private AFKeystoreWrapper:Lcom/appsflyer/internal/aj;

.field private AFLogger:Ljava/lang/String;

.field protected final valueOf:Lcom/appsflyer/internal/ba;

.field private values:Lcom/appsflyer/internal/bl;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/appsflyer/internal/bl<",
            "TResult;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/appsflyer/internal/bo;[Lcom/appsflyer/internal/bo;Lcom/appsflyer/internal/az;Ljava/lang/String;)V
    .locals 8

    .line 6
    invoke-interface {p3}, Lcom/appsflyer/internal/az;->AFInAppEventParameterName()Lcom/appsflyer/internal/ba;

    move-result-object v3

    .line 7
    invoke-interface {p3}, Lcom/appsflyer/internal/az;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v4

    .line 8
    invoke-interface {p3}, Lcom/appsflyer/internal/az;->afErrorLog()Lcom/appsflyer/internal/aj;

    move-result-object v5

    .line 9
    invoke-interface {p3}, Lcom/appsflyer/internal/az;->init()Lcom/appsflyer/internal/o;

    move-result-object v6

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v7, p4

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/appsflyer/internal/bv;-><init>(Lcom/appsflyer/internal/bo;[Lcom/appsflyer/internal/bo;Lcom/appsflyer/internal/ba;Lcom/appsflyer/internal/cd;Lcom/appsflyer/internal/aj;Lcom/appsflyer/internal/o;Ljava/lang/String;)V

    return-void
.end method

.method private constructor <init>(Lcom/appsflyer/internal/bo;[Lcom/appsflyer/internal/bo;Lcom/appsflyer/internal/ba;Lcom/appsflyer/internal/cd;Lcom/appsflyer/internal/aj;Lcom/appsflyer/internal/o;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p7}, Lcom/appsflyer/internal/bq;-><init>(Lcom/appsflyer/internal/bo;[Lcom/appsflyer/internal/bo;Ljava/lang/String;)V

    .line 2
    iput-object p3, p0, Lcom/appsflyer/internal/bv;->valueOf:Lcom/appsflyer/internal/ba;

    .line 3
    iput-object p4, p0, Lcom/appsflyer/internal/bv;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 4
    iput-object p5, p0, Lcom/appsflyer/internal/bv;->AFKeystoreWrapper:Lcom/appsflyer/internal/aj;

    .line 5
    iput-object p6, p0, Lcom/appsflyer/internal/bv;->AFInAppEventParameterName:Lcom/appsflyer/internal/o;

    return-void
.end method

.method private afInfoLog()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/appsflyer/internal/bq;->values()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Lcom/appsflyer/internal/bp;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/appsflyer/internal/bq;->AFInAppEventType()Lcom/appsflyer/internal/bj;

    move-result-object v0

    sget-object v2, Lcom/appsflyer/internal/bj;->values:Lcom/appsflyer/internal/bj;

    const/4 v3, 0x1

    if-ne v0, v2, :cond_1

    return v3

    .line 3
    :cond_1
    invoke-virtual {p0}, Lcom/appsflyer/internal/bq;->values()Ljava/lang/Throwable;

    move-result-object v0

    .line 4
    instance-of v2, v0, Ljava/io/IOException;

    if-eqz v2, :cond_2

    instance-of v0, v0, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    if-nez v0, :cond_2

    return v3

    :cond_2
    return v1
.end method


# virtual methods
.method public final AFInAppEventParameterName()Lcom/appsflyer/internal/bj;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/appsflyer/internal/bv;->AFLogger()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/appsflyer/internal/bv;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    invoke-virtual {v0}, Lcom/appsflyer/internal/cd;->AFInAppEventParameterName()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Lcom/appsflyer/internal/bp;

    invoke-direct {v0}, Lcom/appsflyer/internal/bp;-><init>()V

    throw v0

    .line 3
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/appsflyer/internal/bv;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 4
    iget-object v0, v0, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    if-eqz v0, :cond_6

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_2

    .line 6
    :cond_2
    invoke-virtual {p0, v0}, Lcom/appsflyer/internal/bv;->valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/bb;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/appsflyer/internal/bb;->AFInAppEventParameterName()Lcom/appsflyer/internal/bl;

    move-result-object v1

    .line 8
    iput-object v1, p0, Lcom/appsflyer/internal/bv;->values:Lcom/appsflyer/internal/bl;

    .line 9
    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    .line 10
    iget-object v3, p0, Lcom/appsflyer/internal/bv;->AFKeystoreWrapper:Lcom/appsflyer/internal/aj;

    .line 11
    iget-object v0, v0, Lcom/appsflyer/internal/bb;->AFKeystoreWrapper:Lcom/appsflyer/internal/aa;

    .line 12
    iget-object v0, v0, Lcom/appsflyer/internal/aa;->AFKeystoreWrapper:Ljava/lang/String;

    .line 13
    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->getStatusCode()I

    move-result v4

    invoke-virtual {v3, v0, v4, v2}, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper(Ljava/lang/String;ILjava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Lcom/appsflyer/internal/bv;->afRDLog()Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 15
    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->isSuccessful()Z

    move-result v2

    if-eqz v2, :cond_3

    .line 16
    invoke-interface {v0}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onSuccess()V

    goto :goto_1

    .line 17
    :cond_3
    sget v2, Lcom/appsflyer/attribution/RequestError;->RESPONSE_CODE_FAILURE:I

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lcom/appsflyer/internal/av;->valueOf:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->getStatusCode()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 19
    invoke-interface {v0, v2, v3}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    .line 20
    :cond_4
    :goto_1
    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->isSuccessful()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 21
    sget-object v0, Lcom/appsflyer/internal/bj;->valueOf:Lcom/appsflyer/internal/bj;

    return-object v0

    .line 22
    :cond_5
    sget-object v0, Lcom/appsflyer/internal/bj;->AFInAppEventParameterName:Lcom/appsflyer/internal/bj;

    return-object v0

    .line 23
    :cond_6
    :goto_2
    invoke-virtual {p0}, Lcom/appsflyer/internal/bv;->afRDLog()Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 24
    sget v1, Lcom/appsflyer/attribution/RequestError;->NO_DEV_KEY:I

    sget-object v2, Lcom/appsflyer/internal/av;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    .line 25
    :cond_7
    new-instance v0, Lcom/appsflyer/internal/br;

    invoke-direct {v0}, Lcom/appsflyer/internal/br;-><init>()V

    throw v0
.end method

.method public final AFInAppEventParameterName(Ljava/lang/Throwable;)V
    .locals 2

    .line 26
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Error while sending request to server: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    invoke-virtual {p0}, Lcom/appsflyer/internal/bv;->afRDLog()Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    .line 29
    sget v1, Lcom/appsflyer/attribution/RequestError;->NETWORK_FAILURE:I

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, ""

    :goto_0
    invoke-interface {v0, v1, p1}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    :cond_1
    return-void
.end method

.method public AFKeystoreWrapper()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/appsflyer/internal/bq;->AFInAppEventType()Lcom/appsflyer/internal/bj;

    move-result-object v0

    sget-object v1, Lcom/appsflyer/internal/bj;->valueOf:Lcom/appsflyer/internal/bj;

    if-ne v0, v1, :cond_1

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/bv;->AFLogger:Ljava/lang/String;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/appsflyer/internal/bv;->AFInAppEventParameterName:Lcom/appsflyer/internal/o;

    invoke-virtual {v1, v0}, Lcom/appsflyer/internal/o;->AFInAppEventParameterName(Ljava/lang/String;)Z

    :cond_0
    return-void

    .line 4
    :cond_1
    invoke-direct {p0}, Lcom/appsflyer/internal/bv;->afInfoLog()Z

    move-result v0

    if-nez v0, :cond_2

    .line 5
    iget-object v0, p0, Lcom/appsflyer/internal/bv;->AFLogger:Ljava/lang/String;

    if-eqz v0, :cond_2

    .line 6
    iget-object v1, p0, Lcom/appsflyer/internal/bv;->AFInAppEventParameterName:Lcom/appsflyer/internal/o;

    invoke-virtual {v1, v0}, Lcom/appsflyer/internal/o;->AFInAppEventParameterName(Ljava/lang/String;)Z

    :cond_2
    return-void
.end method

.method protected AFLogger()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final afErrorLog()Lcom/appsflyer/internal/bl;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/appsflyer/internal/bl<",
            "TResult;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/bv;->values:Lcom/appsflyer/internal/bl;

    return-object v0
.end method

.method protected abstract afRDLog()Lcom/appsflyer/attribution/AppsFlyerRequestListener;
.end method

.method protected abstract valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/bb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/appsflyer/internal/bb<",
            "TResult;>;"
        }
    .end annotation
.end method
