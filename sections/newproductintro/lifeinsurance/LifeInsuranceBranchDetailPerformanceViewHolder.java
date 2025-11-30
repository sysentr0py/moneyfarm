package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailPerformanceBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailPerformanceViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailPerformanceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailPerformanceBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailPerformanceBinding;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailPerformanceBinding;", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Performance;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailPerformanceViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceBranchDetailPerformanceBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceBranchDetailPerformanceViewHolder(EntryLifeInsuranceBranchDetailPerformanceBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final EntryLifeInsuranceBranchDetailPerformanceBinding getBinding() {
        return this.binding;
    }

    public final void bind(LifeInsuranceBranchDetail.Section.Performance data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.textViewTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16254getProductDetailLifeInsuranceBranchesPerformanceTitleJxLJQgU(), new MfSParam[0]));
        this.binding.textViewLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16253getProductDetailLifeInsuranceBranchesPerformanceBestYearJxLJQgU(), new MfSParam[0]));
        this.binding.textViewValue.setText(MfStringUtils.INSTANCE.formatPerformance(data.getBestYear()));
        this.binding.textViewFooter.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16255x68be6332(), new MfSParam(MfSParam.Key.Performance.INSTANCE, MfStringUtils.INSTANCE.formatPerformance(data.getWorstYear()))));
        this.binding.fakePerformanceChart.setImageResource(data.getFakeGraphRes());
    }
}
