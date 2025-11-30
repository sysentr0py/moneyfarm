package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class VMPortfolioRecommendationPreview$map$1$2 extends FunctionReferenceImpl implements Function0<VMPortfolioPreview.SustainabilityUiState> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public VMPortfolioRecommendationPreview$map$1$2(Object obj) {
        super(0, obj, VMPortfolioRecommendationPreview.class, "getSustainability", "getSustainability()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$SustainabilityUiState;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final VMPortfolioPreview.SustainabilityUiState invoke() {
        return ((VMPortfolioRecommendationPreview) this.receiver).getSustainability();
    }
}
