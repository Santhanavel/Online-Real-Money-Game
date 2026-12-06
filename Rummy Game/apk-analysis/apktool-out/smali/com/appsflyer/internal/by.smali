.class public final Lcom/appsflyer/internal/by;
.super Ljava/lang/Object;
.source ""


# instance fields
.field final AFInAppEventParameterName:Ljava/lang/Object;

.field AFInAppEventType:Lcom/appsflyer/internal/ak;

.field private final AFKeystoreWrapper:Lcom/appsflyer/internal/au;

.field private final AFLogger:Ljava/util/concurrent/Executor;

.field private final afErrorLog:Lcom/appsflyer/internal/ba;

.field private final afInfoLog:Lcom/appsflyer/internal/cb;

.field private final afRDLog:Lcom/appsflyer/internal/ce;

.field private final valueOf:Lcom/appsflyer/internal/bx;

.field private final values:Lcom/appsflyer/internal/cd;


# direct methods
.method public constructor <init>(Lcom/appsflyer/internal/bx;Lcom/appsflyer/internal/au;Lcom/appsflyer/internal/cd;Lcom/appsflyer/internal/cb;Lcom/appsflyer/internal/ba;Lcom/appsflyer/internal/ce;Ljava/util/concurrent/Executor;Lcom/appsflyer/internal/ad;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/by;->AFInAppEventParameterName:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Lcom/appsflyer/internal/by;->valueOf:Lcom/appsflyer/internal/bx;

    .line 4
    iput-object p2, p0, Lcom/appsflyer/internal/by;->AFKeystoreWrapper:Lcom/appsflyer/internal/au;

    .line 5
    iput-object p3, p0, Lcom/appsflyer/internal/by;->values:Lcom/appsflyer/internal/cd;

    .line 6
    iput-object p4, p0, Lcom/appsflyer/internal/by;->afInfoLog:Lcom/appsflyer/internal/cb;

    .line 7
    iput-object p5, p0, Lcom/appsflyer/internal/by;->afErrorLog:Lcom/appsflyer/internal/ba;

    .line 8
    iput-object p6, p0, Lcom/appsflyer/internal/by;->afRDLog:Lcom/appsflyer/internal/ce;

    .line 9
    iput-object p7, p0, Lcom/appsflyer/internal/by;->AFLogger:Ljava/util/concurrent/Executor;

    .line 10
    iget-object p1, p8, Lcom/appsflyer/internal/ad;->valueOf:Ljava/util/List;

    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final AFInAppEventParameterName()Lcom/appsflyer/internal/ak;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/by;->AFInAppEventParameterName:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/appsflyer/internal/by;->AFInAppEventType:Lcom/appsflyer/internal/ak;

    const/4 v2, 0x0

    .line 3
    iput-object v2, p0, Lcom/appsflyer/internal/by;->AFInAppEventType:Lcom/appsflyer/internal/ak;

    .line 4
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v1

    :catchall_0
    move-exception v1

    .line 5
    monitor-exit v0

    throw v1
.end method

.method public final valueOf(Lcom/appsflyer/internal/bz;)V
    .locals 9

    .line 1
    new-instance v8, Lcom/appsflyer/internal/bu;

    iget-object v1, p0, Lcom/appsflyer/internal/by;->valueOf:Lcom/appsflyer/internal/bx;

    iget-object v2, p0, Lcom/appsflyer/internal/by;->AFKeystoreWrapper:Lcom/appsflyer/internal/au;

    iget-object v3, p0, Lcom/appsflyer/internal/by;->values:Lcom/appsflyer/internal/cd;

    iget-object v4, p0, Lcom/appsflyer/internal/by;->afInfoLog:Lcom/appsflyer/internal/cb;

    iget-object v5, p0, Lcom/appsflyer/internal/by;->afErrorLog:Lcom/appsflyer/internal/ba;

    iget-object v6, p0, Lcom/appsflyer/internal/by;->afRDLog:Lcom/appsflyer/internal/ce;

    const-string v7, "v1"

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Lcom/appsflyer/internal/bu;-><init>(Lcom/appsflyer/internal/bx;Lcom/appsflyer/internal/au;Lcom/appsflyer/internal/cd;Lcom/appsflyer/internal/cb;Lcom/appsflyer/internal/ba;Lcom/appsflyer/internal/ce;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/by;->AFLogger:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/appsflyer/internal/by$4;

    invoke-direct {v1, p0, v8, p1}, Lcom/appsflyer/internal/by$4;-><init>(Lcom/appsflyer/internal/by;Lcom/appsflyer/internal/bu;Lcom/appsflyer/internal/bz;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
