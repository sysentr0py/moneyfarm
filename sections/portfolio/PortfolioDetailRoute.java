package com.moneyfarm.sections.portfolio;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.RouteById;
import com.moneyfarm.router.AppRoute;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDetailRoute.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00062\u00020\u0001:\u0003\u0006\u0007\bB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "id", "", "<init>", "(I)V", "Companion", "PortfolioDetail", "ValueBreakdown", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute$PortfolioDetail;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute$ValueBreakdown;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class PortfolioDetailRoute extends RouteById {
    public static final int $stable = 0;
    public static final String PARAM_ROUTE = "PARAM_ROUTE";

    public /* synthetic */ PortfolioDetailRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private PortfolioDetailRoute(int i) {
        super(i);
    }

    /* compiled from: PortfolioDetailRoute.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute$PortfolioDetail;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute;", "route", "Lcom/moneyfarm/router/AppRoute$RouteToPortfolioDetail;", "<init>", "(Lcom/moneyfarm/router/AppRoute$RouteToPortfolioDetail;)V", "getRoute", "()Lcom/moneyfarm/router/AppRoute$RouteToPortfolioDetail;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PortfolioDetail extends PortfolioDetailRoute {
        public static final int $stable = 0;
        private final AppRoute.RouteToPortfolioDetail route;

        public static /* synthetic */ PortfolioDetail copy$default(PortfolioDetail portfolioDetail, AppRoute.RouteToPortfolioDetail routeToPortfolioDetail, int i, Object obj) {
            if ((i & 1) != 0) {
                routeToPortfolioDetail = portfolioDetail.route;
            }
            return portfolioDetail.copy(routeToPortfolioDetail);
        }

        /* renamed from: component1, reason: from getter */
        public final AppRoute.RouteToPortfolioDetail getRoute() {
            return this.route;
        }

        public final PortfolioDetail copy(AppRoute.RouteToPortfolioDetail route) {
            Intrinsics.checkNotNullParameter(route, "route");
            return new PortfolioDetail(route);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PortfolioDetail) && Intrinsics.areEqual(this.route, ((PortfolioDetail) other).route);
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        public String toString() {
            return "PortfolioDetail(route=" + this.route + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortfolioDetail(AppRoute.RouteToPortfolioDetail route) {
            super(R.id.portfolio_detail, null);
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
        }

        public final AppRoute.RouteToPortfolioDetail getRoute() {
            return this.route;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(PortfolioDetailRoute.PARAM_ROUTE, this.route));
        }
    }

    /* compiled from: PortfolioDetailRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute$ValueBreakdown;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ValueBreakdown extends PortfolioDetailRoute {
        public static final int $stable = 0;
        public static final ValueBreakdown INSTANCE = new ValueBreakdown();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValueBreakdown)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1111865171;
        }

        public String toString() {
            return "ValueBreakdown";
        }

        private ValueBreakdown() {
            super(R.id.portfolio_detail_value_breakdown, null);
        }
    }
}
