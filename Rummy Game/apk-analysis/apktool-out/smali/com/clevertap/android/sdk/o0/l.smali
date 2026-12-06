.class public Lcom/clevertap/android/sdk/o0/l;
.super Lcom/clevertap/android/sdk/o0/d;
.source "MetadataResponse.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/o0/c;

.field private final b:Lcom/clevertap/android/sdk/n;

.field private final c:Lcom/clevertap/android/sdk/u;

.field private final d:Lcom/clevertap/android/sdk/d0;

.field private final e:Lcom/clevertap/android/sdk/n0/b;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/n0/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/l;->a:Lcom/clevertap/android/sdk/o0/c;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/l;->b:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/l;->d:Lcom/clevertap/android/sdk/d0;

    .line 5
    iput-object p3, p0, Lcom/clevertap/android/sdk/o0/l;->c:Lcom/clevertap/android/sdk/u;

    .line 6
    iput-object p4, p0, Lcom/clevertap/android/sdk/o0/l;->e:Lcom/clevertap/android/sdk/n0/b;

    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 7

    const-string v0, "_j"

    const-string v1, "_i"

    const-string v2, "g"

    .line 1
    :try_start_0
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 2
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 3
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/l;->c:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v3, v2}, Lcom/clevertap/android/sdk/u;->k(Ljava/lang/String;)V

    .line 4
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/l;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/l;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Got a new device ID: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v4, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    .line 5
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/l;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/l;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v4

    const-string v5, "Failed to update device ID!"

    invoke-virtual {v3, v4, v5, v2}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 7
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v1

    .line 8
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/l;->e:Lcom/clevertap/android/sdk/n0/b;

    invoke-virtual {v3, p3, v1, v2}, Lcom/clevertap/android/sdk/n0/b;->F(Landroid/content/Context;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 9
    :catchall_1
    :cond_1
    :try_start_2
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 10
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v0

    .line 11
    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/l;->e:Lcom/clevertap/android/sdk/n0/b;

    invoke-virtual {v2, p3, v0, v1}, Lcom/clevertap/android/sdk/n0/b;->G(Landroid/content/Context;J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 12
    :catchall_2
    :cond_2
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/l;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void
.end method
