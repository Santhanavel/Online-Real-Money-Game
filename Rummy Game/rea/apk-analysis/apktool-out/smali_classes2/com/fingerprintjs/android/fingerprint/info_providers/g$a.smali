.class final Lcom/fingerprintjs/android/fingerprint/info_providers/g$a;
.super Lkotlin/u/d/m;
.source "CodecInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/g;->a()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Ljava/util/List<",
        "+",
        "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/info_providers/g;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/g;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/g$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/g;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/g$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/g;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/g;->b(Lcom/fingerprintjs/android/fingerprint/info_providers/g;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/g$a;->a()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
