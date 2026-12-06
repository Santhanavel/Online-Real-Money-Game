.class public final Lcom/appsflyer/internal/dd;
.super Lcom/appsflyer/internal/dc;
.source ""


# instance fields
.field final AFInAppEventType:Landroid/content/pm/ProviderInfo;

.field private final afInfoLog:Lcom/appsflyer/internal/az;


# direct methods
.method public constructor <init>(Landroid/content/pm/ProviderInfo;Ljava/lang/Runnable;Lcom/appsflyer/internal/az;)V
    .locals 2

    .line 1
    iget-object v0, p1, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    const-string v1, "af_referrer"

    invoke-direct {p0, v1, v0, p2}, Lcom/appsflyer/internal/dc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 2
    iput-object p3, p0, Lcom/appsflyer/internal/dd;->afInfoLog:Lcom/appsflyer/internal/az;

    .line 3
    iput-object p1, p0, Lcom/appsflyer/internal/dd;->AFInAppEventType:Landroid/content/pm/ProviderInfo;

    return-void
.end method


# virtual methods
.method public final AFInAppEventType(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/appsflyer/internal/dd$4;

    invoke-direct {v0, p0, p1}, Lcom/appsflyer/internal/dd$4;-><init>(Lcom/appsflyer/internal/dd;Landroid/content/Context;)V

    .line 2
    iget-object p1, p0, Lcom/appsflyer/internal/dd;->afInfoLog:Lcom/appsflyer/internal/az;

    invoke-interface {p1}, Lcom/appsflyer/internal/az;->AFInAppEventType()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
