.class public final enum Lcom/appsflyer/internal/ci;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/appsflyer/internal/ci;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum AFInAppEventParameterName:Lcom/appsflyer/internal/ci;

.field private static final synthetic AFInAppEventType:[Lcom/appsflyer/internal/ci;

.field public static final enum AFKeystoreWrapper:Lcom/appsflyer/internal/ci;

.field public static final enum valueOf:Lcom/appsflyer/internal/ci;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/appsflyer/internal/ci;

    const-string v1, "application"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/appsflyer/internal/ci;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/ci;->AFInAppEventParameterName:Lcom/appsflyer/internal/ci;

    .line 2
    new-instance v0, Lcom/appsflyer/internal/ci;

    const-string v1, "activity"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lcom/appsflyer/internal/ci;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/ci;->valueOf:Lcom/appsflyer/internal/ci;

    .line 3
    new-instance v0, Lcom/appsflyer/internal/ci;

    const-string v1, "other"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lcom/appsflyer/internal/ci;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/ci;->AFKeystoreWrapper:Lcom/appsflyer/internal/ci;

    const/4 v1, 0x3

    new-array v1, v1, [Lcom/appsflyer/internal/ci;

    .line 4
    sget-object v5, Lcom/appsflyer/internal/ci;->AFInAppEventParameterName:Lcom/appsflyer/internal/ci;

    aput-object v5, v1, v2

    sget-object v2, Lcom/appsflyer/internal/ci;->valueOf:Lcom/appsflyer/internal/ci;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    .line 5
    sput-object v1, Lcom/appsflyer/internal/ci;->AFInAppEventType:[Lcom/appsflyer/internal/ci;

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

.method public static valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/ci;
    .locals 1

    .line 1
    const-class v0, Lcom/appsflyer/internal/ci;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/appsflyer/internal/ci;

    return-object p0
.end method

.method public static values()[Lcom/appsflyer/internal/ci;
    .locals 1

    .line 1
    sget-object v0, Lcom/appsflyer/internal/ci;->AFInAppEventType:[Lcom/appsflyer/internal/ci;

    invoke-virtual {v0}, [Lcom/appsflyer/internal/ci;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/appsflyer/internal/ci;

    return-object v0
.end method
