.class Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;
.super Ljava/lang/Object;
.source "ReadableMapBuffer.java"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$b;",
        ">;"
    }
.end annotation


# instance fields
.field a:S

.field b:S

.field final synthetic c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;


# direct methods
.method constructor <init>(Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-short p1, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->a:S

    .line 3
    iget-object p1, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    invoke-virtual {p1}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->q()S

    move-result p1

    add-int/lit8 p1, p1, -0x1

    int-to-short p1, p1

    iput-short p1, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->b:S

    return-void
.end method


# virtual methods
.method public a()Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$b;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$b;

    iget-object v1, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->c:Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    iget-short v2, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->a:S

    add-int/lit8 v3, v2, 0x1

    int-to-short v3, v3

    iput-short v3, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->a:S

    invoke-static {v1, v2}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->a(Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;I)I

    move-result v2

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$b;-><init>(Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;ILcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;)V

    return-object v0
.end method

.method public hasNext()Z
    .locals 2

    .line 1
    iget-short v0, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->a:S

    iget-short v1, p0, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->b:S

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$a;->a()Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer$b;

    move-result-object v0

    return-object v0
.end method
