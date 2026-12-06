.class public final synthetic Lcom/fingerprintjs/android/fingerprint/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/fingerprintjs/android/fingerprint/h;

.field public final synthetic b:Lkotlin/u/c/l;


# direct methods
.method public synthetic constructor <init>(Lcom/fingerprintjs/android/fingerprint/h;Lkotlin/u/c/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/a;->a:Lcom/fingerprintjs/android/fingerprint/h;

    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/a;->b:Lkotlin/u/c/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/a;->a:Lcom/fingerprintjs/android/fingerprint/h;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/a;->b:Lkotlin/u/c/l;

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/h;->h(Lcom/fingerprintjs/android/fingerprint/h;Lkotlin/u/c/l;)V

    return-void
.end method
