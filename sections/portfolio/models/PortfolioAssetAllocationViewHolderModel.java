package com.moneyfarm.sections.portfolio.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioAssetAllocationViewHolderModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioAssetAllocationViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "moreButtonLabel", "", "moreButtonCallback", "Landroid/view/View$OnClickListener;", "isPrivateModeEnabled", "", "portfolioComposition", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "investmentStyleEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocationEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Landroid/view/View$OnClickListener;ZLcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;)V", "getMoreButtonLabel", "()Ljava/lang/String;", "getMoreButtonCallback", "()Landroid/view/View$OnClickListener;", "()Z", "getPortfolioComposition", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "getInvestmentStyleEntity", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "getInvestmentAllocationEntity", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAssetAllocationViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final InvestmentAllocationEntity investmentAllocationEntity;
    private final InvestmentStyleEntity investmentStyleEntity;
    private final boolean isPrivateModeEnabled;
    private final View.OnClickListener moreButtonCallback;
    private final String moreButtonLabel;
    private final PortfolioCompositionEntity portfolioComposition;

    public /* synthetic */ PortfolioAssetAllocationViewHolderModel(ViewHolderState viewHolderState, String str, View.OnClickListener onClickListener, boolean z, PortfolioCompositionEntity portfolioCompositionEntity, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : onClickListener, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : portfolioCompositionEntity, (i & 32) != 0 ? null : investmentStyleEntity, (i & 64) != 0 ? null : investmentAllocationEntity);
    }

    public final String getMoreButtonLabel() {
        return this.moreButtonLabel;
    }

    public final View.OnClickListener getMoreButtonCallback() {
        return this.moreButtonCallback;
    }

    /* renamed from: isPrivateModeEnabled, reason: from getter */
    public final boolean getIsPrivateModeEnabled() {
        return this.isPrivateModeEnabled;
    }

    public final PortfolioCompositionEntity getPortfolioComposition() {
        return this.portfolioComposition;
    }

    public final InvestmentStyleEntity getInvestmentStyleEntity() {
        return this.investmentStyleEntity;
    }

    public final InvestmentAllocationEntity getInvestmentAllocationEntity() {
        return this.investmentAllocationEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioAssetAllocationViewHolderModel(ViewHolderState state, String str, View.OnClickListener onClickListener, boolean z, PortfolioCompositionEntity portfolioCompositionEntity, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity) {
        super(state, AbsPortfolioViewHolderModel.Weight.AssetAllocation, "portfolio-asset-allocation", PortfolioDetailCardType.AssetAllocation, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14961getPortfolioAssetAllocationTitleJxLJQgU(), new MfSParam[0]), null, null);
        Intrinsics.checkNotNullParameter(state, "state");
        this.moreButtonLabel = str;
        this.moreButtonCallback = onClickListener;
        this.isPrivateModeEnabled = z;
        this.portfolioComposition = portfolioCompositionEntity;
        this.investmentStyleEntity = investmentStyleEntity;
        this.investmentAllocationEntity = investmentAllocationEntity;
    }
}
