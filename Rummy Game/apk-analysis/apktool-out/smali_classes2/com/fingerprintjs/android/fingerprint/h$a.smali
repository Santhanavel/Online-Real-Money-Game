.class public final Lcom/fingerprintjs/android/fingerprint/h$a;
.super Ljava/lang/Object;
.source "FingerprinterImpl.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/h;->e(Lkotlin/u/c/l;Lcom/fingerprintjs/android/fingerprint/h;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field final synthetic b:Lcom/fingerprintjs/android/fingerprint/h;

.field final synthetic c:Ljava/lang/StringBuilder;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/h;Ljava/lang/StringBuilder;)V
    .locals 1

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/h$a;->b:Lcom/fingerprintjs/android/fingerprint/h;

    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/h$a;->c:Ljava/lang/StringBuilder;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object p1, p0, Lcom/fingerprintjs/android/fingerprint/h$a;->b:Lcom/fingerprintjs/android/fingerprint/h;

    invoke-static {p1}, Lcom/fingerprintjs/android/fingerprint/h;->c(Lcom/fingerprintjs/android/fingerprint/h;)Lcom/fingerprintjs/android/fingerprint/c;

    move-result-object p1

    invoke-virtual {p1}, Lcom/fingerprintjs/android/fingerprint/c;->a()Lcom/fingerprintjs/android/fingerprint/j/b/a;

    move-result-object p1

    iget-object p2, p0, Lcom/fingerprintjs/android/fingerprint/h$a;->c:Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "fingerprintSb.toString()"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p2}, Lcom/fingerprintjs/android/fingerprint/j/b/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/h$a;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/h$a;->a:Ljava/lang/String;

    return-object v0
.end method
