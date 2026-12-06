.class final Lcom/fingerprintjs/android/fingerprint/info_providers/k$b;
.super Lkotlin/u/d/m;
.source "DevicePersonalizationInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/k;->e()Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/info_providers/k;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k$b;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/k;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/k$b;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/k;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/k;->g(Lcom/fingerprintjs/android/fingerprint/info_providers/k;)Landroid/content/res/Configuration;

    move-result-object v0

    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    move-result-object v0

    const-string v1, "configuration.locale.country"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/k$b;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
