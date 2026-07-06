.class public final Lv0/w$b$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/w$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field private static final b:[I


# instance fields
.field private final a:Lv0/o$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const/16 v0, 0x23

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lv0/w$b$a;->b:[I

    return-void

    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x1f
        0x14
        0x15
        0x16
        0x17
        0x18
        0x19
        0x21
        0x1a
        0x22
        0x23
        0x1b
        0x1c
        0x1d
        0x1e
        0x20
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lv0/o$b;

    invoke-direct {v0}, Lv0/o$b;-><init>()V

    iput-object v0, p0, Lv0/w$b$a;->a:Lv0/o$b;

    return-void
.end method


# virtual methods
.method public a(I)Lv0/w$b$a;
    .locals 1

    iget-object v0, p0, Lv0/w$b$a;->a:Lv0/o$b;

    invoke-virtual {v0, p1}, Lv0/o$b;->a(I)Lv0/o$b;

    return-object p0
.end method

.method public b(Lv0/w$b;)Lv0/w$b$a;
    .locals 1

    iget-object v0, p0, Lv0/w$b$a;->a:Lv0/o$b;

    invoke-static {p1}, Lv0/w$b;->a(Lv0/w$b;)Lv0/o;

    move-result-object p1

    invoke-virtual {v0, p1}, Lv0/o$b;->b(Lv0/o;)Lv0/o$b;

    return-object p0
.end method

.method public varargs c([I)Lv0/w$b$a;
    .locals 1

    iget-object v0, p0, Lv0/w$b$a;->a:Lv0/o$b;

    invoke-virtual {v0, p1}, Lv0/o$b;->c([I)Lv0/o$b;

    return-object p0
.end method

.method public d(IZ)Lv0/w$b$a;
    .locals 1

    iget-object v0, p0, Lv0/w$b$a;->a:Lv0/o$b;

    invoke-virtual {v0, p1, p2}, Lv0/o$b;->d(IZ)Lv0/o$b;

    return-object p0
.end method

.method public e()Lv0/w$b;
    .locals 3

    new-instance v0, Lv0/w$b;

    iget-object v1, p0, Lv0/w$b$a;->a:Lv0/o$b;

    invoke-virtual {v1}, Lv0/o$b;->e()Lv0/o;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lv0/w$b;-><init>(Lv0/o;Lv0/w$a;)V

    return-object v0
.end method
