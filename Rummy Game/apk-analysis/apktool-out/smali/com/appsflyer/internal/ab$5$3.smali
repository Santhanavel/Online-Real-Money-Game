.class final Lcom/appsflyer/internal/ab$5$3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/ab$5;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventType:Lcom/appsflyer/internal/ab$5;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/ab$5;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/ab$5$3;->AFInAppEventType:Lcom/appsflyer/internal/ab$5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/appsflyer/internal/cp;

    invoke-direct {v0}, Lcom/appsflyer/internal/cp;-><init>()V

    iget-object v1, p0, Lcom/appsflyer/internal/ab$5$3;->AFInAppEventType:Lcom/appsflyer/internal/ab$5;

    iget-object v1, v1, Lcom/appsflyer/internal/ab$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/ab;

    invoke-static {v1}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/ab;)Landroid/app/Application;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    check-cast v1, Landroid/app/Application;

    iput-object v1, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/appsflyer/internal/ab$5$3;->AFInAppEventType:Lcom/appsflyer/internal/ab$5;

    iget-object v1, v1, Lcom/appsflyer/internal/ab$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/ab;

    iget-object v2, p0, Lcom/appsflyer/internal/ab$5$3;->AFInAppEventType:Lcom/appsflyer/internal/ab$5;

    iget-object v2, v2, Lcom/appsflyer/internal/ab$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/ab;

    invoke-static {v2}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/ab;)Landroid/app/Application;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-static {v1, v0, v2}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;Landroid/content/SharedPreferences;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 4
    iget-object v1, p0, Lcom/appsflyer/internal/ab$5$3;->AFInAppEventType:Lcom/appsflyer/internal/ab$5;

    iget-object v1, v1, Lcom/appsflyer/internal/ab$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/ab;

    invoke-static {v1, v0}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    return-void

    :catchall_0
    move-exception v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
