package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.SliderColors;
import androidx.compose.material.SliderDefaults;
import androidx.compose.material.SliderKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.charts.IbbotsonChartKt;
import com.moneyfarm.ds.composables.models.HistoricalChartPoint;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACState;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacAction;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.models.PotentialOfPACSection;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import com.onfido.android.sdk.capture.ui.camera.CaptureActivity;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PotentialOfPacScreen.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001aa\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015H\u0001¢\u0006\u0002\u0010\u0017\u001a1\u0010\u0018\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\r\u0010 \u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010!\u001a\u0017\u0010\"\u001a\u00020\u00012\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010#¨\u0006$²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020&X\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010(X\u008a\u0084\u0002"}, d2 = {"PotentialOfPacScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "args", "Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacViewModel;", "onSetupRegularPlanClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "Lkotlin/ParameterName;", "name", InstrumentTradingActivity.PARAM_STOCK_DETAIL, "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/routes/InstrumentDetailRoute$PotentialOfPacScreen;Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacViewModel;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PotentialOfPACLayout", "state", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;", UrlHandler.ACTION, "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPacAction;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "BulletRowItem", "label", "", "value", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "BulletRowItem-ww6aTOc", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)V", "PreviewPBulletRowItem", "(Landroidx/compose/runtime/Composer;I)V", "PreviewPotentialOfPACPreview", "(Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "sliderValue", "", "chart", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/models/PotentialOfPACSection$Chart;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PotentialOfPacScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BulletRowItem_ww6aTOc$lambda$46(Modifier modifier, String str, String str2, long j, int i, int i2, Composer composer, int i3) {
        m19751BulletRowItemww6aTOc(modifier, str, str2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$44(Modifier modifier, PotentialOfPACState potentialOfPACState, Function1 function1, int i, int i2, Composer composer, int i3) {
        PotentialOfPACLayout(modifier, potentialOfPACState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacScreen$lambda$8(Modifier modifier, InstrumentDetailRoute.PotentialOfPacScreen potentialOfPacScreen, PotentialOfPacViewModel potentialOfPacViewModel, Function2 function2, int i, int i2, Composer composer, int i3) {
        PotentialOfPacScreen(modifier, potentialOfPacScreen, potentialOfPacViewModel, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPBulletRowItem$lambda$47(int i, Composer composer, int i2) {
        PreviewPBulletRowItem(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPotentialOfPACPreview$lambda$51(PotentialOfPACState potentialOfPACState, int i, Composer composer, int i2) {
        PreviewPotentialOfPACPreview(potentialOfPACState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder PotentialOfPacScreen$lambda$1$lambda$0(InstrumentDetailRoute.PotentialOfPacScreen potentialOfPacScreen) {
        return ParametersHolderKt.parametersOf(potentialOfPacScreen);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PotentialOfPacScreen(Modifier modifier, final InstrumentDetailRoute.PotentialOfPacScreen args, PotentialOfPacViewModel potentialOfPacViewModel, final Function2<? super StockDetailUIModel, ? super Double, Unit> onSetupRegularPlanClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        PotentialOfPacViewModel potentialOfPacViewModel2;
        final Modifier modifier3;
        final PotentialOfPacViewModel potentialOfPacViewModel3;
        Modifier.Companion companion;
        boolean changedInstance;
        Object rememberedValue;
        boolean changedInstance2;
        PotentialOfPacScreenKt$PotentialOfPacScreen$3$1 rememberedValue2;
        boolean changedInstance3;
        Object rememberedValue3;
        int i4;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(onSetupRegularPlanClick, "onSetupRegularPlanClick");
        Composer startRestartGroup = composer.startRestartGroup(-363854083);
        ComposerKt.sourceInformation(startRestartGroup, "C(PotentialOfPacScreen)N(modifier,args,viewModel,onSetupRegularPlanClick)74@3460L29,75@3542L43,75@3494L91,79@3612L436,79@3591L457,91@4092L206,91@4054L244:PotentialOfPacScreen.kt#wjgd4a");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(args) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                potentialOfPacViewModel2 = potentialOfPacViewModel;
                if (startRestartGroup.changedInstance(potentialOfPacViewModel2)) {
                    i4 = 256;
                    i3 |= i4;
                }
            } else {
                potentialOfPacViewModel2 = potentialOfPacViewModel;
            }
            i4 = 128;
            i3 |= i4;
        } else {
            potentialOfPacViewModel2 = potentialOfPacViewModel;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onSetupRegularPlanClick) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "69@3306L34,69@3292L48");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                companion = modifier2;
            } else {
                companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 4) != 0) {
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1771416929, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
                    boolean z = (i3 & b.p) == 32;
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (z || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                ParametersHolder PotentialOfPacScreen$lambda$1$lambda$0;
                                PotentialOfPacScreen$lambda$1$lambda$0 = PotentialOfPacScreenKt.PotentialOfPacScreen$lambda$1$lambda$0(InstrumentDetailRoute.PotentialOfPacScreen.this);
                                return PotentialOfPacScreen$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    Function0 function0 = (Function0) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.startReplaceableGroup(-1614864554);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(PotentialOfPacViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    potentialOfPacViewModel3 = (PotentialOfPacViewModel) resolveViewModel;
                    i3 &= -897;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-363854083, i3, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreen (PotentialOfPacScreen.kt:73)");
                    }
                    int i6 = i3;
                    State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(potentialOfPacViewModel3.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                    startRestartGroup = startRestartGroup;
                    Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1771409368, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
                    changedInstance = startRestartGroup.changedInstance(potentialOfPacViewModel3);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PotentialOfPacScreen$lambda$4$lambda$3;
                                PotentialOfPacScreen$lambda$4$lambda$3 = PotentialOfPacScreenKt.PotentialOfPacScreen$lambda$4$lambda$3(PotentialOfPacViewModel.this);
                                return PotentialOfPacScreen$lambda$4$lambda$3;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) rememberedValue, startRestartGroup, 6, 2);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1771406735, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
                    changedInstance2 = startRestartGroup.changedInstance(potentialOfPacViewModel3) | ((i6 & 7168) == 2048);
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (!changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new PotentialOfPacScreenKt$PotentialOfPacScreen$3$1(potentialOfPacViewModel3, onSetupRegularPlanClick, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
                    PotentialOfPACState PotentialOfPacScreen$lambda$2 = PotentialOfPacScreen$lambda$2(collectAsStateWithLifecycle);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1771391605, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
                    changedInstance3 = startRestartGroup.changedInstance(potentialOfPacViewModel3);
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (!changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit PotentialOfPacScreen$lambda$7$lambda$6;
                                PotentialOfPacScreen$lambda$7$lambda$6 = PotentialOfPacScreenKt.PotentialOfPacScreen$lambda$7$lambda$6(PotentialOfPacViewModel.this, (PotentialOfPacAction) obj);
                                return PotentialOfPacScreen$lambda$7$lambda$6;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier modifier4 = companion;
                    PotentialOfPACLayout(modifier4, PotentialOfPacScreen$lambda$2, (Function1) rememberedValue3, startRestartGroup, i6 & 14, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                }
            }
            potentialOfPacViewModel3 = potentialOfPacViewModel2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            int i62 = i3;
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(potentialOfPacViewModel3.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            startRestartGroup = startRestartGroup;
            Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1771409368, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            changedInstance = startRestartGroup.changedInstance(potentialOfPacViewModel3);
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PotentialOfPacScreen$lambda$4$lambda$3;
                    PotentialOfPacScreen$lambda$4$lambda$3 = PotentialOfPacScreenKt.PotentialOfPacScreen$lambda$4$lambda$3(PotentialOfPacViewModel.this);
                    return PotentialOfPacScreen$lambda$4$lambda$3;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LifecycleEffectKt.LifecycleEventEffect(event2, null, (Function0) rememberedValue, startRestartGroup, 6, 2);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1771406735, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            changedInstance2 = startRestartGroup.changedInstance(potentialOfPacViewModel3) | ((i62 & 7168) == 2048);
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!changedInstance2) {
            }
            rememberedValue2 = new PotentialOfPacScreenKt$PotentialOfPacScreen$3$1(potentialOfPacViewModel3, onSetupRegularPlanClick, null);
            startRestartGroup.updateRememberedValue(rememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
            PotentialOfPACState PotentialOfPacScreen$lambda$22 = PotentialOfPacScreen$lambda$2(collectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1771391605, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            changedInstance3 = startRestartGroup.changedInstance(potentialOfPacViewModel3);
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (!changedInstance3) {
            }
            rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PotentialOfPacScreen$lambda$7$lambda$6;
                    PotentialOfPacScreen$lambda$7$lambda$6 = PotentialOfPacScreenKt.PotentialOfPacScreen$lambda$7$lambda$6(PotentialOfPacViewModel.this, (PotentialOfPacAction) obj);
                    return PotentialOfPacScreen$lambda$7$lambda$6;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier modifier42 = companion;
            PotentialOfPACLayout(modifier42, PotentialOfPacScreen$lambda$22, (Function1) rememberedValue3, startRestartGroup, i62 & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
            modifier3 = modifier42;
        } else {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            potentialOfPacViewModel3 = potentialOfPacViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPacScreen$lambda$8;
                    PotentialOfPacScreen$lambda$8 = PotentialOfPacScreenKt.PotentialOfPacScreen$lambda$8(Modifier.this, args, potentialOfPacViewModel3, onSetupRegularPlanClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPacScreen$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacScreen$lambda$4$lambda$3(PotentialOfPacViewModel potentialOfPacViewModel) {
        potentialOfPacViewModel.loadInitialData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPacScreen$lambda$7$lambda$6(PotentialOfPacViewModel potentialOfPacViewModel, PotentialOfPacAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it, PotentialOfPacAction.OnRetry.INSTANCE) && !Intrinsics.areEqual(it, PotentialOfPacAction.SetUpRegularPlan.INSTANCE) && !(it instanceof PotentialOfPacAction.OnSlideChange)) {
            throw new NoWhenBranchMatchedException();
        }
        potentialOfPacViewModel.onAction(it);
        return Unit.INSTANCE;
    }

    public static final void PotentialOfPACLayout(Modifier modifier, final PotentialOfPACState state, final Function1<? super PotentialOfPacAction, Unit> action, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Composer startRestartGroup = composer.startRestartGroup(-2011635948);
        ComposerKt.sourceInformation(startRestartGroup, "C(PotentialOfPACLayout)N(modifier,state,action)102@4476L7,105@4546L287,115@4840L11876,103@4488L12228:PotentialOfPacScreen.kt#wjgd4a");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(action) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2011635948, i3, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACLayout (PotentialOfPacScreen.kt:101)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, modifier2, null, ComposableLambdaKt.rememberComposableLambda(2034020341, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPACLayout$lambda$10;
                    PotentialOfPACLayout$lambda$10 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$10(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPACLayout$lambda$10;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(2000699100, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PotentialOfPACLayout$lambda$43;
                    PotentialOfPACLayout$lambda$43 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43(PotentialOfPACState.this, smithersContext, action, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PotentialOfPACLayout$lambda$43;
                }
            }, startRestartGroup, 54), composer2, ((i3 << 3) & b.p) | 3072, 100663296, 262133);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier3 = modifier2;
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPACLayout$lambda$44;
                    PotentialOfPACLayout$lambda$44 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$44(Modifier.this, state, action, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPACLayout$lambda$44;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$10(final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C107@4595L124,106@4560L263:PotentialOfPacScreen.kt#wjgd4a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2034020341, i, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACLayout.<anonymous> (PotentialOfPacScreen.kt:106)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(621796382, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PotentialOfPACLayout$lambda$10$lambda$9;
                    PotentialOfPACLayout$lambda$10$lambda$9 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$10$lambda$9(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PotentialOfPACLayout$lambda$10$lambda$9;
                }
            }, composer, 54), null, null, false, ComposableSingletons$PotentialOfPacScreenKt.INSTANCE.getLambda$1199947554$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$10$lambda$9(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C108@4617L84:PotentialOfPacScreen.kt#wjgd4a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621796382, i, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACLayout.<anonymous>.<anonymous> (PotentialOfPacScreen.kt:108)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15237getPortfolioAssetsInstrumentPacChartModalTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$43(final PotentialOfPACState potentialOfPACState, final SmithersContext smithersContext, final Function1 function1, PaddingValues innerPadding, Composer composer, int i) {
        String str;
        int i2;
        IbbotsonChartData data;
        HistoricalChartPoint<BigDecimal> latestHistoricalPoint;
        LocalDate date;
        IbbotsonChartData data2;
        HistoricalChartPoint<BigDecimal> firstHistoricalPoint;
        LocalDate date2;
        PotentialOfPACState.Data data3;
        String str2;
        String str3;
        int i3;
        boolean z;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation(composer2, "CN(innerPadding):PotentialOfPacScreen.kt#wjgd4a");
        int i4 = (i & 6) == 0 ? i | (composer2.changed(innerPadding) ? 4 : 2) : i;
        boolean z2 = false;
        if (!composer2.shouldExecute((i4 & 19) != 18, i4 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2000699100, i4, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACLayout.<anonymous> (PotentialOfPacScreen.kt:116)");
            }
            String str4 = "CC(remember):PotentialOfPacScreen.kt#9igjgp";
            if (potentialOfPACState instanceof PotentialOfPACState.Data) {
                composer2.startReplaceGroup(-1473500058);
                ComposerKt.sourceInformation(composer2, "117@4924L10762");
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.padding(Modifier.INSTANCE, innerPadding), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1223paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 775606700, "C126@5287L21,122@5103L10186,296@15598L56,291@15307L365:PotentialOfPacScreen.kt#wjgd4a");
                boolean z3 = true;
                Modifier verticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m1225paddingqDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                int i5 = 54;
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top, centerHorizontally, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, verticalScroll$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1113884979, "C249@13114L244:PotentialOfPacScreen.kt#wjgd4a");
                composer2.startReplaceGroup(-451575497);
                String str5 = "";
                ComposerKt.sourceInformation(composer2, "");
                PotentialOfPACState.Data data4 = (PotentialOfPACState.Data) potentialOfPACState;
                for (final PotentialOfPACSection potentialOfPACSection : data4.getSections()) {
                    if (potentialOfPACSection instanceof PotentialOfPACSection.Header) {
                        composer2.startReplaceGroup(-757119485);
                        ComposerKt.sourceInformation(composer2, "132@5621L440");
                        PotentialOfPACSection.Header header = (PotentialOfPACSection.Header) potentialOfPACSection;
                        String title = header.getTitle();
                        if (title == null) {
                            title = str5;
                        }
                        String isin = header.getIsin();
                        if (isin == null) {
                            isin = str5;
                        }
                        str2 = str4;
                        data3 = data4;
                        str3 = str5;
                        i3 = i5;
                        TradingInstrumentHeaderKt.TradingInstrumentHeader(title, isin, header.getLogoUrl(), header.getSector(), header.getPlaceholderRes(), header.getTextToCopy(), null, null, null, composer2, 0, CaptureActivity.RESULT_EXIT_USER_FLOW);
                        composer2.endReplaceGroup();
                        z = true;
                    } else {
                        data3 = data4;
                        str2 = str4;
                        str3 = str5;
                        i3 = i5;
                        if (!(potentialOfPACSection instanceof PotentialOfPACSection.Chart)) {
                            composer2.startReplaceGroup(252675971);
                            composer2.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composer2.startReplaceGroup(252694049);
                        ComposerKt.sourceInformation(composer2, "143@6225L6806,141@6125L6906");
                        z = true;
                        SimpleCardWithHeaderKt.SimpleCardSection(null, null, ComposableLambdaKt.rememberComposableLambda(928325136, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28;
                                PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28(SmithersContext.this, potentialOfPACSection, potentialOfPACState, function1, (Composer) obj, ((Integer) obj2).intValue());
                                return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28;
                            }
                        }, composer2, i3), composer2, 432, 1);
                        composer2.endReplaceGroup();
                    }
                    z3 = z;
                    i5 = i3;
                    str4 = str2;
                    data4 = data3;
                    z2 = false;
                    str5 = str3;
                }
                boolean z4 = z3;
                String str6 = str4;
                String str7 = str5;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composer2, -451339060, str6);
                boolean changed = composer2.changed(data4);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            PotentialOfPACSection.Chart PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$31$lambda$30;
                            PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$31$lambda$30 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$31$lambda$30(PotentialOfPACState.this);
                            return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$31$lambda$30;
                        }
                    });
                    composer2.updateRememberedValue(rememberedValue);
                }
                State state = (State) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$32(state) == null) {
                    str = str6;
                    i2 = 0;
                    composer2.startReplaceGroup(-1119626614);
                } else {
                    composer2.startReplaceGroup(-1106276743);
                    ComposerKt.sourceInformation(composer2, "285@15127L10,286@15196L6,256@13424L1825");
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    String m15233getPortfolioAssetsInstrumentPacChartDisclaimerJxLJQgU = MfSSmithersKey.INSTANCE.m15233getPortfolioAssetsInstrumentPacChartDisclaimerJxLJQgU();
                    MfSParam[] mfSParamArr = new MfSParam[2];
                    MfSParam.Key.FromDate fromDate = MfSParam.Key.FromDate.INSTANCE;
                    PotentialOfPACSection.Chart PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$32 = PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$32(state);
                    String formatDateLongDayMonthYear = (PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$32 == null || (data2 = PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$32.getData()) == null || (firstHistoricalPoint = data2.getFirstHistoricalPoint()) == null || (date2 = firstHistoricalPoint.getDate()) == null) ? null : MfStringUtils.INSTANCE.formatDateLongDayMonthYear(Date.from(date2.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                    if (formatDateLongDayMonthYear == null) {
                        formatDateLongDayMonthYear = str7;
                    }
                    mfSParamArr[0] = new MfSParam(fromDate, formatDateLongDayMonthYear);
                    MfSParam.Key.ToDate toDate = MfSParam.Key.ToDate.INSTANCE;
                    PotentialOfPACSection.Chart PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$322 = PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$32(state);
                    String formatDateLongDayMonthYear2 = (PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$322 == null || (data = PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$322.getData()) == null || (latestHistoricalPoint = data.getLatestHistoricalPoint()) == null || (date = latestHistoricalPoint.getDate()) == null) ? null : MfStringUtils.INSTANCE.formatDateLongDayMonthYear(Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                    mfSParamArr[z4 ? 1 : 0] = new MfSParam(toDate, formatDateLongDayMonthYear2 == null ? str7 : formatDateLongDayMonthYear2);
                    str = str6;
                    i2 = 0;
                    TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(m15233getPortfolioAssetsInstrumentPacChartDisclaimerJxLJQgU, mfSParamArr), m1225paddingqDBjuR0$default, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15239getPortfolioAssetsInstrumentPacChartSetUpPlanJxLJQgU(), new MfSParam[i2]);
                Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 163892230, str);
                boolean changed2 = composer2.changed(function1);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$37$lambda$36;
                            PotentialOfPACLayout$lambda$43$lambda$38$lambda$37$lambda$36 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$37$lambda$36(Function1.this);
                            return PotentialOfPACLayout$lambda$43$lambda$38$lambda$37$lambda$36;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default2, null, null, null, null, false, false, (Function0) rememberedValue2, composer2, 0, 252);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else if (Intrinsics.areEqual(potentialOfPACState, PotentialOfPACState.Error.INSTANCE)) {
                composer2.startReplaceGroup(1576545098);
                ComposerKt.sourceInformation(composer2, "300@15729L700");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(center, centerHorizontally2, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, fillMaxSize$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1009555816, "C310@16328L47,305@15945L470:PotentialOfPacScreen.kt#wjgd4a");
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer2, -1629989836, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
                boolean changed3 = composer2.changed(function1);
                Object rememberedValue3 = composer2.rememberedValue();
                if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit PotentialOfPACLayout$lambda$43$lambda$41$lambda$40$lambda$39;
                            PotentialOfPACLayout$lambda$43$lambda$41$lambda$40$lambda$39 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$41$lambda$40$lambda$39(Function1.this);
                            return PotentialOfPACLayout$lambda$43$lambda$41$lambda$40$lambda$39;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, (Function0) rememberedValue3, 1, null), null, 0, composer2, EmptyStateData.Error.$stable, 6);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                if (!Intrinsics.areEqual(potentialOfPACState, PotentialOfPACState.Idle.INSTANCE)) {
                    composer2.startReplaceGroup(-1473500832);
                    composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer2.startReplaceGroup(1577266561);
                ComposerKt.sourceInformation(composer2, "315@16471L229");
                Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally3, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, fillMaxSize$default2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor4);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl4 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl4, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                }
                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1455063522, "C319@16671L27:PotentialOfPacScreen.kt#wjgd4a");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer2, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28(SmithersContext smithersContext, PotentialOfPACSection potentialOfPACSection, final PotentialOfPACState potentialOfPACState, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C144@6259L6742:PotentialOfPacScreen.kt#wjgd4a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(928325136, i, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PotentialOfPacScreen.kt:144)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1081535751, "C155@6958L10,156@7036L6,149@6513L586,168@7890L6,158@7136L817,176@8497L6,170@7990L572,185@9129L165,188@9359L450,196@9867L144,199@10074L144,178@8599L1657,204@10313L63,206@10414L1374,239@12627L6,240@12737L6,241@12855L6,238@12547L382,235@12338L143,230@12036L244,227@11826L1141:PotentialOfPacScreen.kt#wjgd4a");
            PotentialOfPACSection.Chart chart = (PotentialOfPACSection.Chart) potentialOfPACSection;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15234getPortfolioAssetsInstrumentPacChartExpectedPerformanceJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, chart.getLastYearSimulated())), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 48, 0, 65528);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15236getPortfolioAssetsInstrumentPacChartLineProjectionJxLJQgU(), new MfSParam[0]);
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            Double latestProjectionValue = chart.getData().getLatestProjectionValue();
            m19751BulletRowItemww6aTOc(m1225paddingqDBjuR0$default, mo10998smithersCeaDx_A, MfStringUtils.formatAmount$default(mfStringUtils, latestProjectionValue != null ? latestProjectionValue.doubleValue() : 0.0d, false, false, chart.getData().getCurrencyCode(), false, 22, (Object) null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getPrimary().m12438getMain0d7_KjU(), composer, 0, 0);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15235getPortfolioAssetsInstrumentPacChartLineContributionJxLJQgU(), new MfSParam[0]);
            MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
            Double latestContributionValue = chart.getData().getLatestContributionValue();
            m19751BulletRowItemww6aTOc(null, mo10998smithersCeaDx_A2, MfStringUtils.formatAmount$default(mfStringUtils2, latestContributionValue != null ? latestContributionValue.doubleValue() : 0.0d, false, false, chart.getData().getCurrencyCode(), false, 22, (Object) null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getSecondary().m12446getMain0d7_KjU(), composer, 0, 1);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(311)), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 1, null), 0.0f, 1, null);
            IbbotsonChartData data = chart.getData();
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15240getPortfolioAssetsInstrumentPacChartYearPrefixJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -2043244309, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$12$lambda$11;
                        PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$12$lambda$11 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$12$lambda$11(((Double) obj).doubleValue(), (String) obj2);
                        return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2043236664, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$14$lambda$13;
                        PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$14$lambda$13 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$14$lambda$13(((Double) obj).doubleValue(), (String) obj2);
                        return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function2 function22 = (Function2) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2043220714, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$16$lambda$15;
                        PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$16$lambda$15 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$16$lambda$15((java.util.Date) obj);
                        return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$16$lambda$15;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2043214090, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$18$lambda$17;
                        PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$18$lambda$17 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$18$lambda$17((java.util.Date) obj);
                        return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$18$lambda$17;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IbbotsonChartKt.IbbotsonChart(fillMaxWidth$default, data, mo10998smithersCeaDx_A3, function2, function22, function12, (Function1) rememberedValue4, composer, 1797120 | (IbbotsonChartData.$stable << 3), 0);
            ComposerKt.sourceInformationMarkerStart(composer, -2043206523, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = PrimitiveSnapshotStateKt.mutableFloatStateOf(((PotentialOfPACState.Data) potentialOfPACState).getSliderData().getCurrentValue());
                composer.updateRememberedValue(rememberedValue5);
            }
            final MutableFloatState mutableFloatState = (MutableFloatState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1337124694, "C213@10970L10,214@11055L6,210@10691L431,222@11597L10,223@11683L6,216@11163L587:PotentialOfPacScreen.kt#wjgd4a");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15235getPortfolioAssetsInstrumentPacChartLineContributionJxLJQgU(), new MfSParam[0]), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$20(mutableFloatState), false, false, chart.getData().getCurrencyCode(), false, 22, (Object) null), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 48, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            float PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$20 = PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$20(mutableFloatState);
            ClosedFloatingPointRange<Float> range = ((PotentialOfPACState.Data) potentialOfPACState).getSliderData().getRange();
            SliderColors m2517colorsq0g_0yA = SliderDefaults.INSTANCE.m2517colorsq0g_0yA(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getOnOverlay().m12610getRegular0d7_KjU(), 0L, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getBase().getSecondary().m12367getRegular0d7_KjU(), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, SliderDefaults.$stable, PointerIconCompat.TYPE_ALIAS);
            ComposerKt.sourceInformationMarkerStart(composer, -2043141643, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(potentialOfPACState);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23;
                        PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23(PotentialOfPACState.this, mutableFloatState, ((Float) obj).floatValue());
                        return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function1 function13 = (Function1) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2043151206, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue7 = composer.rememberedValue();
            if (changed || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                        PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 = PotentialOfPacScreenKt.PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(Function1.this, mutableFloatState);
                        return PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$20, function13, null, false, range, 0, (Function0) rememberedValue7, null, m2517colorsq0g_0yA, composer, 0, 172);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$12$lambda$11(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, false, false, currency, false, 22, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$14$lambda$13(double d, String currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, false, false, currency, true, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$16$lambda$15(java.util.Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String formatDateLongYear = MfStringUtils.INSTANCE.formatDateLongYear(date);
        return formatDateLongYear == null ? "" : formatDateLongYear;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$18$lambda$17(java.util.Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String formatDateLongYear = MfStringUtils.INSTANCE.formatDateLongYear(date);
        return formatDateLongYear == null ? "" : formatDateLongYear;
    }

    private static final float PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$20(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(Function1 function1, MutableFloatState mutableFloatState) {
        function1.invoke(new PotentialOfPacAction.OnSlideChange(PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$20(mutableFloatState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23(PotentialOfPACState potentialOfPACState, MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(((PotentialOfPACState.Data) potentialOfPACState).getSliderData().roundValue(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PotentialOfPACSection.Chart PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$31$lambda$30(PotentialOfPACState potentialOfPACState) {
        List<PotentialOfPACSection> sections = ((PotentialOfPACState.Data) potentialOfPACState).getSections();
        ArrayList arrayList = new ArrayList();
        for (Object obj : sections) {
            if (obj instanceof PotentialOfPACSection.Chart) {
                arrayList.add(obj);
            }
        }
        return (PotentialOfPACSection.Chart) CollectionsKt.firstOrNull((List) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$43$lambda$38$lambda$37$lambda$36(Function1 function1) {
        function1.invoke(PotentialOfPacAction.SetUpRegularPlan.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PotentialOfPACLayout$lambda$43$lambda$41$lambda$40$lambda$39(Function1 function1) {
        function1.invoke(PotentialOfPacAction.OnRetry.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: BulletRowItem-ww6aTOc, reason: not valid java name */
    public static final void m19751BulletRowItemww6aTOc(Modifier modifier, final String str, final String str2, final long j, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str3;
        Composer composer2;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(-605226054);
        ComposerKt.sourceInformation(startRestartGroup, "C(BulletRowItem)N(modifier,label,value,color:c#ui.graphics.Color)326@16839L733:PotentialOfPacScreen.kt#wjgd4a");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str3 = str2;
            i3 |= startRestartGroup.changed(str3) ? 256 : 128;
        } else {
            str3 = str2;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(j) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-605226054, i3, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.BulletRowItem (PotentialOfPacScreen.kt:325)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -298356128, "C331@17017L144,340@17281L10,341@17334L6,337@17170L199,346@17478L10,347@17531L6,343@17378L188:PotentialOfPacScreen.kt#wjgd4a");
            BoxKt.Box(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), j, null, 2, null), startRestartGroup, 0);
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), composer2, (i3 >> 3) & 14, 0, 65528);
            TextKt.m2626Text4IGK_g(str3, (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), composer2, ((i3 >> 6) & 14) | 48, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BulletRowItem_ww6aTOc$lambda$46;
                    BulletRowItem_ww6aTOc$lambda$46 = PotentialOfPacScreenKt.BulletRowItem_ww6aTOc$lambda$46(Modifier.this, str, str2, j, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return BulletRowItem_ww6aTOc$lambda$46;
                }
            });
        }
    }

    private static final void PreviewPBulletRowItem(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-104471104);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewPBulletRowItem)355@17648L176:PotentialOfPacScreen.kt#wjgd4a");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-104471104, i, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PreviewPBulletRowItem (PotentialOfPacScreen.kt:354)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$PotentialOfPacScreenKt.INSTANCE.getLambda$984634467$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewPBulletRowItem$lambda$47;
                    PreviewPBulletRowItem$lambda$47 = PotentialOfPacScreenKt.PreviewPBulletRowItem$lambda$47(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewPBulletRowItem$lambda$47;
                }
            });
        }
    }

    private static final void PreviewPotentialOfPACPreview(@PreviewParameter(provider = PreviewStateProvider.class) final PotentialOfPACState potentialOfPACState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-2137083370);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewPotentialOfPACPreview)N(state)367@17995L54,367@17980L69:PotentialOfPacScreen.kt#wjgd4a");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(potentialOfPACState) : startRestartGroup.changedInstance(potentialOfPACState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2137083370, i2, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PreviewPotentialOfPACPreview (PotentialOfPacScreen.kt:366)");
            }
            ComposePreviewKt.ComposePreview(ComposableLambdaKt.rememberComposableLambda(1691962105, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewPotentialOfPACPreview$lambda$50;
                    PreviewPotentialOfPACPreview$lambda$50 = PotentialOfPacScreenKt.PreviewPotentialOfPACPreview$lambda$50(PotentialOfPACState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewPotentialOfPACPreview$lambda$50;
                }
            }, startRestartGroup, 54), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewPotentialOfPACPreview$lambda$51;
                    PreviewPotentialOfPACPreview$lambda$51 = PotentialOfPacScreenKt.PreviewPotentialOfPACPreview$lambda$51(PotentialOfPACState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewPotentialOfPACPreview$lambda$51;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPotentialOfPACPreview$lambda$50(PotentialOfPACState potentialOfPACState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C368@18041L2,368@18005L38:PotentialOfPacScreen.kt#wjgd4a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1691962105, i, -1, "com.moneyfarm.sections.instrument.trading.potentialOfPAC.PreviewPotentialOfPACPreview.<anonymous> (PotentialOfPacScreen.kt:368)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1817020805, "CC(remember):PotentialOfPacScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewPotentialOfPACPreview$lambda$50$lambda$49$lambda$48;
                        PreviewPotentialOfPACPreview$lambda$50$lambda$49$lambda$48 = PotentialOfPacScreenKt.PreviewPotentialOfPACPreview$lambda$50$lambda$49$lambda$48((PotentialOfPacAction) obj);
                        return PreviewPotentialOfPACPreview$lambda$50$lambda$49$lambda$48;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PotentialOfPACLayout(null, potentialOfPACState, (Function1) rememberedValue, composer, 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPotentialOfPACPreview$lambda$50$lambda$49$lambda$48(PotentialOfPacAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final PotentialOfPACState PotentialOfPacScreen$lambda$2(State<? extends PotentialOfPACState> state) {
        return state.getValue();
    }

    private static final PotentialOfPACSection.Chart PotentialOfPACLayout$lambda$43$lambda$38$lambda$35$lambda$32(State<PotentialOfPACSection.Chart> state) {
        return state.getValue();
    }
}
