.class final Ln2/j$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln2/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation


# instance fields
.field public final a:Lv1/v0$c;

.field public final b:Lv1/v0$a;

.field public final c:[B

.field public final d:[Lv1/v0$b;

.field public final e:I


# direct methods
.method public constructor <init>(Lv1/v0$c;Lv1/v0$a;[B[Lv1/v0$b;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln2/j$a;->a:Lv1/v0$c;

    iput-object p2, p0, Ln2/j$a;->b:Lv1/v0$a;

    iput-object p3, p0, Ln2/j$a;->c:[B

    iput-object p4, p0, Ln2/j$a;->d:[Lv1/v0$b;

    iput p5, p0, Ln2/j$a;->e:I

    return-void
.end method
