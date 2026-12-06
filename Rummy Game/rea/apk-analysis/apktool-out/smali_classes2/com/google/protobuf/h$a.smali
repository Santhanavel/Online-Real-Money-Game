.class Lcom/google/protobuf/h$a;
.super Lcom/google/protobuf/h$b;
.source "ByteString.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/protobuf/h;->n()Lcom/google/protobuf/h$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private a:I

.field private final b:I

.field final synthetic c:Lcom/google/protobuf/h;


# direct methods
.method constructor <init>(Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/protobuf/h$a;->c:Lcom/google/protobuf/h;

    invoke-direct {p0}, Lcom/google/protobuf/h$b;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lcom/google/protobuf/h$a;->a:I

    .line 3
    iget-object p1, p0, Lcom/google/protobuf/h$a;->c:Lcom/google/protobuf/h;

    invoke-virtual {p1}, Lcom/google/protobuf/h;->size()I

    move-result p1

    iput p1, p0, Lcom/google/protobuf/h$a;->b:I

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/protobuf/h$a;->a:I

    iget v1, p0, Lcom/google/protobuf/h$a;->b:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public nextByte()B
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/protobuf/h$a;->a:I

    .line 2
    iget v1, p0, Lcom/google/protobuf/h$a;->b:I

    if-ge v0, v1, :cond_0

    add-int/lit8 v1, v0, 0x1

    .line 3
    iput v1, p0, Lcom/google/protobuf/h$a;->a:I

    .line 4
    iget-object v1, p0, Lcom/google/protobuf/h$a;->c:Lcom/google/protobuf/h;

    invoke-virtual {v1, v0}, Lcom/google/protobuf/h;->j(I)B

    move-result v0

    return v0

    .line 5
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method
