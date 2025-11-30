package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalDetailsBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsEntryBinding;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import com.moneyfarm.ui.TagView;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceProposalDetailsViewHolder.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsuranceProposalDetailsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalDetailsBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalDetailsBinding;)V", "layoutInflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "bind", "", "item", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details;", "bind-YUEVxJA", "([Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceProposalDetailsViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceProposalDetailsBinding binding;
    private final LayoutInflater layoutInflater;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceProposalDetailsViewHolder(EntryLifeInsuranceProposalDetailsBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.layoutInflater = LayoutInflater.from(binding.getRoot().getContext());
    }

    /* renamed from: bind-YUEVxJA, reason: not valid java name */
    public final void m20571bindYUEVxJA(LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Details.Entry[] item) {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        this.binding.getRoot().removeAllViews();
        for (LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Details.Entry entry : item) {
            ScreenPortfolioPreviewDetailsEntryBinding inflate = ScreenPortfolioPreviewDetailsEntryBinding.inflate(this.layoutInflater, this.binding.getRoot(), false);
            TagView tagView = inflate.detailsEntryTag;
            Intrinsics.checkNotNull(tagView);
            TagView tagView2 = tagView;
            LifeInsurancePortfolioPreviewViewModel.UiModel.ListItem.Details.Entry.Tag tag = entry.getTag();
            if (tag != null) {
                tagView.setStyle(tag.getStyle());
                tagView.setText(tag.getLabel());
                z = true;
            } else {
                z = false;
            }
            tagView2.setVisibility(z ? 0 : 8);
            inflate.detailsEntryTitle.setText(entry.getTitle());
            inflate.detailsEntryText.setText(entry.getDescription());
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNull(root);
            LinearLayout linearLayout = root;
            isNotAttached.setPaddingRes$default(linearLayout, null, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), 5, null);
            this.binding.getRoot().addView(linearLayout);
        }
    }
}
