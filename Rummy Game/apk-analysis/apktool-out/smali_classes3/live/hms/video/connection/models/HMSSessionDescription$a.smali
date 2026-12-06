.class public final Llive/hms/video/connection/models/HMSSessionDescription$a;
.super Ljava/lang/Object;
.source "HMSSessionDescription.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/connection/models/HMSSessionDescription;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/connection/models/HMSSessionDescription$a$a;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/connection/models/HMSSessionDescription$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lorg/webrtc/SessionDescription;)Llive/hms/video/connection/models/HMSSessionDescription;
    .locals 3

    const-string v0, "src"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p1, Lorg/webrtc/SessionDescription;->a:Lorg/webrtc/SessionDescription$Type;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    sget-object v1, Llive/hms/video/connection/models/HMSSessionDescription$a$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    const-string v0, "HMSSessionDescription"

    const-string v1, " Received unexpected SDP of type ROLLBACK"

    .line 2
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    goto :goto_0

    .line 3
    :cond_0
    sget-object v0, Llive/hms/video/connection/models/HMSSessionDescription$Type;->ANSWER:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    goto :goto_0

    .line 4
    :cond_1
    sget-object v0, Llive/hms/video/connection/models/HMSSessionDescription$Type;->PRANSWER:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    goto :goto_0

    .line 5
    :cond_2
    sget-object v0, Llive/hms/video/connection/models/HMSSessionDescription$Type;->OFFER:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    .line 6
    :goto_0
    new-instance v1, Llive/hms/video/connection/models/HMSSessionDescription;

    check-cast v0, Llive/hms/video/connection/models/HMSSessionDescription$Type;

    iget-object p1, p1, Lorg/webrtc/SessionDescription;->b:Ljava/lang/String;

    const-string v2, "src.description"

    invoke-static {p1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v0, p1}, Llive/hms/video/connection/models/HMSSessionDescription;-><init>(Llive/hms/video/connection/models/HMSSessionDescription$Type;Ljava/lang/String;)V

    return-object v1
.end method
