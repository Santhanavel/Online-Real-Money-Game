.class final Lcom/appsflyer/internal/cd$2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lcom/appsflyer/internal/cg$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/cd;->valueOf()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventType:Lcom/appsflyer/internal/cd;

.field private synthetic values:J


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/cd;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/cd$2;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    iput-wide p2, p0, Lcom/appsflyer/internal/cd$2;->values:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final valueOf(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 3

    .line 12
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "unknown"

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/appsflyer/internal/cd$2;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 14
    iget-object v1, v1, Lcom/appsflyer/internal/cd;->AFInAppEventType:Ljava/util/Map;

    const-string v2, "error"

    .line 15
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    .line 16
    invoke-static {p1, p2, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;Z)V

    return-void
.end method

.method public final valueOf(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/cd$2;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 2
    iget-object v0, v0, Lcom/appsflyer/internal/cd;->AFInAppEventType:Ljava/util/Map;

    const-string v1, "signedData"

    .line 3
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object p1, p0, Lcom/appsflyer/internal/cd$2;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 5
    iget-object p1, p1, Lcom/appsflyer/internal/cd;->AFInAppEventType:Ljava/util/Map;

    const-string v0, "signature"

    .line 6
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iget-wide v0, p0, Lcom/appsflyer/internal/cd$2;->values:J

    sub-long/2addr p1, v0

    .line 8
    iget-object v0, p0, Lcom/appsflyer/internal/cd$2;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 9
    iget-object v0, v0, Lcom/appsflyer/internal/cd;->AFInAppEventType:Ljava/util/Map;

    .line 10
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "ttr"

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "Successfully retrieved Google LVL data."

    .line 11
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    return-void
.end method
