package com.moneyfarm.sections.dashboard.blog;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.BlogArticle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BlogFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class BlogFragment$mAdapter$2$1 extends FunctionReferenceImpl implements Function1<BlogArticle, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public BlogFragment$mAdapter$2$1(Object obj) {
        super(1, obj, BlogFragment.class, "openArticleDetail", "openArticleDetail(Lcom/moneyfarm/data/legacy/BlogArticle;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BlogArticle blogArticle) {
        invoke2(blogArticle);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BlogArticle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BlogFragment) this.receiver).openArticleDetail(p0);
    }
}
