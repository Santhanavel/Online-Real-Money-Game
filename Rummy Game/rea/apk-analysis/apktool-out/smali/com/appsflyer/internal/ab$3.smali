.class final Lcom/appsflyer/internal/ab$3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/ab;->performOnDeepLinking(Landroid/content/Intent;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventParameterName:Lcom/appsflyer/internal/ab;

.field private synthetic AFKeystoreWrapper:Landroid/content/Context;

.field private synthetic valueOf:Landroid/content/Intent;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/ab;Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/ab$3;->AFInAppEventParameterName:Lcom/appsflyer/internal/ab;

    iput-object p2, p0, Lcom/appsflyer/internal/ab$3;->AFKeystoreWrapper:Landroid/content/Context;

    iput-object p3, p0, Lcom/appsflyer/internal/ab$3;->valueOf:Landroid/content/Intent;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/ab$3;->AFInAppEventParameterName:Lcom/appsflyer/internal/ab;

    invoke-static {v0}, Lcom/appsflyer/internal/ab;->values(Lcom/appsflyer/internal/ab;)Lcom/appsflyer/internal/bc;

    move-result-object v0

    iget-object v1, p0, Lcom/appsflyer/internal/ab$3;->AFKeystoreWrapper:Landroid/content/Context;

    if-eqz v1, :cond_0

    .line 2
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 4
    :cond_0
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    iget-object v0, p0, Lcom/appsflyer/internal/ab$3;->valueOf:Landroid/content/Intent;

    iget-object v1, p0, Lcom/appsflyer/internal/ab$3;->AFKeystoreWrapper:Landroid/content/Context;

    iget-object v2, p0, Lcom/appsflyer/internal/ab$3;->AFInAppEventParameterName:Lcom/appsflyer/internal/ab;

    .line 5
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Lcom/appsflyer/internal/ab;)Lcom/appsflyer/internal/bc;

    move-result-object v2

    .line 6
    new-instance v3, Lcom/appsflyer/internal/at;

    .line 7
    iget-object v2, v2, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    .line 8
    iget-object v2, v2, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    if-eqz v2, :cond_3

    .line 9
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-direct {v3, v2}, Lcom/appsflyer/internal/at;-><init>(Landroid/content/SharedPreferences;)V

    .line 10
    invoke-static {v0}, Lcom/appsflyer/internal/i;->AFInAppEventType(Landroid/content/Intent;)Landroid/net/Uri;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    const/4 v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    const-string v4, "ddl_sent"

    .line 12
    invoke-interface {v3, v4}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2

    if-nez v2, :cond_2

    const/4 v0, 0x0

    const-string v1, "No direct deep link"

    .line 13
    invoke-static {v1, v0}, Lcom/appsflyer/internal/ao;->valueOf(Ljava/lang/String;Lcom/appsflyer/deeplink/DeepLinkResult$Error;)V

    return-void

    .line 14
    :cond_2
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v2

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v2, v3, v0, v1}, Lcom/appsflyer/internal/i;->AFKeystoreWrapper(Ljava/util/Map;Landroid/content/Intent;Landroid/content/Context;)V

    return-void

    .line 15
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Context must be set via setContext method before calling this dependency."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
