.class public final Lcom/gameskraft/fraudsdk/helpers/Encrypt;
.super Ljava/lang/Object;
.source "Encrypt.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/gameskraft/fraudsdk/helpers/Encrypt;->Companion:Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final createHmacSha256([BLjava/lang/String;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/gameskraft/fraudsdk/helpers/Encrypt;->Companion:Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;

    invoke-virtual {v0, p0, p1}, Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;->createHmacSha256([BLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
