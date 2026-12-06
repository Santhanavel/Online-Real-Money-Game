.class public final enum Ly;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ly;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Ly;

.field private static final synthetic a:[Ly;

.field public static final enum b:Ly;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Ly;

    const-string v1, "AUTHORIZATION"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ly;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ly;->a:Ly;

    new-instance v0, Ly;

    const-string v1, "PANDA"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Ly;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ly;->b:Ly;

    const/4 v1, 0x2

    new-array v1, v1, [Ly;

    sget-object v4, Ly;->a:Ly;

    aput-object v4, v1, v2

    aput-object v0, v1, v3

    sput-object v1, Ly;->a:[Ly;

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

.method public static valueOf(Ljava/lang/String;)Ly;
    .locals 1

    const-class v0, Ly;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ly;

    return-object p0
.end method

.method public static values()[Ly;
    .locals 1

    sget-object v0, Ly;->a:[Ly;

    invoke-virtual {v0}, [Ly;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ly;

    return-object v0
.end method
