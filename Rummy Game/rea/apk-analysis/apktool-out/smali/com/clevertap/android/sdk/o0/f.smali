.class public Lcom/clevertap/android/sdk/o0/f;
.super Lcom/clevertap/android/sdk/o0/d;
.source "ConsoleResponse.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/o0/c;

.field private final b:Lcom/clevertap/android/sdk/n;

.field private final c:Lcom/clevertap/android/sdk/d0;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/o0/d;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/f;->a:Lcom/clevertap/android/sdk/o0/c;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/f;->b:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/f;->c:Lcom/clevertap/android/sdk/d0;

    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    .locals 6

    const-string v0, "dbg_lvl"

    const-string v1, "console"

    .line 1
    :try_start_0
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 2
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/json/JSONArray;

    .line 3
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-lez v2, :cond_0

    const/4 v2, 0x0

    .line 4
    :goto_0
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v3

    if-ge v2, v3, :cond_0

    .line 5
    iget-object v3, p0, Lcom/clevertap/android/sdk/o0/f;->c:Lcom/clevertap/android/sdk/d0;

    iget-object v4, p0, Lcom/clevertap/android/sdk/o0/f;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 6
    :catchall_0
    :cond_0
    :try_start_1
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 7
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    if-ltz v0, :cond_1

    .line 8
    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->k1(I)V

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/f;->c:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/o0/f;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Set debug level to "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " for this session (set by upstream)"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 10
    :catchall_1
    :cond_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/f;->a:Lcom/clevertap/android/sdk/o0/c;

    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    return-void
.end method
