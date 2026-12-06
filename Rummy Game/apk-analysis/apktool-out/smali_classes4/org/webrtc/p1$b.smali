.class Lorg/webrtc/p1$b;
.super Ljava/lang/Object;
.source "ScreenCapturerAndroid.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/p1;->c(III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/p1;


# direct methods
.method constructor <init>(Lorg/webrtc/p1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/p1$b;->a:Lorg/webrtc/p1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/p1$b;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->i(Lorg/webrtc/p1;)Landroid/hardware/display/VirtualDisplay;

    move-result-object v0

    invoke-virtual {v0}, Landroid/hardware/display/VirtualDisplay;->release()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/p1$b;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->n(Lorg/webrtc/p1;)V

    return-void
.end method
