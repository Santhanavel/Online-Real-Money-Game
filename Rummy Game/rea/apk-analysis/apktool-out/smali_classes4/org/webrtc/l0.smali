.class public final synthetic Lorg/webrtc/l0;
.super Ljava/lang/Object;
.source "EglBase.java"


# direct methods
.method public static a()Lorg/webrtc/m0$a;
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/m0$a;

    invoke-direct {v0}, Lorg/webrtc/m0$a;-><init>()V

    return-object v0
.end method

.method public static b()Lorg/webrtc/m0;
    .locals 2

    .line 1
    sget-object v0, Lorg/webrtc/m0;->b:[I

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lorg/webrtc/l0;->c(Lorg/webrtc/m0$b;[I)Lorg/webrtc/m0;

    move-result-object v0

    return-object v0
.end method

.method public static c(Lorg/webrtc/m0$b;[I)Lorg/webrtc/m0;
    .locals 1

    if-nez p0, :cond_1

    .line 1
    invoke-static {}, Lorg/webrtc/p0;->t()Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-static {p1}, Lorg/webrtc/l0;->g([I)Lorg/webrtc/o0;

    move-result-object p0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {p1}, Lorg/webrtc/l0;->e([I)Lorg/webrtc/n0;

    move-result-object p0

    :goto_0
    return-object p0

    .line 3
    :cond_1
    instance-of v0, p0, Lorg/webrtc/o0$a;

    if-eqz v0, :cond_2

    .line 4
    check-cast p0, Lorg/webrtc/o0$a;

    invoke-static {p0, p1}, Lorg/webrtc/l0;->f(Lorg/webrtc/o0$a;[I)Lorg/webrtc/o0;

    move-result-object p0

    return-object p0

    .line 5
    :cond_2
    instance-of v0, p0, Lorg/webrtc/n0$a;

    if-eqz v0, :cond_3

    .line 6
    check-cast p0, Lorg/webrtc/n0$a;

    invoke-static {p0, p1}, Lorg/webrtc/l0;->d(Lorg/webrtc/n0$a;[I)Lorg/webrtc/n0;

    move-result-object p0

    return-object p0

    .line 7
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Unrecognized Context"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static d(Lorg/webrtc/n0$a;[I)Lorg/webrtc/n0;
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/EglBase10Impl;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p0}, Lorg/webrtc/n0$a;->a()Ljavax/microedition/khronos/egl/EGLContext;

    move-result-object p0

    :goto_0
    invoke-direct {v0, p0, p1}, Lorg/webrtc/EglBase10Impl;-><init>(Ljavax/microedition/khronos/egl/EGLContext;[I)V

    return-object v0
.end method

.method public static e([I)Lorg/webrtc/n0;
    .locals 2

    .line 1
    new-instance v0, Lorg/webrtc/EglBase10Impl;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p0}, Lorg/webrtc/EglBase10Impl;-><init>(Ljavax/microedition/khronos/egl/EGLContext;[I)V

    return-object v0
.end method

.method public static f(Lorg/webrtc/o0$a;[I)Lorg/webrtc/o0;
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/p0;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p0}, Lorg/webrtc/o0$a;->a()Landroid/opengl/EGLContext;

    move-result-object p0

    :goto_0
    invoke-direct {v0, p0, p1}, Lorg/webrtc/p0;-><init>(Landroid/opengl/EGLContext;[I)V

    return-object v0
.end method

.method public static g([I)Lorg/webrtc/o0;
    .locals 2

    .line 1
    new-instance v0, Lorg/webrtc/p0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p0}, Lorg/webrtc/p0;-><init>(Landroid/opengl/EGLContext;[I)V

    return-object v0
.end method

.method public static h([I)I
    .locals 4

    const/4 v0, 0x0

    .line 1
    :goto_0
    array-length v1, p0

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    if-ge v0, v1, :cond_3

    .line 2
    aget v1, p0, v0

    const/16 v3, 0x3040

    if-ne v1, v3, :cond_2

    add-int/2addr v0, v2

    .line 3
    aget p0, p0, v0

    const/4 v0, 0x4

    if-eq p0, v0, :cond_1

    const/16 v0, 0x40

    if-eq p0, v0, :cond_0

    return v2

    :cond_0
    const/4 p0, 0x3

    return p0

    :cond_1
    const/4 p0, 0x2

    return p0

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    return v2
.end method
