package com.moneyfarm.sections.thematics;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.RouteById;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRoute.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "actionId", "", "<init>", "(I)V", "ThemesSelector", "PortfoliosSelector", "PortfolioAmount", "PortfolioRecap", "PortfolioRecapBreakdown", "PortfolioRecapExpected", "PortfolioRecapPastPerf", "PortfolioConfirm", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioAmount;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioConfirm;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecap;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecapBreakdown;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecapExpected;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecapPastPerf;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfoliosSelector;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute$ThemesSelector;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class ThematicsRoute extends RouteById {
    public static final int $stable = 0;

    public /* synthetic */ ThematicsRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private ThematicsRoute(int i) {
        super(i);
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$ThemesSelector;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ThemesSelector extends ThematicsRoute {
        public static final int $stable = 0;
        public static final String PORTFOLIO_ID = "portfolio_id";
        private final String portfolioId;

        /* JADX WARN: Multi-variable type inference failed */
        public ThemesSelector() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ThemesSelector copy$default(ThemesSelector themesSelector, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = themesSelector.portfolioId;
            }
            return themesSelector.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final ThemesSelector copy(String portfolioId) {
            return new ThemesSelector(portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThemesSelector) && Intrinsics.areEqual(this.portfolioId, ((ThemesSelector) other).portfolioId);
        }

        public int hashCode() {
            String str = this.portfolioId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ThemesSelector(portfolioId=" + this.portfolioId + ")";
        }

        public ThemesSelector(String str) {
            super(R.id.thematicsThemeSelector, null);
            this.portfolioId = str;
        }

        public /* synthetic */ ThemesSelector(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("portfolio_id", this.portfolioId));
        }
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfoliosSelector;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PortfoliosSelector extends ThematicsRoute {
        public static final int $stable = 0;
        public static final String PORTFOLIO_ID = "portfolio_id";
        private final String portfolioId;

        /* JADX WARN: Multi-variable type inference failed */
        public PortfoliosSelector() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ PortfoliosSelector copy$default(PortfoliosSelector portfoliosSelector, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = portfoliosSelector.portfolioId;
            }
            return portfoliosSelector.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final PortfoliosSelector copy(String portfolioId) {
            return new PortfoliosSelector(portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PortfoliosSelector) && Intrinsics.areEqual(this.portfolioId, ((PortfoliosSelector) other).portfolioId);
        }

        public int hashCode() {
            String str = this.portfolioId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "PortfoliosSelector(portfolioId=" + this.portfolioId + ")";
        }

        public PortfoliosSelector(String str) {
            super(R.id.action_thematics_themes_to_portfolios, null);
            this.portfolioId = str;
        }

        public /* synthetic */ PortfoliosSelector(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("portfolio_id", this.portfolioId));
        }
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioAmount;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioAmount extends ThematicsRoute {
        public static final int $stable = 0;
        public static final PortfolioAmount INSTANCE = new PortfolioAmount();

        private PortfolioAmount() {
            super(R.id.action_thematics_portfolios_to_amount, null);
        }
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecap;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioRecap extends ThematicsRoute {
        public static final int $stable = 0;
        public static final PortfolioRecap INSTANCE = new PortfolioRecap();

        private PortfolioRecap() {
            super(R.id.action_thematics_amount_to_recap, null);
        }
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecapBreakdown;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioRecapBreakdown extends ThematicsRoute {
        public static final int $stable = 0;
        public static final PortfolioRecapBreakdown INSTANCE = new PortfolioRecapBreakdown();

        private PortfolioRecapBreakdown() {
            super(R.id.action_thematics_breakdown_detail, null);
        }
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecapExpected;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioRecapExpected extends ThematicsRoute {
        public static final int $stable = 0;
        public static final PortfolioRecapExpected INSTANCE = new PortfolioRecapExpected();

        private PortfolioRecapExpected() {
            super(R.id.action_thematics_expected_details, null);
        }
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioRecapPastPerf;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioRecapPastPerf extends ThematicsRoute {
        public static final int $stable = 0;
        public static final PortfolioRecapPastPerf INSTANCE = new PortfolioRecapPastPerf();

        private PortfolioRecapPastPerf() {
            super(R.id.action_thematics_past_perf_details, null);
        }
    }

    /* compiled from: ThematicsRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThematicsRoute$PortfolioConfirm;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioConfirm extends ThematicsRoute {
        public static final int $stable = 0;
        public static final PortfolioConfirm INSTANCE = new PortfolioConfirm();

        private PortfolioConfirm() {
            super(R.id.action_thematics_recap_to_confirm, null);
        }
    }
}
