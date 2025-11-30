package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailFeaturesBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailFeaturesViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailFeaturesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailFeaturesBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailFeaturesBinding;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailFeaturesBinding;", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$Features;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailFeaturesViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceBranchDetailFeaturesBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceBranchDetailFeaturesViewHolder(EntryLifeInsuranceBranchDetailFeaturesBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        binding.infoFooterMarkdown.setTextStyle(Integer.valueOf(R.style.Body2));
        MarkdownView.setTextColorRes$default(binding.infoFooterMarkdown, Integer.valueOf(R.color.TextParagraphLight), null, 2, null);
    }

    public final EntryLifeInsuranceBranchDetailFeaturesBinding getBinding() {
        return this.binding;
    }

    public final void bind(LifeInsuranceBranchDetail.Section.Features data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.features.setItems(data.getItems());
        MarkdownView infoFooterMarkdown = this.binding.infoFooterMarkdown;
        Intrinsics.checkNotNullExpressionValue(infoFooterMarkdown, "infoFooterMarkdown");
        DSExtensionsKt.setTextAndHideIfEmpty(infoFooterMarkdown, data.getInfoFooterText());
    }
}
