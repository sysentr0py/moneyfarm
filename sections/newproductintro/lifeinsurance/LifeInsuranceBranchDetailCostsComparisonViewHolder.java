package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailCostsComparisonBinding;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailCostsComparisonViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailCostsComparisonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailCostsComparisonBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailCostsComparisonBinding;)V", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$CostsComparison;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailCostsComparisonViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceBranchDetailCostsComparisonBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceBranchDetailCostsComparisonViewHolder(EntryLifeInsuranceBranchDetailCostsComparisonBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        binding.illustration.setImageResource(R.drawable.infographic_sicura_by_pometeia);
        binding.footerLabel.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13792xb5d3693a(), new MfSParam[0]));
    }

    public final void bind(LifeInsuranceBranchDetail.Section.CostsComparison data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.title.getRoot().setText(data.getTitle());
        this.binding.description.setText(data.getDescription());
    }
}
