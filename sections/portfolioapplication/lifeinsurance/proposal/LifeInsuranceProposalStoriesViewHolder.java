package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalStoriesBinding;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceProposalStoriesViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsuranceProposalStoriesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalStoriesBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalStoriesBinding;)V", "bind", "", "item", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Stories;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceProposalStoriesViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceProposalStoriesBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceProposalStoriesViewHolder(EntryLifeInsuranceProposalStoriesBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Stories item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.binding.getRoot().setup(item.getStoryId(), item.getStoryCardItems(), item.getGetCustomTracker(), null, new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsuranceProposalStoriesViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity bind$lambda$0;
                bind$lambda$0 = LifeInsuranceProposalStoriesViewHolder.bind$lambda$0(LifeInsuranceProposalStoriesViewHolder.this);
                return bind$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentActivity bind$lambda$0(LifeInsuranceProposalStoriesViewHolder lifeInsuranceProposalStoriesViewHolder) {
        Context context = lifeInsuranceProposalStoriesViewHolder.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity != null) {
            return parentFragmentActivity;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
