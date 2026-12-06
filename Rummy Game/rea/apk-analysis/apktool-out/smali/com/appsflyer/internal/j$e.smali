.class final enum Lcom/appsflyer/internal/j$e;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/appsflyer/internal/j$e;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum AFInAppEventParameterName:Lcom/appsflyer/internal/j$e;

.field public static final enum AFInAppEventType:Lcom/appsflyer/internal/j$e;

.field public static final enum valueOf:Lcom/appsflyer/internal/j$e;

.field private static final synthetic values:[Lcom/appsflyer/internal/j$e;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/appsflyer/internal/j$e;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/appsflyer/internal/j$e;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/j$e;->valueOf:Lcom/appsflyer/internal/j$e;

    new-instance v0, Lcom/appsflyer/internal/j$e;

    const-string v1, "FIRST"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lcom/appsflyer/internal/j$e;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/j$e;->AFInAppEventType:Lcom/appsflyer/internal/j$e;

    new-instance v0, Lcom/appsflyer/internal/j$e;

    const-string v1, "ALL"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lcom/appsflyer/internal/j$e;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/appsflyer/internal/j$e;->AFInAppEventParameterName:Lcom/appsflyer/internal/j$e;

    const/4 v1, 0x3

    new-array v1, v1, [Lcom/appsflyer/internal/j$e;

    .line 2
    sget-object v5, Lcom/appsflyer/internal/j$e;->valueOf:Lcom/appsflyer/internal/j$e;

    aput-object v5, v1, v2

    sget-object v2, Lcom/appsflyer/internal/j$e;->AFInAppEventType:Lcom/appsflyer/internal/j$e;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    .line 3
    sput-object v1, Lcom/appsflyer/internal/j$e;->values:[Lcom/appsflyer/internal/j$e;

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

.method public static valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/j$e;
    .locals 1

    .line 1
    const-class v0, Lcom/appsflyer/internal/j$e;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/appsflyer/internal/j$e;

    return-object p0
.end method

.method public static values()[Lcom/appsflyer/internal/j$e;
    .locals 1

    .line 1
    sget-object v0, Lcom/appsflyer/internal/j$e;->values:[Lcom/appsflyer/internal/j$e;

    invoke-virtual {v0}, [Lcom/appsflyer/internal/j$e;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/appsflyer/internal/j$e;

    return-object v0
.end method
