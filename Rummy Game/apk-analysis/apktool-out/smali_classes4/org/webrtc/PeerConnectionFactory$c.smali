.class public Lorg/webrtc/PeerConnectionFactory$c;
.super Ljava/lang/Object;
.source "PeerConnectionFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/PeerConnectionFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/PeerConnectionFactory$c$a;
    }
.end annotation


# instance fields
.field final a:Landroid/content/Context;

.field final b:Ljava/lang/String;

.field final c:Z

.field final d:Lorg/webrtc/c1;

.field final e:Ljava/lang/String;

.field f:Lorg/webrtc/y0;

.field g:Lorg/webrtc/Logging$Severity;


# direct methods
.method private constructor <init>(Landroid/content/Context;Ljava/lang/String;ZLorg/webrtc/c1;Ljava/lang/String;Lorg/webrtc/y0;Lorg/webrtc/Logging$Severity;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$c;->a:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lorg/webrtc/PeerConnectionFactory$c;->b:Ljava/lang/String;

    .line 5
    iput-boolean p3, p0, Lorg/webrtc/PeerConnectionFactory$c;->c:Z

    .line 6
    iput-object p4, p0, Lorg/webrtc/PeerConnectionFactory$c;->d:Lorg/webrtc/c1;

    .line 7
    iput-object p5, p0, Lorg/webrtc/PeerConnectionFactory$c;->e:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lorg/webrtc/PeerConnectionFactory$c;->f:Lorg/webrtc/y0;

    .line 9
    iput-object p7, p0, Lorg/webrtc/PeerConnectionFactory$c;->g:Lorg/webrtc/Logging$Severity;

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;ZLorg/webrtc/c1;Ljava/lang/String;Lorg/webrtc/y0;Lorg/webrtc/Logging$Severity;Lorg/webrtc/PeerConnectionFactory$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lorg/webrtc/PeerConnectionFactory$c;-><init>(Landroid/content/Context;Ljava/lang/String;ZLorg/webrtc/c1;Ljava/lang/String;Lorg/webrtc/y0;Lorg/webrtc/Logging$Severity;)V

    return-void
.end method

.method public static a(Landroid/content/Context;)Lorg/webrtc/PeerConnectionFactory$c$a;
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/PeerConnectionFactory$c$a;

    invoke-direct {v0, p0}, Lorg/webrtc/PeerConnectionFactory$c$a;-><init>(Landroid/content/Context;)V

    return-object v0
.end method
