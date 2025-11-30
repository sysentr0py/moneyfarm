package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.ScreenPortfolioPreviewSippIllustrationContentBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewSippIllustrationContent.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2'\b\u0002\u0010\n\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewSippIllustrationContent;", "", "<init>", "()V", "select", "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewSippIllustrationContentBinding;", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "callback", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState$SippIllustration;", "Lkotlin/ParameterName;", "name", "sippIllustration", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewSippIllustrationContent {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void select$default(PortfolioPreviewSippIllustrationContent portfolioPreviewSippIllustrationContent, ScreenPortfolioPreviewSippIllustrationContentBinding screenPortfolioPreviewSippIllustrationContentBinding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        portfolioPreviewSippIllustrationContent.select(screenPortfolioPreviewSippIllustrationContentBinding, portfolioPreviewState, function1);
    }

    public final void select(ScreenPortfolioPreviewSippIllustrationContentBinding binding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function1<? super VMPortfolioPreview.PortfolioPreviewState.SippIllustration, Unit> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        LinearLayout linearLayout = root;
        VMPortfolioPreview.PortfolioPreviewState.SippIllustration sippIllustration = portfolioPreviewState.getSippIllustration();
        if (sippIllustration != null) {
            binding.sippPotentialOutcomesContribution.sippIllustrationInfoValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, sippIllustration.getRealContributionsToDate(), false, null, 4, null));
            binding.sippPotentialOutcomesContribution.sippIllustrationInfoLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17921xc6740b5b(), new MfSParam[0]));
            binding.sippPotentialOutcomesPensionWorth.sippIllustrationInfoValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, sippIllustration.getPensionWorth(), false, null, 4, null));
            binding.sippPotentialOutcomesPensionWorth.sippIllustrationInfoLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17923x17ec5673(), new MfSParam[0]));
            binding.sippPotentialOutcomesTaxFree.sippIllustrationInfoValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, sippIllustration.getTaxFree(), false, null, 4, null));
            binding.sippPotentialOutcomesTaxFree.sippIllustrationInfoLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17924x3a9af350(), new MfSParam[0]));
            binding.sippPotentialOutcomesAnnuityIncome.sippIllustrationInfoValue.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, sippIllustration.getAnnuityIncomeWithPCLS(), false, null, 4, null));
            binding.sippPotentialOutcomesAnnuityIncome.sippIllustrationInfoLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17920xaff3bc1c(), new MfSParam[0]));
            z = true;
        } else {
            z = false;
        }
        linearLayout.setVisibility(z ? 0 : 8);
        if (callback != null) {
            callback.invoke(portfolioPreviewState.getSippIllustration());
        }
    }
}
