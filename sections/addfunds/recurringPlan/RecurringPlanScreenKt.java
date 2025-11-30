package com.moneyfarm.sections.addfunds.recurringPlan;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.SurfaceKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import coil3.compose.SingletonAsyncImageKt;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.QuickActionListItemKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUiState;
import com.moneyfarm.sections.addfunds.recurringPlan.composable.ActivityItemContentKt;
import com.moneyfarm.sections.addfunds.recurringPlan.composable.InstrumentEmptyStateKt;
import com.moneyfarm.ui.models.ImageModel;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RecurringPlanScreen.kt */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001a-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\r\u001a+\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u000e\u001a\u00020\u00012\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u0019\u001a-\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u001e\u001a'\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010#\u001a\u001d\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010'\u001a\u0015\u0010(\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020)H\u0007¢\u0006\u0002\u0010*\u001a\r\u0010+\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010,\u001a\r\u0010-\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010,\u001a\r\u0010.\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010,\u001a\r\u0010/\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010,¨\u00060"}, d2 = {"RecurringPlanGeneralScreen", "", "state", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;", "modifier", "Landroidx/compose/ui/Modifier;", "onReload", "Lkotlin/Function0;", "trackEvent", "onSeeRecurringDetail", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "RecurringPlanRootScreen", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ActionCardHeader", "leftText", "", "rightText", "overrideRightColor", "Landroidx/compose/ui/graphics/Color;", "ActionCardHeader-gKt5lHk", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;II)V", RRWebVideoEvent.JsonKeys.LEFT, "Landroidx/compose/runtime/Composable;", "right", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "RecurringInstrumentContainer", "data", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$InvestmentContainer;", "onSeeDetail", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$InvestmentContainer;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "RecurringPlanPaymentContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$PaymentContainer;", "insufficientPayment", "", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$PaymentContainer;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InstrumentListItem", "item", "Lcom/moneyfarm/sections/addfunds/recurringPlan/BasicInvestmentListItem;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/BasicInvestmentListItem;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "TopContainer", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$Success$TopContainer;Landroidx/compose/runtime/Composer;I)V", "RecurringPlanScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "RecurringPlanScreenEmptyPreview", "RecurringPlanScreenDisplayNoPaymentBannerPreview", "RecurringPlanScreenDisplayInsufficientFundsBannerPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardHeader$lambda$21(Function2 function2, Function2 function22, int i, Composer composer, int i2) {
        ActionCardHeader(function2, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardHeader_gKt5lHk$lambda$19(String str, String str2, Color color, int i, int i2, Composer composer, int i3) {
        m18357ActionCardHeadergKt5lHk(str, str2, color, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentListItem$lambda$40(BasicInvestmentListItem basicInvestmentListItem, Modifier modifier, int i, Composer composer, int i2) {
        InstrumentListItem(basicInvestmentListItem, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringInstrumentContainer$lambda$26(RecurringPlanUiState.Success.InvestmentContainer investmentContainer, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        RecurringInstrumentContainer(investmentContainer, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanGeneralScreen$lambda$5(RecurringPlanUiState recurringPlanUiState, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, int i, int i2, Composer composer, int i3) {
        RecurringPlanGeneralScreen(recurringPlanUiState, modifier, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanPaymentContainer$lambda$36(RecurringPlanUiState.Success.PaymentContainer paymentContainer, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringPlanPaymentContainer(paymentContainer, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$16(RecurringPlanUiState.Success success, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        RecurringPlanRootScreen(success, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$94(int i, Composer composer, int i2) {
        RecurringPlanScreenDisplayInsufficientFundsBannerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$82(int i, Composer composer, int i2) {
        RecurringPlanScreenDisplayNoPaymentBannerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenEmptyPreview$lambda$69(int i, Composer composer, int i2) {
        RecurringPlanScreenEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenPreview$lambda$59(int i, Composer composer, int i2) {
        RecurringPlanScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopContainer$lambda$42(RecurringPlanUiState.Success.TopContainer topContainer, int i, Composer composer, int i2) {
        TopContainer(topContainer, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RecurringPlanGeneralScreen(final RecurringPlanUiState state, Modifier modifier, final Function0<Unit> onReload, Function0<Unit> function0, final Function0<Unit> onSeeRecurringDetail, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function0<Unit> function02;
        final Modifier modifier3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        Function0<Unit> function04;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onReload, "onReload");
        Intrinsics.checkNotNullParameter(onSeeRecurringDetail, "onSeeRecurringDetail");
        Composer startRestartGroup = composer.startRestartGroup(-135512864);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanGeneralScreen)N(state,modifier,onReload,trackEvent,onSeeRecurringDetail)56@2680L2,57@2747L7:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(onReload) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(onSeeRecurringDetail) ? 16384 : 8192;
                }
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    function03 = function02;
                } else {
                    Modifier modifier5 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1378838622, "CC(remember):RecurringPlanScreen.kt#9igjgp");
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda17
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
                        function02 = (Function0) rememberedValue;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-135512864, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanGeneralScreen (RecurringPlanScreen.kt:56)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    SmithersContext smithersContext = (SmithersContext) consume;
                    if (state instanceof RecurringPlanUiState.Success) {
                        startRestartGroup.startReplaceGroup(205816606);
                        ComposerKt.sourceInformation(startRestartGroup, "60@2852L44,60@2831L65,63@2909L62");
                        Unit unit = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1378833076, "CC(remember):RecurringPlanScreen.kt#9igjgp");
                        boolean z = (i3 & 7168) == 2048;
                        RecurringPlanScreenKt$RecurringPlanGeneralScreen$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
                        if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new RecurringPlanScreenKt$RecurringPlanGeneralScreen$2$1(function02, null);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
                        int i6 = i3;
                        RecurringPlanRootScreen((RecurringPlanUiState.Success) state, modifier5, onSeeRecurringDetail, startRestartGroup, (i6 & b.p) | ((i6 >> 6) & 896), 0);
                        startRestartGroup.endReplaceGroup();
                        function04 = function02;
                        modifier4 = modifier5;
                    } else {
                        int i7 = i3;
                        Modifier modifier6 = modifier5;
                        if (state instanceof RecurringPlanUiState.Loading) {
                            startRestartGroup.startReplaceGroup(-1378827377);
                            ComposerKt.sourceInformation(startRestartGroup, "66@3026L175");
                            Modifier then = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier6);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, then);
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
                            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                            }
                            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1834636191, "C70@3164L27:RecurringPlanScreen.kt#14zc68");
                            function04 = function02;
                            ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endReplaceGroup();
                            modifier4 = modifier6;
                        } else {
                            Function0<Unit> function05 = function02;
                            modifier4 = modifier6;
                            if (state instanceof RecurringPlanUiState.EmptyStateBanner) {
                                startRestartGroup.startReplaceGroup(206252900);
                                ComposerKt.sourceInformation(startRestartGroup, "74@3290L44,74@3269L65,77@3347L120");
                                Unit unit2 = Unit.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1378819060, "CC(remember):RecurringPlanScreen.kt#9igjgp");
                                boolean z2 = (i7 & 7168) == 2048;
                                RecurringPlanScreenKt$RecurringPlanGeneralScreen$4$1 rememberedValue3 = startRestartGroup.rememberedValue();
                                if (z2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue3 = new RecurringPlanScreenKt$RecurringPlanGeneralScreen$4$1(function05, null);
                                    startRestartGroup.updateRememberedValue(rememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 6);
                                RecurringPlanScreenEmptyBannerKt.RecurringPlanEmptyBanner((RecurringPlanUiState.EmptyStateBanner) state, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), startRestartGroup, 48, 0);
                                startRestartGroup.endReplaceGroup();
                                function04 = function05;
                            } else {
                                if (!(state instanceof RecurringPlanUiState.Error)) {
                                    startRestartGroup.startReplaceGroup(-1378834877);
                                    startRestartGroup.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                startRestartGroup.startReplaceGroup(206522910);
                                ComposerKt.sourceInformation(startRestartGroup, "83@3520L452");
                                function04 = function05;
                                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), onReload, 1, null), modifier4.then(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM())), 0, startRestartGroup, EmptyStateData.Error.$stable, 4);
                                startRestartGroup.endReplaceGroup();
                            }
                        }
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    function03 = function04;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit RecurringPlanGeneralScreen$lambda$5;
                            RecurringPlanGeneralScreen$lambda$5 = RecurringPlanScreenKt.RecurringPlanGeneralScreen$lambda$5(RecurringPlanUiState.this, modifier3, onReload, function03, onSeeRecurringDetail, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return RecurringPlanGeneralScreen$lambda$5;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if ((i & 24576) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function02 = function0;
        if ((i & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RecurringPlanRootScreen(final RecurringPlanUiState.Success state, Modifier modifier, final Function0<Unit> onSeeRecurringDetail, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onSeeRecurringDetail, "onSeeRecurringDetail");
        Composer startRestartGroup = composer.startRestartGroup(1182637302);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanRootScreen)N(state,modifier,onSeeRecurringDetail)97@4130L1877:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(onSeeRecurringDetail) ? 256 : 128;
            }
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1182637302, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen (RecurringPlanScreen.kt:96)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 69516323, "C102@4347L1384,98@4157L1574,138@5740L261:RecurringPlanScreen.kt#14zc68");
                Modifier modifier4 = companion;
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, modifier4, 1.0f, false, 2, null);
                PaddingValues m1214PaddingValues0680j_4 = PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2075961900, "CC(remember):RecurringPlanScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(state) | ((i3 & 896) == 256);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13;
                            RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13(RecurringPlanUiState.Success.this, onSeeRecurringDetail, (LazyListScope) obj);
                            return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LazyDslKt.LazyColumn(weight$default, null, m1214PaddingValues0680j_4, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, 490);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(state.getCtaLabel(), PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, state.getOnCtaClick(), startRestartGroup, ButtonSimpleStyle.Secondary.$stable << 6, 248);
                composer2 = startRestartGroup;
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
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanRootScreen$lambda$16;
                        RecurringPlanRootScreen$lambda$16 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$16(RecurringPlanUiState.Success.this, modifier3, onSeeRecurringDetail, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanRootScreen$lambda$16;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13(final RecurringPlanUiState.Success success, final Function0 function0, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (success.getTopContainer() != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1482691484, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$6;
                    RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$6 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$6(RecurringPlanUiState.Success.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$6;
                }
            }), 3, null);
        }
        if (success.getCurrentPlan() != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(293554963, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10;
                    RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10(RecurringPlanUiState.Success.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10;
                }
            }), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-490003647, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$11;
                RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$11 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$11(RecurringPlanUiState.Success.this, function0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$11;
            }
        }), 3, null);
        if (success.getPaymentContainer() != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(179944468, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$12;
                    RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$12 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$12(RecurringPlanUiState.Success.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$12;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$6(RecurringPlanUiState.Success success, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C105@4438L32:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1482691484, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:105)");
            }
            TopContainer(success.getTopContainer(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10(final RecurringPlanUiState.Success success, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C110@4608L732,110@4591L749:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(293554963, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:110)");
            }
            ActivityItemContentKt.ActivityItemCard(null, ComposableLambdaKt.rememberComposableLambda(1927161955, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9;
                    RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9(RecurringPlanUiState.Success.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9(final RecurringPlanUiState.Success success, ColumnScope ActivityItemCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ActivityItemCard, "$this$ActivityItemCard");
        ComposerKt.sourceInformation(composer, "C113@4750L93,117@4952L39,111@4634L684:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1927161955, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:111)");
            }
            QuickActionListItemKt.QuickActionListItem(ComposableLambdaKt.rememberComposableLambda(-1846906132, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$7;
                    RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$7 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$7(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$7;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(705003723, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8;
                    RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8 = RecurringPlanScreenKt.RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), PaddingKt.padding(Modifier.INSTANCE, PaddingKt.m1215PaddingValuesYgX7TsA(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM())), success.getCurrentPlan().getIcon(), success.getCurrentPlan().getOnClick(), null, false, false, composer, 54, 224);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$7(RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C114@4784L29:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1846906132, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:114)");
            }
            TextKt.m2626Text4IGK_g(success.getCurrentPlan().getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$10$lambda$9$lambda$8(RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C117@4954L35:RecurringPlanScreen.kt#14zc68");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(705003723, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:117)");
            }
            TextKt.m2626Text4IGK_g(success.getCurrentPlan().getDescription(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$11(RecurringPlanUiState.Success success, Function0 function0, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C130@5409L91:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-490003647, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:130)");
            }
            RecurringInstrumentContainer(success.getInvestmentContainer(), null, function0, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$15$lambda$14$lambda$13$lambda$12(RecurringPlanUiState.Success success, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C134@5608L81:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(179944468, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:134)");
            }
            RecurringPlanPaymentContainer(success.getPaymentContainer(), success.getTopContainer() != null, null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: ActionCardHeader-gKt5lHk, reason: not valid java name */
    public static final void m18357ActionCardHeadergKt5lHk(final String leftText, final String rightText, final Color color, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(leftText, "leftText");
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        Composer startRestartGroup = composer.startRestartGroup(1979809480);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardHeader)N(leftText,rightText,overrideRightColor:c#ui.graphics.Color)150@6142L147,156@6299L167,150@6118L349:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(leftText) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(rightText) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(color) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                color = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1979809480, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ActionCardHeader (RecurringPlanScreen.kt:150)");
            }
            ActionCardHeader(ComposableLambdaKt.rememberComposableLambda(-331318552, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardHeader_gKt5lHk$lambda$17;
                    ActionCardHeader_gKt5lHk$lambda$17 = RecurringPlanScreenKt.ActionCardHeader_gKt5lHk$lambda$17(leftText, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardHeader_gKt5lHk$lambda$17;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(634244265, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardHeader_gKt5lHk$lambda$18;
                    ActionCardHeader_gKt5lHk$lambda$18 = RecurringPlanScreenKt.ActionCardHeader_gKt5lHk$lambda$18(rightText, color, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardHeader_gKt5lHk$lambda$18;
                }
            }, startRestartGroup, 54), startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Color color2 = color;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardHeader_gKt5lHk$lambda$19;
                    ActionCardHeader_gKt5lHk$lambda$19 = RecurringPlanScreenKt.ActionCardHeader_gKt5lHk$lambda$19(leftText, rightText, color2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardHeader_gKt5lHk$lambda$19;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardHeader_gKt5lHk$lambda$17(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C153@6210L6,154@6268L10,151@6148L139:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331318552, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ActionCardHeader.<anonymous> (RecurringPlanScreen.kt:151)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardHeader_gKt5lHk$lambda$18(String str, Color color, Composer composer, int i) {
        long m6114unboximpl;
        ComposerKt.sourceInformation(composer, "C160@6441L10,157@6305L159:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(634244265, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ActionCardHeader.<anonymous> (RecurringPlanScreen.kt:157)");
            }
            if (color == null) {
                composer.startReplaceGroup(-376614096);
                ComposerKt.sourceInformation(composer, "159@6383L6");
                m6114unboximpl = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-376615801);
                composer.endReplaceGroup();
                m6114unboximpl = color.m6114unboximpl();
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, m6114unboximpl, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void ActionCardHeader(final Function2<? super Composer, ? super Integer, Unit> left, final Function2<? super Composer, ? super Integer, Unit> right, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        Composer startRestartGroup = composer.startRestartGroup(1629840225);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardHeader)N(left,right)166@6569L128:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(left) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(right) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1629840225, i2, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ActionCardHeader (RecurringPlanScreen.kt:165)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -182190456, "C167@6669L6,168@6684L7:RecurringPlanScreen.kt#14zc68");
            left.invoke(startRestartGroup, Integer.valueOf(i2 & 14));
            right.invoke(startRestartGroup, Integer.valueOf((i2 >> 3) & 14));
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardHeader$lambda$21;
                    ActionCardHeader$lambda$21 = RecurringPlanScreenKt.ActionCardHeader$lambda$21(Function2.this, right, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardHeader$lambda$21;
                }
            });
        }
    }

    public static final void RecurringInstrumentContainer(final RecurringPlanUiState.Success.InvestmentContainer data, Modifier modifier, final Function0<Unit> onSeeDetail, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSeeDetail, "onSeeDetail");
        Composer startRestartGroup = composer.startRestartGroup(-1786428282);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringInstrumentContainer)N(data,modifier,onSeeDetail)173@6860L1257:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onSeeDetail) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1786428282, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringInstrumentContainer (RecurringPlanScreen.kt:173)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -514654045, "C174@6906L7,175@6918L141,180@7065L9,181@7096L1019,181@7079L1036:RecurringPlanScreen.kt#14zc68");
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m18357ActionCardHeadergKt5lHk(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16889getRecurringPlanInvestmentsTitleJxLJQgU(), new MfSParam[0]), data.getTotalFormatted(), null, startRestartGroup, 0, 4);
            SpacersKt.Spacer8(startRestartGroup, 0);
            ActivityItemContentKt.ActivityItemCard(null, ComposableLambdaKt.rememberComposableLambda(451527296, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringInstrumentContainer$lambda$25$lambda$24;
                    RecurringInstrumentContainer$lambda$25$lambda$24 = RecurringPlanScreenKt.RecurringInstrumentContainer$lambda$25$lambda$24(RecurringPlanUiState.Success.InvestmentContainer.this, onSeeDetail, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringInstrumentContainer$lambda$25$lambda$24;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 1);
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
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringInstrumentContainer$lambda$26;
                    RecurringInstrumentContainer$lambda$26 = RecurringPlanScreenKt.RecurringInstrumentContainer$lambda$26(RecurringPlanUiState.Success.InvestmentContainer.this, modifier2, onSeeDetail, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringInstrumentContainer$lambda$26;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringInstrumentContainer$lambda$25$lambda$24(RecurringPlanUiState.Success.InvestmentContainer investmentContainer, Function0 function0, ColumnScope ActivityItemCard, Composer composer, int i) {
        float m8848constructorimpl;
        Intrinsics.checkNotNullParameter(ActivityItemCard, "$this$ActivityItemCard");
        ComposerKt.sourceInformation(composer, "C*202@7999L100:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(451527296, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringInstrumentContainer.<anonymous>.<anonymous> (RecurringPlanScreen.kt:182)");
            }
            composer.startReplaceGroup(126035729);
            ComposerKt.sourceInformation(composer, "*187@7369L49");
            int i2 = 0;
            for (Object obj : investmentContainer.getInstruments()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                BasicInvestmentListItem basicInvestmentListItem = (BasicInvestmentListItem) obj;
                if (i2 == 0) {
                    m8848constructorimpl = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
                } else {
                    m8848constructorimpl = Dp.m8848constructorimpl(0);
                }
                InstrumentListItem(basicInvestmentListItem, PaddingKt.padding(Modifier.INSTANCE, PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, m8848constructorimpl, 0.0f, i2 == CollectionsKt.getLastIndex(investmentContainer.getInstruments()) ? Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM() : Dp.m8848constructorimpl(0), 5, null)), composer, 0);
                i2 = i3;
            }
            composer.endReplaceGroup();
            if (!investmentContainer.getLoadMore()) {
                composer.startReplaceGroup(-394936158);
            } else {
                composer.startReplaceGroup(-387523469);
                ComposerKt.sourceInformation(composer, "194@7649L7,190@7470L471");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                LinkSimpleKt.m12065LinkSimple64BRcE(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16887getRecurringPlanInvestmentsCtaLoadMoreJxLJQgU(), new MfSParam[0]), m1225paddingqDBjuR0$default, TextAlign.INSTANCE.m8704getCentere0LSkKk(), Arrangement.INSTANCE.getCenter(), null, null, new ButtonIcon.Right(HugeIcons.INSTANCE.getIcon("arrow-right-02")), false, function0, composer, (ButtonIcon.Right.$stable << 18) | 3072, 176);
            }
            composer.endReplaceGroup();
            if (investmentContainer.getInstruments().isEmpty()) {
                InstrumentEmptyStateKt.InstrumentEmptyState(PaddingKt.padding(Modifier.INSTANCE, PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null)), composer, 0, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RecurringPlanPaymentContainer(final RecurringPlanUiState.Success.PaymentContainer data, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(1339078829);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanPaymentContainer)N(data,insufficientPayment,modifier)208@8281L2202:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1339078829, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanPaymentContainer (RecurringPlanScreen.kt:208)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -561322869, "C209@8327L7,213@8517L6,210@8339L241,215@8585L9:RecurringPlanScreen.kt#14zc68");
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16897getRecurringPlanPaymentsTitleJxLJQgU(), new MfSParam[0]);
                String totalFormatted = data.getTotalFormatted();
                Color m6094boximpl = Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12663getNegative0d7_KjU());
                m6094boximpl.m6114unboximpl();
                m18357ActionCardHeadergKt5lHk(mo10998smithersCeaDx_A, totalFormatted, z ? m6094boximpl : null, startRestartGroup, 0, 0);
                SpacersKt.Spacer8(startRestartGroup, 0);
                if (data.getPayments().isEmpty()) {
                    startRestartGroup.startReplaceGroup(-561042165);
                    ComposerKt.sourceInformation(startRestartGroup, "217@8678L808,217@8638L848");
                    CardSimpleKt.CardSimple(null, CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(1616466250, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda59
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit RecurringPlanPaymentContainer$lambda$35$lambda$29;
                            RecurringPlanPaymentContainer$lambda$35$lambda$29 = RecurringPlanScreenKt.RecurringPlanPaymentContainer$lambda$35$lambda$29(SmithersContext.this, data, (Composer) obj, ((Integer) obj2).intValue());
                            return RecurringPlanPaymentContainer$lambda$35$lambda$29;
                        }
                    }, startRestartGroup, 54), startRestartGroup, 3120, 5);
                    startRestartGroup = startRestartGroup;
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(-560175436);
                    ComposerKt.sourceInformation(startRestartGroup, "239@9525L950,239@9508L967");
                    ActivityItemContentKt.ActivityItemCard(null, ComposableLambdaKt.rememberComposableLambda(-584659581, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda60
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit RecurringPlanPaymentContainer$lambda$35$lambda$34;
                            RecurringPlanPaymentContainer$lambda$35$lambda$34 = RecurringPlanScreenKt.RecurringPlanPaymentContainer$lambda$35$lambda$34(RecurringPlanUiState.Success.PaymentContainer.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return RecurringPlanPaymentContainer$lambda$35$lambda$34;
                        }
                    }, startRestartGroup, 54), startRestartGroup, 48, 1);
                    startRestartGroup.endReplaceGroup();
                }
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
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda61
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanPaymentContainer$lambda$36;
                        RecurringPlanPaymentContainer$lambda$36 = RecurringPlanScreenKt.RecurringPlanPaymentContainer$lambda$36(RecurringPlanUiState.Success.PaymentContainer.this, z, companion, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanPaymentContainer$lambda$36;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanPaymentContainer$lambda$35$lambda$29(SmithersContext smithersContext, RecurringPlanUiState.Success.PaymentContainer paymentContainer, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C218@8692L784:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616466250, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanPaymentContainer.<anonymous>.<anonymous> (RecurringPlanScreen.kt:218)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -935251643, "C226@9038L10,227@9101L6,224@8908L288,230@9213L9,231@9239L223:RecurringPlanScreen.kt#14zc68");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16895getRecurringPlanPaymentsTableEmptyJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getFooter1(), composer, 0, 0, 65018);
            SpacersKt.Spacer8(composer, 0);
            LinkSimpleKt.m12065LinkSimple64BRcE(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16896getRecurringPlanPaymentsTableEmptyCtaJxLJQgU(), new MfSParam[0]), null, 0, null, null, null, new ButtonIcon.Left(HugeIcons.INSTANCE.getIcon("plus-sign")), false, paymentContainer.getOnCtaClick(), composer, ButtonIcon.Left.$stable << 18, 190);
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
    public static final Unit RecurringPlanPaymentContainer$lambda$35$lambda$34(RecurringPlanUiState.Success.PaymentContainer paymentContainer, ColumnScope ActivityItemCard, Composer composer, int i) {
        float m8848constructorimpl;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ActivityItemCard, "$this$ActivityItemCard");
        ComposerKt.sourceInformation(composer2, "C*249@9918L533:RecurringPlanScreen.kt#14zc68");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-584659581, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanPaymentContainer.<anonymous>.<anonymous> (RecurringPlanScreen.kt:240)");
            }
            int i2 = 0;
            for (Object obj : paymentContainer.getPayments()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final PaymentEntry paymentEntry = (PaymentEntry) obj;
                float m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
                float m12346getXsD9Ej5fM2 = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
                if (i2 == 0) {
                    m8848constructorimpl = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                } else {
                    m8848constructorimpl = Dp.m8848constructorimpl(0);
                }
                Modifier padding = PaddingKt.padding(ClickableKt.m687clickableoSLSa3U$default(Modifier.INSTANCE, false, null, null, null, paymentEntry.getOnClick(), 15, null), PaddingKt.m1217PaddingValuesa9UjIt4(m12346getXsD9Ej5fM, m8848constructorimpl, m12346getXsD9Ej5fM2, i2 == CollectionsKt.getLastIndex(paymentContainer.getPayments()) ? Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() : Dp.m8848constructorimpl(0)));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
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
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 514496783, "C257@10167L121,260@10328L83,255@10113L320:RecurringPlanScreen.kt#14zc68");
                QuickActionListItemKt.QuickActionListItem(ComposableLambdaKt.rememberComposableLambda(-1362469365, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$30;
                        RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$30 = RecurringPlanScreenKt.RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$30(PaymentEntry.this, (Composer) obj2, ((Integer) obj3).intValue());
                        return RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$30;
                    }
                }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1949861108, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                        RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31 = RecurringPlanScreenKt.RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(PaymentEntry.this, (Composer) obj2, ((Integer) obj3).intValue());
                        return RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                    }
                }, composer2, 54), null, null, null, null, false, false, composer2, 54, 252);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                i2 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$30(PaymentEntry paymentEntry, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C258@10245L10,258@10197L65:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1362469365, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanPaymentContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:258)");
            }
            TextKt.m2626Text4IGK_g(paymentEntry.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanPaymentContainer$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(PaymentEntry paymentEntry, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C261@10358L27:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1949861108, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanPaymentContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:261)");
            }
            TextKt.m2626Text4IGK_g(paymentEntry.getSubtitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InstrumentListItem(final BasicInvestmentListItem item, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(1935695569);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentListItem)N(item,modifier)274@10680L135,280@10832L258,288@11108L146,272@10577L683:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1935695569, i2, -1, "com.moneyfarm.sections.addfunds.recurringPlan.InstrumentListItem (RecurringPlanScreen.kt:271)");
            }
            ListItemKt.ListItem(ComposableLambdaKt.rememberComposableLambda(1808751539, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentListItem$lambda$37;
                    InstrumentListItem$lambda$37 = RecurringPlanScreenKt.InstrumentListItem$lambda$37(BasicInvestmentListItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentListItem$lambda$37;
                }
            }, startRestartGroup, 54), ClickableKt.m687clickableoSLSa3U$default(Modifier.INSTANCE, false, null, null, null, item.getOnClick(), 15, null).then(modifier), ComposableLambdaKt.rememberComposableLambda(-1505158, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentListItem$lambda$38;
                    InstrumentListItem$lambda$38 = RecurringPlanScreenKt.InstrumentListItem$lambda$38(BasicInvestmentListItem.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentListItem$lambda$38;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(891847952, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentListItem$lambda$39;
                    InstrumentListItem$lambda$39 = RecurringPlanScreenKt.InstrumentListItem$lambda$39(BasicInvestmentListItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentListItem$lambda$39;
                }
            }, startRestartGroup, 54), null, null, null, false, startRestartGroup, 3462, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentListItem$lambda$40;
                    InstrumentListItem$lambda$40 = RecurringPlanScreenKt.InstrumentListItem$lambda$40(BasicInvestmentListItem.this, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentListItem$lambda$40;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentListItem$lambda$37(BasicInvestmentListItem basicInvestmentListItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C277@10766L6,275@10694L111:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1808751539, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.InstrumentListItem.<anonymous> (RecurringPlanScreen.kt:275)");
            }
            TextKt.m2626Text4IGK_g(basicInvestmentListItem.getName(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentListItem$lambda$38(BasicInvestmentListItem basicInvestmentListItem, BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C284@10966L37,285@11029L37,281@10846L234:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1505158, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.InstrumentListItem.<anonymous> (RecurringPlanScreen.kt:281)");
            }
            SingletonAsyncImageKt.m9926AsyncImagex1rPTaM(basicInvestmentListItem.getIcon(), null, null, PainterResources_androidKt.painterResource(basicInvestmentListItem.getIconPlaceholder(), composer, 0), PainterResources_androidKt.painterResource(basicInvestmentListItem.getIconPlaceholder(), composer, 0), null, null, null, null, null, null, 0.0f, null, 0, false, composer, 48, 0, 32740);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentListItem$lambda$39(BasicInvestmentListItem basicInvestmentListItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C291@11205L6,289@11122L122:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(891847952, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.InstrumentListItem.<anonymous> (RecurringPlanScreen.kt:289)");
            }
            TextKt.m2626Text4IGK_g(basicInvestmentListItem.getAmountFormatted(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void TopContainer(final RecurringPlanUiState.Success.TopContainer data, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-872142742);
        ComposerKt.sourceInformation(startRestartGroup, "C(TopContainer)N(data)299@11371L7,300@11410L7:RecurringPlanScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-872142742, i2, -1, "com.moneyfarm.sections.addfunds.recurringPlan.TopContainer (RecurringPlanScreen.kt:298)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume2;
            if (data instanceof RecurringPlanUiState.Success.TopContainer.NoPayments) {
                startRestartGroup.startReplaceGroup(-610543965);
                ComposerKt.sourceInformation(startRestartGroup, "312@11958L264,302@11503L729");
                InfoSmallCardKt.InfoSmallCard(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16846getRecurringPlanAlertMissingPaymentTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16845getRecurringPlanAlertMissingPaymentDescriptionJxLJQgU(), new MfSParam[0]), null, ImageModel.INSTANCE.m21346cdnImageFfBw0HY(context, smithersContext, MfSSmithersKey.INSTANCE.m16843getRecurringPlanAlertImagePathJxLJQgU()), null, ComposableLambdaKt.rememberComposableLambda(-1071232822, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit TopContainer$lambda$41;
                        TopContainer$lambda$41 = RecurringPlanScreenKt.TopContainer$lambda$41(SmithersContext.this, data, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return TopContainer$lambda$41;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1572864, 41);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(data instanceof RecurringPlanUiState.Success.TopContainer.InsufficientFunds)) {
                    startRestartGroup.startReplaceGroup(-610546076);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-610518616);
                ComposerKt.sourceInformation(startRestartGroup, "321@12308L318");
                AlertKt.Alert(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16851getRecurringPlanAlertNotEnoughFundsTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16848getRecurringPlanAlertNotEnoughFundsDescriptionJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), AlertStyle.Warning.INSTANCE, ((RecurringPlanUiState.Success.TopContainer.InsufficientFunds) data).getAlertCta(), false, startRestartGroup, (AlertStyle.Warning.$stable << 9) | 384 | (AlertCta.$stable << 12), 32);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TopContainer$lambda$42;
                    TopContainer$lambda$42 = RecurringPlanScreenKt.TopContainer$lambda$42(RecurringPlanUiState.Success.TopContainer.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TopContainer$lambda$42;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopContainer$lambda$41(SmithersContext smithersContext, RecurringPlanUiState.Success.TopContainer topContainer, ColumnScope InfoSmallCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
        ComposerKt.sourceInformation(composer, "C313@11976L232:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1071232822, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.TopContainer.<anonymous> (RecurringPlanScreen.kt:313)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16844getRecurringPlanAlertMissingPaymentCtaAddJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, ((RecurringPlanUiState.Success.TopContainer.NoPayments) topContainer).getOnClick(), composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringPlanScreenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1524694720);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanScreenPreview)351@13429L2,352@13459L2,358@13652L2,363@13743L2,366@13799L131,366@13784L146:RecurringPlanScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1524694720, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenPreview (RecurringPlanScreen.kt:334)");
            }
            startRestartGroup.startReplaceGroup(-647768567);
            ComposerKt.sourceInformation(startRestartGroup, "*344@13184L2");
            ArrayList arrayList = new ArrayList(10);
            for (int i2 = 0; i2 < 10; i2++) {
                int i3 = R.drawable.ic_placeholder_mf;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1877858477, "CC(remember):RecurringPlanScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda43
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
                arrayList.add(new BasicInvestmentListItem("name", null, i3, "123", (Function0) rememberedValue));
            }
            startRestartGroup.endReplaceGroup();
            RecurringPlanUiState.Success.InvestmentContainer investmentContainer = new RecurringPlanUiState.Success.InvestmentContainer("Total: £123.00", arrayList, true);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -647752606, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            List listOf = CollectionsKt.listOf(new PaymentEntry("Bank", "hello", (Function0) rememberedValue2));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -647751646, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RecurringPlanUiState.Success.PaymentContainer paymentContainer = new RecurringPlanUiState.Success.PaymentContainer("104", listOf, (Function0) rememberedValue3);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("calendar-01");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -647745470, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RecurringPlanUiState.Success.Summary summary = new RecurringPlanUiState.Success.Summary(icon, "Hello", "Summary", (Function0) rememberedValue4);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -647742558, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final RecurringPlanUiState.Success success = new RecurringPlanUiState.Success(investmentContainer, paymentContainer, summary, null, null, "Add", (Function0) rememberedValue5);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1389074500, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenPreview$lambda$58;
                    RecurringPlanScreenPreview$lambda$58 = RecurringPlanScreenKt.RecurringPlanScreenPreview$lambda$58(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenPreview$lambda$58;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenPreview$lambda$59;
                    RecurringPlanScreenPreview$lambda$59 = RecurringPlanScreenKt.RecurringPlanScreenPreview$lambda$59(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenPreview$lambda$59;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenPreview$lambda$58(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C367@13825L99,367@13809L115:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1389074500, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenPreview.<anonymous> (RecurringPlanScreen.kt:367)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(644124316, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenPreview$lambda$58$lambda$57;
                    RecurringPlanScreenPreview$lambda$58$lambda$57 = RecurringPlanScreenKt.RecurringPlanScreenPreview$lambda$58$lambda$57(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenPreview$lambda$58$lambda$57;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenPreview$lambda$58$lambda$57(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C368@13847L67,368@13839L75:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(644124316, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenPreview.<anonymous>.<anonymous> (RecurringPlanScreen.kt:368)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2036007976, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenPreview$lambda$58$lambda$57$lambda$56;
                    RecurringPlanScreenPreview$lambda$58$lambda$57$lambda$56 = RecurringPlanScreenKt.RecurringPlanScreenPreview$lambda$58$lambda$57$lambda$56(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenPreview$lambda$58$lambda$57$lambda$56;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenPreview$lambda$58$lambda$57$lambda$56(RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C369@13898L2,369@13865L35:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2036007976, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenPreview.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:369)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1901423674, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringPlanRootScreen(success, null, (Function0) rememberedValue, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringPlanScreenEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1787082491);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanScreenEmptyPreview)387@14425L2,392@14543L2,396@14600L131,396@14585L146:RecurringPlanScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1787082491, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyPreview (RecurringPlanScreen.kt:378)");
            }
            RecurringPlanUiState.Success.InvestmentContainer investmentContainer = new RecurringPlanUiState.Success.InvestmentContainer("Total: £0.00", CollectionsKt.emptyList(), false, 4, null);
            List emptyList = CollectionsKt.emptyList();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -600628835, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda21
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
            RecurringPlanUiState.Success.PaymentContainer paymentContainer = new RecurringPlanUiState.Success.PaymentContainer("Total: £0.00", emptyList, (Function0) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -600625059, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final RecurringPlanUiState.Success success = new RecurringPlanUiState.Success(investmentContainer, paymentContainer, null, null, null, "Add", (Function0) rememberedValue2);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(158858751, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenEmptyPreview$lambda$68;
                    RecurringPlanScreenEmptyPreview$lambda$68 = RecurringPlanScreenKt.RecurringPlanScreenEmptyPreview$lambda$68(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenEmptyPreview$lambda$68;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenEmptyPreview$lambda$69;
                    RecurringPlanScreenEmptyPreview$lambda$69 = RecurringPlanScreenKt.RecurringPlanScreenEmptyPreview$lambda$69(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenEmptyPreview$lambda$69;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenEmptyPreview$lambda$68(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C397@14626L99,397@14610L115:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(158858751, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyPreview.<anonymous> (RecurringPlanScreen.kt:397)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(615326495, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenEmptyPreview$lambda$68$lambda$67;
                    RecurringPlanScreenEmptyPreview$lambda$68$lambda$67 = RecurringPlanScreenKt.RecurringPlanScreenEmptyPreview$lambda$68$lambda$67(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenEmptyPreview$lambda$68$lambda$67;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenEmptyPreview$lambda$68$lambda$67(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C398@14648L67,398@14640L75:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(615326495, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyPreview.<anonymous>.<anonymous> (RecurringPlanScreen.kt:398)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1393269603, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda42
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenEmptyPreview$lambda$68$lambda$67$lambda$66;
                    RecurringPlanScreenEmptyPreview$lambda$68$lambda$67$lambda$66 = RecurringPlanScreenKt.RecurringPlanScreenEmptyPreview$lambda$68$lambda$67$lambda$66(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenEmptyPreview$lambda$68$lambda$67$lambda$66;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenEmptyPreview$lambda$68$lambda$67$lambda$66(RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C399@14699L2,399@14666L35:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1393269603, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyPreview.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:399)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1097706235, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringPlanRootScreen(success, null, (Function0) rememberedValue, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringPlanScreenDisplayNoPaymentBannerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-665276591);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanScreenDisplayNoPaymentBannerPreview)418@15289L2,421@15407L2,423@15459L2,428@15517L193,428@15502L208:RecurringPlanScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-665276591, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayNoPaymentBannerPreview (RecurringPlanScreen.kt:409)");
            }
            RecurringPlanUiState.Success.InvestmentContainer investmentContainer = new RecurringPlanUiState.Success.InvestmentContainer("Total: £0.00", CollectionsKt.emptyList(), false, 4, null);
            List emptyList = CollectionsKt.emptyList();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 619340883, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda36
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
            RecurringPlanUiState.Success.PaymentContainer paymentContainer = new RecurringPlanUiState.Success.PaymentContainer("Total: £0.00", emptyList, (Function0) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 619344659, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RecurringPlanUiState.Success.TopContainer.NoPayments noPayments = new RecurringPlanUiState.Success.TopContainer.NoPayments((Function0) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 619346323, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final RecurringPlanUiState.Success success = new RecurringPlanUiState.Success(investmentContainer, paymentContainer, null, noPayments, null, "Add", (Function0) rememberedValue3);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(633589965, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81;
                    RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81 = RecurringPlanScreenKt.RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$82;
                    RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$82 = RecurringPlanScreenKt.RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$82(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$82;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C429@15549L155,429@15527L177:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(633589965, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayNoPaymentBannerPreview.<anonymous> (RecurringPlanScreen.kt:429)");
            }
            CoilAsyncImagePreviewKt.CoilAsyncImagePreview(0, false, ComposableLambdaKt.rememberComposableLambda(102843680, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80;
                    RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80 = RecurringPlanScreenKt.RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80;
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C430@15579L115,430@15563L131:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(102843680, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayNoPaymentBannerPreview.<anonymous>.<anonymous> (RecurringPlanScreen.kt:430)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1909044672, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79;
                    RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79 = RecurringPlanScreenKt.RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C431@15605L75,431@15597L83:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1909044672, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayNoPaymentBannerPreview.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:431)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(33955460, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79$lambda$78;
                    RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79$lambda$78 = RecurringPlanScreenKt.RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79$lambda$78(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79$lambda$78;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayNoPaymentBannerPreview$lambda$81$lambda$80$lambda$79$lambda$78(RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C432@15660L2,432@15627L35:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(33955460, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayNoPaymentBannerPreview.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:432)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1728539546, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringPlanRootScreen(success, null, (Function0) rememberedValue, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringPlanScreenDisplayInsufficientFundsBannerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-550438133);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanScreenDisplayInsufficientFundsBannerPreview)451@16230L2,454@16389L2,456@16442L2,460@16499L131,460@16484L146:RecurringPlanScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-550438133, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayInsufficientFundsBannerPreview (RecurringPlanScreen.kt:442)");
            }
            RecurringPlanUiState.Success.InvestmentContainer investmentContainer = new RecurringPlanUiState.Success.InvestmentContainer("Total: £0.00", CollectionsKt.emptyList(), false, 4, null);
            List emptyList = CollectionsKt.emptyList();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -690051891, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda51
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
            RecurringPlanUiState.Success.PaymentContainer paymentContainer = new RecurringPlanUiState.Success.PaymentContainer("Total: £0.00", emptyList, (Function0) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -690046803, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RecurringPlanUiState.Success.TopContainer.InsufficientFunds insufficientFunds = new RecurringPlanUiState.Success.TopContainer.InsufficientFunds(new AlertCta.Link("Update", null, (Function0) rememberedValue2, 2, null));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -690045107, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final RecurringPlanUiState.Success success = new RecurringPlanUiState.Success(investmentContainer, paymentContainer, null, insufficientFunds, null, "Add", (Function0) rememberedValue3);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(890298503, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93;
                    RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93 = RecurringPlanScreenKt.RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$94;
                    RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$94 = RecurringPlanScreenKt.RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$94(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$94;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C461@16525L99,461@16509L115:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(890298503, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayInsufficientFundsBannerPreview.<anonymous> (RecurringPlanScreen.kt:461)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1403633511, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda58
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92;
                    RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92 = RecurringPlanScreenKt.RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92(final RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C462@16547L67,462@16539L75:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1403633511, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayInsufficientFundsBannerPreview.<anonymous>.<anonymous> (RecurringPlanScreen.kt:462)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-943957085, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92$lambda$91;
                    RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92$lambda$91 = RecurringPlanScreenKt.RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92$lambda$91(RecurringPlanUiState.Success.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92$lambda$91;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanScreenDisplayInsufficientFundsBannerPreview$lambda$93$lambda$92$lambda$91(RecurringPlanUiState.Success success, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C463@16598L2,463@16565L35:RecurringPlanScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-943957085, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenDisplayInsufficientFundsBannerPreview.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreen.kt:463)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -904657595, "CC(remember):RecurringPlanScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringPlanRootScreen(success, null, (Function0) rememberedValue, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
