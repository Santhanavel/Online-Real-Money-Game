.class public Lcom/clevertap/android/sdk/o0/g;
.super Lcom/clevertap/android/sdk/o0/d;
.source "DisplayUnitResponse.java"


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Lcom/clevertap/android/sdk/d;

.field private final c:Lcom/clevertap/android/sdk/o0/c;

.field private final d:Lcom/clevertap/android/sdk/n;

.field private final e:Lcom/clevertap/android/sdk/r;

.field private final f:Lcom/clevertap/android/sdk/d0;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->a:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/g;->c:Lcom/clevertap/android/sdk/o0/c;

    .line 4
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    .line 5
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    .line 6
    iput-object p3, p0, Lcom/clevertap/android/sdk/o0/g;->b:Lcom/clevertap/android/sdk/d;

    .line 7
    iput-object p4, p0, Lcom/clevertap/android/sdk/o0/g;->e:Lcom/clevertap/android/sdk/r;

    return-void
.end method

.method private b(Lorg/json/JSONArray;)V
    .locals 3

    if-eqz p1, :cond_2

    .line 1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/g;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v1

    if-nez v1, :cond_1

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/g;->e:Lcom/clevertap/android/sdk/r;

    new-instance v2, Lcom/clevertap/android/sdk/displayunits/a;

    invoke-direct {v2}, Lcom/clevertap/android/sdk/displayunits/a;-><init>()V

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/r;->k(Lcom/clevertap/android/sdk/displayunits/a;)V

    .line 5
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/displayunits/a;->d(Lorg/json/JSONArray;)Ljava/util/ArrayList;

    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->b:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/d;->m(Ljava/util/ArrayList;)V

    return-void

    :catchall_0
    move-exception p1

    .line 9
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    .line 10
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DisplayUnit : Can\'t parse Display Units, jsonArray is either empty or null"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Processing Display Unit items..."

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CleverTap instance is configured to analytics only, not processing Display Unit response"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->c:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    :cond_0
    if-nez p1, :cond_1

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string p3, "DisplayUnit : Can\'t parse Display Unit Response, JSON response object is null"

    invoke-virtual {p1, p2, p3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    const-string v0, "adUnit_notifs"

    .line 6
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DisplayUnit : JSON object doesn\'t contain the Display Units key"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->c:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void

    .line 9
    :cond_2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    .line 10
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DisplayUnit : Processing Display Unit response"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/clevertap/android/sdk/o0/g;->b(Lorg/json/JSONArray;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 12
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/g;->f:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/g;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DisplayUnit : Failed to parse response"

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/g;->c:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void
.end method
