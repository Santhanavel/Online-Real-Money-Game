.class public Lcom/clevertap/android/sdk/o0/n;
.super Lcom/clevertap/android/sdk/o0/d;
.source "PushAmpResponse.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/d;

.field private final b:Lcom/clevertap/android/sdk/o0/c;

.field private final c:Lcom/clevertap/android/sdk/n;

.field private final d:Landroid/content/Context;

.field private final e:Lcom/clevertap/android/sdk/d0;

.field private final f:Lcom/clevertap/android/sdk/r;

.field private final g:Lcom/clevertap/android/sdk/db/a;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/o0/c;Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/db/a;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/n;->b:Lcom/clevertap/android/sdk/o0/c;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/n;->d:Landroid/content/Context;

    .line 4
    iput-object p3, p0, Lcom/clevertap/android/sdk/o0/n;->c:Lcom/clevertap/android/sdk/n;

    .line 5
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    .line 6
    iput-object p4, p0, Lcom/clevertap/android/sdk/o0/n;->g:Lcom/clevertap/android/sdk/db/a;

    .line 7
    iput-object p5, p0, Lcom/clevertap/android/sdk/o0/n;->a:Lcom/clevertap/android/sdk/d;

    .line 8
    iput-object p6, p0, Lcom/clevertap/android/sdk/o0/n;->f:Lcom/clevertap/android/sdk/r;

    return-void
.end method

.method private b(Lorg/json/JSONArray;)V
    .locals 8

    const-string v0, "wzrk_ttl"

    const/4 v1, 0x0

    .line 1
    :goto_0
    :try_start_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-ge v1, v2, :cond_4

    .line 2
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 3
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    .line 4
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 5
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v4

    invoke-virtual {v2, v0, v4, v5}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    .line 6
    :cond_0
    invoke-virtual {v3}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v4

    .line 7
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    .line 8
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    .line 9
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 10
    :cond_1
    invoke-virtual {v2}, Landroid/os/Bundle;->isEmpty()Z

    move-result v4
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v5, "wzrk_pid"

    if-nez v4, :cond_3

    :try_start_1
    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/n;->g:Lcom/clevertap/android/sdk/db/a;

    iget-object v6, p0, Lcom/clevertap/android/sdk/o0/n;->d:Landroid/content/Context;

    invoke-virtual {v4, v6}, Lcom/clevertap/android/sdk/db/a;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v4

    .line 11
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Lcom/clevertap/android/sdk/db/DBAdapter;->x(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3

    .line 12
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    const-string v4, "Creating Push Notification locally"

    invoke-virtual {v3, v4}, Lcom/clevertap/android/sdk/d0;->r(Ljava/lang/String;)V

    .line 13
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/n;->a:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/d;->j()Lcom/clevertap/android/sdk/pushnotification/amp/a;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 14
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/n;->a:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/d;->j()Lcom/clevertap/android/sdk/pushnotification/amp/a;

    move-result-object v3

    invoke-interface {v3, v2}, Lcom/clevertap/android/sdk/pushnotification/amp/a;->onPushAmpPayloadReceived(Landroid/os/Bundle;)V

    goto :goto_2

    .line 15
    :cond_2
    invoke-static {}, Lcom/clevertap/android/sdk/pushnotification/i;->d()Lcom/clevertap/android/sdk/l0/c;

    move-result-object v3

    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/n;->d:Landroid/content/Context;

    sget-object v5, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->FCM:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    .line 16
    invoke-virtual {v5}, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v4, v2, v5}, Lcom/clevertap/android/sdk/l0/c;->c(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;)Z

    goto :goto_2

    .line 17
    :cond_3
    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/n;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Push Notification already shown, ignoring local notification :"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 19
    invoke-virtual {v2, v4, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    .line 20
    :catch_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/n;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Error parsing push notification JSON"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 7

    const-string v0, "ack"

    const-string v1, "pf"

    const-string v2, "pushamp_notifs"

    .line 1
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/n;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/n;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is configured to analytics only, not processing push amp response"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/n;->b:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_5

    .line 5
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/n;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v4

    const-string v5, "Processing pushamp messages..."

    invoke-virtual {v3, v4, v5}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v3, "list"

    .line 7
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v3

    .line 8
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-lez v4, :cond_1

    .line 9
    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v5, p0, Lcom/clevertap/android/sdk/o0/n;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    const-string v6, "Handling Push payload locally"

    invoke-virtual {v4, v5, v6}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0, v3}, Lcom/clevertap/android/sdk/o0/n;->b(Lorg/json/JSONArray;)V

    .line 11
    :cond_1
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v3, :cond_2

    .line 12
    :try_start_1
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 13
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/n;->f:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/r;->i()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v3

    invoke-virtual {v3, p3, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->c0(Landroid/content/Context;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 14
    :try_start_2
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Error handling ping frequency in response : "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Lcom/clevertap/android/sdk/d0;->r(Ljava/lang/String;)V

    .line 16
    :cond_2
    :goto_0
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 17
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    .line 18
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Received ACK -"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/d0;->r(Ljava/lang/String;)V

    if-eqz v0, :cond_5

    .line 19
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/n;->g:Lcom/clevertap/android/sdk/db/a;

    invoke-virtual {v0, p3}, Lcom/clevertap/android/sdk/db/a;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/p0/a;->d(Lcom/clevertap/android/sdk/db/DBAdapter;)Lorg/json/JSONArray;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/String;

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v2

    new-array v2, v2, [Ljava/lang/String;

    .line 21
    :cond_3
    :goto_1
    array-length v3, v2

    if-ge v1, v3, :cond_4

    .line 22
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 23
    :cond_4
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/n;->e:Lcom/clevertap/android/sdk/d0;

    const-string v1, "Updating RTL values..."

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/d0;->r(Ljava/lang/String;)V

    .line 24
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/n;->g:Lcom/clevertap/android/sdk/db/a;

    invoke-virtual {v0, p3}, Lcom/clevertap/android/sdk/db/a;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v0

    invoke-virtual {v0, v2}, Lcom/clevertap/android/sdk/db/DBAdapter;->N([Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    :catchall_1
    :cond_5
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/n;->b:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void
.end method
