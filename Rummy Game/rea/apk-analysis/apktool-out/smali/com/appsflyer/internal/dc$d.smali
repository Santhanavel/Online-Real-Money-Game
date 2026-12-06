.class public final enum Lcom/appsflyer/internal/dc$d;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/dc;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/appsflyer/internal/dc$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic AFInAppEventType:[Lcom/appsflyer/internal/dc$d;

.field public static final enum AFKeystoreWrapper:Lcom/appsflyer/internal/dc$d;

.field public static final enum valueOf:Lcom/appsflyer/internal/dc$d;

.field public static final enum values:Lcom/appsflyer/internal/dc$d;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/appsflyer/internal/dc$d;

    const-string v1, "NOT_STARTED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/appsflyer/internal/dc$d;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/dc$d;->valueOf:Lcom/appsflyer/internal/dc$d;

    new-instance v0, Lcom/appsflyer/internal/dc$d;

    const-string v1, "STARTED"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lcom/appsflyer/internal/dc$d;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/dc$d;->AFKeystoreWrapper:Lcom/appsflyer/internal/dc$d;

    new-instance v0, Lcom/appsflyer/internal/dc$d;

    const-string v1, "FINISHED"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lcom/appsflyer/internal/dc$d;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/dc$d;->values:Lcom/appsflyer/internal/dc$d;

    const/4 v1, 0x3

    new-array v1, v1, [Lcom/appsflyer/internal/dc$d;

    .line 2
    sget-object v5, Lcom/appsflyer/internal/dc$d;->valueOf:Lcom/appsflyer/internal/dc$d;

    aput-object v5, v1, v2

    sget-object v2, Lcom/appsflyer/internal/dc$d;->AFKeystoreWrapper:Lcom/appsflyer/internal/dc$d;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    .line 3
    sput-object v1, Lcom/appsflyer/internal/dc$d;->AFInAppEventType:[Lcom/appsflyer/internal/dc$d;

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

.method public static valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/dc$d;
    .locals 1

    .line 1
    const-class v0, Lcom/appsflyer/internal/dc$d;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/appsflyer/internal/dc$d;

    return-object p0
.end method

.method public static values()[Lcom/appsflyer/internal/dc$d;
    .locals 1

    .line 1
    sget-object v0, Lcom/appsflyer/internal/dc$d;->AFInAppEventType:[Lcom/appsflyer/internal/dc$d;

    invoke-virtual {v0}, [Lcom/appsflyer/internal/dc$d;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/appsflyer/internal/dc$d;

    return-object v0
.end method
