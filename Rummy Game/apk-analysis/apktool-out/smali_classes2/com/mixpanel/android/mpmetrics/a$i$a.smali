.class Lcom/mixpanel/android/mpmetrics/a$i$a;
.super Landroid/os/Handler;
.source "AnalyticsMessages.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/mixpanel/android/mpmetrics/a$i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "a"
.end annotation


# instance fields
.field private a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

.field private final b:Lcom/mixpanel/android/mpmetrics/c;

.field private final c:J

.field private d:J

.field private e:J

.field private f:I

.field final synthetic g:Lcom/mixpanel/android/mpmetrics/a$i;


# direct methods
.method public constructor <init>(Lcom/mixpanel/android/mpmetrics/a$i;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    .line 2
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    const/4 p2, 0x0

    .line 3
    iput-object p2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    .line 4
    iget-object p2, p1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object p2, p2, Lcom/mixpanel/android/mpmetrics/a;->b:Landroid/content/Context;

    invoke-static {p2}, Lcom/mixpanel/android/mpmetrics/m;->f(Landroid/content/Context;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/mixpanel/android/mpmetrics/a$i;->b(Lcom/mixpanel/android/mpmetrics/a$i;Lcom/mixpanel/android/mpmetrics/m;)Lcom/mixpanel/android/mpmetrics/m;

    .line 5
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/a$i$a;->a()Lcom/mixpanel/android/mpmetrics/c;

    move-result-object p2

    iput-object p2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->b:Lcom/mixpanel/android/mpmetrics/c;

    .line 6
    iget-object p1, p1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object p1, p1, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/f;->i()I

    move-result p1

    int-to-long p1, p1

    iput-wide p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->c:J

    return-void
.end method

.method private b()Lorg/json/JSONObject;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "mp_lib"

    const-string v2, "android"

    .line 2
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "$lib_version"

    const-string v2, "6.3.0"

    .line 3
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "$os"

    const-string v2, "Android"

    .line 4
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 5
    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v2, "UNKNOWN"

    if-nez v1, :cond_0

    move-object v1, v2

    :cond_0
    const-string v3, "$os_version"

    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 6
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    if-nez v1, :cond_1

    move-object v1, v2

    :cond_1
    const-string v3, "$manufacturer"

    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 7
    sget-object v1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    if-nez v1, :cond_2

    move-object v1, v2

    :cond_2
    const-string v3, "$brand"

    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 8
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    move-object v2, v1

    :goto_0
    const-string v1, "$model"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 9
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->e()Landroid/util/DisplayMetrics;

    move-result-object v1

    .line 10
    iget v2, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    const-string v3, "$screen_dpi"

    invoke-virtual {v0, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 11
    iget v2, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    const-string v3, "$screen_height"

    invoke-virtual {v0, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 12
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    const-string v2, "$screen_width"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 13
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->b()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_4

    const-string v2, "$app_version"

    .line 14
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "$app_version_string"

    .line 15
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 16
    :cond_4
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->a()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 17
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "$app_release"

    .line 18
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "$app_build_number"

    .line 19
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 20
    :cond_5
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->g()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 21
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v2, "$has_nfc"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 22
    :cond_6
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->h()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_7

    .line 23
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v2, "$has_telephone"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 24
    :cond_7
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->d()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_8

    .line 25
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_8

    const-string v2, "$carrier"

    .line 26
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 27
    :cond_8
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->j()Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_9

    .line 28
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v2, "$wifi"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 29
    :cond_9
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->i()Ljava/lang/Boolean;

    move-result-object v1

    if-eqz v1, :cond_a

    const-string v2, "$bluetooth_enabled"

    .line 30
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    :cond_a
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/a$i;->a(Lcom/mixpanel/android/mpmetrics/a$i;)Lcom/mixpanel/android/mpmetrics/m;

    move-result-object v1

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/m;->c()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_b

    const-string v2, "$bluetooth_version"

    .line 32
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_b
    return-object v0
.end method

.method private c(Lcom/mixpanel/android/mpmetrics/a$a;)Lorg/json/JSONObject;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 2
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$a;->d()Lorg/json/JSONObject;

    move-result-object v1

    .line 3
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/a$i$a;->b()Lorg/json/JSONObject;

    move-result-object v2

    .line 4
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object v3

    const-string v4, "token"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 6
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 7
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$a;->c()Ljava/lang/String;

    move-result-object v1

    const-string v3, "event"

    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "properties"

    .line 9
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 10
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$a;->e()Lorg/json/JSONObject;

    move-result-object p1

    const-string v1, "$mp_metadata"

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v0
.end method

.method private d(Lcom/mixpanel/android/mpmetrics/MPDbAdapter;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/a;->i()Lcom/mixpanel/android/util/RemoteService;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v2, v1, Lcom/mixpanel/android/mpmetrics/a;->b:Landroid/content/Context;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/f;->o()Lcom/mixpanel/android/util/d;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Lcom/mixpanel/android/util/RemoteService;->b(Landroid/content/Context;Lcom/mixpanel/android/util/d;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object p1, p1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    const-string p2, "Not flushing data to Mixpanel because the device is not connected to the internet."

    invoke-static {p1, p2}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    sget-object v0, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->EVENTS:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/f;->h()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/mixpanel/android/mpmetrics/a$i$a;->e(Lcom/mixpanel/android/mpmetrics/MPDbAdapter;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->PEOPLE:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/f;->p()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/mixpanel/android/mpmetrics/a$i$a;->e(Lcom/mixpanel/android/mpmetrics/MPDbAdapter;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->GROUPS:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/f;->k()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/mixpanel/android/mpmetrics/a$i$a;->e(Lcom/mixpanel/android/mpmetrics/MPDbAdapter;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    return-void
.end method

.method private e(Lcom/mixpanel/android/mpmetrics/MPDbAdapter;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    const-string v6, "MixpanelAPI.Messages"

    const-string v7, "Cannot post message to "

    const-string v8, "."

    .line 1
    iget-object v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/a;->i()Lcom/mixpanel/android/util/RemoteService;

    move-result-object v9

    .line 2
    iget-object v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->b:Lcom/mixpanel/android/mpmetrics/c;

    invoke-virtual {v0, v3}, Lcom/mixpanel/android/mpmetrics/c;->c(Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/d;

    move-result-object v0

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/d;->c()Ljava/lang/Boolean;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v12, 0x1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v12, 0x0

    .line 4
    :goto_1
    invoke-virtual {v2, v4, v3, v12}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->q(Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;Z)[Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const/4 v14, 0x2

    if-eqz v0, :cond_2

    .line 6
    aget-object v13, v0, v14

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v13

    :cond_2
    :goto_2
    if-eqz v0, :cond_8

    .line 7
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v15

    if-lez v15, :cond_8

    .line 8
    aget-object v15, v0, v11

    .line 9
    aget-object v0, v0, v10

    .line 10
    invoke-static {v0}, Lcom/mixpanel/android/util/a;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 11
    new-instance v14, Ljava/util/HashMap;

    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    const-string v11, "data"

    .line 12
    invoke-interface {v14, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    sget-boolean v10, Lcom/mixpanel/android/mpmetrics/f;->r:Z

    if-eqz v10, :cond_3

    const-string v10, "verbose"

    const-string v11, "1"

    .line 14
    invoke-interface {v14, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    :cond_3
    :try_start_0
    iget-object v10, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v10, v10, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v10, v10, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v10}, Lcom/mixpanel/android/mpmetrics/f;->q()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v10

    .line 16
    invoke-interface {v9, v5, v14, v10}, Lcom/mixpanel/android/util/RemoteService;->a(Ljava/lang/String;Ljava/util/Map;Ljavax/net/ssl/SSLSocketFactory;)[B

    move-result-object v10
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_c
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_b
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_0 .. :try_end_0} :catch_a
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_9
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_8

    if-nez v10, :cond_4

    .line 17
    :try_start_1
    iget-object v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Response was null, unexpected failure posting to "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v0, v10}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_1 .. :try_end_1} :catch_a
    .catch Ljava/net/SocketTimeoutException; {:try_start_1 .. :try_end_1} :catch_9
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_8

    move-object/from16 v16, v9

    goto/16 :goto_7

    :catch_0
    move-exception v0

    move-object/from16 v16, v9

    move-object v9, v0

    const/4 v0, 0x0

    goto/16 :goto_9

    :catch_1
    move-exception v0

    move-object/from16 v16, v9

    move-object v9, v0

    const/4 v0, 0x0

    goto/16 :goto_b

    .line 18
    :cond_4
    :try_start_2
    new-instance v11, Ljava/lang/String;

    const-string v14, "UTF-8"

    invoke-direct {v11, v10, v14}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_2
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_c
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_b
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_2 .. :try_end_2} :catch_a
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_9
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_8

    .line 19
    :try_start_3
    iget v10, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->f:I

    if-lez v10, :cond_5

    const/4 v10, 0x0

    .line 20
    iput v10, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->f:I

    const/4 v14, 0x2

    .line 21
    invoke-virtual {v1, v14, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    goto :goto_3

    :cond_5
    const/4 v10, 0x0

    .line 22
    :goto_3
    iget-object v14, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v14, v14, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_3
    .catch Ljava/lang/OutOfMemoryError; {:try_start_3 .. :try_end_3} :catch_c
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_b
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_3 .. :try_end_3} :catch_a
    .catch Ljava/net/SocketTimeoutException; {:try_start_3 .. :try_end_3} :catch_9
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_8

    move-object/from16 v16, v9

    :try_start_4
    const-string v9, "Successfully posted to "

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, ": \n"

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 23
    iget-object v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "Response was "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v0, v9}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    const/4 v0, 0x1

    goto/16 :goto_c

    :catch_2
    move-exception v0

    move-object/from16 v16, v9

    .line 24
    new-instance v9, Ljava/lang/RuntimeException;

    const-string v10, "UTF not supported on this platform?"

    invoke-direct {v9, v10, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v9
    :try_end_4
    .catch Ljava/lang/OutOfMemoryError; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/net/MalformedURLException; {:try_start_4 .. :try_end_4} :catch_6
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/net/SocketTimeoutException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    :catch_3
    move-exception v0

    goto :goto_4

    :catch_4
    move-exception v0

    goto :goto_5

    :catch_5
    move-exception v0

    goto :goto_6

    :catch_6
    move-exception v0

    goto :goto_8

    :catch_7
    move-exception v0

    goto/16 :goto_a

    :catch_8
    move-exception v0

    move-object/from16 v16, v9

    .line 25
    :goto_4
    iget-object v9, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v9, v9, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10, v0}, Lcom/mixpanel/android/mpmetrics/a;->b(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_7

    :catch_9
    move-exception v0

    move-object/from16 v16, v9

    .line 26
    :goto_5
    iget-object v9, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v9, v9, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10, v0}, Lcom/mixpanel/android/mpmetrics/a;->b(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_7

    :catch_a
    move-exception v0

    move-object/from16 v16, v9

    .line 27
    :goto_6
    iget-object v9, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v9, v9, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10, v0}, Lcom/mixpanel/android/mpmetrics/a;->b(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    invoke-virtual {v0}, Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException;->a()I

    move-result v0

    mul-int/lit16 v0, v0, 0x3e8

    int-to-long v9, v0

    iput-wide v9, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->e:J

    :goto_7
    const/4 v0, 0x0

    goto :goto_c

    :catch_b
    move-exception v0

    move-object/from16 v16, v9

    :goto_8
    move-object v9, v0

    const/4 v0, 0x1

    .line 29
    :goto_9
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Cannot interpret "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, " as a URL."

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v6, v10, v9}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_c

    :catch_c
    move-exception v0

    move-object/from16 v16, v9

    :goto_a
    move-object v9, v0

    const/4 v0, 0x1

    .line 30
    :goto_b
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Out of memory when posting to "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v6, v10, v9}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_c
    if-eqz v0, :cond_7

    .line 31
    iget-object v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    const-string v9, "Not retrying this batch of events, deleting them from DB."

    invoke-static {v0, v9}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 32
    invoke-virtual {v2, v15, v4, v3, v12}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->o(Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;Z)V

    .line 33
    invoke-virtual {v2, v4, v3, v12}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->q(Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;Z)[Ljava/lang/String;

    move-result-object v0

    const/4 v9, 0x2

    if-eqz v0, :cond_6

    .line 34
    aget-object v10, v0, v9

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v10

    move-object v13, v10

    :cond_6
    move-object/from16 v9, v16

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v14, 0x2

    goto/16 :goto_2

    :cond_7
    const/4 v9, 0x2

    .line 35
    invoke-virtual {v1, v9, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 36
    iget v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->f:I

    int-to-double v6, v0

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v4

    double-to-long v4, v4

    const-wide/32 v6, 0xea60

    mul-long v4, v4, v6

    iget-wide v6, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->e:J

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    iput-wide v4, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->e:J

    const-wide/32 v6, 0x927c0

    .line 37
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v4

    iput-wide v4, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->e:J

    .line 38
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    move-result-object v0

    const/4 v2, 0x2

    .line 39
    iput v2, v0, Landroid/os/Message;->what:I

    .line 40
    iput-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 41
    iget-wide v2, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->e:J

    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 42
    iget v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->f:I

    const/4 v2, 0x1

    add-int/2addr v0, v2

    iput v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->f:I

    .line 43
    iget-object v0, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Retrying this batch of events in "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, v1, Lcom/mixpanel/android/mpmetrics/a$i$a;->e:J

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, " ms"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    :cond_8
    return-void
.end method


# virtual methods
.method protected a()Lcom/mixpanel/android/mpmetrics/c;
    .locals 3

    .line 1
    new-instance v0, Lcom/mixpanel/android/mpmetrics/c;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v2, v1, Lcom/mixpanel/android/mpmetrics/a;->b:Landroid/content/Context;

    iget-object v1, v1, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-direct {v0, v2, v1}, Lcom/mixpanel/android/mpmetrics/c;-><init>(Landroid/content/Context;Lcom/mixpanel/android/mpmetrics/f;)V

    return-object v0
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v1, v0, Lcom/mixpanel/android/mpmetrics/a;->b:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->n(Landroid/content/Context;)Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    move-result-object v0

    iput-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v3, v3, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v3, v3, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v3}, Lcom/mixpanel/android/mpmetrics/f;->b()J

    move-result-wide v3

    sub-long/2addr v1, v3

    sget-object v3, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->EVENTS:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {v0, v1, v2, v3}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->n(JLcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;)V

    .line 4
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v3, v3, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object v3, v3, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v3}, Lcom/mixpanel/android/mpmetrics/f;->b()J

    move-result-wide v3

    sub-long/2addr v1, v3

    sget-object v3, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->PEOPLE:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {v0, v1, v2, v3}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->n(JLcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;)V

    :cond_0
    const/4 v0, -0x3

    const/4 v1, 0x0

    .line 5
    :try_start_0
    iget v2, p1, Landroid/os/Message;->what:I

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v2, :cond_2

    .line 6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/a$f;

    .line 7
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$f;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->ANONYMOUS_PEOPLE:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    goto :goto_0

    :cond_1
    sget-object v0, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->PEOPLE:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    .line 8
    :goto_0
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v2, v2, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    const-string v6, "Queuing people record for sending later"

    invoke-static {v2, v6}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 9
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v2, v2, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "    "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$f;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v2, v6}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 10
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object v2

    .line 11
    iget-object v6, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$e;->b()Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {v6, v7, v2, v0, v4}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->i(Lorg/json/JSONObject;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Z)I

    move-result v0

    .line 12
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$f;->c()Z

    move-result p1

    if-eqz p1, :cond_f

    const/4 v0, 0x0

    goto/16 :goto_4

    .line 13
    :cond_2
    iget v2, p1, Landroid/os/Message;->what:I

    const/4 v6, 0x3

    if-ne v2, v6, :cond_3

    .line 14
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/a$c;

    .line 15
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    const-string v2, "Queuing group record for sending later"

    invoke-static {v0, v2}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 16
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "    "

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$c;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 17
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object v2

    .line 18
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$e;->b()Lorg/json/JSONObject;

    move-result-object p1

    sget-object v6, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->GROUPS:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {v0, p1, v2, v6, v4}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->i(Lorg/json/JSONObject;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Z)I

    move-result v0

    goto/16 :goto_4

    .line 19
    :cond_3
    iget v2, p1, Landroid/os/Message;->what:I

    if-ne v2, v5, :cond_5

    .line 20
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/a$a;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_5

    .line 21
    :try_start_1
    invoke-direct {p0, p1}, Lcom/mixpanel/android/mpmetrics/a$i$a;->c(Lcom/mixpanel/android/mpmetrics/a$a;)Lorg/json/JSONObject;

    move-result-object v2

    .line 22
    iget-object v4, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v4, v4, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    const-string v6, "Queuing event for sending later"

    invoke-static {v4, v6}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 23
    iget-object v4, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v4, v4, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "    "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 24
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object v4
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_5

    .line 25
    :try_start_2
    iget-object v6, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->b:Lcom/mixpanel/android/mpmetrics/c;

    invoke-virtual {v6, v4}, Lcom/mixpanel/android/mpmetrics/c;->c(Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/d;

    move-result-object v6

    if-eqz v6, :cond_4

    .line 26
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$a;->f()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-virtual {v6}, Lcom/mixpanel/android/mpmetrics/d;->f()Z

    move-result v6

    if-nez v6, :cond_4

    return-void

    .line 27
    :cond_4
    iget-object v6, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    sget-object v7, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->EVENTS:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$a;->f()Z

    move-result v8

    invoke-virtual {v6, v2, v4, v7, v8}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->i(Lorg/json/JSONObject;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Z)I

    move-result v0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_5

    goto :goto_2

    :catch_0
    move-exception v2

    goto :goto_1

    :catch_1
    move-exception v2

    move-object v4, v1

    :goto_1
    :try_start_3
    const-string v6, "MixpanelAPI.Messages"

    .line 28
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Exception tracking event "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$a;->c()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v6, p1, v2}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    move-object v2, v4

    goto/16 :goto_4

    .line 29
    :cond_5
    iget v2, p1, Landroid/os/Message;->what:I

    const/4 v6, 0x4

    if-ne v2, v6, :cond_6

    .line 30
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/a$g;

    .line 31
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$g;->b()Ljava/lang/String;

    move-result-object v0

    .line 32
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object v2

    .line 33
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-virtual {p1, v2, v0}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->t(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    goto/16 :goto_4

    .line 34
    :cond_6
    iget v2, p1, Landroid/os/Message;->what:I

    const/4 v6, 0x7

    if-ne v2, v6, :cond_7

    .line 35
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/a$d;

    .line 36
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object v2

    .line 37
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    sget-object v4, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->ANONYMOUS_PEOPLE:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {p1, v4, v2}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->k(Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 38
    :cond_7
    iget v2, p1, Landroid/os/Message;->what:I

    const/16 v6, 0x8

    if-ne v2, v6, :cond_8

    .line 39
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/a$h;

    .line 40
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$h;->b()Ljava/util/Map;

    move-result-object v4

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, v4, p1}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->u(Ljava/util/Map;Ljava/lang/String;)I

    move-result p1

    const-string v2, "MixpanelAPI.Messages"

    .line 41
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " stored events were updated with new properties."

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_3

    .line 42
    :cond_8
    iget v2, p1, Landroid/os/Message;->what:I

    if-ne v2, v3, :cond_a

    .line 43
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v2, v2, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    const-string v6, "Flushing queue due to scheduled or forced flush"

    invoke-static {v2, v6}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 44
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v2}, Lcom/mixpanel/android/mpmetrics/a$i;->c(Lcom/mixpanel/android/mpmetrics/a$i;)V

    .line 45
    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    .line 46
    iget p1, p1, Landroid/os/Message;->arg1:I

    if-ne p1, v5, :cond_9

    const/4 v4, 0x1

    .line 47
    :cond_9
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-direct {p0, p1, v2}, Lcom/mixpanel/android/mpmetrics/a$i$a;->d(Lcom/mixpanel/android/mpmetrics/MPDbAdapter;Ljava/lang/String;)V

    if-eqz v4, :cond_f

    .line 48
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->d:J
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_5

    cmp-long p1, v6, v8

    if-ltz p1, :cond_f

    .line 49
    :try_start_4
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->b:Lcom/mixpanel/android/mpmetrics/c;

    iget-object v4, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v4, v4, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    invoke-virtual {v4}, Lcom/mixpanel/android/mpmetrics/a;->i()Lcom/mixpanel/android/util/RemoteService;

    move-result-object v4

    invoke-virtual {p1, v2, v4}, Lcom/mixpanel/android/mpmetrics/c;->g(Ljava/lang/String;Lcom/mixpanel/android/util/RemoteService;)V
    :try_end_4
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_5

    goto/16 :goto_4

    :catch_2
    move-exception p1

    .line 50
    :try_start_5
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    invoke-virtual {p1}, Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException;->a()I

    move-result p1

    mul-int/lit16 p1, p1, 0x3e8

    int-to-long v8, p1

    add-long/2addr v6, v8

    iput-wide v6, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->d:J

    goto/16 :goto_4

    .line 51
    :cond_a
    iget v2, p1, Landroid/os/Message;->what:I

    const/16 v4, 0xc

    if-ne v2, v4, :cond_b

    .line 52
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v2, v2, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    const-string v4, "Installing a check for decide"

    invoke-static {v2, v4}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 53
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/d;

    .line 54
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->b:Lcom/mixpanel/android/mpmetrics/c;

    invoke-virtual {v2, p1}, Lcom/mixpanel/android/mpmetrics/c;->a(Lcom/mixpanel/android/mpmetrics/d;)V

    .line 55
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    iget-wide v8, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->d:J
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_5

    cmp-long v2, v6, v8

    if-ltz v2, :cond_e

    .line 56
    :try_start_6
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->b:Lcom/mixpanel/android/mpmetrics/c;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/d;->b()Ljava/lang/String;

    move-result-object p1

    iget-object v4, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v4, v4, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    invoke-virtual {v4}, Lcom/mixpanel/android/mpmetrics/a;->i()Lcom/mixpanel/android/util/RemoteService;

    move-result-object v4

    invoke-virtual {v2, p1, v4}, Lcom/mixpanel/android/mpmetrics/c;->g(Ljava/lang/String;Lcom/mixpanel/android/util/RemoteService;)V
    :try_end_6
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_5

    goto/16 :goto_3

    :catch_3
    move-exception p1

    .line 57
    :try_start_7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    invoke-virtual {p1}, Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException;->a()I

    move-result p1

    mul-int/lit16 p1, p1, 0x3e8

    int-to-long v8, p1

    add-long/2addr v6, v8

    iput-wide v6, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->d:J

    goto/16 :goto_3

    .line 58
    :cond_b
    iget v2, p1, Landroid/os/Message;->what:I

    const/4 v4, 0x6

    if-ne v2, v4, :cond_c

    .line 59
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/mixpanel/android/mpmetrics/a$d;

    .line 60
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/a$d;->a()Ljava/lang/String;

    move-result-object v2

    .line 61
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    sget-object v4, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->EVENTS:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {p1, v4, v2}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->k(Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    .line 62
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    sget-object v4, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->PEOPLE:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {p1, v4, v2}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->k(Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    .line 63
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    sget-object v4, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->GROUPS:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {p1, v4, v2}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->k(Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    .line 64
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    sget-object v4, Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;->ANONYMOUS_PEOPLE:Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;

    invoke-virtual {p1, v4, v2}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->k(Lcom/mixpanel/android/mpmetrics/MPDbAdapter$Table;Ljava/lang/String;)V

    goto :goto_4

    .line 65
    :cond_c
    iget v2, p1, Landroid/os/Message;->what:I

    const/4 v4, 0x5

    if-ne v2, v4, :cond_d

    const-string p1, "MixpanelAPI.Messages"

    .line 66
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Worker received a hard kill. Dumping all events and force-killing. Thread id "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Thread;->getId()J

    move-result-wide v6

    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {p1, v2}, Lcom/mixpanel/android/util/c;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {p1}, Lcom/mixpanel/android/mpmetrics/a$i;->d(Lcom/mixpanel/android/mpmetrics/a$i;)Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1
    :try_end_7
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_5

    .line 68
    :try_start_8
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-virtual {v2}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->p()V

    .line 69
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v2, v1}, Lcom/mixpanel/android/mpmetrics/a$i;->e(Lcom/mixpanel/android/mpmetrics/a$i;Landroid/os/Handler;)Landroid/os/Handler;

    .line 70
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->quit()V

    .line 71
    monitor-exit p1

    goto :goto_3

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :try_start_9
    throw v0

    :cond_d
    const-string v2, "MixpanelAPI.Messages"

    .line 72
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Unexpected message received by Mixpanel worker: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/mixpanel/android/util/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_e
    :goto_3
    move-object v2, v1

    .line 73
    :cond_f
    :goto_4
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object p1, p1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    iget-object p1, p1, Lcom/mixpanel/android/mpmetrics/a;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/f;->a()I

    move-result p1

    if-ge v0, p1, :cond_10

    const/4 p1, -0x2

    if-ne v0, p1, :cond_11

    :cond_10
    iget p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->f:I

    if-gtz p1, :cond_11

    if-eqz v2, :cond_11

    .line 74
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object p1, p1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Flushing queue due to bulk upload limit ("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") for project "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 75
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {p1}, Lcom/mixpanel/android/mpmetrics/a$i;->c(Lcom/mixpanel/android/mpmetrics/a$i;)V

    .line 76
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->a:Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    invoke-direct {p0, p1, v2}, Lcom/mixpanel/android/mpmetrics/a$i$a;->d(Lcom/mixpanel/android/mpmetrics/MPDbAdapter;Ljava/lang/String;)V

    .line 77
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    iget-wide v5, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->d:J
    :try_end_9
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_5

    cmp-long p1, v3, v5

    if-ltz p1, :cond_12

    .line 78
    :try_start_a
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->b:Lcom/mixpanel/android/mpmetrics/c;

    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object v0, v0, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/a;->i()Lcom/mixpanel/android/util/RemoteService;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, Lcom/mixpanel/android/mpmetrics/c;->g(Ljava/lang/String;Lcom/mixpanel/android/util/RemoteService;)V
    :try_end_a
    .catch Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException; {:try_start_a .. :try_end_a} :catch_4
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_5

    goto/16 :goto_6

    :catch_4
    move-exception p1

    .line 79
    :try_start_b
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    invoke-virtual {p1}, Lcom/mixpanel/android/util/RemoteService$ServiceUnavailableException;->a()I

    move-result p1

    mul-int/lit16 p1, p1, 0x3e8

    int-to-long v4, p1

    add-long/2addr v2, v4

    iput-wide v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->d:J

    goto :goto_6

    :cond_11
    if-lez v0, :cond_12

    .line 80
    invoke-virtual {p0, v3, v2}, Landroid/os/Handler;->hasMessages(ILjava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_12

    .line 81
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    iget-object p1, p1, Lcom/mixpanel/android/mpmetrics/a$i;->g:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Queue depth "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " - Adding flush in "

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v6, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->c:J

    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/mixpanel/android/mpmetrics/a;->a(Lcom/mixpanel/android/mpmetrics/a;Ljava/lang/String;)V

    .line 82
    iget-wide v6, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->c:J

    const-wide/16 v8, 0x0

    cmp-long p1, v6, v8

    if-ltz p1, :cond_12

    .line 83
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    move-result-object p1

    .line 84
    iput v3, p1, Landroid/os/Message;->what:I

    .line 85
    iput-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 86
    iput v5, p1, Landroid/os/Message;->arg1:I

    .line 87
    iget-wide v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->c:J

    invoke-virtual {p0, p1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z
    :try_end_b
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_5

    goto :goto_6

    :catch_5
    move-exception p1

    const-string v0, "MixpanelAPI.Messages"

    const-string v2, "Worker threw an unhandled exception"

    .line 88
    invoke-static {v0, v2, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v0}, Lcom/mixpanel/android/mpmetrics/a$i;->d(Lcom/mixpanel/android/mpmetrics/a$i;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 90
    :try_start_c
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/a$i$a;->g:Lcom/mixpanel/android/mpmetrics/a$i;

    invoke-static {v2, v1}, Lcom/mixpanel/android/mpmetrics/a$i;->e(Lcom/mixpanel/android/mpmetrics/a$i;Landroid/os/Handler;)Landroid/os/Handler;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 91
    :try_start_d
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->quit()V

    const-string v1, "MixpanelAPI.Messages"

    const-string v2, "Mixpanel will not process any more analytics messages"

    .line 92
    invoke-static {v1, v2, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_6
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    goto :goto_5

    :catch_6
    move-exception p1

    :try_start_e
    const-string v1, "MixpanelAPI.Messages"

    const-string v2, "Could not halt looper"

    .line 93
    invoke-static {v1, v2, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 94
    :goto_5
    monitor-exit v0

    :cond_12
    :goto_6
    return-void

    :catchall_1
    move-exception p1

    monitor-exit v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    throw p1
.end method
