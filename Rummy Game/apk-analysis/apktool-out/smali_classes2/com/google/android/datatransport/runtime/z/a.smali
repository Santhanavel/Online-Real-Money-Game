.class public final synthetic Lcom/google/android/datatransport/runtime/z/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/datatransport/runtime/z/c;

.field public final synthetic b:Lcom/google/android/datatransport/runtime/p;

.field public final synthetic c:Lcom/google/android/datatransport/g;

.field public final synthetic d:Lcom/google/android/datatransport/runtime/j;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/datatransport/runtime/z/c;Lcom/google/android/datatransport/runtime/p;Lcom/google/android/datatransport/g;Lcom/google/android/datatransport/runtime/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/z/a;->a:Lcom/google/android/datatransport/runtime/z/c;

    iput-object p2, p0, Lcom/google/android/datatransport/runtime/z/a;->b:Lcom/google/android/datatransport/runtime/p;

    iput-object p3, p0, Lcom/google/android/datatransport/runtime/z/a;->c:Lcom/google/android/datatransport/g;

    iput-object p4, p0, Lcom/google/android/datatransport/runtime/z/a;->d:Lcom/google/android/datatransport/runtime/j;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lcom/google/android/datatransport/runtime/z/a;->a:Lcom/google/android/datatransport/runtime/z/c;

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/z/a;->b:Lcom/google/android/datatransport/runtime/p;

    iget-object v2, p0, Lcom/google/android/datatransport/runtime/z/a;->c:Lcom/google/android/datatransport/g;

    iget-object v3, p0, Lcom/google/android/datatransport/runtime/z/a;->d:Lcom/google/android/datatransport/runtime/j;

    invoke-virtual {v0, v1, v2, v3}, Lcom/google/android/datatransport/runtime/z/c;->c(Lcom/google/android/datatransport/runtime/p;Lcom/google/android/datatransport/g;Lcom/google/android/datatransport/runtime/j;)V

    return-void
.end method
