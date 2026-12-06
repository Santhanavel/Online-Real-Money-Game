.class public final enum Lio/sentry/SpanStatus;
.super Ljava/lang/Enum;
.source "SpanStatus.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/sentry/SpanStatus;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/sentry/SpanStatus;

.field public static final enum ABORTED:Lio/sentry/SpanStatus;

.field public static final enum ALREADY_EXISTS:Lio/sentry/SpanStatus;

.field public static final enum CANCELLED:Lio/sentry/SpanStatus;

.field public static final enum DATA_LOSS:Lio/sentry/SpanStatus;

.field public static final enum DEADLINE_EXCEEDED:Lio/sentry/SpanStatus;

.field public static final enum FAILED_PRECONDITION:Lio/sentry/SpanStatus;

.field public static final enum INTERNAL_ERROR:Lio/sentry/SpanStatus;

.field public static final enum INVALID_ARGUMENT:Lio/sentry/SpanStatus;

.field public static final enum NOT_FOUND:Lio/sentry/SpanStatus;

.field public static final enum OK:Lio/sentry/SpanStatus;

.field public static final enum OUT_OF_RANGE:Lio/sentry/SpanStatus;

.field public static final enum PERMISSION_DENIED:Lio/sentry/SpanStatus;

.field public static final enum RESOURCE_EXHAUSTED:Lio/sentry/SpanStatus;

.field public static final enum UNAUTHENTICATED:Lio/sentry/SpanStatus;

.field public static final enum UNAVAILABLE:Lio/sentry/SpanStatus;

.field public static final enum UNIMPLEMENTED:Lio/sentry/SpanStatus;

.field public static final enum UNKNOWN:Lio/sentry/SpanStatus;

.field public static final enum UNKNOWN_ERROR:Lio/sentry/SpanStatus;


# instance fields
.field private final maxHttpStatusCode:I

.field private final minHttpStatusCode:I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "OK"

    const/4 v2, 0x0

    const/16 v3, 0xc8

    const/16 v4, 0x12b

    invoke-direct {v0, v1, v2, v3, v4}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;III)V

    sput-object v0, Lio/sentry/SpanStatus;->OK:Lio/sentry/SpanStatus;

    .line 2
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "CANCELLED"

    const/4 v3, 0x1

    const/16 v4, 0x1f3

    invoke-direct {v0, v1, v3, v4}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->CANCELLED:Lio/sentry/SpanStatus;

    .line 3
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "INTERNAL_ERROR"

    const/4 v4, 0x2

    const/16 v5, 0x1f4

    invoke-direct {v0, v1, v4, v5}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->INTERNAL_ERROR:Lio/sentry/SpanStatus;

    .line 4
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "UNKNOWN"

    const/4 v6, 0x3

    invoke-direct {v0, v1, v6, v5}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->UNKNOWN:Lio/sentry/SpanStatus;

    .line 5
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "UNKNOWN_ERROR"

    const/4 v7, 0x4

    invoke-direct {v0, v1, v7, v5}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->UNKNOWN_ERROR:Lio/sentry/SpanStatus;

    .line 6
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "INVALID_ARGUMENT"

    const/4 v8, 0x5

    const/16 v9, 0x190

    invoke-direct {v0, v1, v8, v9}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->INVALID_ARGUMENT:Lio/sentry/SpanStatus;

    .line 7
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "DEADLINE_EXCEEDED"

    const/4 v10, 0x6

    const/16 v11, 0x1f8

    invoke-direct {v0, v1, v10, v11}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->DEADLINE_EXCEEDED:Lio/sentry/SpanStatus;

    .line 8
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "NOT_FOUND"

    const/4 v11, 0x7

    const/16 v12, 0x194

    invoke-direct {v0, v1, v11, v12}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->NOT_FOUND:Lio/sentry/SpanStatus;

    .line 9
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "ALREADY_EXISTS"

    const/16 v12, 0x8

    const/16 v13, 0x199

    invoke-direct {v0, v1, v12, v13}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->ALREADY_EXISTS:Lio/sentry/SpanStatus;

    .line 10
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "PERMISSION_DENIED"

    const/16 v14, 0x9

    const/16 v15, 0x193

    invoke-direct {v0, v1, v14, v15}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->PERMISSION_DENIED:Lio/sentry/SpanStatus;

    .line 11
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "RESOURCE_EXHAUSTED"

    const/16 v15, 0xa

    const/16 v14, 0x1ad

    invoke-direct {v0, v1, v15, v14}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->RESOURCE_EXHAUSTED:Lio/sentry/SpanStatus;

    .line 12
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "FAILED_PRECONDITION"

    const/16 v14, 0xb

    invoke-direct {v0, v1, v14, v9}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->FAILED_PRECONDITION:Lio/sentry/SpanStatus;

    .line 13
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "ABORTED"

    const/16 v14, 0xc

    invoke-direct {v0, v1, v14, v13}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->ABORTED:Lio/sentry/SpanStatus;

    .line 14
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "OUT_OF_RANGE"

    const/16 v13, 0xd

    invoke-direct {v0, v1, v13, v9}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->OUT_OF_RANGE:Lio/sentry/SpanStatus;

    .line 15
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "UNIMPLEMENTED"

    const/16 v9, 0xe

    const/16 v13, 0x1f5

    invoke-direct {v0, v1, v9, v13}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->UNIMPLEMENTED:Lio/sentry/SpanStatus;

    .line 16
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "UNAVAILABLE"

    const/16 v13, 0xf

    const/16 v9, 0x1f7

    invoke-direct {v0, v1, v13, v9}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->UNAVAILABLE:Lio/sentry/SpanStatus;

    .line 17
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "DATA_LOSS"

    const/16 v9, 0x10

    invoke-direct {v0, v1, v9, v5}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->DATA_LOSS:Lio/sentry/SpanStatus;

    .line 18
    new-instance v0, Lio/sentry/SpanStatus;

    const-string v1, "UNAUTHENTICATED"

    const/16 v5, 0x11

    const/16 v9, 0x191

    invoke-direct {v0, v1, v5, v9}, Lio/sentry/SpanStatus;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/sentry/SpanStatus;->UNAUTHENTICATED:Lio/sentry/SpanStatus;

    const/16 v1, 0x12

    new-array v1, v1, [Lio/sentry/SpanStatus;

    .line 19
    sget-object v9, Lio/sentry/SpanStatus;->OK:Lio/sentry/SpanStatus;

    aput-object v9, v1, v2

    sget-object v2, Lio/sentry/SpanStatus;->CANCELLED:Lio/sentry/SpanStatus;

    aput-object v2, v1, v3

    sget-object v2, Lio/sentry/SpanStatus;->INTERNAL_ERROR:Lio/sentry/SpanStatus;

    aput-object v2, v1, v4

    sget-object v2, Lio/sentry/SpanStatus;->UNKNOWN:Lio/sentry/SpanStatus;

    aput-object v2, v1, v6

    sget-object v2, Lio/sentry/SpanStatus;->UNKNOWN_ERROR:Lio/sentry/SpanStatus;

    aput-object v2, v1, v7

    sget-object v2, Lio/sentry/SpanStatus;->INVALID_ARGUMENT:Lio/sentry/SpanStatus;

    aput-object v2, v1, v8

    sget-object v2, Lio/sentry/SpanStatus;->DEADLINE_EXCEEDED:Lio/sentry/SpanStatus;

    aput-object v2, v1, v10

    sget-object v2, Lio/sentry/SpanStatus;->NOT_FOUND:Lio/sentry/SpanStatus;

    aput-object v2, v1, v11

    sget-object v2, Lio/sentry/SpanStatus;->ALREADY_EXISTS:Lio/sentry/SpanStatus;

    aput-object v2, v1, v12

    sget-object v2, Lio/sentry/SpanStatus;->PERMISSION_DENIED:Lio/sentry/SpanStatus;

    const/16 v3, 0x9

    aput-object v2, v1, v3

    sget-object v2, Lio/sentry/SpanStatus;->RESOURCE_EXHAUSTED:Lio/sentry/SpanStatus;

    aput-object v2, v1, v15

    sget-object v2, Lio/sentry/SpanStatus;->FAILED_PRECONDITION:Lio/sentry/SpanStatus;

    const/16 v3, 0xb

    aput-object v2, v1, v3

    sget-object v2, Lio/sentry/SpanStatus;->ABORTED:Lio/sentry/SpanStatus;

    aput-object v2, v1, v14

    sget-object v2, Lio/sentry/SpanStatus;->OUT_OF_RANGE:Lio/sentry/SpanStatus;

    const/16 v3, 0xd

    aput-object v2, v1, v3

    sget-object v2, Lio/sentry/SpanStatus;->UNIMPLEMENTED:Lio/sentry/SpanStatus;

    const/16 v3, 0xe

    aput-object v2, v1, v3

    sget-object v2, Lio/sentry/SpanStatus;->UNAVAILABLE:Lio/sentry/SpanStatus;

    aput-object v2, v1, v13

    sget-object v2, Lio/sentry/SpanStatus;->DATA_LOSS:Lio/sentry/SpanStatus;

    const/16 v3, 0x10

    aput-object v2, v1, v3

    aput-object v0, v1, v5

    sput-object v1, Lio/sentry/SpanStatus;->$VALUES:[Lio/sentry/SpanStatus;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput p3, p0, Lio/sentry/SpanStatus;->minHttpStatusCode:I

    .line 3
    iput p3, p0, Lio/sentry/SpanStatus;->maxHttpStatusCode:I

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 5
    iput p3, p0, Lio/sentry/SpanStatus;->minHttpStatusCode:I

    .line 6
    iput p4, p0, Lio/sentry/SpanStatus;->maxHttpStatusCode:I

    return-void
.end method

.method public static fromHttpStatusCode(I)Lio/sentry/SpanStatus;
    .locals 5

    .line 1
    invoke-static {}, Lio/sentry/SpanStatus;->values()[Lio/sentry/SpanStatus;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 2
    invoke-direct {v3, p0}, Lio/sentry/SpanStatus;->matches(I)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static fromHttpStatusCode(Ljava/lang/Integer;Lio/sentry/SpanStatus;)Lio/sentry/SpanStatus;
    .locals 0

    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    invoke-static {p0}, Lio/sentry/SpanStatus;->fromHttpStatusCode(I)Lio/sentry/SpanStatus;

    move-result-object p0

    goto :goto_0

    :cond_0
    move-object p0, p1

    :goto_0
    if-eqz p0, :cond_1

    move-object p1, p0

    :cond_1
    return-object p1
.end method

.method private matches(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lio/sentry/SpanStatus;->minHttpStatusCode:I

    if-lt p1, v0, :cond_0

    iget v0, p0, Lio/sentry/SpanStatus;->maxHttpStatusCode:I

    if-gt p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public static valueOf(Ljava/lang/String;)Lio/sentry/SpanStatus;
    .locals 1

    .line 1
    const-class v0, Lio/sentry/SpanStatus;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/sentry/SpanStatus;

    return-object p0
.end method

.method public static values()[Lio/sentry/SpanStatus;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/SpanStatus;->$VALUES:[Lio/sentry/SpanStatus;

    invoke-virtual {v0}, [Lio/sentry/SpanStatus;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/SpanStatus;

    return-object v0
.end method
