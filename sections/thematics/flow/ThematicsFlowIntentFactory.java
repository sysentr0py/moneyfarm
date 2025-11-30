package com.moneyfarm.sections.thematics.flow;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.mvi.Intent;
import com.moneyfarm.core.mvi.IntentFactory;
import com.moneyfarm.core.mvi.IntentKt;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.thematics.ThematicsRoute;
import com.moneyfarm.sections.thematics.flow.ThematicsAction;
import com.salesforce.marketingcloud.UrlHandler;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsFlowIntentFactory.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\u000eH\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0014H\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0016H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0018H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/thematics/flow/ThematicsFlowIntentFactory;", "Lcom/moneyfarm/core/mvi/IntentFactory;", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/thematics/ThematicsRoute;", "<init>", "(Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "buildIntent", "Lcom/moneyfarm/core/mvi/Intent;", UrlHandler.ACTION, "(Lcom/moneyfarm/sections/thematics/flow/ThematicsAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildOverrideStateIntent", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$OverrideState;", "buildShowPastPerfDetailsIntent", "buildShowExpectedDetailsIntent", "buildShowBreakdownDetailsIntent", "buildConfirmRecommendedPortfolioIntent", "buildConfirmAmountIntent", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmAmount;", "buildConfirmPortfolioIntent", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmPortfolio;", "buildConfirmThemesIntent", "Lcom/moneyfarm/sections/thematics/flow/ThematicsAction$ConfirmThemes;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsFlowIntentFactory implements IntentFactory<ThematicsAction, ThematicState> {
    public static final int $stable = 8;
    private final NavigationFlow<ThematicsRoute> navigationFlow;

    public ThematicsFlowIntentFactory(NavigationFlow<ThematicsRoute> navigationFlow) {
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        this.navigationFlow = navigationFlow;
    }

    @Override // com.moneyfarm.core.mvi.IntentFactory
    public Object buildIntent(ThematicsAction thematicsAction, Continuation<? super Intent<ThematicState>> continuation) {
        if (thematicsAction instanceof ThematicsAction.ConfirmAmount) {
            return buildConfirmAmountIntent((ThematicsAction.ConfirmAmount) thematicsAction);
        }
        if (thematicsAction instanceof ThematicsAction.ConfirmPortfolio) {
            return buildConfirmPortfolioIntent((ThematicsAction.ConfirmPortfolio) thematicsAction);
        }
        if (Intrinsics.areEqual(thematicsAction, ThematicsAction.ConfirmRecommendedPortfolio.INSTANCE)) {
            return buildConfirmRecommendedPortfolioIntent();
        }
        if (thematicsAction instanceof ThematicsAction.ConfirmThemes) {
            return buildConfirmThemesIntent((ThematicsAction.ConfirmThemes) thematicsAction);
        }
        if (Intrinsics.areEqual(thematicsAction, ThematicsAction.ShowBreakdownDetails.INSTANCE)) {
            return buildShowBreakdownDetailsIntent();
        }
        if (Intrinsics.areEqual(thematicsAction, ThematicsAction.ShowExpectedDetails.INSTANCE)) {
            return buildShowExpectedDetailsIntent();
        }
        if (thematicsAction instanceof ThematicsAction.OverrideState) {
            return buildOverrideStateIntent((ThematicsAction.OverrideState) thematicsAction);
        }
        if (Intrinsics.areEqual(thematicsAction, ThematicsAction.ShowPastPerfDetails.INSTANCE)) {
            return buildShowPastPerfDetailsIntent();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final Intent<ThematicState> buildOverrideStateIntent(ThematicsAction.OverrideState action) {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildOverrideStateIntent$1(action, null));
    }

    private final Intent<ThematicState> buildShowPastPerfDetailsIntent() {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildShowPastPerfDetailsIntent$1(this, null));
    }

    private final Intent<ThematicState> buildShowExpectedDetailsIntent() {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildShowExpectedDetailsIntent$1(this, null));
    }

    private final Intent<ThematicState> buildShowBreakdownDetailsIntent() {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildShowBreakdownDetailsIntent$1(this, null));
    }

    private final Intent<ThematicState> buildConfirmRecommendedPortfolioIntent() {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildConfirmRecommendedPortfolioIntent$1(this, null));
    }

    private final Intent<ThematicState> buildConfirmAmountIntent(ThematicsAction.ConfirmAmount action) {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildConfirmAmountIntent$1(this, action, null));
    }

    private final Intent<ThematicState> buildConfirmPortfolioIntent(ThematicsAction.ConfirmPortfolio action) {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildConfirmPortfolioIntent$1(this, action, null));
    }

    private final Intent<ThematicState> buildConfirmThemesIntent(ThematicsAction.ConfirmThemes action) {
        return IntentKt.intent(new ThematicsFlowIntentFactory$buildConfirmThemesIntent$1(this, action, null));
    }
}
