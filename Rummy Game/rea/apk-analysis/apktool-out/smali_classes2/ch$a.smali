.class public final enum Lch$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lch$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lch$a;

.field private static final synthetic a:[Lch$a;

.field public static final enum b:Lch$a;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lch$a;

    const-string v1, "REGION"

    const/4 v2, 0x0

    const-string v3, "com.amazon.identity.auth.device.authorization.region"

    invoke-direct {v0, v1, v2, v3}, Lch$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$a;->a:Lch$a;

    new-instance v0, Lch$a;

    const-string v1, "RETURN_ACCESS_TOKEN"

    const/4 v3, 0x1

    const-string v4, "com.amazon.identity.auth.device.authorization.returnAccessToken"

    invoke-direct {v0, v1, v3, v4}, Lch$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$a;->b:Lch$a;

    const/4 v1, 0x2

    new-array v1, v1, [Lch$a;

    sget-object v4, Lch$a;->a:Lch$a;

    aput-object v4, v1, v2

    aput-object v0, v1, v3

    sput-object v1, Lch$a;->a:[Lch$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lch$a;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lch$a;
    .locals 1

    const-class v0, Lch$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lch$a;

    return-object p0
.end method

.method public static values()[Lch$a;
    .locals 1

    sget-object v0, Lch$a;->a:[Lch$a;

    invoke-virtual {v0}, [Lch$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lch$a;

    return-object v0
.end method
