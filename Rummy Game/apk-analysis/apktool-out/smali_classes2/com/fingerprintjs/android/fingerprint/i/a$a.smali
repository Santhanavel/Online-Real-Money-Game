.class final Lcom/fingerprintjs/android/fingerprint/i/a$a;
.super Lkotlin/u/d/m;
.source "AndroidIdProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/i/a;->b()Ljava/lang/String;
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
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/i/a;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/i/a;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/i/a$a;->a:Lcom/fingerprintjs/android/fingerprint/i/a;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/i/a$a;->a:Lcom/fingerprintjs/android/fingerprint/i/a;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/i/a;->a(Lcom/fingerprintjs/android/fingerprint/i/a;)Landroid/content/ContentResolver;

    move-result-object v0

    const-string v1, "android_id"

    .line 2
    invoke-static {v0, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "getString(\n                contentResolver,\n                Settings.Secure.ANDROID_ID\n            )"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/i/a$a;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
