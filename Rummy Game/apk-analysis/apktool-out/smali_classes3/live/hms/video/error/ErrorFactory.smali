.class public final Llive/hms/video/error/ErrorFactory;
.super Ljava/lang/Object;
.source "ErrorFactory.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/error/ErrorFactory$Action;,
        Llive/hms/video/error/ErrorFactory$d;,
        Llive/hms/video/error/ErrorFactory$b;,
        Llive/hms/video/error/ErrorFactory$c;,
        Llive/hms/video/error/ErrorFactory$e;,
        Llive/hms/video/error/ErrorFactory$a;
    }
.end annotation


# static fields
.field public static final a:Llive/hms/video/error/ErrorFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/error/ErrorFactory;

    invoke-direct {v0}, Llive/hms/video/error/ErrorFactory;-><init>()V

    sput-object v0, Llive/hms/video/error/ErrorFactory;->a:Llive/hms/video/error/ErrorFactory;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic b(Llive/hms/video/error/ErrorFactory;Llive/hms/video/audio/BluetoothErrorType;Llive/hms/video/error/ErrorFactory$Action;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;
    .locals 6

    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_0

    .line 1
    sget-object p2, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    :cond_0
    move-object v2, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_1

    const/4 p3, 0x0

    const/4 v3, 0x0

    goto :goto_0

    :cond_1
    move v3, p3

    :goto_0
    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_2

    const/4 p4, 0x0

    :cond_2
    move-object v4, p4

    and-int/lit8 p2, p6, 0x10

    if-eqz p2, :cond_3

    .line 2
    new-instance p5, Ljava/util/HashMap;

    invoke-direct {p5}, Ljava/util/HashMap;-><init>()V

    :cond_3
    move-object v5, p5

    move-object v0, p0

    move-object v1, p1

    .line 3
    invoke-virtual/range {v0 .. v5}, Llive/hms/video/error/ErrorFactory;->a(Llive/hms/video/audio/BluetoothErrorType;Llive/hms/video/error/ErrorFactory$Action;ZLjava/lang/Throwable;Ljava/util/HashMap;)Llive/hms/video/error/HMSException;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Llive/hms/video/audio/BluetoothErrorType;Llive/hms/video/error/ErrorFactory$Action;ZLjava/lang/Throwable;Ljava/util/HashMap;)Llive/hms/video/error/HMSException;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/audio/BluetoothErrorType;",
            "Llive/hms/video/error/ErrorFactory$Action;",
            "Z",
            "Ljava/lang/Throwable;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Llive/hms/video/error/HMSException;"
        }
    .end annotation

    const-string v0, "bluetoothErrorType"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "action"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/audio/BluetoothErrorType;->NO_BLUETOOTH_CONNECT_PERMISSION:Llive/hms/video/audio/BluetoothErrorType;

    if-ne p1, v0, :cond_0

    const/16 v0, 0xbc4

    const/16 v2, 0xbc4

    goto :goto_0

    :cond_0
    const/16 v0, 0xbc5

    const/16 v2, 0xbc5

    .line 2
    :goto_0
    new-instance v0, Llive/hms/video/error/HMSException;

    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v4

    .line 4
    invoke-virtual {p1}, Llive/hms/video/audio/BluetoothErrorType;->getDescription()Ljava/lang/String;

    move-result-object v5

    .line 5
    invoke-virtual {p1}, Llive/hms/video/audio/BluetoothErrorType;->getDescription()Ljava/lang/String;

    move-result-object v6

    const-string v3, "Bluetooth Inaccessible"

    move-object v1, v0

    move-object v7, p4

    move v8, p3

    move-object v9, p5

    .line 6
    invoke-direct/range {v1 .. v9}, Llive/hms/video/error/HMSException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/HashMap;)V

    return-object v0
.end method
