.class final Lcom/appsflyer/internal/ab$2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/appsflyer/internal/ab;->init(Ljava/lang/String;Lcom/appsflyer/AppsFlyerConversionListener;Landroid/content/Context;)Lcom/appsflyer/AppsFlyerLib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private synthetic valueOf:Lcom/appsflyer/internal/db;

.field private synthetic values:Lcom/appsflyer/internal/ab;


# direct methods
.method constructor <init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/db;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/appsflyer/internal/ab$2;->values:Lcom/appsflyer/internal/ab;

    iput-object p2, p0, Lcom/appsflyer/internal/ab$2;->valueOf:Lcom/appsflyer/internal/db;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/ab$2;->values:Lcom/appsflyer/internal/ab;

    invoke-static {v0}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/ab;)Landroid/app/Application;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const/4 v1, 0x0

    .line 2
    invoke-static {v0, v1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result v2

    const-string v3, "newGPReferrerSent"

    .line 3
    invoke-interface {v0, v3, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    .line 4
    iget-object v3, p0, Lcom/appsflyer/internal/ab$2;->valueOf:Lcom/appsflyer/internal/db;

    .line 5
    iget-object v3, v3, Lcom/appsflyer/internal/dc;->AFKeystoreWrapper:Lcom/appsflyer/internal/dc$d;

    .line 6
    sget-object v4, Lcom/appsflyer/internal/dc$d;->valueOf:Lcom/appsflyer/internal/dc$d;

    const/4 v5, 0x1

    if-ne v3, v4, :cond_0

    const/4 v1, 0x1

    :cond_0
    if-ne v2, v5, :cond_3

    if-nez v1, :cond_1

    if-eqz v0, :cond_3

    .line 7
    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab$2;->values:Lcom/appsflyer/internal/ab;

    new-instance v1, Lcom/appsflyer/internal/cp;

    invoke-direct {v1}, Lcom/appsflyer/internal/cp;-><init>()V

    iget-object v2, p0, Lcom/appsflyer/internal/ab$2;->values:Lcom/appsflyer/internal/ab;

    invoke-static {v2}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/ab;)Landroid/app/Application;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 8
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    check-cast v2, Landroid/app/Application;

    iput-object v2, v1, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 9
    :cond_2
    invoke-static {v0, v1}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V

    :cond_3
    return-void
.end method
