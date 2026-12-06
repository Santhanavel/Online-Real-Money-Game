.class Llive/hms/video/audio/HMSBluetoothManager;
.super Ljava/lang/Object;
.source "HMSBluetoothManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/audio/HMSBluetoothManager$b;,
        Llive/hms/video/audio/HMSBluetoothManager$c;,
        Llive/hms/video/audio/HMSBluetoothManager$State;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Llive/hms/video/audio/HMSAudioManager;

.field private final c:Landroid/media/AudioManager;

.field private final d:Landroid/os/Handler;

.field e:I

.field private f:Llive/hms/video/audio/HMSBluetoothManager$State;

.field private final g:Landroid/bluetooth/BluetoothProfile$ServiceListener;

.field private h:Landroid/bluetooth/BluetoothAdapter;

.field private i:Landroid/bluetooth/BluetoothHeadset;

.field private j:Landroid/bluetooth/BluetoothDevice;

.field private final k:Landroid/content/BroadcastReceiver;

.field private final l:Ljava/lang/Runnable;


# direct methods
.method protected constructor <init>(Landroid/content/Context;Llive/hms/video/audio/HMSAudioManager;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Llive/hms/video/audio/HMSBluetoothManager$a;

    invoke-direct {v0, p0}, Llive/hms/video/audio/HMSBluetoothManager$a;-><init>(Llive/hms/video/audio/HMSBluetoothManager;)V

    iput-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->l:Ljava/lang/Runnable;

    const-string v0, "HMSBluetoothManager"

    const-string v1, "ctor"

    .line 3
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->a:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Llive/hms/video/audio/HMSBluetoothManager;->b:Llive/hms/video/audio/HMSAudioManager;

    .line 6
    invoke-virtual {p0, p1}, Llive/hms/video/audio/HMSBluetoothManager;->l(Landroid/content/Context;)Landroid/media/AudioManager;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->c:Landroid/media/AudioManager;

    .line 7
    sget-object p1, Llive/hms/video/audio/HMSBluetoothManager$State;->UNINITIALIZED:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    .line 8
    new-instance p1, Llive/hms/video/audio/HMSBluetoothManager$c;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Llive/hms/video/audio/HMSBluetoothManager$c;-><init>(Llive/hms/video/audio/HMSBluetoothManager;Llive/hms/video/audio/HMSBluetoothManager$a;)V

    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->g:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    .line 9
    new-instance p1, Llive/hms/video/audio/HMSBluetoothManager$b;

    invoke-direct {p1, p0, p2}, Llive/hms/video/audio/HMSBluetoothManager$b;-><init>(Llive/hms/video/audio/HMSBluetoothManager;Llive/hms/video/audio/HMSBluetoothManager$a;)V

    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->k:Landroid/content/BroadcastReceiver;

    .line 10
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->d:Landroid/os/Handler;

    return-void
.end method

.method private B()V
    .locals 2

    const-string v0, "HMSBluetoothManager"

    const-string v1, "updateAudioDeviceState"

    .line 1
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->b:Llive/hms/video/audio/HMSAudioManager;

    invoke-virtual {v0}, Llive/hms/video/audio/HMSAudioManager;->q()V

    return-void
.end method

.method static synthetic a(Llive/hms/video/audio/HMSBluetoothManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->i()V

    return-void
.end method

.method static synthetic b(Llive/hms/video/audio/HMSBluetoothManager;)Llive/hms/video/audio/HMSBluetoothManager$State;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    return-object p0
.end method

.method static synthetic c(Llive/hms/video/audio/HMSBluetoothManager;Llive/hms/video/audio/HMSBluetoothManager$State;)Llive/hms/video/audio/HMSBluetoothManager$State;
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    return-object p1
.end method

.method static synthetic d(Llive/hms/video/audio/HMSBluetoothManager;Landroid/bluetooth/BluetoothHeadset;)Landroid/bluetooth/BluetoothHeadset;
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    return-object p1
.end method

.method static synthetic e(Llive/hms/video/audio/HMSBluetoothManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->B()V

    return-void
.end method

.method static synthetic f(Llive/hms/video/audio/HMSBluetoothManager;Landroid/bluetooth/BluetoothDevice;)Landroid/bluetooth/BluetoothDevice;
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    return-object p1
.end method

.method static synthetic g(Llive/hms/video/audio/HMSBluetoothManager;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/audio/HMSBluetoothManager;->x(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic h(Llive/hms/video/audio/HMSBluetoothManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->j()V

    return-void
.end method

.method private i()V
    .locals 4

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    sget-object v1, Llive/hms/video/audio/HMSBluetoothManager$State;->UNINITIALIZED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v1, :cond_5

    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    if-nez v0, :cond_0

    goto/16 :goto_2

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "bluetoothTimeout: BT state="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", attempts: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", SCO is on: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->r()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSBluetoothManager"

    .line 4
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 5
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    sget-object v2, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v2, :cond_1

    return-void

    .line 6
    :cond_1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothHeadset;->getConnectedDevices()Ljava/util/List;

    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    if-lez v2, :cond_3

    .line 8
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothDevice;

    iput-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 9
    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    invoke-virtual {v2, v0}, Landroid/bluetooth/BluetoothHeadset;->isAudioConnected(Landroid/bluetooth/BluetoothDevice;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "SCO connected with "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    invoke-virtual {v2}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x1

    goto :goto_0

    .line 11
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "SCO is not connected with "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    invoke-virtual {v2}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_4

    .line 12
    sget-object v0, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTED:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    .line 13
    iput v3, p0, Llive/hms/video/audio/HMSBluetoothManager;->e:I

    goto :goto_1

    :cond_4
    const-string v0, "BT failed to connect after timeout"

    .line 14
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    invoke-virtual {p0}, Llive/hms/video/audio/HMSBluetoothManager;->z()V

    .line 16
    :goto_1
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->B()V

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "bluetoothTimeout done: BT state="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_5
    :goto_2
    return-void
.end method

.method private j()V
    .locals 2

    const-string v0, "HMSBluetoothManager"

    const-string v1, "cancelTimer"

    .line 1
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->d:Landroid/os/Handler;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->l:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    return-void
.end method

.method static k(Landroid/content/Context;Llive/hms/video/audio/HMSAudioManager;)Llive/hms/video/audio/HMSBluetoothManager;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "create"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Llive/hms/video/utils/s;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSBluetoothManager"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    new-instance v0, Llive/hms/video/audio/HMSBluetoothManager;

    invoke-direct {v0, p0, p1}, Llive/hms/video/audio/HMSBluetoothManager;-><init>(Landroid/content/Context;Llive/hms/video/audio/HMSAudioManager;)V

    return-object v0
.end method

.method private r()Z
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->isBluetoothScoOn()Z

    move-result v0

    return v0
.end method

.method private w()V
    .locals 4

    const-string v0, "HMSBluetoothManager"

    const-string v1, "startTimer"

    .line 1
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->d:Landroid/os/Handler;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->l:Ljava/lang/Runnable;

    const-wide/16 v2, 0xfa0

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private x(I)Ljava/lang/String;
    .locals 1

    if-eqz p1, :cond_3

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    packed-switch p1, :pswitch_data_0

    const-string p1, "INVALID"

    return-object p1

    :pswitch_0
    const-string p1, "TURNING_OFF"

    return-object p1

    :pswitch_1
    const-string p1, "ON"

    return-object p1

    :pswitch_2
    const-string p1, "TURNING_ON"

    return-object p1

    :pswitch_3
    const-string p1, "OFF"

    return-object p1

    :cond_0
    const-string p1, "DISCONNECTING"

    return-object p1

    :cond_1
    const-string p1, "CONNECTED"

    return-object p1

    :cond_2
    const-string p1, "CONNECTING"

    return-object p1

    :cond_3
    const-string p1, "DISCONNECTED"

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method protected A(Landroid/content/BroadcastReceiver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->a:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    return-void
.end method

.method public C()V
    .locals 4

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    sget-object v1, Llive/hms/video/audio/HMSBluetoothManager$State;->UNINITIALIZED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v1, :cond_2

    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    if-nez v0, :cond_0

    goto/16 :goto_1

    :cond_0
    const-string v0, "HMSBluetoothManager"

    const-string v1, "updateDevice"

    .line 2
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    invoke-virtual {v1}, Landroid/bluetooth/BluetoothHeadset;->getConnectedDevices()Ljava/util/List;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 6
    sget-object v1, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_UNAVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    const-string v1, "No connected bluetooth headset"

    .line 7
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    .line 8
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/bluetooth/BluetoothDevice;

    iput-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 9
    sget-object v1, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_AVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Connected bluetooth headset: name="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 11
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", state="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    iget-object v3, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 12
    invoke-virtual {v2, v3}, Landroid/bluetooth/BluetoothHeadset;->getConnectionState(Landroid/bluetooth/BluetoothDevice;)I

    move-result v2

    invoke-direct {p0, v2}, Llive/hms/video/audio/HMSBluetoothManager;->x(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", SCO audio="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    iget-object v3, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 13
    invoke-virtual {v2, v3}, Landroid/bluetooth/BluetoothHeadset;->isAudioConnected(Landroid/bluetooth/BluetoothDevice;)Z

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "updateDevice done: BT state="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    :goto_1
    return-void
.end method

.method protected l(Landroid/content/Context;)Landroid/media/AudioManager;
    .locals 1

    const-string v0, "audio"

    .line 1
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    return-object p1
.end method

.method protected m(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->h:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {v0, p1, p2, p3}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    move-result p1

    return p1
.end method

.method public n()Llive/hms/video/audio/HMSBluetoothManager$State;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    return-object v0
.end method

.method protected o(Landroid/content/Context;)Z
    .locals 1

    const-string v0, "android.permission.BLUETOOTH_CONNECT"

    .line 1
    invoke-virtual {p1, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method protected p(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->a:Landroid/content/Context;

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v1

    invoke-virtual {p1, p2, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method protected q()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-le v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method protected s(Landroid/bluetooth/BluetoothAdapter;)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HardwareIds"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "BluetoothAdapter: enabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->isEnabled()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", state="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getState()I

    move-result v1

    invoke-direct {p0, v1}, Llive/hms/video/audio/HMSBluetoothManager;->x(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", name="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", address="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getAddress()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "HMSBluetoothManager"

    .line 6
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 7
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothAdapter;->getBondedDevices()Ljava/util/Set;

    move-result-object p1

    .line 8
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "paired devices:"

    .line 9
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/bluetooth/BluetoothDevice;

    .line 11
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, " name="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_0
    return-void
.end method

.method protected t(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->a:Landroid/content/Context;

    invoke-virtual {v0, p1, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    return-void
.end method

.method public u(Llive/hms/video/audio/b;)V
    .locals 6

    const-string v0, "HMSBluetoothManager"

    const-string v1, "start"

    .line 1
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->a:Landroid/content/Context;

    const-string v2, "android.permission.BLUETOOTH"

    invoke-virtual {p0, v1, v2}, Llive/hms/video/audio/HMSBluetoothManager;->p(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    xor-int/2addr v1, v2

    .line 3
    invoke-virtual {p0}, Llive/hms/video/audio/HMSBluetoothManager;->q()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    iget-object v3, p0, Llive/hms/video/audio/HMSBluetoothManager;->a:Landroid/content/Context;

    invoke-virtual {p0, v3}, Llive/hms/video/audio/HMSBluetoothManager;->o(Landroid/content/Context;)Z

    move-result v3

    if-nez v3, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    const/4 v5, 0x0

    if-eqz v1, :cond_1

    .line 4
    sget-object v1, Llive/hms/video/audio/BluetoothErrorType;->NO_BLUETOOTH_PERMISSON:Llive/hms/video/audio/BluetoothErrorType;

    goto :goto_1

    :cond_1
    if-eqz v3, :cond_2

    .line 5
    sget-object v1, Llive/hms/video/audio/BluetoothErrorType;->NO_BLUETOOTH_CONNECT_PERMISSION:Llive/hms/video/audio/BluetoothErrorType;

    goto :goto_1

    :cond_2
    move-object v1, v5

    :goto_1
    if-eqz v1, :cond_3

    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Process (pid="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ") lacks either BLUETOOTH permission or BLUETOOTH_CONNECT permission (required on android 12). Bluetooth was not initialized. To use bluetooth headsets, please grant those permissions."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 7
    invoke-interface {p1, v1}, Llive/hms/video/audio/b;->a(Llive/hms/video/audio/BluetoothErrorType;)V

    return-void

    .line 8
    :cond_3
    iget-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    sget-object v1, Llive/hms/video/audio/HMSBluetoothManager$State;->UNINITIALIZED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq p1, v1, :cond_4

    const-string p1, "Invalid BT state"

    .line 9
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 10
    :cond_4
    iput-object v5, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    .line 11
    iput-object v5, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 12
    iput v4, p0, Llive/hms/video/audio/HMSBluetoothManager;->e:I

    .line 13
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->h:Landroid/bluetooth/BluetoothAdapter;

    if-nez p1, :cond_5

    const-string p1, "Device does not support Bluetooth"

    .line 14
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 15
    :cond_5
    iget-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->c:Landroid/media/AudioManager;

    invoke-virtual {p1}, Landroid/media/AudioManager;->isBluetoothScoAvailableOffCall()Z

    move-result p1

    if-nez p1, :cond_6

    const-string p1, "Bluetooth SCO audio is not available off call"

    .line 16
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 17
    :cond_6
    iget-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->h:Landroid/bluetooth/BluetoothAdapter;

    invoke-virtual {p0, p1}, Llive/hms/video/audio/HMSBluetoothManager;->s(Landroid/bluetooth/BluetoothAdapter;)V

    .line 18
    iget-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->a:Landroid/content/Context;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->g:Landroid/bluetooth/BluetoothProfile$ServiceListener;

    invoke-virtual {p0, p1, v1, v2}, Llive/hms/video/audio/HMSBluetoothManager;->m(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z

    move-result p1

    if-nez p1, :cond_7

    const-string p1, "BluetoothAdapter.getProfileProxy(HEADSET) failed"

    .line 19
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    .line 20
    :cond_7
    new-instance p1, Landroid/content/IntentFilter;

    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    const-string v1, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"

    .line 21
    invoke-virtual {p1, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v1, "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED"

    .line 22
    invoke-virtual {p1, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 23
    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->k:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v1, p1}, Llive/hms/video/audio/HMSBluetoothManager;->t(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 24
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HEADSET profile state: "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->h:Landroid/bluetooth/BluetoothAdapter;

    .line 25
    invoke-virtual {v1, v2}, Landroid/bluetooth/BluetoothAdapter;->getProfileConnectionState(I)I

    move-result v1

    invoke-direct {p0, v1}, Llive/hms/video/audio/HMSBluetoothManager;->x(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 26
    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "Bluetooth proxy for headset profile has started"

    .line 27
    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    sget-object p1, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_UNAVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object p1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    .line 29
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "start done: BT state="

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public v()Z
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "startSco: BT state="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", attempts: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", SCO is on: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->r()Z

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "HMSBluetoothManager"

    .line 3
    invoke-static {v2, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->e:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    if-lt v0, v4, :cond_0

    const-string v0, "BT SCO connection fails - no more attempts"

    .line 5
    invoke-static {v2, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    return v3

    .line 6
    :cond_0
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    sget-object v4, Llive/hms/video/audio/HMSBluetoothManager$State;->HEADSET_AVAILABLE:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v4, :cond_1

    const-string v0, "BT SCO connection fails - no headset available"

    .line 7
    invoke-static {v2, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    return v3

    :cond_1
    const-string v0, "Starting Bluetooth SCO and waits for ACTION_AUDIO_STATE_CHANGED..."

    .line 8
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 9
    sget-object v0, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    .line 10
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->startBluetoothSco()V

    .line 11
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->c:Landroid/media/AudioManager;

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, Landroid/media/AudioManager;->setBluetoothScoOn(Z)V

    .line 12
    iget v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->e:I

    add-int/2addr v0, v3

    iput v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->e:I

    .line 13
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->w()V

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "startScoAudio done: BT state="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->r()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 16
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return v3
.end method

.method public y()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "stop: BT state="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSBluetoothManager"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->h:Landroid/bluetooth/BluetoothAdapter;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {p0}, Llive/hms/video/audio/HMSBluetoothManager;->z()V

    .line 4
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    sget-object v2, Llive/hms/video/audio/HMSBluetoothManager$State;->UNINITIALIZED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-ne v0, v2, :cond_1

    return-void

    .line 5
    :cond_1
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->k:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v0}, Llive/hms/video/audio/HMSBluetoothManager;->A(Landroid/content/BroadcastReceiver;)V

    .line 6
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->j()V

    .line 7
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    .line 8
    iget-object v3, p0, Llive/hms/video/audio/HMSBluetoothManager;->h:Landroid/bluetooth/BluetoothAdapter;

    const/4 v4, 0x1

    invoke-virtual {v3, v4, v0}, Landroid/bluetooth/BluetoothAdapter;->closeProfileProxy(ILandroid/bluetooth/BluetoothProfile;)V

    .line 9
    iput-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->i:Landroid/bluetooth/BluetoothHeadset;

    .line 10
    :cond_2
    iput-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->h:Landroid/bluetooth/BluetoothAdapter;

    .line 11
    iput-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->j:Landroid/bluetooth/BluetoothDevice;

    .line 12
    sget-object v0, Llive/hms/video/audio/HMSBluetoothManager$State;->UNINITIALIZED:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "stop done: BT state="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public z()V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "stopScoAudio: BT state="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", SCO is on: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->r()Z

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "HMSBluetoothManager"

    .line 3
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    sget-object v3, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v3, :cond_0

    sget-object v3, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_CONNECTED:Llive/hms/video/audio/HMSBluetoothManager$State;

    if-eq v0, v3, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->j()V

    .line 6
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->c:Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->stopBluetoothSco()V

    .line 7
    iget-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->c:Landroid/media/AudioManager;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/media/AudioManager;->setBluetoothScoOn(Z)V

    .line 8
    sget-object v0, Llive/hms/video/audio/HMSBluetoothManager$State;->SCO_DISCONNECTING:Llive/hms/video/audio/HMSBluetoothManager$State;

    iput-object v0, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "stopScoAudio done: BT state="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Llive/hms/video/audio/HMSBluetoothManager;->f:Llive/hms/video/audio/HMSBluetoothManager$State;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    invoke-direct {p0}, Llive/hms/video/audio/HMSBluetoothManager;->r()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 11
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method
