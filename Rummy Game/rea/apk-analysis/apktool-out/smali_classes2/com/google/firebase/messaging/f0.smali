.class public final Lcom/google/firebase/messaging/f0;
.super Ljava/lang/Object;
.source "AutoProtoEncoderDoNotUseEncoder.java"

# interfaces
.implements Lcom/google/firebase/encoders/g/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/messaging/f0$a;,
        Lcom/google/firebase/messaging/f0$b;,
        Lcom/google/firebase/messaging/f0$c;
    }
.end annotation


# static fields
.field public static final a:Lcom/google/firebase/encoders/g/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/messaging/f0;

    invoke-direct {v0}, Lcom/google/firebase/messaging/f0;-><init>()V

    sput-object v0, Lcom/google/firebase/messaging/f0;->a:Lcom/google/firebase/encoders/g/a;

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
    const-class v0, Lcom/google/firebase/messaging/s0;

    sget-object v1, Lcom/google/firebase/messaging/f0$c;->a:Lcom/google/firebase/messaging/f0$c;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 2
    const-class v0, Lcom/google/firebase/messaging/reporting/a;

    sget-object v1, Lcom/google/firebase/messaging/f0$b;->a:Lcom/google/firebase/messaging/f0$b;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    .line 3
    const-class v0, Lcom/google/firebase/messaging/reporting/MessagingClientEvent;

    sget-object v1, Lcom/google/firebase/messaging/f0$a;->a:Lcom/google/firebase/messaging/f0$a;

    invoke-interface {p1, v0, v1}, Lcom/google/firebase/encoders/g/b;->a(Ljava/lang/Class;Lcom/google/firebase/encoders/c;)Lcom/google/firebase/encoders/g/b;

    return-void
.end method
