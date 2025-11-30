package com.moneyfarm.sections.portfolio.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCashViewHolderModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioCashViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "tradeableCash", "Ljava/math/BigDecimal;", "ctaAction", "Landroid/view/View$OnClickListener;", "isPrivateModeEnabled", "", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Ljava/math/BigDecimal;Landroid/view/View$OnClickListener;ZLcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getTradeableCash", "()Ljava/math/BigDecimal;", "getCtaAction", "()Landroid/view/View$OnClickListener;", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioCashViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final View.OnClickListener ctaAction;
    private final boolean isPrivateModeEnabled;
    private final BigDecimal tradeableCash;

    public /* synthetic */ PortfolioCashViewHolderModel(BigDecimal bigDecimal, View.OnClickListener onClickListener, boolean z, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bigDecimal, (i & 2) != 0 ? null : onClickListener, (i & 4) != 0 ? false : z, viewHolderState);
    }

    public final View.OnClickListener getCtaAction() {
        return this.ctaAction;
    }

    public final BigDecimal getTradeableCash() {
        return this.tradeableCash;
    }

    /* renamed from: isPrivateModeEnabled, reason: from getter */
    public final boolean getIsPrivateModeEnabled() {
        return this.isPrivateModeEnabled;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCashViewHolderModel(BigDecimal bigDecimal, View.OnClickListener onClickListener, boolean z, ViewHolderState state) {
        super(state, AbsPortfolioViewHolderModel.Weight.Cash, "portfolio-cash", PortfolioDetailCardType.Cash, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15538getPortfolioCashTitleJxLJQgU(), new MfSParam[0]), null, null);
        Intrinsics.checkNotNullParameter(state, "state");
        this.tradeableCash = bigDecimal;
        this.ctaAction = onClickListener;
        this.isPrivateModeEnabled = z;
    }
}
