.class final Lcom/appsflyer/internal/cf$4;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/cf;->valueOf(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventParameterName:Lcom/appsflyer/internal/ab;

.field private synthetic AFKeystoreWrapper:Lcom/appsflyer/internal/cf;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/cf;Lcom/appsflyer/internal/ab;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/cf$4;->AFKeystoreWrapper:Lcom/appsflyer/internal/cf;

    iput-object p2, p0, Lcom/appsflyer/internal/cf$4;->AFInAppEventParameterName:Lcom/appsflyer/internal/ab;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/appsflyer/internal/ao;

    iget-object v1, p0, Lcom/appsflyer/internal/cf$4;->AFKeystoreWrapper:Lcom/appsflyer/internal/cf;

    iget-object v2, p0, Lcom/appsflyer/internal/cf$4;->AFInAppEventParameterName:Lcom/appsflyer/internal/ab;

    .line 2
    invoke-virtual {v2}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v2

    .line 3
    iput-boolean v2, v1, Lcom/appsflyer/internal/co;->AFLogger$LogLevel:Z

    .line 4
    invoke-direct {v0, v1}, Lcom/appsflyer/internal/ao;-><init>(Lcom/appsflyer/internal/co;)V

    invoke-virtual {v0}, Lcom/appsflyer/internal/ao;->AFInAppEventParameterName()Ljava/net/HttpURLConnection;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v1

    const/16 v2, 0xc8

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/appsflyer/internal/cf$4;->AFKeystoreWrapper:Lcom/appsflyer/internal/cf;

    invoke-static {v1}, Lcom/appsflyer/internal/cf;->AFKeystoreWrapper(Lcom/appsflyer/internal/cf;)V

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    return-void

    :catchall_0
    move-exception v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
