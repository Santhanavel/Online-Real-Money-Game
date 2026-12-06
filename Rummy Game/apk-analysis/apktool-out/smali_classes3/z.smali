.class public final enum Lz;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lz;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lz;

.field private static final synthetic a:[Lz;

.field public static final enum b:Lz;

.field public static final enum c:Lz;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lz;

    const-string v1, "DEVO"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lz;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lz;->a:Lz;

    new-instance v0, Lz;

    const-string v1, "PRE_PROD"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lz;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lz;->b:Lz;

    new-instance v0, Lz;

    const-string v1, "PROD"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lz;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lz;->c:Lz;

    const/4 v1, 0x3

    new-array v1, v1, [Lz;

    sget-object v5, Lz;->a:Lz;

    aput-object v5, v1, v2

    sget-object v2, Lz;->b:Lz;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    sput-object v1, Lz;->a:[Lz;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lz;
    .locals 1

    const-class v0, Lz;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lz;

    return-object p0
.end method

.method public static values()[Lz;
    .locals 1

    sget-object v0, Lz;->a:[Lz;

    invoke-virtual {v0}, [Lz;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lz;

    return-object v0
.end method
