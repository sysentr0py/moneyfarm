package com.moneyfarm.sections.addfunds;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ExposedDropdownMenuBoxScope;
import androidx.compose.material.ExposedDropdownMenu_androidKt;
import androidx.compose.material.ProgressIndicatorKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.composeext.effect.EffectHandlerKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.SliceModifierKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okhttp3.internal.ws.WebSocketProtocol;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: SetupRecurringPaymentMainScreen.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001ak\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a3\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00122\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u001e\u001aE\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020#2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010$\u001a\r\u0010%\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010&\u001a\r\u0010'\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010&¨\u0006(²\u0006\u0012\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010)X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020#X\u008a\u008e\u0002"}, d2 = {"SetupRecurringPaymentMainScreen", "", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "viewModel", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentViewModel;", "(Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentViewModel;Landroidx/compose/runtime/Composer;I)V", "SetupRecurringPaymentMainScreenContent", "uiState", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState;", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "onAddBankAccount", "Lkotlin/Function0;", "onSelectSource", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;", "onSelectPaymentDay", "", "onSetup", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DayPicker", "selected", "onSelect", "(ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PaymentAlert", "alert", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Alert;", "(Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Alert;Lcom/moneyfarm/core/strings/SmithersContext;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SourceItem", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "source", "", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$Source;Lcom/moneyfarm/core/strings/SmithersContext;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SetupRecurringPaymentMainScreenContentWithBankAccountsPreview", "(Landroidx/compose/runtime/Composer;I)V", "SetupRecurringPaymentMainScreenContentNoBankAccountsPreview", "app_playStoreRelease", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "showDropdown"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SetupRecurringPaymentMainScreenKt {

    /* compiled from: SetupRecurringPaymentMainScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SetupRecurringPaymentScreenState.Alert.values().length];
            try {
                iArr[SetupRecurringPaymentScreenState.Alert.FirstPaymentNextMonth.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPicker$lambda$36(int i, Function1 function1, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        DayPicker(i, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentAlert$lambda$37(SetupRecurringPaymentScreenState.Alert alert, SmithersContext smithersContext, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PaymentAlert(alert, smithersContext, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreen$lambda$11(PaddingValues paddingValues, SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, int i, Composer composer, int i2) {
        SetupRecurringPaymentMainScreen(paddingValues, setupRecurringPaymentViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContent$lambda$23(SetupRecurringPaymentScreenState setupRecurringPaymentScreenState, SmithersContext smithersContext, Function0 function0, Function1 function1, Function1 function12, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SetupRecurringPaymentMainScreenContent(setupRecurringPaymentScreenState, smithersContext, function0, function1, function12, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContentNoBankAccountsPreview$lambda$41(int i, Composer composer, int i2) {
        SetupRecurringPaymentMainScreenContentNoBankAccountsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContentWithBankAccountsPreview$lambda$40(int i, Composer composer, int i2) {
        SetupRecurringPaymentMainScreenContentWithBankAccountsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SourceItem$lambda$39(PlatformEntity platformEntity, SetupRecurringPaymentScreenState.Source source, SmithersContext smithersContext, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SourceItem(platformEntity, source, smithersContext, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void SetupRecurringPaymentMainScreen(final PaddingValues contentPadding, final SetupRecurringPaymentViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(780850065);
        ComposerKt.sourceInformation(startRestartGroup, "C(SetupRecurringPaymentMainScreen)N(contentPadding,viewModel)56@2589L29,57@2646L7,58@2685L12,59@2729L7,62@2802L49,60@2741L110,65@2877L41,65@2856L62:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(contentPadding) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(780850065, i2, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreen (SetupRecurringPaymentMainScreen.kt:55)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            startRestartGroup.startReplaceableGroup(-1168520582);
            Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(855682618);
            boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            final AppRouter appRouter = (AppRouter) rememberedValue;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume2;
            Flow<AppRoute> navigationChannel = viewModel.getNavigationChannel();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1222352190, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(context);
            SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1(appRouter, context, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectHandlerKt.handleFlowEffects(navigationChannel, (Function2) rememberedValue2, startRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1222349798, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(viewModel);
            SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$2$1(viewModel, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 6);
            final LiveDataResult<SetupRecurringPaymentScreenState> SetupRecurringPaymentMainScreen$lambda$0 = SetupRecurringPaymentMainScreen$lambda$0(collectAsStateWithLifecycle);
            if ((SetupRecurringPaymentMainScreen$lambda$0 instanceof LiveDataResult.ErrorException) || (SetupRecurringPaymentMainScreen$lambda$0 instanceof LiveDataResult.Failure)) {
                startRestartGroup.startReplaceGroup(762027313);
                ComposerKt.sourceInformation(startRestartGroup, "79@3493L24,71@3029L512");
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(PaddingKt.padding(Modifier.INSTANCE, contentPadding), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1222330103, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changedInstance3 = startRestartGroup.changedInstance(viewModel);
                SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$3$1 rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$3$1(viewModel);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, (Function0) ((KFunction) rememberedValue4), 1, null), m1221padding3ABfNKs, 0, startRestartGroup, EmptyStateData.Error.$stable, 4);
                startRestartGroup.endReplaceGroup();
            } else if (SetupRecurringPaymentMainScreen$lambda$0 == null || (SetupRecurringPaymentMainScreen$lambda$0 instanceof LiveDataResult.Loading)) {
                startRestartGroup.startReplaceGroup(-1222326932);
                ComposerKt.sourceInformation(startRestartGroup, "83@3586L219");
                Modifier padding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), contentPadding);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, padding);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1072748944, "C89@3768L27:SetupRecurringPaymentMainScreen.kt#kpo5p4");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(SetupRecurringPaymentMainScreen$lambda$0 instanceof LiveDataResult.Success)) {
                    startRestartGroup.startReplaceGroup(-1222346904);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-1222318390);
                ComposerKt.sourceInformation(startRestartGroup, "95@3967L67,96@4065L23,97@4123L27,98@4174L108,92@3844L505");
                SetupRecurringPaymentScreenState setupRecurringPaymentScreenState = (SetupRecurringPaymentScreenState) ((LiveDataResult.Success) SetupRecurringPaymentMainScreen$lambda$0).getData();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1222314892, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changedInstance4 = startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(context);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit SetupRecurringPaymentMainScreen$lambda$6$lambda$5;
                            SetupRecurringPaymentMainScreen$lambda$6$lambda$5 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreen$lambda$6$lambda$5(AppRouter.this, context);
                            return SetupRecurringPaymentMainScreen$lambda$6$lambda$5;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                Function0 function0 = (Function0) rememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1222311800, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changedInstance5 = startRestartGroup.changedInstance(viewModel);
                SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$6$1 rememberedValue6 = startRestartGroup.rememberedValue();
                if (changedInstance5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$6$1(viewModel);
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Function1 function1 = (Function1) ((KFunction) rememberedValue6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1222309940, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changedInstance6 = startRestartGroup.changedInstance(viewModel);
                SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$7$1 rememberedValue7 = startRestartGroup.rememberedValue();
                if (changedInstance6 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$7$1(viewModel);
                    startRestartGroup.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Function1 function12 = (Function1) ((KFunction) rememberedValue7);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1222308227, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changedInstance7 = startRestartGroup.changedInstance(viewModel) | startRestartGroup.changedInstance(SetupRecurringPaymentMainScreen$lambda$0);
                Object rememberedValue8 = startRestartGroup.rememberedValue();
                if (changedInstance7 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit SetupRecurringPaymentMainScreen$lambda$10$lambda$9;
                            SetupRecurringPaymentMainScreen$lambda$10$lambda$9 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreen$lambda$10$lambda$9(SetupRecurringPaymentViewModel.this, SetupRecurringPaymentMainScreen$lambda$0);
                            return SetupRecurringPaymentMainScreen$lambda$10$lambda$9;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SetupRecurringPaymentMainScreenContent(setupRecurringPaymentScreenState, smithersContext, function0, function1, function12, (Function0) rememberedValue8, PaddingKt.padding(Modifier.INSTANCE, contentPadding), startRestartGroup, 0, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SetupRecurringPaymentMainScreen$lambda$11;
                    SetupRecurringPaymentMainScreen$lambda$11 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreen$lambda$11(PaddingValues.this, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SetupRecurringPaymentMainScreen$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreen$lambda$6$lambda$5(AppRouter appRouter, Context context) {
        AppRouter.navigateTo$default(appRouter, context, new AppRoute.RouteToAddBankAccount(), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreen$lambda$10$lambda$9(SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, LiveDataResult liveDataResult) {
        LiveDataResult.Success success = (LiveDataResult.Success) liveDataResult;
        setupRecurringPaymentViewModel.setupClicked(((SetupRecurringPaymentScreenState) success.getData()).getSelectedSourceId(), ((SetupRecurringPaymentScreenState) success.getData()).getSelectedPaymentDay());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SetupRecurringPaymentMainScreenContent(final SetupRecurringPaymentScreenState uiState, final SmithersContext sm, final Function0<Unit> onAddBankAccount, final Function1<? super SetupRecurringPaymentScreenState.Source, Unit> onSelectSource, final Function1<? super Integer, Unit> onSelectPaymentDay, final Function0<Unit> onSetup, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        int i4;
        Modifier modifier3;
        int i5;
        float f;
        int i6;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(sm, "sm");
        Intrinsics.checkNotNullParameter(onAddBankAccount, "onAddBankAccount");
        Intrinsics.checkNotNullParameter(onSelectSource, "onSelectSource");
        Intrinsics.checkNotNullParameter(onSelectPaymentDay, "onSelectPaymentDay");
        Intrinsics.checkNotNullParameter(onSetup, "onSetup");
        Composer startRestartGroup = composer.startRestartGroup(-1201245907);
        ComposerKt.sourceInformation(startRestartGroup, "C(SetupRecurringPaymentMainScreenContent)N(uiState,sm,onAddBankAccount,onSelectSource,onSelectPaymentDay,onSetup,modifier)116@4713L3121:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(sm) : startRestartGroup.changedInstance(sm) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onAddBankAccount) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onSelectSource) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onSelectPaymentDay) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onSetup) ? 131072 : 65536;
        }
        int i7 = i2 & 64;
        if (i7 != 0) {
            i3 |= 1572864;
        } else if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 1048576 : 524288;
            if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
            } else {
                Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1201245907, i3, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContent (SetupRecurringPaymentMainScreen.kt:116)");
                }
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 535319279, "C122@4957L2287,117@4775L2469,191@7620L212:SetupRecurringPaymentMainScreen.kt#kpo5p4");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), 1.0f, false, 2, null);
                PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 294368082, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changedInstance = ((i3 & b.p) == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(sm))) | startRestartGroup.changedInstance(uiState) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20;
                            SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20(SetupRecurringPaymentScreenState.this, sm, onSelectSource, onSelectPaymentDay, (LazyListScope) obj);
                            return SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LazyDslKt.LazyColumn(weight$default, null, m1218PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, TypedValues.PositionType.TYPE_PERCENT_X);
                if (!uiState.getShowAddBankAccountCta()) {
                    i4 = i3;
                    modifier3 = companion;
                    i5 = 0;
                    f = 0.0f;
                    i6 = 1;
                    startRestartGroup.startReplaceGroup(530486719);
                } else {
                    startRestartGroup.startReplaceGroup(537724661);
                    ComposerKt.sourceInformation(startRestartGroup, "182@7295L314");
                    i4 = i3;
                    modifier3 = companion;
                    i6 = 1;
                    f = 0.0f;
                    i5 = 0;
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(sm.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15528getPortfolioAutoPaymentCtaAddBankAccountJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, onAddBankAccount, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | ((i3 << 18) & 234881024), 248);
                }
                startRestartGroup.endReplaceGroup();
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(sm.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[i5]), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i6, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), null, null, null, null, false, false, onSetup, startRestartGroup, (i4 << 9) & 234881024, 252);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SetupRecurringPaymentMainScreenContent$lambda$23;
                        SetupRecurringPaymentMainScreenContent$lambda$23 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent$lambda$23(SetupRecurringPaymentScreenState.this, sm, onAddBankAccount, onSelectSource, onSelectPaymentDay, onSetup, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return SetupRecurringPaymentMainScreenContent$lambda$23;
                    }
                });
                return;
            }
            return;
        }
        if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20(final SetupRecurringPaymentScreenState setupRecurringPaymentScreenState, final SmithersContext smithersContext, final Function1 function1, final Function1 function12, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-406254600, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$12;
                SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$12 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$12(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$12;
            }
        }), 3, null);
        final List<SetupRecurringPaymentScreenState.Source> sources = setupRecurringPaymentScreenState.getSources();
        LazyColumn.items(sources.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                sources.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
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
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final SetupRecurringPaymentScreenState.Source source = (SetupRecurringPaymentScreenState.Source) sources.get(i);
                composer.startReplaceGroup(616304500);
                ComposerKt.sourceInformation(composer, "CN(index,it)*138@5563L22,133@5363L336:SetupRecurringPaymentMainScreen.kt#kpo5p4");
                PlatformEntity platform = setupRecurringPaymentScreenState.getPlatform();
                SmithersContext smithersContext2 = smithersContext;
                boolean areEqual = Intrinsics.areEqual(source.getId(), setupRecurringPaymentScreenState.getSelectedSourceId());
                ComposerKt.sourceInformationMarkerStart(composer, 851170869, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changedInstance(source);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1 function13 = function1;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreenContent$1$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function13.invoke(source);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                SetupRecurringPaymentMainScreenKt.SourceItem(platform, source, smithersContext2, areEqual, function0, i == 0 ? Modifier.INSTANCE : PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), composer, 0, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1616475311, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$15;
                SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$15 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$15(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$15;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1126837456, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$16;
                SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$16 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$16(SetupRecurringPaymentScreenState.this, function12, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$16;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(424817073, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$17;
                SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$17 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$17(SmithersContext.this, setupRecurringPaymentScreenState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$17;
            }
        }), 3, null);
        final SetupRecurringPaymentScreenState.Alert alert = setupRecurringPaymentScreenState.getAlert();
        if (alert != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-37682513, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18;
                    SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(SetupRecurringPaymentScreenState.Alert.this, smithersContext, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$12(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C127@5193L6,128@5259L10,124@4986L300:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-406254600, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentMainScreen.kt:124)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15533getPortfolioAutoPaymentSelectPaymentMethodTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$15(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C150@6025L6,151@6091L10,144@5738L380:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616475311, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentMainScreen.kt:144)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15531getPortfolioAutoPaymentSelectPaymentDayTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$16(SetupRecurringPaymentScreenState setupRecurringPaymentScreenState, Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C156@6157L57:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1126837456, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentMainScreen.kt:156)");
            }
            DayPicker(setupRecurringPaymentScreenState.getSelectedPaymentDay(), function1, null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$17(SmithersContext smithersContext, SetupRecurringPaymentScreenState setupRecurringPaymentScreenState, LazyItemScope item, Composer composer, int i) {
        String m15530x22672c9c;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C159@6252L813:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(424817073, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentMainScreen.kt:159)");
            }
            SetupRecurringPaymentScreenState.SourceId selectedSourceId = setupRecurringPaymentScreenState.getSelectedSourceId();
            if (Intrinsics.areEqual(selectedSourceId, SetupRecurringPaymentScreenState.SourceId.Cash.INSTANCE)) {
                m15530x22672c9c = MfSSmithersKey.INSTANCE.m15529x73bc569a();
            } else {
                if (!(selectedSourceId instanceof SetupRecurringPaymentScreenState.SourceId.DirectDebit) && !Intrinsics.areEqual(selectedSourceId, SetupRecurringPaymentScreenState.SourceId.NewBankAccount.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                m15530x22672c9c = MfSSmithersKey.INSTANCE.m15530x22672c9c();
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(m15530x22672c9c, new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, setupRecurringPaymentScreenState.getSelectedSourceId().getProcessingTimeInDays()), new MfSParam(MfSParam.Key.Day.INSTANCE, setupRecurringPaymentScreenState.getRecurringPlanDayOrdinal())), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), null, 0, 0, 0, 0, composer, 0, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetupRecurringPaymentMainScreenContent$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(SetupRecurringPaymentScreenState.Alert alert, SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C176@7141L73:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-37682513, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentMainScreen.kt:176)");
            }
            PaymentAlert(alert, smithersContext, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DayPicker(final int i, final Function1<? super Integer, Unit> function1, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(761446528);
        ComposerKt.sourceInformation(startRestartGroup, "C(DayPicker)N(selected,onSelect,modifier)203@8006L34,207@8131L46,208@8206L21,209@8234L736,205@8046L924:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(761446528, i4, -1, "com.moneyfarm.sections.addfunds.DayPicker (SetupRecurringPaymentMainScreen.kt:202)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1605678562, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                boolean DayPicker$lambda$25 = DayPicker$lambda$25(mutableState);
                Modifier modifier4 = companion;
                Modifier m12157sliceBackground83Szm6w = SliceModifierKt.m12157sliceBackground83Szm6w(modifier4, true, true, 0.0f, 0L, 0L, null, startRestartGroup, ((i4 >> 6) & 14) | 432, 60);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1605684949, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit DayPicker$lambda$28$lambda$27;
                            DayPicker$lambda$28$lambda$27 = SetupRecurringPaymentMainScreenKt.DayPicker$lambda$28$lambda$27(MutableState.this, ((Boolean) obj).booleanValue());
                            return DayPicker$lambda$28$lambda$27;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(DayPicker$lambda$25, (Function1) rememberedValue2, m12157sliceBackground83Szm6w, ComposableLambdaKt.rememberComposableLambda(-1800554858, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit DayPicker$lambda$35;
                        DayPicker$lambda$35 = SetupRecurringPaymentMainScreenKt.DayPicker$lambda$35(i, mutableState, function1, (ExposedDropdownMenuBoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return DayPicker$lambda$35;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3120, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit DayPicker$lambda$36;
                        DayPicker$lambda$36 = SetupRecurringPaymentMainScreenKt.DayPicker$lambda$36(i, function1, modifier3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return DayPicker$lambda$36;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final boolean DayPicker$lambda$25(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void DayPicker$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPicker$lambda$28$lambda$27(MutableState mutableState, boolean z) {
        DayPicker$lambda$26(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPicker$lambda$35(final int i, final MutableState mutableState, final Function1 function1, ExposedDropdownMenuBoxScope ExposedDropdownMenuBox, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(ExposedDropdownMenuBox, "$this$ExposedDropdownMenuBox");
        ComposerKt.sourceInformation(composer, "C211@8274L29,210@8244L97,214@8384L24,214@8410L554,214@8350L614:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? composer.changed(ExposedDropdownMenuBox) : composer.changedInstance(ExposedDropdownMenuBox) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1800554858, i3, -1, "com.moneyfarm.sections.addfunds.DayPicker.<anonymous> (SetupRecurringPaymentMainScreen.kt:210)");
            }
            ListItemKt.ListItem(ComposableLambdaKt.rememberComposableLambda(1475650932, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DayPicker$lambda$35$lambda$29;
                    DayPicker$lambda$35$lambda$29 = SetupRecurringPaymentMainScreenKt.DayPicker$lambda$35$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DayPicker$lambda$35$lambda$29;
                }
            }, composer, 54), null, null, null, null, null, null, true, composer, 12582918, WebSocketProtocol.PAYLOAD_SHORT);
            boolean DayPicker$lambda$25 = DayPicker$lambda$25(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 538606574, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DayPicker$lambda$35$lambda$31$lambda$30;
                        DayPicker$lambda$35$lambda$31$lambda$30 = SetupRecurringPaymentMainScreenKt.DayPicker$lambda$35$lambda$31$lambda$30(MutableState.this);
                        return DayPicker$lambda$35$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ExposedDropdownMenuBox.ExposedDropdownMenu(DayPicker$lambda$25, (Function0) rememberedValue, null, null, ComposableLambdaKt.rememberComposableLambda(1470339431, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit DayPicker$lambda$35$lambda$34;
                    DayPicker$lambda$35$lambda$34 = SetupRecurringPaymentMainScreenKt.DayPicker$lambda$35$lambda$34(Function1.this, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return DayPicker$lambda$35$lambda$34;
                }
            }, composer, 54), composer, (ExposedDropdownMenuBoxScope.$stable << 15) | 24624 | (458752 & (i3 << 15)), 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPicker$lambda$35$lambda$29(int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C211@8276L25:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1475650932, i2, -1, "com.moneyfarm.sections.addfunds.DayPicker.<anonymous>.<anonymous> (SetupRecurringPaymentMainScreen.kt:211)");
            }
            TextKt.m2626Text4IGK_g(String.valueOf(i), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPicker$lambda$35$lambda$31$lambda$30(MutableState mutableState) {
        DayPicker$lambda$26(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPicker$lambda$35$lambda$34(final Function1 function1, final MutableState mutableState, ColumnScope ExposedDropdownMenu, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ExposedDropdownMenu, "$this$ExposedDropdownMenu");
        ComposerKt.sourceInformation(composer2, "C*220@8618L118,225@8832L6,226@8906L10,216@8461L479:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        int i2 = 1;
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1470339431, i, -1, "com.moneyfarm.sections.addfunds.DayPicker.<anonymous>.<anonymous> (SetupRecurringPaymentMainScreen.kt:215)");
            }
            final int i3 = 1;
            while (i3 < 29) {
                String valueOf = String.valueOf(i3);
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -48040419, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
                boolean changed = composer2.changed(function1) | composer2.changed(i3);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit DayPicker$lambda$35$lambda$34$lambda$33$lambda$32;
                            DayPicker$lambda$35$lambda$34$lambda$33$lambda$32 = SetupRecurringPaymentMainScreenKt.DayPicker$lambda$35$lambda$34$lambda$33$lambda$32(Function1.this, i3, mutableState);
                            return DayPicker$lambda$35$lambda$34$lambda$33$lambda$32;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextKt.m2626Text4IGK_g(valueOf, PaddingKt.m1221padding3ABfNKs(ClickableKt.m687clickableoSLSa3U$default(fillMaxWidth$default, false, null, null, null, (Function0) rememberedValue, 15, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                i3++;
                composer2 = composer;
                i2 = i2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPicker$lambda$35$lambda$34$lambda$33$lambda$32(Function1 function1, int i, MutableState mutableState) {
        function1.invoke(Integer.valueOf(i));
        DayPicker$lambda$26(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void PaymentAlert(final SetupRecurringPaymentScreenState.Alert alert, final SmithersContext smithersContext, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Composer startRestartGroup = composer.startRestartGroup(1048527944);
        ComposerKt.sourceInformation(startRestartGroup, "C(PaymentAlert)N(alert,sm,modifier)234@9112L245:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(alert.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1048527944, i3, -1, "com.moneyfarm.sections.addfunds.PaymentAlert (SetupRecurringPaymentMainScreen.kt:234)");
            }
            if (WhenMappings.$EnumSwitchMapping$0[alert.ordinal()] == 1) {
                AlertKt.Alert(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15527getPortfolioAutoPaymentAlertFirstPaymentNextMonthJxLJQgU(), new MfSParam[0]), modifier2, null, null, false, startRestartGroup, (i3 & 896) | 6, 56);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PaymentAlert$lambda$37;
                    PaymentAlert$lambda$37 = SetupRecurringPaymentMainScreenKt.PaymentAlert$lambda$37(SetupRecurringPaymentScreenState.Alert.this, smithersContext, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PaymentAlert$lambda$37;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SourceItem(final PlatformEntity platformEntity, final SetupRecurringPaymentScreenState.Source source, final SmithersContext smithersContext, final boolean z, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        final HugeIcons icon;
        String mo10998smithersCeaDx_A;
        HugeIcons icon2;
        Composer startRestartGroup = composer.startRestartGroup(1459336733);
        ComposerKt.sourceInformation(startRestartGroup, "C(SourceItem)N(platform,source,sm,selected,onSelect,modifier)272@10453L63,268@10342L208:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(platformEntity.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(source) : startRestartGroup.changedInstance(source) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        int i4 = i2 & 32;
        if (i4 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 131072 : 65536;
            if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1459336733, i3, -1, "com.moneyfarm.sections.addfunds.SourceItem (SetupRecurringPaymentMainScreen.kt:244)");
                }
                if (Intrinsics.areEqual(source, SetupRecurringPaymentScreenState.Source.Cash.INSTANCE)) {
                    int i5 = WhenMappings.$EnumSwitchMapping$1[platformEntity.ordinal()];
                    if (i5 == 1) {
                        icon2 = HugeIcons.INSTANCE.getIcon("coins-pound");
                    } else {
                        if (i5 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        icon2 = HugeIcons.INSTANCE.getIcon("coins-euro");
                    }
                    icon = icon2;
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15532x95cbebc4(), new MfSParam[0]);
                } else if (!(source instanceof SetupRecurringPaymentScreenState.Source.DirectDebit)) {
                    if (!Intrinsics.areEqual(source, SetupRecurringPaymentScreenState.Source.NewBankAccount.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    icon = HugeIcons.INSTANCE.getIcon("credit-card");
                    mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15528getPortfolioAutoPaymentCtaAddBankAccountJxLJQgU(), new MfSParam[0]);
                } else {
                    icon = HugeIcons.INSTANCE.getIcon("credit-card");
                    mo10998smithersCeaDx_A = ((SetupRecurringPaymentScreenState.Source.DirectDebit) source).getName();
                }
                String str = mo10998smithersCeaDx_A;
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1620205603, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SourceItem$lambda$38;
                        SourceItem$lambda$38 = SetupRecurringPaymentMainScreenKt.SourceItem$lambda$38(IconInterface.this, (Composer) obj, ((Integer) obj2).intValue());
                        return SourceItem$lambda$38;
                    }
                }, startRestartGroup, 54);
                int i6 = i3 >> 9;
                TickersKt.Radiobox(str, function0, modifier3, rememberComposableLambda, z, startRestartGroup, (i6 & 896) | (i6 & b.p) | 3072 | ((i3 << 3) & 57344), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SourceItem$lambda$39;
                        SourceItem$lambda$39 = SetupRecurringPaymentMainScreenKt.SourceItem$lambda$39(PlatformEntity.this, source, smithersContext, z, function0, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return SourceItem$lambda$39;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SourceItem$lambda$38(IconInterface iconInterface, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C273@10467L39:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1620205603, i, -1, "com.moneyfarm.sections.addfunds.SourceItem.<anonymous> (SetupRecurringPaymentMainScreen.kt:273)");
            }
            UniconKt.m12227UniconfWhpE4E(iconInterface, null, null, 0L, false, 0, composer, HugeIcons.$stable | 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void SetupRecurringPaymentMainScreenContentWithBankAccountsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1585469649);
        ComposerKt.sourceInformation(startRestartGroup, "C(SetupRecurringPaymentMainScreenContentWithBankAccountsPreview)283@10677L1117:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1585469649, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContentWithBankAccountsPreview (SetupRecurringPaymentMainScreen.kt:282)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SetupRecurringPaymentMainScreenKt.INSTANCE.m18196getLambda$208535501$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SetupRecurringPaymentMainScreenContentWithBankAccountsPreview$lambda$40;
                    SetupRecurringPaymentMainScreenContentWithBankAccountsPreview$lambda$40 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContentWithBankAccountsPreview$lambda$40(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SetupRecurringPaymentMainScreenContentWithBankAccountsPreview$lambda$40;
                }
            });
        }
    }

    public static final void SetupRecurringPaymentMainScreenContentNoBankAccountsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(604961812);
        ComposerKt.sourceInformation(startRestartGroup, "C(SetupRecurringPaymentMainScreenContentNoBankAccountsPreview)316@11919L1004:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(604961812, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenContentNoBankAccountsPreview (SetupRecurringPaymentMainScreen.kt:315)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SetupRecurringPaymentMainScreenKt.INSTANCE.m18195getLambda$1976842728$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SetupRecurringPaymentMainScreenContentNoBankAccountsPreview$lambda$41;
                    SetupRecurringPaymentMainScreenContentNoBankAccountsPreview$lambda$41 = SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContentNoBankAccountsPreview$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SetupRecurringPaymentMainScreenContentNoBankAccountsPreview$lambda$41;
                }
            });
        }
    }

    private static final LiveDataResult<SetupRecurringPaymentScreenState> SetupRecurringPaymentMainScreen$lambda$0(State<? extends LiveDataResult<SetupRecurringPaymentScreenState>> state) {
        return state.getValue();
    }
}
