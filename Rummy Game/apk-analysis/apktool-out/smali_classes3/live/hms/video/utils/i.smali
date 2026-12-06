.class public final Llive/hms/video/utils/i;
.super Ljava/lang/Object;
.source "HMSConstants.kt"


# static fields
.field private static final a:Ljava/util/concurrent/TimeUnit;

.field private static final b:Ljava/util/concurrent/TimeUnit;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    sput-object v0, Llive/hms/video/utils/i;->a:Ljava/util/concurrent/TimeUnit;

    .line 2
    sput-object v0, Llive/hms/video/utils/i;->b:Ljava/util/concurrent/TimeUnit;

    return-void
.end method

.method public static final a()Ljava/util/concurrent/TimeUnit;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/utils/i;->b:Ljava/util/concurrent/TimeUnit;

    return-object v0
.end method

.method public static final b()Ljava/util/concurrent/TimeUnit;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/utils/i;->a:Ljava/util/concurrent/TimeUnit;

    return-object v0
.end method
