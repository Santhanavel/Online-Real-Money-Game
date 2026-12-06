.class public final synthetic Lio/invertase/firebase/common/c;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/invertase/firebase/common/ReactNativeFirebaseEventEmitter;


# direct methods
.method public synthetic constructor <init>(Lio/invertase/firebase/common/ReactNativeFirebaseEventEmitter;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/invertase/firebase/common/c;->a:Lio/invertase/firebase/common/ReactNativeFirebaseEventEmitter;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lio/invertase/firebase/common/c;->a:Lio/invertase/firebase/common/ReactNativeFirebaseEventEmitter;

    invoke-static {v0}, Lio/invertase/firebase/common/ReactNativeFirebaseEventEmitter;->b(Lio/invertase/firebase/common/ReactNativeFirebaseEventEmitter;)V

    return-void
.end method
