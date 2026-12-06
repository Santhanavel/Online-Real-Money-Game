.class Lorg/webrtc/audio/c;
.super Ljava/lang/Object;
.source "WebRtcAudioManager.java"


# direct methods
.method static a(Landroid/media/AudioManager;)I
    .locals 3

    .line 1
    invoke-static {}, Lorg/webrtc/audio/d;->b()Z

    move-result v0

    const-string v1, "WebRtcAudioManagerExternal"

    if-eqz v0, :cond_0

    const-string p0, "Running emulator, overriding sample rate to 8 kHz."

    .line 2
    invoke-static {v1, p0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p0, 0x1f40

    return p0

    .line 3
    :cond_0
    invoke-static {p0}, Lorg/webrtc/audio/c;->b(Landroid/media/AudioManager;)I

    move-result p0

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Sample rate is set to "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " Hz"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return p0
.end method

.method private static b(Landroid/media/AudioManager;)I
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x3e80

    const/16 v2, 0x11

    if-ge v0, v2, :cond_0

    return v1

    :cond_0
    const-string v0, "android.media.property.OUTPUT_SAMPLE_RATE"

    .line 2
    invoke-virtual {p0, v0}, Landroid/media/AudioManager;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    :goto_0
    return v1
.end method
