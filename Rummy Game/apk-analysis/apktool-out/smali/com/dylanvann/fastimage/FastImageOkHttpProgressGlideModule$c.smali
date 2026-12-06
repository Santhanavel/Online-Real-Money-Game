.class Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;
.super Lokhttp3/g0;
.source "FastImageOkHttpProgressGlideModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# instance fields
.field private final b:Ljava/lang/String;

.field private final c:Lokhttp3/g0;

.field private final d:Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;

.field private e:Lf2/h;


# direct methods
.method constructor <init>(Ljava/lang/String;Lokhttp3/g0;Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->b:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->c:Lokhttp3/g0;

    .line 4
    iput-object p3, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->d:Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;

    return-void
.end method

.method static synthetic s(Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;)Lokhttp3/g0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->c:Lokhttp3/g0;

    return-object p0
.end method

.method static synthetic w(Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->b:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic x(Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;)Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->d:Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;

    return-object p0
.end method

.method private y(Lf2/c0;)Lf2/c0;
    .locals 1

    .line 1
    new-instance v0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c$a;

    invoke-direct {v0, p0, p1}, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c$a;-><init>(Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;Lf2/c0;)V

    return-object v0
.end method


# virtual methods
.method public f()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->c:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->f()J

    move-result-wide v0

    return-wide v0
.end method

.method public g()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->c:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->g()Lokhttp3/a0;

    move-result-object v0

    return-object v0
.end method

.method public m()Lf2/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->e:Lf2/h;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->c:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->m()Lf2/h;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->y(Lf2/c0;)Lf2/c0;

    move-result-object v0

    invoke-static {v0}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object v0

    iput-object v0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->e:Lf2/h;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;->e:Lf2/h;

    return-object v0
.end method
