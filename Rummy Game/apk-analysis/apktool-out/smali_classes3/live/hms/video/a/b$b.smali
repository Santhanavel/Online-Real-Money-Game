.class public final Llive/hms/video/a/b$b;
.super Llive/hms/video/a/e/b;
.source "HMSConnection.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/b;->e(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# direct methods
.method constructor <init>(Lkotlinx/coroutines/w;Llive/hms/video/a/b;Llive/hms/video/connection/models/HMSConnectionRole;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/w<",
            "Lorg/webrtc/SessionDescription;",
            ">;",
            "Llive/hms/video/a/b;",
            "Llive/hms/video/connection/models/HMSConnectionRole;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3}, Llive/hms/video/a/e/b;-><init>(Llive/hms/video/connection/models/HMSConnectionRole;)V

    return-void
.end method
