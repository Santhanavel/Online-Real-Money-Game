.class public final Llive/hms/video/connection/models/HMSSessionDescription;
.super Ljava/lang/Object;
.source "HMSSessionDescription.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/connection/models/HMSSessionDescription$a;,
        Llive/hms/video/connection/models/HMSSessionDescription$Type;,
        Llive/hms/video/connection/models/HMSSessionDescription$b;
    }
.end annotation


# static fields
.field public static final c:Llive/hms/video/connection/models/HMSSessionDescription$a;


# instance fields
.field private final a:Llive/hms/video/connection/models/HMSSessionDescription$Type;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "type"
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "sdp"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/connection/models/HMSSessionDescription$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/connection/models/HMSSessionDescription$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/connection/models/HMSSessionDescription;->c:Llive/hms/video/connection/models/HMSSessionDescription$a;

    return-void
.end method

.method public constructor <init>(Llive/hms/video/connection/models/HMSSessionDescription$Type;Ljava/lang/String;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "description"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/connection/models/HMSSessionDescription;->a:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    .line 3
    iput-object p2, p0, Llive/hms/video/connection/models/HMSSessionDescription;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/connection/models/HMSSessionDescription;->b:Ljava/lang/String;

    return-object v0
.end method

.method public final b()Lorg/webrtc/SessionDescription;
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/connection/models/HMSSessionDescription;->a:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    sget-object v1, Llive/hms/video/connection/models/HMSSessionDescription$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    .line 2
    sget-object v0, Lorg/webrtc/SessionDescription$Type;->ANSWER:Lorg/webrtc/SessionDescription$Type;

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    .line 3
    :cond_1
    sget-object v0, Lorg/webrtc/SessionDescription$Type;->PRANSWER:Lorg/webrtc/SessionDescription$Type;

    goto :goto_0

    .line 4
    :cond_2
    sget-object v0, Lorg/webrtc/SessionDescription$Type;->OFFER:Lorg/webrtc/SessionDescription$Type;

    .line 5
    :goto_0
    new-instance v1, Lorg/webrtc/SessionDescription;

    iget-object v2, p0, Llive/hms/video/connection/models/HMSSessionDescription;->b:Ljava/lang/String;

    invoke-direct {v1, v0, v2}, Lorg/webrtc/SessionDescription;-><init>(Lorg/webrtc/SessionDescription$Type;Ljava/lang/String;)V

    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/connection/models/HMSSessionDescription;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/connection/models/HMSSessionDescription;

    iget-object v1, p0, Llive/hms/video/connection/models/HMSSessionDescription;->a:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    iget-object v3, p1, Llive/hms/video/connection/models/HMSSessionDescription;->a:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/connection/models/HMSSessionDescription;->b:Ljava/lang/String;

    iget-object p1, p1, Llive/hms/video/connection/models/HMSSessionDescription;->b:Ljava/lang/String;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Llive/hms/video/connection/models/HMSSessionDescription;->a:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    invoke-virtual {v0}, Ljava/lang/Enum;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/connection/models/HMSSessionDescription;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSSessionDescription(type="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/connection/models/HMSSessionDescription;->a:Llive/hms/video/connection/models/HMSSessionDescription$Type;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", description="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/connection/models/HMSSessionDescription;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
