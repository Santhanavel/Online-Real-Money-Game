.class public final synthetic Lio/invertase/firebase/config/j;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lio/invertase/firebase/config/UniversalFirebaseConfigModule;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/google/firebase/h;


# direct methods
.method public synthetic constructor <init>(Lio/invertase/firebase/config/UniversalFirebaseConfigModule;Ljava/lang/String;Lcom/google/firebase/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/invertase/firebase/config/j;->a:Lio/invertase/firebase/config/UniversalFirebaseConfigModule;

    iput-object p2, p0, Lio/invertase/firebase/config/j;->b:Ljava/lang/String;

    iput-object p3, p0, Lio/invertase/firebase/config/j;->c:Lcom/google/firebase/h;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lio/invertase/firebase/config/j;->a:Lio/invertase/firebase/config/UniversalFirebaseConfigModule;

    iget-object v1, p0, Lio/invertase/firebase/config/j;->b:Ljava/lang/String;

    iget-object v2, p0, Lio/invertase/firebase/config/j;->c:Lcom/google/firebase/h;

    invoke-virtual {v0, v1, v2}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->c(Ljava/lang/String;Lcom/google/firebase/h;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
