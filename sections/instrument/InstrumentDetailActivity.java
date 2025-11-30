package com.moneyfarm.sections.instrument;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.InstrumentDetailActivity;
import com.moneyfarm.sections.instrument.InstrumentDetailScreenAction;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentDetailActivity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\"\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onNewIntent", "intent", "refreshInstrumentDetails", "replaceFragment", InstrumentDetailActivity.ARGS_PARAM_KEY, "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "Companion", "InstrumentDetailFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailActivity extends MfAbsPinActivity {
    private static final String ARGS_PARAM_KEY = "args";
    private static final String REFRESH_INSTRUMENT_DETAILS_KEY = "reload_instrument_details";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: InstrumentDetailActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0002J\u000e\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\nH\u0002J$\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailActivity$Companion;", "", "<init>", "()V", "ARGS_PARAM_KEY", "", "REFRESH_INSTRUMENT_DETAILS_KEY", "toArgs", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "Landroid/content/Intent;", "Landroid/os/Bundle;", "launch", "", "context", "Landroid/content/Context;", "instrumentId", "portfolioId", InstrumentDetailActivity.ARGS_PARAM_KEY, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InstrumentDetailsPageArgs toArgs(Intent intent) {
            Bundle extras = intent.getExtras();
            InstrumentDetailsPageArgs args = extras != null ? toArgs(extras) : null;
            if (args != null) {
                return args;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InstrumentDetailsPageArgs toArgs(Bundle bundle) {
            return (InstrumentDetailsPageArgs) ((Parcelable) BundleCompat.getParcelable(bundle, InstrumentDetailActivity.ARGS_PARAM_KEY, InstrumentDetailsPageArgs.class));
        }

        public final void launch(Context context, String instrumentId, String portfolioId) {
            if (instrumentId == null || instrumentId.length() == 0 || portfolioId == null || portfolioId.length() == 0) {
                return;
            }
            launch(context, new InstrumentDetailsPageArgs.WithPortfolio(instrumentId, portfolioId, false, 4, null));
        }

        public final void launch(Context context, InstrumentDetailsPageArgs args) {
            Intrinsics.checkNotNullParameter(args, "args");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) InstrumentDetailActivity.class).putExtra(InstrumentDetailActivity.ARGS_PARAM_KEY, args));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Companion companion = INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        replaceFragment(companion.toArgs(intent));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (AppRoute.RouteToRecurringOrderDetails.INSTANCE.getResult(requestCode, resultCode, data) != null) {
            refreshInstrumentDetails();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Companion companion = INSTANCE;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        InstrumentDetailsPageArgs args = companion.toArgs(intent2);
        InstrumentDetailsPageArgs args2 = companion.toArgs(intent);
        setIntent(intent);
        if (Intrinsics.areEqual(args, args2)) {
            refreshInstrumentDetails();
        } else {
            replaceFragment(args2);
        }
    }

    private final void refreshInstrumentDetails() {
        getSupportFragmentManager().setFragmentResult(REFRESH_INSTRUMENT_DETAILS_KEY, BundleKt.bundleOf());
    }

    private final void replaceFragment(InstrumentDetailsPageArgs args) {
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, InstrumentDetailFragment.INSTANCE.newInstance(args)).commitAllowingStateLoss();
    }

    /* compiled from: InstrumentDetailActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailActivity$InstrumentDetailFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class InstrumentDetailFragment extends MfAbsFragment {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: InstrumentDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentDetailActivity$InstrumentDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/instrument/InstrumentDetailActivity$InstrumentDetailFragment;", InstrumentDetailActivity.ARGS_PARAM_KEY, "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final InstrumentDetailFragment newInstance(InstrumentDetailsPageArgs args) {
                Intrinsics.checkNotNullParameter(args, "args");
                InstrumentDetailFragment instrumentDetailFragment = new InstrumentDetailFragment();
                instrumentDetailFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(InstrumentDetailActivity.ARGS_PARAM_KEY, args)));
                return instrumentDetailFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.PortfolioInstrument;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Context context = inflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
            composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
            return composeView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(1556724779, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$14;
                    onViewCreated$lambda$14 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14(InstrumentDetailActivity.InstrumentDetailFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$14;
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14(final InstrumentDetailFragment instrumentDetailFragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C123@5110L3858,123@5095L3873:InstrumentDetailActivity.kt#auvev6");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1556724779, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated.<anonymous> (InstrumentDetailActivity.kt:123)");
                }
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-426642129, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onViewCreated$lambda$14$lambda$13;
                        onViewCreated$lambda$14$lambda$13 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13(InstrumentDetailActivity.InstrumentDetailFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                        return onViewCreated$lambda$14$lambda$13;
                    }
                }, composer, 54), composer, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14$lambda$13(final InstrumentDetailFragment instrumentDetailFragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C124@5148L3802,124@5132L3818:InstrumentDetailActivity.kt#auvev6");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-426642129, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentDetailActivity.kt:124)");
                }
                SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(571550287, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$12;
                        onViewCreated$lambda$14$lambda$13$lambda$12 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13$lambda$12(InstrumentDetailActivity.InstrumentDetailFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                        return onViewCreated$lambda$14$lambda$13$lambda$12;
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12(final InstrumentDetailFragment instrumentDetailFragment, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C:InstrumentDetailActivity.kt#auvev6");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(571550287, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailActivity.kt:125)");
                }
                Bundle arguments = instrumentDetailFragment.getArguments();
                final InstrumentDetailsPageArgs args = arguments != null ? InstrumentDetailActivity.INSTANCE.toArgs(arguments) : null;
                if (args == null) {
                    composer.startReplaceGroup(1804401021);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1804401022);
                    ComposerKt.sourceInformation(composer, "*126@5257L23,127@5367L82,127@5353L96,131@5551L3351,131@5479L3423");
                    final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, 2056456063, "CC(remember):InstrumentDetailActivity.kt#9igjgp");
                    boolean changed = composer.changed(args);
                    Object rememberedValue = composer.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                ParametersHolder onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$2$lambda$1;
                                onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$2$lambda$1 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$2$lambda$1(InstrumentDetailsPageArgs.this);
                                return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$2$lambda$1;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    Function0 function0 = (Function0) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.startReplaceableGroup(-1614864554);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
                    composer.startReplaceableGroup(-924953623);
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(InstrumentDetailsViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
                    composer.endReplaceableGroup();
                    composer.endReplaceableGroup();
                    final InstrumentDetailsViewModel instrumentDetailsViewModel = (InstrumentDetailsViewModel) resolveViewModel;
                    InstrumentDetailRoute.Main main = InstrumentDetailRoute.Main.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, 2056465220, "CC(remember):InstrumentDetailActivity.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(instrumentDetailsViewModel) | composer.changedInstance(instrumentDetailFragment) | composer.changedInstance(rememberNavController);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                                onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(InstrumentDetailsViewModel.this, instrumentDetailFragment, rememberNavController, (NavGraphBuilder) obj);
                                return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    MfNavHostKt.MfNavHost(rememberNavController, main, null, null, null, null, (Function1) rememberedValue2, composer, 48, 60);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ParametersHolder onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$2$lambda$1(InstrumentDetailsPageArgs instrumentDetailsPageArgs) {
            return ParametersHolderKt.parametersOf(instrumentDetailsPageArgs);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(final InstrumentDetailsViewModel instrumentDetailsViewModel, final InstrumentDetailFragment instrumentDetailFragment, final NavHostController navHostController, NavGraphBuilder MfNavHost) {
            Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
            ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-2099300859, true, new Function4() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5;
                    onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5(InstrumentDetailsViewModel.this, instrumentDetailFragment, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5;
                }
            });
            NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(InstrumentDetailRoute.Main.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
            Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> lambda$1312641724$app_playStoreRelease = ComposableSingletons$InstrumentDetailActivityKt.INSTANCE.getLambda$1312641724$app_playStoreRelease();
            NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(InstrumentDetailRoute.PotentialOfPacScreen.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, lambda$1312641724$app_playStoreRelease);
            ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-446813251, true, new Function4() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(InstrumentDetailsViewModel.this, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                }
            });
            NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(InstrumentDetailRoute.EtnForm.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5(InstrumentDetailsViewModel instrumentDetailsViewModel, final InstrumentDetailFragment instrumentDetailFragment, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            ComposerKt.sourceInformation(composer, "CN(it)133@5708L1104,133@5662L1150:InstrumentDetailActivity.kt#auvev6");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2099300859, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailActivity.kt:133)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1206507413, "CC(remember):InstrumentDetailActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailFragment) | composer.changedInstance(navHostController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4$lambda$3;
                        onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4$lambda$3 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4$lambda$3(InstrumentDetailActivity.InstrumentDetailFragment.this, navHostController, (InstrumentDetailScreenAction) obj);
                        return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailScreenKt.InstrumentDetailScreen(null, instrumentDetailsViewModel, (Function1) rememberedValue, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$5$lambda$4$lambda$3(InstrumentDetailFragment instrumentDetailFragment, NavHostController navHostController, InstrumentDetailScreenAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof InstrumentDetailScreenAction.LaunchActivity) {
                instrumentDetailFragment.startActivity(((InstrumentDetailScreenAction.LaunchActivity) action).getIntent());
            } else if (action instanceof InstrumentDetailScreenAction.Navigate) {
                AppRouter.navigateTo$default(instrumentDetailFragment.getAppRouter(), instrumentDetailFragment.getContext(), ((InstrumentDetailScreenAction.Navigate) action).getRoute(), false, 4, null);
            } else if (action instanceof InstrumentDetailScreenAction.ShowFragment) {
                ((InstrumentDetailScreenAction.ShowFragment) action).getFragment().show(instrumentDetailFragment.getChildFragmentManager(), "start_trading");
            } else if (action instanceof InstrumentDetailScreenAction.ShowFeesBottomSheet) {
                FeesUtils.INSTANCE.showFeesBottomSheet(instrumentDetailFragment, ((InstrumentDetailScreenAction.ShowFeesBottomSheet) action).getData());
            } else if (action instanceof InstrumentDetailScreenAction.NavigateCompose) {
                NavController.navigate$default(navHostController, ((InstrumentDetailScreenAction.NavigateCompose) action).getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            } else if (!Intrinsics.areEqual(action, InstrumentDetailScreenAction.None.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(final InstrumentDetailsViewModel instrumentDetailsViewModel, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            ComposerKt.sourceInformation(composer, "CN(it)171@8654L183,171@8630L208:InstrumentDetailActivity.kt#auvev6");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-446813251, i, -1, "com.moneyfarm.sections.instrument.InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailActivity.kt:171)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 109197556, "CC(remember):InstrumentDetailActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailsViewModel) | composer.changedInstance(navHostController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentDetailActivity$InstrumentDetailFragment$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = InstrumentDetailActivity.InstrumentDetailFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(InstrumentDetailsViewModel.this, navHostController);
                        return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EtnFormScreenKt.EtnFormScreen(null, null, (Function0) rememberedValue, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(InstrumentDetailsViewModel instrumentDetailsViewModel, NavHostController navHostController) {
            instrumentDetailsViewModel.onPullToRefreshTrigger();
            navHostController.popBackStack();
            return Unit.INSTANCE;
        }
    }
}
