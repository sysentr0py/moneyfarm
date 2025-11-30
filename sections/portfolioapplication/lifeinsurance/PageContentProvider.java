package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: LifeInsuranceApplicationErrorStatusFragment.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/PageContentProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final class PageContentProvider implements PreviewParameterProvider<LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason> {
    private final Sequence<LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason> values;

    public PageContentProvider() {
        LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason[] values = LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.values();
        this.values = SequencesKt.sequenceOf(Arrays.copyOf(values, values.length));
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason> getValues() {
        return this.values;
    }
}
