.class public Lcom/clevertap/android/sdk/o0/b;
.super Lcom/clevertap/android/sdk/o0/d;
.source "BaseResponse.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/o0/c;

.field private final b:Lcom/clevertap/android/sdk/n;

.field private final c:Lcom/clevertap/android/sdk/b0;

.field private final d:Lcom/clevertap/android/sdk/d0;

.field private final e:Lcom/clevertap/android/sdk/n0/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/n0/b;Lcom/clevertap/android/sdk/b0;Lcom/clevertap/android/sdk/o0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    iput-object p6, p0, Lcom/clevertap/android/sdk/o0/b;->a:Lcom/clevertap/android/sdk/o0/c;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/b;->b:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/b;->d:Lcom/clevertap/android/sdk/d0;

    .line 5
    iput-object p4, p0, Lcom/clevertap/android/sdk/o0/b;->e:Lcom/clevertap/android/sdk/n0/b;

    .line 6
    iput-object p5, p0, Lcom/clevertap/android/sdk/o0/b;->c:Lcom/clevertap/android/sdk/b0;

    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 3

    if-nez p2, :cond_0

    .line 1
    iget-object p1, p0, Lcom/clevertap/android/sdk/o0/b;->d:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/o0/b;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string p3, "Problem processing queue response, response is null"

    invoke-virtual {p1, p2, p3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 2
    :cond_0
    :try_start_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/o0/b;->d:Lcom/clevertap/android/sdk/d0;

    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/b;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Trying to process response: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/b;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    iget-object p2, p0, Lcom/clevertap/android/sdk/o0/b;->c:Lcom/clevertap/android/sdk/b0;

    invoke-virtual {p2, p3, p1}, Lcom/clevertap/android/sdk/b0;->W(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 6
    :try_start_2
    iget-object p2, p0, Lcom/clevertap/android/sdk/o0/b;->d:Lcom/clevertap/android/sdk/d0;

    iget-object p3, p0, Lcom/clevertap/android/sdk/o0/b;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    const-string v0, "Failed to sync local cache with upstream"

    invoke-virtual {p2, p3, v0, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p1

    .line 7
    iget-object p2, p0, Lcom/clevertap/android/sdk/o0/b;->e:Lcom/clevertap/android/sdk/n0/b;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n0/b;->v()V

    .line 8
    iget-object p2, p0, Lcom/clevertap/android/sdk/o0/b;->d:Lcom/clevertap/android/sdk/d0;

    iget-object p3, p0, Lcom/clevertap/android/sdk/o0/b;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    const-string v0, "Problem process send queue response"

    invoke-virtual {p2, p3, v0, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
