.class public final Lcom/google/firebase/encoders/proto/c;
.super Ljava/lang/Object;
.source "AtProtobuf.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/encoders/proto/c$a;
    }
.end annotation


# instance fields
.field private a:I

.field private b:Lcom/google/firebase/encoders/proto/Protobuf$IntEncoding;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/google/firebase/encoders/proto/Protobuf$IntEncoding;->DEFAULT:Lcom/google/firebase/encoders/proto/Protobuf$IntEncoding;

    iput-object v0, p0, Lcom/google/firebase/encoders/proto/c;->b:Lcom/google/firebase/encoders/proto/Protobuf$IntEncoding;

    return-void
.end method

.method public static b()Lcom/google/firebase/encoders/proto/c;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/encoders/proto/c;

    invoke-direct {v0}, Lcom/google/firebase/encoders/proto/c;-><init>()V

    return-object v0
.end method


# virtual methods
.method public a()Lcom/google/firebase/encoders/proto/Protobuf;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/firebase/encoders/proto/c$a;

    iget v1, p0, Lcom/google/firebase/encoders/proto/c;->a:I

    iget-object v2, p0, Lcom/google/firebase/encoders/proto/c;->b:Lcom/google/firebase/encoders/proto/Protobuf$IntEncoding;

    invoke-direct {v0, v1, v2}, Lcom/google/firebase/encoders/proto/c$a;-><init>(ILcom/google/firebase/encoders/proto/Protobuf$IntEncoding;)V

    return-object v0
.end method

.method public c(I)Lcom/google/firebase/encoders/proto/c;
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/firebase/encoders/proto/c;->a:I

    return-object p0
.end method
