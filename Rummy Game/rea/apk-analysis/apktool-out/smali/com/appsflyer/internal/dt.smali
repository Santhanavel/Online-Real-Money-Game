.class public final Lcom/appsflyer/internal/dt;
.super Ljava/lang/Object;


# static fields
.field public static AFInAppEventParameterName:I

.field public static AFInAppEventType:I

.field public static AFKeystoreWrapper:I

.field public static final AFLogger:Ljava/lang/Object;

.field public static afDebugLog:I

.field public static afErrorLog:I

.field public static valueOf:C

.field public static values:C


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/dt;->AFLogger:Ljava/lang/Object;

    return-void
.end method
