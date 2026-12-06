.class public Lorg/webrtc/audio/JavaAudioDeviceModule$f;
.super Ljava/lang/Object;
.source "JavaAudioDeviceModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/audio/JavaAudioDeviceModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Ljava/util/concurrent/ScheduledExecutorService;

.field private final c:Landroid/media/AudioManager;

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:Lorg/webrtc/audio/JavaAudioDeviceModule$d;

.field private i:Lorg/webrtc/audio/JavaAudioDeviceModule$b;

.field private j:Lorg/webrtc/audio/JavaAudioDeviceModule$g;

.field private k:Lorg/webrtc/audio/JavaAudioDeviceModule$e;

.field private l:Lorg/webrtc/audio/JavaAudioDeviceModule$c;

.field private m:Z

.field private n:Z

.field private o:Z

.field private p:Z

.field private q:Landroid/media/AudioAttributes;

.field private r:Z


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x7

    .line 3
    iput v0, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->f:I

    const/4 v0, 0x2

    .line 4
    iput v0, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->g:I

    .line 5
    invoke-static {}, Lorg/webrtc/audio/JavaAudioDeviceModule;->c()Z

    move-result v0

    iput-boolean v0, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->m:Z

    .line 6
    invoke-static {}, Lorg/webrtc/audio/JavaAudioDeviceModule;->d()Z

    move-result v0

    iput-boolean v0, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->n:Z

    .line 7
    iput-object p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->a:Landroid/content/Context;

    const-string v0, "audio"

    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    iput-object p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->c:Landroid/media/AudioManager;

    .line 9
    invoke-static {p1}, Lorg/webrtc/audio/c;->a(Landroid/media/AudioManager;)I

    move-result p1

    iput p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->d:I

    .line 10
    iget-object p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->c:Landroid/media/AudioManager;

    invoke-static {p1}, Lorg/webrtc/audio/c;->a(Landroid/media/AudioManager;)I

    move-result p1

    iput p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->e:I

    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->r:Z

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Lorg/webrtc/audio/JavaAudioDeviceModule$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;-><init>(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public a()Lorg/webrtc/audio/JavaAudioDeviceModule;
    .locals 20

    move-object/from16 v0, p0

    const-string v1, "JavaAudioDeviceModule"

    const-string v2, "createAudioDeviceModule"

    .line 1
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-boolean v2, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->n:Z

    if-eqz v2, :cond_0

    const-string v2, "HW NS will be used."

    .line 3
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-static {}, Lorg/webrtc/audio/JavaAudioDeviceModule;->d()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "Overriding default behavior; now using WebRTC NS!"

    .line 5
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const-string v2, "HW NS will not be used."

    .line 6
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    :goto_0
    iget-boolean v2, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->m:Z

    if-eqz v2, :cond_2

    const-string v2, "HW AEC will be used."

    .line 8
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    .line 9
    :cond_2
    invoke-static {}, Lorg/webrtc/audio/JavaAudioDeviceModule;->c()Z

    move-result v2

    if-eqz v2, :cond_3

    const-string v2, "Overriding default behavior; now using WebRTC AEC!"

    .line 10
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    const-string v2, "HW AEC will not be used."

    .line 11
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    :goto_1
    iget-boolean v2, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->r:Z

    if-eqz v2, :cond_4

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-lt v2, v3, :cond_4

    const-string v2, "Low latency mode will be used."

    .line 13
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    :cond_4
    iget-object v1, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->b:Ljava/util/concurrent/ScheduledExecutorService;

    if-nez v1, :cond_5

    .line 15
    invoke-static {}, Lorg/webrtc/audio/WebRtcAudioRecord;->b()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v1

    :cond_5
    move-object v4, v1

    .line 16
    new-instance v1, Lorg/webrtc/audio/WebRtcAudioRecord;

    iget-object v3, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->a:Landroid/content/Context;

    iget-object v5, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->c:Landroid/media/AudioManager;

    iget v6, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->f:I

    iget v7, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->g:I

    iget-object v8, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->i:Lorg/webrtc/audio/JavaAudioDeviceModule$b;

    iget-object v9, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->l:Lorg/webrtc/audio/JavaAudioDeviceModule$c;

    iget-object v10, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->j:Lorg/webrtc/audio/JavaAudioDeviceModule$g;

    iget-boolean v11, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->m:Z

    iget-boolean v12, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->n:Z

    move-object v2, v1

    invoke-direct/range {v2 .. v12}, Lorg/webrtc/audio/WebRtcAudioRecord;-><init>(Landroid/content/Context;Ljava/util/concurrent/ScheduledExecutorService;Landroid/media/AudioManager;IILorg/webrtc/audio/JavaAudioDeviceModule$b;Lorg/webrtc/audio/JavaAudioDeviceModule$c;Lorg/webrtc/audio/JavaAudioDeviceModule$g;ZZ)V

    .line 17
    new-instance v9, Lorg/webrtc/audio/WebRtcAudioTrack;

    iget-object v14, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->a:Landroid/content/Context;

    iget-object v15, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->c:Landroid/media/AudioManager;

    iget-object v2, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->q:Landroid/media/AudioAttributes;

    iget-object v3, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->h:Lorg/webrtc/audio/JavaAudioDeviceModule$d;

    iget-object v4, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->k:Lorg/webrtc/audio/JavaAudioDeviceModule$e;

    iget-boolean v5, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->r:Z

    move-object v13, v9

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move/from16 v19, v5

    invoke-direct/range {v13 .. v19}, Lorg/webrtc/audio/WebRtcAudioTrack;-><init>(Landroid/content/Context;Landroid/media/AudioManager;Landroid/media/AudioAttributes;Lorg/webrtc/audio/JavaAudioDeviceModule$d;Lorg/webrtc/audio/JavaAudioDeviceModule$e;Z)V

    .line 18
    new-instance v2, Lorg/webrtc/audio/JavaAudioDeviceModule;

    iget-object v6, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->a:Landroid/content/Context;

    iget-object v7, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->c:Landroid/media/AudioManager;

    iget v10, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->d:I

    iget v11, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->e:I

    iget-boolean v12, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->o:Z

    iget-boolean v13, v0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->p:Z

    const/4 v14, 0x0

    move-object v5, v2

    move-object v8, v1

    invoke-direct/range {v5 .. v14}, Lorg/webrtc/audio/JavaAudioDeviceModule;-><init>(Landroid/content/Context;Landroid/media/AudioManager;Lorg/webrtc/audio/WebRtcAudioRecord;Lorg/webrtc/audio/WebRtcAudioTrack;IIZZLorg/webrtc/audio/JavaAudioDeviceModule$a;)V

    return-object v2
.end method

.method public b(Lorg/webrtc/audio/JavaAudioDeviceModule$b;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->i:Lorg/webrtc/audio/JavaAudioDeviceModule$b;

    return-object p0
.end method

.method public c(Lorg/webrtc/audio/JavaAudioDeviceModule$c;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->l:Lorg/webrtc/audio/JavaAudioDeviceModule$c;

    return-object p0
.end method

.method public d(Lorg/webrtc/audio/JavaAudioDeviceModule$d;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->h:Lorg/webrtc/audio/JavaAudioDeviceModule$d;

    return-object p0
.end method

.method public e(Z)Lorg/webrtc/audio/JavaAudioDeviceModule$f;
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    invoke-static {}, Lorg/webrtc/audio/JavaAudioDeviceModule;->c()Z

    move-result v0

    if-nez v0, :cond_0

    const-string p1, "JavaAudioDeviceModule"

    const-string v0, "HW AEC not supported"

    .line 2
    invoke-static {p1, v0}, Lorg/webrtc/Logging;->d(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 3
    :cond_0
    iput-boolean p1, p0, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->m:Z

    return-object p0
.end method
