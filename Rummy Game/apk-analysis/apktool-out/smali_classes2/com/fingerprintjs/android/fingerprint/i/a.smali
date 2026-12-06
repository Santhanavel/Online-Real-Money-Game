.class public final Lcom/fingerprintjs/android/fingerprint/i/a;
.super Ljava/lang/Object;
.source "AndroidIdProvider.kt"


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
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/i/a;->a:Landroid/content/ContentResolver;

    return-void
.end method

.method public static final synthetic a(Lcom/fingerprintjs/android/fingerprint/i/a;)Landroid/content/ContentResolver;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/i/a;->a:Landroid/content/ContentResolver;

    return-object p0
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HardwareIds"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/i/a$a;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/i/a$a;-><init>(Lcom/fingerprintjs/android/fingerprint/i/a;)V

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method
