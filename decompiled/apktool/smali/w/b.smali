.class public Lw/b;
.super Landroidx/constraintlayout/motion/widget/n;
.source "SourceFile"


# instance fields
.field private a:Ls/n;

.field private b:Ls/k;

.field private c:Ls/m;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/constraintlayout/motion/widget/n;-><init>()V

    new-instance v0, Ls/n;

    invoke-direct {v0}, Ls/n;-><init>()V

    iput-object v0, p0, Lw/b;->a:Ls/n;

    iput-object v0, p0, Lw/b;->c:Ls/m;

    return-void
.end method


# virtual methods
.method public a()F
    .locals 1

    iget-object v0, p0, Lw/b;->c:Ls/m;

    invoke-interface {v0}, Ls/m;->a()F

    move-result v0

    return v0
.end method

.method public b(FFFFFF)V
    .locals 7

    iget-object v0, p0, Lw/b;->a:Ls/n;

    iput-object v0, p0, Lw/b;->c:Ls/m;

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move v6, p6

    invoke-virtual/range {v0 .. v6}, Ls/n;->d(FFFFFF)V

    return-void
.end method

.method public c()Z
    .locals 1

    iget-object v0, p0, Lw/b;->c:Ls/m;

    invoke-interface {v0}, Ls/m;->b()Z

    move-result v0

    return v0
.end method

.method public d(FFFFFFFI)V
    .locals 11

    .prologue
    move-object v0, p0

    iget-object v1, v0, Lw/b;->b:Ls/k;

    if-nez v1, :cond_0

    new-instance v1, Ls/k;

    invoke-direct {v1}, Ls/k;-><init>()V

    iput-object v1, v0, Lw/b;->b:Ls/k;

    :cond_0
    iget-object v2, v0, Lw/b;->b:Ls/k;

    iput-object v2, v0, Lw/b;->c:Ls/m;

    move v3, p1

    move v4, p2

    move v5, p3

    move v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move/from16 v10, p8

    invoke-virtual/range {v2 .. v10}, Ls/k;->d(FFFFFFFI)V

    return-void
.end method

.method public getInterpolation(F)F
    .locals 1

    iget-object v0, p0, Lw/b;->c:Ls/m;

    invoke-interface {v0, p1}, Ls/m;->getInterpolation(F)F

    move-result p1

    return p1
.end method
