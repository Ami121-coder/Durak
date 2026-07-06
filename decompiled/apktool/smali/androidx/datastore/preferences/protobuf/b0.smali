.class final Landroidx/datastore/preferences/protobuf/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/datastore/preferences/protobuf/x0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/datastore/preferences/protobuf/b0$c;
    }
.end annotation


# static fields
.field private static final b:Landroidx/datastore/preferences/protobuf/h0;


# instance fields
.field private final a:Landroidx/datastore/preferences/protobuf/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/datastore/preferences/protobuf/b0$a;

    invoke-direct {v0}, Landroidx/datastore/preferences/protobuf/b0$a;-><init>()V

    sput-object v0, Landroidx/datastore/preferences/protobuf/b0;->b:Landroidx/datastore/preferences/protobuf/h0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-static {}, Landroidx/datastore/preferences/protobuf/b0;->b()Landroidx/datastore/preferences/protobuf/h0;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/datastore/preferences/protobuf/b0;-><init>(Landroidx/datastore/preferences/protobuf/h0;)V

    return-void
.end method

.method private constructor <init>(Landroidx/datastore/preferences/protobuf/h0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "messageInfoFactory"

    invoke-static {p1, v0}, Landroidx/datastore/preferences/protobuf/u;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/datastore/preferences/protobuf/h0;

    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/b0;->a:Landroidx/datastore/preferences/protobuf/h0;

    return-void
.end method

.method private static a(Landroidx/datastore/preferences/protobuf/g0;)Z
    .locals 1

    .prologue
    sget-object v0, Landroidx/datastore/preferences/protobuf/b0$b;->a:[I

    invoke-interface {p0}, Landroidx/datastore/preferences/protobuf/g0;->getSyntax()Landroidx/datastore/preferences/protobuf/ProtoSyntax;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_0

    return v0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private static b()Landroidx/datastore/preferences/protobuf/h0;
    .locals 5

    new-instance v0, Landroidx/datastore/preferences/protobuf/b0$c;

    invoke-static {}, Landroidx/datastore/preferences/protobuf/s;->a()Landroidx/datastore/preferences/protobuf/s;

    move-result-object v1

    invoke-static {}, Landroidx/datastore/preferences/protobuf/b0;->c()Landroidx/datastore/preferences/protobuf/h0;

    move-result-object v2

    const/4 v3, 0x2

    new-array v3, v3, [Landroidx/datastore/preferences/protobuf/h0;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    const/4 v1, 0x1

    aput-object v2, v3, v1

    invoke-direct {v0, v3}, Landroidx/datastore/preferences/protobuf/b0$c;-><init>([Landroidx/datastore/preferences/protobuf/h0;)V

    return-object v0
.end method

.method private static c()Landroidx/datastore/preferences/protobuf/h0;
    .locals 4

    .prologue
    sget-boolean v0, Landroidx/datastore/preferences/protobuf/s0;->d:Z

    if-eqz v0, :cond_0

    sget-object v0, Landroidx/datastore/preferences/protobuf/b0;->b:Landroidx/datastore/preferences/protobuf/h0;

    return-object v0

    :cond_0
    :try_start_0
    const-string v0, "androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getInstance"

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/datastore/preferences/protobuf/h0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    sget-object v0, Landroidx/datastore/preferences/protobuf/b0;->b:Landroidx/datastore/preferences/protobuf/h0;

    return-object v0
.end method

.method private static d(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/g0;)Landroidx/datastore/preferences/protobuf/w0;
    .locals 9

    .prologue
    invoke-static {p0}, Landroidx/datastore/preferences/protobuf/b0;->e(Ljava/lang/Class;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {}, Landroidx/datastore/preferences/protobuf/p0;->b()Landroidx/datastore/preferences/protobuf/n0;

    move-result-object v4

    invoke-static {}, Landroidx/datastore/preferences/protobuf/z;->b()Landroidx/datastore/preferences/protobuf/x;

    move-result-object v5

    invoke-static {}, Landroidx/datastore/preferences/protobuf/y0;->K()Landroidx/datastore/preferences/protobuf/c1;

    move-result-object v6

    invoke-static {p1}, Landroidx/datastore/preferences/protobuf/b0;->a(Landroidx/datastore/preferences/protobuf/g0;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Landroidx/datastore/preferences/protobuf/p;->b()Landroidx/datastore/preferences/protobuf/n;

    move-result-object v1

    :cond_0
    move-object v7, v1

    invoke-static {}, Landroidx/datastore/preferences/protobuf/f0;->b()Landroidx/datastore/preferences/protobuf/d0;

    move-result-object v8

    move-object v2, p0

    move-object v3, p1

    invoke-static/range {v2 .. v8}, Landroidx/datastore/preferences/protobuf/l0;->G(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/g0;Landroidx/datastore/preferences/protobuf/n0;Landroidx/datastore/preferences/protobuf/x;Landroidx/datastore/preferences/protobuf/c1;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/d0;)Landroidx/datastore/preferences/protobuf/l0;

    move-result-object p0

    goto :goto_0

    :cond_1
    invoke-static {}, Landroidx/datastore/preferences/protobuf/p0;->a()Landroidx/datastore/preferences/protobuf/n0;

    move-result-object v2

    invoke-static {}, Landroidx/datastore/preferences/protobuf/z;->a()Landroidx/datastore/preferences/protobuf/x;

    move-result-object v3

    invoke-static {}, Landroidx/datastore/preferences/protobuf/y0;->J()Landroidx/datastore/preferences/protobuf/c1;

    move-result-object v4

    invoke-static {p1}, Landroidx/datastore/preferences/protobuf/b0;->a(Landroidx/datastore/preferences/protobuf/g0;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {}, Landroidx/datastore/preferences/protobuf/p;->a()Landroidx/datastore/preferences/protobuf/n;

    move-result-object v1

    :cond_2
    move-object v5, v1

    invoke-static {}, Landroidx/datastore/preferences/protobuf/f0;->a()Landroidx/datastore/preferences/protobuf/d0;

    move-result-object v6

    move-object v0, p0

    move-object v1, p1

    invoke-static/range {v0 .. v6}, Landroidx/datastore/preferences/protobuf/l0;->G(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/g0;Landroidx/datastore/preferences/protobuf/n0;Landroidx/datastore/preferences/protobuf/x;Landroidx/datastore/preferences/protobuf/c1;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/d0;)Landroidx/datastore/preferences/protobuf/l0;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method private static e(Ljava/lang/Class;)Z
    .locals 1

    .prologue
    sget-boolean v0, Landroidx/datastore/preferences/protobuf/s0;->d:Z

    if-nez v0, :cond_1

    const-class v0, Landroidx/datastore/preferences/protobuf/GeneratedMessageLite;

    invoke-virtual {v0, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method


# virtual methods
.method public createSchema(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/w0;
    .locals 2

    .prologue
    invoke-static {p1}, Landroidx/datastore/preferences/protobuf/y0;->G(Ljava/lang/Class;)V

    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/b0;->a:Landroidx/datastore/preferences/protobuf/h0;

    invoke-interface {v0, p1}, Landroidx/datastore/preferences/protobuf/h0;->messageInfoFor(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/g0;

    move-result-object v0

    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/g0;->isMessageSetWireFormat()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {p1}, Landroidx/datastore/preferences/protobuf/b0;->e(Ljava/lang/Class;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {}, Landroidx/datastore/preferences/protobuf/y0;->K()Landroidx/datastore/preferences/protobuf/c1;

    move-result-object p1

    invoke-static {}, Landroidx/datastore/preferences/protobuf/p;->b()Landroidx/datastore/preferences/protobuf/n;

    move-result-object v1

    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/g0;->getDefaultInstance()Landroidx/datastore/preferences/protobuf/i0;

    move-result-object v0

    invoke-static {p1, v1, v0}, Landroidx/datastore/preferences/protobuf/m0;->e(Landroidx/datastore/preferences/protobuf/c1;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/i0;)Landroidx/datastore/preferences/protobuf/m0;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {}, Landroidx/datastore/preferences/protobuf/y0;->J()Landroidx/datastore/preferences/protobuf/c1;

    move-result-object p1

    invoke-static {}, Landroidx/datastore/preferences/protobuf/p;->a()Landroidx/datastore/preferences/protobuf/n;

    move-result-object v1

    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/g0;->getDefaultInstance()Landroidx/datastore/preferences/protobuf/i0;

    move-result-object v0

    invoke-static {p1, v1, v0}, Landroidx/datastore/preferences/protobuf/m0;->e(Landroidx/datastore/preferences/protobuf/c1;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/i0;)Landroidx/datastore/preferences/protobuf/m0;

    move-result-object p1

    :goto_0
    return-object p1

    :cond_1
    invoke-static {p1, v0}, Landroidx/datastore/preferences/protobuf/b0;->d(Ljava/lang/Class;Landroidx/datastore/preferences/protobuf/g0;)Landroidx/datastore/preferences/protobuf/w0;

    move-result-object p1

    return-object p1
.end method
