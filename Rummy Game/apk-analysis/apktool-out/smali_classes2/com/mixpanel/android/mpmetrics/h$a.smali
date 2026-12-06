.class Lcom/mixpanel/android/mpmetrics/h$a;
.super Ljava/lang/Object;
.source "MixpanelActivityLifecycleCallbacks.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/mixpanel/android/mpmetrics/h;->onActivityPaused(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/mixpanel/android/mpmetrics/h;


# direct methods
.method constructor <init>(Lcom/mixpanel/android/mpmetrics/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v0}, Lcom/mixpanel/android/mpmetrics/h;->a(Lcom/mixpanel/android/mpmetrics/h;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v0}, Lcom/mixpanel/android/mpmetrics/h;->c(Lcom/mixpanel/android/mpmetrics/h;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/mixpanel/android/mpmetrics/h;->b(Lcom/mixpanel/android/mpmetrics/h;Z)Z

    .line 3
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    long-to-double v0, v0

    invoke-static {}, Lcom/mixpanel/android/mpmetrics/h;->d()Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    sub-double/2addr v0, v2

    .line 4
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v2}, Lcom/mixpanel/android/mpmetrics/h;->e(Lcom/mixpanel/android/mpmetrics/h;)Lcom/mixpanel/android/mpmetrics/f;

    move-result-object v2

    invoke-virtual {v2}, Lcom/mixpanel/android/mpmetrics/f;->n()I

    move-result v2

    int-to-double v2, v2

    cmpl-double v4, v0, v2

    if-ltz v4, :cond_0

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v2}, Lcom/mixpanel/android/mpmetrics/h;->e(Lcom/mixpanel/android/mpmetrics/h;)Lcom/mixpanel/android/mpmetrics/f;

    move-result-object v2

    invoke-virtual {v2}, Lcom/mixpanel/android/mpmetrics/f;->r()I

    move-result v2

    int-to-double v2, v2

    cmpg-double v4, v0, v2

    if-gez v4, :cond_0

    const-wide v2, 0x408f400000000000L    # 1000.0

    div-double/2addr v0, v2

    const-wide/high16 v2, 0x4024000000000000L    # 10.0

    mul-double v0, v0, v2

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    move-result-wide v0

    long-to-double v0, v0

    div-double/2addr v0, v2

    .line 6
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "$ae_session_length"

    .line 7
    invoke-virtual {v2, v3, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 8
    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v3}, Lcom/mixpanel/android/mpmetrics/h;->f(Lcom/mixpanel/android/mpmetrics/h;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object v3

    invoke-virtual {v3}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v3

    const-string v4, "$ae_total_app_sessions"

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    invoke-interface {v3, v4, v5, v6}, Lcom/mixpanel/android/mpmetrics/g$h;->k(Ljava/lang/String;D)V

    .line 9
    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v3}, Lcom/mixpanel/android/mpmetrics/h;->f(Lcom/mixpanel/android/mpmetrics/h;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object v3

    invoke-virtual {v3}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v3

    const-string v4, "$ae_total_app_session_length"

    invoke-interface {v3, v4, v0, v1}, Lcom/mixpanel/android/mpmetrics/g$h;->k(Ljava/lang/String;D)V

    .line 10
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v0}, Lcom/mixpanel/android/mpmetrics/h;->f(Lcom/mixpanel/android/mpmetrics/h;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object v0

    const-string v1, "$ae_session"

    const/4 v3, 0x1

    invoke-virtual {v0, v1, v2, v3}, Lcom/mixpanel/android/mpmetrics/g;->i0(Ljava/lang/String;Lorg/json/JSONObject;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 11
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    .line 12
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/h$a;->a:Lcom/mixpanel/android/mpmetrics/h;

    invoke-static {v0}, Lcom/mixpanel/android/mpmetrics/h;->f(Lcom/mixpanel/android/mpmetrics/h;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object v0

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/g;->L()V

    :cond_1
    return-void
.end method
