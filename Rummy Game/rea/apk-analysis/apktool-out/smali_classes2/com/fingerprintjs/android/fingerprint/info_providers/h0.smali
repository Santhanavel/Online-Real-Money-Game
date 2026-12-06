.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/h0;
.super Ljava/lang/Object;
.source "SettingsInfoProvider.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/info_providers/g0;


# instance fields
.field private final a:Landroid/content/ContentResolver;


# direct methods
.method public constructor <init>(Landroid/content/ContentResolver;)V
    .locals 1

    const-string v0, "contentResolver"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->a:Landroid/content/ContentResolver;

    return-void
.end method

.method public static final synthetic s(Lcom/fingerprintjs/android/fingerprint/info_providers/h0;)Landroid/content/ContentResolver;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->a:Landroid/content/ContentResolver;

    return-object p0
.end method

.method private final t(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$a;

    invoke-direct {v0, p0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$a;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/h0;Ljava/lang/String;)V

    const-string p1, ""

    invoke-static {v0, p1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method private final u(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$b;

    invoke-direct {v0, p0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/h0;Ljava/lang/String;)V

    const-string p1, ""

    invoke-static {v0, p1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method private final v(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;

    invoke-direct {v0, p0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/h0;Ljava/lang/String;)V

    const-string p1, ""

    invoke-static {v0, p1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    const-string v0, "adb_enabled"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    const-string v0, "date_format"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    const-string v0, "end_button_behavior"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "default_input_method"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    const-string v0, "accessibility_enabled"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    const-string v0, "transition_animation_scale"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    const-string v0, "rtt_calling_mode"

    .line 2
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, ""

    :goto_0
    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    const-string v0, "auto_punctuate"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    const-string v0, "alarm_alert"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    const-string v0, "http_proxy"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    const-string v0, "font_scale"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    const-string v0, "screen_off_timeout"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    const-string v0, "auto_replace"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    const-string v0, "window_animation_scale"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public o()Ljava/lang/String;
    .locals 1

    const-string v0, "development_settings_enabled"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public p()Ljava/lang/String;
    .locals 1

    const-string v0, "data_roaming"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public q()Ljava/lang/String;
    .locals 1

    const-string v0, "touch_exploration_enabled"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    const-string v0, "time_12_24"

    .line 1
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
