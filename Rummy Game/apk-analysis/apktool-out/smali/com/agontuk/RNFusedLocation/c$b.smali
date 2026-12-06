.class Lcom/agontuk/RNFusedLocation/c$b;
.super Ljava/lang/Object;
.source "LocationManagerProvider.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/agontuk/RNFusedLocation/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/agontuk/RNFusedLocation/c;


# direct methods
.method constructor <init>(Lcom/agontuk/RNFusedLocation/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/agontuk/RNFusedLocation/c$b;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c$b;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-static {v0}, Lcom/agontuk/RNFusedLocation/c;->e(Lcom/agontuk/RNFusedLocation/c;)Lcom/agontuk/RNFusedLocation/b;

    move-result-object v0

    sget-object v1, Lcom/agontuk/RNFusedLocation/LocationError;->TIMEOUT:Lcom/agontuk/RNFusedLocation/LocationError;

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Lcom/agontuk/RNFusedLocation/b;->a(Lcom/agontuk/RNFusedLocation/LocationError;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/agontuk/RNFusedLocation/c$b;->a:Lcom/agontuk/RNFusedLocation/c;

    invoke-virtual {v0}, Lcom/agontuk/RNFusedLocation/c;->a()V

    return-void
.end method
