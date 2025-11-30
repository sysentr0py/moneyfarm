package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailBranchSelectorBinding;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.tab.TabView;
import com.moneyfarm.ui.tab.TabViewStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailSelectorViewHolder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailBranchSelectorBinding;", "onBranchChange", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailBranchSelectorBinding;Lkotlin/jvm/functions/Function1;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailSelectorViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceBranchDetailSelectorViewHolder(EntryLifeInsuranceBranchDetailBranchSelectorBinding binding, Function1<? super LifeInsuranceBranch, Unit> onBranchChange) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onBranchChange, "onBranchChange");
        TabView root = binding.getRoot();
        root.setStyle(TabViewStyle.Chart);
        LifeInsuranceBranchDetail.Companion companion = LifeInsuranceBranchDetail.INSTANCE;
        Intrinsics.checkNotNull(root);
        companion.setupSegmentView(root, onBranchChange);
    }
}
