package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailAdvantagesBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailAssetsBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailBranchSelectorBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailComponentsBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailCostsComparisonBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailFeaturesBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailFeesBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailLineSelectorBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailPerformanceBinding;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailSectionHeaderBinding;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "onMultiBranchLineChanged", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "", "onBranchChange", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailAdapter extends ListAdapter<LifeInsuranceBranchDetail.Section, RecyclerView.ViewHolder> {
    private final AppRouter appRouter;
    private final Function1<LifeInsuranceBranch, Unit> onBranchChange;
    private final Function1<LifeInsuranceLine.MultiBranch, Unit> onMultiBranchLineChanged;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final DiffUtil.ItemCallback<LifeInsuranceBranchDetail.Section> DIFF_CALLBACK = new DiffUtil.ItemCallback<LifeInsuranceBranchDetail.Section>() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailAdapter$Companion$DIFF_CALLBACK$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(LifeInsuranceBranchDetail.Section oldItem, LifeInsuranceBranchDetail.Section newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getClass(), newItem.getClass());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(LifeInsuranceBranchDetail.Section oldItem, LifeInsuranceBranchDetail.Section newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LifeInsuranceBranchDetailAdapter(AppRouter appRouter, Function1<? super LifeInsuranceLine.MultiBranch, Unit> onMultiBranchLineChanged, Function1<? super LifeInsuranceBranch, Unit> onBranchChange) {
        super(DIFF_CALLBACK);
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(onMultiBranchLineChanged, "onMultiBranchLineChanged");
        Intrinsics.checkNotNullParameter(onBranchChange, "onBranchChange");
        this.appRouter = appRouter;
        this.onMultiBranchLineChanged = onMultiBranchLineChanged;
        this.onBranchChange = onBranchChange;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        LifeInsuranceBranchDetail.Section item = getItem(position);
        if (item instanceof LifeInsuranceBranchDetail.Section.Advantages) {
            return R.layout.entry_life_insurance_branch_detail_advantages;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.Features) {
            return R.layout.entry_life_insurance_branch_detail_features;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.BranchSelector) {
            return R.layout.entry_life_insurance_branch_detail_branch_selector;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.MultiBranchLineSelector) {
            return R.layout.entry_life_insurance_branch_detail_line_selector;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.Components) {
            return R.layout.entry_life_insurance_branch_detail_components;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.Fees) {
            return R.layout.entry_life_insurance_branch_detail_fees;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.Assets) {
            return R.layout.entry_life_insurance_branch_detail_assets;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.SectionHeader) {
            return R.layout.entry_life_insurance_branch_detail_section_header;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.Performance) {
            return R.layout.entry_life_insurance_branch_detail_performance;
        }
        if (item instanceof LifeInsuranceBranchDetail.Section.CostsComparison) {
            return R.layout.entry_life_insurance_branch_detail_costs_comparison;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == R.layout.entry_life_insurance_branch_detail_advantages) {
            EntryLifeInsuranceBranchDetailAdvantagesBinding inflate = EntryLifeInsuranceBranchDetailAdvantagesBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new LifeInsuranceBranchDetailAdvantagesViewHolder(inflate, new Function0() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreateViewHolder$lambda$0;
                    onCreateViewHolder$lambda$0 = LifeInsuranceBranchDetailAdapter.onCreateViewHolder$lambda$0(LifeInsuranceBranchDetailAdapter.this, parent);
                    return onCreateViewHolder$lambda$0;
                }
            });
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_features) {
            EntryLifeInsuranceBranchDetailFeaturesBinding inflate2 = EntryLifeInsuranceBranchDetailFeaturesBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new LifeInsuranceBranchDetailFeaturesViewHolder(inflate2);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_branch_selector) {
            EntryLifeInsuranceBranchDetailBranchSelectorBinding inflate3 = EntryLifeInsuranceBranchDetailBranchSelectorBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new LifeInsuranceBranchDetailSelectorViewHolder(inflate3, this.onBranchChange);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_line_selector) {
            EntryLifeInsuranceBranchDetailLineSelectorBinding inflate4 = EntryLifeInsuranceBranchDetailLineSelectorBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            return new LifeInsuranceBranchDetailLineSelectorViewHolder(inflate4, this.onMultiBranchLineChanged);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_components) {
            EntryLifeInsuranceBranchDetailComponentsBinding inflate5 = EntryLifeInsuranceBranchDetailComponentsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
            return new LifeInsuranceBranchDetailComponentsViewHolder(inflate5);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_fees) {
            EntryLifeInsuranceBranchDetailFeesBinding inflate6 = EntryLifeInsuranceBranchDetailFeesBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)");
            return new LifeInsuranceBranchDetailFeesViewHolder(inflate6);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_assets) {
            EntryLifeInsuranceBranchDetailAssetsBinding inflate7 = EntryLifeInsuranceBranchDetailAssetsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)");
            return new LifeInsuranceBranchDetailAssetsViewHolder(inflate7);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_section_header) {
            EntryLifeInsuranceBranchDetailSectionHeaderBinding inflate8 = EntryLifeInsuranceBranchDetailSectionHeaderBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)");
            return new LifeInsuranceBranchDetailSectionHeaderViewHolder(inflate8);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_performance) {
            EntryLifeInsuranceBranchDetailPerformanceBinding inflate9 = EntryLifeInsuranceBranchDetailPerformanceBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate9, "inflate(...)");
            return new LifeInsuranceBranchDetailPerformanceViewHolder(inflate9);
        }
        if (viewType == R.layout.entry_life_insurance_branch_detail_costs_comparison) {
            EntryLifeInsuranceBranchDetailCostsComparisonBinding inflate10 = EntryLifeInsuranceBranchDetailCostsComparisonBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate10, "inflate(...)");
            return new LifeInsuranceBranchDetailCostsComparisonViewHolder(inflate10);
        }
        throw new IllegalArgumentException("ViewHolder with viewType " + viewType + " is not supported");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateViewHolder$lambda$0(LifeInsuranceBranchDetailAdapter lifeInsuranceBranchDetailAdapter, ViewGroup viewGroup) {
        AppRouter.navigateTo$default(lifeInsuranceBranchDetailAdapter.appRouter, viewGroup.getContext(), new AppRoute.ModalRouteLifeInsuranceStories(false, false, 1, null), false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof LifeInsuranceBranchDetailAdvantagesViewHolder) {
            return;
        }
        if (holder instanceof LifeInsuranceBranchDetailFeaturesViewHolder) {
            LifeInsuranceBranchDetail.Section item = getItem(position);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Features");
            ((LifeInsuranceBranchDetailFeaturesViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.Features) item);
            return;
        }
        if (holder instanceof LifeInsuranceBranchDetailLineSelectorViewHolder) {
            LifeInsuranceBranchDetail.Section item2 = getItem(position);
            Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.MultiBranchLineSelector");
            ((LifeInsuranceBranchDetailLineSelectorViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.MultiBranchLineSelector) item2);
            return;
        }
        if (holder instanceof LifeInsuranceBranchDetailComponentsViewHolder) {
            LifeInsuranceBranchDetail.Section item3 = getItem(position);
            Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Components");
            ((LifeInsuranceBranchDetailComponentsViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.Components) item3);
            return;
        }
        if (holder instanceof LifeInsuranceBranchDetailFeesViewHolder) {
            LifeInsuranceBranchDetail.Section item4 = getItem(position);
            Intrinsics.checkNotNull(item4, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Fees");
            ((LifeInsuranceBranchDetailFeesViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.Fees) item4);
            return;
        }
        if (holder instanceof LifeInsuranceBranchDetailAssetsViewHolder) {
            LifeInsuranceBranchDetail.Section item5 = getItem(position);
            Intrinsics.checkNotNull(item5, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Assets");
            ((LifeInsuranceBranchDetailAssetsViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.Assets) item5);
            return;
        }
        if (holder instanceof LifeInsuranceBranchDetailSectionHeaderViewHolder) {
            LifeInsuranceBranchDetail.Section item6 = getItem(position);
            Intrinsics.checkNotNull(item6, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.SectionHeader");
            ((LifeInsuranceBranchDetailSectionHeaderViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.SectionHeader) item6);
        } else if (holder instanceof LifeInsuranceBranchDetailPerformanceViewHolder) {
            LifeInsuranceBranchDetail.Section item7 = getItem(position);
            Intrinsics.checkNotNull(item7, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.Performance");
            ((LifeInsuranceBranchDetailPerformanceViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.Performance) item7);
        } else if (holder instanceof LifeInsuranceBranchDetailCostsComparisonViewHolder) {
            LifeInsuranceBranchDetail.Section item8 = getItem(position);
            Intrinsics.checkNotNull(item8, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail.Section.CostsComparison");
            ((LifeInsuranceBranchDetailCostsComparisonViewHolder) holder).bind((LifeInsuranceBranchDetail.Section.CostsComparison) item8);
        }
    }

    /* compiled from: LifeInsuranceBranchDetailAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailAdapter$Companion;", "", "<init>", "()V", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DiffUtil.ItemCallback<LifeInsuranceBranchDetail.Section> getDIFF_CALLBACK() {
            return LifeInsuranceBranchDetailAdapter.DIFF_CALLBACK;
        }
    }
}
