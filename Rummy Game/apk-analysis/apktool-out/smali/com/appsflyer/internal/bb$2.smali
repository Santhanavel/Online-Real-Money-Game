.class public final Lcom/appsflyer/internal/bb$2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/bb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventParameterName:Lcom/appsflyer/internal/bb;

.field private synthetic valueOf:Lcom/appsflyer/internal/bf;


# direct methods
.method public constructor <init>(Lcom/appsflyer/internal/bb;Lcom/appsflyer/internal/bf;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/bb$2;->AFInAppEventParameterName:Lcom/appsflyer/internal/bb;

    iput-object p2, p0, Lcom/appsflyer/internal/bb$2;->valueOf:Lcom/appsflyer/internal/bf;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bb$2;->AFInAppEventParameterName:Lcom/appsflyer/internal/bb;

    .line 2
    iget-object v0, v0, Lcom/appsflyer/internal/bb;->AFInAppEventType:Lcom/appsflyer/internal/bd;

    .line 3
    iget-object v1, p0, Lcom/appsflyer/internal/bb$2;->AFInAppEventParameterName:Lcom/appsflyer/internal/bb;

    .line 4
    iget-object v1, v1, Lcom/appsflyer/internal/bb;->AFKeystoreWrapper:Lcom/appsflyer/internal/aa;

    .line 5
    invoke-virtual {v0, v1}, Lcom/appsflyer/internal/bd;->AFInAppEventParameterName(Lcom/appsflyer/internal/aa;)Lcom/appsflyer/internal/bl;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/appsflyer/internal/bb$2;->valueOf:Lcom/appsflyer/internal/bf;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz v1, :cond_0

    .line 7
    :try_start_1
    iget-object v1, p0, Lcom/appsflyer/internal/bb$2;->AFInAppEventParameterName:Lcom/appsflyer/internal/bb;

    .line 8
    iget-object v1, v1, Lcom/appsflyer/internal/bb;->values:Lcom/appsflyer/internal/bi;

    .line 9
    invoke-virtual {v0}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1, v2}, Lcom/appsflyer/internal/bi;->AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 10
    new-instance v1, Lcom/appsflyer/internal/bl;

    iget v5, v0, Lcom/appsflyer/internal/bl;->AFInAppEventType:I

    iget-boolean v6, v0, Lcom/appsflyer/internal/bl;->valueOf:Z

    iget-object v7, v0, Lcom/appsflyer/internal/bl;->AFInAppEventParameterName:Ljava/util/Map;

    iget-object v8, v0, Lcom/appsflyer/internal/bl;->AFKeystoreWrapper:Lcom/appsflyer/internal/be;

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, Lcom/appsflyer/internal/bl;-><init>(Ljava/lang/Object;IZLjava/util/Map;Lcom/appsflyer/internal/be;)V

    .line 11
    iget-object v2, p0, Lcom/appsflyer/internal/bb$2;->valueOf:Lcom/appsflyer/internal/bf;

    invoke-interface {v2, v1}, Lcom/appsflyer/internal/bf;->AFInAppEventType(Lcom/appsflyer/internal/bl;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    return-void

    :catch_0
    move-exception v1

    .line 12
    :try_start_2
    iget-object v2, p0, Lcom/appsflyer/internal/bb$2;->valueOf:Lcom/appsflyer/internal/bf;

    new-instance v3, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4, v1, v0}, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/appsflyer/internal/bl;)V

    invoke-interface {v2, v3}, Lcom/appsflyer/internal/bf;->AFInAppEventParameterName(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    :cond_0
    return-void

    :catch_1
    move-exception v0

    .line 13
    iget-object v1, p0, Lcom/appsflyer/internal/bb$2;->valueOf:Lcom/appsflyer/internal/bf;

    if-eqz v1, :cond_1

    .line 14
    invoke-interface {v1, v0}, Lcom/appsflyer/internal/bf;->AFInAppEventParameterName(Ljava/lang/Throwable;)V

    :cond_1
    return-void
.end method
