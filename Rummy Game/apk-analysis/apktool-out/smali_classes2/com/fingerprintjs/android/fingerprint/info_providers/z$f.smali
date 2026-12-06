.class final Lcom/fingerprintjs/android/fingerprint/info_providers/z$f;
.super Lkotlin/u/d/m;
.source "OsBuildInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/z;->c()Ljava/lang/String;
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


# static fields
.field public static final a:Lcom/fingerprintjs/android/fingerprint/info_providers/z$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/z$f;

    invoke-direct {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/z$f;-><init>()V

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/info_providers/z$f;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/z$f;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/z$f;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
