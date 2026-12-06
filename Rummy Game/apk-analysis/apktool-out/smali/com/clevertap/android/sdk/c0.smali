.class Lcom/clevertap/android/sdk/c0;
.super Lcom/clevertap/android/sdk/e;
.source "LocationManager.java"


# instance fields
.field private a:I

.field private b:I

.field private final c:Lcom/clevertap/android/sdk/events/a;

.field private final d:Lcom/clevertap/android/sdk/n;

.field private final e:Landroid/content/Context;

.field private final f:Lcom/clevertap/android/sdk/s;

.field private final g:Lcom/clevertap/android/sdk/d0;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/events/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/e;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/clevertap/android/sdk/c0;->a:I

    .line 3
    iput v0, p0, Lcom/clevertap/android/sdk/c0;->b:I

    .line 4
    iput-object p1, p0, Lcom/clevertap/android/sdk/c0;->e:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Lcom/clevertap/android/sdk/c0;->d:Lcom/clevertap/android/sdk/n;

    .line 6
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/c0;->g:Lcom/clevertap/android/sdk/d0;

    .line 7
    iput-object p3, p0, Lcom/clevertap/android/sdk/c0;->f:Lcom/clevertap/android/sdk/s;

    .line 8
    iput-object p4, p0, Lcom/clevertap/android/sdk/c0;->c:Lcom/clevertap/android/sdk/events/a;

    return-void
.end method


# virtual methods
.method a(Landroid/location/Location;)Ljava/util/concurrent/Future;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/location/Location;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 1
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/c0;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1, p1}, Lcom/clevertap/android/sdk/s;->W(Landroid/location/Location;)V

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/c0;->g:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/c0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Location updated ("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v4, ", "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v5

    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v5, ")"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 4
    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v1, p0, Lcom/clevertap/android/sdk/c0;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->C()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {}, Lcom/clevertap/android/sdk/CleverTapAPI;->u0()Z

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    .line 6
    :cond_1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/c0;->b()I

    move-result v1

    .line 7
    iget-object v2, p0, Lcom/clevertap/android/sdk/c0;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->C()Z

    move-result v2

    const/4 v3, 0x2

    if-eqz v2, :cond_2

    iget v2, p0, Lcom/clevertap/android/sdk/c0;->b:I

    add-int/lit8 v2, v2, 0xa

    if-le v1, v2, :cond_2

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/c0;->c:Lcom/clevertap/android/sdk/events/a;

    iget-object v2, p0, Lcom/clevertap/android/sdk/c0;->e:Landroid/content/Context;

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v0, v2, v6, v3}, Lcom/clevertap/android/sdk/events/a;->f(Landroid/content/Context;Lorg/json/JSONObject;I)Ljava/util/concurrent/Future;

    move-result-object v0

    .line 9
    invoke-virtual {p0, v1}, Lcom/clevertap/android/sdk/c0;->d(I)V

    .line 10
    iget-object v1, p0, Lcom/clevertap/android/sdk/c0;->g:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/c0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Queuing location ping event for geofence location ("

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 13
    invoke-virtual {v1, v2, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 14
    :cond_2
    iget-object v2, p0, Lcom/clevertap/android/sdk/c0;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->C()Z

    move-result v2

    if-nez v2, :cond_3

    iget v2, p0, Lcom/clevertap/android/sdk/c0;->a:I

    add-int/lit8 v2, v2, 0xa

    if-le v1, v2, :cond_3

    .line 15
    iget-object v0, p0, Lcom/clevertap/android/sdk/c0;->c:Lcom/clevertap/android/sdk/events/a;

    iget-object v2, p0, Lcom/clevertap/android/sdk/c0;->e:Landroid/content/Context;

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v0, v2, v6, v3}, Lcom/clevertap/android/sdk/events/a;->f(Landroid/content/Context;Lorg/json/JSONObject;I)Ljava/util/concurrent/Future;

    move-result-object v0

    .line 16
    invoke-virtual {p0, v1}, Lcom/clevertap/android/sdk/c0;->c(I)V

    .line 17
    iget-object v1, p0, Lcom/clevertap/android/sdk/c0;->g:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/c0;->d:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Queuing location ping event for location ("

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 20
    invoke-virtual {v1, v2, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_0
    return-object v0
.end method

.method b()I
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    long-to-int v1, v0

    return v1
.end method

.method c(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/clevertap/android/sdk/c0;->a:I

    return-void
.end method

.method d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/clevertap/android/sdk/c0;->b:I

    return-void
.end method
