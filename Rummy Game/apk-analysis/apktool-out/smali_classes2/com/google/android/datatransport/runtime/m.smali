.class public abstract Lcom/google/android/datatransport/runtime/m;
.super Ljava/lang/Object;
.source "ProtoEncoderDoNotUse.java"


# static fields
.field private static final a:Lcom/google/firebase/encoders/proto/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/google/firebase/encoders/proto/g;->a()Lcom/google/firebase/encoders/proto/g$a;

    move-result-object v0

    sget-object v1, Lcom/google/android/datatransport/runtime/b;->a:Lcom/google/firebase/encoders/g/a;

    invoke-virtual {v0, v1}, Lcom/google/firebase/encoders/proto/g$a;->c(Lcom/google/firebase/encoders/g/a;)Lcom/google/firebase/encoders/proto/g$a;

    invoke-virtual {v0}, Lcom/google/firebase/encoders/proto/g$a;->b()Lcom/google/firebase/encoders/proto/g;

    move-result-object v0

    sput-object v0, Lcom/google/android/datatransport/runtime/m;->a:Lcom/google/firebase/encoders/proto/g;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/lang/Object;)[B
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/datatransport/runtime/m;->a:Lcom/google/firebase/encoders/proto/g;

    invoke-virtual {v0, p0}, Lcom/google/firebase/encoders/proto/g;->c(Ljava/lang/Object;)[B

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract b()Lcom/google/android/datatransport/runtime/firebase/transport/a;
.end method
