.class public final enum Lcom/xiaomi/push/du;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/xiaomi/push/du;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lcom/xiaomi/push/du;

.field private static final synthetic a:[Lcom/xiaomi/push/du;

.field public static final enum b:Lcom/xiaomi/push/du;

.field public static final enum c:Lcom/xiaomi/push/du;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lcom/xiaomi/push/du;

    const-string v1, "RegIdExpired"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lcom/xiaomi/push/du;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/xiaomi/push/du;->a:Lcom/xiaomi/push/du;

    new-instance v0, Lcom/xiaomi/push/du;

    const-string v1, "PackageUnregistered"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3, v3}, Lcom/xiaomi/push/du;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/xiaomi/push/du;->b:Lcom/xiaomi/push/du;

    new-instance v0, Lcom/xiaomi/push/du;

    const-string v1, "Init"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4, v4}, Lcom/xiaomi/push/du;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/xiaomi/push/du;->c:Lcom/xiaomi/push/du;

    const/4 v1, 0x3

    new-array v1, v1, [Lcom/xiaomi/push/du;

    sget-object v5, Lcom/xiaomi/push/du;->a:Lcom/xiaomi/push/du;

    aput-object v5, v1, v2

    sget-object v2, Lcom/xiaomi/push/du;->b:Lcom/xiaomi/push/du;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    sput-object v1, Lcom/xiaomi/push/du;->a:[Lcom/xiaomi/push/du;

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

    iput p3, p0, Lcom/xiaomi/push/du;->a:I

    return-void
.end method

.method public static a(I)Lcom/xiaomi/push/du;
    .locals 1

    if-eqz p0, :cond_2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sget-object p0, Lcom/xiaomi/push/du;->c:Lcom/xiaomi/push/du;

    return-object p0

    :cond_1
    sget-object p0, Lcom/xiaomi/push/du;->b:Lcom/xiaomi/push/du;

    return-object p0

    :cond_2
    sget-object p0, Lcom/xiaomi/push/du;->a:Lcom/xiaomi/push/du;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/xiaomi/push/du;
    .locals 1

    const-class v0, Lcom/xiaomi/push/du;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/xiaomi/push/du;

    return-object p0
.end method

.method public static values()[Lcom/xiaomi/push/du;
    .locals 1

    sget-object v0, Lcom/xiaomi/push/du;->a:[Lcom/xiaomi/push/du;

    invoke-virtual {v0}, [Lcom/xiaomi/push/du;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/xiaomi/push/du;

    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 1

    iget v0, p0, Lcom/xiaomi/push/du;->a:I

    return v0
.end method
