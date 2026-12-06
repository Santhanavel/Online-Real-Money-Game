.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/k;
.super Ljava/lang/Object;
.source "DevicePersonalizationInfoProvider.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/info_providers/j;


# instance fields
.field private final a:Landroid/media/RingtoneManager;

.field private final b:Landroid/content/res/AssetManager;

.field private final c:Landroid/content/res/Configuration;


# direct methods
.method public constructor <init>(Landroid/media/RingtoneManager;Landroid/content/res/AssetManager;Landroid/content/res/Configuration;)V
    .locals 1

    const-string v0, "ringtoneManager"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assetManager"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k;->a:Landroid/media/RingtoneManager;

    .line 3
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k;->b:Landroid/content/res/AssetManager;

    .line 4
    iput-object p3, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k;->c:Landroid/content/res/Configuration;

    return-void
.end method

.method public static final synthetic f(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)Landroid/content/res/AssetManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k;->b:Landroid/content/res/AssetManager;

    return-object p0
.end method

.method public static final synthetic g(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)Landroid/content/res/Configuration;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k;->c:Landroid/content/res/Configuration;

    return-object p0
.end method

.method public static final synthetic h(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)Landroid/media/RingtoneManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k;->a:Landroid/media/RingtoneManager;

    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/info_providers/k$d;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/k$d;

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/k$c;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/k$c;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)V

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public c()[Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/k$a;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/k$a;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)V

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getDefault().language"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/k$b;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/k$b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)V

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method
