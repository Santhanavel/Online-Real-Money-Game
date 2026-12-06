.class public final Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes;
.super Ljava/lang/Object;
.source "EncryptMessageAes.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes$Companion;

.field private static key:[B

.field private static secretKey:Ljavax/crypto/spec/SecretKeySpec;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes$Companion;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes;->Companion:Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$getKey$cp()[B
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes;->key:[B

    return-object v0
.end method

.method public static final synthetic access$getSecretKey$cp()Ljavax/crypto/spec/SecretKeySpec;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes;->secretKey:Ljavax/crypto/spec/SecretKeySpec;

    return-object v0
.end method

.method public static final synthetic access$setKey$cp([B)V
    .locals 0

    .line 1
    sput-object p0, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes;->key:[B

    return-void
.end method

.method public static final synthetic access$setSecretKey$cp(Ljavax/crypto/spec/SecretKeySpec;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes;->secretKey:Ljavax/crypto/spec/SecretKeySpec;

    return-void
.end method
