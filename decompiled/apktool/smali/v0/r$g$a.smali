.class public final Lv0/r$g$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/r$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:J

.field private b:J

.field private c:J

.field private d:F

.field private e:F


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lv0/r$g$a;->a:J

    iput-wide v0, p0, Lv0/r$g$a;->b:J

    iput-wide v0, p0, Lv0/r$g$a;->c:J

    const v0, -0x800001

    iput v0, p0, Lv0/r$g$a;->d:F

    iput v0, p0, Lv0/r$g$a;->e:F

    return-void
.end method

.method private constructor <init>(Lv0/r$g;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-wide v0, p1, Lv0/r$g;->a:J

    iput-wide v0, p0, Lv0/r$g$a;->a:J

    iget-wide v0, p1, Lv0/r$g;->b:J

    iput-wide v0, p0, Lv0/r$g$a;->b:J

    iget-wide v0, p1, Lv0/r$g;->c:J

    iput-wide v0, p0, Lv0/r$g$a;->c:J

    iget v0, p1, Lv0/r$g;->d:F

    iput v0, p0, Lv0/r$g$a;->d:F

    iget p1, p1, Lv0/r$g;->e:F

    iput p1, p0, Lv0/r$g$a;->e:F

    return-void
.end method

.method synthetic constructor <init>(Lv0/r$g;Lv0/r$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/r$g$a;-><init>(Lv0/r$g;)V

    return-void
.end method

.method static synthetic a(Lv0/r$g$a;)J
    .locals 2

    iget-wide v0, p0, Lv0/r$g$a;->a:J

    return-wide v0
.end method

.method static synthetic b(Lv0/r$g$a;)J
    .locals 2

    iget-wide v0, p0, Lv0/r$g$a;->b:J

    return-wide v0
.end method

.method static synthetic c(Lv0/r$g$a;)J
    .locals 2

    iget-wide v0, p0, Lv0/r$g$a;->c:J

    return-wide v0
.end method

.method static synthetic d(Lv0/r$g$a;)F
    .locals 0

    iget p0, p0, Lv0/r$g$a;->d:F

    return p0
.end method

.method static synthetic e(Lv0/r$g$a;)F
    .locals 0

    iget p0, p0, Lv0/r$g$a;->e:F

    return p0
.end method


# virtual methods
.method public f()Lv0/r$g;
    .locals 2

    new-instance v0, Lv0/r$g;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/r$g;-><init>(Lv0/r$g$a;Lv0/r$a;)V

    return-object v0
.end method

.method public g(J)Lv0/r$g$a;
    .locals 0

    iput-wide p1, p0, Lv0/r$g$a;->c:J

    return-object p0
.end method

.method public h(F)Lv0/r$g$a;
    .locals 0

    iput p1, p0, Lv0/r$g$a;->e:F

    return-object p0
.end method

.method public i(J)Lv0/r$g$a;
    .locals 0

    iput-wide p1, p0, Lv0/r$g$a;->b:J

    return-object p0
.end method

.method public j(F)Lv0/r$g$a;
    .locals 0

    iput p1, p0, Lv0/r$g$a;->d:F

    return-object p0
.end method

.method public k(J)Lv0/r$g$a;
    .locals 0

    iput-wide p1, p0, Lv0/r$g$a;->a:J

    return-object p0
.end method
