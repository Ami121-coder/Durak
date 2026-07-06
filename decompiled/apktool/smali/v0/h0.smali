.class public final Lv0/h0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Lv0/h0;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lv0/h0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Lv0/h0;-><init>(II)V

    sput-object v0, Lv0/h0;->e:Lv0/h0;

    invoke-static {v1}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/h0;->f:Ljava/lang/String;

    const/4 v0, 0x1

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/h0;->g:Ljava/lang/String;

    const/4 v0, 0x2

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/h0;->h:Ljava/lang/String;

    const/4 v0, 0x3

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/h0;->i:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {p0, p1, p2, v0, v1}, Lv0/h0;-><init>(IIIF)V

    return-void
.end method

.method public constructor <init>(IIIF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lv0/h0;->a:I

    iput p2, p0, Lv0/h0;->b:I

    iput p3, p0, Lv0/h0;->c:I

    iput p4, p0, Lv0/h0;->d:F

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lv0/h0;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast p1, Lv0/h0;

    iget v1, p0, Lv0/h0;->a:I

    iget v3, p1, Lv0/h0;->a:I

    if-ne v1, v3, :cond_1

    iget v1, p0, Lv0/h0;->b:I

    iget v3, p1, Lv0/h0;->b:I

    if-ne v1, v3, :cond_1

    iget v1, p0, Lv0/h0;->c:I

    iget v3, p1, Lv0/h0;->c:I

    if-ne v1, v3, :cond_1

    iget v1, p0, Lv0/h0;->d:F

    iget p1, p1, Lv0/h0;->d:F

    cmpl-float p1, v1, p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    return v0

    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 2

    const/16 v0, 0xd9

    iget v1, p0, Lv0/h0;->a:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/h0;->b:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/h0;->c:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/h0;->d:F

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method
