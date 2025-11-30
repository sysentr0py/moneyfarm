package com.moneyfarm.sections.portfolio;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: LifeInsuranceInsurancePortfolioTopUpActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/LifeInsuranceInsurancePortfolioTopUpActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "tracker", "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "getTracker", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "tracker$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceInsurancePortfolioTopUpActivity extends MfAbsPinActivity {

    /* renamed from: tracker$delegate, reason: from kotlin metadata */
    private final Lazy tracker;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public LifeInsuranceInsurancePortfolioTopUpActivity() {
        final LifeInsuranceInsurancePortfolioTopUpActivity lifeInsuranceInsurancePortfolioTopUpActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.tracker = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Trackers>() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.Trackers, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Trackers invoke() {
                ComponentCallbacks componentCallbacks = lifeInsuranceInsurancePortfolioTopUpActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Trackers.class), qualifier, objArr);
            }
        });
    }

    private final Trackers getTracker() {
        return (Trackers) this.tracker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(561134808, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$4$lambda$3;
                onCreate$lambda$4$lambda$3 = LifeInsuranceInsurancePortfolioTopUpActivity.onCreate$lambda$4$lambda$3(LifeInsuranceInsurancePortfolioTopUpActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$4$lambda$3;
            }
        }));
        frameLayout.addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3(final LifeInsuranceInsurancePortfolioTopUpActivity lifeInsuranceInsurancePortfolioTopUpActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2480L38,58@2558L521,56@2434L667:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(561134808, i, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.onCreate.<anonymous>.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:56)");
            }
            Companion companion = INSTANCE;
            OnBackPressedDispatcher onBackPressedDispatcher = lifeInsuranceInsurancePortfolioTopUpActivity.getOnBackPressedDispatcher();
            ComposerKt.sourceInformationMarkerStart(composer, -1915326594, "CC(remember):LifeInsuranceInsurancePortfolioTopUpActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(onBackPressedDispatcher);
            LifeInsuranceInsurancePortfolioTopUpActivity$onCreate$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new LifeInsuranceInsurancePortfolioTopUpActivity$onCreate$1$1$1$1(onBackPressedDispatcher);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0<Unit> function0 = (Function0) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -1915323615, "CC(remember):LifeInsuranceInsurancePortfolioTopUpActivity.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(lifeInsuranceInsurancePortfolioTopUpActivity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$4$lambda$3$lambda$2$lambda$1;
                        onCreate$lambda$4$lambda$3$lambda$2$lambda$1 = LifeInsuranceInsurancePortfolioTopUpActivity.onCreate$lambda$4$lambda$3$lambda$2$lambda$1(LifeInsuranceInsurancePortfolioTopUpActivity.this);
                        return onCreate$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.PageContent(function0, (Function0) rememberedValue2, composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3$lambda$2$lambda$1(LifeInsuranceInsurancePortfolioTopUpActivity lifeInsuranceInsurancePortfolioTopUpActivity) {
        lifeInsuranceInsurancePortfolioTopUpActivity.getTracker().trackEvent(new TrackableEvent.InsuranceContactFundsSelected());
        AppRouter.navigateTo$default(lifeInsuranceInsurancePortfolioTopUpActivity.getAppRouter(), lifeInsuranceInsurancePortfolioTopUpActivity, new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.LifeInsurance, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* compiled from: LifeInsuranceInsurancePortfolioTopUpActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J)\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/LifeInsuranceInsurancePortfolioTopUpActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "PageContent", "onBack", "Lkotlin/Function0;", "onContactUs", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$8(Companion companion, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
            companion.PageContent(function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        public final void launch(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) LifeInsuranceInsurancePortfolioTopUpActivity.class));
        }

        public final void PageContent(final Function0<Unit> onBack, final Function0<Unit> onContactUs, Composer composer, final int i) {
            int i2;
            Intrinsics.checkNotNullParameter(onBack, "onBack");
            Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
            Composer startRestartGroup = composer.startRestartGroup(-1393021345);
            ComposerKt.sourceInformation(startRestartGroup, "C(PageContent)N(onBack,onContactUs)83@3467L3038,83@3452L3053:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if ((i & 48) == 0) {
                i2 = (startRestartGroup.changedInstance(onContactUs) ? 32 : 16) | i;
            } else {
                i2 = i;
            }
            if (startRestartGroup.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1393021345, i2, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent (LifeInsuranceInsurancePortfolioTopUpActivity.kt:83)");
                }
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(34520675, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$7;
                        PageContent$lambda$7 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$7(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$7;
                    }
                }, startRestartGroup, 54), startRestartGroup, 24576, 15);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$8;
                        PageContent$lambda$8 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$8(LifeInsuranceInsurancePortfolioTopUpActivity.Companion.this, onBack, onContactUs, i, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$8;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$7(final Function0 function0, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C84@3497L2998,84@3481L3014:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(34520675, i, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:84)");
                }
                SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-2108462205, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$7$lambda$6;
                        PageContent$lambda$7$lambda$6 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$7$lambda$6(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$7$lambda$6;
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$7$lambda$6(final Function0 function0, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C85@3538L7,87@3601L887,107@4507L1974,86@3562L2919:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2108462205, i, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent.<anonymous>.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:85)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ScaffoldKt.m2509Scaffold27mzLpw(null, null, ComposableLambdaKt.rememberComposableLambda(-1837146146, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$7$lambda$6$lambda$3;
                        PageContent$lambda$7$lambda$6$lambda$3 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$7$lambda$6$lambda$3(SmithersContext.this, function0, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$7$lambda$6$lambda$3;
                    }
                }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-148998779, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PageContent$lambda$7$lambda$6$lambda$5;
                        PageContent$lambda$7$lambda$6$lambda$5 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$7$lambda$6$lambda$5(SmithersContext.this, function0, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PageContent$lambda$7$lambda$6$lambda$5;
                    }
                }, composer, 54), composer, 384, 12582912, 131067);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$7$lambda$6$lambda$3(final SmithersContext smithersContext, final Function0 function0, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C89@3674L207,97@4047L393,88@3627L839:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1837146146, i, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:88)");
                }
                MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1155627335, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$7$lambda$6$lambda$3$lambda$0;
                        PageContent$lambda$7$lambda$6$lambda$3$lambda$0 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$7$lambda$6$lambda$3$lambda$0(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$7$lambda$6$lambda$3$lambda$0;
                    }
                }, composer, 54), null, null, false, ComposableSingletons$LifeInsuranceInsurancePortfolioTopUpActivityKt.INSTANCE.getLambda$1807075659$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(1543256308, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PageContent$lambda$7$lambda$6$lambda$3$lambda$2;
                        PageContent$lambda$7$lambda$6$lambda$3$lambda$2 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$7$lambda$6$lambda$3$lambda$2(Function0.this, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PageContent$lambda$7$lambda$6$lambda$3$lambda$2;
                    }
                }, composer, 54), null, composer, 221190, 78);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$7$lambda$6$lambda$3$lambda$0(SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C90@3708L143:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1155627335, i, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:90)");
                }
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14285getLifeInsurancePortfolioPageAddFundsTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$7$lambda$6$lambda$3$lambda$2(Function0 function0, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
            ComposerKt.sourceInformation(composer, "C98@4115L295,98@4081L329:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1543256308, i, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:98)");
                }
                IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(782486744, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity$Companion$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$7$lambda$6$lambda$3$lambda$2$lambda$1;
                        PageContent$lambda$7$lambda$6$lambda$3$lambda$2$lambda$1 = LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent$lambda$7$lambda$6$lambda$3$lambda$2$lambda$1(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$7$lambda$6$lambda$3$lambda$2$lambda$1;
                    }
                }, composer, 54), composer, 24576, 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$7$lambda$6$lambda$3$lambda$2$lambda$1(SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C99@4153L223:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(782486744, i, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:99)");
                }
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$7$lambda$6$lambda$5(SmithersContext smithersContext, Function0 function0, PaddingValues it, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(it, "it");
            ComposerKt.sourceInformation(composer, "CN(it)111@4668L21,108@4529L1934:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(it) ? 4 : 2);
            } else {
                i2 = i;
            }
            if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-148998779, i2, -1, "com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity.Companion.PageContent.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:108)");
                }
                Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(PaddingKt.padding(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), it), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1222paddingVpY3zN4);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -804001130, "C120@5078L50,118@4971L238,129@5599L10,130@5665L6,123@5234L482,133@5742L220,138@5988L38,144@6279L7,140@6052L389:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_moneyfarm_coin, composer, 0), (String) null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(100)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14283getLifeInsurancePortfolioPageAddFundsHeaderJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH3(), composer, 0, 0, 65528);
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14284getLifeInsurancePortfolioPageAddFundsMarkdownJxLJQgU(), new MfSParam[0]), null, null, 0, com.moneyfarm.designSystem.R.color.TextParagraphRegular, 0, 0, composer, 0, b.n);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14282getLifeInsurancePortfolioPageAddFundsCtaContactUsJxLJQgU(), new MfSParam[0]), m1225paddingqDBjuR0$default, null, null, null, null, false, false, function0, composer, 0, 252);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }
    }
}
