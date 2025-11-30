package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioKeyPillarsViewHolderModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioKeyPillarsViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "portfolioId", "", "productId", "uiModel", "Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;)V", "getPortfolioId", "()Ljava/lang/String;", "getProductId", "getUiModel", "()Lcom/moneyfarm/sections/portfolio/models/PortfolioPillarsUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioKeyPillarsViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final String portfolioId;
    private final String productId;
    private final PortfolioPillarsUIModel uiModel;

    public /* synthetic */ PortfolioKeyPillarsViewHolderModel(ViewHolderState viewHolderState, String str, String str2, PortfolioPillarsUIModel portfolioPillarsUIModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : portfolioPillarsUIModel);
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final PortfolioPillarsUIModel getUiModel() {
        return this.uiModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioKeyPillarsViewHolderModel(ViewHolderState state, String str, String str2, PortfolioPillarsUIModel portfolioPillarsUIModel) {
        super(state, AbsPortfolioViewHolderModel.Weight.KeyPillars, "key-pillars", r5, r0, null, null);
        String str3;
        Intrinsics.checkNotNullParameter(state, "state");
        PortfolioDetailCardType portfolioDetailCardType = PortfolioDetailCardType.KeyPillars;
        if (portfolioPillarsUIModel != null) {
            str3 = MfS.INSTANCE.m12700smithersCeaDx_A(portfolioPillarsUIModel.m20344getTitleKeyJxLJQgU(), new MfSParam[0]);
        } else {
            str3 = null;
        }
        this.portfolioId = str;
        this.productId = str2;
        this.uiModel = portfolioPillarsUIModel;
    }
}
