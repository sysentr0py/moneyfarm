package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalContactUsBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.InfoSmallCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceProposalContactUsViewHolder.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsuranceProposalContactUsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalContactUsBinding;", "onContactUsClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalContactUsBinding;Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceProposalContactUsViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceProposalContactUsViewHolder(EntryLifeInsuranceProposalContactUsBinding binding, final Function0<Unit> onContactUsClick) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onContactUsClick, "onContactUsClick");
        InfoSmallCard root = binding.getRoot();
        root.setIllustration(R.drawable.ic_signpost_advisor);
        root.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17928getWizardComponentPortfolioPreviewSupportContactUsTitleJxLJQgU(), new MfSParam[0]));
        root.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17927x888bf017(), new MfSParam[0]));
        InfoSmallCard.setLinkCTA$default(root, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17926getWizardComponentPortfolioPreviewSupportContactUsCtaJxLJQgU(), new MfSParam[0]), null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsuranceProposalContactUsViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        }, 6, null);
    }
}
