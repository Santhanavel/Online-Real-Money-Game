.class public Lorg/webrtc/PeerConnectionFactory$c$a;
.super Ljava/lang/Object;
.source "PeerConnectionFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/PeerConnectionFactory$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Ljava/lang/String;

.field private c:Z

.field private d:Lorg/webrtc/c1;

.field private e:Ljava/lang/String;

.field private f:Lorg/webrtc/y0;

.field private g:Lorg/webrtc/Logging$Severity;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, ""

    .line 2
    iput-object v0, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->b:Ljava/lang/String;

    .line 3
    new-instance v0, Lorg/webrtc/b1$a;

    invoke-direct {v0}, Lorg/webrtc/b1$a;-><init>()V

    iput-object v0, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->d:Lorg/webrtc/c1;

    const-string v0, "jingle_peerconnection_so"

    .line 4
    iput-object v0, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->e:Ljava/lang/String;

    .line 5
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public a()Lorg/webrtc/PeerConnectionFactory$c;
    .locals 10

    .line 1
    new-instance v9, Lorg/webrtc/PeerConnectionFactory$c;

    iget-object v1, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->a:Landroid/content/Context;

    iget-object v2, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->b:Ljava/lang/String;

    iget-boolean v3, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->c:Z

    iget-object v4, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->d:Lorg/webrtc/c1;

    iget-object v5, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->e:Ljava/lang/String;

    iget-object v6, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->f:Lorg/webrtc/y0;

    iget-object v7, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->g:Lorg/webrtc/Logging$Severity;

    const/4 v8, 0x0

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lorg/webrtc/PeerConnectionFactory$c;-><init>(Landroid/content/Context;Ljava/lang/String;ZLorg/webrtc/c1;Ljava/lang/String;Lorg/webrtc/y0;Lorg/webrtc/Logging$Severity;Lorg/webrtc/PeerConnectionFactory$a;)V

    return-object v9
.end method

.method public b(Ljava/lang/String;)Lorg/webrtc/PeerConnectionFactory$c$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->b:Ljava/lang/String;

    return-object p0
.end method

.method public c(Lorg/webrtc/y0;Lorg/webrtc/Logging$Severity;)Lorg/webrtc/PeerConnectionFactory$c$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->f:Lorg/webrtc/y0;

    .line 2
    iput-object p2, p0, Lorg/webrtc/PeerConnectionFactory$c$a;->g:Lorg/webrtc/Logging$Severity;

    return-object p0
.end method
