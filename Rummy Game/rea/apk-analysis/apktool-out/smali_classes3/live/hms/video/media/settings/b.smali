.class public final Llive/hms/video/media/settings/b;
.super Ljava/lang/Object;
.source "HMSAudioTrackSettings.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/media/settings/b$a;
    }
.end annotation


# instance fields
.field private final a:D

.field private final b:I

.field private final c:Llive/hms/video/media/codec/HMSAudioCodec;

.field private final d:Z


# direct methods
.method private constructor <init>(DILlive/hms/video/media/codec/HMSAudioCodec;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Llive/hms/video/media/settings/b;->a:D

    .line 3
    iput p3, p0, Llive/hms/video/media/settings/b;->b:I

    .line 4
    iput-object p4, p0, Llive/hms/video/media/settings/b;->c:Llive/hms/video/media/codec/HMSAudioCodec;

    .line 5
    iput-boolean p5, p0, Llive/hms/video/media/settings/b;->d:Z

    return-void
.end method

.method public synthetic constructor <init>(DILlive/hms/video/media/codec/HMSAudioCodec;ZLkotlin/u/d/g;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Llive/hms/video/media/settings/b;-><init>(DILlive/hms/video/media/codec/HMSAudioCodec;Z)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/media/settings/b$a;
    .locals 3

    .line 1
    new-instance v0, Llive/hms/video/media/settings/b$a;

    invoke-direct {v0}, Llive/hms/video/media/settings/b$a;-><init>()V

    .line 2
    iget-wide v1, p0, Llive/hms/video/media/settings/b;->a:D

    invoke-virtual {v0, v1, v2}, Llive/hms/video/media/settings/b$a;->e(D)Llive/hms/video/media/settings/b$a;

    .line 3
    iget v1, p0, Llive/hms/video/media/settings/b;->b:I

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/b$a;->c(I)Llive/hms/video/media/settings/b$a;

    .line 4
    iget-object v1, p0, Llive/hms/video/media/settings/b;->c:Llive/hms/video/media/codec/HMSAudioCodec;

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/b$a;->b(Llive/hms/video/media/codec/HMSAudioCodec;)Llive/hms/video/media/settings/b$a;

    .line 5
    iget-boolean v1, p0, Llive/hms/video/media/settings/b;->d:Z

    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/b$a;->d(Z)Llive/hms/video/media/settings/b$a;

    return-object v0
.end method

.method public final b()Llive/hms/video/media/codec/HMSAudioCodec;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/b;->c:Llive/hms/video/media/codec/HMSAudioCodec;

    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/media/settings/b;->b:I

    return v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/media/settings/b;->d:Z

    return v0
.end method

.method public final e()D
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/media/settings/b;->a:D

    return-wide v0
.end method
