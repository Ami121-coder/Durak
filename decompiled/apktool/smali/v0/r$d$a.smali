.class public final Lv0/r$d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/r$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:J

.field private b:J

.field private c:Z

.field private d:Z

.field private e:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, p0, Lv0/r$d$a;->b:J

    return-void
.end method

.method private constructor <init>(Lv0/r$d;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-wide v0, p1, Lv0/r$d;->b:J

    iput-wide v0, p0, Lv0/r$d$a;->a:J

    iget-wide v0, p1, Lv0/r$d;->d:J

    iput-wide v0, p0, Lv0/r$d$a;->b:J

    iget-boolean v0, p1, Lv0/r$d;->e:Z

    iput-boolean v0, p0, Lv0/r$d$a;->c:Z

    iget-boolean v0, p1, Lv0/r$d;->f:Z

    iput-boolean v0, p0, Lv0/r$d$a;->d:Z

    iget-boolean p1, p1, Lv0/r$d;->g:Z

    iput-boolean p1, p0, Lv0/r$d$a;->e:Z

    return-void
.end method

.method synthetic constructor <init>(Lv0/r$d;Lv0/r$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/r$d$a;-><init>(Lv0/r$d;)V

    return-void
.end method

.method static synthetic a(Lv0/r$d$a;)J
    .locals 2

    iget-wide v0, p0, Lv0/r$d$a;->a:J

    return-wide v0
.end method

.method static synthetic b(Lv0/r$d$a;)J
    .locals 2

    iget-wide v0, p0, Lv0/r$d$a;->b:J

    return-wide v0
.end method

.method static synthetic c(Lv0/r$d$a;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/r$d$a;->c:Z

    return p0
.end method

.method static synthetic d(Lv0/r$d$a;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/r$d$a;->d:Z

    return p0
.end method

.method static synthetic e(Lv0/r$d$a;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/r$d$a;->e:Z

    return p0
.end method


# virtual methods
.method public f()Lv0/r$d;
    .locals 2

    new-instance v0, Lv0/r$d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/r$d;-><init>(Lv0/r$d$a;Lv0/r$a;)V

    return-object v0
.end method

.method public g()Lv0/r$e;
    .locals 2

    new-instance v0, Lv0/r$e;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/r$e;-><init>(Lv0/r$d$a;Lv0/r$a;)V

    return-object v0
.end method
