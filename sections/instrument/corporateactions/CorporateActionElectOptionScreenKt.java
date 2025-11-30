package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: CorporateActionElectOptionScreen.kt */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001aA\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0013\u001a'\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0018\u001a;\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u001c\u001a/\u0010$\u001a\u00020\u0001*\u00020%2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0003¢\u0006\u0002\u0010*\u001a\u001d\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010,\u001a\r\u0010-\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010.\u001a\r\u0010/\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010.\"\u0018\u0010\u001d\u001a\u00020\u0017*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001f\"\u0018\u0010 \u001a\u00020\u0017*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u00060²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u00101\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"CorporateActionElectOptionScreen", "", "navController", "Landroidx/navigation/NavController;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "viewModel", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionViewModel;", "(Landroidx/navigation/NavController;Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionViewModel;Landroidx/compose/runtime/Composer;I)V", "CorporateActionElectOptionScreenContent", "uiState", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState;", "onInputFieldValueChange", "Lkotlin/Function1;", "", "onElect", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ValueText", "text", "hasError", "", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InputBox", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "(Lcom/moneyfarm/core/strings/SmithersContext;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "isNotOne", "Ljava/math/BigDecimal;", "(Ljava/math/BigDecimal;)Z", "showMinAndStepSizeInfo", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "getShowMinAndStepSizeInfo", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;)Z", "InfoValues", "Landroidx/compose/foundation/layout/ColumnScope;", "option", "validationError", "", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState$ValidationError;", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/moneyfarm/core/strings/SmithersContext;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;Ljava/util/Set;Landroidx/compose/runtime/Composer;I)V", "SideEffectHandler", "(Landroidx/navigation/NavController;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionViewModel;Landroidx/compose/runtime/Composer;I)V", "CorporateActionElectOptionScreenContentNoErrorsPreview", "(Landroidx/compose/runtime/Composer;I)V", "CorporateActionElectOptionScreenContentValidationErrorsPreview", "app_playStoreRelease", "isBusy"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionElectOptionScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectOptionScreen$lambda$4(NavController navController, PaddingValues paddingValues, CorporateActionElectOptionViewModel corporateActionElectOptionViewModel, int i, Composer composer, int i2) {
        CorporateActionElectOptionScreen(navController, paddingValues, corporateActionElectOptionViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectOptionScreenContent$lambda$10(CorporateActionElectOptionScreenState corporateActionElectOptionScreenState, Function1 function1, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        CorporateActionElectOptionScreenContent(corporateActionElectOptionScreenState, function1, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectOptionScreenContentNoErrorsPreview$lambda$20(int i, Composer composer, int i2) {
        CorporateActionElectOptionScreenContentNoErrorsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectOptionScreenContentValidationErrorsPreview$lambda$21(int i, Composer composer, int i2) {
        CorporateActionElectOptionScreenContentValidationErrorsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoValues$lambda$17(ColumnScope columnScope, SmithersContext smithersContext, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, Set set, int i, Composer composer, int i2) {
        InfoValues(columnScope, smithersContext, corporateActionElectOptionUIModel, set, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputBox$lambda$16(SmithersContext smithersContext, CorporateActionElectOptionScreenState corporateActionElectOptionScreenState, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InputBox(smithersContext, corporateActionElectOptionScreenState, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SideEffectHandler$lambda$19(NavController navController, CorporateActionElectOptionViewModel corporateActionElectOptionViewModel, int i, Composer composer, int i2) {
        SideEffectHandler(navController, corporateActionElectOptionViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueText$lambda$11(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ValueText(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CorporateActionElectOptionScreen(final NavController navController, final PaddingValues contentPadding, final CorporateActionElectOptionViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(1691833033);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectOptionScreen)N(navController,contentPadding,viewModel)39@1829L29,40@1898L29,44@2035L32,45@2087L16,42@1933L229,50@2237L22,51@2264L43:CorporateActionElectOptionScreen.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(contentPadding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1691833033, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreen (CorporateActionElectOptionScreen.kt:38)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.isBusyFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            CorporateActionElectOptionScreenState CorporateActionElectOptionScreen$lambda$0 = CorporateActionElectOptionScreen$lambda$0(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1941047415, "CC(remember):CorporateActionElectOptionScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            CorporateActionElectOptionScreenKt$CorporateActionElectOptionScreen$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new CorporateActionElectOptionScreenKt$CorporateActionElectOptionScreen$1$1(viewModel);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Function1 function1 = (Function1) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1941045767, "CC(remember):CorporateActionElectOptionScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(viewModel);
            CorporateActionElectOptionScreenKt$CorporateActionElectOptionScreen$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new CorporateActionElectOptionScreenKt$CorporateActionElectOptionScreen$2$1(viewModel);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CorporateActionElectOptionScreenContent(CorporateActionElectOptionScreen$lambda$0, function1, (Function0) ((KFunction) rememberedValue2), PaddingKt.padding(Modifier.INSTANCE, contentPadding), startRestartGroup, 0, 0);
            CorporateActionDetailsUICommon.INSTANCE.LoadingOverlay(CorporateActionElectOptionScreen$lambda$1(collectAsStateWithLifecycle2), startRestartGroup, 48);
            SideEffectHandler(navController, viewModel, startRestartGroup, ((i2 >> 3) & b.p) | (i2 & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectOptionScreen$lambda$4;
                    CorporateActionElectOptionScreen$lambda$4 = CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreen$lambda$4(NavController.this, contentPadding, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectOptionScreen$lambda$4;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CorporateActionElectOptionScreenContent(final CorporateActionElectOptionScreenState uiState, final Function1<? super String, Unit> onInputFieldValueChange, final Function0<Unit> onElect, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onInputFieldValueChange, "onInputFieldValueChange");
        Intrinsics.checkNotNullParameter(onElect, "onElect");
        Composer startRestartGroup = composer.startRestartGroup(-125558951);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectOptionScreenContent)N(uiState,onInputFieldValueChange,onElect,modifier)57@2558L7,59@2571L1247:CorporateActionElectOptionScreen.kt#plyec");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onInputFieldValueChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onElect) ? 256 : 128;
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
                    ComposerKt.traceEventStart(-125558951, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenContent (CorporateActionElectOptionScreen.kt:56)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(modifier4, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 2, null);
                Modifier modifier5 = modifier4;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1510222030, "C69@2928L617,66@2754L791,86@3554L258:CorporateActionElectOptionScreen.kt#plyec");
                Modifier weight = columnScopeInstance.weight(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), 1.0f, true);
                PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 782572280, "CC(remember):CorporateActionElectOptionScreen.kt#9igjgp");
                boolean changedInstance = ((i3 & 14) == 4) | startRestartGroup.changedInstance(smithersContext) | ((i3 & b.p) == 32);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7;
                            CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7 = CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7(SmithersContext.this, uiState, onInputFieldValueChange, (LazyListScope) obj);
                            return CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LazyDslKt.LazyColumn(weight, null, m1218PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, TypedValues.PositionType.TYPE_PERCENT_X);
                startRestartGroup = startRestartGroup;
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15142x677803c1(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, uiState.getSubmissionEnabled(), false, onElect, startRestartGroup, ((i3 << 18) & 234881024) | 48, 188);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionElectOptionScreenContent$lambda$10;
                        CorporateActionElectOptionScreenContent$lambda$10 = CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreenContent$lambda$10(CorporateActionElectOptionScreenState.this, onInputFieldValueChange, onElect, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionElectOptionScreenContent$lambda$10;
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
    public static final Unit CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7(final SmithersContext smithersContext, final CorporateActionElectOptionScreenState corporateActionElectOptionScreenState, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1090999324, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$5;
                CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$5 = CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$5(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$5;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1920679259, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$6;
                CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$6 = CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$6(SmithersContext.this, corporateActionElectOptionScreenState, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$6;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$5(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C73@3125L6,74@3199L10,71@2965L268:CorporateActionElectOptionScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1090999324, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionElectOptionScreen.kt:71)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15143x50079277(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectOptionScreenContent$lambda$9$lambda$8$lambda$7$lambda$6(SmithersContext smithersContext, CorporateActionElectOptionScreenState corporateActionElectOptionScreenState, Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C78@3283L238:CorporateActionElectOptionScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1920679259, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionElectOptionScreen.kt:78)");
            }
            InputBox(smithersContext, corporateActionElectOptionScreenState, function1, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void ValueText(final String str, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        long m12687getLight0d7_KjU;
        Composer startRestartGroup = composer.startRestartGroup(-928930373);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueText)N(text,hasError,modifier)100@4110L10,96@3922L208:CorporateActionElectOptionScreen.kt#plyec");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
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
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-928930373, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.ValueText (CorporateActionElectOptionScreen.kt:96)");
                }
                if (z) {
                    startRestartGroup.startReplaceGroup(651115747);
                    ComposerKt.sourceInformation(startRestartGroup, "99@4011L6");
                    m12687getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12663getNegative0d7_KjU();
                } else {
                    startRestartGroup.startReplaceGroup(651117248);
                    ComposerKt.sourceInformation(startRestartGroup, "99@4058L6");
                    m12687getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12687getLight0d7_KjU();
                }
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
                TextKt.m2626Text4IGK_g(str, companion, m12687getLight0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), composer2, (i3 & 14) | ((i3 >> 3) & b.p), 0, 65528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ValueText$lambda$11;
                        ValueText$lambda$11 = CorporateActionElectOptionScreenKt.ValueText$lambda$11(str, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ValueText$lambda$11;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void InputBox(final SmithersContext smithersContext, final CorporateActionElectOptionScreenState corporateActionElectOptionScreenState, final Function1<? super String, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(465785190);
        ComposerKt.sourceInformation(startRestartGroup, "C(InputBox)N(sm,uiState,onInputFieldValueChange,modifier)107@4381L1613,104@4310L1684:CorporateActionElectOptionScreen.kt#plyec");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(corporateActionElectOptionScreenState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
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
                    ComposerKt.traceEventStart(465785190, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.InputBox (CorporateActionElectOptionScreen.kt:104)");
                }
                CardSimpleKt.CardSimple(modifier4, CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1069779276, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InputBox$lambda$15;
                        InputBox$lambda$15 = CorporateActionElectOptionScreenKt.InputBox$lambda$15(SmithersContext.this, corporateActionElectOptionScreenState, function1, (Composer) obj, ((Integer) obj2).intValue());
                        return InputBox$lambda$15;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 9) & 14) | 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InputBox$lambda$16;
                        InputBox$lambda$16 = CorporateActionElectOptionScreenKt.InputBox$lambda$16(SmithersContext.this, corporateActionElectOptionScreenState, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InputBox$lambda$16;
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
    public static final Unit InputBox$lambda$15(SmithersContext smithersContext, CorporateActionElectOptionScreenState corporateActionElectOptionScreenState, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C108@4408L29,110@4443L1549:CorporateActionElectOptionScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1069779276, i, -1, "com.moneyfarm.sections.instrument.corporateactions.InputBox.<anonymous> (CorporateActionElectOptionScreen.kt:108)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1560699599, "CC(remember):CorporateActionElectOptionScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new FocusRequester();
                composer.updateRememberedValue(rememberedValue);
            }
            FocusRequester focusRequester = (FocusRequester) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1222paddingVpY3zN4(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM()), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -25892769, "C117@4750L6,118@4812L10,115@4604L231,123@5060L6,124@5124L10,120@4844L306,126@5159L413,136@5581L63,137@5674L312,137@5653L333:CorporateActionElectOptionScreen.kt#plyec");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15149xa0378f72(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65530);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15148x107e4cca(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65528);
            TextFieldKt.m12200MfTextFieldWwzLCwM(corporateActionElectOptionScreenState.getInputFieldValue(), function1, PaddingKt.m1225paddingqDBjuR0$default(FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null), 1, KeyboardType.INSTANCE.m8521getNumberPjHm6EE(), 0, null, null, !corporateActionElectOptionScreenState.getValidationErrors().isEmpty(), null, null, null, null, null, composer, 27648, 0, 16096);
            InfoValues(columnScopeInstance, smithersContext, corporateActionElectOptionScreenState.getOptionUIModel(), corporateActionElectOptionScreenState.getValidationErrors(), composer, 6);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1386275402, "CC(remember):CorporateActionElectOptionScreen.kt#9igjgp");
            CorporateActionElectOptionScreenKt$InputBox$1$1$1$1 rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new CorporateActionElectOptionScreenKt$InputBox$1$1$1$1(focusRequester, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 6);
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

    private static final boolean isNotOne(BigDecimal bigDecimal) {
        return bigDecimal.compareTo(BigDecimal.ONE) != 0;
    }

    private static final boolean getShowMinAndStepSizeInfo(CorporateActionElectOptionUIModel corporateActionElectOptionUIModel) {
        BigDecimal minElectableQuantity = corporateActionElectOptionUIModel.getMinElectableQuantity();
        if (minElectableQuantity != null ? isNotOne(minElectableQuantity) : false) {
            return true;
        }
        BigDecimal quantityStepSize = corporateActionElectOptionUIModel.getQuantityStepSize();
        return quantityStepSize != null ? isNotOne(quantityStepSize) : false;
    }

    private static final void InfoValues(final ColumnScope columnScope, final SmithersContext smithersContext, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, final Set<? extends CorporateActionElectOptionScreenState.ValidationError> set, Composer composer, final int i) {
        int i2;
        final CorporateActionElectOptionUIModel corporateActionElectOptionUIModel2;
        String mo10998smithersCeaDx_A;
        Composer startRestartGroup = composer.startRestartGroup(-102492495);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoValues)N(sm,option,validationError)155@6445L343,162@6793L797:CorporateActionElectOptionScreen.kt#plyec");
        if ((i & 48) == 0) {
            i2 = ((i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            corporateActionElectOptionUIModel2 = corporateActionElectOptionUIModel;
            i2 |= startRestartGroup.changed(corporateActionElectOptionUIModel2) ? 256 : 128;
        } else {
            corporateActionElectOptionUIModel2 = corporateActionElectOptionUIModel;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(set) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1169) != 1168, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102492495, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.InfoValues (CorporateActionElectOptionScreen.kt:154)");
            }
            ValueText(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15144x90a68584(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, corporateActionElectOptionUIModel2.getAvailableCash(), false, null, 6, null))), set.contains(CorporateActionElectOptionScreenState.ValidationError.AboveAvailableCash), null, startRestartGroup, 0, 4);
            if (corporateActionElectOptionUIModel2.getElectedQuantity().compareTo(BigDecimal.ZERO) > 0) {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15146xf8bd20a4(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, corporateActionElectOptionUIModel2.getElectableQuantity(), 0, 0, 6, null)), new MfSParam(MfSParam.Key.Total.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, corporateActionElectOptionUIModel2.getTotalQuantity(), 0, 0, 6, null)));
            } else {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15145x55a09a05(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, corporateActionElectOptionUIModel2.getElectableQuantity(), 0, 0, 6, null)));
            }
            ValueText(mo10998smithersCeaDx_A, set.contains(CorporateActionElectOptionScreenState.ValidationError.AboveMaxQuantity), null, startRestartGroup, 0, 4);
            if (!getShowMinAndStepSizeInfo(corporateActionElectOptionUIModel2)) {
                startRestartGroup.startReplaceGroup(361626929);
            } else {
                startRestartGroup.startReplaceGroup(369216597);
                ComposerKt.sourceInformation(startRestartGroup, "178@7640L620");
                String m15147xd9b69a6a = MfSSmithersKey.INSTANCE.m15147xd9b69a6a();
                MfSParam[] mfSParamArr = new MfSParam[2];
                MfSParam.Key.Min min = MfSParam.Key.Min.INSTANCE;
                MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                BigDecimal minElectableQuantity = corporateActionElectOptionUIModel2.getMinElectableQuantity();
                if (minElectableQuantity == null) {
                    minElectableQuantity = BigDecimal.ONE;
                }
                Intrinsics.checkNotNull(minElectableQuantity);
                mfSParamArr[0] = new MfSParam(min, MfStringUtils.formatNumber$default(mfStringUtils, minElectableQuantity, 0, 0, 6, null));
                MfSParam.Key.Multiple multiple = MfSParam.Key.Multiple.INSTANCE;
                MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
                BigDecimal quantityStepSize = corporateActionElectOptionUIModel2.getQuantityStepSize();
                if (quantityStepSize == null) {
                    quantityStepSize = BigDecimal.ONE;
                }
                Intrinsics.checkNotNull(quantityStepSize);
                mfSParamArr[1] = new MfSParam(multiple, MfStringUtils.formatNumber$default(mfStringUtils2, quantityStepSize, 0, 0, 6, null));
                ValueText(smithersContext.mo10998smithersCeaDx_A(m15147xd9b69a6a, mfSParamArr), set.contains(CorporateActionElectOptionScreenState.ValidationError.NotMultipleOfStepSize) || set.contains(CorporateActionElectOptionScreenState.ValidationError.BelowMinQuantity), null, startRestartGroup, 0, 4);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoValues$lambda$17;
                    InfoValues$lambda$17 = CorporateActionElectOptionScreenKt.InfoValues$lambda$17(ColumnScope.this, smithersContext, corporateActionElectOptionUIModel2, set, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoValues$lambda$17;
                }
            });
        }
    }

    private static final void SideEffectHandler(final NavController navController, final CorporateActionElectOptionViewModel corporateActionElectOptionViewModel, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1662496769);
        ComposerKt.sourceInformation(startRestartGroup, "C(SideEffectHandler)N(navController,viewModel)192@8437L526,192@8396L567:CorporateActionElectOptionScreen.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(corporateActionElectOptionViewModel) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1662496769, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.SideEffectHandler (CorporateActionElectOptionScreen.kt:191)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 68444973, "CC(remember):CorporateActionElectOptionScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(corporateActionElectOptionViewModel) | startRestartGroup.changedInstance(navController);
            CorporateActionElectOptionScreenKt$SideEffectHandler$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new CorporateActionElectOptionScreenKt$SideEffectHandler$1$1(corporateActionElectOptionViewModel, navController, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(navController, corporateActionElectOptionViewModel, (Function2) rememberedValue, startRestartGroup, i2 & WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SideEffectHandler$lambda$19;
                    SideEffectHandler$lambda$19 = CorporateActionElectOptionScreenKt.SideEffectHandler$lambda$19(NavController.this, corporateActionElectOptionViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SideEffectHandler$lambda$19;
                }
            });
        }
    }

    public static final void CorporateActionElectOptionScreenContentNoErrorsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1751471831);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectOptionScreenContentNoErrorsPreview)211@9079L1107:CorporateActionElectOptionScreen.kt#plyec");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1751471831, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenContentNoErrorsPreview (CorporateActionElectOptionScreen.kt:211)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CorporateActionElectOptionScreenKt.INSTANCE.getLambda$639812691$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectOptionScreenContentNoErrorsPreview$lambda$20;
                    CorporateActionElectOptionScreenContentNoErrorsPreview$lambda$20 = CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreenContentNoErrorsPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectOptionScreenContentNoErrorsPreview$lambda$20;
                }
            });
        }
    }

    public static final void CorporateActionElectOptionScreenContentValidationErrorsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-558045409);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectOptionScreenContentValidationErrorsPreview)242@10308L1170:CorporateActionElectOptionScreen.kt#plyec");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-558045409, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenContentValidationErrorsPreview (CorporateActionElectOptionScreen.kt:242)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CorporateActionElectOptionScreenKt.INSTANCE.m19047getLambda$2082269029$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectOptionScreenContentValidationErrorsPreview$lambda$21;
                    CorporateActionElectOptionScreenContentValidationErrorsPreview$lambda$21 = CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreenContentValidationErrorsPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectOptionScreenContentValidationErrorsPreview$lambda$21;
                }
            });
        }
    }

    private static final CorporateActionElectOptionScreenState CorporateActionElectOptionScreen$lambda$0(State<CorporateActionElectOptionScreenState> state) {
        return state.getValue();
    }

    private static final boolean CorporateActionElectOptionScreen$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
