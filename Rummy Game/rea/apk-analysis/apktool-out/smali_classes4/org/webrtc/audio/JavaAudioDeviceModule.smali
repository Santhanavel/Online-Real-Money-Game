.class public Lorg/webrtc/audio/JavaAudioDeviceModule;
.super Ljava/lang/Object;
.source "JavaAudioDeviceModule.java"

# interfaces
.implements Lorg/webrtc/audio/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/audio/JavaAudioDeviceModule$e;,
        Lorg/webrtc/audio/JavaAudioDeviceModule$d;,
        Lorg/webrtc/audio/JavaAudioDeviceModule$AudioTrackStartErrorCode;,
        Lorg/webrtc/audio/JavaAudioDeviceModule$g;,
        Lorg/webrtc/audio/JavaAudioDeviceModule$c;,
        Lorg/webrtc/audio/JavaAudioDeviceModule$b;,
        Lorg/webrtc/audio/JavaAudioDeviceModule$AudioRecordStartErrorCode;,
        Lorg/webrtc/audio/JavaAudioDeviceModule$f;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/media/AudioManager;

.field private final c:Lorg/webrtc/audio/WebRtcAudioRecord;

.field private final d:Lorg/webrtc/audio/WebRtcAudioTrack;

.field private final e:I

.field private final f:I

.field private final g:Z

.field private final h:Z

.field private final i:Ljava/lang/Object;

.field private j:J


# direct methods
.method private constructor <init>(Landroid/content/Context;Landroid/media/AudioManager;Lorg/webrtc/audio/WebRtcAudioRecord;Lorg/webrtc/audio/WebRtcAudioTrack;IIZZ)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->i:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->a:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->b:Landroid/media/AudioManager;

    .line 6
    iput-object p3, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->c:Lorg/webrtc/audio/WebRtcAudioRecord;

    .line 7
    iput-object p4, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->d:Lorg/webrtc/audio/WebRtcAudioTrack;

    .line 8
    iput p5, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->e:I

    .line 9
    iput p6, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->f:I

    .line 10
    iput-boolean p7, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->g:Z

    .line 11
    iput-boolean p8, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->h:Z

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Landroid/media/AudioManager;Lorg/webrtc/audio/WebRtcAudioRecord;Lorg/webrtc/audio/WebRtcAudioTrack;IIZZLorg/webrtc/audio/JavaAudioDeviceModule$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p8}, Lorg/webrtc/audio/JavaAudioDeviceModule;-><init>(Landroid/content/Context;Landroid/media/AudioManager;Lorg/webrtc/audio/WebRtcAudioRecord;Lorg/webrtc/audio/WebRtcAudioTrack;IIZZ)V

    return-void
.end method

.method public static b(Landroid/content/Context;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;
    .locals 2

    .line 1
    new-instance v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;-><init>(Landroid/content/Context;Lorg/webrtc/audio/JavaAudioDeviceModule$a;)V

    return-object v0
.end method

.method public static c()Z
    .locals 1

    .line 1
    invoke-static {}, Lorg/webrtc/audio/b;->b()Z

    move-result v0

    return v0
.end method

.method public static d()Z
    .locals 1

    .line 1
    invoke-static {}, Lorg/webrtc/audio/b;->d()Z

    move-result v0

    return v0
.end method

.method private static native nativeCreateAudioDeviceModule(Landroid/content/Context;Landroid/media/AudioManager;Lorg/webrtc/audio/WebRtcAudioRecord;Lorg/webrtc/audio/WebRtcAudioTrack;IIZZ)J
.end method


# virtual methods
.method public a()J
    .locals 14

    .line 1
    iget-object v0, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->i:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->j:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-nez v5, :cond_0

    .line 3
    iget-object v6, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->a:Landroid/content/Context;

    iget-object v7, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->b:Landroid/media/AudioManager;

    iget-object v8, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->c:Lorg/webrtc/audio/WebRtcAudioRecord;

    iget-object v9, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->d:Lorg/webrtc/audio/WebRtcAudioTrack;

    iget v10, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->e:I

    iget v11, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->f:I

    iget-boolean v12, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->g:Z

    iget-boolean v13, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->h:Z

    invoke-static/range {v6 .. v13}, Lorg/webrtc/audio/JavaAudioDeviceModule;->nativeCreateAudioDeviceModule(Landroid/content/Context;Landroid/media/AudioManager;Lorg/webrtc/audio/WebRtcAudioRecord;Lorg/webrtc/audio/WebRtcAudioTrack;IIZZ)J

    move-result-wide v1

    iput-wide v1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->j:J

    .line 4
    :cond_0
    iget-wide v1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule;->j:J

    monitor-exit v0

    return-wide v1

    :catchall_0
    move-exception v1

    .line 5
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
