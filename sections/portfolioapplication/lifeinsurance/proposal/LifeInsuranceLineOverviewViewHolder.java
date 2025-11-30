package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryLifeInsuranceLineOverviewBinding;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import com.moneyfarm.ui.mappers.ComponentsMapperKt;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceLineOverviewViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsuranceLineOverviewViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceLineOverviewBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceLineOverviewBinding;)V", "bind", "", "item", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$LineOverview;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceLineOverviewViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceLineOverviewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceLineOverviewViewHolder(EntryLifeInsuranceLineOverviewBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.LineOverview item) {
        String m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU;
        String m14245xe7c0df51;
        String labelKey;
        Intrinsics.checkNotNullParameter(item, "item");
        EntryLifeInsuranceLineOverviewBinding entryLifeInsuranceLineOverviewBinding = this.binding;
        LifeInsuranceLine line = item.getLine();
        if (Intrinsics.areEqual(line, LifeInsuranceLine.FirstBranch.INSTANCE)) {
            m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU = MfSSmithersKey.INSTANCE.m16038getPortfolioTypeDisplayLIFEINSURANCEFirstBranchJxLJQgU();
            m14245xe7c0df51 = MfSSmithersKey.INSTANCE.m14242xe22c23a();
            labelKey = null;
        } else {
            if (!(line instanceof LifeInsuranceLine.MultiBranch)) {
                throw new NoWhenBranchMatchedException();
            }
            m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU = MfSSmithersKey.INSTANCE.m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU();
            m14245xe7c0df51 = MfSSmithersKey.INSTANCE.m14245xe7c0df51();
            labelKey = ComponentsMapperKt.getLabelKey((LifeInsuranceLine.MultiBranch) item.getLine());
        }
        entryLifeInsuranceLineOverviewBinding.caption.setText(isNotAttached.m4toTextrcJrKQc(m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU, new MfSParam[0]));
        entryLifeInsuranceLineOverviewBinding.title.setText(isNotAttached.m4toTextrcJrKQc(m14245xe7c0df51, new MfSParam[0]));
        if (labelKey != null) {
            TextView textView = entryLifeInsuranceLineOverviewBinding.investmentLine;
            textView.setText(isNotAttached.m4toTextrcJrKQc(labelKey, new MfSParam[0]));
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            Space spacer = entryLifeInsuranceLineOverviewBinding.spacer;
            Intrinsics.checkNotNullExpressionValue(spacer, "spacer");
            spacer.setVisibility(0);
        } else {
            TextView investmentLine = entryLifeInsuranceLineOverviewBinding.investmentLine;
            Intrinsics.checkNotNullExpressionValue(investmentLine, "investmentLine");
            investmentLine.setVisibility(8);
            Space spacer2 = entryLifeInsuranceLineOverviewBinding.spacer;
            Intrinsics.checkNotNullExpressionValue(spacer2, "spacer");
            spacer2.setVisibility(8);
        }
        entryLifeInsuranceLineOverviewBinding.investmentAmount.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14244x7afe24c8(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, item.getInitialContribution(), false, false, (String) null, false, 28, (Object) null))));
    }
}
