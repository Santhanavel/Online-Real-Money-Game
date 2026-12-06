.class Lcom/facebook/react/modules/network/NetworkingModule$a;
.super Ljava/lang/Object;
.source "NetworkingModule.java"

# interfaces
.implements Lokhttp3/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/modules/network/NetworkingModule;->sendRequestInternal(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

.field final synthetic c:I


# direct methods
.method constructor <init>(Lcom/facebook/react/modules/network/NetworkingModule;Ljava/lang/String;Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;I)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$a;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/facebook/react/modules/network/NetworkingModule$a;->b:Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    iput p4, p0, Lcom/facebook/react/modules/network/NetworkingModule$a;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lokhttp3/y$a;)Lokhttp3/f0;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object v0

    invoke-interface {p1, v0}, Lokhttp3/y$a;->a(Lokhttp3/d0;)Lokhttp3/f0;

    move-result-object p1

    .line 2
    new-instance v0, Lcom/facebook/react/modules/network/j;

    .line 3
    invoke-virtual {p1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v1

    new-instance v2, Lcom/facebook/react/modules/network/NetworkingModule$a$a;

    invoke-direct {v2, p0}, Lcom/facebook/react/modules/network/NetworkingModule$a$a;-><init>(Lcom/facebook/react/modules/network/NetworkingModule$a;)V

    invoke-direct {v0, v1, v2}, Lcom/facebook/react/modules/network/j;-><init>(Lokhttp3/g0;Lcom/facebook/react/modules/network/h;)V

    .line 4
    invoke-virtual {p1}, Lokhttp3/f0;->E()Lokhttp3/f0$a;

    move-result-object p1

    invoke-virtual {p1, v0}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    invoke-virtual {p1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1

    return-object p1
.end method
