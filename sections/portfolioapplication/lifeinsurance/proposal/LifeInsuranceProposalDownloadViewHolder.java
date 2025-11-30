package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryLifeInsuranceProposalDownloadBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceProposalDownloadViewHolder.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsuranceProposalDownloadViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalDownloadBinding;", "onDownloadRecommendation", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceProposalDownloadBinding;Lkotlin/jvm/functions/Function0;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceProposalDownloadViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final Function0<Unit> onDownloadRecommendation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceProposalDownloadViewHolder(EntryLifeInsuranceProposalDownloadBinding binding, Function0<Unit> onDownloadRecommendation) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onDownloadRecommendation, "onDownloadRecommendation");
        this.onDownloadRecommendation = onDownloadRecommendation;
        binding.title.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14241xb3a910b2(), new MfSParam[0]));
        binding.description.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14240x543ad756(), new MfSParam[0]));
        ImageView icon = binding.icon;
        Intrinsics.checkNotNullExpressionValue(icon, "icon");
        DSExtensionsKt.setUniconsIconAndHideIfEmpty$default(icon, HugeIcons.INSTANCE.getIcon("download-square-02"), 20, 0, R.color.InterfaceNeutralStrong, 4, null);
        binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsuranceProposalDownloadViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LifeInsuranceProposalDownloadViewHolder.this.onDownloadRecommendation.invoke();
            }
        });
        binding.getRoot().setClipToOutline(true);
    }
}
