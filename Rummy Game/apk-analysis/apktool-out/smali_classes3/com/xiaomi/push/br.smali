.class public final enum Lcom/xiaomi/push/br;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/xiaomi/push/br;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lcom/xiaomi/push/br;

.field private static final synthetic a:[Lcom/xiaomi/push/br;

.field public static final enum b:Lcom/xiaomi/push/br;

.field public static final enum c:Lcom/xiaomi/push/br;

.field public static final enum d:Lcom/xiaomi/push/br;

.field public static final enum e:Lcom/xiaomi/push/br;

.field public static final enum f:Lcom/xiaomi/push/br;

.field public static final enum g:Lcom/xiaomi/push/br;

.field public static final enum h:Lcom/xiaomi/push/br;

.field public static final enum i:Lcom/xiaomi/push/br;

.field public static final enum j:Lcom/xiaomi/push/br;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_REGISTER"

    const/4 v2, 0x0

    const-string v3, "register"

    invoke-direct {v0, v1, v2, v3}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->a:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_UNREGISTER"

    const/4 v3, 0x1

    const-string v4, "unregister"

    invoke-direct {v0, v1, v3, v4}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->b:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_SET_ALIAS"

    const/4 v4, 0x2

    const-string v5, "set-alias"

    invoke-direct {v0, v1, v4, v5}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->c:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_UNSET_ALIAS"

    const/4 v5, 0x3

    const-string v6, "unset-alias"

    invoke-direct {v0, v1, v5, v6}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->d:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_SET_ACCOUNT"

    const/4 v6, 0x4

    const-string v7, "set-account"

    invoke-direct {v0, v1, v6, v7}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->e:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_UNSET_ACCOUNT"

    const/4 v7, 0x5

    const-string v8, "unset-account"

    invoke-direct {v0, v1, v7, v8}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->f:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_SUBSCRIBE_TOPIC"

    const/4 v8, 0x6

    const-string v9, "subscribe-topic"

    invoke-direct {v0, v1, v8, v9}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->g:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_UNSUBSCRIBE_TOPIC"

    const/4 v9, 0x7

    const-string v10, "unsubscibe-topic"

    invoke-direct {v0, v1, v9, v10}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->h:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_SET_ACCEPT_TIME"

    const/16 v10, 0x8

    const-string v11, "accept-time"

    invoke-direct {v0, v1, v10, v11}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->i:Lcom/xiaomi/push/br;

    new-instance v0, Lcom/xiaomi/push/br;

    const-string v1, "COMMAND_CHK_VDEVID"

    const/16 v11, 0x9

    const-string v12, "check-vdeviceid"

    invoke-direct {v0, v1, v11, v12}, Lcom/xiaomi/push/br;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/xiaomi/push/br;->j:Lcom/xiaomi/push/br;

    const/16 v1, 0xa

    new-array v1, v1, [Lcom/xiaomi/push/br;

    sget-object v12, Lcom/xiaomi/push/br;->a:Lcom/xiaomi/push/br;

    aput-object v12, v1, v2

    sget-object v2, Lcom/xiaomi/push/br;->b:Lcom/xiaomi/push/br;

    aput-object v2, v1, v3

    sget-object v2, Lcom/xiaomi/push/br;->c:Lcom/xiaomi/push/br;

    aput-object v2, v1, v4

    sget-object v2, Lcom/xiaomi/push/br;->d:Lcom/xiaomi/push/br;

    aput-object v2, v1, v5

    sget-object v2, Lcom/xiaomi/push/br;->e:Lcom/xiaomi/push/br;

    aput-object v2, v1, v6

    sget-object v2, Lcom/xiaomi/push/br;->f:Lcom/xiaomi/push/br;

    aput-object v2, v1, v7

    sget-object v2, Lcom/xiaomi/push/br;->g:Lcom/xiaomi/push/br;

    aput-object v2, v1, v8

    sget-object v2, Lcom/xiaomi/push/br;->h:Lcom/xiaomi/push/br;

    aput-object v2, v1, v9

    sget-object v2, Lcom/xiaomi/push/br;->i:Lcom/xiaomi/push/br;

    aput-object v2, v1, v10

    aput-object v0, v1, v11

    sput-object v1, Lcom/xiaomi/push/br;->a:[Lcom/xiaomi/push/br;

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

    iput-object p3, p0, Lcom/xiaomi/push/br;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/xiaomi/push/br;
    .locals 1

    const-class v0, Lcom/xiaomi/push/br;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/xiaomi/push/br;

    return-object p0
.end method

.method public static values()[Lcom/xiaomi/push/br;
    .locals 1

    sget-object v0, Lcom/xiaomi/push/br;->a:[Lcom/xiaomi/push/br;

    invoke-virtual {v0}, [Lcom/xiaomi/push/br;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/xiaomi/push/br;

    return-object v0
.end method
