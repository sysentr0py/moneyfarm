package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewComponent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class PortfolioPreviewComponent$continueSetup$4$1 extends FunctionReferenceImpl implements Function1<Product, Pair<? extends String, ? extends String>> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioPreviewComponent$continueSetup$4$1(Object obj) {
        super(1, obj, VMPortfolioRecommendationPreview.class, "getProductLabels", "getProductLabels(Lcom/moneyfarm/data/publicApi/Product;)Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Pair<String, String> invoke(Product p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((VMPortfolioRecommendationPreview) this.receiver).getProductLabels(p0);
    }
}
