.class public Llive/hms/video/audio/HMSAudioManager;
.super Ljava/lang/Object;
.source "HMSAudioManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/audio/HMSAudioManager$d;,
        Llive/hms/video/audio/HMSAudioManager$c;,
        Llive/hms/video/audio/HMSAudioManager$AudioManagerState;,
        Llive/hms/video/audio/HMSAudioManager$AudioDevice;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/b/c;

.field private final b:Landroid/content/Context;

.field private final c:Landroid/media/AudioManager;

.field private d:Llive/hms/video/audio/HMSAudioManager$c;

.field private e:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

.field private f:I

.field private g:Z

.field private h:Z

.field private i:Z

.field private j:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

.field private k:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

.field private l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

.field private final m:Ljava/lang/String;

.field private final n:Llive/hms/video/audio/HMSBluetoothManager;

.field private o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Llive/hms/video/audio/HMSAudioManager$AudioDevice;",
            ">;"
        }
    .end annotation
.end field

.field private final p:Landroid/content/BroadcastReceiver;

.field private q:Landroid/media/AudioManager$OnAudioFocusChangeListener;

.field private final r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Llive/hms/video/audio/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Llive/hms/video/b/c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x2

    .line 2
    iput v0, p0, Llive/hms/video/audio/HMSAudioManager;->f:I

    .line 3
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->r:Ljava/util/List;

    .line 5
    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->a:Llive/hms/video/b/c;

    .line 6
    iput-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->b:Landroid/content/Context;

    const-string p2, "audio"

    .line 7
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/media/AudioManager;

    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    .line 8
    invoke-static {p1, p0}, Llive/hms/video/audio/HMSBluetoothManager;->k(Landroid/content/Context;Llive/hms/video/audio/HMSAudioManager;)Llive/hms/video/audio/HMSBluetoothManager;

    move-result-object p2

    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 9
    new-instance p2, Llive/hms/video/audio/HMSAudioManager$d;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, Llive/hms/video/audio/HMSAudioManager$d;-><init>(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/audio/HMSAudioManager$a;)V

    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->p:Landroid/content/BroadcastReceiver;

    .line 10
    sget-object p2, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->UNINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->e:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    .line 11
    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string p2, "speakerphone_preference"

    const-string v0, "auto"

    .line 12
    invoke-interface {p1, p2, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->m:Ljava/lang/String;

    .line 13
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "useSpeakerphone: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->m:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "HMSAudioManager"

    invoke-static {p2, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iget-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->m:Ljava/lang/String;

    const-string v0, "false"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 15
    sget-object p1, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->EARPIECE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    iput-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->j:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    goto :goto_0

    .line 16
    :cond_0
    sget-object p1, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->SPEAKER_PHONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    iput-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->j:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    .line 17
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "defaultAudioDevice: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->j:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    invoke-static {p2}, Llive/hms/video/utils/HMSLogger;->i(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic a(Llive/hms/video/audio/HMSAudioManager;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/audio/HMSAudioManager;->i:Z

    return p1
.end method

.method static synthetic b(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/audio/AudioChangeEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/audio/HMSAudioManager;->j(Llive/hms/video/audio/AudioChangeEvent;)V

    return-void
.end method

.method static synthetic c(Llive/hms/video/audio/HMSAudioManager;Ljava/util/Set;)Ljava/util/Set;
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    return-object p1
.end method

.method private e(Z)V
    .locals 1

    if-eqz p1, :cond_0

    return-void

    .line 1
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    const-string v0, "Expected condition to be true"

    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1
.end method

.method private f()Z
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->b:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.telephony"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method private g()Z
    .locals 9
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-ge v0, v1, :cond_0

    .line 2
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->isWiredHeadsetOn()Z

    move-result v0

    return v0

    .line 3
    :cond_0
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    move-result-object v0

    .line 4
    array-length v2, v0

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_3

    aget-object v5, v0, v4

    .line 5
    invoke-virtual {v5}, Landroid/media/AudioDeviceInfo;->getType()I

    move-result v5

    const-string v6, "HMSAudioManager"

    const/4 v7, 0x1

    if-ne v5, v1, :cond_1

    const-string v0, "hasWiredHeadset: found wired headset"

    .line 6
    invoke-static {v6, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return v7

    :cond_1
    const/16 v8, 0xb

    if-ne v5, v8, :cond_2

    const-string v0, "hasWiredHeadset: found USB audio device"

    .line 7
    invoke-static {v6, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return v7

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    return v3
.end method

.method private h(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->b:Landroid/content/Context;

    invoke-virtual {v0, p1, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    return-void
.end method

.method private j(Llive/hms/video/audio/AudioChangeEvent;)V
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/audio/a;

    .line 2
    invoke-interface {v1, p1}, Llive/hms/video/audio/a;->a(Llive/hms/video/audio/AudioChangeEvent;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private k(Llive/hms/video/audio/HMSAudioManager$AudioDevice;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "setAudioDeviceInternal(device="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSAudioManager"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    invoke-direct {p0, v0}, Llive/hms/video/audio/HMSAudioManager;->e(Z)V

    .line 3
    sget-object v0, Llive/hms/video/audio/HMSAudioManager$b;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v0, v0, v2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_3

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-eq v0, v2, :cond_2

    const/4 v2, 0x3

    if-eq v0, v2, :cond_1

    const/4 v2, 0x4

    if-eq v0, v2, :cond_0

    const-string v0, "Invalid audio device selection"

    .line 4
    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0, v3}, Llive/hms/video/audio/HMSAudioManager;->m(Z)V

    goto :goto_0

    .line 6
    :cond_1
    invoke-direct {p0, v3}, Llive/hms/video/audio/HMSAudioManager;->m(Z)V

    goto :goto_0

    .line 7
    :cond_2
    invoke-direct {p0, v3}, Llive/hms/video/audio/HMSAudioManager;->m(Z)V

    goto :goto_0

    .line 8
    :cond_3
    invoke-direct {p0, v2}, Llive/hms/video/audio/HMSAudioManager;->m(Z)V

    .line 9
    :goto_0
    iput-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->k:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    return-void
.end method

.method private l(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->isMicrophoneMute()Z

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0, p1}, Landroid/media/AudioManager;->setMicrophoneMute(Z)V

    return-void
.end method

.method private m(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->isSpeakerphoneOn()Z

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0, p1}, Landroid/media/AudioManager;->setSpeakerphoneOn(Z)V

    return-void
.end method

.method private p(Landroid/content/BroadcastReceiver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->b:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    return-void
.end method


# virtual methods
.method public d(Llive/hms/video/audio/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->r:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public i(Llive/hms/video/audio/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->r:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public n(Llive/hms/video/audio/b;Llive/hms/video/audio/HMSAudioManager$c;)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    const-string v0, "HMSAudioManager"

    const-string v1, "start HMSAudioManager"

    .line 1
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->e:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    sget-object v2, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->RUNNING:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    if-ne v1, v2, :cond_0

    const-string p1, "AudioManager is already active"

    .line 3
    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    const-string v1, "AudioManager starts..."

    .line 4
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->d:Llive/hms/video/audio/HMSAudioManager$c;

    .line 6
    sget-object p2, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->RUNNING:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->e:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    .line 7
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {p2}, Landroid/media/AudioManager;->getMode()I

    move-result p2

    iput p2, p0, Llive/hms/video/audio/HMSAudioManager;->f:I

    .line 8
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {p2}, Landroid/media/AudioManager;->isSpeakerphoneOn()Z

    move-result p2

    iput-boolean p2, p0, Llive/hms/video/audio/HMSAudioManager;->g:Z

    .line 9
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {p2}, Landroid/media/AudioManager;->isMicrophoneMute()Z

    move-result p2

    iput-boolean p2, p0, Llive/hms/video/audio/HMSAudioManager;->h:Z

    .line 10
    invoke-direct {p0}, Llive/hms/video/audio/HMSAudioManager;->g()Z

    move-result p2

    iput-boolean p2, p0, Llive/hms/video/audio/HMSAudioManager;->i:Z

    .line 11
    new-instance p2, Llive/hms/video/audio/HMSAudioManager$a;

    invoke-direct {p2, p0}, Llive/hms/video/audio/HMSAudioManager$a;-><init>(Llive/hms/video/audio/HMSAudioManager;)V

    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->q:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 12
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-lt p2, v1, :cond_1

    .line 13
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->a:Llive/hms/video/b/c;

    sget-object v1, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v1, v5, v6, v3}, Llive/hms/video/b/b;->b(JZ)Llive/hms/video/b/a;

    move-result-object v1

    invoke-virtual {p2, v1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 14
    new-instance p2, Landroid/media/AudioAttributes$Builder;

    invoke-direct {p2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 15
    invoke-virtual {p2, v2}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object p2

    .line 16
    invoke-virtual {p2, v4}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object p2

    .line 17
    invoke-virtual {p2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object p2

    .line 18
    new-instance v1, Landroid/media/AudioFocusRequest$Builder;

    invoke-direct {v1, v2}, Landroid/media/AudioFocusRequest$Builder;-><init>(I)V

    .line 19
    invoke-virtual {v1, v4}, Landroid/media/AudioFocusRequest$Builder;->setAcceptsDelayedFocusGain(Z)Landroid/media/AudioFocusRequest$Builder;

    move-result-object v1

    .line 20
    invoke-virtual {v1, p2}, Landroid/media/AudioFocusRequest$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p2

    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->q:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 21
    invoke-virtual {p2, v1}, Landroid/media/AudioFocusRequest$Builder;->setOnAudioFocusChangeListener(Landroid/media/AudioManager$OnAudioFocusChangeListener;)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p2

    .line 22
    invoke-virtual {p2}, Landroid/media/AudioFocusRequest$Builder;->build()Landroid/media/AudioFocusRequest;

    move-result-object p2

    .line 23
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v1, p2}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioFocusRequest;)I

    move-result p2

    goto :goto_0

    .line 24
    :cond_1
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->a:Llive/hms/video/b/c;

    sget-object v1, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v1, v5, v6, v4}, Llive/hms/video/b/b;->b(JZ)Llive/hms/video/b/a;

    move-result-object v1

    invoke-virtual {p2, v1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 25
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->q:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    invoke-virtual {p2, v1, v3, v2}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    move-result p2

    :goto_0
    if-ne p2, v4, :cond_2

    const-string p2, "Audio focus request granted for VOICE_CALL streams"

    .line 26
    invoke-static {v0, p2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    const-string p2, "Audio focus request failed"

    .line 27
    invoke-static {v0, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    :goto_1
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    const/4 v1, 0x3

    invoke-virtual {p2, v1}, Landroid/media/AudioManager;->setMode(I)V

    .line 29
    invoke-direct {p0, v3}, Llive/hms/video/audio/HMSAudioManager;->l(Z)V

    .line 30
    sget-object p2, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->NONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    .line 31
    iput-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->k:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    .line 32
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    invoke-interface {p2}, Ljava/util/Set;->clear()V

    .line 33
    iget-object p2, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {p2, p1}, Llive/hms/video/audio/HMSBluetoothManager;->u(Llive/hms/video/audio/b;)V

    .line 34
    invoke-virtual {p0}, Llive/hms/video/audio/HMSAudioManager;->q()V

    .line 35
    iget-object p1, p0, Llive/hms/video/audio/HMSAudioManager;->p:Landroid/content/BroadcastReceiver;

    new-instance p2, Landroid/content/IntentFilter;

    const-string v1, "android.intent.action.HEADSET_PLUG"

    invoke-direct {p2, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Llive/hms/video/audio/HMSAudioManager;->h(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    const-string p1, "AudioManager started"

    .line 36
    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public o()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    const-string v0, "HMSAudioManager"

    const-string v1, "stop"

    .line 1
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->e:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    sget-object v2, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->RUNNING:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    if-eq v1, v2, :cond_0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Trying to stop AudioManager in incorrect state: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSAudioManager;->e:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    sget-object v1, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->UNINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    iput-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->e:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    .line 5
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->p:Landroid/content/BroadcastReceiver;

    invoke-direct {p0, v1}, Llive/hms/video/audio/HMSAudioManager;->p(Landroid/content/BroadcastReceiver;)V

    .line 6
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v1}, Llive/hms/video/audio/HMSBluetoothManager;->y()V

    .line 7
    iget-boolean v1, p0, Llive/hms/video/audio/HMSAudioManager;->g:Z

    invoke-direct {p0, v1}, Llive/hms/video/audio/HMSAudioManager;->m(Z)V

    .line 8
    iget-boolean v1, p0, Llive/hms/video/audio/HMSAudioManager;->h:Z

    invoke-direct {p0, v1}, Llive/hms/video/audio/HMSAudioManager;->l(Z)V

    .line 9
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    iget v2, p0, Llive/hms/video/audio/HMSAudioManager;->f:I

    invoke-virtual {v1, v2}, Landroid/media/AudioManager;->setMode(I)V

    .line 10
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->c:Landroid/media/AudioManager;

    iget-object v2, p0, Llive/hms/video/audio/HMSAudioManager;->q:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    invoke-virtual {v1, v2}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->q:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    const-string v2, "Abandoned audio focus for VOICE_CALL streams"

    .line 12
    invoke-static {v0, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    iput-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->d:Llive/hms/video/audio/HMSAudioManager$c;

    const-string v1, "AudioManager stopped"

    .line 14
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public q()V
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "--- updateAudioDeviceState: wired headset="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Llive/hms/video/audio/HMSAudioManager;->i:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", BT state="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 2
    invoke-virtual {v2}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "HMSAudioManager"

    .line 3
    invoke-static {v2, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Device status: available="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", selected="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->k:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ", user selected="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v0

    sget-object v4, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_AVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v4, :cond_0

    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 6
    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v0

    sget-object v4, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_UNAVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v4, :cond_0

    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 7
    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v0

    sget-object v4, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_DISCONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-ne v0, v4, :cond_1

    .line 8
    :cond_0
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->C()V

    .line 9
    :cond_1
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 10
    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v4}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v4

    sget-object v5, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v4, v5, :cond_2

    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 11
    invoke-virtual {v4}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v4

    sget-object v5, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v4, v5, :cond_2

    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 12
    invoke-virtual {v4}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v4

    sget-object v5, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_AVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-ne v4, v5, :cond_3

    .line 13
    :cond_2
    sget-object v4, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->BLUETOOTH:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 14
    :cond_3
    iget-boolean v4, p0, Llive/hms/video/audio/HMSAudioManager;->i:Z

    if-eqz v4, :cond_4

    .line 15
    sget-object v4, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->WIRED_HEADSET:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 16
    :cond_4
    sget-object v4, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->SPEAKER_PHONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 17
    invoke-direct {p0}, Llive/hms/video/audio/HMSAudioManager;->f()Z

    move-result v4

    if-eqz v4, :cond_5

    .line 18
    sget-object v4, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->EARPIECE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_5
    :goto_0
    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    invoke-interface {v4, v0}, Ljava/util/Set;->equals(Ljava/lang/Object;)Z

    move-result v4

    const/4 v5, 0x1

    xor-int/2addr v4, v5

    .line 20
    iput-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    .line 21
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v0

    sget-object v6, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_UNAVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-ne v0, v6, :cond_6

    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    sget-object v6, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->BLUETOOTH:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-ne v0, v6, :cond_6

    .line 22
    sget-object v0, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->NONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    iput-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    .line 23
    :cond_6
    iget-boolean v0, p0, Llive/hms/video/audio/HMSAudioManager;->i:Z

    if-eqz v0, :cond_7

    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    sget-object v6, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->SPEAKER_PHONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-ne v0, v6, :cond_7

    .line 24
    sget-object v0, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->WIRED_HEADSET:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    iput-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    .line 25
    :cond_7
    iget-boolean v0, p0, Llive/hms/video/audio/HMSAudioManager;->i:Z

    if-nez v0, :cond_8

    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    sget-object v6, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->WIRED_HEADSET:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-ne v0, v6, :cond_8

    .line 26
    sget-object v0, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->SPEAKER_PHONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    iput-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    .line 27
    :cond_8
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 28
    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v0

    sget-object v6, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_AVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    const/4 v7, 0x0

    if-ne v0, v6, :cond_a

    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    sget-object v6, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->NONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-eq v0, v6, :cond_9

    sget-object v6, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->BLUETOOTH:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-ne v0, v6, :cond_a

    :cond_9
    const/4 v0, 0x1

    goto :goto_1

    :cond_a
    const/4 v0, 0x0

    .line 29
    :goto_1
    iget-object v6, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 30
    invoke-virtual {v6}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v6

    sget-object v8, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v6, v8, :cond_b

    iget-object v6, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 31
    invoke-virtual {v6}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v6

    sget-object v8, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-ne v6, v8, :cond_c

    :cond_b
    iget-object v6, p0, Llive/hms/video/audio/HMSAudioManager;->l:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    sget-object v8, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->NONE:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-eq v6, v8, :cond_c

    sget-object v8, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->BLUETOOTH:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-eq v6, v8, :cond_c

    const/4 v7, 0x1

    .line 32
    :cond_c
    iget-object v6, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v6}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v6

    sget-object v8, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_AVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v6, v8, :cond_d

    iget-object v6, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 33
    invoke-virtual {v6}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v6

    sget-object v8, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v6, v8, :cond_d

    iget-object v6, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 34
    invoke-virtual {v6}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v6

    sget-object v8, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-ne v6, v8, :cond_e

    .line 35
    :cond_d
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Need BT audio: start="

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v8, ", stop="

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    .line 36
    invoke-virtual {v1}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 37
    invoke-static {v2, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_e
    if-eqz v7, :cond_f

    .line 38
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v1}, Llive/hms/video/audio/HMSBluetoothManager;->z()V

    .line 39
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v1}, Llive/hms/video/audio/HMSBluetoothManager;->C()V

    :cond_f
    if-eqz v0, :cond_10

    if-nez v7, :cond_10

    .line 40
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->v()Z

    move-result v0

    if-nez v0, :cond_10

    .line 41
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    sget-object v1, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->BLUETOOTH:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    invoke-interface {v0, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_10
    move v5, v4

    .line 42
    :goto_2
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->n:Llive/hms/video/audio/HMSBluetoothManager;

    invoke-virtual {v0}, Llive/hms/video/audio/HMSBluetoothManager;->n()Llive/hms/video/audio/HMSBluetoothManager$State;

    move-result-object v0

    sget-object v1, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-ne v0, v1, :cond_11

    .line 43
    sget-object v0, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->BLUETOOTH:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    goto :goto_3

    .line 44
    :cond_11
    iget-boolean v0, p0, Llive/hms/video/audio/HMSAudioManager;->i:Z

    if-eqz v0, :cond_12

    .line 45
    sget-object v0, Llive/hms/video/audio/HMSAudioManager$AudioDevice;->WIRED_HEADSET:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    goto :goto_3

    .line 46
    :cond_12
    iget-object v0, p0, Llive/hms/video/audio/HMSAudioManager;->j:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    .line 47
    :goto_3
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->k:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    if-ne v0, v1, :cond_13

    if-eqz v5, :cond_15

    .line 48
    :cond_13
    invoke-direct {p0, v0}, Llive/hms/video/audio/HMSAudioManager;->k(Llive/hms/video/audio/HMSAudioManager$AudioDevice;)V

    .line 49
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "New device status: available="

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->d:Llive/hms/video/audio/HMSAudioManager$c;

    if-eqz v1, :cond_14

    .line 51
    iget-object v3, p0, Llive/hms/video/audio/HMSAudioManager;->k:Llive/hms/video/audio/HMSAudioManager$AudioDevice;

    iget-object v4, p0, Llive/hms/video/audio/HMSAudioManager;->o:Ljava/util/Set;

    invoke-interface {v1, v3, v4}, Llive/hms/video/audio/HMSAudioManager$c;->a(Llive/hms/video/audio/HMSAudioManager$AudioDevice;Ljava/util/Set;)V

    .line 52
    :cond_14
    iget-object v1, p0, Llive/hms/video/audio/HMSAudioManager;->a:Llive/hms/video/b/c;

    sget-object v3, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v3, v0}, Llive/hms/video/b/b;->n(Llive/hms/video/audio/HMSAudioManager$AudioDevice;)Llive/hms/video/b/a;

    move-result-object v0

    invoke-virtual {v1, v0}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    :cond_15
    const-string v0, "--- updateAudioDeviceState done"

    .line 53
    invoke-static {v2, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
