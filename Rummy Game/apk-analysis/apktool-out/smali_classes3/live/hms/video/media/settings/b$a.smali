.class public final Llive/hms/video/media/settings/b$a;
.super Ljava/lang/Object;
.source "HMSAudioTrackSettings.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/media/settings/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:D

.field private b:I

.field private c:Llive/hms/video/media/codec/HMSAudioCodec;

.field private d:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    iput-wide v0, p0, Llive/hms/video/media/settings/b$a;->a:D

    const/16 v0, 0x7d00

    .line 3
    iput v0, p0, Llive/hms/video/media/settings/b$a;->b:I

    .line 4
    sget-object v0, Llive/hms/video/media/codec/HMSAudioCodec;->OPUS:Llive/hms/video/media/codec/HMSAudioCodec;

    iput-object v0, p0, Llive/hms/video/media/settings/b$a;->c:Llive/hms/video/media/codec/HMSAudioCodec;

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Llive/hms/video/media/settings/b$a;->d:Z

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/media/settings/b;
    .locals 8

    .line 1
    new-instance v7, Llive/hms/video/media/settings/b;

    iget-wide v1, p0, Llive/hms/video/media/settings/b$a;->a:D

    iget v3, p0, Llive/hms/video/media/settings/b$a;->b:I

    iget-object v4, p0, Llive/hms/video/media/settings/b$a;->c:Llive/hms/video/media/codec/HMSAudioCodec;

    iget-boolean v5, p0, Llive/hms/video/media/settings/b$a;->d:Z

    const/4 v6, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Llive/hms/video/media/settings/b;-><init>(DILlive/hms/video/media/codec/HMSAudioCodec;ZLkotlin/u/d/g;)V

    return-object v7
.end method

.method public final b(Llive/hms/video/media/codec/HMSAudioCodec;)Llive/hms/video/media/settings/b$a;
    .locals 1

    const-string v0, "codec"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/media/settings/b$a;->c:Llive/hms/video/media/codec/HMSAudioCodec;

    return-object p0
.end method

.method public final c(I)Llive/hms/video/media/settings/b$a;
    .locals 0

    .line 1
    iput p1, p0, Llive/hms/video/media/settings/b$a;->b:I

    return-object p0
.end method

.method public final d(Z)Llive/hms/video/media/settings/b$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/media/settings/b$a;->d:Z

    return-object p0
.end method

.method public final e(D)Llive/hms/video/media/settings/b$a;
    .locals 0

    .line 1
    iput-wide p1, p0, Llive/hms/video/media/settings/b$a;->a:D

    return-object p0
.end method
