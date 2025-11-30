package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailComponentsBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceLineOverviewBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalContactUsBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalDetailsBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalDownloadBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalFooterBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalSectionTitleBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalStoriesBinding;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsurancePortfolioPreviewAdapter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onDownloadRecommendation", "Lkotlin/Function0;", "", "onContactUsClick", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioPreviewAdapter extends ListAdapter<LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem, RecyclerView.ViewHolder> {
    private final Function0<Unit> onContactUsClick;
    private final Function0<Unit> onDownloadRecommendation;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final DiffUtil.ItemCallback<LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem> DIFF_CALLBACK = new DiffUtil.ItemCallback<LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewAdapter$Companion$DIFF_CALLBACK$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem oldItem, LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getClass(), newItem.getClass());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem oldItem, LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsurancePortfolioPreviewAdapter(Function0<Unit> onDownloadRecommendation, Function0<Unit> onContactUsClick) {
        super(DIFF_CALLBACK);
        Intrinsics.checkNotNullParameter(onDownloadRecommendation, "onDownloadRecommendation");
        Intrinsics.checkNotNullParameter(onContactUsClick, "onContactUsClick");
        this.onDownloadRecommendation = onDownloadRecommendation;
        this.onContactUsClick = onContactUsClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem item = getItem(position);
        if (item instanceof LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.SectionTitle) {
            return R.layout.entry_life_insurance_proposal_section_title;
        }
        if (item instanceof LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.LineOverview) {
            return R.layout.entry_life_insurance_line_overview;
        }
        if (item instanceof LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.RecommendationDownload) {
            return R.layout.entry_life_insurance_proposal_download;
        }
        if (item instanceof LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Composition) {
            return R.layout.entry_life_insurance_branch_detail_components;
        }
        if (item instanceof LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Stories) {
            return R.layout.entry_life_insurance_proposal_stories;
        }
        if (Intrinsics.areEqual(item, LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.ContactUs.INSTANCE)) {
            return R.layout.entry_life_insurance_proposal_contact_us;
        }
        if (item instanceof LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Details) {
            return R.layout.entry_life_insurance_proposal_details;
        }
        if (!(item instanceof LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Footer)) {
            throw new NoWhenBranchMatchedException();
        }
        return R.layout.entry_life_insurance_proposal_footer;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == R.layout.entry_life_insurance_proposal_section_title) {
            EntryLifeInsuranceProposalSectionTitleBinding inflate = EntryLifeInsuranceProposalSectionTitleBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new LifeInsuranceProposalSectionTitleViewHolder(inflate);
        }
        if (viewType == R.layout.entry_life_insurance_line_overview) {
            EntryLifeInsuranceLineOverviewBinding inflate2 = EntryLifeInsuranceLineOverviewBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new LifeInsuranceLineOverviewViewHolder(inflate2);
        }
        if (viewType == R.layout.entry_life_insurance_proposal_download) {
            EntryLifeInsuranceProposalDownloadBinding inflate3 = EntryLifeInsuranceProposalDownloadBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new LifeInsuranceProposalDownloadViewHolder(inflate3, this.onDownloadRecommendation);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_components) {
            EntryLifeInsuranceBranchDetailComponentsBinding inflate4 = EntryLifeInsuranceBranchDetailComponentsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            return new LifeInsuranceProposalComponentsViewHolder(inflate4);
        }
        if (viewType == R.layout.entry_life_insurance_proposal_stories) {
            EntryLifeInsuranceProposalStoriesBinding inflate5 = EntryLifeInsuranceProposalStoriesBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
            return new LifeInsuranceProposalStoriesViewHolder(inflate5);
        }
        if (viewType == R.layout.entry_life_insurance_proposal_contact_us) {
            EntryLifeInsuranceProposalContactUsBinding inflate6 = EntryLifeInsuranceProposalContactUsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)");
            return new LifeInsuranceProposalContactUsViewHolder(inflate6, this.onContactUsClick);
        }
        if (viewType == R.layout.entry_life_insurance_proposal_details) {
            EntryLifeInsuranceProposalDetailsBinding inflate7 = EntryLifeInsuranceProposalDetailsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)");
            return new LifeInsuranceProposalDetailsViewHolder(inflate7);
        }
        if (viewType == R.layout.entry_life_insurance_proposal_footer) {
            EntryLifeInsuranceProposalFooterBinding inflate8 = EntryLifeInsuranceProposalFooterBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)");
            return new LifeInsuranceProposalFooterViewHolder(inflate8);
        }
        throw new IllegalStateException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof LifeInsuranceProposalSectionTitleViewHolder) {
            LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.SectionTitle");
            ((LifeInsuranceProposalSectionTitleViewHolder) holder).m20573bindce87Hdw(((LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.SectionTitle) item).m20569unboximpl());
            return;
        }
        if (holder instanceof LifeInsuranceLineOverviewViewHolder) {
            LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem item2 = getItem(position);
            Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.LineOverview");
            ((LifeInsuranceLineOverviewViewHolder) holder).bind((LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.LineOverview) item2);
            return;
        }
        if (holder instanceof LifeInsuranceProposalComponentsViewHolder) {
            LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem item3 = getItem(position);
            Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Composition");
            ((LifeInsuranceProposalComponentsViewHolder) holder).m20570bindm8i4fF0(((LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Composition) item3).getItems());
            return;
        }
        if (holder instanceof LifeInsuranceProposalStoriesViewHolder) {
            LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem item4 = getItem(position);
            Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Stories");
            ((LifeInsuranceProposalStoriesViewHolder) holder).bind((LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Stories) item4);
        } else if (holder instanceof LifeInsuranceProposalDetailsViewHolder) {
            LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem item5 = getItem(position);
            Intrinsics.checkNotNull(item5, "null cannot be cast to non-null type com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Details");
            ((LifeInsuranceProposalDetailsViewHolder) holder).m20571bindYUEVxJA(((LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Details) item5).m20562unboximpl());
        } else if (holder instanceof LifeInsuranceProposalFooterViewHolder) {
            LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem item6 = getItem(position);
            Intrinsics.checkNotNull(item6, "null cannot be cast to non-null type com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Footer");
            ((LifeInsuranceProposalFooterViewHolder) holder).bind((LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Footer) item6);
        }
    }

    /* compiled from: LifeInsurancePortfolioPreviewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewAdapter$Companion;", "", "<init>", "()V", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DiffUtil.ItemCallback<LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem> getDIFF_CALLBACK() {
            return LifeInsurancePortfolioPreviewAdapter.DIFF_CALLBACK;
        }
    }
}
