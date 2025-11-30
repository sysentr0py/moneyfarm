package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.router.AppRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPlanIntent.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect;", "", "AppNavigation", "NavigateToUpdatePeriod", "NavigateSeeMore", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect$AppNavigation;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect$NavigateSeeMore;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect$NavigateToUpdatePeriod;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface RecurringPlanEffect {

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect$AppNavigation;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect;", "route", "Lcom/moneyfarm/router/AppRoute;", "<init>", "(Lcom/moneyfarm/router/AppRoute;)V", "getRoute", "()Lcom/moneyfarm/router/AppRoute;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class AppNavigation implements RecurringPlanEffect {
        public static final int $stable = 8;
        private final AppRoute route;

        public static /* synthetic */ AppNavigation copy$default(AppNavigation appNavigation, AppRoute appRoute, int i, Object obj) {
            if ((i & 1) != 0) {
                appRoute = appNavigation.route;
            }
            return appNavigation.copy(appRoute);
        }

        /* renamed from: component1, reason: from getter */
        public final AppRoute getRoute() {
            return this.route;
        }

        public final AppNavigation copy(AppRoute route) {
            Intrinsics.checkNotNullParameter(route, "route");
            return new AppNavigation(route);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppNavigation) && Intrinsics.areEqual(this.route, ((AppNavigation) other).route);
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        public String toString() {
            return "AppNavigation(route=" + this.route + ")";
        }

        public AppNavigation(AppRoute route) {
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
        }

        public final AppRoute getRoute() {
            return this.route;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect$NavigateToUpdatePeriod;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect;", "portfolioId", "", "dayOfMonth", "", "<init>", "(Ljava/lang/String;I)V", "getPortfolioId", "()Ljava/lang/String;", "getDayOfMonth", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateToUpdatePeriod implements RecurringPlanEffect {
        public static final int $stable = 0;
        private final int dayOfMonth;
        private final String portfolioId;

        public static /* synthetic */ NavigateToUpdatePeriod copy$default(NavigateToUpdatePeriod navigateToUpdatePeriod, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = navigateToUpdatePeriod.portfolioId;
            }
            if ((i2 & 2) != 0) {
                i = navigateToUpdatePeriod.dayOfMonth;
            }
            return navigateToUpdatePeriod.copy(str, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getDayOfMonth() {
            return this.dayOfMonth;
        }

        public final NavigateToUpdatePeriod copy(String portfolioId, int dayOfMonth) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new NavigateToUpdatePeriod(portfolioId, dayOfMonth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToUpdatePeriod)) {
                return false;
            }
            NavigateToUpdatePeriod navigateToUpdatePeriod = (NavigateToUpdatePeriod) other;
            return Intrinsics.areEqual(this.portfolioId, navigateToUpdatePeriod.portfolioId) && this.dayOfMonth == navigateToUpdatePeriod.dayOfMonth;
        }

        public int hashCode() {
            return (this.portfolioId.hashCode() * 31) + Integer.hashCode(this.dayOfMonth);
        }

        public String toString() {
            return "NavigateToUpdatePeriod(portfolioId=" + this.portfolioId + ", dayOfMonth=" + this.dayOfMonth + ")";
        }

        public NavigateToUpdatePeriod(String portfolioId, int i) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
            this.dayOfMonth = i;
        }

        public final int getDayOfMonth() {
            return this.dayOfMonth;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: RecurringPlanIntent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect$NavigateSeeMore;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanEffect;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class NavigateSeeMore implements RecurringPlanEffect {
        public static final int $stable = 0;
        private final String portfolioId;

        public static /* synthetic */ NavigateSeeMore copy$default(NavigateSeeMore navigateSeeMore, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = navigateSeeMore.portfolioId;
            }
            return navigateSeeMore.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final NavigateSeeMore copy(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new NavigateSeeMore(portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateSeeMore) && Intrinsics.areEqual(this.portfolioId, ((NavigateSeeMore) other).portfolioId);
        }

        public int hashCode() {
            return this.portfolioId.hashCode();
        }

        public String toString() {
            return "NavigateSeeMore(portfolioId=" + this.portfolioId + ")";
        }

        public NavigateSeeMore(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }
}
