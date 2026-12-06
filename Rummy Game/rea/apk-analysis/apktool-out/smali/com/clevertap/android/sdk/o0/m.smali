.class public Lcom/clevertap/android/sdk/o0/m;
.super Lcom/clevertap/android/sdk/o0/d;
.source "ProductConfigResponse.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/o0/c;

.field private final b:Lcom/clevertap/android/sdk/n;

.field private final c:Lcom/clevertap/android/sdk/s;

.field private final d:Lcom/clevertap/android/sdk/d0;

.field private final e:Lcom/clevertap/android/sdk/r;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/m;->a:Lcom/clevertap/android/sdk/o0/c;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/m;->d:Lcom/clevertap/android/sdk/d0;

    .line 5
    iput-object p3, p0, Lcom/clevertap/android/sdk/o0/m;->c:Lcom/clevertap/android/sdk/s;

    .line 6
    iput-object p4, p0, Lcom/clevertap/android/sdk/o0/m;->e:Lcom/clevertap/android/sdk/r;

    return-void
.end method

.method private b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->c:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->E()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->y()V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->c:Lcom/clevertap/android/sdk/s;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/s;->Z(Z)V

    :cond_1
    return-void
.end method

.method private c(Lorg/json/JSONObject;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    const-string v0, "kv"

    .line 1
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->z(Lorg/json/JSONObject;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/m;->b()V

    :goto_0
    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Processing Product Config response..."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is configured to analytics only, not processing Product Config response"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    :cond_0
    if-nez p1, :cond_1

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/o0/m;->d:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string p3, "Product Config : Can\'t parse Product Config Response, JSON response object is null"

    invoke-virtual {p1, p2, p3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/m;->b()V

    return-void

    :cond_1
    const-string v0, "pc_notifs"

    .line 7
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Product Config : JSON object doesn\'t contain the Product Config key"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/m;->b()V

    .line 10
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    .line 11
    :cond_2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/m;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    .line 12
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Product Config : Processing Product Config response"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/clevertap/android/sdk/o0/m;->c(Lorg/json/JSONObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 14
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/m;->b()V

    .line 15
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/m;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/m;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Product Config : Failed to parse Product Config response"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/m;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void
.end method
