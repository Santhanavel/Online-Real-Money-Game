.class public final synthetic Lcom/fingerprintjs/android/fingerprint/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lkotlin/u/c/l;

.field public final synthetic b:Lcom/fingerprintjs/android/fingerprint/h;

.field public final synthetic c:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;


# direct methods
.method public synthetic constructor <init>(Lkotlin/u/c/l;Lcom/fingerprintjs/android/fingerprint/h;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/b;->a:Lkotlin/u/c/l;

    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/b;->b:Lcom/fingerprintjs/android/fingerprint/h;

    iput-object p3, p0, Lcom/fingerprintjs/android/fingerprint/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/b;->a:Lkotlin/u/c/l;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/b;->b:Lcom/fingerprintjs/android/fingerprint/h;

    iget-object v2, p0, Lcom/fingerprintjs/android/fingerprint/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    invoke-static {v0, v1, v2}, Lcom/fingerprintjs/android/fingerprint/h;->i(Lkotlin/u/c/l;Lcom/fingerprintjs/android/fingerprint/h;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)V

    return-void
.end method
