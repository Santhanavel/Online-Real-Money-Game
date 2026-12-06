.class public final synthetic Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/datatransport/runtime/synchronization/a$a;


# instance fields
.field public final synthetic a:Lcom/google/android/datatransport/runtime/z/j/i0;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/datatransport/runtime/z/j/i0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/a;->a:Lcom/google/android/datatransport/runtime/z/j/i0;

    return-void
.end method


# virtual methods
.method public final G()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/a;->a:Lcom/google/android/datatransport/runtime/z/j/i0;

    invoke-interface {v0}, Lcom/google/android/datatransport/runtime/z/j/i0;->c()Lcom/google/android/datatransport/runtime/firebase/transport/a;

    move-result-object v0

    return-object v0
.end method
