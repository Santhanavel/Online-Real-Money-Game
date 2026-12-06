.class public Lcom/clevertap/android/sdk/db/b;
.super Lcom/clevertap/android/sdk/db/a;
.source "DBManager.java"


# instance fields
.field private a:Lcom/clevertap/android/sdk/db/DBAdapter;

.field private final b:Lcom/clevertap/android/sdk/j;

.field private final c:Lcom/clevertap/android/sdk/n;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/db/a;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/db/b;->b:Lcom/clevertap/android/sdk/j;

    return-void
.end method

.method private f(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v1, "comms_first_ts"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lcom/clevertap/android/sdk/g0;->o(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

.method private g(Landroid/content/Context;)V
    .locals 1

    const-string v0, "IJ"

    .line 1
    invoke-static {p1, v0}, Lcom/clevertap/android/sdk/g0;->h(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 2
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 3
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 4
    invoke-static {p1}, Lcom/clevertap/android/sdk/g0;->l(Landroid/content/SharedPreferences$Editor;)V

    return-void
.end method

.method private h(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v1, "comms_last_ts"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lcom/clevertap/android/sdk/g0;->o(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

.method private i(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/db/b;->g(Landroid/content/Context;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/db/b;->f(Landroid/content/Context;)V

    .line 3
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/db/b;->h(Landroid/content/Context;)V

    return-void
.end method

.method private m(Landroid/content/Context;Lorg/json/JSONObject;Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->b:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->a()Ljava/lang/Boolean;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/db/b;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object p1

    .line 3
    invoke-virtual {p1, p2, p3}, Lcom/clevertap/android/sdk/db/DBAdapter;->J(Lorg/json/JSONObject;Lcom/clevertap/android/sdk/db/DBAdapter$Table;)I

    move-result p1

    if-lez p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v1, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Queued event: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v1, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    .line 6
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Queued event to DB table "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, ": "

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 8
    invoke-virtual {p1, v1, p2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    :cond_0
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
.method public a(Landroid/content/Context;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->b:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->a()Ljava/lang/Boolean;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/db/b;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v1

    .line 3
    sget-object v2, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    .line 4
    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/db/DBAdapter;->H(Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    .line 5
    sget-object v2, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->PROFILE_EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    .line 6
    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/db/DBAdapter;->H(Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    .line 7
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/db/b;->i(Landroid/content/Context;)V

    .line 8
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public b(Landroid/content/Context;ILcom/clevertap/android/sdk/db/c;Lcom/clevertap/android/sdk/events/EventGroup;)Lcom/clevertap/android/sdk/db/c;
    .locals 2

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/events/EventGroup;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/events/EventGroup;

    if-ne p4, v0, :cond_0

    .line 2
    iget-object p4, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p4}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p4

    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Returning Queued Notification Viewed events"

    invoke-virtual {p4, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/clevertap/android/sdk/db/b;->j(Landroid/content/Context;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    iget-object p4, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p4}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p4

    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Returning Queued events"

    invoke-virtual {p4, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/clevertap/android/sdk/db/b;->l(Landroid/content/Context;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;

    move-result-object p1

    return-object p1
.end method

.method public c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->a:Lcom/clevertap/android/sdk/db/DBAdapter;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/db/DBAdapter;

    iget-object v1, p0, Lcom/clevertap/android/sdk/db/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-direct {v0, p1, v1}, Lcom/clevertap/android/sdk/db/DBAdapter;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/db/b;->a:Lcom/clevertap/android/sdk/db/DBAdapter;

    .line 3
    sget-object p1, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/db/DBAdapter;->u(Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/db/b;->a:Lcom/clevertap/android/sdk/db/DBAdapter;

    sget-object v0, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->PROFILE_EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-virtual {p1, v0}, Lcom/clevertap/android/sdk/db/DBAdapter;->u(Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/db/b;->a:Lcom/clevertap/android/sdk/db/DBAdapter;

    sget-object v0, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-virtual {p1, v0}, Lcom/clevertap/android/sdk/db/DBAdapter;->u(Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    .line 6
    iget-object p1, p0, Lcom/clevertap/android/sdk/db/b;->a:Lcom/clevertap/android/sdk/db/DBAdapter;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/db/DBAdapter;->s()V

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/db/b;->a:Lcom/clevertap/android/sdk/db/DBAdapter;

    return-object p1
.end method

.method public d(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 1

    const/4 v0, 0x3

    if-ne p3, v0, :cond_0

    .line 1
    sget-object p3, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->PROFILE_EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    goto :goto_0

    .line 2
    :cond_0
    sget-object p3, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    .line 3
    :goto_0
    invoke-direct {p0, p1, p2, p3}, Lcom/clevertap/android/sdk/db/b;->m(Landroid/content/Context;Lorg/json/JSONObject;Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    return-void
.end method

.method public e(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-direct {p0, p1, p2, v0}, Lcom/clevertap/android/sdk/db/b;->m(Landroid/content/Context;Lorg/json/JSONObject;Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    return-void
.end method

.method j(Landroid/content/Context;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-virtual {p0, p1, v0, p2, p3}, Lcom/clevertap/android/sdk/db/b;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/db/DBAdapter$Table;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;

    move-result-object p1

    return-object p1
.end method

.method k(Landroid/content/Context;Lcom/clevertap/android/sdk/db/DBAdapter$Table;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->b:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->a()Ljava/lang/Boolean;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/db/b;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object p1

    if-eqz p4, :cond_0

    .line 3
    invoke-virtual {p4}, Lcom/clevertap/android/sdk/db/c;->c()Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    move-result-object p2

    :cond_0
    if-eqz p4, :cond_1

    .line 4
    invoke-virtual {p4}, Lcom/clevertap/android/sdk/db/c;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p4}, Lcom/clevertap/android/sdk/db/c;->c()Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    move-result-object p4

    invoke-virtual {p1, v1, p4}, Lcom/clevertap/android/sdk/db/DBAdapter;->t(Ljava/lang/String;Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    .line 5
    :cond_1
    new-instance p4, Lcom/clevertap/android/sdk/db/c;

    invoke-direct {p4}, Lcom/clevertap/android/sdk/db/c;-><init>()V

    .line 6
    invoke-virtual {p4, p2}, Lcom/clevertap/android/sdk/db/c;->g(Lcom/clevertap/android/sdk/db/DBAdapter$Table;)V

    .line 7
    invoke-virtual {p1, p2, p3}, Lcom/clevertap/android/sdk/db/DBAdapter;->y(Lcom/clevertap/android/sdk/db/DBAdapter$Table;I)Lorg/json/JSONObject;

    move-result-object p1

    .line 8
    invoke-virtual {p0, p1, p4}, Lcom/clevertap/android/sdk/db/b;->n(Lorg/json/JSONObject;Lcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;

    .line 9
    monitor-exit v0

    return-object p4

    :catchall_0
    move-exception p1

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method l(Landroid/content/Context;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/db/b;->b:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->a()Ljava/lang/Boolean;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v1, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-virtual {p0, p1, v1, p2, p3}, Lcom/clevertap/android/sdk/db/b;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/db/DBAdapter$Table;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;

    move-result-object p3

    .line 3
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/db/c;->d()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/db/c;->c()Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    move-result-object v1

    sget-object v3, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-virtual {v1, v3}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    sget-object p3, Lcom/clevertap/android/sdk/db/DBAdapter$Table;->PROFILE_EVENTS:Lcom/clevertap/android/sdk/db/DBAdapter$Table;

    invoke-virtual {p0, p1, p3, p2, v2}, Lcom/clevertap/android/sdk/db/b;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/db/DBAdapter$Table;ILcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;

    move-result-object p3

    .line 5
    :cond_0
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/db/c;->d()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, p3

    :goto_0
    monitor-exit v0

    return-object v2

    :catchall_0
    move-exception p1

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method n(Lorg/json/JSONObject;Lcom/clevertap/android/sdk/db/c;)Lcom/clevertap/android/sdk/db/c;
    .locals 2

    if-nez p1, :cond_0

    return-object p2

    .line 1
    :cond_0
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 4
    invoke-virtual {p2, v0}, Lcom/clevertap/android/sdk/db/c;->f(Ljava/lang/String;)V

    .line 5
    :try_start_0
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/clevertap/android/sdk/db/c;->e(Lorg/json/JSONArray;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p2, p1}, Lcom/clevertap/android/sdk/db/c;->f(Ljava/lang/String;)V

    .line 7
    invoke-virtual {p2, p1}, Lcom/clevertap/android/sdk/db/c;->e(Lorg/json/JSONArray;)V

    :cond_1
    :goto_0
    return-object p2
.end method
