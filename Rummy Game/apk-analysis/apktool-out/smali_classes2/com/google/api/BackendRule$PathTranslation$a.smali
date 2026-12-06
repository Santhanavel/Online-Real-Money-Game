.class Lcom/google/api/BackendRule$PathTranslation$a;
.super Ljava/lang/Object;
.source "BackendRule.java"

# interfaces
.implements Lcom/google/protobuf/x$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/api/BackendRule$PathTranslation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/protobuf/x$d<",
        "Lcom/google/api/BackendRule$PathTranslation;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(I)Lcom/google/protobuf/x$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/api/BackendRule$PathTranslation$a;->b(I)Lcom/google/api/BackendRule$PathTranslation;

    move-result-object p1

    return-object p1
.end method

.method public b(I)Lcom/google/api/BackendRule$PathTranslation;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/api/BackendRule$PathTranslation;->forNumber(I)Lcom/google/api/BackendRule$PathTranslation;

    move-result-object p1

    return-object p1
.end method
