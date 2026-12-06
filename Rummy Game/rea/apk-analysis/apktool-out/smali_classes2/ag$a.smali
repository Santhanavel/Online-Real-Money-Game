.class public final enum Lag$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lag;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lag$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lag$a;

.field private static final synthetic a:[Lag$a;

.field public static final enum b:Lag$a;

.field public static final enum c:Lag$a;

.field public static final enum d:Lag$a;

.field public static final enum e:Lag$a;

.field public static final enum f:Lag$a;

.field public static final enum g:Lag$a;

.field public static final enum h:Lag$a;

.field public static final enum i:Lag$a;

.field public static final enum j:Lag$a;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, Lag$a;

    const-string v1, "ROW_ID"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->a:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "APP_FAMILY_ID"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3, v3}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->b:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "PACKAGE_NAME"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4, v4}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->c:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "ALLOWED_SCOPES"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v5, v5}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->d:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "GRANTED_PERMISSIONS"

    const/4 v6, 0x4

    invoke-direct {v0, v1, v6, v6}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->e:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "CLIENT_ID"

    const/4 v7, 0x5

    invoke-direct {v0, v1, v7, v7}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->f:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "APP_VARIANT_ID"

    const/4 v8, 0x6

    invoke-direct {v0, v1, v8, v8}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->g:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "AUTHZ_HOST"

    const/4 v9, 0x7

    invoke-direct {v0, v1, v9, v9}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->h:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "EXCHANGE_HOST"

    const/16 v10, 0x8

    invoke-direct {v0, v1, v10, v10}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->i:Lag$a;

    new-instance v0, Lag$a;

    const-string v1, "PAYLOAD"

    const/16 v11, 0x9

    invoke-direct {v0, v1, v11, v11}, Lag$a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lag$a;->j:Lag$a;

    const/16 v1, 0xa

    new-array v1, v1, [Lag$a;

    sget-object v12, Lag$a;->a:Lag$a;

    aput-object v12, v1, v2

    sget-object v2, Lag$a;->b:Lag$a;

    aput-object v2, v1, v3

    sget-object v2, Lag$a;->c:Lag$a;

    aput-object v2, v1, v4

    sget-object v2, Lag$a;->d:Lag$a;

    aput-object v2, v1, v5

    sget-object v2, Lag$a;->e:Lag$a;

    aput-object v2, v1, v6

    sget-object v2, Lag$a;->f:Lag$a;

    aput-object v2, v1, v7

    sget-object v2, Lag$a;->g:Lag$a;

    aput-object v2, v1, v8

    sget-object v2, Lag$a;->h:Lag$a;

    aput-object v2, v1, v9

    sget-object v2, Lag$a;->i:Lag$a;

    aput-object v2, v1, v10

    aput-object v0, v1, v11

    sput-object v1, Lag$a;->a:[Lag$a;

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

    iput p3, p0, Lag$a;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lag$a;
    .locals 1

    const-class v0, Lag$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lag$a;

    return-object p0
.end method

.method public static values()[Lag$a;
    .locals 1

    sget-object v0, Lag$a;->a:[Lag$a;

    invoke-virtual {v0}, [Lag$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lag$a;

    return-object v0
.end method
