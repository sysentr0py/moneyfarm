package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentTradingUiState;
import com.moneyfarm.sections.instrument.trading.model.EtpAlert;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.InputNumericField;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: InstrumentDetailTradingScreen.kt */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u001aê\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u001e\u001aO\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010%\u001a#\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010*\u001a3\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\u0010/\u001a5\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\u00105\u001a\r\u00107\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u00109\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u0010:\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u0010;\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u0010<\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u0010=\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u0010>\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u0010?\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\u001a\r\u0010@\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00108\"\u000e\u00106\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"InstrumentDetailTradingScreen", "", "state", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState;", "onToolbarAction", "Lkotlin/Function0;", "onSegmentChange", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "onQuantityChange", "Ljava/math/BigDecimal;", "onAmountChange", "onFxRateInfoClick", "", "Lkotlin/ParameterName;", "name", "fxRate", "onTradingRulesInfoClick", "onBondEstimationInfoClick", "onPriceSelectorClick", "onExpireSelectorClick", "onErrorActionClick", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;", "onBuySellMax", "onSendClick", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TopBar", "toolbarState", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ToolbarState;", "onAction", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ToolbarState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InputField", "modifier", "Landroidx/compose/ui/Modifier;", "type", "inputField", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InputField;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$InputField;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ShimmerTextWithIcon", "shimmerTextWithIcon", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ShimmerTextWithIcon;", "onInfoClick", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ShimmerTextWithIcon;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ErrorAlert", "errorType", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ErrorModel;", "onCtaClick", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentTradingUiState$ErrorModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Selector", "text", "icon", "Lcom/moneyfarm/ds/IconInterface;", "onClick", "(Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "baseInstrumentTradingUiState", "InstrumentDetailTradingMarketPreview", "(Landroidx/compose/runtime/Composer;I)V", "InstrumentDetailTradingRecurringPreview", "InstrumentDetailTradingRecurringUpdatePreview", "InstrumentDetailTradingLimitPreview", "TopBarPreview", "TopBarWithCtaPreview", "InputFieldUnitPreview", "InputFieldAmountPreview", "ErrorAlertPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingScreenKt {
    private static final InstrumentTradingUiState baseInstrumentTradingUiState;

    /* compiled from: InstrumentDetailTradingScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentTradingInputTypeUI.values().length];
            try {
                iArr[InstrumentTradingInputTypeUI.Unit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentTradingInputTypeUI.Amount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorAlert$lambda$57(InstrumentTradingUiState.ErrorModel errorModel, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ErrorAlert(errorModel, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorAlertPreview$lambda$71(int i, Composer composer, int i2) {
        ErrorAlertPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputField$lambda$51(Modifier modifier, InstrumentTradingInputTypeUI instrumentTradingInputTypeUI, InstrumentTradingUiState.InputField inputField, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        InputField(modifier, instrumentTradingInputTypeUI, inputField, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputFieldAmountPreview$lambda$70(int i, Composer composer, int i2) {
        InputFieldAmountPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputFieldUnitPreview$lambda$69(int i, Composer composer, int i2) {
        InputFieldUnitPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingLimitPreview$lambda$66(int i, Composer composer, int i2) {
        InstrumentDetailTradingLimitPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingMarketPreview$lambda$63(int i, Composer composer, int i2) {
        InstrumentDetailTradingMarketPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingRecurringPreview$lambda$64(int i, Composer composer, int i2) {
        InstrumentDetailTradingRecurringPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingRecurringUpdatePreview$lambda$65(int i, Composer composer, int i2) {
        InstrumentDetailTradingRecurringUpdatePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$34(InstrumentTradingUiState instrumentTradingUiState, Function0 function0, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function1 function15, Function0 function06, Function0 function07, int i, int i2, Composer composer, int i3) {
        InstrumentDetailTradingScreen(instrumentTradingUiState, function0, function1, function12, function13, function14, function02, function03, function04, function05, function15, function06, function07, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Selector$lambda$62(String str, IconInterface iconInterface, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Selector(str, iconInterface, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShimmerTextWithIcon$lambda$53(InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon, Function0 function0, int i, Composer composer, int i2) {
        ShimmerTextWithIcon(shimmerTextWithIcon, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBar$lambda$38(InstrumentTradingUiState.ToolbarState toolbarState, Function0 function0, int i, Composer composer, int i2) {
        TopBar(toolbarState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBarPreview$lambda$67(int i, Composer composer, int i2) {
        TopBarPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBarWithCtaPreview$lambda$68(int i, Composer composer, int i2) {
        TopBarWithCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InstrumentDetailTradingScreen(final InstrumentTradingUiState state, final Function0<Unit> onToolbarAction, final Function1<? super InstrumentTradingInputTypeUI, Unit> onSegmentChange, final Function1<? super BigDecimal, Unit> onQuantityChange, final Function1<? super BigDecimal, Unit> onAmountChange, final Function1<? super String, Unit> onFxRateInfoClick, final Function0<Unit> onTradingRulesInfoClick, final Function0<Unit> onBondEstimationInfoClick, final Function0<Unit> onPriceSelectorClick, final Function0<Unit> onExpireSelectorClick, final Function1<? super InstrumentAlertErrorTypeUI, Unit> onErrorActionClick, final Function0<Unit> onBuySellMax, final Function0<Unit> onSendClick, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onToolbarAction, "onToolbarAction");
        Intrinsics.checkNotNullParameter(onSegmentChange, "onSegmentChange");
        Intrinsics.checkNotNullParameter(onQuantityChange, "onQuantityChange");
        Intrinsics.checkNotNullParameter(onAmountChange, "onAmountChange");
        Intrinsics.checkNotNullParameter(onFxRateInfoClick, "onFxRateInfoClick");
        Intrinsics.checkNotNullParameter(onTradingRulesInfoClick, "onTradingRulesInfoClick");
        Intrinsics.checkNotNullParameter(onBondEstimationInfoClick, "onBondEstimationInfoClick");
        Intrinsics.checkNotNullParameter(onPriceSelectorClick, "onPriceSelectorClick");
        Intrinsics.checkNotNullParameter(onExpireSelectorClick, "onExpireSelectorClick");
        Intrinsics.checkNotNullParameter(onErrorActionClick, "onErrorActionClick");
        Intrinsics.checkNotNullParameter(onBuySellMax, "onBuySellMax");
        Intrinsics.checkNotNullParameter(onSendClick, "onSendClick");
        Composer startRestartGroup = composer.startRestartGroup(984579862);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailTradingScreen)N(state,onToolbarAction,onSegmentChange,onQuantityChange,onAmountChange,onFxRateInfoClick,onTradingRulesInfoClick,onBondEstimationInfoClick,onPriceSelectorClick,onExpireSelectorClick,onErrorActionClick,onBuySellMax,onSendClick)81@3627L73,84@3707L6902,79@3548L7061:InstrumentDetailTradingScreen.kt#ktw3la");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onToolbarAction) ? 32 : 16;
        }
        int i8 = i3;
        if ((i & 384) == 0) {
            i4 = i8 | (startRestartGroup.changedInstance(onSegmentChange) ? 256 : 128);
        } else {
            i4 = i8;
        }
        int i9 = i4;
        if ((i & 3072) == 0) {
            i5 = i9 | (startRestartGroup.changedInstance(onQuantityChange) ? 2048 : 1024);
        } else {
            i5 = i9;
        }
        int i10 = i5;
        if ((i & 24576) == 0) {
            i6 = i10 | (startRestartGroup.changedInstance(onAmountChange) ? 16384 : 8192);
        } else {
            i6 = i10;
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i6 |= startRestartGroup.changedInstance(onFxRateInfoClick) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i6 |= startRestartGroup.changedInstance(onTradingRulesInfoClick) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i6 |= startRestartGroup.changedInstance(onBondEstimationInfoClick) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i6 |= startRestartGroup.changedInstance(onPriceSelectorClick) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((i & 805306368) == 0) {
            i6 |= startRestartGroup.changedInstance(onExpireSelectorClick) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
        }
        if ((i2 & 6) == 0) {
            i7 = i2 | (startRestartGroup.changedInstance(onErrorActionClick) ? 4 : 2);
        } else {
            i7 = i2;
        }
        if ((i2 & 48) == 0) {
            i7 |= startRestartGroup.changedInstance(onBuySellMax) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i7 |= startRestartGroup.changedInstance(onSendClick) ? 256 : 128;
        }
        int i11 = i7;
        if (!startRestartGroup.shouldExecute(((i6 & 306783379) == 306783378 && (i11 & 147) == 146) ? false : true, i6 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(984579862, i6, i11, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreen (InstrumentDetailTradingScreen.kt:78)");
            }
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(WindowInsetsKt.m1300WindowInsetsa9UjIt4$default(Dp.m8848constructorimpl(0), 0.0f, 0.0f, 0.0f, 14, null), null, null, ComposableLambdaKt.rememberComposableLambda(-2035997995, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingScreen$lambda$0;
                    InstrumentDetailTradingScreen$lambda$0 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$0(InstrumentTradingUiState.this, onToolbarAction, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingScreen$lambda$0;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(512310350, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentDetailTradingScreen$lambda$33;
                    InstrumentDetailTradingScreen$lambda$33 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33(InstrumentTradingUiState.this, onSendClick, onFxRateInfoClick, onSegmentChange, onQuantityChange, onAmountChange, onTradingRulesInfoClick, onBondEstimationInfoClick, onBuySellMax, onErrorActionClick, onPriceSelectorClick, onExpireSelectorClick, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentDetailTradingScreen$lambda$33;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262134);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingScreen$lambda$34;
                    InstrumentDetailTradingScreen$lambda$34 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$34(InstrumentTradingUiState.this, onToolbarAction, onSegmentChange, onQuantityChange, onAmountChange, onFxRateInfoClick, onTradingRulesInfoClick, onBondEstimationInfoClick, onPriceSelectorClick, onExpireSelectorClick, onErrorActionClick, onBuySellMax, onSendClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingScreen$lambda$34;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$0(InstrumentTradingUiState instrumentTradingUiState, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C82@3641L49:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2035997995, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreen.<anonymous> (InstrumentDetailTradingScreen.kt:82)");
            }
            TopBar(instrumentTradingUiState.getToolbar(), function0, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v9 */
    public static final Unit InstrumentDetailTradingScreen$lambda$33(final InstrumentTradingUiState instrumentTradingUiState, Function0 function0, final Function1 function1, final Function1 function12, final Function1 function13, final Function1 function14, final Function0 function02, final Function0 function03, final Function0 function04, final Function1 function15, final Function0 function05, final Function0 function06, PaddingValues it, Composer composer, int i) {
        int i2;
        String str;
        ColumnScopeInstance columnScopeInstance;
        String str2;
        String str3;
        Object obj;
        float f;
        Object obj2;
        float f2;
        ?? r11;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer2, "CN(it)85@3717L6886:InstrumentDetailTradingScreen.kt#ktw3la");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changed(it) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(512310350, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreen.<anonymous> (InstrumentDetailTradingScreen.kt:85)");
            }
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, it);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, padding);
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
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 876080022, "C104@4276L21,99@4074L6235,215@10322L10,216@10345L248:InstrumentDetailTradingScreen.kt#ktw3la");
            EtpAlert etpAlert = instrumentTradingUiState.getEtpAlert();
            if (etpAlert == null) {
                composer2.startReplaceGroup(875892873);
                composer2.endReplaceGroup();
                str3 = "C89@4557L9:Column.kt#2w3rfo";
                columnScopeInstance = columnScopeInstance2;
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                obj = null;
                f = 0.0f;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            } else {
                composer2.startReplaceGroup(875892874);
                ComposerKt.sourceInformation(composer2, "*91@3847L199");
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                columnScopeInstance = columnScopeInstance2;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str3 = "C89@4557L9:Column.kt#2w3rfo";
                obj = null;
                f = 0.0f;
                AlertKt.Alert(null, etpAlert.getMessage(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), etpAlert.getStyle(), null, false, composer2, 390, 48);
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(columnScopeInstance.weight(SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), f, 1, obj), 1.0f, false), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, verticalScroll$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str3);
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 2073226109, "C119@4901L227,125@5157L38,126@5231L703,118@4856L1096,142@6062L4233,142@5969L4326:InstrumentDetailTradingScreen.kt#ktw3la");
            String recurringPlanHeaderMessage = instrumentTradingUiState.getRecurringPlanHeaderMessage();
            if (recurringPlanHeaderMessage == null) {
                composer2.startReplaceGroup(2073079725);
                composer2.endReplaceGroup();
                f2 = f;
                obj2 = obj;
            } else {
                composer2.startReplaceGroup(2073079726);
                ComposerKt.sourceInformation(composer2, "*107@4430L10,107@4471L6,107@4391L110");
                obj2 = obj;
                f2 = f;
                TextKt.m2626Text4IGK_g(recurringPlanHeaderMessage, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
                composer2 = composer;
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            MarketAlertModel marketAlertModel = instrumentTradingUiState.getMarketAlertModel();
            if (marketAlertModel == null) {
                composer2.startReplaceGroup(2073277009);
                composer2.endReplaceGroup();
                r11 = 1;
            } else {
                composer2.startReplaceGroup(2073277010);
                ComposerKt.sourceInformation(composer2, "*110@4595L225");
                r11 = 1;
                AlertKt.Alert(marketAlertModel.getText(), marketAlertModel.getMessage(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, 1, obj2), marketAlertModel.getStyle(), null, false, composer2, 384, 48);
                Unit unit5 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
            }
            InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(61421362, r11, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$4;
                    InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$4 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$4(InstrumentTradingUiState.this, (BoxScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    return InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$4;
                }
            }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1175397668, r11, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$5;
                    InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$5 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$5(InstrumentTradingUiState.this, (Composer) obj3, ((Integer) obj4).intValue());
                    return InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$5;
                }
            }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1761540259, r11, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11;
                    InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11(InstrumentTradingUiState.this, function1, (Composer) obj3, ((Integer) obj4).intValue());
                    return InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11;
                }
            }, composer2, 54), null, composer, 438, 8);
            CardSimpleKt.CardSimple(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 13, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1682298836, r11, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30;
                    InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30(InstrumentTradingUiState.this, function12, function13, function14, function02, function03, function04, function15, function05, function06, (Composer) obj3, ((Integer) obj4).intValue());
                    return InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30;
                }
            }, composer, 54), composer, 3120, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacersKt.Spacer24(composer, 0);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(instrumentTradingUiState.getSendLabel(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r11, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), null, null, null, null, instrumentTradingUiState.getSendEnabled(), false, function0, composer, 0, 188);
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
    public static final Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$4(InstrumentTradingUiState instrumentTradingUiState, BoxScope InstrumentHeader, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InstrumentHeader, "$this$InstrumentHeader");
        ComposerKt.sourceInformation(composer, "C120@4927L179:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(61421362, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingScreen.kt:120)");
            }
            InstrumentHeaderKt.InstrumentHeaderLogo(instrumentTradingUiState.getInstrumentHeading().getLogoUrl(), instrumentTradingUiState.getInstrumentHeading().getLogoPlaceholderRes(), null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$5(InstrumentTradingUiState instrumentTradingUiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@5159L34:InstrumentDetailTradingScreen.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1175397668, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingScreen.kt:125)");
            }
            TextKt.m2626Text4IGK_g(instrumentTradingUiState.getInstrumentHeading().getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11(InstrumentTradingUiState instrumentTradingUiState, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@5257L655:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1761540259, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingScreen.kt:127)");
            }
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, start, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -550985127, "C131@5479L41:InstrumentDetailTradingScreen.kt#ktw3la");
            TextKt.m2626Text4IGK_g(instrumentTradingUiState.getInstrumentHeading().getDescription(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            Composer composer2 = composer;
            final String fxRate = instrumentTradingUiState.getInstrumentHeading().getFxRate();
            if (fxRate == null) {
                composer2.startReplaceGroup(-550886146);
            } else {
                composer2.startReplaceGroup(-550886145);
                ComposerKt.sourceInformation(composer2, "*134@5630L226");
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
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
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -691526692, "C135@5672L12,136@5730L29,136@5721L101:InstrumentDetailTradingScreen.kt#ktw3la");
                TextKt.m2626Text4IGK_g(fxRate, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -299400242, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
                boolean changed = composer2.changed(function1) | composer2.changed(fxRate);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                            InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(Function1.this, fxRate);
                            return InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SimpleCardWithHeaderKt.InfoIcon((Function0) rememberedValue, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 2, null), composer2, 0, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30(InstrumentTradingUiState instrumentTradingUiState, final Function1 function1, Function1 function12, Function1 function13, Function0 function0, Function0 function02, final Function0 function03, Function1 function14, Function0 function04, Function0 function05, Composer composer, int i) {
        String str;
        FocusRequester focusRequester;
        String str2;
        String str3;
        char c;
        String str4;
        String str5;
        int i2;
        String str6;
        String str7;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C143@6084L4193:InstrumentDetailTradingScreen.kt#ktw3la");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1682298836, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailTradingScreen.kt:143)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -1421506420, "C144@6191L29,145@6286L85,145@6245L126,159@6991L567,170@7584L1584:InstrumentDetailTradingScreen.kt#ktw3la");
            ComposerKt.sourceInformationMarkerStart(composer2, 923972895, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new FocusRequester();
                composer2.updateRememberedValue(rememberedValue);
            }
            FocusRequester focusRequester2 = (FocusRequester) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            InstrumentTradingUiState.SegmentTradingMode segmentTradingMode = instrumentTradingUiState.getSegmentTradingMode();
            ComposerKt.sourceInformationMarkerStart(composer2, 923975991, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            InstrumentDetailTradingScreenKt$InstrumentDetailTradingScreen$2$1$2$6$1$1$1 rememberedValue2 = composer2.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new InstrumentDetailTradingScreenKt$InstrumentDetailTradingScreen$2$1$2$6$1$1$1(focusRequester2, null);
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.LaunchedEffect(segmentTradingMode, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer2, 0);
            if (instrumentTradingUiState.getSegmentTradingMode().isVisible()) {
                composer2.startReplaceGroup(-1421351824);
                ComposerKt.sourceInformation(composer2, "154@6818L121,150@6467L472");
                Variant.Secondary secondary = Variant.Secondary.INSTANCE;
                List<Pair<InstrumentTradingInputTypeUI, String>> available = instrumentTradingUiState.getSegmentTradingMode().getAvailable();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(available, 10));
                Iterator<T> it = available.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).getSecond());
                }
                ArrayList arrayList2 = arrayList;
                List<Pair<InstrumentTradingInputTypeUI, String>> available2 = instrumentTradingUiState.getSegmentTradingMode().getAvailable();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(available2, 10));
                Iterator<T> it2 = available2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((InstrumentTradingInputTypeUI) ((Pair) it2.next()).getFirst());
                }
                int indexOf = arrayList3.indexOf(instrumentTradingUiState.getSegmentTradingMode().getSelected());
                ComposerKt.sourceInformationMarkerStart(composer2, 923993051, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
                boolean changed = composer2.changed(function1);
                Object rememberedValue3 = composer2.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$17$lambda$16;
                            InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$17$lambda$16 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$17$lambda$16(Function1.this, ((Integer) obj).intValue());
                            return InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$17$lambda$16;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str = "C89@4557L9:Column.kt#2w3rfo";
                str2 = "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                focusRequester = focusRequester2;
                c = 12608;
                SegmentedControlKt.SegmentedControl(secondary, arrayList2, null, indexOf, (Function1) rememberedValue3, composer2, Variant.Secondary.$stable, 4);
            } else {
                str = "C89@4557L9:Column.kt#2w3rfo";
                focusRequester = focusRequester2;
                str2 = "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                c = 12608;
                composer2.startReplaceGroup(-1427754688);
            }
            composer2.endReplaceGroup();
            InputField(PaddingKt.m1225paddingqDBjuR0$default(FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), focusRequester), 0.0f, instrumentTradingUiState.getSegmentTradingMode().isVisible() ? Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() : Dp.m8848constructorimpl(0), 0.0f, 0.0f, 13, null), instrumentTradingUiState.getSegmentTradingMode().getSelected(), instrumentTradingUiState.getInputField(), function12, function13, composer2, 0, 0);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, top, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1225paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            String str8 = str3;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str8);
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
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -872170221, "C177@7948L587:InstrumentDetailTradingScreen.kt#ktw3la");
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str8);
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
            Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str);
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1870056707, "C179@8210L79:InstrumentDetailTradingScreen.kt#ktw3la");
            String minimumText = instrumentTradingUiState.getMinimumText();
            if (minimumText == null) {
                composer2.startReplaceGroup(1870064796);
                composer2.endReplaceGroup();
                i2 = 0;
                str5 = str8;
                str4 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                str6 = str;
                str7 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            } else {
                composer2.startReplaceGroup(1870064797);
                ComposerKt.sourceInformation(composer2, "*178@8110L6,178@8158L10,178@8078L97");
                str4 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                str5 = str8;
                i2 = 0;
                str6 = str;
                str7 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                TextKt.m2626Text4IGK_g(minimumText, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65530);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            ShimmerTextWithIcon(instrumentTradingUiState.getAvailableCash(), function0, composer2, i2);
            InstrumentTradingUiState.ShimmerTextWithIcon estimate = instrumentTradingUiState.getEstimate();
            if (estimate == null) {
                composer2.startReplaceGroup(1870331551);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1870331552);
                ComposerKt.sourceInformation(composer2, "*182@8404L67");
                ShimmerTextWithIcon(estimate, function02, composer2, i2);
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String buySellMaxLabel = instrumentTradingUiState.getBuySellMaxLabel();
            if (buySellMaxLabel == null) {
                composer2.startReplaceGroup(-871556144);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-871556143);
                ComposerKt.sourceInformation(composer2, "*188@8751L10,189@8829L6,192@9053L25,186@8635L477");
                TextStyle button = MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getButton();
                long m12367getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getAccent().getBase().getSecondary().m12367getRegular0d7_KjU();
                TextDecoration underline = TextDecoration.INSTANCE.getUnderline();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1878491745, str2);
                boolean changed2 = composer2.changed(function03);
                Object rememberedValue4 = composer2.rememberedValue();
                if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23$lambda$22$lambda$21;
                            InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23$lambda$22$lambda$21 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23$lambda$22$lambda$21(Function0.this);
                            return InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23$lambda$22$lambda$21;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextKt.m2626Text4IGK_g(buySellMaxLabel, ClickableKt.m687clickableoSLSa3U$default(companion2, false, null, null, null, (Function0) rememberedValue4, 15, null), m12367getRegular0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, underline, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, button, composer, 100663296, 0, 65272);
                composer2 = composer;
                Unit unit5 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            InstrumentTradingUiState.ErrorModel errorAlert = instrumentTradingUiState.getErrorAlert();
            if (errorAlert == null) {
                composer2.startReplaceGroup(-1418613161);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1418613160);
                ComposerKt.sourceInformation(composer2, "*196@9230L83");
                ErrorAlert(errorAlert, function14, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), composer2, 0, 0);
                Unit unit7 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            }
            if (instrumentTradingUiState.getLimitOrderPriceSelectorText() == null && instrumentTradingUiState.getLimitOrderExpirySelectorText() == null) {
                composer2.startReplaceGroup(-1427754688);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1418369717);
                ComposerKt.sourceInformation(composer2, "199@9464L765");
                Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, str4);
                MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str7);
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m1225paddingqDBjuR0$default2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str5);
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
                Updater.m5404setimpl(m5397constructorimpl4, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                }
                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str6);
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 2104561846, "C:InstrumentDetailTradingScreen.kt#ktw3la");
                String limitOrderPriceSelectorText = instrumentTradingUiState.getLimitOrderPriceSelectorText();
                if (limitOrderPriceSelectorText == null) {
                    composer2.startReplaceGroup(2104588411);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(2104588412);
                    ComposerKt.sourceInformation(composer2, "*201@9697L240");
                    Selector(limitOrderPriceSelectorText, HugeIcons.INSTANCE.getIcon("pencil-edit-02"), function04, null, composer2, HugeIcons.$stable << 3, 8);
                    Unit unit9 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                }
                String limitOrderExpirySelectorText = instrumentTradingUiState.getLimitOrderExpirySelectorText();
                if (limitOrderExpirySelectorText == null) {
                    composer2.startReplaceGroup(2104965464);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(2104965465);
                    ComposerKt.sourceInformation(composer2, "*208@10082L83");
                    Selector(limitOrderExpirySelectorText, HugeIcons.INSTANCE.getIcon("pencil-edit-02"), function05, null, composer2, HugeIcons.$stable << 3, 8);
                    Unit unit11 = Unit.INSTANCE;
                    composer.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$17$lambda$16(Function1 function1, int i) {
        function1.invoke(InstrumentTradingInputTypeUI.getEntries().get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingScreen$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23$lambda$22$lambda$21(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TopBar(final InstrumentTradingUiState.ToolbarState toolbarState, final Function0<Unit> onAction, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(toolbarState, "toolbarState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Composer startRestartGroup = composer.startRestartGroup(-1780200591);
        ComposerKt.sourceInformation(startRestartGroup, "C(TopBar)N(toolbarState,onAction)230@10796L92,236@10974L983,228@10726L1237:InstrumentDetailTradingScreen.kt#ktw3la");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(toolbarState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onAction) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1780200591, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TopBar (InstrumentDetailTradingScreen.kt:227)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1081018010, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TopBar$lambda$35;
                    TopBar$lambda$35 = InstrumentDetailTradingScreenKt.TopBar$lambda$35(InstrumentTradingUiState.ToolbarState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TopBar$lambda$35;
                }
            }, startRestartGroup, 54), null, WindowInsetsKt.m1300WindowInsetsa9UjIt4$default(Dp.m8848constructorimpl(0), 0.0f, 0.0f, 0.0f, 14, null), false, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.getLambda$2078131614$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(1887848199, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TopBar$lambda$37;
                    TopBar$lambda$37 = InstrumentDetailTradingScreenKt.TopBar$lambda$37(InstrumentTradingUiState.ToolbarState.this, onAction, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TopBar$lambda$37;
                }
            }, startRestartGroup, 54), null, startRestartGroup, 221190, 74);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TopBar$lambda$38;
                    TopBar$lambda$38 = InstrumentDetailTradingScreenKt.TopBar$lambda$38(InstrumentTradingUiState.ToolbarState.this, onAction, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TopBar$lambda$38;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBar$lambda$35(InstrumentTradingUiState.ToolbarState toolbarState, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1081018010, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TopBar.<anonymous> (InstrumentDetailTradingScreen.kt:231)");
            }
            if (Intrinsics.areEqual((Object) toolbarState.isToolbarWithCta(), (Object) false)) {
                composer2.startReplaceGroup(-523776142);
                ComposerKt.sourceInformation(composer2, "231@10854L24");
                TextKt.m2626Text4IGK_g(toolbarState.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(932039880);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBar$lambda$37(final InstrumentTradingUiState.ToolbarState toolbarState, Function0 function0, RowScope MfToolbar, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer2, "C:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1887848199, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TopBar.<anonymous> (InstrumentDetailTradingScreen.kt:237)");
            }
            if (!Intrinsics.areEqual((Object) toolbarState.isToolbarWithCta(), (Object) true)) {
                composer2.startReplaceGroup(-1721931909);
            } else {
                composer2.startReplaceGroup(-1710959769);
                ComposerKt.sourceInformation(composer2, "240@11141L164,246@11416L517,238@11049L884");
                ButtonKt.Button(function0, null, false, null, null, null, null, ButtonDefaults.INSTANCE.m2302buttonColorsro_MJ88(Color.INSTANCE.m6139getTransparent0d7_KjU(), 0L, Color.INSTANCE.m6139getTransparent0d7_KjU(), 0L, composer2, (ButtonDefaults.$stable << 12) | 390, 10), PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null), ComposableLambdaKt.rememberComposableLambda(1189816860, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit TopBar$lambda$37$lambda$36;
                        TopBar$lambda$37$lambda$36 = InstrumentDetailTradingScreenKt.TopBar$lambda$37$lambda$36(InstrumentTradingUiState.ToolbarState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return TopBar$lambda$37$lambda$36;
                    }
                }, composer2, 54), composer2, 905994240, b.n);
                composer2 = composer2;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBar$lambda$37$lambda$36(InstrumentTradingUiState.ToolbarState toolbarState, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C249@11542L10,250@11608L6,247@11438L228,252@11687L228:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1189816860, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TopBar.<anonymous>.<anonymous> (InstrumentDetailTradingScreen.kt:247)");
            }
            TextKt.m2626Text4IGK_g(toolbarState.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getBase().getSecondary().m12367getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getButton(), composer, 0, 0, 65530);
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("arrow-down-01"), toolbarState.getTitle(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), 0L, false, 0, composer, HugeIcons.$stable, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InputField(Modifier modifier, final InstrumentTradingInputTypeUI type, final InstrumentTradingUiState.InputField inputField, final Function1<? super BigDecimal, Unit> onQuantityChange, final Function1<? super BigDecimal, Unit> onAmountChange, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(inputField, "inputField");
        Intrinsics.checkNotNullParameter(onQuantityChange, "onQuantityChange");
        Intrinsics.checkNotNullParameter(onAmountChange, "onAmountChange");
        Composer startRestartGroup = composer.startRestartGroup(-1789576286);
        ComposerKt.sourceInformation(startRestartGroup, "C(InputField)N(modifier,type,inputField,onQuantityChange,onAmountChange):InstrumentDetailTradingScreen.kt#ktw3la");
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
            i3 |= startRestartGroup.changed(type.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(inputField) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onQuantityChange) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onAmountChange) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1789576286, i3, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InputField (InstrumentDetailTradingScreen.kt:270)");
            }
            int i5 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i5 == 1) {
                startRestartGroup.startReplaceGroup(-1795881430);
                ComposerKt.sourceInformation(startRestartGroup, "273@12309L717,287@13049L64,272@12284L872");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1795880785, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(inputField) | ((i3 & 7168) == 2048);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            CellFormItemInputAmount InputField$lambda$42$lambda$41;
                            InputField$lambda$42$lambda$41 = InstrumentDetailTradingScreenKt.InputField$lambda$42$lambda$41(InstrumentTradingUiState.InputField.this, onQuantityChange, (Context) obj);
                            return InputField$lambda$42$lambda$41;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Function1 function1 = (Function1) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1795857758, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(inputField);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit InputField$lambda$44$lambda$43;
                            InputField$lambda$44$lambda$43 = InstrumentDetailTradingScreenKt.InputField$lambda$44$lambda$43(InstrumentTradingUiState.InputField.this, (CellFormItemInputAmount) obj);
                            return InputField$lambda$44$lambda$43;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                AndroidView_androidKt.AndroidView(function1, modifier2, (Function1) rememberedValue2, startRestartGroup, (i3 << 3) & b.p, 0);
                startRestartGroup.endReplaceGroup();
            } else {
                if (i5 != 2) {
                    startRestartGroup.startReplaceGroup(-1795882338);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-1795851964);
                ComposerKt.sourceInformation(startRestartGroup, "294@13230L713,308@13966L62,293@13205L866");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1795851317, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
                boolean changedInstance3 = startRestartGroup.changedInstance(inputField) | ((57344 & i3) == 16384);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            CellFormItemInputAmount InputField$lambda$48$lambda$47;
                            InputField$lambda$48$lambda$47 = InstrumentDetailTradingScreenKt.InputField$lambda$48$lambda$47(InstrumentTradingUiState.InputField.this, onAmountChange, (Context) obj);
                            return InputField$lambda$48$lambda$47;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                Function1 function12 = (Function1) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1795828416, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
                boolean changedInstance4 = startRestartGroup.changedInstance(inputField);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit InputField$lambda$50$lambda$49;
                            InputField$lambda$50$lambda$49 = InstrumentDetailTradingScreenKt.InputField$lambda$50$lambda$49(InstrumentTradingUiState.InputField.this, (CellFormItemInputAmount) obj);
                            return InputField$lambda$50$lambda$49;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                AndroidView_androidKt.AndroidView(function12, modifier2, (Function1) rememberedValue4, startRestartGroup, (i3 << 3) & b.p, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier3 = modifier2;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InputField$lambda$51;
                    InputField$lambda$51 = InstrumentDetailTradingScreenKt.InputField$lambda$51(Modifier.this, type, inputField, onQuantityChange, onAmountChange, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InputField$lambda$51;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CellFormItemInputAmount InputField$lambda$42$lambda$41(InstrumentTradingUiState.InputField inputField, final Function1 function1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final CellFormItemInputAmount cellFormItemInputAmount = new CellFormItemInputAmount(it, null, 0, 6, null);
        int i = R.dimen.CommonMargin0;
        int i2 = R.dimen.CommonMargin0;
        cellFormItemInputAmount.setPaddingRes(Integer.valueOf(i), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(i2), Integer.valueOf(R.dimen.CommonMargin0));
        cellFormItemInputAmount.setInput(inputField.getQuantityInputSpec());
        cellFormItemInputAmount.setEditorActionNext(null);
        cellFormItemInputAmount.setLabelText(inputField.getInputLabel());
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputAmount, true, false, true, 2, null);
        cellFormItemInputAmount.getInput().setSaveEnabled(false);
        cellFormItemInputAmount.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit InputField$lambda$42$lambda$41$lambda$40$lambda$39;
                InputField$lambda$42$lambda$41$lambda$40$lambda$39 = InstrumentDetailTradingScreenKt.InputField$lambda$42$lambda$41$lambda$40$lambda$39(CellFormItemInputAmount.this, function1, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return InputField$lambda$42$lambda$41$lambda$40$lambda$39;
            }
        });
        return cellFormItemInputAmount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputField$lambda$42$lambda$41$lambda$40$lambda$39(CellFormItemInputAmount cellFormItemInputAmount, Function1 function1, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
        BigDecimal valueOrNull = cellFormItemInputAmount.getValueOrNull();
        if (valueOrNull == null) {
            valueOrNull = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(valueOrNull);
        function1.invoke(valueOrNull);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputField$lambda$44$lambda$43(InstrumentTradingUiState.InputField inputField, CellFormItemInputAmount it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setValue(inputField.getQuantity());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CellFormItemInputAmount InputField$lambda$48$lambda$47(InstrumentTradingUiState.InputField inputField, final Function1 function1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final CellFormItemInputAmount cellFormItemInputAmount = new CellFormItemInputAmount(it, null, 0, 6, null);
        cellFormItemInputAmount.setInput(inputField.getAmountInputSpec());
        int i = R.dimen.CommonMargin0;
        int i2 = R.dimen.CommonMargin0;
        cellFormItemInputAmount.setPaddingRes(Integer.valueOf(i), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(i2), Integer.valueOf(R.dimen.CommonMargin0));
        cellFormItemInputAmount.setEditorActionNext(null);
        cellFormItemInputAmount.setLabelText(inputField.getInputLabel());
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputAmount, true, false, true, 2, null);
        cellFormItemInputAmount.getInput().setSaveEnabled(false);
        cellFormItemInputAmount.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit InputField$lambda$48$lambda$47$lambda$46$lambda$45;
                InputField$lambda$48$lambda$47$lambda$46$lambda$45 = InstrumentDetailTradingScreenKt.InputField$lambda$48$lambda$47$lambda$46$lambda$45(CellFormItemInputAmount.this, function1, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return InputField$lambda$48$lambda$47$lambda$46$lambda$45;
            }
        });
        return cellFormItemInputAmount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputField$lambda$48$lambda$47$lambda$46$lambda$45(CellFormItemInputAmount cellFormItemInputAmount, Function1 function1, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
        BigDecimal valueOrNull = cellFormItemInputAmount.getValueOrNull();
        if (valueOrNull == null) {
            valueOrNull = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(valueOrNull);
        function1.invoke(valueOrNull);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputField$lambda$50$lambda$49(InstrumentTradingUiState.InputField inputField, CellFormItemInputAmount it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setValue(inputField.getAmount());
        return Unit.INSTANCE;
    }

    public static final void ShimmerTextWithIcon(final InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon, final Function0<Unit> onInfoClick, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(shimmerTextWithIcon, "shimmerTextWithIcon");
        Intrinsics.checkNotNullParameter(onInfoClick, "onInfoClick");
        Composer startRestartGroup = composer.startRestartGroup(-940121409);
        ComposerKt.sourceInformation(startRestartGroup, "C(ShimmerTextWithIcon)N(shimmerTextWithIcon,onInfoClick)318@14248L40,318@14224L375:InstrumentDetailTradingScreen.kt#ktw3la");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(shimmerTextWithIcon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onInfoClick) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-940121409, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ShimmerTextWithIcon (InstrumentDetailTradingScreen.kt:317)");
            }
            int i3 = i2;
            Modifier m12098mfShimmerFAJjwEA = MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, shimmerTextWithIcon.isLoading(), 0L, null, 0L, null, null, startRestartGroup, 6, 62);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m12098mfShimmerFAJjwEA);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1221367219, "C319@14403L6,319@14451L10,319@14348L120:InstrumentDetailTradingScreen.kt#ktw3la");
            TextKt.m2626Text4IGK_g(shimmerTextWithIcon.getLabel(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, 0, 0, 65530);
            startRestartGroup = startRestartGroup;
            if (shimmerTextWithIcon.getHasIcon()) {
                startRestartGroup.startReplaceGroup(1701971950);
                ComposerKt.sourceInformation(startRestartGroup, "320@14510L83");
                SimpleCardWithHeaderKt.InfoIcon(onInfoClick, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 2, null), startRestartGroup, (i3 >> 3) & 14, 0);
            } else {
                startRestartGroup.startReplaceGroup(1207125415);
            }
            startRestartGroup.endReplaceGroup();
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
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ShimmerTextWithIcon$lambda$53;
                    ShimmerTextWithIcon$lambda$53 = InstrumentDetailTradingScreenKt.ShimmerTextWithIcon$lambda$53(InstrumentTradingUiState.ShimmerTextWithIcon.this, onInfoClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ShimmerTextWithIcon$lambda$53;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ErrorAlert(final InstrumentTradingUiState.ErrorModel errorType, final Function1<? super InstrumentAlertErrorTypeUI, Unit> onCtaClick, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        AlertCta.Link link;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Composer startRestartGroup = composer.startRestartGroup(-641333152);
        ComposerKt.sourceInformation(startRestartGroup, "C(ErrorAlert)N(errorType,onCtaClick,modifier)326@14797L7,328@14810L321:InstrumentDetailTradingScreen.kt#ktw3la");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(errorType) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onCtaClick) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-641333152, i3, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ErrorAlert (InstrumentDetailTradingScreen.kt:325)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                AlertStyle style = errorType.getType().getStyle();
                String formattedLabel = errorType.getFormattedLabel();
                String ctaLabel = errorType.getType().getCtaLabel();
                if (ctaLabel == null) {
                    startRestartGroup.startReplaceGroup(-1941011495);
                    startRestartGroup.endReplaceGroup();
                    link = null;
                } else {
                    startRestartGroup.startReplaceGroup(-1941011494);
                    ComposerKt.sourceInformation(startRestartGroup, "*334@15056L58");
                    String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(ctaLabel, new MfSParam[0]);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1218977895, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(errorType) | ((i3 & b.p) == 32);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit ErrorAlert$lambda$56$lambda$55$lambda$54;
                                ErrorAlert$lambda$56$lambda$55$lambda$54 = InstrumentDetailTradingScreenKt.ErrorAlert$lambda$56$lambda$55$lambda$54(Function1.this, errorType);
                                return ErrorAlert$lambda$56$lambda$55$lambda$54;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    AlertCta.Link link2 = new AlertCta.Link(mo10998smithersCeaDx_A, null, (Function0) rememberedValue, 2, null);
                    startRestartGroup.endReplaceGroup();
                    link = link2;
                }
                AlertKt.Alert(null, formattedLabel, modifier2, style, link, false, startRestartGroup, (i3 & 896) | 6, 32);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            final Modifier modifier3 = modifier2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ErrorAlert$lambda$57;
                        ErrorAlert$lambda$57 = InstrumentDetailTradingScreenKt.ErrorAlert$lambda$57(InstrumentTradingUiState.ErrorModel.this, onCtaClick, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ErrorAlert$lambda$57;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        final Modifier modifier32 = modifier2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorAlert$lambda$56$lambda$55$lambda$54(Function1 function1, InstrumentTradingUiState.ErrorModel errorModel) {
        function1.invoke(errorModel.getType());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0074  */
    @Deprecated(message = "The component linked on figma doesn't exist anymore and is not planned to change this screen soon")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Selector(final String text, final IconInterface icon, final Function0<Unit> onClick, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-1909824104);
        ComposerKt.sourceInformation(startRestartGroup, "C(Selector)N(text,icon,onClick,modifier)344@15436L465,344@15375L526:InstrumentDetailTradingScreen.kt#ktw3la");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(icon) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1909824104, i3, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.Selector (InstrumentDetailTradingScreen.kt:343)");
                }
                CardSimpleKt.CardSimple(modifier4, CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(1308412810, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Selector$lambda$61;
                        Selector$lambda$61 = InstrumentDetailTradingScreenKt.Selector$lambda$61(Function0.this, text, icon, (Composer) obj, ((Integer) obj2).intValue());
                        return Selector$lambda$61;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 9) & 14) | 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Selector$lambda$62;
                        Selector$lambda$62 = InstrumentDetailTradingScreenKt.Selector$lambda$62(text, icon, onClick, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Selector$lambda$62;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Selector$lambda$61(Function0 function0, final String str, final IconInterface iconInterface, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C346@15476L14,348@15573L312,345@15446L449:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1308412810, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.Selector.<anonymous> (InstrumentDetailTradingScreen.kt:345)");
            }
            ListItemKt.ListItem(ComposableLambdaKt.rememberComposableLambda(-1647444888, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Selector$lambda$61$lambda$58;
                    Selector$lambda$61$lambda$58 = InstrumentDetailTradingScreenKt.Selector$lambda$61$lambda$58(str, (Composer) obj, ((Integer) obj2).intValue());
                    return Selector$lambda$61$lambda$58;
                }
            }, composer, 54), ClickableKt.m687clickableoSLSa3U$default(Modifier.INSTANCE, false, null, null, null, function0, 15, null), ComposableLambdaKt.rememberComposableLambda(-1389532735, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Selector$lambda$61$lambda$60;
                    Selector$lambda$61$lambda$60 = InstrumentDetailTradingScreenKt.Selector$lambda$61$lambda$60(IconInterface.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Selector$lambda$61$lambda$60;
                }
            }, composer, 54), null, null, null, null, false, composer, 390, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Selector$lambda$61$lambda$58(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C346@15478L10:InstrumentDetailTradingScreen.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1647444888, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.Selector.<anonymous>.<anonymous> (InstrumentDetailTradingScreen.kt:346)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Selector$lambda$61$lambda$60(IconInterface iconInterface, BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C349@15591L280:InstrumentDetailTradingScreen.kt#ktw3la");
        if ((i & 6) == 0) {
            i |= composer.changed(ListItem) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1389532735, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.Selector.<anonymous>.<anonymous> (InstrumentDetailTradingScreen.kt:349)");
            }
            Modifier align = ListItem.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, align);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 620782302, "C353@15793L6,350@15651L202:InstrumentDetailTradingScreen.kt#ktw3la");
            UniconKt.m12227UniconfWhpE4E(iconInterface, null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, 48, 52);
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

    static {
        InstrumentTradingUiState.ToolbarState toolbarState = new InstrumentTradingUiState.ToolbarState("", false);
        InstrumentTradingUiState.InstrumentHeading instrumentHeading = new InstrumentTradingUiState.InstrumentHeading("Instrument Name", "Instrument Description", null, com.moneyfarm.R.drawable.ic_picture_placeholder_small, "FX Rate: 1.23");
        InstrumentTradingUiState.SegmentTradingMode segmentTradingMode = new InstrumentTradingUiState.SegmentTradingMode(InstrumentTradingInputTypeUI.Unit, CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(InstrumentTradingInputTypeUI.Unit, "Market"), TuplesKt.to(InstrumentTradingInputTypeUI.Amount, "Amount")}), true);
        InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon = new InstrumentTradingUiState.ShimmerTextWithIcon("Available Cash: 1000", false, true);
        InstrumentTradingUiState.ShimmerTextWithIcon shimmerTextWithIcon2 = new InstrumentTradingUiState.ShimmerTextWithIcon("Estimate: 500", false, true);
        InstrumentTradingUiState.ErrorModel errorModel = new InstrumentTradingUiState.ErrorModel(InstrumentAlertErrorTypeUI.NoFunds.INSTANCE, "No funds available");
        BigDecimal TEN = BigDecimal.TEN;
        Intrinsics.checkNotNullExpressionValue(TEN, "TEN");
        BigDecimal ONE = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        baseInstrumentTradingUiState = new InstrumentTradingUiState(toolbarState, null, null, null, instrumentHeading, segmentTradingMode, "Buy at least ?", shimmerTextWithIcon, shimmerTextWithIcon2, errorModel, new InstrumentTradingUiState.InputField("Input Label", TEN, ONE, InputNumericField.InputFieldSpec.Amount.INSTANCE, new InputNumericField.InputFieldSpec.NumericFractional(2)), null, null, "All In! 🎰", true, "Send", true);
    }

    public static final void InstrumentDetailTradingMarketPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1322026616);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailTradingMarketPreview)414@17873L1282:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1322026616, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingMarketPreview (InstrumentDetailTradingScreen.kt:413)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.m19629getLambda$862404364$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingMarketPreview$lambda$63;
                    InstrumentDetailTradingMarketPreview$lambda$63 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingMarketPreview$lambda$63(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingMarketPreview$lambda$63;
                }
            });
        }
    }

    public static final void InstrumentDetailTradingRecurringPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1991017267);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailTradingRecurringPreview)453@19250L1514:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1991017267, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingRecurringPreview (InstrumentDetailTradingScreen.kt:452)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.m19618getLambda$1029873455$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingRecurringPreview$lambda$64;
                    InstrumentDetailTradingRecurringPreview$lambda$64 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingRecurringPreview$lambda$64(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingRecurringPreview$lambda$64;
                }
            });
        }
    }

    public static final void InstrumentDetailTradingRecurringUpdatePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1955889788);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailTradingRecurringUpdatePreview)496@20865L1612:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1955889788, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingRecurringUpdatePreview (InstrumentDetailTradingScreen.kt:495)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.m19630getLambda$900510072$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingRecurringUpdatePreview$lambda$65;
                    InstrumentDetailTradingRecurringUpdatePreview$lambda$65 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingRecurringUpdatePreview$lambda$65(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingRecurringUpdatePreview$lambda$65;
                }
            });
        }
    }

    public static final void InstrumentDetailTradingLimitPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1609120977);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailTradingLimitPreview)541@22568L1466:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1609120977, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingLimitPreview (InstrumentDetailTradingScreen.kt:540)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.getLambda$2061191475$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingLimitPreview$lambda$66;
                    InstrumentDetailTradingLimitPreview$lambda$66 = InstrumentDetailTradingScreenKt.InstrumentDetailTradingLimitPreview$lambda$66(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingLimitPreview$lambda$66;
                }
            });
        }
    }

    public static final void TopBarPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-115580413);
        ComposerKt.sourceInformation(startRestartGroup, "C(TopBarPreview)581@24103L286:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-115580413, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TopBarPreview (InstrumentDetailTradingScreen.kt:580)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.m19628getLambda$731299065$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TopBarPreview$lambda$67;
                    TopBarPreview$lambda$67 = InstrumentDetailTradingScreenKt.TopBarPreview$lambda$67(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TopBarPreview$lambda$67;
                }
            });
        }
    }

    public static final void TopBarWithCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(928991697);
        ComposerKt.sourceInformation(startRestartGroup, "C(TopBarWithCtaPreview)595@24465L285:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(928991697, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TopBarWithCtaPreview (InstrumentDetailTradingScreen.kt:594)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.m19627getLambda$695731123$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TopBarWithCtaPreview$lambda$68;
                    TopBarWithCtaPreview$lambda$68 = InstrumentDetailTradingScreenKt.TopBarWithCtaPreview$lambda$68(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TopBarWithCtaPreview$lambda$68;
                }
            });
        }
    }

    public static final void InputFieldUnitPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-118406579);
        ComposerKt.sourceInformation(startRestartGroup, "C(InputFieldUnitPreview)609@24827L867:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-118406579, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InputFieldUnitPreview (InstrumentDetailTradingScreen.kt:608)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.getLambda$1054793553$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InputFieldUnitPreview$lambda$69;
                    InputFieldUnitPreview$lambda$69 = InstrumentDetailTradingScreenKt.InputFieldUnitPreview$lambda$69(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InputFieldUnitPreview$lambda$69;
                }
            });
        }
    }

    public static final void InputFieldAmountPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(713675129);
        ComposerKt.sourceInformation(startRestartGroup, "C(InputFieldAmountPreview)636@25773L879:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(713675129, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InputFieldAmountPreview (InstrumentDetailTradingScreen.kt:635)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.m19622getLambda$1417396867$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InputFieldAmountPreview$lambda$70;
                    InputFieldAmountPreview$lambda$70 = InstrumentDetailTradingScreenKt.InputFieldAmountPreview$lambda$70(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InputFieldAmountPreview$lambda$70;
                }
            });
        }
    }

    public static final void ErrorAlertPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-669809651);
        ComposerKt.sourceInformation(startRestartGroup, "C(ErrorAlertPreview)663@26725L571:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-669809651, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ErrorAlertPreview (InstrumentDetailTradingScreen.kt:662)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailTradingScreenKt.INSTANCE.m19625getLambda$1874836719$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ErrorAlertPreview$lambda$71;
                    ErrorAlertPreview$lambda$71 = InstrumentDetailTradingScreenKt.ErrorAlertPreview$lambda$71(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ErrorAlertPreview$lambda$71;
                }
            });
        }
    }
}
