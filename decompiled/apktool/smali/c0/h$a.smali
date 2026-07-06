.class public Lc0/h$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc0/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:I

.field private final b:[Lc0/h$b;


# direct methods
.method public constructor <init>(I[Lc0/h$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lc0/h$a;->a:I

    iput-object p2, p0, Lc0/h$a;->b:[Lc0/h$b;

    return-void
.end method

.method static a(I[Lc0/h$b;)Lc0/h$a;
    .locals 1

    new-instance v0, Lc0/h$a;

    invoke-direct {v0, p0, p1}, Lc0/h$a;-><init>(I[Lc0/h$b;)V

    return-object v0
.end method


# virtual methods
.method public b()[Lc0/h$b;
    .locals 1

    iget-object v0, p0, Lc0/h$a;->b:[Lc0/h$b;

    return-object v0
.end method

.method public c()I
    .locals 1

    iget v0, p0, Lc0/h$a;->a:I

    return v0
.end method
