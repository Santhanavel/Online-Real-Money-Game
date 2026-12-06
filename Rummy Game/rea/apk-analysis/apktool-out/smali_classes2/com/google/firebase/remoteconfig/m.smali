.class public final synthetic Lcom/google/firebase/remoteconfig/m;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/common/util/d;


# instance fields
.field public final synthetic a:Lcom/google/firebase/remoteconfig/internal/s;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/remoteconfig/internal/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/remoteconfig/m;->a:Lcom/google/firebase/remoteconfig/internal/s;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/google/firebase/remoteconfig/m;->a:Lcom/google/firebase/remoteconfig/internal/s;

    check-cast p1, Ljava/lang/String;

    check-cast p2, Lcom/google/firebase/remoteconfig/internal/k;

    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/remoteconfig/internal/s;->a(Ljava/lang/String;Lcom/google/firebase/remoteconfig/internal/k;)V

    return-void
.end method
