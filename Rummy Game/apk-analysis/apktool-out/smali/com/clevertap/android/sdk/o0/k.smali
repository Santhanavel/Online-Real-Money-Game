.class public Lcom/clevertap/android/sdk/o0/k;
.super Lcom/clevertap/android/sdk/o0/d;
.source "InboxResponse.java"


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Lcom/clevertap/android/sdk/d;

.field private final c:Lcom/clevertap/android/sdk/o0/c;

.field private final d:Lcom/clevertap/android/sdk/n;

.field private final e:Lcom/clevertap/android/sdk/d0;

.field private final f:Lcom/clevertap/android/sdk/r;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/k;->c:Lcom/clevertap/android/sdk/o0/c;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/k;->d:Lcom/clevertap/android/sdk/n;

    .line 4
    iput-object p4, p0, Lcom/clevertap/android/sdk/o0/k;->b:Lcom/clevertap/android/sdk/d;

    .line 5
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/k;->e:Lcom/clevertap/android/sdk/d0;

    .line 6
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/k;->a:Ljava/lang/Object;

    .line 7
    iput-object p5, p0, Lcom/clevertap/android/sdk/o0/k;->f:Lcom/clevertap/android/sdk/r;

    return-void
.end method

.method private b(Lorg/json/JSONArray;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->f:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    if-nez v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->f:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->j()V

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->f:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 5
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->f:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/clevertap/android/sdk/inbox/g;->p(Lorg/json/JSONArray;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p0, Lcom/clevertap/android/sdk/o0/k;->b:Lcom/clevertap/android/sdk/d;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/d;->b()V

    .line 7
    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is configured to analytics only, not processing inbox messages"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->c:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Inbox: Processing response"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "inbox_notifs"

    .line 5
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Inbox: Response JSON object doesn\'t contain the inbox key"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->c:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    .line 8
    :cond_1
    :try_start_0
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/clevertap/android/sdk/o0/k;->b(Lorg/json/JSONArray;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/k;->e:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/k;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "InboxResponse: Failed to parse response"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/k;->c:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void
.end method
