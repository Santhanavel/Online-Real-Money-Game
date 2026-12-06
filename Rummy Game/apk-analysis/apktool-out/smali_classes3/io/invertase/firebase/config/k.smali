.class public final synthetic Lio/invertase/firebase/config/k;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/google/firebase/h;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/h;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/invertase/firebase/config/k;->a:Lcom/google/firebase/h;

    iput-wide p2, p0, Lio/invertase/firebase/config/k;->b:J

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lio/invertase/firebase/config/k;->a:Lcom/google/firebase/h;

    iget-wide v1, p0, Lio/invertase/firebase/config/k;->b:J

    invoke-static {v0, v1, v2}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->a(Lcom/google/firebase/h;J)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
