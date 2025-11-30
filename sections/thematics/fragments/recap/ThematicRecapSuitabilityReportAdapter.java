package com.moneyfarm.sections.thematics.fragments.recap;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntrySuitabilityReportConfirmationCardBinding;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicRecapSuitabilityReportAdapter.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B=\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicRecapSuitabilityReportAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onRetry", "Lkotlin/Function0;", "", "onDownload", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/recommendations/PortfolioRecommendationsExAnteSuitabilityReportEntity;", "onCheckboxChange", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "differ", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "kotlin.jvm.PlatformType", "value", "state", "getState", "()Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "setState", "(Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", "position", "ViewHolder", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicRecapSuitabilityReportAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final AsyncListDiffer<SuitabilityReportState> differ;
    private final Function1<Boolean, Unit> onCheckboxChange;
    private final Function1<PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> onDownload;
    private final Function0<Unit> onRetry;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final DiffUtil.ItemCallback<SuitabilityReportState> DIFF_CALLBACK = new DiffUtil.ItemCallback<SuitabilityReportState>() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicRecapSuitabilityReportAdapter$Companion$DIFF_CALLBACK$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(SuitabilityReportState oldItem, SuitabilityReportState newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(SuitabilityReportState oldItem, SuitabilityReportState newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public ThematicRecapSuitabilityReportAdapter(Function0<Unit> onRetry, Function1<? super PortfolioRecommendationsExAnteSuitabilityReportEntity, Unit> onDownload, Function1<? super Boolean, Unit> onCheckboxChange) {
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Intrinsics.checkNotNullParameter(onDownload, "onDownload");
        Intrinsics.checkNotNullParameter(onCheckboxChange, "onCheckboxChange");
        this.onRetry = onRetry;
        this.onDownload = onDownload;
        this.onCheckboxChange = onCheckboxChange;
        this.differ = new AsyncListDiffer<>(this, DIFF_CALLBACK);
    }

    public final SuitabilityReportState getState() {
        List<SuitabilityReportState> currentList = this.differ.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        return (SuitabilityReportState) CollectionsKt.firstOrNull((List) currentList);
    }

    public final void setState(SuitabilityReportState suitabilityReportState) {
        List<SuitabilityReportState> emptyList;
        AsyncListDiffer<SuitabilityReportState> asyncListDiffer = this.differ;
        if (suitabilityReportState == null || (emptyList = CollectionsKt.listOf(suitabilityReportState)) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        asyncListDiffer.submitList(emptyList);
    }

    /* compiled from: ThematicRecapSuitabilityReportAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicRecapSuitabilityReportAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntrySuitabilityReportConfirmationCardBinding;", "<init>", "(Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicRecapSuitabilityReportAdapter;Lcom/moneyfarm/databinding/EntrySuitabilityReportConfirmationCardBinding;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntrySuitabilityReportConfirmationCardBinding;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    private final class ViewHolder extends RecyclerView.ViewHolder {
        private final EntrySuitabilityReportConfirmationCardBinding binding;
        final /* synthetic */ ThematicRecapSuitabilityReportAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ThematicRecapSuitabilityReportAdapter thematicRecapSuitabilityReportAdapter, EntrySuitabilityReportConfirmationCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = thematicRecapSuitabilityReportAdapter;
            this.binding = binding;
            ConstraintLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            isNotAttached.setupMargins(root, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        }

        public final EntrySuitabilityReportConfirmationCardBinding getBinding() {
            return this.binding;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        EntrySuitabilityReportConfirmationCardBinding inflate = EntrySuitabilityReportConfirmationCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.differ.getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<SuitabilityReportState> currentList = this.differ.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        ((SuitabilityReportState) CollectionsKt.first((List) currentList)).applyToUi(((ViewHolder) holder).getBinding(), this.onRetry, this.onDownload, this.onCheckboxChange);
    }

    /* compiled from: ThematicRecapSuitabilityReportAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicRecapSuitabilityReportAdapter$Companion;", "", "<init>", "()V", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportState;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DiffUtil.ItemCallback<SuitabilityReportState> getDIFF_CALLBACK() {
            return ThematicRecapSuitabilityReportAdapter.DIFF_CALLBACK;
        }
    }
}
