package com.moneyfarm.sections.instrument.order;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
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
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import coil3.disk.DiskLruCache;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.composable.BottomSheetEffect;
import com.moneyfarm.sections.instrument.composable.InfoBottomSheetKt;
import com.moneyfarm.sections.instrument.composable.OrderItemContentKt;
import com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import com.moneyfarm.sections.instrument.order.OrderViewModel;
import com.moneyfarm.sections.instrument.order.composable.OrderCancelBottomSheetKt;
import com.moneyfarm.sections.instrument.order.composable.OrderLoadingPageKt;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.ui.models.NotificationUiModel;
import com.moneyfarm.ui.models.NotificationUiModelKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InstrumentOrderDetailFragment.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\u0099\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00010\r2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0001¢\u0006\u0002\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u0084\u0002"}, d2 = {"InstrumentOrderDetailLayout", "", "state", "Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;", "bottomSheetEffect", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;", "bottomSheetState", "Landroidx/compose/material/ModalBottomSheetState;", "orderId", "", "modifier", "Landroidx/compose/ui/Modifier;", "onCancelOrder", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "updateBottomSheet", "onPlaceOrderAgainClick", "Lkotlin/Function0;", "onHeaderClick", "(Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;Landroidx/compose/material/ModalBottomSheetState;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewInstrumentOrderDetailLayout", "(Lcom/moneyfarm/sections/instrument/order/OrderViewModel$OrderDetailState;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "titleKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentOrderDetailFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$36(OrderViewModel.OrderDetailState orderDetailState, BottomSheetEffect bottomSheetEffect, ModalBottomSheetState modalBottomSheetState, String str, Modifier modifier, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        InstrumentOrderDetailLayout(orderDetailState, bottomSheetEffect, modalBottomSheetState, str, modifier, function1, function12, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentOrderDetailLayout$lambda$48(OrderViewModel.OrderDetailState orderDetailState, int i, Composer composer, int i2) {
        PreviewInstrumentOrderDetailLayout(orderDetailState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InstrumentOrderDetailLayout(final OrderViewModel.OrderDetailState state, final BottomSheetEffect bottomSheetEffect, final ModalBottomSheetState bottomSheetState, final String orderId, Modifier modifier, final Function1<? super String, Unit> onCancelOrder, final Function1<? super BottomSheetEffect, Unit> updateBottomSheet, final Function0<Unit> onPlaceOrderAgainClick, final Function0<Unit> onHeaderClick, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bottomSheetEffect, "bottomSheetEffect");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(onCancelOrder, "onCancelOrder");
        Intrinsics.checkNotNullParameter(updateBottomSheet, "updateBottomSheet");
        Intrinsics.checkNotNullParameter(onPlaceOrderAgainClick, "onPlaceOrderAgainClick");
        Intrinsics.checkNotNullParameter(onHeaderClick, "onHeaderClick");
        Composer startRestartGroup = composer.startRestartGroup(590216443);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentOrderDetailLayout)N(state,bottomSheetEffect,bottomSheetState,orderId,modifier,onCancelOrder,updateBottomSheet,onPlaceOrderAgainClick,onHeaderClick)196@9803L24,200@9911L1787,245@11744L5699,198@9833L7610:InstrumentOrderDetailFragment.kt#8og4gu");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(bottomSheetEffect) : startRestartGroup.changedInstance(bottomSheetEffect) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? startRestartGroup.changed(bottomSheetState) : startRestartGroup.changedInstance(bottomSheetState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(orderId) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(onCancelOrder) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(updateBottomSheet) ? 1048576 : 524288;
            }
            if ((12582912 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(onPlaceOrderAgainClick) ? 8388608 : 4194304;
            }
            if ((100663296 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(onHeaderClick) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            i4 = i3;
            if (startRestartGroup.shouldExecute((38347923 & i4) == 38347922, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i5 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(590216443, i4, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailLayout (InstrumentOrderDetailFragment.kt:195)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                composer2 = startRestartGroup;
                Modifier modifier4 = modifier2;
                MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-714083950, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InstrumentOrderDetailLayout$lambda$12;
                        InstrumentOrderDetailLayout$lambda$12 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$12(BottomSheetEffect.this, updateBottomSheet, bottomSheetState, coroutineScope, onCancelOrder, orderId, (Composer) obj, ((Integer) obj2).intValue());
                        return InstrumentOrderDetailLayout$lambda$12;
                    }
                }, startRestartGroup, 54), modifier4, null, bottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-2147076951, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InstrumentOrderDetailLayout$lambda$35;
                        InstrumentOrderDetailLayout$lambda$35 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35(OrderViewModel.OrderDetailState.this, updateBottomSheet, onHeaderClick, onPlaceOrderAgainClick, (Composer) obj, ((Integer) obj2).intValue());
                        return InstrumentOrderDetailLayout$lambda$35;
                    }
                }, startRestartGroup, 54), composer2, ((i4 >> 9) & b.p) | 6 | (ModalBottomSheetState.$stable << 9) | ((i4 << 3) & 7168), 6, PointerIconCompat.TYPE_NO_DROP);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InstrumentOrderDetailLayout$lambda$36;
                        InstrumentOrderDetailLayout$lambda$36 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$36(OrderViewModel.OrderDetailState.this, bottomSheetEffect, bottomSheetState, orderId, modifier3, onCancelOrder, updateBottomSheet, onPlaceOrderAgainClick, onHeaderClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InstrumentOrderDetailLayout$lambda$36;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        if ((100663296 & i) == 0) {
        }
        i4 = i3;
        if (startRestartGroup.shouldExecute((38347923 & i4) == 38347922, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$12(BottomSheetEffect bottomSheetEffect, final Function1 function1, ModalBottomSheetState modalBottomSheetState, CoroutineScope coroutineScope, final Function1 function12, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:InstrumentOrderDetailFragment.kt#8og4gu");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-714083950, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailLayout.<anonymous> (InstrumentOrderDetailFragment.kt:201)");
            }
            if (bottomSheetEffect instanceof BottomSheetEffect.GenericMessage) {
                composer.startReplaceGroup(-301830627);
                ComposerKt.sourceInformation(composer, "203@10109L96,203@10029L177,207@10272L88,207@10228L132");
                BottomSheetEffect.GenericMessage genericMessage = (BottomSheetEffect.GenericMessage) bottomSheetEffect;
                String title = genericMessage.getTitle();
                String message = genericMessage.getMessage();
                ComposerKt.sourceInformationMarkerStart(composer, 960097842, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changed = composer.changed(function1);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentOrderDetailLayout$lambda$12$lambda$1$lambda$0;
                            InstrumentOrderDetailLayout$lambda$12$lambda$1$lambda$0 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$12$lambda$1$lambda$0(Function1.this);
                            return InstrumentOrderDetailLayout$lambda$12$lambda$1$lambda$0;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InfoBottomSheetKt.m18981InfoBottomSheetDVSSGEo(title, message, null, null, (Function0) rememberedValue, composer, 0, 12);
                Boolean valueOf = Boolean.valueOf(!modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 960103050, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$2$1 rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$2$1(coroutineScope, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
                composer.endReplaceGroup();
            } else if (bottomSheetEffect instanceof BottomSheetEffect.CancelMessage) {
                composer.startReplaceGroup(-301405462);
                ComposerKt.sourceInformation(composer, "213@10497L77,215@10588L96,213@10456L229,218@10750L88,218@10706L132");
                ComposerKt.sourceInformationMarkerStart(composer, 960110239, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changed2 = composer.changed(function12) | composer.changed(str);
                Object rememberedValue3 = composer.rememberedValue();
                if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentOrderDetailLayout$lambda$12$lambda$4$lambda$3;
                            InstrumentOrderDetailLayout$lambda$12$lambda$4$lambda$3 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$12$lambda$4$lambda$3(Function1.this, str);
                            return InstrumentOrderDetailLayout$lambda$12$lambda$4$lambda$3;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                Function0 function0 = (Function0) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 960113170, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changed3 = composer.changed(function1);
                Object rememberedValue4 = composer.rememberedValue();
                if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentOrderDetailLayout$lambda$12$lambda$6$lambda$5;
                            InstrumentOrderDetailLayout$lambda$12$lambda$6$lambda$5 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$12$lambda$6$lambda$5(Function1.this);
                            return InstrumentOrderDetailLayout$lambda$12$lambda$6$lambda$5;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                OrderCancelBottomSheetKt.OrderCancelBottomSheetContent(null, function0, (Function0) rememberedValue4, composer, 0, 1);
                Boolean valueOf2 = Boolean.valueOf(!modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 960118346, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$5$1 rememberedValue5 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$5$1(coroutineScope, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 0);
                composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(bottomSheetEffect, BottomSheetEffect.Hide.INSTANCE)) {
                composer.startReplaceGroup(-300950971);
                ComposerKt.sourceInformation(composer, "224@10965L88,224@10922L131");
                Boolean valueOf3 = Boolean.valueOf(modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 960125226, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$6$1 rememberedValue6 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$6$1(coroutineScope, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (!(bottomSheetEffect instanceof BottomSheetEffect.GenericKeyMessage)) {
                    composer.startReplaceGroup(960093621);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-300710287);
                ComposerKt.sourceInformation(composer, "231@11208L7,232@11292L7,233@11376L104,230@11153L349,238@11568L88,238@11524L132");
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                BottomSheetEffect.GenericKeyMessage genericKeyMessage = (BottomSheetEffect.GenericKeyMessage) bottomSheetEffect;
                String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(genericKeyMessage.m18956getTitleKeyJxLJQgU(), new MfSParam[0]);
                ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = composer.consume(localSmithers2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String mo10998smithersCeaDx_A2 = ((SmithersContext) consume2).mo10998smithersCeaDx_A(genericKeyMessage.m18955getMessageKeyJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, 960138394, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changed4 = composer.changed(function1);
                Object rememberedValue7 = composer.rememberedValue();
                if (changed4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentOrderDetailLayout$lambda$12$lambda$10$lambda$9;
                            InstrumentOrderDetailLayout$lambda$12$lambda$10$lambda$9 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$12$lambda$10$lambda$9(Function1.this);
                            return InstrumentOrderDetailLayout$lambda$12$lambda$10$lambda$9;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InfoBottomSheetKt.m18981InfoBottomSheetDVSSGEo(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, null, null, (Function0) rememberedValue7, composer, 0, 12);
                Boolean valueOf4 = Boolean.valueOf(!modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 960144522, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changedInstance4 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$8$1 rememberedValue8 = composer.rememberedValue();
                if (changedInstance4 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$1$8$1(coroutineScope, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer, 0);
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
    public static final Unit InstrumentOrderDetailLayout$lambda$12$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(BottomSheetEffect.Hide.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$12$lambda$4$lambda$3(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$12$lambda$6$lambda$5(Function1 function1) {
        function1.invoke(BottomSheetEffect.Hide.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$12$lambda$10$lambda$9(Function1 function1) {
        function1.invoke(BottomSheetEffect.Hide.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35(final OrderViewModel.OrderDetailState orderDetailState, final Function1 function1, final Function0 function0, final Function0 function02, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C246@11781L7,248@11830L853,267@12694L4743,247@11797L5640:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2147076951, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailLayout.<anonymous> (InstrumentOrderDetailFragment.kt:246)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1828872950, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentOrderDetailLayout$lambda$35$lambda$16;
                    InstrumentOrderDetailLayout$lambda$35$lambda$16 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$16(OrderViewModel.OrderDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentOrderDetailLayout$lambda$35$lambda$16;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1746669455, true, new Function3() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentOrderDetailLayout$lambda$35$lambda$34;
                    InstrumentOrderDetailLayout$lambda$35$lambda$34 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$34(OrderViewModel.OrderDetailState.this, context, function1, function0, function02, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentOrderDetailLayout$lambda$35$lambda$34;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$16(final OrderViewModel.OrderDetailState orderDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C250@11887L662,249@11848L821:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1828872950, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailLayout.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:249)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1186528435, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentOrderDetailLayout$lambda$35$lambda$16$lambda$15;
                    InstrumentOrderDetailLayout$lambda$35$lambda$16$lambda$15 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$16$lambda$15(OrderViewModel.OrderDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentOrderDetailLayout$lambda$35$lambda$16$lambda$15;
                }
            }, composer, 54), null, null, false, ComposableSingletons$InstrumentOrderDetailFragmentKt.INSTANCE.m19480getLambda$408322633$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$16$lambda$15(final OrderViewModel.OrderDetailState orderDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C251@11929L527,260@12500L7,260@12481L46:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1186528435, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailLayout.<anonymous>.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:251)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 2087494466, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changed = composer.changed(orderDetailState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0<MfSSmithersKey>() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$2$1$1$titleKey$2$1

                    /* compiled from: InstrumentOrderDetailFragment.kt */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    /* loaded from: classes10.dex */
                    public static final /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[InstrumentTradingFlowTypeUI.values().length];
                            try {
                                iArr[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ MfSSmithersKey invoke() {
                        String m19492invoke2ABpdfo = m19492invoke2ABpdfo();
                        if (m19492invoke2ABpdfo != null) {
                            return MfSSmithersKey.m12702boximpl(m19492invoke2ABpdfo);
                        }
                        return null;
                    }

                    /* renamed from: invoke-2ABpdfo, reason: not valid java name */
                    public final String m19492invoke2ABpdfo() {
                        OrderViewModel.OrderDetailState orderDetailState2 = OrderViewModel.OrderDetailState.this;
                        OrderViewModel.OrderDetailState.Success success = orderDetailState2 instanceof OrderViewModel.OrderDetailState.Success ? (OrderViewModel.OrderDetailState.Success) orderDetailState2 : null;
                        InstrumentTradingFlowTypeUI orderType = success != null ? success.getOrderType() : null;
                        int i2 = orderType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[orderType.ordinal()];
                        if (i2 == 1) {
                            return MfSSmithersKey.INSTANCE.m14068getInstrumentOrderTitleBuyJxLJQgU();
                        }
                        if (i2 != 2) {
                            return null;
                        }
                        return MfSSmithersKey.INSTANCE.m14069getInstrumentOrderTitleSellJxLJQgU();
                    }
                });
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(InstrumentOrderDetailLayout$lambda$35$lambda$16$lambda$15$lambda$14((State) rememberedValue), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$34(final OrderViewModel.OrderDetailState orderDetailState, Context context, final Function1 function1, final Function0 function0, Function0 function02, PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1746669455, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailLayout.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:268)");
            }
            if (!(orderDetailState instanceof OrderViewModel.OrderDetailState.Error)) {
                if (Intrinsics.areEqual(orderDetailState, OrderViewModel.OrderDetailState.Loading.INSTANCE)) {
                    composer.startReplaceGroup(782874691);
                    ComposerKt.sourceInformation(composer, "273@12950L18");
                    OrderLoadingPageKt.OrderLoadingPage(composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(orderDetailState instanceof OrderViewModel.OrderDetailState.Success)) {
                        composer.startReplaceGroup(782871648);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(-1500472717);
                    ComposerKt.sourceInformation(composer, "275@13053L4342");
                    Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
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
                    ComposerKt.sourceInformationMarkerStart(composer, 532765381, "C279@13327L2589,276@13146L2770:InstrumentOrderDetailFragment.kt#8og4gu");
                    Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -2061019848, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(orderDetailState) | composer.changed(function1) | composer.changed(function0);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27;
                                InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27(OrderViewModel.OrderDetailState.this, function0, function1, (LazyListScope) obj);
                                return InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LazyDslKt.LazyColumn(weight$default, null, m1218PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, TypedValues.PositionType.TYPE_PERCENT_X);
                    OrderViewModel.OperationUiButton operationButton = ((OrderViewModel.OrderDetailState.Success) orderDetailState).getOperationButton();
                    if (operationButton == null) {
                        composer.startReplaceGroup(535474438);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(535474439);
                        ComposerKt.sourceInformation(composer, "*325@16020L1327");
                        Modifier m1223paddingVpY3zN4$default2 = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default2);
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
                        Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                        }
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer, -776659379, "C:InstrumentOrderDetailFragment.kt#8og4gu");
                        if (operationButton instanceof OrderViewModel.OperationUiButton.CancelButtonUiModel) {
                            composer.startReplaceGroup(-776557762);
                            ComposerKt.sourceInformation(composer, "332@16630L145,327@16230L583");
                            String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13991getInstrumentOrderCtaCancelJxLJQgU(), new MfSParam[0]);
                            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            boolean isEnabled = ((OrderViewModel.OperationUiButton.CancelButtonUiModel) operationButton).isEnabled();
                            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer, -1687605874, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                            boolean changed = composer.changed(function1);
                            Object rememberedValue2 = composer.rememberedValue();
                            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda14
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29;
                                        InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(Function1.this);
                                        return InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29;
                                    }
                                };
                                composer.updateRememberedValue(rememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(m4toTextrcJrKQc, fillMaxWidth$default, secondary, null, null, null, isEnabled, false, (Function0) rememberedValue2, composer, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 184);
                            composer.endReplaceGroup();
                        } else {
                            if (!Intrinsics.areEqual(operationButton, OrderViewModel.OperationUiButton.PlaceOrderAgain.INSTANCE)) {
                                composer.startReplaceGroup(-1687621514);
                                composer.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composer.startReplaceGroup(-1687596903);
                            ComposerKt.sourceInformation(composer, "337@16903L380");
                            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13993getInstrumentOrderCtaReorderJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, function02, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
                            composer.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        Unit unit = Unit.INSTANCE;
                        composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                }
            } else {
                composer.startReplaceGroup(782869435);
                ComposerKt.sourceInformation(composer, "269@12805L84,269@12783L106");
                ComposerKt.sourceInformationMarkerStart(composer, 782870117, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(context) | composer.changedInstance(orderDetailState);
                InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$2$2$1$1 rememberedValue3 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$2$2$1$1(context, orderDetailState, null);
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(orderDetailState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27(final OrderViewModel.OrderDetailState orderDetailState, final Function0 function0, final Function1 function1, LazyListScope LazyColumn) {
        LazyListScope lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        OrderViewModel.OrderDetailState.Success success = (OrderViewModel.OrderDetailState.Success) orderDetailState;
        final NotificationUiModel notifications = success.getNotifications();
        if (notifications != null) {
            lazyListScope = LazyColumn;
            LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(1030806273, true, new Function3() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22;
                    InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22(NotificationUiModel.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22;
                }
            }), 3, null);
        } else {
            lazyListScope = LazyColumn;
        }
        final List<OrderItemUIModel> orderDetail = success.getOrderDetail();
        lazyListScope.items(orderDetail.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                orderDetail.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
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
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                OrderItemUIModel orderItemUIModel = (OrderItemUIModel) orderDetail.get(i);
                composer.startReplaceGroup(-748408384);
                ComposerKt.sourceInformation(composer, "CN(index,item):InstrumentOrderDetailFragment.kt#8og4gu");
                Function0 function02 = null;
                if (orderItemUIModel instanceof OrderItemUIModel.Divider) {
                    composer.startReplaceGroup(1084237878);
                    ComposerKt.sourceInformation(composer, "303@14746L30");
                    TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
                    composer.endReplaceGroup();
                } else if (orderItemUIModel instanceof OrderItemUIModel.ItemInfo) {
                    composer.startReplaceGroup(-748240334);
                    ComposerKt.sourceInformation(composer, "305@14887L776");
                    OrderItemUIModel.ItemInfo itemInfo = (OrderItemUIModel.ItemInfo) orderItemUIModel;
                    boolean z = i == 1;
                    boolean z2 = i == CollectionsKt.getLastIndex(((OrderViewModel.OrderDetailState.Success) orderDetailState).getOrderDetail());
                    final OrderItemUIModel.InfoContent info = itemInfo.getInfo();
                    if (info == null) {
                        composer.startReplaceGroup(-747923763);
                    } else {
                        composer.startReplaceGroup(-747923762);
                        ComposerKt.sourceInformation(composer, "*310@15231L344");
                        ComposerKt.sourceInformationMarkerStart(composer, -885587547, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                        boolean changedInstance = composer.changedInstance(info) | composer.changed(function1);
                        Object rememberedValue = composer.rememberedValue();
                        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            final Function1 function12 = function1;
                            rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$InstrumentOrderDetailLayout$2$2$2$1$1$2$1$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    if (OrderItemUIModel.InfoContent.this instanceof OrderItemUIModel.InfoContent.Action) {
                                        function12.invoke(new BottomSheetEffect.GenericMessage(((OrderItemUIModel.InfoContent.Action) OrderItemUIModel.InfoContent.this).getTitle(), ((OrderItemUIModel.InfoContent.Action) OrderItemUIModel.InfoContent.this).getMarkdown(), null, 4, null));
                                    }
                                }
                            };
                            composer.updateRememberedValue(rememberedValue);
                        }
                        function02 = (Function0) rememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer);
                    }
                    composer.endReplaceGroup();
                    OrderItemContentKt.OrderItemContent(itemInfo, z, z2, null, function02, composer, 0, 8);
                    composer.endReplaceGroup();
                } else {
                    if (!(orderItemUIModel instanceof OrderItemUIModel.TicketInfo)) {
                        composer.startReplaceGroup(1084236451);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1084270765);
                    ComposerKt.sourceInformation(composer, "319@15773L53");
                    OrderItemHeaderKt.OrderItemHeader((OrderItemUIModel.TicketInfo) orderItemUIModel, null, function0, composer, 0, 2);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22(final NotificationUiModel notificationUiModel, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C282@13485L7,286@13766L131,283@13529L961:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1030806273, i, -1, "com.moneyfarm.sections.instrument.order.InstrumentOrderDetailLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:282)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final View view = (View) consume;
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null);
            boolean z = notificationUiModel.getCardListener() != null;
            ComposerKt.sourceInformationMarkerStart(composer, -1532605852, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(notificationUiModel) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$19$lambda$18;
                        InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$19$lambda$18 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$19$lambda$18(NotificationUiModel.this, view);
                        return InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(m1225paddingqDBjuR0$default, z, null, null, null, (Function0) rememberedValue, 14, null);
            String title = notificationUiModel.getTitle();
            String text = notificationUiModel.getText();
            AlertCta.Link link = null;
            AlertStyle alertType$default = NotificationUiModelKt.toAlertType$default(notificationUiModel.getType(), null, 1, null);
            if (notificationUiModel.getCtaLabel() != null && notificationUiModel.getCtaListener() != null) {
                composer.startReplaceGroup(-265725289);
                ComposerKt.sourceInformation(composer, "293@14275L36");
                String ctaLabel = notificationUiModel.getCtaLabel();
                ComposerKt.sourceInformationMarkerStart(composer, -1532589659, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(notificationUiModel) | composer.changedInstance(view);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$21$lambda$20;
                            InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$21$lambda$20 = InstrumentOrderDetailFragmentKt.InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$21$lambda$20(NotificationUiModel.this, view);
                            return InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$21$lambda$20;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                link = new AlertCta.Link(ctaLabel, null, (Function0) rememberedValue2, 2, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-265553115);
                composer.endReplaceGroup();
            }
            AlertKt.Alert(title, text, m687clickableoSLSa3U$default, alertType$default, link, false, composer, 0, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$19$lambda$18(NotificationUiModel notificationUiModel, View view) {
        View.OnClickListener cardListener = notificationUiModel.getCardListener();
        if (cardListener != null) {
            cardListener.onClick(view);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$28$lambda$27$lambda$23$lambda$22$lambda$21$lambda$20(NotificationUiModel notificationUiModel, View view) {
        notificationUiModel.getCtaListener().invoke(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentOrderDetailLayout$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(Function1 function1) {
        function1.invoke(BottomSheetEffect.CancelMessage.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final void PreviewInstrumentOrderDetailLayout(@PreviewParameter(provider = OrderDetailStatePreviewProvider.class) final OrderViewModel.OrderDetailState orderDetailState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1755065602);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInstrumentOrderDetailLayout)N(state)356@17643L643,356@17628L658:InstrumentOrderDetailFragment.kt#8og4gu");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(orderDetailState) : startRestartGroup.changedInstance(orderDetailState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1755065602, i2, -1, "com.moneyfarm.sections.instrument.order.PreviewInstrumentOrderDetailLayout (InstrumentOrderDetailFragment.kt:355)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(901179258, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentOrderDetailLayout$lambda$47;
                    PreviewInstrumentOrderDetailLayout$lambda$47 = InstrumentOrderDetailFragmentKt.PreviewInstrumentOrderDetailLayout$lambda$47(OrderViewModel.OrderDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentOrderDetailLayout$lambda$47;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentOrderDetailLayout$lambda$48;
                    PreviewInstrumentOrderDetailLayout$lambda$48 = InstrumentOrderDetailFragmentKt.PreviewInstrumentOrderDetailLayout$lambda$48(OrderViewModel.OrderDetailState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentOrderDetailLayout$lambda$48;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentOrderDetailLayout$lambda$47(final OrderViewModel.OrderDetailState orderDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C357@17669L611,357@17653L627:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(901179258, i, -1, "com.moneyfarm.sections.instrument.order.PreviewInstrumentOrderDetailLayout.<anonymous> (InstrumentOrderDetailFragment.kt:357)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(146407002, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46;
                    PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46 = InstrumentOrderDetailFragmentKt.PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46(OrderViewModel.OrderDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46(final OrderViewModel.OrderDetailState orderDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C358@17691L579,358@17683L587:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(146407002, i, -1, "com.moneyfarm.sections.instrument.order.PreviewInstrumentOrderDetailLayout.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:358)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1006533014, true, new Function2() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45;
                    PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45 = InstrumentOrderDetailFragmentKt.PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45(OrderViewModel.OrderDetailState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45(OrderViewModel.OrderDetailState orderDetailState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C361@17812L154,366@18068L2,368@18147L2,370@18236L2,369@18187L2,359@17709L547:InstrumentOrderDetailFragment.kt#8og4gu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1006533014, i, -1, "com.moneyfarm.sections.instrument.order.PreviewInstrumentOrderDetailLayout.<anonymous>.<anonymous>.<anonymous> (InstrumentOrderDetailFragment.kt:359)");
            }
            ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, composer, 3078, 6);
            BottomSheetEffect.Hide hide = BottomSheetEffect.Hide.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 910596920, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$38$lambda$37;
                        PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$38$lambda$37 = InstrumentOrderDetailFragmentKt.PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$38$lambda$37((String) obj);
                        return PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$38$lambda$37;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 910599448, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$40$lambda$39;
                        PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$40$lambda$39 = InstrumentOrderDetailFragmentKt.PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$40$lambda$39((BottomSheetEffect) obj);
                        return PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$40$lambda$39;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 910602296, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function0 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 910600728, "CC(remember):InstrumentOrderDetailFragment.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.order.InstrumentOrderDetailFragmentKt$$ExternalSyntheticLambda7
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
            InstrumentOrderDetailLayout(orderDetailState, hide, rememberModalBottomSheetState, DiskLruCache.VERSION, null, function1, function12, function0, (Function0) rememberedValue4, composer, (ModalBottomSheetState.$stable << 6) | 115018800, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$38$lambda$37(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentOrderDetailLayout$lambda$47$lambda$46$lambda$45$lambda$40$lambda$39(BottomSheetEffect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final String InstrumentOrderDetailLayout$lambda$35$lambda$16$lambda$15$lambda$14(State<MfSSmithersKey> state) {
        MfSSmithersKey value = state.getValue();
        if (value != null) {
            return value.m12710unboximpl();
        }
        return null;
    }
}
