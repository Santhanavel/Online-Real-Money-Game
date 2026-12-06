.class public final enum Lch$c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lch$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lch$c;

.field private static final synthetic a:[Lch$c;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lch$c;

    const-string v1, "FAIL_ON_INSUFFICIENT_SCOPE"

    const/4 v2, 0x0

    const-string v3, "com.amazon.identity.auth.device.authorization.failOnInsufficientScope"

    invoke-direct {v0, v1, v2, v3}, Lch$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lch$c;->a:Lch$c;

    const/4 v1, 0x1

    new-array v1, v1, [Lch$c;

    aput-object v0, v1, v2

    sput-object v1, Lch$c;->a:[Lch$c;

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

    iput-object p3, p0, Lch$c;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lch$c;
    .locals 1

    const-class v0, Lch$c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lch$c;

    return-object p0
.end method

.method public static values()[Lch$c;
    .locals 1

    sget-object v0, Lch$c;->a:[Lch$c;

    invoke-virtual {v0}, [Lch$c;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lch$c;

    return-object v0
.end method
