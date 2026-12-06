.class public interface abstract Lcom/clevertap/android/sdk/product_config/a;
.super Ljava/lang/Object;
.source "CTProductConfigConstants.java"


# static fields
.field public static final a:J

.field public static final b:Ljava/lang/Boolean;

.field public static final c:Ljava/lang/Double;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0xc

    .line 2
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toSeconds(J)J

    move-result-wide v0

    sput-wide v0, Lcom/clevertap/android/sdk/product_config/a;->a:J

    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sput-object v0, Lcom/clevertap/android/sdk/product_config/a;->b:Ljava/lang/Boolean;

    const-wide/16 v0, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    sput-object v0, Lcom/clevertap/android/sdk/product_config/a;->c:Ljava/lang/Double;

    return-void
.end method
