.class public final enum Llive/hms/video/transport/models/TransportFailureCategory;
.super Ljava/lang/Enum;
.source "TransportFailureCategory.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/transport/models/TransportFailureCategory$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Llive/hms/video/transport/models/TransportFailureCategory;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Llive/hms/video/transport/models/TransportFailureCategory;

.field public static final Companion:Llive/hms/video/transport/models/TransportFailureCategory$a;

.field public static final enum ConnectFailed:Llive/hms/video/transport/models/TransportFailureCategory;

.field public static final enum JoinAPIFailed:Llive/hms/video/transport/models/TransportFailureCategory;

.field public static final enum PublishIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

.field public static final enum SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

.field public static final enum SubscribeIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

.field private static final dependencies:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            "[",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Llive/hms/video/transport/models/TransportFailureCategory;
    .locals 3

    const/4 v0, 0x5

    new-array v0, v0, [Llive/hms/video/transport/models/TransportFailureCategory;

    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->ConnectFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->JoinAPIFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->PublishIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->SubscribeIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Llive/hms/video/transport/models/TransportFailureCategory;

    const-string v1, "ConnectFailed"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llive/hms/video/transport/models/TransportFailureCategory;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->ConnectFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    .line 2
    new-instance v0, Llive/hms/video/transport/models/TransportFailureCategory;

    const-string v1, "SignalDisconnect"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Llive/hms/video/transport/models/TransportFailureCategory;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

    .line 3
    new-instance v0, Llive/hms/video/transport/models/TransportFailureCategory;

    const-string v1, "JoinAPIFailed"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Llive/hms/video/transport/models/TransportFailureCategory;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->JoinAPIFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    .line 4
    new-instance v0, Llive/hms/video/transport/models/TransportFailureCategory;

    const-string v1, "PublishIceConnectionFailed"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v5}, Llive/hms/video/transport/models/TransportFailureCategory;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->PublishIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    .line 5
    new-instance v0, Llive/hms/video/transport/models/TransportFailureCategory;

    const-string v1, "SubscribeIceConnectionFailed"

    const/4 v6, 0x4

    invoke-direct {v0, v1, v6}, Llive/hms/video/transport/models/TransportFailureCategory;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->SubscribeIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-static {}, Llive/hms/video/transport/models/TransportFailureCategory;->$values()[Llive/hms/video/transport/models/TransportFailureCategory;

    move-result-object v0

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->$VALUES:[Llive/hms/video/transport/models/TransportFailureCategory;

    new-instance v0, Llive/hms/video/transport/models/TransportFailureCategory$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/transport/models/TransportFailureCategory$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->Companion:Llive/hms/video/transport/models/TransportFailureCategory$a;

    const/4 v0, 0x5

    new-array v0, v0, [Lkotlin/k;

    .line 6
    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->ConnectFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    new-array v7, v2, [Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-static {v1, v7}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    aput-object v1, v0, v2

    .line 7
    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

    new-array v7, v2, [Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-static {v1, v7}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    aput-object v1, v0, v3

    .line 8
    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->JoinAPIFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    new-array v7, v3, [Llive/hms/video/transport/models/TransportFailureCategory;

    sget-object v8, Llive/hms/video/transport/models/TransportFailureCategory;->SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

    aput-object v8, v7, v2

    invoke-static {v1, v7}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    aput-object v1, v0, v4

    .line 9
    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->PublishIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    new-array v4, v3, [Llive/hms/video/transport/models/TransportFailureCategory;

    sget-object v7, Llive/hms/video/transport/models/TransportFailureCategory;->SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

    aput-object v7, v4, v2

    invoke-static {v1, v4}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    aput-object v1, v0, v5

    .line 10
    sget-object v1, Llive/hms/video/transport/models/TransportFailureCategory;->SubscribeIceConnectionFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    new-array v3, v3, [Llive/hms/video/transport/models/TransportFailureCategory;

    sget-object v4, Llive/hms/video/transport/models/TransportFailureCategory;->SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

    aput-object v4, v3, v2

    invoke-static {v1, v3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    aput-object v1, v0, v6

    .line 11
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object v0

    sput-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->dependencies:Ljava/util/HashMap;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static final synthetic access$getDependencies$cp()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->dependencies:Ljava/util/HashMap;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Llive/hms/video/transport/models/TransportFailureCategory;
    .locals 1

    const-class v0, Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llive/hms/video/transport/models/TransportFailureCategory;

    return-object p0
.end method

.method public static values()[Llive/hms/video/transport/models/TransportFailureCategory;
    .locals 1

    sget-object v0, Llive/hms/video/transport/models/TransportFailureCategory;->$VALUES:[Llive/hms/video/transport/models/TransportFailureCategory;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llive/hms/video/transport/models/TransportFailureCategory;

    return-object v0
.end method
