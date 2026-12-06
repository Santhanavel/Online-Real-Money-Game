.class public final Lcom/gameskraft/fraudsdk/helpers/ErrorStringsContants;
.super Ljava/lang/Object;
.source "ErrorStrings.kt"


# static fields
.field public static final FD_CONFIG_NOT_SET:Ljava/lang/String; = "FD system properties not set properly"

.field public static final FD_DATA_NOT_FOUND:Ljava/lang/String; = "fd data not found"

.field public static final HMAC_KEY_GENERATION_FAILED:Ljava/lang/String; = "hmac key generation failed"

.field public static final INSTANCE:Lcom/gameskraft/fraudsdk/helpers/ErrorStringsContants;

.field public static final REQUEST_FAILED:Ljava/lang/String; = "request failed with status code"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/gameskraft/fraudsdk/helpers/ErrorStringsContants;

    invoke-direct {v0}, Lcom/gameskraft/fraudsdk/helpers/ErrorStringsContants;-><init>()V

    sput-object v0, Lcom/gameskraft/fraudsdk/helpers/ErrorStringsContants;->INSTANCE:Lcom/gameskraft/fraudsdk/helpers/ErrorStringsContants;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
