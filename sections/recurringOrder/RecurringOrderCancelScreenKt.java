package com.moneyfarm.sections.recurringOrder;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.navigation.NavController;
import com.moneyfarm.MfAbsActivity;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.ResultScreenContentKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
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

/* compiled from: RecurringOrderCancelScreen.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a5\u0010\t\u001a\u00020\u00012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001a\u0015\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\u0012\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"RecurringOrderCancelScreen", "", "navController", "Landroidx/navigation/NavController;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "viewModel", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderCancelViewModel;", "(Landroidx/navigation/NavController;Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/sections/recurringOrder/RecurringOrderCancelViewModel;Landroidx/compose/runtime/Composer;I)V", "RecurringOrderCancelScreenContent", "uiState", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "onRetry", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/domain/entities/LiveDataResult;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ErrorPlaceholder", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "LoadingOverlay", "isLoading", "", "(ZLandroidx/compose/runtime/Composer;I)V", "SideEffectHandler", "(Lcom/moneyfarm/sections/recurringOrder/RecurringOrderCancelViewModel;Landroidx/compose/runtime/Composer;I)V", "RecurringOrderCancelScreenContentErrorPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "activity", "Lcom/moneyfarm/MfAbsActivity;", "Landroidx/activity/ComponentActivity;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderCancelScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorPlaceholder$lambda$12(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ErrorPlaceholder(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingOverlay$lambda$15(boolean z, int i, Composer composer, int i2) {
        LoadingOverlay(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderCancelScreen$lambda$7(NavController navController, PaddingValues paddingValues, RecurringOrderCancelViewModel recurringOrderCancelViewModel, int i, Composer composer, int i2) {
        RecurringOrderCancelScreen(navController, paddingValues, recurringOrderCancelViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderCancelScreenContent$lambda$8(LiveDataResult liveDataResult, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringOrderCancelScreenContent(liveDataResult, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderCancelScreenContentErrorPreview$lambda$19(int i, Composer composer, int i2) {
        RecurringOrderCancelScreenContentErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SideEffectHandler$lambda$18(RecurringOrderCancelViewModel recurringOrderCancelViewModel, int i, Composer composer, int i2) {
        SideEffectHandler(recurringOrderCancelViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RecurringOrderCancelScreen(final NavController navController, final PaddingValues contentPadding, final RecurringOrderCancelViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-56931387);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderCancelScreen)N(navController,contentPadding,viewModel)37@1728L29,38@1779L65,41@1911L2,41@1888L25,43@1962L22,43@1919L111,45@2036L28,46@2069L25:RecurringOrderCancelScreen.kt#hafpbo");
        if ((i & 48) == 0) {
            i2 = (startRestartGroup.changed(contentPadding) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-56931387, i2, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreen (RecurringOrderCancelScreen.kt:36)");
            }
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1123519686, "CC(remember):RecurringOrderCancelScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean RecurringOrderCancelScreen$lambda$2$lambda$1;
                        RecurringOrderCancelScreen$lambda$2$lambda$1 = RecurringOrderCancelScreenKt.RecurringOrderCancelScreen$lambda$2$lambda$1(State.this);
                        return Boolean.valueOf(RecurringOrderCancelScreen$lambda$2$lambda$1);
                    }
                });
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            State state = (State) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean RecurringOrderCancelScreen$lambda$3 = RecurringOrderCancelScreen$lambda$3(state);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1123523847, "CC(remember):RecurringOrderCancelScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda6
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
            BackHandlerKt.BackHandler(RecurringOrderCancelScreen$lambda$3, (Function0) rememberedValue2, startRestartGroup, 48, 0);
            LiveDataResult<Unit> RecurringOrderCancelScreen$lambda$0 = RecurringOrderCancelScreen$lambda$0(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1123525499, "CC(remember):RecurringOrderCancelScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            RecurringOrderCancelScreenKt$RecurringOrderCancelScreen$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new RecurringOrderCancelScreenKt$RecurringOrderCancelScreen$2$1(viewModel);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RecurringOrderCancelScreenContent(RecurringOrderCancelScreen$lambda$0, (Function0) ((KFunction) rememberedValue3), PaddingKt.padding(Modifier.INSTANCE, contentPadding), startRestartGroup, 0, 0);
            composer2 = startRestartGroup;
            SideEffectHandler(viewModel, composer2, (i2 >> 6) & 14);
            LoadingOverlay(RecurringOrderCancelScreen$lambda$3(state), composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderCancelScreen$lambda$7;
                    RecurringOrderCancelScreen$lambda$7 = RecurringOrderCancelScreenKt.RecurringOrderCancelScreen$lambda$7(NavController.this, contentPadding, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderCancelScreen$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RecurringOrderCancelScreen$lambda$2$lambda$1(State state) {
        return RecurringOrderCancelScreen$lambda$0(state) instanceof LiveDataResult.Loading;
    }

    public static final void RecurringOrderCancelScreenContent(final LiveDataResult<Unit> liveDataResult, final Function0<Unit> onRetry, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Composer startRestartGroup = composer.startRestartGroup(-1925959643);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderCancelScreenContent)N(uiState,onRetry,modifier):RecurringOrderCancelScreen.kt#hafpbo");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(liveDataResult) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onRetry) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1925959643, i3, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenContent (RecurringOrderCancelScreen.kt:51)");
            }
            if (!(liveDataResult instanceof LiveDataResult.ErrorException) && !(liveDataResult instanceof LiveDataResult.Failure)) {
                startRestartGroup.startReplaceGroup(202300445);
            } else {
                startRestartGroup.startReplaceGroup(204655050);
                ComposerKt.sourceInformation(startRestartGroup, "55@2381L35");
                ErrorPlaceholder(onRetry, modifier, startRestartGroup, (i3 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 0);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderCancelScreenContent$lambda$8;
                    RecurringOrderCancelScreenContent$lambda$8 = RecurringOrderCancelScreenKt.RecurringOrderCancelScreenContent$lambda$8(LiveDataResult.this, onRetry, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderCancelScreenContent$lambda$8;
                }
            });
        }
    }

    private static final void ErrorPlaceholder(final Function0<Unit> function0, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1810432943);
        ComposerKt.sourceInformation(startRestartGroup, "C(ErrorPlaceholder)N(onRetry,modifier)61@2548L7,65@2634L108,68@2763L141,73@2924L260,63@2561L658:RecurringOrderCancelScreen.kt#hafpbo");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1810432943, i3, -1, "com.moneyfarm.sections.recurringOrder.ErrorPlaceholder (RecurringOrderCancelScreen.kt:60)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ResultScreenContentKt.ResultScreenContent(ComposableSingletons$RecurringOrderCancelScreenKt.INSTANCE.m20782getLambda$1023192172$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(-1155515917, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ErrorPlaceholder$lambda$9;
                    ErrorPlaceholder$lambda$9 = RecurringOrderCancelScreenKt.ErrorPlaceholder$lambda$9(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ErrorPlaceholder$lambda$9;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1287839662, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ErrorPlaceholder$lambda$10;
                    ErrorPlaceholder$lambda$10 = RecurringOrderCancelScreenKt.ErrorPlaceholder$lambda$10(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ErrorPlaceholder$lambda$10;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1481319135, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ErrorPlaceholder$lambda$11;
                    ErrorPlaceholder$lambda$11 = RecurringOrderCancelScreenKt.ErrorPlaceholder$lambda$11(SmithersContext.this, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ErrorPlaceholder$lambda$11;
                }
            }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 9) & 57344) | 3510, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ErrorPlaceholder$lambda$12;
                    ErrorPlaceholder$lambda$12 = RecurringOrderCancelScreenKt.ErrorPlaceholder$lambda$12(Function0.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ErrorPlaceholder$lambda$12;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorPlaceholder$lambda$9(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2648L84:RecurringOrderCancelScreen.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1155515917, i, -1, "com.moneyfarm.sections.recurringOrder.ErrorPlaceholder.<anonymous> (RecurringOrderCancelScreen.kt:66)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14028getInstrumentOrderRecurringOrderCancelResultFailTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorPlaceholder$lambda$10(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@2777L117:RecurringOrderCancelScreen.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1287839662, i, -1, "com.moneyfarm.sections.recurringOrder.ErrorPlaceholder.<anonymous> (RecurringOrderCancelScreen.kt:69)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14027getInstrumentOrderRecurringOrderCancelResultFailSubtitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorPlaceholder$lambda$11(SmithersContext smithersContext, Function0 function0, ColumnScope ResultScreenContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer, "C74@2938L236:RecurringOrderCancelScreen.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1481319135, i, -1, "com.moneyfarm.sections.recurringOrder.ErrorPlaceholder.<anonymous> (RecurringOrderCancelScreen.kt:74)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13914getGenericCtaTryAgainJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void LoadingOverlay(final boolean z, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1914361673);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoadingOverlay)N(isLoading)87@3339L7,87@3304L60,89@3396L46,89@3370L72:RecurringOrderCancelScreen.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1914361673, i2, -1, "com.moneyfarm.sections.recurringOrder.LoadingOverlay (RecurringOrderCancelScreen.kt:86)");
            }
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type com.moneyfarm.MfAbsActivity");
            State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState((MfAbsActivity) consume, startRestartGroup, 0);
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455559483, "CC(remember):RecurringOrderCancelScreen.kt#9igjgp");
            int i3 = i2 & 14;
            boolean changed = startRestartGroup.changed(rememberUpdatedState) | (i3 == 4);
            RecurringOrderCancelScreenKt$LoadingOverlay$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new RecurringOrderCancelScreenKt$LoadingOverlay$1$1(z, rememberUpdatedState, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, i3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LoadingOverlay$lambda$15;
                    LoadingOverlay$lambda$15 = RecurringOrderCancelScreenKt.LoadingOverlay$lambda$15(z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LoadingOverlay$lambda$15;
                }
            });
        }
    }

    private static final void SideEffectHandler(final RecurringOrderCancelViewModel recurringOrderCancelViewModel, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1621314534);
        ComposerKt.sourceInformation(startRestartGroup, "C(SideEffectHandler)N(viewModel)96@3572L7,97@3645L7,97@3610L64,99@3717L455,99@3680L492:RecurringOrderCancelScreen.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(recurringOrderCancelViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1621314534, i2, -1, "com.moneyfarm.sections.recurringOrder.SideEffectHandler (RecurringOrderCancelScreen.kt:95)");
            }
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Lifecycle lifecycle = ((LifecycleOwner) consume).getLifecycle();
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState((ComponentActivity) consume2, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 989870401, "CC(remember):RecurringOrderCancelScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(recurringOrderCancelViewModel) | startRestartGroup.changedInstance(lifecycle) | startRestartGroup.changed(rememberUpdatedState);
            RecurringOrderCancelScreenKt$SideEffectHandler$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new RecurringOrderCancelScreenKt$SideEffectHandler$1$1(recurringOrderCancelViewModel, lifecycle, rememberUpdatedState, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(recurringOrderCancelViewModel, lifecycle, (Function2) rememberedValue, startRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SideEffectHandler$lambda$18;
                    SideEffectHandler$lambda$18 = RecurringOrderCancelScreenKt.SideEffectHandler$lambda$18(RecurringOrderCancelViewModel.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SideEffectHandler$lambda$18;
                }
            });
        }
    }

    public static final void RecurringOrderCancelScreenContentErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-696318295);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderCancelScreenContentErrorPreview)117@4279L161:RecurringOrderCancelScreen.kt#hafpbo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-696318295, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenContentErrorPreview (RecurringOrderCancelScreen.kt:117)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringOrderCancelScreenKt.INSTANCE.getLambda$1691239973$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderCancelScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderCancelScreenContentErrorPreview$lambda$19;
                    RecurringOrderCancelScreenContentErrorPreview$lambda$19 = RecurringOrderCancelScreenKt.RecurringOrderCancelScreenContentErrorPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderCancelScreenContentErrorPreview$lambda$19;
                }
            });
        }
    }

    private static final LiveDataResult<Unit> RecurringOrderCancelScreen$lambda$0(State<? extends LiveDataResult<Unit>> state) {
        return state.getValue();
    }

    private static final boolean RecurringOrderCancelScreen$lambda$3(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfAbsActivity LoadingOverlay$lambda$13(State<? extends MfAbsActivity> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComponentActivity SideEffectHandler$lambda$16(State<? extends ComponentActivity> state) {
        return state.getValue();
    }
}
