.class public final Lcom/appsflyer/internal/bn;
.super Lcom/appsflyer/internal/bv;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/appsflyer/internal/bv<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field private final AFInAppEventParameterName:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final AFInAppEventType:Lcom/appsflyer/internal/au;

.field private final AFKeystoreWrapper:Ljava/lang/String;

.field private final AFLogger:Ljava/util/UUID;

.field private final afInfoLog:Ljava/lang/String;

.field private final values:Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;


# direct methods
.method public constructor <init>(Lcom/appsflyer/internal/az;Ljava/util/UUID;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/appsflyer/internal/az;",
            "Ljava/util/UUID;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/appsflyer/internal/bo;->AFKeystoreWrapper:Lcom/appsflyer/internal/bo;

    const/4 v1, 0x1

    new-array v1, v1, [Lcom/appsflyer/internal/bo;

    sget-object v2, Lcom/appsflyer/internal/bo;->AFInAppEventParameterName:Lcom/appsflyer/internal/bo;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    .line 3
    invoke-direct {p0, v0, v1, p1, v2}, Lcom/appsflyer/internal/bv;-><init>(Lcom/appsflyer/internal/bo;[Lcom/appsflyer/internal/bo;Lcom/appsflyer/internal/az;Ljava/lang/String;)V

    .line 4
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object p1

    iput-object p1, p0, Lcom/appsflyer/internal/bn;->AFInAppEventType:Lcom/appsflyer/internal/au;

    .line 5
    iput-object p2, p0, Lcom/appsflyer/internal/bn;->AFLogger:Ljava/util/UUID;

    .line 6
    iput-object p3, p0, Lcom/appsflyer/internal/bn;->AFKeystoreWrapper:Ljava/lang/String;

    .line 7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1, p4}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object p1, p0, Lcom/appsflyer/internal/bn;->AFInAppEventParameterName:Ljava/util/Map;

    .line 8
    iput-object p6, p0, Lcom/appsflyer/internal/bn;->values:Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;

    .line 9
    iput-object p5, p0, Lcom/appsflyer/internal/bn;->afInfoLog:Ljava/lang/String;

    return-void
.end method

.method private afInfoLog()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v1, "onelinkDomain"

    invoke-virtual {v0, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/appsflyer/internal/bn;->AFInAppEventType:Lcom/appsflyer/internal/au;

    .line 3
    iget-object v1, v1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 4
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 6
    new-instance v2, Lcom/appsflyer/share/LinkGenerator;

    const-string v3, "af_app_invites"

    invoke-direct {v2, v3}, Lcom/appsflyer/share/LinkGenerator;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lcom/appsflyer/internal/bn;->AFKeystoreWrapper:Ljava/lang/String;

    .line 7
    invoke-virtual {v2, v3, v0, v1}, Lcom/appsflyer/share/LinkGenerator;->setBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/share/LinkGenerator;

    move-result-object v0

    const-string v2, "af_siteid"

    .line 8
    invoke-virtual {v0, v2, v1}, Lcom/appsflyer/share/LinkGenerator;->addParameter(Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/share/LinkGenerator;

    move-result-object v0

    iget-object v1, p0, Lcom/appsflyer/internal/bn;->AFInAppEventParameterName:Ljava/util/Map;

    .line 9
    invoke-virtual {v0, v1}, Lcom/appsflyer/share/LinkGenerator;->addParameters(Ljava/util/Map;)Lcom/appsflyer/share/LinkGenerator;

    move-result-object v0

    .line 10
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v0, v1}, Lcom/appsflyer/share/LinkGenerator;->setReferrerCustomerId(Ljava/lang/String;)Lcom/appsflyer/share/LinkGenerator;

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/appsflyer/share/LinkGenerator;->generateLink()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final AFKeystoreWrapper()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/appsflyer/internal/bv;->AFKeystoreWrapper()V

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/bn;->values:Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;

    if-eqz v0, :cond_3

    .line 3
    invoke-virtual {p0}, Lcom/appsflyer/internal/bq;->AFInAppEventType()Lcom/appsflyer/internal/bj;

    move-result-object v1

    sget-object v2, Lcom/appsflyer/internal/bj;->valueOf:Lcom/appsflyer/internal/bj;

    if-ne v1, v2, :cond_0

    invoke-virtual {p0}, Lcom/appsflyer/internal/bv;->afErrorLog()Lcom/appsflyer/internal/bl;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {p0}, Lcom/appsflyer/internal/bv;->afErrorLog()Lcom/appsflyer/internal/bl;

    move-result-object v1

    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 5
    invoke-interface {v0, v1}, Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;->onResponse(Ljava/lang/String;)V

    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/appsflyer/internal/bq;->values()Ljava/lang/Throwable;

    move-result-object v1

    .line 7
    instance-of v2, v1, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    if-eqz v2, :cond_2

    .line 8
    check-cast v1, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    invoke-virtual {v1}, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;->getRawResponse()Lcom/appsflyer/internal/bl;

    move-result-object v1

    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->isSuccessful()Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "Can\'t parse one link data"

    .line 9
    invoke-interface {v0, v1}, Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;->onResponseError(Ljava/lang/String;)V

    return-void

    .line 10
    :cond_1
    invoke-direct {p0}, Lcom/appsflyer/internal/bn;->afInfoLog()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;->onResponse(Ljava/lang/String;)V

    return-void

    .line 11
    :cond_2
    invoke-direct {p0}, Lcom/appsflyer/internal/bn;->afInfoLog()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/appsflyer/CreateOneLinkHttpTask$ResponseListener;->onResponse(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method protected final AFLogger()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method protected final afRDLog()Lcom/appsflyer/attribution/AppsFlyerRequestListener;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected final valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/bb;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/bv;->valueOf:Lcom/appsflyer/internal/ba;

    iget-object v1, p0, Lcom/appsflyer/internal/bn;->AFKeystoreWrapper:Ljava/lang/String;

    iget-object v2, p0, Lcom/appsflyer/internal/bn;->AFInAppEventParameterName:Ljava/util/Map;

    iget-object v3, p0, Lcom/appsflyer/internal/bn;->afInfoLog:Ljava/lang/String;

    iget-object v4, p0, Lcom/appsflyer/internal/bn;->AFLogger:Ljava/util/UUID;

    move-object v5, p1

    invoke-virtual/range {v0 .. v5}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    return-object p1
.end method
