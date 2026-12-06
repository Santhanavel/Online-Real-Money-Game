.class public Lcom/clevertap/android/sdk/events/c;
.super Ljava/lang/Object;
.source "EventMediator.java"


# instance fields
.field private final a:Lcom/clevertap/android/sdk/s;

.field private final b:Lcom/clevertap/android/sdk/n;

.field private final c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/c;->c:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/clevertap/android/sdk/events/c;->b:Lcom/clevertap/android/sdk/n;

    .line 4
    iput-object p3, p0, Lcom/clevertap/android/sdk/events/c;->a:Lcom/clevertap/android/sdk/s;

    return-void
.end method

.method private a()Z
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    long-to-int v1, v0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/c;->c:Landroid/content/Context;

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/c;->b:Lcom/clevertap/android/sdk/n;

    const-string v3, "comms_mtd"

    const/4 v4, 0x0

    invoke-static {v0, v2, v3, v4}, Lcom/clevertap/android/sdk/g0;->d(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;I)I

    move-result v0

    sub-int/2addr v1, v0

    const v0, 0x15180

    if-ge v1, v0, :cond_0

    const/4 v4, 0x1

    :cond_0
    return v4
.end method


# virtual methods
.method public b(Lorg/json/JSONObject;I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/c;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->r()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const-string v0, "evtName"

    .line 2
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 3
    :try_start_0
    sget-object v2, Lcom/clevertap/android/sdk/q;->a:[Ljava/lang/String;

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_1

    return v1

    :catch_0
    nop

    :cond_1
    const/4 p1, 0x4

    if-ne p2, p1, :cond_2

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/events/c;->a:Lcom/clevertap/android/sdk/s;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/s;->w()Z

    move-result p1

    if-nez p1, :cond_2

    const/4 v1, 0x1

    :cond_2
    return v1
.end method

.method public c(Lorg/json/JSONObject;I)Z
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x7

    if-ne p2, v1, :cond_0

    return v0

    .line 1
    :cond_0
    iget-object p2, p0, Lcom/clevertap/android/sdk/events/c;->a:Lcom/clevertap/android/sdk/s;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/s;->y()Z

    move-result p2

    const/4 v1, 0x1

    if-eqz p2, :cond_2

    if-nez p1, :cond_1

    const-string p1, "null"

    goto :goto_0

    .line 2
    :cond_1
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    .line 3
    :goto_0
    iget-object p2, p0, Lcom/clevertap/android/sdk/events/c;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p2

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/c;->b:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Current user is opted out dropping event: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v0, p1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return v1

    .line 5
    :cond_2
    invoke-direct {p0}, Lcom/clevertap/android/sdk/events/c;->a()Z

    move-result p2

    if-eqz p2, :cond_3

    .line 6
    iget-object p2, p0, Lcom/clevertap/android/sdk/events/c;->b:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p2

    iget-object v0, p0, Lcom/clevertap/android/sdk/events/c;->b:Lcom/clevertap/android/sdk/n;

    .line 7
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "CleverTap is muted, dropping event - "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v0, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return v1

    :cond_3
    return v0
.end method
