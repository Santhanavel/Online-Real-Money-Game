.class Lcom/mixpanel/android/mpmetrics/g$f;
.super Ljava/lang/Object;
.source "MixpanelAPI.java"

# interfaces
.implements Lcom/mixpanel/android/mpmetrics/g$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/mixpanel/android/mpmetrics/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "f"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/Object;

.field final synthetic c:Lcom/mixpanel/android/mpmetrics/g;


# direct methods
.method public constructor <init>(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/mixpanel/android/mpmetrics/g$f;->a:Ljava/lang/String;

    .line 3
    iput-object p3, p0, Lcom/mixpanel/android/mpmetrics/g$f;->b:Ljava/lang/Object;

    return-void
.end method

.method static synthetic g(Lcom/mixpanel/android/mpmetrics/g$f;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->a:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic h(Lcom/mixpanel/android/mpmetrics/g$f;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->b:Ljava/lang/Object;

    return-object p0
.end method

.method private i(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 2
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 3
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {p1}, Lcom/mixpanel/android/mpmetrics/g;->a(Lcom/mixpanel/android/mpmetrics/g;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "$token"

    invoke-virtual {v0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    const-string v1, "$time"

    invoke-virtual {v0, v1, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 5
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g$f;->a:Ljava/lang/String;

    const-string p2, "$group_key"

    invoke-virtual {v0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 6
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g$f;->b:Ljava/lang/Object;

    const-string p2, "$group_id"

    invoke-virtual {v0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 7
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {p1}, Lcom/mixpanel/android/mpmetrics/g;->b(Lcom/mixpanel/android/mpmetrics/g;)Lcom/mixpanel/android/mpmetrics/j;

    move-result-object p1

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/j;->b()Lorg/json/JSONObject;

    move-result-object p1

    const-string p2, "$mp_metadata"

    invoke-virtual {v0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 3
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    const-string p1, "$unset"

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/mixpanel/android/mpmetrics/g$f;->i(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->c(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "MixpanelAPI.API"

    const-string v1, "Exception unsetting a property"

    .line 6
    invoke-static {v0, v1, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public b(Ljava/lang/String;Lorg/json/JSONArray;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 3
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "$union"

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/mixpanel/android/mpmetrics/g$f;->i(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {p2, p1}, Lcom/mixpanel/android/mpmetrics/g;->c(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string p2, "MixpanelAPI.API"

    const-string v0, "Exception unioning a property"

    .line 6
    invoke-static {p2, v0, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public c(Lorg/json/JSONObject;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 3
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 4
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 5
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :cond_1
    const-string p1, "$set"

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/mixpanel/android/mpmetrics/g$f;->i(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->c(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    const-string v0, "MixpanelAPI.API"

    const-string v1, "Exception setting group properties"

    .line 8
    invoke-static {v0, v1, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method

.method public d(Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    const-string v0, "$set_once"

    .line 2
    invoke-direct {p0, v0, p1}, Lcom/mixpanel/android/mpmetrics/g$f;->i(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->c(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "MixpanelAPI.API"

    const-string v0, "Exception setting group properties"

    .line 4
    invoke-static {p1, v0}, Lcom/mixpanel/android/util/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public e(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 3
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "$remove"

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/mixpanel/android/mpmetrics/g$f;->i(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {p2, p1}, Lcom/mixpanel/android/mpmetrics/g;->c(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string p2, "MixpanelAPI.API"

    const-string v0, "Exception removing a property"

    .line 6
    invoke-static {p2, v0, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public f()V
    .locals 4

    :try_start_0
    const-string v0, "$delete"

    .line 1
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-direct {p0, v0, v1}, Lcom/mixpanel/android/mpmetrics/g$f;->i(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {v1, v0}, Lcom/mixpanel/android/mpmetrics/g;->c(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V

    .line 3
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    invoke-static {v0}, Lcom/mixpanel/android/mpmetrics/g;->e(Lcom/mixpanel/android/mpmetrics/g;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g$f;->c:Lcom/mixpanel/android/mpmetrics/g;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g$f;->a:Ljava/lang/String;

    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/g$f;->b:Ljava/lang/Object;

    invoke-static {v1, v2, v3}, Lcom/mixpanel/android/mpmetrics/g;->d(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "MixpanelAPI.API"

    const-string v2, "Exception deleting a group"

    .line 4
    invoke-static {v1, v2, v0}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
