.class final Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;
.super Lkotlin/u/d/m;
.source "SettingsInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->v(Ljava/lang/String;)Ljava/lang/String;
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
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/info_providers/h0;

.field final synthetic b:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/h0;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/h0;

    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;->b:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/h0;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;->s(Lcom/fingerprintjs/android/fingerprint/info_providers/h0;)Landroid/content/ContentResolver;

    move-result-object v0

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;->b:Ljava/lang/String;

    invoke-static {v0, v1}, Landroid/provider/Settings$System;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "getString(contentResolver, key)"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0$c;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
