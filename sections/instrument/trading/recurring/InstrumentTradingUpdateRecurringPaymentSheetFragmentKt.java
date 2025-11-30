package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.MenuKt;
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
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.TickerRadioKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingUpdateRecurringPaymentSheetFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\u001ad\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001aT\u0010\u0011\u001a\u00020\u0001*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001a\u001a/\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u001f\u001a=\u0010 \u001a\u00020\u00012\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010#\u001a\r\u0010$\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010%\u001a\r\u0010&\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010%¨\u0006'"}, d2 = {"InstrumentTradingUpdateRecurringPaymentSheetContent", "", "uiState", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState;", "onChangeSelection", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "onConfirmUpdate", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$UpdatePaymentSpecs;", "onUpdateLater", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ExistingPaymentsList", "Landroidx/compose/foundation/layout/ColumnScope;", "existingPayments", "", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;", "selectedPaymentId", "onSelectPayment", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "(Landroidx/compose/foundation/layout/ColumnScope;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/core/strings/SmithersContext;Landroidx/compose/runtime/Composer;I)V", "ExistingPaymentItem", "payment", "isSelected", "", "(Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$ExistingPayment;Lcom/moneyfarm/core/strings/SmithersContext;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "UpdatePaymentButton", "updatePaymentSpecs", "onUpdate", "(Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingUpdateRecurringPaymentSheetState$UpdatePaymentSpecs;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/core/strings/SmithersContext;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview", "(Landroidx/compose/runtime/Composer;I)V", "InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingUpdateRecurringPaymentSheetFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExistingPaymentItem$lambda$10(InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment existingPayment, SmithersContext smithersContext, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ExistingPaymentItem(existingPayment, smithersContext, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExistingPaymentsList$lambda$7(ColumnScope columnScope, List list, String str, Function1 function1, SmithersContext smithersContext, int i, Composer composer, int i2) {
        ExistingPaymentsList(columnScope, list, str, function1, smithersContext, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$2(InstrumentTradingUpdateRecurringPaymentSheetState instrumentTradingUpdateRecurringPaymentSheetState, Function1 function1, Function1 function12, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InstrumentTradingUpdateRecurringPaymentSheetContent(instrumentTradingUpdateRecurringPaymentSheetState, function1, function12, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview$lambda$16(int i, Composer composer, int i2) {
        InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview$lambda$17(int i, Composer composer, int i2) {
        InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdatePaymentButton$lambda$15(InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs updatePaymentSpecs, Function1 function1, SmithersContext smithersContext, Modifier modifier, int i, int i2, Composer composer, int i3) {
        UpdatePaymentButton(updatePaymentSpecs, function1, smithersContext, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InstrumentTradingUpdateRecurringPaymentSheetContent(final InstrumentTradingUpdateRecurringPaymentSheetState uiState, final Function1<? super String, Unit> onChangeSelection, final Function1<? super InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs, Unit> onConfirmUpdate, final Function0<Unit> onUpdateLater, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onChangeSelection, "onChangeSelection");
        Intrinsics.checkNotNullParameter(onConfirmUpdate, "onConfirmUpdate");
        Intrinsics.checkNotNullParameter(onUpdateLater, "onUpdateLater");
        Composer startRestartGroup = composer.startRestartGroup(1568907008);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingUpdateRecurringPaymentSheetContent)N(uiState,onChangeSelection,onConfirmUpdate,onUpdateLater,modifier)129@6337L1691,129@6297L1731:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onChangeSelection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onConfirmUpdate) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onUpdateLater) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1568907008, i3, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetContent (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:129)");
                }
                BottomSheetContentKt.BottomSheetContent(companion, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-703819879, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$1;
                        InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$1 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$1(InstrumentTradingUpdateRecurringPaymentSheetState.this, onUpdateLater, onConfirmUpdate, onChangeSelection, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$1;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 12) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$2;
                        InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$2 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$2(InstrumentTradingUpdateRecurringPaymentSheetState.this, onChangeSelection, onConfirmUpdate, onUpdateLater, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$2;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingUpdateRecurringPaymentSheetContent$lambda$1(InstrumentTradingUpdateRecurringPaymentSheetState instrumentTradingUpdateRecurringPaymentSheetState, Function0 function0, Function1 function1, Function1 function12, ColumnScope BottomSheetContent, Composer composer, int i) {
        int i2;
        int i3;
        int i4;
        SmithersContext smithersContext;
        InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment paymentToUpdate;
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C130@6366L7,133@6404L46,132@6379L176,140@6800L10,141@6846L6,137@6560L317,149@7271L10,150@7320L6,143@6882L473,160@7627L326,166@7958L68:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BottomSheetContent) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-703819879, i2, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetContent.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:130)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_alert_icon, composer, 0), (String) null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 48, MenuKt.InTransitionDuration);
            int i5 = i2;
            TextKt.m2626Text4IGK_g(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15355xfdb17e8a(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15354x114e6b2(), new MfSParam(MfSParam.Key.Current.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, instrumentTradingUpdateRecurringPaymentSheetState.getExistingPaymentsTotalAmount(), false, null, 6, null)), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, instrumentTradingUpdateRecurringPaymentSheetState.getRecurringPlanTotalCost(), false, null, 6, null))), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            List<InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment> existingPayments = instrumentTradingUpdateRecurringPaymentSheetState.getExistingPayments();
            if (existingPayments == null) {
                composer.startReplaceGroup(533371708);
                composer.endReplaceGroup();
                i3 = 1;
                smithersContext = smithersContext2;
                i4 = 0;
            } else {
                composer.startReplaceGroup(533371709);
                ComposerKt.sourceInformation(composer, "*153@7400L216");
                InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs updatePaymentSpecs = instrumentTradingUpdateRecurringPaymentSheetState.getUpdatePaymentSpecs();
                i3 = 1;
                i4 = 0;
                ExistingPaymentsList(BottomSheetContent, existingPayments, (updatePaymentSpecs == null || (paymentToUpdate = updatePaymentSpecs.getPaymentToUpdate()) == null) ? null : paymentToUpdate.getId(), function12, smithersContext2, composer, i5 & 14);
                smithersContext = smithersContext2;
                composer.endReplaceGroup();
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15350x945ba81e(), new MfSParam[i4]), SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null), 0.0f, i3, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            UpdatePaymentButton(instrumentTradingUpdateRecurringPaymentSheetState.getUpdatePaymentSpecs(), function1, smithersContext, null, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void ExistingPaymentsList(final ColumnScope columnScope, final List<? extends InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment> list, final String str, final Function1<? super String, Unit> function1, final SmithersContext smithersContext, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-2139766519);
        ComposerKt.sourceInformation(startRestartGroup, "C(ExistingPaymentsList)N(existingPayments,selectedPaymentId,onSelectPayment,sm)179@8536L10,180@8586L6,176@8290L331,185@8715L283,183@8627L371:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if ((i & 48) == 0) {
            i2 = (startRestartGroup.changedInstance(list) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9361) != 9360, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2139766519, i2, -1, "com.moneyfarm.sections.instrument.trading.recurring.ExistingPaymentsList (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:175)");
            }
            int i3 = i2;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15353x21290cdf(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 0, 0, 65528);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 973732228, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(list) | ((57344 & i3) == 16384 || ((i3 & 32768) != 0 && startRestartGroup.changedInstance(smithersContext))) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ExistingPaymentsList$lambda$6$lambda$5;
                        ExistingPaymentsList$lambda$6$lambda$5 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.ExistingPaymentsList$lambda$6$lambda$5(list, smithersContext, str, function1, (LazyListScope) obj);
                        return ExistingPaymentsList$lambda$6$lambda$5;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            LazyDslKt.LazyColumn(null, null, null, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer2, 0, 495);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ExistingPaymentsList$lambda$7;
                    ExistingPaymentsList$lambda$7 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.ExistingPaymentsList$lambda$7(ColumnScope.this, list, str, function1, smithersContext, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ExistingPaymentsList$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ExistingPaymentItem(final InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment existingPayment, final SmithersContext smithersContext, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        String name;
        String str;
        Composer startRestartGroup = composer.startRestartGroup(-563362619);
        ComposerKt.sourceInformation(startRestartGroup, "C(ExistingPaymentItem)N(payment,sm,isSelected,modifier)198@9197L1369:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(existingPayment) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-563362619, i3, -1, "com.moneyfarm.sections.instrument.trading.recurring.ExistingPaymentItem (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:198)");
                }
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(companion, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 974966958, "C203@9392L1144,226@10541L23:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -930517587, "C213@9958L10,214@10011L6,207@9527L519,222@10438L10,223@10493L6,216@10055L475:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
                if (existingPayment instanceof InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash) {
                    name = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15351x8025ab20(), new MfSParam[0]);
                } else {
                    if (!(existingPayment instanceof InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    name = ((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit) existingPayment).getName();
                }
                Modifier modifier4 = companion;
                int i5 = i3;
                TextKt.m2626Text4IGK_g(name, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
                String m15352x4cf6ddf0 = MfSSmithersKey.INSTANCE.m15352x4cf6ddf0();
                MfSParam[] mfSParamArr = new MfSParam[2];
                mfSParamArr[0] = new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, existingPayment.getAmount(), false, null, 6, null));
                MfSParam.Key.Date date = MfSParam.Key.Date.INSTANCE;
                Integer dayOfMonth = existingPayment.getDayOfMonth();
                if (dayOfMonth == null || (str = dayOfMonth.toString()) == null) {
                    str = "";
                }
                mfSParamArr[1] = new MfSParam(date, str);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(m15352x4cf6ddf0, mfSParamArr), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65530);
                composer2 = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TickerRadioKt.TickerRadio(z, composer2, (i5 >> 6) & 14);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ExistingPaymentItem$lambda$10;
                        ExistingPaymentItem$lambda$10 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.ExistingPaymentItem$lambda$10(InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.this, smithersContext, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ExistingPaymentItem$lambda$10;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void UpdatePaymentButton(final InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs updatePaymentSpecs, final Function1<? super InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs, Unit> function1, final SmithersContext smithersContext, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        String formatAmount$default;
        Function0 function0;
        char c;
        Composer startRestartGroup = composer.startRestartGroup(691310693);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdatePaymentButton)N(updatePaymentSpecs,onUpdate,sm,modifier)249@11237L319:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(updatePaymentSpecs) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            boolean z = false;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(691310693, i3, -1, "com.moneyfarm.sections.instrument.trading.recurring.UpdatePaymentButton (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:235)");
                }
                if (updatePaymentSpecs == null) {
                    startRestartGroup.startReplaceGroup(469086028);
                    ComposerKt.sourceInformation(startRestartGroup, "241@11004L2");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1370340953, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit unit;
                                unit = Unit.INSTANCE;
                                return unit;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endReplaceGroup();
                    formatAmount$default = "...";
                    function0 = (Function0) rememberedValue;
                    c = 0;
                } else {
                    startRestartGroup.startReplaceGroup(469174812);
                    ComposerKt.sourceInformation(startRestartGroup, "245@11091L32");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1370338139, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
                    boolean z2 = ((i3 & b.p) == 32) | ((i3 & 14) == 4);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit UpdatePaymentButton$lambda$14$lambda$13;
                                UpdatePaymentButton$lambda$14$lambda$13 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.UpdatePaymentButton$lambda$14$lambda$13(Function1.this, updatePaymentSpecs);
                                return UpdatePaymentButton$lambda$14$lambda$13;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    Function0 function02 = (Function0) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, updatePaymentSpecs.getNewAmount(), false, null, 6, null);
                    startRestartGroup.endReplaceGroup();
                    function0 = function02;
                    c = 0;
                    z = true;
                }
                String m15349xe7257929 = MfSSmithersKey.INSTANCE.m15349xe7257929();
                MfSParam[] mfSParamArr = new MfSParam[1];
                mfSParamArr[c] = new MfSParam(MfSParam.Key.Amount.INSTANCE, formatAmount$default);
                Modifier modifier4 = companion;
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(m15349xe7257929, mfSParamArr), SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, null, null, null, z, false, function0, startRestartGroup, 0, 188);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit UpdatePaymentButton$lambda$15;
                        UpdatePaymentButton$lambda$15 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.UpdatePaymentButton$lambda$15(InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs.this, function1, smithersContext, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return UpdatePaymentButton$lambda$15;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        boolean z3 = false;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdatePaymentButton$lambda$14$lambda$13(Function1 function1, InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs updatePaymentSpecs) {
        function1.invoke(updatePaymentSpecs);
        return Unit.INSTANCE;
    }

    public static final void InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1906350492);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview)262@11668L698:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1906350492, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:262)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.INSTANCE.m19770getLambda$336280096$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview$lambda$16;
                    InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview$lambda$16 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingUpdateRecurringPaymentSheetContentNoSelectionPreview$lambda$16;
                }
            });
        }
    }

    public static final void InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-690891713);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview)283@12478L1405:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-690891713, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:283)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.INSTANCE.getLambda$613237947$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview$lambda$17;
                    InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview$lambda$17 = InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingUpdateRecurringPaymentSheetContentWithSelectionPreview$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExistingPaymentsList$lambda$6$lambda$5(final List list, final SmithersContext smithersContext, final String str, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$ExistingPaymentsList$lambda$6$lambda$5$$inlined$items$default$1 instrumentTradingUpdateRecurringPaymentSheetFragmentKt$ExistingPaymentsList$lambda$6$lambda$5$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$ExistingPaymentsList$lambda$6$lambda$5$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment existingPayment) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment) obj);
            }
        };
        LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$ExistingPaymentsList$lambda$6$lambda$5$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$ExistingPaymentsList$lambda$6$lambda$5$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment existingPayment = (InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment) list.get(i);
                composer.startReplaceGroup(1025296329);
                ComposerKt.sourceInformation(composer, "CN(it)*191@8942L26,187@8763L219:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
                SmithersContext smithersContext2 = smithersContext;
                boolean areEqual = Intrinsics.areEqual(existingPayment.getId(), str);
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1075299047, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changed(existingPayment);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1 function12 = function1;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$ExistingPaymentsList$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function12.invoke(existingPayment.getId());
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.ExistingPaymentItem(existingPayment, smithersContext2, areEqual, ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null), composer, 0, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
