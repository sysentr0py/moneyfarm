package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.ResultScreenContentKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmShapes;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxUserDetailIntent;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxUserDetailState;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ForeignTaxFormUserScreen.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u001ao\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001at\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00072!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00010\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0001¢\u0006\u0002\u0010\u001b\u001a'\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0003¢\u0006\u0002\u0010\u001f\u001a\u0017\u0010 \u001a\u00020\u00012\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010!\u001a\u0017\u0010\"\u001a\u00020\u00012\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010!¨\u0006#²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"ForeignTaxFormUserScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxFormUserDetailViewModel;", "source", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;", "onConfirmDetail", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "requestId", "documentId", "onAlreadySubmit", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxFormUserDetailViewModel;Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ForeignTaxFormUserInfoLayout", "state", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;", "onFormCheckChange", "Lkotlin/Function1;", "", "accepted", "onRetry", "onMoveOn", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "UserForeignItem", "label", "value", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "ForeignTaxFormUserInfoPreviewDark", "(Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/userDetails/ForeignTaxUserDetailState;Landroidx/compose/runtime/Composer;I)V", "ForeignTaxFormUserInfoPreviewLight", "app_playStoreRelease", "formAccepted", Constants.ENABLE_DISABLE}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ForeignTaxFormUserScreenKt {

    /* compiled from: ForeignTaxFormUserScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ForeignTaxFormActivity.ForeignTaxSource.values().length];
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.INVALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.FROM_REQUIRED_ACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.FROM_INSTRUMENT_PAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.FROM_GS_INSTRUMENT_PAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$31(Modifier modifier, ForeignTaxUserDetailState foreignTaxUserDetailState, ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, Function1 function1, Function0 function0, Function0 function02, Function0 function03, int i, int i2, Composer composer, int i3) {
        ForeignTaxFormUserInfoLayout(modifier, foreignTaxUserDetailState, foreignTaxSource, function1, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewDark$lambda$45(ForeignTaxUserDetailState foreignTaxUserDetailState, int i, Composer composer, int i2) {
        ForeignTaxFormUserInfoPreviewDark(foreignTaxUserDetailState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewLight$lambda$56(ForeignTaxUserDetailState foreignTaxUserDetailState, int i, Composer composer, int i2) {
        ForeignTaxFormUserInfoPreviewLight(foreignTaxUserDetailState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserScreen$lambda$10(Modifier modifier, ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel, ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        ForeignTaxFormUserScreen(modifier, foreignTaxFormUserDetailViewModel, foreignTaxSource, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserForeignItem$lambda$34(Modifier modifier, String str, String str2, int i, int i2, Composer composer, int i3) {
        UserForeignItem(modifier, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ForeignTaxFormUserScreen(Modifier modifier, ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel, final ForeignTaxFormActivity.ForeignTaxSource source, final Function2<? super String, ? super String, Unit> onConfirmDetail, final Function0<Unit> onAlreadySubmit, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel2;
        final Modifier modifier3;
        final ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel3;
        Modifier.Companion companion;
        final ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel4;
        boolean changedInstance;
        Object rememberedValue;
        boolean z;
        ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1 rememberedValue2;
        boolean changedInstance2;
        Object rememberedValue3;
        boolean changedInstance3;
        Object rememberedValue4;
        boolean changedInstance4;
        Object rememberedValue5;
        int i4;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onConfirmDetail, "onConfirmDetail");
        Intrinsics.checkNotNullParameter(onAlreadySubmit, "onAlreadySubmit");
        Composer startRestartGroup = composer.startRestartGroup(-1990317397);
        ComposerKt.sourceInformation(startRestartGroup, "C(ForeignTaxFormUserScreen)N(modifier,viewModel,source,onConfirmDetail,onAlreadySubmit)61@2856L29,63@2939L36,63@2891L84,67@3002L214,67@2981L235,85@3562L91,82@3454L78,79@3348L86,75@3222L480:ForeignTaxFormUserScreen.kt#opefer");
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
            if ((i2 & 2) == 0) {
                foreignTaxFormUserDetailViewModel2 = foreignTaxFormUserDetailViewModel;
                if (startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                foreignTaxFormUserDetailViewModel2 = foreignTaxFormUserDetailViewModel;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            foreignTaxFormUserDetailViewModel2 = foreignTaxFormUserDetailViewModel;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(source.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onConfirmDetail) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onAlreadySubmit) ? 16384 : 8192;
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "56@2647L15");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                companion = modifier2;
            } else {
                companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    startRestartGroup.startReplaceableGroup(-1614864554);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ForeignTaxFormUserDetailViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    foreignTaxFormUserDetailViewModel4 = (ForeignTaxFormUserDetailViewModel) resolveViewModel;
                    i3 &= -113;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1990317397, i3, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreen (ForeignTaxFormUserScreen.kt:60)");
                    }
                    boolean z2 = false;
                    State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(foreignTaxFormUserDetailViewModel4.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                    startRestartGroup = startRestartGroup;
                    Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434558033, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
                    changedInstance = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ForeignTaxFormUserScreen$lambda$2$lambda$1;
                                ForeignTaxFormUserScreen$lambda$2$lambda$1 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$2$lambda$1(ForeignTaxFormUserDetailViewModel.this);
                                return ForeignTaxFormUserScreen$lambda$2$lambda$1;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) rememberedValue, startRestartGroup, 6, 2);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434555839, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
                    boolean changedInstance5 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    }
                    z = z2 | changedInstance5;
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (!z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1(foreignTaxFormUserDetailViewModel4, onConfirmDetail, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
                    ForeignTaxUserDetailState ForeignTaxFormUserScreen$lambda$0 = ForeignTaxFormUserScreen$lambda$0(collectAsStateWithLifecycle);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434538042, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
                    changedInstance2 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (!changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit ForeignTaxFormUserScreen$lambda$5$lambda$4;
                                ForeignTaxFormUserScreen$lambda$5$lambda$4 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$5$lambda$4(ForeignTaxFormUserDetailViewModel.this, ((Boolean) obj).booleanValue());
                                return ForeignTaxFormUserScreen$lambda$5$lambda$4;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    Function1 function1 = (Function1) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434541511, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
                    changedInstance3 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
                    rememberedValue4 = startRestartGroup.rememberedValue();
                    if (!changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ForeignTaxFormUserScreen$lambda$7$lambda$6;
                                ForeignTaxFormUserScreen$lambda$7$lambda$6 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$7$lambda$6(ForeignTaxFormUserDetailViewModel.this);
                                return ForeignTaxFormUserScreen$lambda$7$lambda$6;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    Function0 function0 = (Function0) rememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434544895, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
                    changedInstance4 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
                    rememberedValue5 = startRestartGroup.rememberedValue();
                    if (!changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ForeignTaxFormUserScreen$lambda$9$lambda$8;
                                ForeignTaxFormUserScreen$lambda$9$lambda$8 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$9$lambda$8(ForeignTaxFormUserDetailViewModel.this);
                                return ForeignTaxFormUserScreen$lambda$9$lambda$8;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel5 = foreignTaxFormUserDetailViewModel4;
                    Modifier modifier4 = companion;
                    ForeignTaxFormUserInfoLayout(modifier4, ForeignTaxFormUserScreen$lambda$0, source, function1, function0, (Function0) rememberedValue5, onAlreadySubmit, startRestartGroup, ((i3 << 6) & 3670016) | (i3 & 910), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    foreignTaxFormUserDetailViewModel3 = foreignTaxFormUserDetailViewModel5;
                }
            }
            foreignTaxFormUserDetailViewModel4 = foreignTaxFormUserDetailViewModel2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            boolean z22 = false;
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(foreignTaxFormUserDetailViewModel4.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            startRestartGroup = startRestartGroup;
            Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434558033, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            changedInstance = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ForeignTaxFormUserScreen$lambda$2$lambda$1;
                    ForeignTaxFormUserScreen$lambda$2$lambda$1 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$2$lambda$1(ForeignTaxFormUserDetailViewModel.this);
                    return ForeignTaxFormUserScreen$lambda$2$lambda$1;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LifecycleEffectKt.LifecycleEventEffect(event2, null, (Function0) rememberedValue, startRestartGroup, 6, 2);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434555839, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            boolean changedInstance52 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
            if ((i3 & 7168) == 2048) {
            }
            z = z22 | changedInstance52;
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!z) {
            }
            rememberedValue2 = new ForeignTaxFormUserScreenKt$ForeignTaxFormUserScreen$2$1(foreignTaxFormUserDetailViewModel4, onConfirmDetail, null);
            startRestartGroup.updateRememberedValue(rememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
            ForeignTaxUserDetailState ForeignTaxFormUserScreen$lambda$02 = ForeignTaxFormUserScreen$lambda$0(collectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434538042, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            changedInstance2 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (!changedInstance2) {
            }
            rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit ForeignTaxFormUserScreen$lambda$5$lambda$4;
                    ForeignTaxFormUserScreen$lambda$5$lambda$4 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$5$lambda$4(ForeignTaxFormUserDetailViewModel.this, ((Boolean) obj).booleanValue());
                    return ForeignTaxFormUserScreen$lambda$5$lambda$4;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue3);
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434541511, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            changedInstance3 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
            rememberedValue4 = startRestartGroup.rememberedValue();
            if (!changedInstance3) {
            }
            rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ForeignTaxFormUserScreen$lambda$7$lambda$6;
                    ForeignTaxFormUserScreen$lambda$7$lambda$6 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$7$lambda$6(ForeignTaxFormUserDetailViewModel.this);
                    return ForeignTaxFormUserScreen$lambda$7$lambda$6;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue4);
            Function0 function02 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1434544895, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            changedInstance4 = startRestartGroup.changedInstance(foreignTaxFormUserDetailViewModel4);
            rememberedValue5 = startRestartGroup.rememberedValue();
            if (!changedInstance4) {
            }
            rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ForeignTaxFormUserScreen$lambda$9$lambda$8;
                    ForeignTaxFormUserScreen$lambda$9$lambda$8 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$9$lambda$8(ForeignTaxFormUserDetailViewModel.this);
                    return ForeignTaxFormUserScreen$lambda$9$lambda$8;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue5);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel52 = foreignTaxFormUserDetailViewModel4;
            Modifier modifier42 = companion;
            ForeignTaxFormUserInfoLayout(modifier42, ForeignTaxFormUserScreen$lambda$02, source, function12, function02, (Function0) rememberedValue5, onAlreadySubmit, startRestartGroup, ((i3 << 6) & 3670016) | (i3 & 910), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
            modifier3 = modifier42;
            foreignTaxFormUserDetailViewModel3 = foreignTaxFormUserDetailViewModel52;
        } else {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            foreignTaxFormUserDetailViewModel3 = foreignTaxFormUserDetailViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserScreen$lambda$10;
                    ForeignTaxFormUserScreen$lambda$10 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen$lambda$10(Modifier.this, foreignTaxFormUserDetailViewModel3, source, onConfirmDetail, onAlreadySubmit, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserScreen$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserScreen$lambda$2$lambda$1(ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel) {
        foreignTaxFormUserDetailViewModel.loadData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserScreen$lambda$9$lambda$8(ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel) {
        foreignTaxFormUserDetailViewModel.onIntent(ForeignTaxUserDetailIntent.OnConfirmDetail.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserScreen$lambda$7$lambda$6(ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel) {
        foreignTaxFormUserDetailViewModel.onIntent(ForeignTaxUserDetailIntent.OnRetry.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserScreen$lambda$5$lambda$4(ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel, boolean z) {
        foreignTaxFormUserDetailViewModel.onIntent(new ForeignTaxUserDetailIntent.OnUserAcceptForm(z));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0700  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ForeignTaxFormUserInfoLayout(Modifier modifier, final ForeignTaxUserDetailState state, ForeignTaxFormActivity.ForeignTaxSource source, final Function1<? super Boolean, Unit> onFormCheckChange, final Function0<Unit> onRetry, Function0<Unit> onMoveOn, Function0<Unit> onAlreadySubmit, Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function0;
        final Function0<Unit> function02;
        final ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource;
        final Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onFormCheckChange, "onFormCheckChange");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Intrinsics.checkNotNullParameter(onMoveOn, "onMoveOn");
        Intrinsics.checkNotNullParameter(onAlreadySubmit, "onAlreadySubmit");
        Composer startRestartGroup = composer.startRestartGroup(-1676082471);
        ComposerKt.sourceInformation(startRestartGroup, "C(ForeignTaxFormUserInfoLayout)N(modifier,state,source,onFormCheckChange,onRetry,onMoveOn,onAlreadySubmit)102@4053L7,103@4085L109,105@4200L6221:ForeignTaxFormUserScreen.kt#opefer");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(source.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onFormCheckChange) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onRetry) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onMoveOn) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onAlreadySubmit) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            function0 = onAlreadySubmit;
            function02 = onMoveOn;
            foreignTaxSource = source;
            startRestartGroup.skipToGroupEnd();
            companion = modifier;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1676082471, i3, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoLayout (ForeignTaxFormUserScreen.kt:101)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -102506394, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            boolean z = (i3 & b.p) == 32 || ((i3 & 64) != 0 && startRestartGroup.changed(state));
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                ForeignTaxUserDetailState.UserDetail userDetail = state instanceof ForeignTaxUserDetailState.UserDetail ? (ForeignTaxUserDetailState.UserDetail) state : null;
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(userDetail != null ? userDetail.getFormIsAccepted() : false), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            int i5 = i3;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), start, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1807543390, "C108@4353L21,106@4281L4552,186@8909L1506,186@8843L1572:ForeignTaxFormUserScreen.kt#opefer");
            Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, PaddingKt.m1221padding3ABfNKs(ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1616179038, "C:ForeignTaxFormUserScreen.kt#opefer");
            if (Intrinsics.areEqual(state, ForeignTaxUserDetailState.Error.INSTANCE)) {
                startRestartGroup.startReplaceGroup(1616127856);
                ComposerKt.sourceInformation(startRestartGroup, "121@5066L20,113@4537L589");
                Modifier then = companion.then(ColumnScope.weight$default(columnScopeInstance2, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 1.0f, false, 2, null));
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1576170169, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
                boolean z2 = (i5 & 57344) == 16384;
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$14$lambda$13;
                            ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$14$lambda$13 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$14$lambda$13(Function0.this);
                            return ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$14$lambda$13;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, (Function0) rememberedValue2, 1, null), then, 0, startRestartGroup, EmptyStateData.Error.$stable, 4);
                startRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(state, ForeignTaxUserDetailState.Loading.INSTANCE)) {
                startRestartGroup.startReplaceGroup(1616761279);
                ComposerKt.sourceInformation(startRestartGroup, "126@5203L374");
                Modifier weight$default2 = ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, startRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor3);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 494803116, "C133@5528L27:ForeignTaxFormUserScreen.kt#opefer");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
                startRestartGroup = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endReplaceGroup();
            } else if (state instanceof ForeignTaxUserDetailState.UserDetail) {
                startRestartGroup.startReplaceGroup(1617265773);
                ComposerKt.sourceInformation(startRestartGroup, "138@5758L10,138@5796L6,138@5678L144,139@5843L9,140@5956L10,140@5997L6,140@5873L154,141@6048L10,142@6079L101,143@6201L10,144@6232L132,145@6385L10,146@6416L134,147@6571L10,148@6602L97,149@6720L10,153@7009L95,150@6751L375");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13653getDocumentW8benFlowTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH4(), startRestartGroup, 0, 0, 65530);
                SpacersKt.Spacer8(startRestartGroup, 0);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13652getDocumentW8benFlowSubtitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
                SpacersKt.Spacer24(startRestartGroup, 0);
                ForeignTaxUserDetailState.UserDetail userDetail2 = (ForeignTaxUserDetailState.UserDetail) state;
                UserForeignItem(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13633getDocumentW8benFlowConfirmNameJxLJQgU(), new MfSParam[0]), userDetail2.getName(), startRestartGroup, 0, 1);
                SpacersKt.Spacer16(startRestartGroup, 0);
                UserForeignItem(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13632getDocumentW8benFlowConfirmCitizenshipJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.smithers(userDetail2.getCitizenshipKey(), new MfSParam[0]), startRestartGroup, 0, 1);
                SpacersKt.Spacer16(startRestartGroup, 0);
                UserForeignItem(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13634getDocumentW8benFlowConfirmTaxResidenceJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.smithers(userDetail2.getTaxResidenceKey(), new MfSParam[0]), startRestartGroup, 0, 1);
                SpacersKt.Spacer16(startRestartGroup, 0);
                UserForeignItem(null, MfS.INSTANCE.smithers(userDetail2.getNinLabelKey(), new MfSParam[0]), MfS.INSTANCE.smithers(userDetail2.getNinValueKey(), new MfSParam[0]), startRestartGroup, 0, 1);
                SpacersKt.Spacer16(startRestartGroup, 0);
                String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13631getDocumentW8benFlowConfirmCheckboxMarkdownJxLJQgU(), new MfSParam[0]);
                CheckboxState checkboxState = ForeignTaxFormUserInfoLayout$lambda$12(mutableState) ? CheckboxState.Filled : CheckboxState.Empty;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1576232420, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState) | ((i5 & 7168) == 2048);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$17$lambda$16;
                            ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$17$lambda$16 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$17$lambda$16(Function1.this, mutableState);
                            return ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$17$lambda$16;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TickersKt.CheckboxMarkdown(mo10998smithersCeaDx_A4, (Function0) rememberedValue3, null, false, null, null, checkboxState, startRestartGroup, 0, 60);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            } else {
                if (!Intrinsics.areEqual(state, ForeignTaxUserDetailState.AlreadySubmitted.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(1576155461);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(1576240294);
                ComposerKt.sourceInformation(startRestartGroup, "161@7312L171,162@7516L389,170@7937L802,159@7208L1601");
                foreignTaxSource = source;
                function0 = onAlreadySubmit;
                ResultScreenContentKt.ResultScreenContent(ComposableSingletons$ForeignTaxFormUserScreenKt.INSTANCE.getLambda$631145353$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(942536424, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$18;
                        ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$18 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$18(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$18;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1253927495, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$19;
                        ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$19 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$19(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$19;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1349125142, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22;
                        ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22(ForeignTaxFormActivity.ForeignTaxSource.this, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22;
                    }
                }, startRestartGroup, 54), ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 3510, 0);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                function02 = onMoveOn;
                Composer composer2 = startRestartGroup;
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, state instanceof ForeignTaxUserDetailState.UserDetail, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-881617497, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$29;
                        ForeignTaxFormUserInfoLayout$lambda$30$lambda$29 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$29(ForeignTaxUserDetailState.this, smithersContext, function02, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return ForeignTaxFormUserInfoLayout$lambda$30$lambda$29;
                    }
                }, startRestartGroup, 54), composer2, 1572870, 30);
                startRestartGroup = composer2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            foreignTaxSource = source;
            function0 = onAlreadySubmit;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            function02 = onMoveOn;
            Composer composer22 = startRestartGroup;
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, state instanceof ForeignTaxUserDetailState.UserDetail, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-881617497, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$29;
                    ForeignTaxFormUserInfoLayout$lambda$30$lambda$29 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$29(ForeignTaxUserDetailState.this, smithersContext, function02, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ForeignTaxFormUserInfoLayout$lambda$30$lambda$29;
                }
            }, startRestartGroup, 54), composer22, 1572870, 30);
            startRestartGroup = composer22;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            final ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource2 = foreignTaxSource;
            final Function0<Unit> function03 = function02;
            final Function0<Unit> function04 = function0;
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoLayout$lambda$31;
                    ForeignTaxFormUserInfoLayout$lambda$31 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$31(Modifier.this, state, foreignTaxSource2, onFormCheckChange, onRetry, function03, function04, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoLayout$lambda$31;
                }
            });
        }
    }

    private static final boolean ForeignTaxFormUserInfoLayout$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$14$lambda$13(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$17$lambda$16(Function1 function1, MutableState mutableState) {
        function1.invoke(Boolean.valueOf(!ForeignTaxFormUserInfoLayout$lambda$12(mutableState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$18(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C161@7417L10,161@7455L6,161@7314L167:ForeignTaxFormUserScreen.kt#opefer");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(942536424, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoLayout.<anonymous>.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:161)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13628getDocumentW8benFlowAlreadyCompletedTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$19(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C165@7701L10,166@7770L6,163@7542L341:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1253927495, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoLayout.<anonymous>.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:163)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13627getDocumentW8benFlowAlreadyCompletedDescriptionJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22(ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, final Function0 function0, ColumnScope ResultScreenContent, Composer composer, int i) {
        String m13905getGenericCtaGoToDashboardJxLJQgU;
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer, "C177@8636L80,177@8512L205:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1349125142, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoLayout.<anonymous>.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:171)");
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[foreignTaxSource.ordinal()];
            if (i2 == 1) {
                m13905getGenericCtaGoToDashboardJxLJQgU = MfSSmithersKey.INSTANCE.m13905getGenericCtaGoToDashboardJxLJQgU();
            } else if (i2 == 2) {
                m13905getGenericCtaGoToDashboardJxLJQgU = MfSSmithersKey.INSTANCE.m13905getGenericCtaGoToDashboardJxLJQgU();
            } else {
                if (i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                m13905getGenericCtaGoToDashboardJxLJQgU = MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU();
            }
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(m13905getGenericCtaGoToDashboardJxLJQgU, new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -570839482, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22$lambda$21$lambda$20;
                        ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22$lambda$21$lambda$20 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22$lambda$21$lambda$20(Function0.this);
                        return ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(m12700smithersCeaDx_A, fillMaxWidth$default, primary, null, null, null, false, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$23$lambda$22$lambda$21$lambda$20(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$29(final ForeignTaxUserDetailState foreignTaxUserDetailState, final SmithersContext smithersContext, final Function0 function0, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C187@8990L6,187@9022L1383,187@8923L1482:ForeignTaxFormUserScreen.kt#opefer");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-881617497, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoLayout.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:187)");
        }
        SurfaceKt.m2553SurfaceFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-402698525, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28;
                ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28(ForeignTaxUserDetailState.this, smithersContext, function0, (Composer) obj, ((Integer) obj2).intValue());
                return ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28;
            }
        }, composer, 54), composer, 1572870, 58);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28(final ForeignTaxUserDetailState foreignTaxUserDetailState, SmithersContext smithersContext, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C188@9040L1351:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-402698525, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoLayout.<anonymous>.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:188)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1530000815, "C189@9152L43,190@9233L155,193@9409L434,207@10209L10,208@10274L6,202@9864L509:ForeignTaxFormUserScreen.kt#opefer");
            DividerKt.m2371DivideroMI9zvI(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0.0f, 0.0f, composer, 6, 14);
            ComposerKt.sourceInformationMarkerStart(composer, -1019184664, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            boolean changed = composer.changed(foreignTaxUserDetailState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28$lambda$27$lambda$25$lambda$24;
                        ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28$lambda$27$lambda$25$lambda$24 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28$lambda$27$lambda$25$lambda$24(ForeignTaxUserDetailState.this);
                        return Boolean.valueOf(ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28$lambda$27$lambda$25$lambda$24);
                    }
                });
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13635getDocumentW8benFlowCtaConfirmJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26((State) rememberedValue), false, function0, composer, ButtonSimpleStyle.Primary.$stable << 6, 184);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13638getDocumentW8benFlowDisclaimerJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 2, null), 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65016);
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
    public static final boolean ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28$lambda$27$lambda$25$lambda$24(ForeignTaxUserDetailState foreignTaxUserDetailState) {
        ForeignTaxUserDetailState.UserDetail userDetail = foreignTaxUserDetailState instanceof ForeignTaxUserDetailState.UserDetail ? (ForeignTaxUserDetailState.UserDetail) foreignTaxUserDetailState : null;
        return userDetail != null && userDetail.getFormIsAccepted();
    }

    private static final void UserForeignItem(Modifier modifier, final String str, final String str2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(-422788910);
        ComposerKt.sourceInformation(startRestartGroup, "C(UserForeignItem)N(modifier,label,value)219@10532L951:ForeignTaxFormUserScreen.kt#opefer");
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
            i3 |= startRestartGroup.changed(str2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-422788910, i3, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.UserForeignItem (ForeignTaxFormUserScreen.kt:218)");
            }
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, start, startRestartGroup, 48);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 34563412, "C224@10737L10,224@10778L6,224@10702L102,228@10910L6,231@11040L6,232@11079L398,225@10813L664:ForeignTaxFormUserScreen.kt#opefer");
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), composer2, (i3 >> 3) & 14, 0, 65530);
            SurfaceKt.m2553SurfaceFjzlyU(null, new MoneyfarmShapes(null, null, null, null, 15, null).getSmall(), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), 0L, BorderStrokeKt.m676BorderStrokecXLIe8U(Dp.m8848constructorimpl(1), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getInterface().getNeutral().m12587getRegular0d7_KjU()), 0.0f, ComposableLambdaKt.rememberComposableLambda(-1834113916, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UserForeignItem$lambda$33$lambda$32;
                    UserForeignItem$lambda$33$lambda$32 = ForeignTaxFormUserScreenKt.UserForeignItem$lambda$33$lambda$32(str2, (Composer) obj, ((Integer) obj2).intValue());
                    return UserForeignItem$lambda$33$lambda$32;
                }
            }, composer2, 54), composer2, 1572864, 41);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UserForeignItem$lambda$34;
                    UserForeignItem$lambda$34 = ForeignTaxFormUserScreenKt.UserForeignItem$lambda$34(Modifier.this, str, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return UserForeignItem$lambda$34;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserForeignItem$lambda$33$lambda$32(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C238@11371L10,239@11428L6,233@11093L374:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1834113916, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.UserForeignItem.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:233)");
            }
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1224paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void ForeignTaxFormUserInfoPreviewDark(@PreviewParameter(provider = ForeignTaxFormUserScreenProvider.class) final ForeignTaxUserDetailState foreignTaxUserDetailState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(664295921);
        ComposerKt.sourceInformation(startRestartGroup, "C(ForeignTaxFormUserInfoPreviewDark)N(state)248@11733L355,248@11718L370:ForeignTaxFormUserScreen.kt#opefer");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(foreignTaxUserDetailState) : startRestartGroup.changedInstance(foreignTaxUserDetailState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(664295921, i2, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoPreviewDark (ForeignTaxFormUserScreen.kt:247)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1994752403, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewDark$lambda$44;
                    ForeignTaxFormUserInfoPreviewDark$lambda$44 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewDark$lambda$44(ForeignTaxUserDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewDark$lambda$44;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewDark$lambda$45;
                    ForeignTaxFormUserInfoPreviewDark$lambda$45 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewDark$lambda$45(ForeignTaxUserDetailState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewDark$lambda$45;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewDark$lambda$44(final ForeignTaxUserDetailState foreignTaxUserDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C249@11759L323,249@11743L339:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1994752403, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoPreviewDark.<anonymous> (ForeignTaxFormUserScreen.kt:249)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(923407693, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43;
                    ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43(ForeignTaxUserDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43$lambda$36$lambda$35(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43(ForeignTaxUserDetailState foreignTaxUserDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C252@11870L2,254@11931L2,253@11901L2,255@11969L2,250@11773L299:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(923407693, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoPreviewDark.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:250)");
            }
            ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource = ForeignTaxFormActivity.ForeignTaxSource.FROM_INSTRUMENT_PAGE;
            ComposerKt.sourceInformationMarkerStart(composer, -1663433745, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43$lambda$36$lambda$35;
                        ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43$lambda$36$lambda$35 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43$lambda$36$lambda$35(((Boolean) obj).booleanValue());
                        return ForeignTaxFormUserInfoPreviewDark$lambda$44$lambda$43$lambda$36$lambda$35;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1663431793, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1663432753, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1663430577, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ForeignTaxFormUserInfoLayout(null, foreignTaxUserDetailState, foreignTaxSource, function1, function0, function02, (Function0) rememberedValue4, composer, 1797504, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void ForeignTaxFormUserInfoPreviewLight(@PreviewParameter(provider = ForeignTaxFormUserScreenProvider.class) final ForeignTaxUserDetailState foreignTaxUserDetailState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-345143523);
        ComposerKt.sourceInformation(startRestartGroup, "C(ForeignTaxFormUserInfoPreviewLight)N(state)265@12338L355,265@12323L370:ForeignTaxFormUserScreen.kt#opefer");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(foreignTaxUserDetailState) : startRestartGroup.changedInstance(foreignTaxUserDetailState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-345143523, i2, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoPreviewLight (ForeignTaxFormUserScreen.kt:264)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1171262943, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewLight$lambda$55;
                    ForeignTaxFormUserInfoPreviewLight$lambda$55 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewLight$lambda$55(ForeignTaxUserDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewLight$lambda$55;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewLight$lambda$56;
                    ForeignTaxFormUserInfoPreviewLight$lambda$56 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewLight$lambda$56(ForeignTaxUserDetailState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewLight$lambda$56;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewLight$lambda$55(final ForeignTaxUserDetailState foreignTaxUserDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C266@12364L323,266@12348L339:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1171262943, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoPreviewLight.<anonymous> (ForeignTaxFormUserScreen.kt:266)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-902613183, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54;
                    ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54(ForeignTaxUserDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54$lambda$47$lambda$46(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54(ForeignTaxUserDetailState foreignTaxUserDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C269@12475L2,271@12536L2,270@12506L2,272@12574L2,267@12378L299:ForeignTaxFormUserScreen.kt#opefer");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-902613183, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserInfoPreviewLight.<anonymous>.<anonymous> (ForeignTaxFormUserScreen.kt:267)");
            }
            ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource = ForeignTaxFormActivity.ForeignTaxSource.FROM_INSTRUMENT_PAGE;
            ComposerKt.sourceInformationMarkerStart(composer, 172128483, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54$lambda$47$lambda$46;
                        ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54$lambda$47$lambda$46 = ForeignTaxFormUserScreenKt.ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54$lambda$47$lambda$46(((Boolean) obj).booleanValue());
                        return ForeignTaxFormUserInfoPreviewLight$lambda$55$lambda$54$lambda$47$lambda$46;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 172130435, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 172129475, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 172131651, "CC(remember):ForeignTaxFormUserScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ForeignTaxFormUserInfoLayout(null, foreignTaxUserDetailState, foreignTaxSource, function1, function0, function02, (Function0) rememberedValue4, composer, 1797504, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final ForeignTaxUserDetailState ForeignTaxFormUserScreen$lambda$0(State<? extends ForeignTaxUserDetailState> state) {
        return state.getValue();
    }

    private static final boolean ForeignTaxFormUserInfoLayout$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
