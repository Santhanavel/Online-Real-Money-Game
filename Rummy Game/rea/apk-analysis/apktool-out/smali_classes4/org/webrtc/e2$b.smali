.class Lorg/webrtc/e2$b;
.super Ljava/lang/Object;
.source "YuvConverter.java"

# interfaces
.implements Lorg/webrtc/GlGenericDrawer$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/e2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# static fields
.field private static final e:[F

.field private static final f:[F

.field private static final g:[F


# instance fields
.field private a:I

.field private b:I

.field private c:[F

.field private d:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x4

    new-array v1, v0, [F

    .line 1
    fill-array-data v1, :array_0

    sput-object v1, Lorg/webrtc/e2$b;->e:[F

    new-array v1, v0, [F

    .line 2
    fill-array-data v1, :array_1

    sput-object v1, Lorg/webrtc/e2$b;->f:[F

    new-array v0, v0, [F

    .line 3
    fill-array-data v0, :array_2

    sput-object v0, Lorg/webrtc/e2$b;->g:[F

    return-void

    nop

    :array_0
    .array-data 4
        0x3e8379b7
        0x3f010e99
        0x3dc882e3
        0x3d808081
    .end array-data

    :array_1
    .array-data 4
        -0x41e8383b
        -0x416b02f7
        0x3ee0e0eb
        0x3f008084
    .end array-data

    :array_2
    .array-data 4
        0x3ee0e0eb
        -0x4143b14b
        -0x426db779
        0x3f008084
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lorg/webrtc/e2$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/webrtc/e2$b;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/t0;[FIIII)V
    .locals 0

    .line 1
    iget p1, p0, Lorg/webrtc/e2$b;->b:I

    iget-object p4, p0, Lorg/webrtc/e2$b;->c:[F

    const/4 p5, 0x1

    const/4 p6, 0x0

    invoke-static {p1, p5, p4, p6}, Landroid/opengl/GLES20;->glUniform4fv(II[FI)V

    .line 2
    iget p1, p0, Lorg/webrtc/e2$b;->a:I

    iget p4, p0, Lorg/webrtc/e2$b;->d:F

    aget p6, p2, p6

    mul-float p6, p6, p4

    int-to-float p3, p3

    div-float/2addr p6, p3

    aget p2, p2, p5

    mul-float p4, p4, p2

    div-float/2addr p4, p3

    invoke-static {p1, p6, p4}, Landroid/opengl/GLES20;->glUniform2f(IFF)V

    return-void
.end method

.method public b(Lorg/webrtc/t0;)V
    .locals 1

    const-string v0, "xUnit"

    .line 1
    invoke-virtual {p1, v0}, Lorg/webrtc/t0;->c(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lorg/webrtc/e2$b;->a:I

    const-string v0, "coeffs"

    .line 2
    invoke-virtual {p1, v0}, Lorg/webrtc/t0;->c(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lorg/webrtc/e2$b;->b:I

    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    sget-object v0, Lorg/webrtc/e2$b;->f:[F

    iput-object v0, p0, Lorg/webrtc/e2$b;->c:[F

    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    iput v0, p0, Lorg/webrtc/e2$b;->d:F

    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    sget-object v0, Lorg/webrtc/e2$b;->g:[F

    iput-object v0, p0, Lorg/webrtc/e2$b;->c:[F

    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    iput v0, p0, Lorg/webrtc/e2$b;->d:F

    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    sget-object v0, Lorg/webrtc/e2$b;->e:[F

    iput-object v0, p0, Lorg/webrtc/e2$b;->c:[F

    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    iput v0, p0, Lorg/webrtc/e2$b;->d:F

    return-void
.end method
