.class public final Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;
.super Ljava/lang/Object;
.source "HelperFuntions.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;

.field private static final HASH_TYPE:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->Companion:Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;

    const-string v0, "SHA-256"

    .line 1
    sput-object v0, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->HASH_TYPE:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$getHASH_TYPE$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->HASH_TYPE:Ljava/lang/String;

    return-object v0
.end method
