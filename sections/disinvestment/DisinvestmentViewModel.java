package com.moneyfarm.sections.disinvestment;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.disinvestment.models.Reason;
import com.moneyfarm.sections.disinvestment.tracking.DisinvestmentTracking;
import com.salesforce.marketingcloud.UrlHandler;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DisinvestmentViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/disinvestment/DisinvestmentViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "portfolioId", "", "getPortfolioId$annotations", "()V", "getPortfolioId", "()Ljava/lang/String;", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "getInvestmentStyle$annotations", "getInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "reason", "Lcom/moneyfarm/sections/disinvestment/models/Reason;", "getReason$annotations", "getReason", "()Lcom/moneyfarm/sections/disinvestment/models/Reason;", "onReasonSelected", "", "context", "Landroid/content/Context;", "onContactUs", "trackAction", UrlHandler.ACTION, "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DisinvestmentViewModel extends ViewModel {
    private static final String PARAM_REASON = "PARAM_REASON";
    private final AppRouter appRouter;
    private final InvestmentStyleEntity investmentStyle;
    private final String portfolioId;
    private final SavedStateHandle savedStateHandle;
    private final Trackers trackers;
    public static final int $stable = 8;

    public static /* synthetic */ void getInvestmentStyle$annotations() {
    }

    public static /* synthetic */ void getPortfolioId$annotations() {
    }

    public static /* synthetic */ void getReason$annotations() {
    }

    public DisinvestmentViewModel(SavedStateHandle savedStateHandle, AppRouter appRouter, Trackers trackers) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.savedStateHandle = savedStateHandle;
        this.appRouter = appRouter;
        this.trackers = trackers;
        Object obj = savedStateHandle.get("PARAM_PORTFOLIO_ID");
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.portfolioId = (String) obj;
        Object obj2 = savedStateHandle.get(DisinvestmentActivity.PARAM_INVESTMENT_STYLE);
        if (obj2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.investmentStyle = (InvestmentStyleEntity) obj2;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final InvestmentStyleEntity getInvestmentStyle() {
        return this.investmentStyle;
    }

    public final Reason getReason() {
        return (Reason) this.savedStateHandle.get(PARAM_REASON);
    }

    public final void onReasonSelected(Context context, Reason reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.savedStateHandle.set(PARAM_REASON, reason);
        trackAction(DisinvestmentTracking.ReasonQuestion.COMPLETED);
        AppRouter.navigateTo$default(this.appRouter, context, new AppRoute.RouteToDisinvestmentPartial(this.portfolioId, reason, "reasonAnswer"), false, 4, null);
    }

    public final void onContactUs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppRouter.navigateTo$default(this.appRouter, context, new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Disinvestment, null, null, false, 14, null), false, 4, null);
    }

    public final void trackAction(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.trackers.trackEvent(new TrackableEvent.WizardEventAction(new WizardEvent(action, DisinvestmentTracking.CATEGORY, action, (Map) null, 8, (DefaultConstructorMarker) null)));
    }
}
