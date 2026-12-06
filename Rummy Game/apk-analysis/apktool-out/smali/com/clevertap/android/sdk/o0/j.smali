.class public Lcom/clevertap/android/sdk/o0/j;
.super Lcom/clevertap/android/sdk/o0/d;
.source "InAppResponse.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/o0/c;

.field private final b:Lcom/clevertap/android/sdk/n;

.field private final c:Lcom/clevertap/android/sdk/r;

.field private final d:Z

.field private final e:Lcom/clevertap/android/sdk/d0;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/r;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/j;->a:Lcom/clevertap/android/sdk/o0/c;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    .line 5
    iput-object p3, p0, Lcom/clevertap/android/sdk/o0/j;->c:Lcom/clevertap/android/sdk/r;

    .line 6
    iput-boolean p4, p0, Lcom/clevertap/android/sdk/o0/j;->d:Z

    return-void
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/o0/j;)Lcom/clevertap/android/sdk/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/o0/j;->c:Lcom/clevertap/android/sdk/r;

    return-object p0
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 7

    const-string v0, "inApp"

    const-string v1, "inapp_notifs"

    const-string v2, "imp"

    const-string v3, "imc"

    .line 1
    :try_start_0
    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is configured to analytics only, not processing inapp messages"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    .line 4
    :cond_0
    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v5, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    const-string v6, "InApp: Processing response"

    invoke-virtual {v4, v5, v6}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_1

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "InApp: Response JSON object doesn\'t contain the inapp key, failing"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    .line 8
    :cond_1
    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    const/16 v5, 0xa

    if-eqz v4, :cond_2

    .line 9
    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v4, v4, Ljava/lang/Integer;

    if-eqz v4, :cond_2

    .line 10
    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v3

    goto :goto_0

    :cond_2
    const/16 v3, 0xa

    .line 11
    :goto_0
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v4, v4, Ljava/lang/Integer;

    if-eqz v4, :cond_3

    .line 12
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v5

    .line 13
    :cond_3
    iget-boolean v2, p0, Lcom/clevertap/android/sdk/o0/j;->d:Z

    if-nez v2, :cond_4

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/j;->c:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v2

    if-eqz v2, :cond_4

    const-string v2, "Updating InAppFC Limits"

    .line 14
    invoke-static {v2}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    .line 15
    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/j;->c:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v2

    invoke-virtual {v2, p3, v5, v3}, Lcom/clevertap/android/sdk/x;->w(Landroid/content/Context;II)V

    .line 16
    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/j;->c:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v2

    invoke-virtual {v2, p3, p1}, Lcom/clevertap/android/sdk/x;->u(Landroid/content/Context;Lorg/json/JSONObject;)V

    goto :goto_1

    .line 17
    :cond_4
    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v4, "controllerManager.getInAppFCManager() is NULL, not Updating InAppFC Limits"

    invoke-virtual {v2, v3, v4}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    :goto_1
    :try_start_1
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    :try_start_2
    invoke-static {p3}, Lcom/clevertap/android/sdk/g0;->g(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 20
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 21
    :try_start_3
    new-instance v3, Lorg/json/JSONArray;

    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    const-string v5, "[]"

    .line 22
    invoke-static {p3, v4, v0, v5}, Lcom/clevertap/android/sdk/g0;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    if-eqz v1, :cond_5

    .line 23
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-lez v4, :cond_5

    const/4 v4, 0x0

    .line 24
    :goto_2
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ge v4, v5, :cond_5

    .line 25
    :try_start_4
    invoke-virtual {v1, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v5

    .line 26
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_3

    :catch_0
    :try_start_5
    const-string v5, "InAppManager: Malformed inapp notification"

    .line 27
    invoke-static {v5}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    :goto_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    .line 28
    :cond_5
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-static {v1, v0}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 29
    invoke-virtual {v3}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v1

    .line 30
    invoke-interface {v2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 31
    invoke-static {v2}, Lcom/clevertap/android/sdk/g0;->l(Landroid/content/SharedPreferences$Editor;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    .line 32
    :try_start_6
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "InApp: Failed to parse the in-app notifications properly"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "InAppManager: Reason: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    :goto_4
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    const-string v1, "TAG_FEATURE_IN_APPS"

    .line 35
    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/task/b;->d(Ljava/lang/String;)Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    const-string v1, "InAppResponse#processResponse"

    .line 36
    new-instance v2, Lcom/clevertap/android/sdk/o0/j$a;

    invoke-direct {v2, p0, p3}, Lcom/clevertap/android/sdk/o0/j$a;-><init>(Lcom/clevertap/android/sdk/o0/j;Landroid/content/Context;)V

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    goto :goto_5

    .line 37
    :catch_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/j;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "InApp: In-app key didn\'t contain a valid JSON array"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    return-void

    :catchall_1
    move-exception v0

    const-string v1, "InAppManager: Failed to parse response"

    .line 39
    invoke-static {v1, v0}, Lcom/clevertap/android/sdk/d0;->q(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    :goto_5
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void
.end method
