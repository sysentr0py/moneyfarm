package com.moneyfarm.sections.activities.trade;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: CorporateActionsInfoSheetFragment.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/CorporateActionsInfoSheetFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionsInfoSheetFragment extends MfBottomSheetFragment {
    public static final int $stable = 8;

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* JADX WARN: Multi-variable type inference failed */
    public CorporateActionsInfoSheetFragment() {
        final CorporateActionsInfoSheetFragment corporateActionsInfoSheetFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = corporateActionsInfoSheetFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    private final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1292228139, true, new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$3;
                onViewCreated$lambda$3 = CorporateActionsInfoSheetFragment.onViewCreated$lambda$3(CorporateActionsInfoSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$3;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(final CorporateActionsInfoSheetFragment corporateActionsInfoSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@2016L448,44@1999L465:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1292228139, i, -1, "com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragment.onViewCreated.<anonymous> (CorporateActionsInfoSheetFragment.kt:44)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -585691595, "CC(remember):CorporateActionsInfoSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(corporateActionsInfoSheetFragment) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$3$lambda$2$lambda$1;
                        onViewCreated$lambda$3$lambda$2$lambda$1 = CorporateActionsInfoSheetFragment.onViewCreated$lambda$3$lambda$2$lambda$1(CorporateActionsInfoSheetFragment.this, view, ((Boolean) obj).booleanValue());
                        return onViewCreated$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CorporateActionsInfoSheetFragmentKt.access$InfoSheetContent((Function1) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3$lambda$2$lambda$1(CorporateActionsInfoSheetFragment corporateActionsInfoSheetFragment, View view, boolean z) {
        corporateActionsInfoSheetFragment.dismissAllowingStateLoss();
        if (z) {
            AppRouter.navigateTo$default(corporateActionsInfoSheetFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Generic, null, AppRoute.ModalRouteContactUs.CALL_REASON_XO, false, 10, null), false, 4, null);
        }
        return Unit.INSTANCE;
    }
}
