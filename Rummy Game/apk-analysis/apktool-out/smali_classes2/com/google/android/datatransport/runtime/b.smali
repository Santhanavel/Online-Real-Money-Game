.class public final Lcom/google/android/datatransport/runtime/b;
.super Ljava/lang/Object;
.source "AutoProtoEncoderDoNotUseEncoder.java"

# interfaces
.implements Lcom/google/firebase/encoders/g/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/datatransport/runtime/b$f;,
        Lcom/google/android/datatransport/runtime/b$b;,
        Lcom/google/android/datatransport/runtime/b$c;,
        Lcom/google/android/datatransport/runtime/b$d;,
        Lcom/google/android/datatransport/runtime/b$g;,
        Lcom/google/android/datatransport/runtime/b$a;,
        Lcom/google/android/datatransport/runtime/b$e;
    }
.end annotation


# static fields
.field public static final a:Lcom/google/firebase/encoders/g/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/b;

    invoke-direct {v0}, Lcom/google/android/datatransport/runtime/b;-><init>()V

    sput-object v0, Lcom/google/android/datatransport/runtime/b;->a:Lcom/google/firebase/encoders/g/a;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/firebase/encoders/g/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/encoders/g/b<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/google/android/datatransport/runtime/m;

    sget-object v1, Lcom/google/android/datatransport/runtime/b$e;->a:Lcom/google/android/datatransport/runtime/b$e;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 2
    const-class v0, Lcom/google/android/datatransport/runtime/firebase/transport/a;

    sget-object v1, Lcom/google/android/datatransport/runtime/b$a;->a:Lcom/google/android/datatransport/runtime/b$a;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 3
    const-class v0, Lcom/google/android/datatransport/runtime/firebase/transport/e;

    sget-object v1, Lcom/google/android/datatransport/runtime/b$g;->a:Lcom/google/android/datatransport/runtime/b$g;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 4
    const-class v0, Lcom/google/android/datatransport/runtime/firebase/transport/c;

    sget-object v1, Lcom/google/android/datatransport/runtime/b$d;->a:Lcom/google/android/datatransport/runtime/b$d;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 5
    const-class v0, Lcom/google/android/datatransport/runtime/firebase/transport/LogEventDropped;

    sget-object v1, Lcom/google/android/datatransport/runtime/b$c;->a:Lcom/google/android/datatransport/runtime/b$c;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 6
    const-class v0, Lcom/google/android/datatransport/runtime/firebase/transport/b;

    sget-object v1, Lcom/google/android/datatransport/runtime/b$b;->a:Lcom/google/android/datatransport/runtime/b$b;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 7
    const-class v0, Lcom/google/android/datatransport/runtime/firebase/transport/d;

    sget-object v1, Lcom/google/android/datatransport/runtime/b$f;->a:Lcom/google/android/datatransport/runtime/b$f;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    return-void
.end method
