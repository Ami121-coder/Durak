.class public interface abstract Lv1/x;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv1/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv1/v;

    invoke-direct {v0}, Lv1/v;-><init>()V

    sput-object v0, Lv1/x;->a:Lv1/x;

    return-void
.end method


# virtual methods
.method public abstract a(Lp2/s$a;)Lv1/x;
.end method

.method public abstract b(Z)Lv1/x;
.end method

.method public abstract createExtractors()[Lv1/r;
.end method

.method public abstract createExtractors(Landroid/net/Uri;Ljava/util/Map;)[Lv1/r;
.end method
