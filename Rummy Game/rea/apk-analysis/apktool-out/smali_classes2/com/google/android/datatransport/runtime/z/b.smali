.class public final synthetic Lcom/google/android/datatransport/runtime/z/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/datatransport/runtime/synchronization/a$a;


# instance fields
.field public final synthetic a:Lcom/google/android/datatransport/runtime/z/c;

.field public final synthetic b:Lcom/google/android/datatransport/runtime/p;

.field public final synthetic c:Lcom/google/android/datatransport/runtime/j;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/datatransport/runtime/z/c;Lcom/google/android/datatransport/runtime/p;Lcom/google/android/datatransport/runtime/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/z/b;->a:Lcom/google/android/datatransport/runtime/z/c;

    iput-object p2, p0, Lcom/google/android/datatransport/runtime/z/b;->b:Lcom/google/android/datatransport/runtime/p;

    iput-object p3, p0, Lcom/google/android/datatransport/runtime/z/b;->c:Lcom/google/android/datatransport/runtime/j;

    return-void
.end method


# virtual methods
.method public final G()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/google/android/datatransport/runtime/z/b;->a:Lcom/google/android/datatransport/runtime/z/c;

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/z/b;->b:Lcom/google/android/datatransport/runtime/p;

    iget-object v2, p0, Lcom/google/android/datatransport/runtime/z/b;->c:Lcom/google/android/datatransport/runtime/j;

    invoke-virtual {v0, v1, v2}, Lcom/google/android/datatransport/runtime/z/c;->b(Lcom/google/android/datatransport/runtime/p;Lcom/google/android/datatransport/runtime/j;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
