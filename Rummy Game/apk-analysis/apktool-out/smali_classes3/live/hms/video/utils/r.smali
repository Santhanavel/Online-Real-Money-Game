.class public final Llive/hms/video/utils/r;
.super Ljava/lang/Object;
.source "SharedEglContext.kt"


# static fields
.field public static final a:Llive/hms/video/utils/r;

.field private static final b:Lorg/webrtc/m0;

.field private static final c:Lorg/webrtc/m0$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/utils/r;

    invoke-direct {v0}, Llive/hms/video/utils/r;-><init>()V

    sput-object v0, Llive/hms/video/utils/r;->a:Llive/hms/video/utils/r;

    .line 1
    invoke-static {}, Lorg/webrtc/l0;->b()Lorg/webrtc/m0;

    move-result-object v0

    sput-object v0, Llive/hms/video/utils/r;->b:Lorg/webrtc/m0;

    .line 2
    invoke-interface {v0}, Lorg/webrtc/m0;->c()Lorg/webrtc/m0$b;

    move-result-object v0

    sput-object v0, Llive/hms/video/utils/r;->c:Lorg/webrtc/m0$b;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lorg/webrtc/m0$b;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/utils/r;->c:Lorg/webrtc/m0$b;

    return-object v0
.end method
