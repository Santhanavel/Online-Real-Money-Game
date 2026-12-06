.class public final Llive/hms/video/media/settings/HMSVideoTrackSettings;
.super Ljava/lang/Object;
.source "HMSVideoTrackSettings.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;,
        Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/media/settings/f;

.field private final b:Llive/hms/video/media/codec/HMSVideoCodec;

.field private final c:I

.field private final d:I

.field private final e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;


# direct methods
.method private constructor <init>(Llive/hms/video/media/settings/f;Llive/hms/video/media/codec/HMSVideoCodec;IILlive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->a:Llive/hms/video/media/settings/f;

    .line 3
    iput-object p2, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b:Llive/hms/video/media/codec/HMSVideoCodec;

    .line 4
    iput p3, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c:I

    .line 5
    iput p4, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d:I

    .line 6
    iput-object p5, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    return-void
.end method

.method public synthetic constructor <init>(Llive/hms/video/media/settings/f;Llive/hms/video/media/codec/HMSVideoCodec;IILlive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Llive/hms/video/media/settings/HMSVideoTrackSettings;-><init>(Llive/hms/video/media/settings/f;Llive/hms/video/media/codec/HMSVideoCodec;IILlive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/media/settings/HMSVideoTrackSettings$a;
    .locals 2

    .line 1
    new-instance v0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    invoke-direct {v0}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;-><init>()V

    .line 2
    iget-object v1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->a:Llive/hms/video/media/settings/f;

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->f(Llive/hms/video/media/settings/f;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 3
    iget-object v1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b:Llive/hms/video/media/codec/HMSVideoCodec;

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->c(Llive/hms/video/media/codec/HMSVideoCodec;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 4
    iget v1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c:I

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->e(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 5
    iget v1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d:I

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->d(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 6
    iget-object v1, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->b(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    return-object v0
.end method

.method public final b()Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    return-object v0
.end method

.method public final c()Llive/hms/video/media/codec/HMSVideoCodec;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b:Llive/hms/video/media/codec/HMSVideoCodec;

    return-object v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d:I

    return v0
.end method

.method public final e()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c:I

    return v0
.end method

.method public final f()Llive/hms/video/media/settings/f;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/HMSVideoTrackSettings;->a:Llive/hms/video/media/settings/f;

    return-object v0
.end method
