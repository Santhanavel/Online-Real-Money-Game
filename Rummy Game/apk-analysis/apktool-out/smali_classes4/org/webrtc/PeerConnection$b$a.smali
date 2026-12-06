.class public Lorg/webrtc/PeerConnection$b$a;
.super Ljava/lang/Object;
.source "PeerConnection.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/PeerConnection$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Lorg/webrtc/PeerConnection$TlsCertPolicy;

.field private e:Ljava/lang/String;

.field private f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, ""

    .line 3
    iput-object v0, p0, Lorg/webrtc/PeerConnection$b$a;->b:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lorg/webrtc/PeerConnection$b$a;->c:Ljava/lang/String;

    .line 5
    sget-object v1, Lorg/webrtc/PeerConnection$TlsCertPolicy;->TLS_CERT_POLICY_SECURE:Lorg/webrtc/PeerConnection$TlsCertPolicy;

    iput-object v1, p0, Lorg/webrtc/PeerConnection$b$a;->d:Lorg/webrtc/PeerConnection$TlsCertPolicy;

    .line 6
    iput-object v0, p0, Lorg/webrtc/PeerConnection$b$a;->e:Ljava/lang/String;

    if-eqz p1, :cond_0

    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 8
    iput-object p1, p0, Lorg/webrtc/PeerConnection$b$a;->a:Ljava/util/List;

    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "urls == null || urls.isEmpty(): "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method synthetic constructor <init>(Ljava/util/List;Lorg/webrtc/PeerConnection$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/PeerConnection$b$a;-><init>(Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public a()Lorg/webrtc/PeerConnection$b;
    .locals 11

    .line 1
    new-instance v10, Lorg/webrtc/PeerConnection$b;

    iget-object v0, p0, Lorg/webrtc/PeerConnection$b$a;->a:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lorg/webrtc/PeerConnection$b$a;->a:Ljava/util/List;

    iget-object v3, p0, Lorg/webrtc/PeerConnection$b$a;->b:Ljava/lang/String;

    iget-object v4, p0, Lorg/webrtc/PeerConnection$b$a;->c:Ljava/lang/String;

    iget-object v5, p0, Lorg/webrtc/PeerConnection$b$a;->d:Lorg/webrtc/PeerConnection$TlsCertPolicy;

    iget-object v6, p0, Lorg/webrtc/PeerConnection$b$a;->e:Ljava/lang/String;

    iget-object v7, p0, Lorg/webrtc/PeerConnection$b$a;->f:Ljava/util/List;

    iget-object v8, p0, Lorg/webrtc/PeerConnection$b$a;->g:Ljava/util/List;

    const/4 v9, 0x0

    move-object v0, v10

    invoke-direct/range {v0 .. v9}, Lorg/webrtc/PeerConnection$b;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lorg/webrtc/PeerConnection$TlsCertPolicy;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lorg/webrtc/PeerConnection$a;)V

    return-object v10
.end method

.method public b(Ljava/lang/String;)Lorg/webrtc/PeerConnection$b$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnection$b$a;->c:Ljava/lang/String;

    return-object p0
.end method

.method public c(Ljava/lang/String;)Lorg/webrtc/PeerConnection$b$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnection$b$a;->b:Ljava/lang/String;

    return-object p0
.end method
