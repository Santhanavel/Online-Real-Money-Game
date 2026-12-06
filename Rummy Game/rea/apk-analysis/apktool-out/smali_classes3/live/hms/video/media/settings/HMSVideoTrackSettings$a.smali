.class public final Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
.super Ljava/lang/Object;
.source "HMSVideoTrackSettings.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/media/settings/HMSVideoTrackSettings;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Llive/hms/video/media/settings/f;

.field private b:Llive/hms/video/media/codec/HMSVideoCodec;

.field private c:I

.field private d:I

.field private e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Llive/hms/video/media/settings/f;

    const/16 v1, 0x140

    const/16 v2, 0xb4

    invoke-direct {v0, v1, v2}, Llive/hms/video/media/settings/f;-><init>(II)V

    iput-object v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->a:Llive/hms/video/media/settings/f;

    .line 3
    sget-object v0, Llive/hms/video/media/codec/HMSVideoCodec;->VP8:Llive/hms/video/media/codec/HMSVideoCodec;

    iput-object v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->b:Llive/hms/video/media/codec/HMSVideoCodec;

    const/16 v0, 0x18

    .line 4
    iput v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->c:I

    const v0, 0x249f0

    .line 5
    iput v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->d:I

    .line 6
    sget-object v0, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->FRONT:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    iput-object v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/media/settings/HMSVideoTrackSettings;
    .locals 8

    .line 1
    new-instance v7, Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 2
    iget-object v1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->a:Llive/hms/video/media/settings/f;

    iget-object v2, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->b:Llive/hms/video/media/codec/HMSVideoCodec;

    .line 3
    iget v3, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->c:I

    iget v4, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->d:I

    .line 4
    iget-object v5, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    const/4 v6, 0x0

    move-object v0, v7

    .line 5
    invoke-direct/range {v0 .. v6}, Llive/hms/video/media/settings/HMSVideoTrackSettings;-><init>(Llive/hms/video/media/settings/f;Llive/hms/video/media/codec/HMSVideoCodec;IILlive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;Lkotlin/u/d/g;)V

    return-object v7
.end method

.method public final b(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
    .locals 1

    const-string v0, "facing"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    return-object p0
.end method

.method public final c(Llive/hms/video/media/codec/HMSVideoCodec;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
    .locals 1

    const-string v0, "codec"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->b:Llive/hms/video/media/codec/HMSVideoCodec;

    return-object p0
.end method

.method public final d(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
    .locals 0

    .line 1
    iput p1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->d:I

    return-object p0
.end method

.method public final e(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
    .locals 0

    .line 1
    iput p1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->c:I

    return-object p0
.end method

.method public final f(Llive/hms/video/media/settings/f;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
    .locals 1

    const-string v0, "resolution"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->a:Llive/hms/video/media/settings/f;

    return-object p0
.end method
