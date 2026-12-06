.class public final enum Lce;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lce;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lce;

.field private static final synthetic a:[Lce;

.field public static final enum b:Lce;


# instance fields
.field private a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lce;

    const-string v1, "MD5"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, Lce;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lce;->a:Lce;

    new-instance v0, Lce;

    const-string v1, "SHA_256"

    const/4 v3, 0x1

    const-string v4, "SHA-256"

    invoke-direct {v0, v1, v3, v4}, Lce;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lce;->b:Lce;

    const/4 v1, 0x2

    new-array v1, v1, [Lce;

    sget-object v4, Lce;->a:Lce;

    aput-object v4, v1, v2

    aput-object v0, v1, v3

    sput-object v1, Lce;->a:[Lce;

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

    iput-object p3, p0, Lce;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lce;
    .locals 1

    const-class v0, Lce;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lce;

    return-object p0
.end method

.method public static values()[Lce;
    .locals 1

    sget-object v0, Lce;->a:[Lce;

    invoke-virtual {v0}, [Lce;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lce;

    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lce;->a:Ljava/lang/String;

    return-object v0
.end method
