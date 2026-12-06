.class public final enum Lak$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lak;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lak$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lak$a;

.field private static final synthetic a:[Lak$a;

.field public static final enum b:Lak$a;

.field public static final enum c:Lak$a;

.field public static final enum d:Lak$a;

.field public static final enum e:Lak$a;

.field public static final enum f:Lak$a;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lak$a;

    const-string v1, "ROW_ID"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lak$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lak$a;->a:Lak$a;

    new-instance v0, Lak$a;

    const-string v1, "SCOPE"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3, v3}, Lak$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lak$a;->b:Lak$a;

    new-instance v0, Lak$a;

    const-string v1, "APP_FAMILY_ID"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4, v4}, Lak$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lak$a;->c:Lak$a;

    new-instance v0, Lak$a;

    const-string v1, "DIRECTED_ID"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v5, v5}, Lak$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lak$a;->d:Lak$a;

    new-instance v0, Lak$a;

    const-string v1, "AUTHORIZATION_ACCESS_TOKEN_ID"

    const/4 v6, 0x4

    invoke-direct {v0, v1, v6, v6}, Lak$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lak$a;->e:Lak$a;

    new-instance v0, Lak$a;

    const-string v1, "AUTHORIZATION_REFRESH_TOKEN_ID"

    const/4 v7, 0x5

    invoke-direct {v0, v1, v7, v7}, Lak$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lak$a;->f:Lak$a;

    const/4 v1, 0x6

    new-array v1, v1, [Lak$a;

    sget-object v8, Lak$a;->a:Lak$a;

    aput-object v8, v1, v2

    sget-object v2, Lak$a;->b:Lak$a;

    aput-object v2, v1, v3

    sget-object v2, Lak$a;->c:Lak$a;

    aput-object v2, v1, v4

    sget-object v2, Lak$a;->d:Lak$a;

    aput-object v2, v1, v5

    sget-object v2, Lak$a;->e:Lak$a;

    aput-object v2, v1, v6

    aput-object v0, v1, v7

    sput-object v1, Lak$a;->a:[Lak$a;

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

    iput p3, p0, Lak$a;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lak$a;
    .locals 1

    const-class v0, Lak$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lak$a;

    return-object p0
.end method

.method public static values()[Lak$a;
    .locals 1

    sget-object v0, Lak$a;->a:[Lak$a;

    invoke-virtual {v0}, [Lak$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lak$a;

    return-object v0
.end method
