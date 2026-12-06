.class public final enum Laj$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Laj;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Laj$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Laj$a;

.field private static final synthetic a:[Laj$a;

.field public static final enum b:Laj$a;

.field public static final enum c:Laj$a;

.field public static final enum d:Laj$a;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Laj$a;

    const-string v1, "ID"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Laj$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Laj$a;->a:Laj$a;

    new-instance v0, Laj$a;

    const-string v1, "EXPIRATION_TIME"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3, v3}, Laj$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Laj$a;->b:Laj$a;

    new-instance v0, Laj$a;

    const-string v1, "APP_ID"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4, v4}, Laj$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Laj$a;->c:Laj$a;

    new-instance v0, Laj$a;

    const-string v1, "DATA"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v5, v5}, Laj$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Laj$a;->d:Laj$a;

    const/4 v1, 0x4

    new-array v1, v1, [Laj$a;

    sget-object v6, Laj$a;->a:Laj$a;

    aput-object v6, v1, v2

    sget-object v2, Laj$a;->b:Laj$a;

    aput-object v2, v1, v3

    sget-object v2, Laj$a;->c:Laj$a;

    aput-object v2, v1, v4

    aput-object v0, v1, v5

    sput-object v1, Laj$a;->a:[Laj$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Laj$a;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Laj$a;
    .locals 1

    const-class v0, Laj$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Laj$a;

    return-object p0
.end method

.method public static values()[Laj$a;
    .locals 1

    sget-object v0, Laj$a;->a:[Laj$a;

    invoke-virtual {v0}, [Laj$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Laj$a;

    return-object v0
.end method
