.class public final synthetic Lcom/google/android/datatransport/runtime/z/j/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/datatransport/runtime/z/j/r0$b;


# instance fields
.field public final synthetic a:Lcom/google/android/datatransport/runtime/z/j/r0;

.field public final synthetic b:Ljava/util/Map;

.field public final synthetic c:Lcom/google/android/datatransport/runtime/firebase/transport/a$a;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/datatransport/runtime/z/j/r0;Ljava/util/Map;Lcom/google/android/datatransport/runtime/firebase/transport/a$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/z/j/b;->a:Lcom/google/android/datatransport/runtime/z/j/r0;

    iput-object p2, p0, Lcom/google/android/datatransport/runtime/z/j/b;->b:Ljava/util/Map;

    iput-object p3, p0, Lcom/google/android/datatransport/runtime/z/j/b;->c:Lcom/google/android/datatransport/runtime/firebase/transport/a$a;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/google/android/datatransport/runtime/z/j/b;->a:Lcom/google/android/datatransport/runtime/z/j/r0;

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/z/j/b;->b:Ljava/util/Map;

    iget-object v2, p0, Lcom/google/android/datatransport/runtime/z/j/b;->c:Lcom/google/android/datatransport/runtime/firebase/transport/a$a;

    check-cast p1, Landroid/database/Cursor;

    invoke-virtual {v0, v1, v2, p1}, Lcom/google/android/datatransport/runtime/z/j/r0;->y0(Ljava/util/Map;Lcom/google/android/datatransport/runtime/firebase/transport/a$a;Landroid/database/Cursor;)Lcom/google/android/datatransport/runtime/firebase/transport/a;

    move-result-object p1

    return-object p1
.end method
