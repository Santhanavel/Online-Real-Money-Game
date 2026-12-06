.class public Lcom/clevertap/android/sdk/pushnotification/d;
.super Ljava/lang/Object;
.source "CoreNotificationRenderer.java"

# interfaces
.implements Lcom/clevertap/android/sdk/pushnotification/f;


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;Landroid/content/Context;Landroidx/core/app/i$e;Lcom/clevertap/android/sdk/n;I)Landroidx/core/app/i$e;
    .locals 9

    const-string v0, "wzrk_nms"

    const-string v1, "ico"

    .line 1
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "wzrk_bp"

    .line 2
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    const-string v4, "http"

    .line 3
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 4
    :try_start_0
    invoke-static {v2, v3, p2}, Lcom/clevertap/android/sdk/j0;->o(Ljava/lang/String;ZLandroid/content/Context;)Landroid/graphics/Bitmap;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 5
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 7
    new-instance v4, Landroidx/core/app/i$b;

    invoke-direct {v4}, Landroidx/core/app/i$b;-><init>()V

    .line 8
    invoke-virtual {v4, v0}, Landroidx/core/app/i$b;->k(Ljava/lang/CharSequence;)Landroidx/core/app/i$b;

    .line 9
    invoke-virtual {v4, v2}, Landroidx/core/app/i$b;->i(Landroid/graphics/Bitmap;)Landroidx/core/app/i$b;

    goto :goto_0

    .line 10
    :cond_0
    new-instance v4, Landroidx/core/app/i$b;

    invoke-direct {v4}, Landroidx/core/app/i$b;-><init>()V

    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/d;->a:Ljava/lang/String;

    .line 11
    invoke-virtual {v4, v0}, Landroidx/core/app/i$b;->k(Ljava/lang/CharSequence;)Landroidx/core/app/i$b;

    .line 12
    invoke-virtual {v4, v2}, Landroidx/core/app/i$b;->i(Landroid/graphics/Bitmap;)Landroidx/core/app/i$b;

    goto :goto_0

    .line 13
    :cond_1
    new-instance v0, Ljava/lang/Exception;

    const-string v2, "Failed to fetch big picture!"

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception v0

    .line 14
    new-instance v4, Landroidx/core/app/i$c;

    invoke-direct {v4}, Landroidx/core/app/i$c;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/d;->a:Ljava/lang/String;

    .line 15
    invoke-virtual {v4, v2}, Landroidx/core/app/i$c;->h(Ljava/lang/CharSequence;)Landroidx/core/app/i$c;

    .line 16
    invoke-virtual {p4}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    .line 17
    invoke-virtual {p4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    const-string v6, "Falling back to big text notification, couldn\'t fetch big picture"

    invoke-virtual {v2, v5, v6, v0}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    .line 18
    :cond_2
    new-instance v4, Landroidx/core/app/i$c;

    invoke-direct {v4}, Landroidx/core/app/i$c;-><init>()V

    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/d;->a:Ljava/lang/String;

    .line 19
    invoke-virtual {v4, v0}, Landroidx/core/app/i$c;->h(Ljava/lang/CharSequence;)Landroidx/core/app/i$c;

    .line 20
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    const/4 v5, 0x1

    if-lt v0, v2, :cond_3

    const/4 v3, 0x1

    :cond_3
    if-eqz v3, :cond_4

    const-string v0, "wzrk_st"

    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 22
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroidx/core/app/i$e;->S(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    :cond_4
    const-string v0, "wzrk_clr"

    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    .line 25
    invoke-virtual {p3, v0}, Landroidx/core/app/i$e;->n(I)Landroidx/core/app/i$e;

    .line 26
    invoke-virtual {p3, v5}, Landroidx/core/app/i$e;->o(Z)Landroidx/core/app/i$e;

    .line 27
    :cond_5
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/d;->b:Ljava/lang/String;

    invoke-virtual {p3, v0}, Landroidx/core/app/i$e;->r(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/d;->a:Ljava/lang/String;

    .line 28
    invoke-virtual {p3, v0}, Landroidx/core/app/i$e;->q(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 29
    invoke-static {p1, p2}, Lcom/clevertap/android/sdk/pushnotification/g;->b(Landroid/os/Bundle;Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroidx/core/app/i$e;->p(Landroid/app/PendingIntent;)Landroidx/core/app/i$e;

    .line 30
    invoke-virtual {p3, v5}, Landroidx/core/app/i$e;->i(Z)Landroidx/core/app/i$e;

    .line 31
    invoke-virtual {p3, v4}, Landroidx/core/app/i$e;->R(Landroidx/core/app/i$h;)Landroidx/core/app/i$e;

    iget v0, p0, Lcom/clevertap/android/sdk/pushnotification/d;->c:I

    .line 32
    invoke-virtual {p3, v0}, Landroidx/core/app/i$e;->N(I)Landroidx/core/app/i$e;

    .line 33
    invoke-static {v1, v5, p2}, Lcom/clevertap/android/sdk/j0;->o(Ljava/lang/String;ZLandroid/content/Context;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroidx/core/app/i$e;->C(Landroid/graphics/Bitmap;)Landroidx/core/app/i$e;

    const/4 v0, 0x0

    const-string v1, "wzrk_acts"

    .line 34
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 35
    :try_start_1
    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v8, v2

    goto :goto_1

    :catchall_1
    move-exception v1

    .line 36
    invoke-virtual {p4}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    .line 37
    invoke-virtual {p4}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p4

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "error parsing notification actions: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 39
    invoke-virtual {v2, p4, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    move-object v8, v0

    :goto_1
    move-object v3, p0

    move-object v4, p2

    move-object v5, p1

    move v6, p5

    move-object v7, p3

    .line 40
    invoke-interface/range {v3 .. v8}, Lcom/clevertap/android/sdk/pushnotification/f;->b(Landroid/content/Context;Landroid/os/Bundle;ILandroidx/core/app/i$e;Lorg/json/JSONArray;)Landroidx/core/app/i$e;

    return-object p3
.end method

.method public synthetic b(Landroid/content/Context;Landroid/os/Bundle;ILandroidx/core/app/i$e;Lorg/json/JSONArray;)Landroidx/core/app/i$e;
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/clevertap/android/sdk/pushnotification/e;->a(Lcom/clevertap/android/sdk/pushnotification/f;Landroid/content/Context;Landroid/os/Bundle;ILandroidx/core/app/i$e;Lorg/json/JSONArray;)Landroidx/core/app/i$e;

    move-result-object p1

    return-object p1
.end method

.method public c(ILandroid/content/Context;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/clevertap/android/sdk/pushnotification/d;->c:I

    return-void
.end method

.method public d(Landroid/os/Bundle;)Ljava/lang/Object;
    .locals 1

    const-string v0, "wzrk_ck"

    .line 1
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public e(Landroid/os/Bundle;Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    const-string v0, "nt"

    const-string v1, ""

    .line 1
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->name:Ljava/lang/String;

    :cond_0
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/d;->b:Ljava/lang/String;

    return-object p1
.end method

.method public f()Ljava/lang/String;
    .locals 1

    const-string v0, "ico"

    return-object v0
.end method

.method public g(Landroid/os/Bundle;)Ljava/lang/String;
    .locals 1

    const-string v0, "nm"

    .line 1
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/d;->a:Ljava/lang/String;

    return-object p1
.end method
