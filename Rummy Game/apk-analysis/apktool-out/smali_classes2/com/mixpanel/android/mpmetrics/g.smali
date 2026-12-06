.class public Lcom/mixpanel/android/mpmetrics/g;
.super Ljava/lang/Object;
.source "MixpanelAPI.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/mixpanel/android/mpmetrics/g$f;,
        Lcom/mixpanel/android/mpmetrics/g$i;,
        Lcom/mixpanel/android/mpmetrics/g$g;,
        Lcom/mixpanel/android/mpmetrics/g$e;,
        Lcom/mixpanel/android/mpmetrics/g$h;
    }
.end annotation


# static fields
.field private static final m:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Landroid/content/Context;",
            "Lcom/mixpanel/android/mpmetrics/g;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final n:Lcom/mixpanel/android/mpmetrics/k;

.field private static o:Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Future<",
            "Landroid/content/SharedPreferences;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/mixpanel/android/mpmetrics/a;

.field private final c:Lcom/mixpanel/android/mpmetrics/f;

.field private final d:Ljava/lang/String;

.field private final e:Lcom/mixpanel/android/mpmetrics/g$i;

.field private final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/mixpanel/android/mpmetrics/g$f;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Lcom/mixpanel/android/mpmetrics/i;

.field private final h:Lcom/mixpanel/android/mpmetrics/d;

.field private final i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private k:Lcom/mixpanel/android/mpmetrics/h;

.field private final l:Lcom/mixpanel/android/mpmetrics/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lcom/mixpanel/android/mpmetrics/g;->m:Ljava/util/Map;

    .line 2
    new-instance v0, Lcom/mixpanel/android/mpmetrics/k;

    invoke-direct {v0}, Lcom/mixpanel/android/mpmetrics/k;-><init>()V

    sput-object v0, Lcom/mixpanel/android/mpmetrics/g;->n:Lcom/mixpanel/android/mpmetrics/k;

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Future;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/f;ZLorg/json/JSONObject;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Future<",
            "Landroid/content/SharedPreferences;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/mixpanel/android/mpmetrics/f;",
            "Z",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    const-string v0, "$android_app_version_code"

    const-string v1, "$android_app_version"

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    .line 4
    iput-object p3, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    .line 5
    new-instance v2, Lcom/mixpanel/android/mpmetrics/g$i;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lcom/mixpanel/android/mpmetrics/g$i;-><init>(Lcom/mixpanel/android/mpmetrics/g;Lcom/mixpanel/android/mpmetrics/g$a;)V

    iput-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->e:Lcom/mixpanel/android/mpmetrics/g$i;

    .line 6
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iput-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->f:Ljava/util/Map;

    .line 7
    iput-object p4, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    .line 8
    new-instance p4, Ljava/util/HashMap;

    invoke-direct {p4}, Ljava/util/HashMap;-><init>()V

    const-string v2, "$android_lib_version"

    const-string v4, "6.3.0"

    .line 9
    invoke-interface {p4, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "$android_os"

    const-string v4, "Android"

    .line 10
    invoke-interface {p4, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    sget-object v2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v4, "UNKNOWN"

    if-nez v2, :cond_0

    move-object v2, v4

    :cond_0
    const-string v5, "$android_os_version"

    invoke-interface {p4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    if-nez v2, :cond_1

    move-object v2, v4

    :cond_1
    const-string v5, "$android_manufacturer"

    invoke-interface {p4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    if-nez v2, :cond_2

    move-object v2, v4

    :cond_2
    const-string v5, "$android_brand"

    invoke-interface {p4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    move-object v4, v2

    :goto_0
    const-string v2, "$android_model"

    invoke-interface {p4, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    :try_start_0
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    .line 16
    iget-object v4, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    invoke-virtual {v2, v4, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v2

    .line 17
    iget-object v4, v2, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    invoke-interface {p4, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget v2, v2, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p4, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    const-string v4, "MixpanelAPI.API"

    const-string v5, "Exception getting app version name"

    .line 19
    invoke-static {v4, v5, v2}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    :goto_1
    invoke-static {p4}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v2

    iput-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->i:Ljava/util/Map;

    .line 21
    new-instance v2, Lcom/mixpanel/android/mpmetrics/j;

    invoke-direct {v2}, Lcom/mixpanel/android/mpmetrics/j;-><init>()V

    iput-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->l:Lcom/mixpanel/android/mpmetrics/j;

    .line 22
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->u()Lcom/mixpanel/android/mpmetrics/a;

    move-result-object v2

    iput-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    .line 23
    invoke-virtual {p0, p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->C(Landroid/content/Context;Ljava/util/concurrent/Future;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/i;

    move-result-object p1

    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    .line 24
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/i;->v()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    if-eqz p5, :cond_5

    .line 25
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {p1, p3}, Lcom/mixpanel/android/mpmetrics/i;->B(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_5

    .line 26
    :cond_4
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->P()V

    :cond_5
    if-eqz p6, :cond_6

    .line 27
    invoke-virtual {p0, p6}, Lcom/mixpanel/android/mpmetrics/g;->V(Lorg/json/JSONObject;)V

    .line 28
    :cond_6
    invoke-virtual {p0, p3}, Lcom/mixpanel/android/mpmetrics/g;->q(Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/d;

    move-result-object p1

    iput-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->h:Lcom/mixpanel/android/mpmetrics/d;

    .line 29
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/i;->r()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_7

    .line 30
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/i;->m()Ljava/lang/String;

    move-result-object p1

    .line 31
    :cond_7
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->h:Lcom/mixpanel/android/mpmetrics/d;

    invoke-virtual {p2, p1}, Lcom/mixpanel/android/mpmetrics/d;->e(Ljava/lang/String;)V

    .line 32
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    invoke-static {p1}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->s(Landroid/content/Context;)Lcom/mixpanel/android/mpmetrics/MPDbAdapter;

    move-result-object p1

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/MPDbAdapter;->r()Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result p1

    .line 33
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->U()V

    .line 34
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object p5, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p2, p1, p5}, Lcom/mixpanel/android/mpmetrics/i;->D(ZLjava/lang/String;)Z

    move-result p1

    const/4 p2, 0x1

    if-eqz p1, :cond_8

    const-string p1, "$ae_first_open"

    .line 35
    invoke-virtual {p0, p1, v3, p2}, Lcom/mixpanel/android/mpmetrics/g;->i0(Ljava/lang/String;Lorg/json/JSONObject;Z)V

    .line 36
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object p5, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p1, p5}, Lcom/mixpanel/android/mpmetrics/i;->S(Ljava/lang/String;)V

    .line 37
    :cond_8
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/f;->e()Z

    move-result p1

    if-nez p1, :cond_9

    .line 38
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    iget-object p5, p0, Lcom/mixpanel/android/mpmetrics/g;->h:Lcom/mixpanel/android/mpmetrics/d;

    invoke-virtual {p1, p5}, Lcom/mixpanel/android/mpmetrics/a;->k(Lcom/mixpanel/android/mpmetrics/d;)V

    .line 39
    :cond_9
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->Z()Z

    move-result p1

    if-eqz p1, :cond_a

    const-string p1, "$app_open"

    .line 40
    invoke-virtual {p0, p1, v3}, Lcom/mixpanel/android/mpmetrics/g;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 41
    :cond_a
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object p5, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p1, p5}, Lcom/mixpanel/android/mpmetrics/i;->C(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_b

    :try_start_1
    const-string v3, "Integration"

    const-string v4, "85053bf24bba75239b16a601d9387e17"

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v2, p0

    move-object v5, p3

    .line 42
    invoke-direct/range {v2 .. v7}, Lcom/mixpanel/android/mpmetrics/g;->a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Z)V

    .line 43
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object p3, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p1, p3}, Lcom/mixpanel/android/mpmetrics/i;->Y(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    nop

    .line 44
    :cond_b
    :goto_2
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-interface {p4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    invoke-virtual {p1, p3}, Lcom/mixpanel/android/mpmetrics/i;->E(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_c

    .line 45
    :try_start_2
    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    const-string p3, "$ae_updated_version"

    .line 46
    invoke-interface {p4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    invoke-virtual {p1, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p3, "$ae_updated"

    .line 47
    invoke-virtual {p0, p3, p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->i0(Ljava/lang/String;Lorg/json/JSONObject;Z)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_3

    :catch_2
    nop

    .line 48
    :cond_c
    :goto_3
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->J()Z

    move-result p1

    if-eqz p1, :cond_d

    .line 49
    :try_start_3
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/16 p2, 0x20

    if-ne p1, p2, :cond_d

    .line 50
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->l0()V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_4

    :catch_3
    nop

    .line 51
    :cond_d
    :goto_4
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/f;->f()Z

    move-result p1

    if-nez p1, :cond_e

    .line 52
    invoke-static {}, Lcom/mixpanel/android/mpmetrics/e;->a()V

    :cond_e
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Future;Ljava/lang/String;ZLorg/json/JSONObject;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Future<",
            "Landroid/content/SharedPreferences;",
            ">;",
            "Ljava/lang/String;",
            "Z",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/mixpanel/android/mpmetrics/f;->l(Landroid/content/Context;)Lcom/mixpanel/android/mpmetrics/f;

    move-result-object v4

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/mixpanel/android/mpmetrics/g;-><init>(Landroid/content/Context;Ljava/util/concurrent/Future;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/f;ZLorg/json/JSONObject;)V

    return-void
.end method

.method public static A(Landroid/content/Context;Ljava/lang/String;ZLorg/json/JSONObject;)Lcom/mixpanel/android/mpmetrics/g;
    .locals 10

    const/4 v0, 0x0

    if-eqz p1, :cond_4

    if-nez p0, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    sget-object v1, Lcom/mixpanel/android/mpmetrics/g;->m:Ljava/util/Map;

    monitor-enter v1

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    .line 3
    sget-object v2, Lcom/mixpanel/android/mpmetrics/g;->o:Ljava/util/concurrent/Future;

    if-nez v2, :cond_1

    .line 4
    sget-object v2, Lcom/mixpanel/android/mpmetrics/g;->n:Lcom/mixpanel/android/mpmetrics/k;

    const-string v3, "com.mixpanel.android.mpmetrics.ReferralInfo"

    invoke-virtual {v2, p0, v3, v0}, Lcom/mixpanel/android/mpmetrics/k;->a(Landroid/content/Context;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/k$b;)Ljava/util/concurrent/Future;

    move-result-object v0

    sput-object v0, Lcom/mixpanel/android/mpmetrics/g;->o:Ljava/util/concurrent/Future;

    .line 5
    :cond_1
    sget-object v0, Lcom/mixpanel/android/mpmetrics/g;->m:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_2

    .line 6
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    sget-object v2, Lcom/mixpanel/android/mpmetrics/g;->m:Ljava/util/Map;

    invoke-interface {v2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_2
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/mixpanel/android/mpmetrics/g;

    if-nez v2, :cond_3

    .line 9
    invoke-static {v8}, Lcom/mixpanel/android/mpmetrics/b;->a(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 10
    new-instance v9, Lcom/mixpanel/android/mpmetrics/g;

    sget-object v4, Lcom/mixpanel/android/mpmetrics/g;->o:Ljava/util/concurrent/Future;

    move-object v2, v9

    move-object v3, v8

    move-object v5, p1

    move v6, p2

    move-object v7, p3

    invoke-direct/range {v2 .. v7}, Lcom/mixpanel/android/mpmetrics/g;-><init>(Landroid/content/Context;Ljava/util/concurrent/Future;Ljava/lang/String;ZLorg/json/JSONObject;)V

    .line 11
    invoke-static {p0, v9}, Lcom/mixpanel/android/mpmetrics/g;->T(Landroid/content/Context;Lcom/mixpanel/android/mpmetrics/g;)V

    .line 12
    invoke-interface {v0, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v2, v9

    .line 13
    :cond_3
    invoke-static {p0}, Lcom/mixpanel/android/mpmetrics/g;->o(Landroid/content/Context;)V

    .line 14
    monitor-exit v1

    return-object v2

    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_4
    :goto_0
    return-object v0
.end method

.method private I(Ljava/lang/String;ZZ)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    const-string p1, "MixpanelAPI.API"

    const-string p2, "Can\'t identify with null distinct_id."

    .line 2
    invoke-static {p1, p2}, Lcom/mixpanel/android/util/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/i;->m()Ljava/lang/String;

    move-result-object v1

    .line 5
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v2, v1}, Lcom/mixpanel/android/mpmetrics/i;->N(Ljava/lang/String;)V

    .line 6
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v2, p1}, Lcom/mixpanel/android/mpmetrics/i;->Q(Ljava/lang/String;)V

    if-eqz p2, :cond_2

    .line 7
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {p2}, Lcom/mixpanel/android/mpmetrics/i;->F()V

    .line 8
    :cond_2
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {p2}, Lcom/mixpanel/android/mpmetrics/i;->r()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_3

    .line 9
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {p2}, Lcom/mixpanel/android/mpmetrics/i;->m()Ljava/lang/String;

    move-result-object p2

    .line 10
    :cond_3
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->h:Lcom/mixpanel/android/mpmetrics/d;

    invoke-virtual {v2, p2}, Lcom/mixpanel/android/mpmetrics/d;->e(Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p2, :cond_4

    .line 12
    :try_start_1
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "$anon_distinct_id"

    .line 13
    invoke-virtual {p2, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "$identify"

    .line 14
    invoke-virtual {p0, v1, p2}, Lcom/mixpanel/android/mpmetrics/g;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 15
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->J()Z

    move-result p2

    if-eqz p2, :cond_4

    .line 16
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p2, v1}, Lcom/mixpanel/android/mpmetrics/i;->U(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    :try_start_2
    const-string p2, "MixpanelAPI.API"

    const-string v1, "Could not track $identify event"

    .line 17
    invoke-static {p2, v1}, Lcom/mixpanel/android/util/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    :goto_0
    if-eqz p3, :cond_5

    .line 18
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->e:Lcom/mixpanel/android/mpmetrics/g$i;

    invoke-static {p2, p1}, Lcom/mixpanel/android/mpmetrics/g$i;->m(Lcom/mixpanel/android/mpmetrics/g$i;Ljava/lang/String;)V

    .line 19
    :cond_5
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method private J()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->w()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private K(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x5f

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private Q(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v1, Lcom/mixpanel/android/mpmetrics/a$g;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-direct {v1, p1, v2}, Lcom/mixpanel/android/mpmetrics/a$g;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->q(Lcom/mixpanel/android/mpmetrics/a$g;)V

    return-void
.end method

.method private R(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const-string v0, "$group_key"

    .line 2
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "$group_id"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v1, Lcom/mixpanel/android/mpmetrics/a$c;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-direct {v1, p1, v2}, Lcom/mixpanel/android/mpmetrics/a$c;-><init>(Lorg/json/JSONObject;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->j(Lcom/mixpanel/android/mpmetrics/a$c;)V

    goto :goto_0

    :cond_1
    const-string p1, "MixpanelAPI.API"

    const-string v0, "Attempt to update group without key and value--this should not happen."

    .line 4
    invoke-static {p1, v0}, Lcom/mixpanel/android/util/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method private S(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v1, Lcom/mixpanel/android/mpmetrics/a$f;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-direct {v1, p1, v2}, Lcom/mixpanel/android/mpmetrics/a$f;-><init>(Lorg/json/JSONObject;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->o(Lcom/mixpanel/android/mpmetrics/a$f;)V

    return-void
.end method

.method private static T(Landroid/content/Context;Lcom/mixpanel/android/mpmetrics/g;)V
    .locals 10

    const-string v0, "To enable App Links tracking, add implementation \'androidx.localbroadcastmanager:localbroadcastmanager:1.0.0\': "

    const-string v1, "MixpanelAPI.AL"

    :try_start_0
    const-string v2, "u.f.a.a"

    .line 1
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v3, "getInstance"

    const/4 v4, 0x1

    new-array v5, v4, [Ljava/lang/Class;

    .line 2
    const-class v6, Landroid/content/Context;

    const/4 v7, 0x0

    aput-object v6, v5, v7

    invoke-virtual {v2, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    const-string v5, "registerReceiver"

    const/4 v6, 0x2

    new-array v8, v6, [Ljava/lang/Class;

    .line 3
    const-class v9, Landroid/content/BroadcastReceiver;

    aput-object v9, v8, v7

    const-class v9, Landroid/content/IntentFilter;

    aput-object v9, v8, v4

    invoke-virtual {v2, v5, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v5, 0x0

    new-array v8, v4, [Ljava/lang/Object;

    aput-object p0, v8, v7

    .line 4
    invoke-virtual {v3, v5, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    new-array v3, v6, [Ljava/lang/Object;

    .line 5
    new-instance v5, Lcom/mixpanel/android/mpmetrics/g$d;

    invoke-direct {v5, p1}, Lcom/mixpanel/android/mpmetrics/g$d;-><init>(Lcom/mixpanel/android/mpmetrics/g;)V

    aput-object v5, v3, v7

    new-instance p1, Landroid/content/IntentFilter;

    const-string v5, "com.parse.bolts.measurement_event"

    invoke-direct {p1, v5}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    aput-object p1, v3, v4

    invoke-virtual {v2, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    .line 6
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "App Links tracking will not be enabled due to this exception: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/IllegalAccessException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catch_1
    move-exception p0

    .line 7
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/NoSuchMethodException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catch_2
    move-exception p0

    .line 8
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/ClassNotFoundException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catch_3
    move-exception p0

    const-string p1, "Failed to invoke LocalBroadcastManager.registerReceiver() -- App Links tracking will not be enabled due to this exception"

    .line 9
    invoke-static {v1, p1, p0}, Lcom/mixpanel/android/util/c;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method static synthetic a(Lcom/mixpanel/android/mpmetrics/g;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    return-object p0
.end method

.method private a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->D()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "$lib_version"

    const-string v2, "mp_lib"

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    .line 2
    :try_start_0
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 3
    :try_start_1
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v3, v4

    goto :goto_0

    :catch_0
    nop

    goto :goto_1

    :catch_1
    move-object v4, v3

    goto :goto_1

    :cond_0
    move-object v0, v3

    :goto_0
    move-object v4, v3

    move-object v3, v0

    .line 4
    :goto_1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    if-eqz v4, :cond_1

    goto :goto_2

    :cond_1
    const-string v4, "Android"

    .line 5
    :goto_2
    invoke-virtual {v0, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "distinct_id"

    .line 6
    invoke-virtual {v0, v2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz v3, :cond_2

    goto :goto_3

    :cond_2
    const-string v3, "6.3.0"

    .line 7
    :goto_3
    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "DevX"

    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "Project Token"

    .line 9
    invoke-virtual {v0, v1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz p4, :cond_3

    .line 10
    invoke-virtual {p4}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    .line 11
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 12
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 13
    invoke-virtual {p4, v3}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_4

    .line 14
    :cond_3
    new-instance p4, Lcom/mixpanel/android/mpmetrics/a$a;

    invoke-direct {p4, p1, v0, p2}, Lcom/mixpanel/android/mpmetrics/a$a;-><init>(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V

    .line 15
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    invoke-virtual {v0, p4}, Lcom/mixpanel/android/mpmetrics/a;->f(Lcom/mixpanel/android/mpmetrics/a$a;)V

    if-eqz p5, :cond_4

    .line 16
    new-instance p4, Lorg/json/JSONObject;

    invoke-direct {p4}, Lorg/json/JSONObject;-><init>()V

    .line 17
    new-instance p5, Lorg/json/JSONObject;

    invoke-direct {p5}, Lorg/json/JSONObject;-><init>()V

    .line 18
    invoke-virtual {p5, p1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string p1, "$add"

    .line 19
    invoke-virtual {p4, p1, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "$token"

    .line 20
    invoke-virtual {p4, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "$distinct_id"

    .line 21
    invoke-virtual {p4, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 22
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    new-instance p3, Lcom/mixpanel/android/mpmetrics/a$f;

    invoke-direct {p3, p4, p2}, Lcom/mixpanel/android/mpmetrics/a$f;-><init>(Lorg/json/JSONObject;Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Lcom/mixpanel/android/mpmetrics/a;->o(Lcom/mixpanel/android/mpmetrics/a$f;)V

    .line 23
    :cond_4
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    new-instance p3, Lcom/mixpanel/android/mpmetrics/a$b;

    const/4 p4, 0x0

    invoke-direct {p3, p2, p4}, Lcom/mixpanel/android/mpmetrics/a$b;-><init>(Ljava/lang/String;Z)V

    invoke-virtual {p1, p3}, Lcom/mixpanel/android/mpmetrics/a;->p(Lcom/mixpanel/android/mpmetrics/a$b;)V

    return-void
.end method

.method static synthetic b(Lcom/mixpanel/android/mpmetrics/g;)Lcom/mixpanel/android/mpmetrics/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g;->l:Lcom/mixpanel/android/mpmetrics/j;

    return-object p0
.end method

.method static synthetic c(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/mixpanel/android/mpmetrics/g;->R(Lorg/json/JSONObject;)V

    return-void
.end method

.method static synthetic d(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->K(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic e(Lcom/mixpanel/android/mpmetrics/g;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g;->f:Ljava/util/Map;

    return-object p0
.end method

.method static synthetic f(Lcom/mixpanel/android/mpmetrics/g;)Lcom/mixpanel/android/mpmetrics/g$i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g;->e:Lcom/mixpanel/android/mpmetrics/g$i;

    return-object p0
.end method

.method static synthetic g(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/mixpanel/android/mpmetrics/g;->Q(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic h(Lcom/mixpanel/android/mpmetrics/g;)Lcom/mixpanel/android/mpmetrics/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    return-object p0
.end method

.method static synthetic i(Lcom/mixpanel/android/mpmetrics/g;)Lcom/mixpanel/android/mpmetrics/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g;->h:Lcom/mixpanel/android/mpmetrics/d;

    return-object p0
.end method

.method static synthetic j(Lcom/mixpanel/android/mpmetrics/g;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/mixpanel/android/mpmetrics/g;->i:Ljava/util/Map;

    return-object p0
.end method

.method private j0()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/i;->j(Ljava/lang/String;)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2, v0}, Lcom/mixpanel/android/mpmetrics/i;->P(Ljava/lang/String;I)V

    .line 3
    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "Debug Launch Count"

    .line 4
    invoke-virtual {v7, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 5
    iget-object v6, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    const-string v4, "SDK Debug Launch"

    const-string v5, "metrics-1"

    const/4 v8, 0x1

    move-object v3, p0

    invoke-direct/range {v3 .. v8}, Lcom/mixpanel/android/mpmetrics/g;->a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Z)V

    return-void
.end method

.method static synthetic k(Lcom/mixpanel/android/mpmetrics/g;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/mixpanel/android/mpmetrics/g;->S(Lorg/json/JSONObject;)V

    return-void
.end method

.method private l0()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->j0()V

    .line 2
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->m0()V

    return-void
.end method

.method private m0()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/i;->w(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/i;->z(Ljava/lang/String;)Z

    move-result v0

    add-int/lit8 v0, v0, 0x0

    .line 3
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->y(Ljava/lang/String;)Z

    move-result v1

    add-int/2addr v0, v1

    .line 4
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->x(Ljava/lang/String;)Z

    move-result v1

    add-int/2addr v0, v1

    .line 5
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->A(Ljava/lang/String;)Z

    move-result v1

    add-int/2addr v0, v1

    .line 6
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 7
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->z(Ljava/lang/String;)Z

    move-result v1

    const-string v2, "Tracked"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 8
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->y(Ljava/lang/String;)Z

    move-result v1

    const-string v2, "Identified"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 9
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->x(Ljava/lang/String;)Z

    move-result v1

    const-string v2, "Aliased"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 10
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->A(Ljava/lang/String;)Z

    move-result v1

    const-string v2, "Used People"

    invoke-virtual {v5, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const/4 v1, 0x3

    if-lt v0, v1, :cond_1

    .line 11
    iget-object v4, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    const/4 v6, 0x1

    const-string v2, "SDK Implemented"

    const-string v3, "metrics-1"

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, Lcom/mixpanel/android/mpmetrics/g;->a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Z)V

    .line 12
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/i;->R(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method static n(Lcom/mixpanel/android/mpmetrics/g$g;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/mixpanel/android/mpmetrics/g;->m:Ljava/util/Map;

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v1, Lcom/mixpanel/android/mpmetrics/g;->m:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    .line 3
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/mixpanel/android/mpmetrics/g;

    .line 4
    invoke-interface {p0, v3}, Lcom/mixpanel/android/mpmetrics/g$g;->a(Lcom/mixpanel/android/mpmetrics/g;)V

    goto :goto_0

    .line 5
    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method private static o(Landroid/content/Context;)V
    .locals 10

    const-string v0, "Please install the Bolts library >= 1.1.2 to track App Links: "

    .line 1
    instance-of v1, p0, Landroid/app/Activity;

    const-string v2, "MixpanelAPI.AL"

    if-eqz v1, :cond_0

    :try_start_0
    const-string v1, "bolts.AppLinks"

    .line 2
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 3
    move-object v3, p0

    check-cast v3, Landroid/app/Activity;

    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    const-string v4, "getTargetUrlFromInboundIntent"

    const/4 v5, 0x2

    new-array v6, v5, [Ljava/lang/Class;

    .line 4
    const-class v7, Landroid/content/Context;

    const/4 v8, 0x0

    aput-object v7, v6, v8

    const-class v7, Landroid/content/Intent;

    const/4 v9, 0x1

    aput-object v7, v6, v9

    invoke-virtual {v1, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v4, 0x0

    new-array v5, v5, [Ljava/lang/Object;

    aput-object p0, v5, v8

    aput-object v3, v5, v9

    .line 5
    invoke-virtual {v1, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unable to detect inbound App Links: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/IllegalAccessException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catch_1
    move-exception p0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/NoSuchMethodException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catch_2
    move-exception p0

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/ClassNotFoundException;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catch_3
    move-exception p0

    const-string v0, "Failed to invoke bolts.AppLinks.getTargetUrlFromInboundIntent() -- Unable to detect inbound App Links"

    .line 9
    invoke-static {v2, v0, p0}, Lcom/mixpanel/android/util/c;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_0
    const-string p0, "Context is not an instance of Activity. To detect inbound App Links, pass an instance of an Activity to getInstance."

    .line 10
    invoke-static {v2, p0}, Lcom/mixpanel/android/util/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public static z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-static {p0, p1, v0, v1}, Lcom/mixpanel/android/mpmetrics/g;->A(Landroid/content/Context;Ljava/lang/String;ZLorg/json/JSONObject;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public B()Lcom/mixpanel/android/mpmetrics/g$h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->e:Lcom/mixpanel/android/mpmetrics/g$i;

    return-object v0
.end method

.method C(Landroid/content/Context;Ljava/util/concurrent/Future;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/i;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Future<",
            "Landroid/content/SharedPreferences;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/mixpanel/android/mpmetrics/i;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/mixpanel/android/mpmetrics/g$c;

    invoke-direct {v0, p0}, Lcom/mixpanel/android/mpmetrics/g$c;-><init>(Lcom/mixpanel/android/mpmetrics/g;)V

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "com.mixpanel.android.mpmetrics.MixpanelAPI_"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 3
    sget-object v2, Lcom/mixpanel/android/mpmetrics/g;->n:Lcom/mixpanel/android/mpmetrics/k;

    invoke-virtual {v2, p1, v1, v0}, Lcom/mixpanel/android/mpmetrics/k;->a(Landroid/content/Context;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/k$b;)Ljava/util/concurrent/Future;

    move-result-object v0

    .line 4
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "com.mixpanel.android.mpmetrics.MixpanelAPI.TimeEvents_"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    .line 5
    sget-object v1, Lcom/mixpanel/android/mpmetrics/g;->n:Lcom/mixpanel/android/mpmetrics/k;

    const/4 v2, 0x0

    invoke-virtual {v1, p1, p3, v2}, Lcom/mixpanel/android/mpmetrics/k;->a(Landroid/content/Context;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/k$b;)Ljava/util/concurrent/Future;

    move-result-object p3

    .line 6
    sget-object v1, Lcom/mixpanel/android/mpmetrics/g;->n:Lcom/mixpanel/android/mpmetrics/k;

    const-string v3, "com.mixpanel.android.mpmetrics.Mixpanel"

    invoke-virtual {v1, p1, v3, v2}, Lcom/mixpanel/android/mpmetrics/k;->a(Landroid/content/Context;Ljava/lang/String;Lcom/mixpanel/android/mpmetrics/k$b;)Ljava/util/concurrent/Future;

    move-result-object p1

    .line 7
    new-instance v1, Lcom/mixpanel/android/mpmetrics/i;

    invoke-direct {v1, p2, v0, p3, p1}, Lcom/mixpanel/android/mpmetrics/i;-><init>(Ljava/util/concurrent/Future;Ljava/util/concurrent/Future;Ljava/util/concurrent/Future;Ljava/util/concurrent/Future;)V

    return-object v1
.end method

.method public D()Lorg/json/JSONObject;
    .locals 2

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v1, v0}, Lcom/mixpanel/android/mpmetrics/i;->d(Lorg/json/JSONObject;)V

    return-object v0
.end method

.method protected E()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->n()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public F()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/i;->q(Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public G(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0, v0}, Lcom/mixpanel/android/mpmetrics/g;->I(Ljava/lang/String;ZZ)V

    return-void
.end method

.method public H(Ljava/lang/String;Z)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, v0, p2}, Lcom/mixpanel/android/mpmetrics/g;->I(Ljava/lang/String;ZZ)V

    return-void
.end method

.method L()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/f;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->s()V

    :cond_0
    return-void
.end method

.method M()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->l:Lcom/mixpanel/android/mpmetrics/j;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/j;->d()V

    return-void
.end method

.method public N()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v0}, Lcom/mixpanel/android/mpmetrics/g;->O(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method

.method public O(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Lcom/mixpanel/android/mpmetrics/i;->Z(ZLjava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p0, p1}, Lcom/mixpanel/android/mpmetrics/g;->G(Ljava/lang/String;)V

    :cond_0
    const-string p1, "$opt_in"

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method

.method public P()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->u()Lcom/mixpanel/android/mpmetrics/a;

    move-result-object v0

    new-instance v1, Lcom/mixpanel/android/mpmetrics/a$d;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-direct {v1, v2}, Lcom/mixpanel/android/mpmetrics/a$d;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->e(Lcom/mixpanel/android/mpmetrics/a$d;)V

    .line 2
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0}, Lcom/mixpanel/android/mpmetrics/g$h;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0}, Lcom/mixpanel/android/mpmetrics/g$h;->l()V

    .line 4
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0}, Lcom/mixpanel/android/mpmetrics/g$h;->f()V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->f()V

    .line 6
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 8
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v1}, Lcom/mixpanel/android/mpmetrics/i;->i()V

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->g()V

    .line 11
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    const/4 v1, 0x1

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lcom/mixpanel/android/mpmetrics/i;->Z(ZLjava/lang/String;)V

    return-void

    :catchall_0
    move-exception v1

    .line 12
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method U()V
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0xe
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0xe

    if-lt v0, v1, :cond_1

    .line 2
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, Landroid/app/Application;

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Landroid/app/Application;

    .line 4
    new-instance v1, Lcom/mixpanel/android/mpmetrics/h;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-direct {v1, p0, v2}, Lcom/mixpanel/android/mpmetrics/h;-><init>(Lcom/mixpanel/android/mpmetrics/g;Lcom/mixpanel/android/mpmetrics/f;)V

    iput-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->k:Lcom/mixpanel/android/mpmetrics/h;

    .line 5
    invoke-virtual {v0, v1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    goto :goto_0

    :cond_0
    const-string v0, "MixpanelAPI.API"

    const-string v1, "Context is not an Application, Mixpanel won\'t be able to automatically flush on an app background."

    .line 6
    invoke-static {v0, v1}, Lcom/mixpanel/android/util/c;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public V(Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0, p1}, Lcom/mixpanel/android/mpmetrics/i;->K(Lorg/json/JSONObject;)V

    return-void
.end method

.method public W(Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0, p1}, Lcom/mixpanel/android/mpmetrics/i;->L(Lorg/json/JSONObject;)V

    return-void
.end method

.method public X(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Lcom/mixpanel/android/mpmetrics/g$b;

    invoke-direct {v0, p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g$b;-><init>(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/mixpanel/android/mpmetrics/g;->p0(Lcom/mixpanel/android/mpmetrics/l;)V

    return-void
.end method

.method public Y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->f()V

    .line 2
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->u()Lcom/mixpanel/android/mpmetrics/a;

    move-result-object v0

    new-instance v1, Lcom/mixpanel/android/mpmetrics/a$d;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-direct {v1, v2}, Lcom/mixpanel/android/mpmetrics/a$d;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->c(Lcom/mixpanel/android/mpmetrics/a$d;)V

    .line 3
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->x()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/mixpanel/android/mpmetrics/g;->H(Ljava/lang/String;Z)V

    .line 4
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->s()V

    return-void
.end method

.method Z()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/f;->d()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public b0(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v0, p1}, Lcom/mixpanel/android/mpmetrics/f;->w(Z)V

    .line 2
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 3
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->J()Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    const-string v0, "Logging Enabled"

    .line 4
    invoke-virtual {v5, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v2, "Toggle SDK Logging"

    const-string v3, "metrics-1"

    .line 5
    iget-object v4, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    const/4 v6, 0x1

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, Lcom/mixpanel/android/mpmetrics/g;->a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 6
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    :cond_0
    :goto_0
    return-void
.end method

.method public c0(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    invoke-virtual {p0, p1, v0}, Lcom/mixpanel/android/mpmetrics/g;->d0(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public d0(Ljava/lang/String;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 3
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const-string v2, "MixpanelAPI.API"

    if-eqz v1, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1

    const-string v1, "groupID must be non-null"

    .line 4
    invoke-static {v2, v1}, Lcom/mixpanel/android/util/c;->k(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_0

    .line 6
    :cond_2
    :try_start_0
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p2, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/mixpanel/android/mpmetrics/g;->V(Lorg/json/JSONObject;)V

    .line 7
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->e:Lcom/mixpanel/android/mpmetrics/g$i;

    invoke-virtual {p2, p1, v0}, Lcom/mixpanel/android/mpmetrics/g$i;->p(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    const-string p1, "groupKey must be non-null"

    .line 8
    invoke-static {v2, p1}, Lcom/mixpanel/android/util/c;->k(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public e0(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v0, p1}, Lcom/mixpanel/android/mpmetrics/f;->D(Ljava/lang/String;)V

    return-void
.end method

.method public f0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->c:Lcom/mixpanel/android/mpmetrics/f;

    invoke-virtual {v0, p1}, Lcom/mixpanel/android/mpmetrics/f;->E(Z)V

    return-void
.end method

.method public g0(Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 3
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    monitor-enter v2

    .line 4
    :try_start_0
    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-interface {v3, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v3, p1, v0}, Lcom/mixpanel/android/mpmetrics/i;->e(Ljava/lang/String;Ljava/lang/Long;)V

    .line 6
    monitor-exit v2

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/mixpanel/android/mpmetrics/g;->i0(Ljava/lang/String;Lorg/json/JSONObject;Z)V

    return-void
.end method

.method protected i0(Ljava/lang/String;Lorg/json/JSONObject;Z)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-nez v0, :cond_7

    if-eqz p3, :cond_0

    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->h:Lcom/mixpanel/android/mpmetrics/d;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/d;->f()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_3

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    .line 4
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v2, p1}, Lcom/mixpanel/android/mpmetrics/i;->M(Ljava/lang/String;)V

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    :try_start_1
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 8
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->t()Ljava/util/Map;

    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 10
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 11
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 12
    invoke-virtual {v5, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0, v5}, Lcom/mixpanel/android/mpmetrics/i;->d(Lorg/json/JSONObject;)V

    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    long-to-double v2, v2

    const-wide v6, 0x408f400000000000L    # 1000.0

    div-double/2addr v2, v6

    .line 15
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->x()Ljava/lang/String;

    move-result-object v0

    .line 16
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->v()Ljava/lang/String;

    move-result-object v4

    .line 17
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->E()Ljava/lang/String;

    move-result-object v8

    const-string v9, "time"

    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    invoke-virtual {v5, v9, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v9, "distinct_id"

    .line 19
    invoke-virtual {v5, v9, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "$had_persisted_distinct_id"

    .line 20
    iget-object v9, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v9}, Lcom/mixpanel/android/mpmetrics/i;->o()Z

    move-result v9

    invoke-virtual {v5, v0, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    if-eqz v4, :cond_2

    const-string v0, "$device_id"

    .line 21
    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2
    if-eqz v8, :cond_3

    const-string v0, "$user_id"

    .line 22
    invoke-virtual {v5, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_3
    if-eqz v1, :cond_4

    .line 23
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    long-to-double v0, v0

    div-double/2addr v0, v6

    sub-double/2addr v2, v0

    const-string v0, "$duration"

    .line 24
    invoke-virtual {v5, v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    :cond_4
    if-eqz p2, :cond_5

    .line 25
    invoke-virtual {p2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    .line 26
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 28
    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1

    .line 29
    :cond_5
    new-instance p2, Lcom/mixpanel/android/mpmetrics/a$a;

    iget-object v6, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->l:Lcom/mixpanel/android/mpmetrics/j;

    .line 30
    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/j;->a()Lorg/json/JSONObject;

    move-result-object v8

    move-object v3, p2

    move-object v4, p1

    move v7, p3

    invoke-direct/range {v3 .. v8}, Lcom/mixpanel/android/mpmetrics/a$a;-><init>(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;ZLorg/json/JSONObject;)V

    .line 31
    iget-object p3, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    invoke-virtual {p3, p2}, Lcom/mixpanel/android/mpmetrics/a;->f(Lcom/mixpanel/android/mpmetrics/a$a;)V

    .line 32
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->J()Z

    move-result p2

    if-eqz p2, :cond_6

    const-string p2, "$"

    .line 33
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_6

    .line 34
    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object p3, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p2, p3}, Lcom/mixpanel/android/mpmetrics/i;->V(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p2

    const-string p3, "MixpanelAPI.API"

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Exception tracking event "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1, p2}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_6
    :goto_2
    return-void

    :catchall_0
    move-exception p1

    .line 36
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_7
    :goto_3
    return-void
.end method

.method public k0(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p2, :cond_1

    const/4 p2, 0x0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    goto :goto_0

    .line 3
    :cond_1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {p0, p1, v0}, Lcom/mixpanel/android/mpmetrics/g;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p1, "MixpanelAPI.API"

    const-string p2, "Can\'t have null keys in the properties of trackMap!"

    .line 4
    invoke-static {p1, p2}, Lcom/mixpanel/android/util/c;->k(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public l(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Lcom/mixpanel/android/mpmetrics/g$a;

    invoke-direct {v0, p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g$a;-><init>(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/mixpanel/android/mpmetrics/g;->p0(Lcom/mixpanel/android/mpmetrics/l;)V

    .line 3
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->e:Lcom/mixpanel/android/mpmetrics/g$i;

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v1, p2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g$i;->b(Ljava/lang/String;Lorg/json/JSONArray;)V

    return-void
.end method

.method public m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p2, :cond_1

    .line 2
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->x()Ljava/lang/String;

    move-result-object p2

    .line 3
    :cond_1
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "MixpanelAPI.API"

    if-eqz v0, :cond_2

    .line 4
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Attempted to alias identical distinct_ids "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". Alias message will not be sent."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lcom/mixpanel/android/util/c;->k(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 5
    :cond_2
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "alias"

    .line 6
    invoke-virtual {v0, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "original"

    .line 7
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "$create_alias"

    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/mixpanel/android/mpmetrics/g;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 9
    invoke-direct {p0}, Lcom/mixpanel/android/mpmetrics/g;->J()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 10
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    iget-object p2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/i;->T(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string p2, "Failed to alias"

    .line 11
    invoke-static {v1, p2, p1}, Lcom/mixpanel/android/util/c;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->s()V

    return-void
.end method

.method public n0(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p3, :cond_1

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->k0(Ljava/lang/String;Ljava/util/Map;)V

    goto :goto_1

    :cond_1
    if-nez p2, :cond_2

    .line 3
    invoke-virtual {p0, p1, p3}, Lcom/mixpanel/android/mpmetrics/g;->k0(Ljava/lang/String;Ljava/util/Map;)V

    goto :goto_1

    .line 4
    :cond_2
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_3
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 5
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 6
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 7
    :cond_4
    invoke-virtual {p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->k0(Ljava/lang/String;Ljava/util/Map;)V

    :goto_1
    return-void
.end method

.method public o0(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0, p1}, Lcom/mixpanel/android/mpmetrics/i;->c0(Ljava/lang/String;)V

    return-void
.end method

.method public p()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->h()V

    return-void
.end method

.method public p0(Lcom/mixpanel/android/mpmetrics/l;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0, p1}, Lcom/mixpanel/android/mpmetrics/i;->d0(Lcom/mixpanel/android/mpmetrics/l;)V

    return-void
.end method

.method q(Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/d;
    .locals 2

    .line 1
    new-instance v0, Lcom/mixpanel/android/mpmetrics/d;

    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Lcom/mixpanel/android/mpmetrics/d;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    return-object v0
.end method

.method public r(Ljava/lang/String;)D
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 2
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    monitor-enter v2

    .line 3
    :try_start_0
    iget-object v3, p0, Lcom/mixpanel/android/mpmetrics/g;->j:Ljava/util/Map;

    invoke-interface {v3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    .line 4
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    long-to-double v0, v0

    :goto_0
    return-wide v0

    :catchall_0
    move-exception p1

    .line 6
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public s()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v1, Lcom/mixpanel/android/mpmetrics/a$b;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    invoke-direct {v1, v2}, Lcom/mixpanel/android/mpmetrics/a$b;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->p(Lcom/mixpanel/android/mpmetrics/a$b;)V

    return-void
.end method

.method protected t()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->b:Lcom/mixpanel/android/mpmetrics/a;

    new-instance v1, Lcom/mixpanel/android/mpmetrics/a$b;

    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->d:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lcom/mixpanel/android/mpmetrics/a$b;-><init>(Ljava/lang/String;Z)V

    invoke-virtual {v0, v1}, Lcom/mixpanel/android/mpmetrics/a;->p(Lcom/mixpanel/android/mpmetrics/a$b;)V

    return-void
.end method

.method u()Lcom/mixpanel/android/mpmetrics/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    invoke-static {v0}, Lcom/mixpanel/android/mpmetrics/a;->h(Landroid/content/Context;)Lcom/mixpanel/android/mpmetrics/a;

    move-result-object v0

    return-object v0
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->k()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method w()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->a:Landroid/content/Context;

    return-object v0
.end method

.method public x()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/mixpanel/android/mpmetrics/g;->g:Lcom/mixpanel/android/mpmetrics/i;

    invoke-virtual {v0}, Lcom/mixpanel/android/mpmetrics/i;->m()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public y(Ljava/lang/String;Ljava/lang/Object;)Lcom/mixpanel/android/mpmetrics/g$e;
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->K(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/mixpanel/android/mpmetrics/g;->f:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/mixpanel/android/mpmetrics/g$f;

    if-nez v1, :cond_0

    .line 3
    new-instance v1, Lcom/mixpanel/android/mpmetrics/g$f;

    invoke-direct {v1, p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g$f;-><init>(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    iget-object v2, p0, Lcom/mixpanel/android/mpmetrics/g;->f:Ljava/util/Map;

    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    :cond_0
    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/g$f;->g(Lcom/mixpanel/android/mpmetrics/g$f;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1}, Lcom/mixpanel/android/mpmetrics/g$f;->h(Lcom/mixpanel/android/mpmetrics/g$f;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    .line 6
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "groups map key collision "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "MixpanelAPI.API"

    invoke-static {v2, v1}, Lcom/mixpanel/android/util/c;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    new-instance v1, Lcom/mixpanel/android/mpmetrics/g$f;

    invoke-direct {v1, p0, p1, p2}, Lcom/mixpanel/android/mpmetrics/g$f;-><init>(Lcom/mixpanel/android/mpmetrics/g;Ljava/lang/String;Ljava/lang/Object;)V

    .line 8
    iget-object p1, p0, Lcom/mixpanel/android/mpmetrics/g;->f:Ljava/util/Map;

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object v1
.end method
