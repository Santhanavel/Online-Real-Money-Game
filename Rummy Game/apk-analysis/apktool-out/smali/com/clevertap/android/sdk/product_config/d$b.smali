.class Lcom/clevertap/android/sdk/product_config/d$b;
.super Ljava/lang/Object;
.source "ProductConfigSettings.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/product_config/d;->y()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/product_config/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/product_config/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/product_config/d$b;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Boolean;
    .locals 5

    .line 1
    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    iget-object v1, p0, Lcom/clevertap/android/sdk/product_config/d$b;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/product_config/d;->b(Lcom/clevertap/android/sdk/product_config/d;)Ljava/util/Map;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    const-string v1, "fetch_min_interval_seconds"

    .line 2
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/product_config/d$b;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/product_config/d;->c(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/p0/b;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/product_config/d$b;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/product_config/d;->e()Ljava/lang/String;

    move-result-object v2

    const-string v3, "config_settings.json"

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4, v0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v1, v2, v3, v4}, Lcom/clevertap/android/sdk/p0/b;->d(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :catch_0
    move-exception v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    .line 6
    iget-object v1, p0, Lcom/clevertap/android/sdk/product_config/d$b;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/product_config/d$b;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v2}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-static {v2}, Lcom/clevertap/android/sdk/product_config/e;->a(Lcom/clevertap/android/sdk/n;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "UpdateConfigToFile failed: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 8
    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/product_config/d$b;->a()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
