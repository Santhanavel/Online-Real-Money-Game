.class public Lorg/webrtc/b2;
.super Lorg/webrtc/MediaSource;
.source "VideoSource.java"


# instance fields
.field private final b:Lorg/webrtc/NativeAndroidVideoTrackSource;

.field private final c:Ljava/lang/Object;

.field private d:Lorg/webrtc/VideoProcessor;

.field private e:Z

.field private final f:Lorg/webrtc/h0;


# direct methods
.method public constructor <init>(J)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lorg/webrtc/MediaSource;-><init>(J)V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/b2;->c:Ljava/lang/Object;

    .line 3
    new-instance v0, Lorg/webrtc/b2$a;

    invoke-direct {v0, p0}, Lorg/webrtc/b2$a;-><init>(Lorg/webrtc/b2;)V

    iput-object v0, p0, Lorg/webrtc/b2;->f:Lorg/webrtc/h0;

    .line 4
    new-instance v0, Lorg/webrtc/NativeAndroidVideoTrackSource;

    invoke-direct {v0, p1, p2}, Lorg/webrtc/NativeAndroidVideoTrackSource;-><init>(J)V

    iput-object v0, p0, Lorg/webrtc/b2;->b:Lorg/webrtc/NativeAndroidVideoTrackSource;

    return-void
.end method

.method static synthetic d(Lorg/webrtc/b2;)Lorg/webrtc/NativeAndroidVideoTrackSource;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/b2;->b:Lorg/webrtc/NativeAndroidVideoTrackSource;

    return-object p0
.end method

.method static synthetic e(Lorg/webrtc/b2;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/b2;->c:Ljava/lang/Object;

    return-object p0
.end method

.method static synthetic f(Lorg/webrtc/b2;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/webrtc/b2;->e:Z

    return p1
.end method

.method static synthetic g(Lorg/webrtc/b2;)Lorg/webrtc/VideoProcessor;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/b2;->d:Lorg/webrtc/VideoProcessor;

    return-object p0
.end method


# virtual methods
.method public h()Lorg/webrtc/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/b2;->f:Lorg/webrtc/h0;

    return-object v0
.end method

.method i()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lorg/webrtc/MediaSource;->b()J

    move-result-wide v0

    return-wide v0
.end method
