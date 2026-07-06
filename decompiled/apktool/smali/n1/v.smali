.class public final Ln1/v;
.super Lv0/b0;
.source "SourceFile"


# static fields
.field private static final r:Ljava/lang/Object;

.field private static final s:Lv0/r;


# instance fields
.field private final e:J

.field private final f:J

.field private final g:J

.field private final h:J

.field private final i:J

.field private final j:J

.field private final k:J

.field private final l:Z

.field private final m:Z

.field private final n:Z

.field private final o:Ljava/lang/Object;

.field private final p:Lv0/r;

.field private final q:Lv0/r$g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ln1/v;->r:Ljava/lang/Object;

    new-instance v0, Lv0/r$c;

    invoke-direct {v0}, Lv0/r$c;-><init>()V

    const-string v1, "SinglePeriodTimeline"

    invoke-virtual {v0, v1}, Lv0/r$c;->c(Ljava/lang/String;)Lv0/r$c;

    move-result-object v0

    sget-object v1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    invoke-virtual {v0, v1}, Lv0/r$c;->f(Landroid/net/Uri;)Lv0/r$c;

    move-result-object v0

    invoke-virtual {v0}, Lv0/r$c;->a()Lv0/r;

    move-result-object v0

    sput-object v0, Ln1/v;->s:Lv0/r;

    return-void
.end method

.method public constructor <init>(JJJJJJJZZZLjava/lang/Object;Lv0/r;Lv0/r$g;)V
    .locals 3

    move-object v0, p0

    invoke-direct {p0}, Lv0/b0;-><init>()V

    move-wide v1, p1

    iput-wide v1, v0, Ln1/v;->e:J

    move-wide v1, p3

    iput-wide v1, v0, Ln1/v;->f:J

    move-wide v1, p5

    iput-wide v1, v0, Ln1/v;->g:J

    move-wide v1, p7

    iput-wide v1, v0, Ln1/v;->h:J

    move-wide v1, p9

    iput-wide v1, v0, Ln1/v;->i:J

    move-wide v1, p11

    iput-wide v1, v0, Ln1/v;->j:J

    move-wide/from16 v1, p13

    iput-wide v1, v0, Ln1/v;->k:J

    move/from16 v1, p15

    iput-boolean v1, v0, Ln1/v;->l:Z

    move/from16 v1, p16

    iput-boolean v1, v0, Ln1/v;->m:Z

    move/from16 v1, p17

    iput-boolean v1, v0, Ln1/v;->n:Z

    move-object/from16 v1, p18

    iput-object v1, v0, Ln1/v;->o:Ljava/lang/Object;

    invoke-static/range {p19 .. p19}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/r;

    iput-object v1, v0, Ln1/v;->p:Lv0/r;

    move-object/from16 v1, p20

    iput-object v1, v0, Ln1/v;->q:Lv0/r$g;

    return-void
.end method

.method public constructor <init>(JJJJZZZLjava/lang/Object;Lv0/r;)V
    .locals 21

    .prologue
    move-object/from16 v15, p13

    if-eqz p11, :cond_0

    iget-object v0, v15, Lv0/r;->d:Lv0/r$g;

    :goto_0
    move-object/from16 v20, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    const/16 v17, 0x0

    move-object/from16 v0, p0

    move-wide/from16 v7, p1

    move-wide/from16 v9, p3

    move-wide/from16 v11, p5

    move-wide/from16 v13, p7

    move/from16 v15, p9

    move/from16 v16, p10

    move-object/from16 v18, p12

    move-object/from16 v19, p13

    invoke-direct/range {v0 .. v20}, Ln1/v;-><init>(JJJJJJJZZZLjava/lang/Object;Lv0/r;Lv0/r$g;)V

    return-void
.end method

.method public constructor <init>(JZZZLjava/lang/Object;Lv0/r;)V
    .locals 14

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p1

    move/from16 v9, p3

    move/from16 v10, p4

    move/from16 v11, p5

    move-object/from16 v12, p6

    move-object/from16 v13, p7

    invoke-direct/range {v0 .. v13}, Ln1/v;-><init>(JJJJZZZLjava/lang/Object;Lv0/r;)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)I
    .locals 1

    .prologue
    sget-object v0, Ln1/v;->r:Ljava/lang/Object;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :goto_0
    return p1
.end method

.method public g(ILv0/b0$b;Z)Lv0/b0$b;
    .locals 8

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, Ly0/a;->c(III)I

    if-eqz p3, :cond_0

    sget-object p1, Ln1/v;->r:Ljava/lang/Object;

    :goto_0
    move-object v2, p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    goto :goto_0

    :goto_1
    iget-wide v4, p0, Ln1/v;->h:J

    iget-wide v0, p0, Ln1/v;->j:J

    neg-long v6, v0

    const/4 v1, 0x0

    const/4 v3, 0x0

    move-object v0, p2

    invoke-virtual/range {v0 .. v7}, Lv0/b0$b;->s(Ljava/lang/Object;Ljava/lang/Object;IJJ)Lv0/b0$b;

    move-result-object p1

    return-object p1
.end method

.method public i()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public m(I)Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, Ly0/a;->c(III)I

    sget-object p1, Ln1/v;->r:Ljava/lang/Object;

    return-object p1
.end method

.method public o(ILv0/b0$c;J)Lv0/b0$c;
    .locals 24

    .prologue
    move-object/from16 v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x1

    move/from16 v3, p1

    invoke-static {v3, v1, v2}, Ly0/a;->c(III)I

    iget-wide v1, v0, Ln1/v;->k:J

    iget-boolean v14, v0, Ln1/v;->m:Z

    if-eqz v14, :cond_1

    iget-boolean v3, v0, Ln1/v;->n:Z

    if-nez v3, :cond_1

    const-wide/16 v3, 0x0

    cmp-long v3, p3, v3

    if-eqz v3, :cond_1

    iget-wide v3, v0, Ln1/v;->i:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v7, v3, v5

    if-nez v7, :cond_0

    :goto_0
    move-wide/from16 v16, v5

    goto :goto_1

    :cond_0
    add-long v1, v1, p3

    cmp-long v3, v1, v3

    if-lez v3, :cond_1

    goto :goto_0

    :cond_1
    move-wide/from16 v16, v1

    :goto_1
    sget-object v4, Lv0/b0$c;->q:Ljava/lang/Object;

    iget-object v5, v0, Ln1/v;->p:Lv0/r;

    iget-object v6, v0, Ln1/v;->o:Ljava/lang/Object;

    iget-wide v7, v0, Ln1/v;->e:J

    iget-wide v9, v0, Ln1/v;->f:J

    iget-wide v11, v0, Ln1/v;->g:J

    iget-boolean v13, v0, Ln1/v;->l:Z

    iget-object v15, v0, Ln1/v;->q:Lv0/r$g;

    iget-wide v1, v0, Ln1/v;->i:J

    move-wide/from16 v18, v1

    const/16 v21, 0x0

    iget-wide v1, v0, Ln1/v;->j:J

    move-wide/from16 v22, v1

    const/16 v20, 0x0

    move-object/from16 v3, p2

    invoke-virtual/range {v3 .. v23}, Lv0/b0$c;->g(Ljava/lang/Object;Lv0/r;Ljava/lang/Object;JJJZZLv0/r$g;JJIIJ)Lv0/b0$c;

    move-result-object v1

    return-object v1
.end method

.method public p()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
