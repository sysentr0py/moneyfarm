package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.math.BigDecimal;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioTaxAllowanceViewHolderModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioTaxAllowanceViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "taxSeason", "", "remaining", "Ljava/math/BigDecimal;", "max", "isPrivateModeEnabled", "", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;ZLcom/moneyfarm/ui/viewholder/ViewHolderState;)V", "getPortfolioType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "getTaxSeason", "()Ljava/lang/String;", "getRemaining", "()Ljava/math/BigDecimal;", "getMax", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioTaxAllowanceViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final boolean isPrivateModeEnabled;
    private final BigDecimal max;
    private final PortfolioTypeEntity portfolioType;
    private final BigDecimal remaining;
    private final String taxSeason;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PortfolioTaxAllowanceViewHolderModel(PortfolioTypeEntity portfolioTypeEntity, String str, BigDecimal ZERO, BigDecimal ZERO2, boolean z, ViewHolderState viewHolderState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(portfolioTypeEntity, r2, r3, ZERO2, (i & 16) != 0 ? false : z, viewHolderState);
        String str2 = (i & 2) != 0 ? null : str;
        if ((i & 4) != 0) {
            ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        }
        BigDecimal bigDecimal = ZERO;
        if ((i & 8) != 0) {
            ZERO2 = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        }
    }

    public final PortfolioTypeEntity getPortfolioType() {
        return this.portfolioType;
    }

    public final String getTaxSeason() {
        return this.taxSeason;
    }

    public final BigDecimal getRemaining() {
        return this.remaining;
    }

    public final BigDecimal getMax() {
        return this.max;
    }

    /* renamed from: isPrivateModeEnabled, reason: from getter */
    public final boolean getIsPrivateModeEnabled() {
        return this.isPrivateModeEnabled;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioTaxAllowanceViewHolderModel(PortfolioTypeEntity portfolioType, String str, BigDecimal remaining, BigDecimal max, boolean z, ViewHolderState state) {
        super(state, AbsPortfolioViewHolderModel.Weight.TaxAllowance, "portfolio-tax-allowance", r5, r0.m12700smithersCeaDx_A(r1, new MfSParam(r4, r6), new MfSParam(MfSParam.Key.TaxSeason.INSTANCE, str)), null, null);
        Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
        Intrinsics.checkNotNullParameter(remaining, "remaining");
        Intrinsics.checkNotNullParameter(max, "max");
        Intrinsics.checkNotNullParameter(state, "state");
        PortfolioDetailCardType portfolioDetailCardType = portfolioType == PortfolioTypeEntity.ISA ? PortfolioDetailCardType.IsaAllowance : PortfolioDetailCardType.JisaAllowance;
        MfS.Companion companion = MfS.INSTANCE;
        String m13013getAllowanceCardTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13013getAllowanceCardTitleJxLJQgU();
        MfSParam.Key.Product product = MfSParam.Key.Product.INSTANCE;
        String lowerCase = portfolioType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.portfolioType = portfolioType;
        this.taxSeason = str;
        this.remaining = remaining;
        this.max = max;
        this.isPrivateModeEnabled = z;
    }
}
