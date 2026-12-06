.class public final Lcom/appsflyer/internal/bt;
.super Lcom/appsflyer/internal/bv;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/appsflyer/internal/bt$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/appsflyer/internal/bv<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field private AFInAppEventParameterName:Ljava/lang/String;

.field public AFInAppEventType:Lcom/appsflyer/internal/bt$e;

.field private AFKeystoreWrapper:Ljava/lang/String;

.field private final afDebugLog:Z

.field private afInfoLog:Ljava/lang/String;

.field private final afRDLog:Ljava/util/UUID;

.field private final values:Lcom/appsflyer/internal/ba;


# direct methods
.method public constructor <init>(Lcom/appsflyer/internal/az;Ljava/util/UUID;Landroid/net/Uri;)V
    .locals 7

    .line 1
    sget-object v0, Lcom/appsflyer/internal/bo;->AFKeystoreWrapper:Lcom/appsflyer/internal/bo;

    const/4 v1, 0x1

    new-array v2, v1, [Lcom/appsflyer/internal/bo;

    sget-object v3, Lcom/appsflyer/internal/bo;->AFInAppEventParameterName:Lcom/appsflyer/internal/bo;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 3
    invoke-direct {p0, v0, v2, p1, v3}, Lcom/appsflyer/internal/bv;-><init>(Lcom/appsflyer/internal/bo;[Lcom/appsflyer/internal/bo;Lcom/appsflyer/internal/az;Ljava/lang/String;)V

    .line 4
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->AFInAppEventParameterName()Lcom/appsflyer/internal/ba;

    move-result-object p1

    iput-object p1, p0, Lcom/appsflyer/internal/bt;->values:Lcom/appsflyer/internal/ba;

    .line 5
    iput-object p2, p0, Lcom/appsflyer/internal/bt;->afRDLog:Ljava/util/UUID;

    .line 6
    invoke-virtual {p3}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_5

    invoke-virtual {p3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "onelink.me"

    const-string p2, "onelnk.com"

    const-string v0, "app.aflink.com"

    .line 7
    filled-new-array {p1, p2, v0}, [Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    const/4 v0, 0x0

    :goto_0
    const/4 v2, 0x3

    if-ge p2, v2, :cond_1

    aget-object v2, p1, p2

    .line 8
    invoke-virtual {p3}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v0, 0x1

    :cond_0
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    .line 9
    :cond_1
    sget-object p1, Lcom/appsflyer/internal/i;->valueOf:[Ljava/lang/String;

    if-eqz p1, :cond_4

    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Validate if link "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " belongs to custom domains: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p2, Lcom/appsflyer/internal/i;->valueOf:[Ljava/lang/String;

    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    .line 11
    sget-object p1, Lcom/appsflyer/internal/i;->valueOf:[Ljava/lang/String;

    array-length p2, p1

    const/4 v3, 0x0

    :goto_1
    if-ge v4, p2, :cond_3

    aget-object v5, p1, v4

    .line 12
    invoke-virtual {p3}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_2

    .line 13
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "Link matches custom domain: "

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const/4 v0, 0x1

    const/4 v3, 0x1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_3
    move v4, v3

    .line 14
    :cond_4
    invoke-virtual {p3}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object p1

    const-string p2, "/"

    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    if-eqz v0, :cond_5

    .line 15
    array-length p2, p1

    if-ne p2, v2, :cond_5

    .line 16
    aget-object p2, p1, v1

    iput-object p2, p0, Lcom/appsflyer/internal/bt;->AFKeystoreWrapper:Ljava/lang/String;

    const/4 p2, 0x2

    .line 17
    aget-object p1, p1, p2

    iput-object p1, p0, Lcom/appsflyer/internal/bt;->AFInAppEventParameterName:Ljava/lang/String;

    .line 18
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/appsflyer/internal/bt;->afInfoLog:Ljava/lang/String;

    .line 19
    :cond_5
    iput-boolean v4, p0, Lcom/appsflyer/internal/bt;->afDebugLog:Z

    return-void
.end method


# virtual methods
.method public final AFKeystoreWrapper()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/appsflyer/internal/bv;->AFKeystoreWrapper()V

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/bt;->AFInAppEventType:Lcom/appsflyer/internal/bt$e;

    if-eqz v0, :cond_5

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

    check-cast v1, Ljava/util/Map;

    invoke-interface {v0, v1}, Lcom/appsflyer/internal/bt$e;->AFInAppEventParameterName(Ljava/util/Map;)V

    return-void

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/appsflyer/internal/bq;->values()Ljava/lang/Throwable;

    move-result-object v1

    .line 6
    instance-of v2, v1, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    const-string v3, "Can\'t get OneLink data"

    if-eqz v2, :cond_3

    .line 7
    check-cast v1, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    invoke-virtual {v1}, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;->getRawResponse()Lcom/appsflyer/internal/bl;

    move-result-object v1

    invoke-virtual {v1}, Lcom/appsflyer/internal/bl;->isSuccessful()Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "Can\'t parse one link data"

    .line 8
    invoke-interface {v0, v1}, Lcom/appsflyer/internal/bt$e;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    .line 9
    :cond_1
    iget-object v1, p0, Lcom/appsflyer/internal/bt;->afInfoLog:Ljava/lang/String;

    if-eqz v1, :cond_2

    move-object v3, v1

    .line 10
    :cond_2
    invoke-interface {v0, v3}, Lcom/appsflyer/internal/bt$e;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    .line 11
    :cond_3
    iget-object v1, p0, Lcom/appsflyer/internal/bt;->afInfoLog:Ljava/lang/String;

    if-eqz v1, :cond_4

    move-object v3, v1

    .line 12
    :cond_4
    invoke-interface {v0, v3}, Lcom/appsflyer/internal/bt$e;->AFInAppEventType(Ljava/lang/String;)V

    :cond_5
    return-void
.end method

.method protected final AFLogger()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final afDebugLog()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/appsflyer/internal/bt;->afDebugLog:Z

    return v0
.end method

.method public final afInfoLog()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/bt;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/appsflyer/internal/bt;->AFInAppEventParameterName:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/appsflyer/internal/bt;->AFKeystoreWrapper:Ljava/lang/String;

    const-string v1, "app"

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method protected final afRDLog()Lcom/appsflyer/attribution/AppsFlyerRequestListener;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected final valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/bb;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/bt;->values:Lcom/appsflyer/internal/ba;

    iget-object v1, p0, Lcom/appsflyer/internal/bt;->AFKeystoreWrapper:Ljava/lang/String;

    iget-object v2, p0, Lcom/appsflyer/internal/bt;->AFInAppEventParameterName:Ljava/lang/String;

    iget-object v3, p0, Lcom/appsflyer/internal/bt;->afRDLog:Ljava/util/UUID;

    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/appsflyer/internal/ba;->valueOf(Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    return-object p1
.end method
