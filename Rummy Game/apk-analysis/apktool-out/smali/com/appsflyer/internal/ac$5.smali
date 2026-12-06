.class final Lcom/appsflyer/internal/ac$5;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/ac;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic AFInAppEventType:Landroid/content/Context;

.field private synthetic AFKeystoreWrapper:Lcom/appsflyer/internal/ac;

.field private synthetic values:Ljava/util/Map;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/ac;Ljava/util/Map;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/ac$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/ac;

    iput-object p2, p0, Lcom/appsflyer/internal/ac$5;->values:Ljava/util/Map;

    iput-object p3, p0, Lcom/appsflyer/internal/ac$5;->AFInAppEventType:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/ac$5;->AFKeystoreWrapper:Lcom/appsflyer/internal/ac;

    iget-object v1, p0, Lcom/appsflyer/internal/ac$5;->values:Ljava/util/Map;

    invoke-static {v0}, Lcom/appsflyer/internal/ac;->valueOf(Lcom/appsflyer/internal/ac;)Ljava/util/Map;

    move-result-object v2

    iget-object v3, p0, Lcom/appsflyer/internal/ac$5;->AFInAppEventType:Landroid/content/Context;

    invoke-static {v0, v1, v2, v3}, Lcom/appsflyer/internal/ac;->AFKeystoreWrapper(Lcom/appsflyer/internal/ac;Ljava/util/Map;Ljava/util/Map;Landroid/content/Context;)V

    return-void
.end method
