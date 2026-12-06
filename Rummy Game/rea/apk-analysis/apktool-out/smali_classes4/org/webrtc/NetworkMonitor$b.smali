.class Lorg/webrtc/NetworkMonitor$b;
.super Ljava/lang/Object;
.source "NetworkMonitor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/NetworkMonitor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# static fields
.field static final a:Lorg/webrtc/NetworkMonitor;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lorg/webrtc/NetworkMonitor;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lorg/webrtc/NetworkMonitor;-><init>(Lorg/webrtc/NetworkMonitor$a;)V

    sput-object v0, Lorg/webrtc/NetworkMonitor$b;->a:Lorg/webrtc/NetworkMonitor;

    return-void
.end method
