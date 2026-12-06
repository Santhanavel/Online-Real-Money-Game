.class public final synthetic Lcom/google/firebase/remoteconfig/f;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/google/firebase/remoteconfig/o;

.field public final synthetic b:Lcom/google/firebase/remoteconfig/q;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/remoteconfig/o;Lcom/google/firebase/remoteconfig/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/remoteconfig/f;->a:Lcom/google/firebase/remoteconfig/o;

    iput-object p2, p0, Lcom/google/firebase/remoteconfig/f;->b:Lcom/google/firebase/remoteconfig/q;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/google/firebase/remoteconfig/f;->a:Lcom/google/firebase/remoteconfig/o;

    iget-object v1, p0, Lcom/google/firebase/remoteconfig/f;->b:Lcom/google/firebase/remoteconfig/q;

    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/o;->q(Lcom/google/firebase/remoteconfig/q;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
