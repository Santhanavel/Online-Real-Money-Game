.class public Lcom/clevertap/android/sdk/inapp/InAppController;
.super Ljava/lang/Object;
.source "InAppController.java"

# interfaces
.implements Lcom/clevertap/android/sdk/inapp/u$c;
.implements Lcom/clevertap/android/sdk/inapp/y;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;,
        Lcom/clevertap/android/sdk/inapp/InAppController$i;
    }
.end annotation


# static fields
.field private static k:Lcom/clevertap/android/sdk/inapp/u;

.field private static final l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/clevertap/android/sdk/inapp/u;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Lcom/clevertap/android/sdk/AnalyticsManager;

.field private final b:Lcom/clevertap/android/sdk/d;

.field private final c:Lcom/clevertap/android/sdk/n;

.field private final d:Landroid/content/Context;

.field private final e:Lcom/clevertap/android/sdk/r;

.field private final f:Lcom/clevertap/android/sdk/s;

.field private g:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

.field private h:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Lcom/clevertap/android/sdk/d0;

.field private final j:Lcom/clevertap/android/sdk/task/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-static {v0}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/clevertap/android/sdk/inapp/InAppController;->l:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/task/e;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/AnalyticsManager;Lcom/clevertap/android/sdk/s;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->h:Ljava/util/HashSet;

    .line 3
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->d:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    .line 5
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    .line 6
    iput-object p3, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->j:Lcom/clevertap/android/sdk/task/e;

    .line 7
    iput-object p4, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->e:Lcom/clevertap/android/sdk/r;

    .line 8
    iput-object p5, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->b:Lcom/clevertap/android/sdk/d;

    .line 9
    iput-object p6, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    .line 10
    iput-object p7, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->f:Lcom/clevertap/android/sdk/s;

    .line 11
    sget-object p1, Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;->RESUMED:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->g:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    return-void
.end method

.method private c(Landroid/content/Context;)V
    .locals 6

    const-string v0, "inApp"

    .line 1
    invoke-static {p1}, Lcom/clevertap/android/sdk/g0;->g(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->m()Z

    move-result v2

    if-nez v2, :cond_0

    const-string p1, "Not showing notification on blacklisted activity"

    .line 3
    invoke-static {p1}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->g:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    sget-object v3, Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;->SUSPENDED:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    if-ne v2, v3, :cond_1

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "InApp Notifications are set to be suspended, not showing the InApp Notification"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 6
    :cond_1
    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {p1, v2, p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V

    .line 7
    new-instance v2, Lorg/json/JSONArray;

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    const-string v4, "[]"

    .line 8
    invoke-static {p1, v3, v0, v4}, Lcom/clevertap/android/sdk/g0;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 9
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result p1

    const/4 v3, 0x1

    if-ge p1, v3, :cond_2

    return-void

    .line 10
    :cond_2
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->g:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    sget-object v3, Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;->DISCARDED:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    const/4 v4, 0x0

    if-eq p1, v3, :cond_3

    .line 11
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object p1

    .line 12
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController;->t(Lorg/json/JSONObject;)V

    goto :goto_0

    .line 13
    :cond_3
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v5, "InApp Notifications are set to be discarded, dropping the InApp Notification"

    invoke-virtual {p1, v3, v5}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    :goto_0
    new-instance p1, Lorg/json/JSONArray;

    invoke-direct {p1}, Lorg/json/JSONArray;-><init>()V

    .line 15
    :goto_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v3

    if-ge v4, v3, :cond_5

    if-nez v4, :cond_4

    goto :goto_2

    .line 16
    :cond_4
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 17
    :cond_5
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    .line 18
    invoke-static {v2, v0}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 19
    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p1

    .line 20
    invoke-interface {v1, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 21
    invoke-static {p1}, Lcom/clevertap/android/sdk/g0;->l(Landroid/content/SharedPreferences$Editor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    .line 22
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "InApp: Couldn\'t parse JSON array string from prefs"

    invoke-virtual {v0, v1, v2, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    return-void
.end method

.method static synthetic d(Lcom/clevertap/android/sdk/inapp/InAppController;)Lcom/clevertap/android/sdk/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    return-object p0
.end method

.method static synthetic f(Lcom/clevertap/android/sdk/inapp/InAppController;)Lcom/clevertap/android/sdk/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    return-object p0
.end method

.method static synthetic h(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/clevertap/android/sdk/inapp/InAppController;->s(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/inapp/InAppController;)V

    return-void
.end method

.method static synthetic i(Lcom/clevertap/android/sdk/inapp/InAppController;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController;->c(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic j(Lcom/clevertap/android/sdk/inapp/InAppController;Lcom/clevertap/android/sdk/inapp/u;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController;->r(Lcom/clevertap/android/sdk/inapp/u;)V

    return-void
.end method

.method static synthetic k(Lcom/clevertap/android/sdk/inapp/InAppController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->d:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic l(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/clevertap/android/sdk/inapp/InAppController;->v(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V

    return-void
.end method

.method private m()Z
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->z()V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->h:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 3
    invoke-static {}, Lcom/clevertap/android/sdk/s;->i()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method private static p(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "checking Pending Notifications"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController;->l:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    :try_start_0
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController;->l:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/inapp/u;

    .line 4
    sget-object v2, Lcom/clevertap/android/sdk/inapp/InAppController;->l:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 5
    new-instance v1, Lcom/clevertap/android/sdk/task/e;

    invoke-direct {v1}, Lcom/clevertap/android/sdk/task/e;-><init>()V

    .line 6
    new-instance v2, Lcom/clevertap/android/sdk/inapp/InAppController$g;

    invoke-direct {v2, p0, v0, p1, p2}, Lcom/clevertap/android/sdk/inapp/InAppController$g;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    return-void
.end method

.method private r(Lcom/clevertap/android/sdk/inapp/u;)V
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-eq v0, v1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->j:Lcom/clevertap/android/sdk/task/e;

    new-instance v1, Lcom/clevertap/android/sdk/inapp/InAppController$d;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController$d;-><init>(Lcom/clevertap/android/sdk/inapp/InAppController;Lcom/clevertap/android/sdk/inapp/u;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/x;->d(Lcom/clevertap/android/sdk/inapp/u;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "InApp has been rejected by FC, not showing "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->w()V

    return-void

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->d:Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/x;->g(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;)V

    .line 10
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->b:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->g()Lcom/clevertap/android/sdk/z;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 11
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->h()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 12
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->h()Lorg/json/JSONObject;

    move-result-object v1

    invoke-static {v1}, Lcom/clevertap/android/sdk/j0;->f(Lorg/json/JSONObject;)Ljava/util/HashMap;

    move-result-object v1

    goto :goto_0

    .line 13
    :cond_2
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 14
    :goto_0
    invoke-interface {v0, v1}, Lcom/clevertap/android/sdk/z;->beforeShow(Ljava/util/Map;)Z

    move-result v0

    goto :goto_1

    :cond_3
    const/4 v0, 0x1

    :goto_1
    if-nez v0, :cond_4

    .line 15
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Application has decided to not show this in-app notification: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 17
    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    invoke-direct {p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->w()V

    return-void

    .line 19
    :cond_4
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {v0, p1, v1, p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->v(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V

    return-void

    .line 20
    :cond_5
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "getCoreState().getInAppFCManager() is NULL, not showing "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 22
    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private static s(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Running inAppDidDismiss"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object v0

    .line 3
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    .line 4
    sput-object p2, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    .line 5
    invoke-static {p0, p1, p3}, Lcom/clevertap/android/sdk/inapp/InAppController;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V

    :cond_0
    return-void
.end method

.method private t(Lorg/json/JSONObject;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Preparing In-App for display: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    const-string v1, "TAG_FEATURE_IN_APPS"

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/task/b;->d(Ljava/lang/String;)Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/clevertap/android/sdk/inapp/InAppController$e;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController$e;-><init>(Lcom/clevertap/android/sdk/inapp/InAppController;Lorg/json/JSONObject;)V

    const-string p1, "InappController#prepareNotificationForDisplay"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method private static v(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 8

    .line 1
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    const-string v0, "Attempting to show next In-App"

    invoke-static {p3, v0}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/clevertap/android/sdk/s;->v()Z

    move-result p3

    if-nez p3, :cond_0

    .line 3
    sget-object p0, Lcom/clevertap/android/sdk/inapp/InAppController;->l:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p0

    const-string p1, "Not in foreground, queueing this In App"

    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    sget-object p3, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    if-eqz p3, :cond_1

    .line 6
    sget-object p0, Lcom/clevertap/android/sdk/inapp/InAppController;->l:Ljava/util/List;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p0

    const-string p1, "In App already displaying, queueing this In App"

    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 8
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->z()J

    move-result-wide v2

    cmp-long p3, v0, v2

    if-lez p3, :cond_2

    const-string p0, "InApp has elapsed its time to live, not showing the InApp"

    .line 9
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    return-void

    .line 10
    :cond_2
    sput-object p1, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    .line 11
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->r()Lcom/clevertap/android/sdk/inapp/CTInAppType;

    move-result-object p3

    .line 12
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController$h;->a:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const-string v1, "Displaying In-App: "

    const-string v2, "config"

    const-string v3, "inApp"

    const/4 v4, 0x0

    packed-switch v0, :pswitch_data_0

    .line 13
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Unknown InApp Type found: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    sput-object v4, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    return-void

    .line 15
    :pswitch_0
    new-instance v4, Lcom/clevertap/android/sdk/inapp/r;

    invoke-direct {v4}, Lcom/clevertap/android/sdk/inapp/r;-><init>()V

    goto/16 :goto_0

    .line 16
    :pswitch_1
    new-instance v4, Lcom/clevertap/android/sdk/inapp/o;

    invoke-direct {v4}, Lcom/clevertap/android/sdk/inapp/o;-><init>()V

    goto :goto_0

    .line 17
    :pswitch_2
    new-instance v4, Lcom/clevertap/android/sdk/inapp/k;

    invoke-direct {v4}, Lcom/clevertap/android/sdk/inapp/k;-><init>()V

    goto :goto_0

    .line 18
    :pswitch_3
    new-instance v4, Lcom/clevertap/android/sdk/inapp/i;

    invoke-direct {v4}, Lcom/clevertap/android/sdk/inapp/i;-><init>()V

    goto :goto_0

    .line 19
    :pswitch_4
    new-instance p3, Landroid/content/Intent;

    const-class v0, Lcom/clevertap/android/sdk/InAppNotificationActivity;

    invoke-direct {p3, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 20
    invoke-virtual {p3, v3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 21
    new-instance p0, Landroid/os/Bundle;

    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 22
    invoke-virtual {p0, v2, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v0, "configBundle"

    .line 23
    invoke-virtual {p3, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 24
    :try_start_0
    invoke-static {}, Lcom/clevertap/android/sdk/s;->h()Landroid/app/Activity;

    move-result-object p0

    if-eqz p0, :cond_3

    .line 25
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "calling InAppActivity for notification: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->s()Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 27
    invoke-virtual {v0, v5, v6}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    invoke-virtual {p0, p3}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 29
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->s()Lorg/json/JSONObject;

    move-result-object p3

    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    goto :goto_0

    .line 30
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p3, "Current activity reference not found"

    invoke-direct {p0, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception p0

    const-string p3, "Please verify the integration of your app. It is not setup to support in-app notifications yet."

    .line 31
    invoke-static {p3, p0}, Lcom/clevertap/android/sdk/d0;->q(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    if-eqz v4, :cond_4

    .line 32
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->s()Lorg/json/JSONObject;

    move-result-object p3

    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    .line 33
    :try_start_1
    invoke-static {}, Lcom/clevertap/android/sdk/s;->h()Landroid/app/Activity;

    move-result-object p0

    check-cast p0, Landroidx/fragment/app/FragmentActivity;

    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/m;

    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/m;->m()Landroidx/fragment/app/w;

    move-result-object p0

    .line 36
    new-instance p3, Landroid/os/Bundle;

    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 37
    invoke-virtual {p3, v3, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 38
    invoke-virtual {p3, v2, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 39
    invoke-virtual {v4, p3}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    const/high16 p3, 0x10b0000

    const v0, 0x10b0001

    .line 40
    invoke-virtual {p0, p3, v0}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    const p3, 0x1020002

    .line 41
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->E()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p3, v4, v0}, Landroidx/fragment/app/w;->c(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/w;

    .line 42
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "calling InAppFragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/w;->h()I
    :try_end_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p0

    .line 44
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Fragment not able to render"

    invoke-static {p1, p2, p0}, Lcom/clevertap/android/sdk/d0;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :catch_0
    move-exception p0

    .line 45
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Fragment not able to render, please ensure your Activity is an instance of AppCompatActivity"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {p0}, Ljava/lang/ClassCastException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 47
    invoke-static {p1, p0}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    :goto_1
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private w()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    const-string v1, "TAG_FEATURE_IN_APPS"

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/task/b;->d(Ljava/lang/String;)Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/clevertap/android/sdk/inapp/InAppController$f;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/inapp/InAppController$f;-><init>(Lcom/clevertap/android/sdk/inapp/InAppController;)V

    const-string v2, "InAppController#showInAppNotificationIfAny"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    :cond_0
    return-void
.end method

.method private z()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->h:Ljava/util/HashSet;

    if-nez v0, :cond_1

    .line 2
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->h:Ljava/util/HashSet;

    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->d:Landroid/content/Context;

    invoke-static {v0}, Lcom/clevertap/android/sdk/e0;->h(Landroid/content/Context;)Lcom/clevertap/android/sdk/e0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/e0;->f()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, ","

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    .line 5
    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    .line 6
    iget-object v4, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->h:Ljava/util/HashSet;

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 7
    :catchall_0
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "In-app notifications will not be shown on "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->h:Ljava/util/HashSet;

    .line 8
    invoke-virtual {v3}, Ljava/util/HashSet;->toArray()[Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/inapp/u;->b()V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v0

    invoke-virtual {v0, p2}, Lcom/clevertap/android/sdk/x;->f(Lcom/clevertap/android/sdk/inapp/u;)V

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "InApp Dismissed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Not calling InApp Dismissed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " because InAppFCManager is null"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    :goto_0
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->b:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->g()Lcom/clevertap/android/sdk/z;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 7
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/inapp/u;->h()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 8
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/inapp/u;->h()Lorg/json/JSONObject;

    move-result-object v1

    invoke-static {v1}, Lcom/clevertap/android/sdk/j0;->f(Lorg/json/JSONObject;)Ljava/util/HashMap;

    move-result-object v1

    goto :goto_1

    .line 9
    :cond_1
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Calling the in-app listener on behalf of "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/s;->r()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    if-eqz p3, :cond_2

    .line 11
    invoke-static {p3}, Lcom/clevertap/android/sdk/j0;->c(Landroid/os/Bundle;)Ljava/util/HashMap;

    move-result-object p3

    invoke-interface {v0, v1, p3}, Lcom/clevertap/android/sdk/z;->onDismissed(Ljava/util/Map;Ljava/util/Map;)V

    goto :goto_2

    :cond_2
    const/4 p3, 0x0

    .line 12
    invoke-interface {v0, v1, p3}, Lcom/clevertap/android/sdk/z;->onDismissed(Ljava/util/Map;Ljava/util/Map;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p3

    .line 13
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to call the in-app notification listener"

    invoke-virtual {v0, v1, v2, p3}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    :cond_3
    :goto_2
    iget-object p3, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {p3}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object p3

    const-string v0, "TAG_FEATURE_IN_APPS"

    invoke-virtual {p3, v0}, Lcom/clevertap/android/sdk/task/b;->d(Ljava/lang/String;)Lcom/clevertap/android/sdk/task/Task;

    move-result-object p3

    .line 15
    new-instance v0, Lcom/clevertap/android/sdk/inapp/InAppController$a;

    invoke-direct {v0, p0, p1, p2}, Lcom/clevertap/android/sdk/inapp/InAppController$a;-><init>(Lcom/clevertap/android/sdk/inapp/InAppController;Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;)V

    const-string p1, "InappController#inAppNotificationDidDismiss"

    invoke-virtual {p3, p1, v0}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public b(Lcom/clevertap/android/sdk/inapp/u;)V
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-eq v0, v1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->j:Lcom/clevertap/android/sdk/task/e;

    new-instance v1, Lcom/clevertap/android/sdk/inapp/InAppController$b;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController$b;-><init>(Lcom/clevertap/android/sdk/inapp/InAppController;Lcom/clevertap/android/sdk/inapp/u;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->j()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    .line 5
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Unable to process inapp notification "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->j()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Notification ready: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inapp/u;->s()Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController;->r(Lcom/clevertap/android/sdk/inapp/u;)V

    return-void
.end method

.method public e(Lcom/clevertap/android/sdk/inapp/u;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->K(ZLcom/clevertap/android/sdk/inapp/u;Landroid/os/Bundle;)V

    return-void
.end method

.method public g(Lcom/clevertap/android/sdk/inapp/u;Landroid/os/Bundle;Ljava/util/HashMap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/clevertap/android/sdk/inapp/u;",
            "Landroid/os/Bundle;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->a:Lcom/clevertap/android/sdk/AnalyticsManager;

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p1, p2}, Lcom/clevertap/android/sdk/AnalyticsManager;->K(ZLcom/clevertap/android/sdk/inapp/u;Landroid/os/Bundle;)V

    if-eqz p3, :cond_0

    .line 2
    invoke-virtual {p3}, Ljava/util/HashMap;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->b:Lcom/clevertap/android/sdk/d;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/d;->f()Lcom/clevertap/android/sdk/y;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->b:Lcom/clevertap/android/sdk/d;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/d;->f()Lcom/clevertap/android/sdk/y;

    move-result-object p1

    invoke-interface {p1, p3}, Lcom/clevertap/android/sdk/y;->onInAppButtonClick(Ljava/util/HashMap;)V

    :cond_0
    return-void
.end method

.method public n(Landroid/app/Activity;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    sget-object v2, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    .line 3
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inapp/u;->z()J

    move-result-wide v2

    cmp-long v4, v0, v2

    if-gez v4, :cond_0

    .line 4
    check-cast p1, Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/m;

    move-result-object v0

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    sget-object v2, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    .line 5
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inapp/u;->E()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/m;->q0(Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v0

    .line 6
    invoke-static {}, Lcom/clevertap/android/sdk/s;->h()Landroid/app/Activity;

    move-result-object v1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/m;

    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroidx/fragment/app/m;->m()Landroidx/fragment/app/w;

    move-result-object p1

    .line 9
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 10
    sget-object v2, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    const-string v3, "inApp"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 11
    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    const-string v3, "config"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 12
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    const/high16 v1, 0x10b0000

    const v2, 0x10b0001

    .line 13
    invoke-virtual {p1, v1, v2}, Landroidx/fragment/app/w;->s(II)Landroidx/fragment/app/w;

    const v1, 0x1020002

    .line 14
    sget-object v2, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inapp/u;->E()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v0, v2}, Landroidx/fragment/app/w;->c(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/w;

    .line 15
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "calling InAppFragment "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Lcom/clevertap/android/sdk/inapp/InAppController;->k:Lcom/clevertap/android/sdk/inapp/u;

    .line 16
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inapp/u;->g()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/d0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    invoke-virtual {p1}, Landroidx/fragment/app/w;->h()I

    :cond_0
    return-void
.end method

.method public o(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->m()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->j:Lcom/clevertap/android/sdk/task/e;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/task/e;->a()Ljava/lang/Runnable;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Found a pending inapp runnable. Scheduling it"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->j:Lcom/clevertap/android/sdk/task/e;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/task/e;->a()Ljava/lang/Runnable;

    move-result-object v0

    const-wide/16 v1, 0xc8

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->j:Lcom/clevertap/android/sdk/task/e;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/clevertap/android/sdk/task/e;->b(Ljava/lang/Runnable;)V

    goto :goto_1

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->d:Landroid/content/Context;

    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController;->x(Landroid/content/Context;)V

    goto :goto_1

    .line 7
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "In-app notifications will not be shown for this activity ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_2
    const-string p1, ""

    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 9
    invoke-static {p1}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public q()V
    .locals 3

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;->DISCARDED:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->g:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "InAppState is DISCARDED"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public u()V
    .locals 3

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;->RESUMED:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->g:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "InAppState is RESUMED"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Resuming InApps by calling showInAppNotificationIfAny()"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Lcom/clevertap/android/sdk/inapp/InAppController;->w()V

    return-void
.end method

.method public x(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    const-string v1, "TAG_FEATURE_IN_APPS"

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/task/b;->d(Ljava/lang/String;)Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/clevertap/android/sdk/inapp/InAppController$c;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/inapp/InAppController$c;-><init>(Lcom/clevertap/android/sdk/inapp/InAppController;Landroid/content/Context;)V

    const-string p1, "InappController#showNotificationIfAvailable"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    :cond_0
    return-void
.end method

.method public y()V
    .locals 3

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;->SUSPENDED:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    iput-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->g:Lcom/clevertap/android/sdk/inapp/InAppController$InAppState;

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->i:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "InAppState is SUSPENDED"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
