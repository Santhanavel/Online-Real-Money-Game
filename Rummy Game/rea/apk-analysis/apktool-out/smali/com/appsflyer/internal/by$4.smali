.class final Lcom/appsflyer/internal/by$4;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/by;->valueOf(Lcom/appsflyer/internal/bz;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventType:Lcom/appsflyer/internal/by;

.field private synthetic AFKeystoreWrapper:Lcom/appsflyer/internal/bz;

.field private synthetic valueOf:Lcom/appsflyer/internal/bu;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/by;Lcom/appsflyer/internal/bu;Lcom/appsflyer/internal/bz;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/by$4;->AFInAppEventType:Lcom/appsflyer/internal/by;

    iput-object p2, p0, Lcom/appsflyer/internal/by$4;->valueOf:Lcom/appsflyer/internal/bu;

    iput-object p3, p0, Lcom/appsflyer/internal/by$4;->AFKeystoreWrapper:Lcom/appsflyer/internal/bz;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/by$4;->valueOf:Lcom/appsflyer/internal/bu;

    invoke-virtual {v0}, Lcom/appsflyer/internal/bq;->valueOf()Lcom/appsflyer/internal/bj;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/by$4;->valueOf:Lcom/appsflyer/internal/bu;

    .line 3
    iget-object v1, v0, Lcom/appsflyer/internal/bu;->values:Lcom/appsflyer/internal/ca;

    .line 4
    sget-object v2, Lcom/appsflyer/internal/ca;->valueOf:Lcom/appsflyer/internal/ca;

    if-eq v1, v2, :cond_0

    .line 5
    iget-object v2, p0, Lcom/appsflyer/internal/by$4;->AFInAppEventType:Lcom/appsflyer/internal/by;

    .line 6
    iget-object v0, v0, Lcom/appsflyer/internal/bu;->valueOf:Lcom/appsflyer/internal/ak;

    .line 7
    iget-object v3, v2, Lcom/appsflyer/internal/by;->AFInAppEventParameterName:Ljava/lang/Object;

    monitor-enter v3

    .line 8
    :try_start_1
    iput-object v0, v2, Lcom/appsflyer/internal/by;->AFInAppEventType:Lcom/appsflyer/internal/ak;

    .line 9
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_0
    :goto_0
    if-nez v1, :cond_1

    const-string v0, "CFG: update RC returned null result, something went wrong!"

    .line 10
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    .line 11
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    .line 12
    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/by$4;->AFInAppEventType:Lcom/appsflyer/internal/by;

    .line 13
    iget-object v0, v0, Lcom/appsflyer/internal/by;->AFInAppEventParameterName:Ljava/lang/Object;

    monitor-enter v0

    .line 14
    monitor-exit v0

    return-void

    .line 15
    :catch_0
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    .line 16
    iget-object v0, p0, Lcom/appsflyer/internal/by$4;->AFInAppEventType:Lcom/appsflyer/internal/by;

    iget-object v1, p0, Lcom/appsflyer/internal/by$4;->valueOf:Lcom/appsflyer/internal/bu;

    .line 17
    iget-object v1, v1, Lcom/appsflyer/internal/bu;->valueOf:Lcom/appsflyer/internal/ak;

    .line 18
    iget-object v2, v0, Lcom/appsflyer/internal/by;->AFInAppEventParameterName:Ljava/lang/Object;

    monitor-enter v2

    .line 19
    :try_start_2
    iput-object v1, v0, Lcom/appsflyer/internal/by;->AFInAppEventType:Lcom/appsflyer/internal/ak;

    .line 20
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 21
    iget-object v0, p0, Lcom/appsflyer/internal/by$4;->AFInAppEventType:Lcom/appsflyer/internal/by;

    .line 22
    iget-object v0, v0, Lcom/appsflyer/internal/by;->AFInAppEventParameterName:Ljava/lang/Object;

    monitor-enter v0

    .line 23
    monitor-exit v0

    return-void

    :catchall_1
    move-exception v0

    .line 24
    monitor-exit v2

    throw v0
.end method
