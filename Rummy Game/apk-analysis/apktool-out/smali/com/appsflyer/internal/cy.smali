.class public final enum Lcom/appsflyer/internal/cy;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/appsflyer/internal/cy;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic AFInAppEventType:[Lcom/appsflyer/internal/cy;

.field public static final enum AFKeystoreWrapper:Lcom/appsflyer/internal/cy;

.field public static final enum values:Lcom/appsflyer/internal/cy;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/appsflyer/internal/cy;

    const-string v1, "DEFAULT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/appsflyer/internal/cy;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/cy;->AFKeystoreWrapper:Lcom/appsflyer/internal/cy;

    new-instance v0, Lcom/appsflyer/internal/cy;

    const-string v1, "CUSTOM"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lcom/appsflyer/internal/cy;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/cy;->values:Lcom/appsflyer/internal/cy;

    const/4 v1, 0x2

    new-array v1, v1, [Lcom/appsflyer/internal/cy;

    .line 2
    sget-object v4, Lcom/appsflyer/internal/cy;->AFKeystoreWrapper:Lcom/appsflyer/internal/cy;

    aput-object v4, v1, v2

    aput-object v0, v1, v3

    .line 3
    sput-object v1, Lcom/appsflyer/internal/cy;->AFInAppEventType:[Lcom/appsflyer/internal/cy;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/cy;
    .locals 1

    .line 1
    const-class v0, Lcom/appsflyer/internal/cy;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/appsflyer/internal/cy;

    return-object p0
.end method

.method public static values()[Lcom/appsflyer/internal/cy;
    .locals 1

    .line 1
    sget-object v0, Lcom/appsflyer/internal/cy;->AFInAppEventType:[Lcom/appsflyer/internal/cy;

    invoke-virtual {v0}, [Lcom/appsflyer/internal/cy;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/appsflyer/internal/cy;

    return-object v0
.end method
