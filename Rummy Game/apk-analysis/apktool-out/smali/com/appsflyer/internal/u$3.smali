.class final Lcom/appsflyer/internal/u$3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFKeystoreWrapper:Lcom/appsflyer/internal/u;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/u$3;->AFKeystoreWrapper:Lcom/appsflyer/internal/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/u$3;->AFKeystoreWrapper:Lcom/appsflyer/internal/u;

    iget-object v0, v0, Lcom/appsflyer/internal/u;->values:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/appsflyer/internal/u$3;->AFKeystoreWrapper:Lcom/appsflyer/internal/u;

    invoke-static {v1}, Lcom/appsflyer/internal/u;->AFInAppEventParameterName(Lcom/appsflyer/internal/u;)I

    move-result v1

    if-nez v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/appsflyer/internal/u$3;->AFKeystoreWrapper:Lcom/appsflyer/internal/u;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/appsflyer/internal/u;->valueOf(Lcom/appsflyer/internal/u;I)I

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/appsflyer/internal/u$3;->AFKeystoreWrapper:Lcom/appsflyer/internal/u;

    iget-object v1, v1, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object v2, p0, Lcom/appsflyer/internal/u$3;->AFKeystoreWrapper:Lcom/appsflyer/internal/u;

    iget-object v2, v2, Lcom/appsflyer/internal/u;->AFInAppEventParameterName:Ljava/lang/Runnable;

    const-wide/16 v3, 0x1f4

    iget-object v5, p0, Lcom/appsflyer/internal/u$3;->AFKeystoreWrapper:Lcom/appsflyer/internal/u;

    invoke-static {v5}, Lcom/appsflyer/internal/u;->AFInAppEventParameterName(Lcom/appsflyer/internal/u;)I

    move-result v5

    int-to-long v5, v5

    mul-long v5, v5, v3

    invoke-virtual {v1, v2, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 5
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
