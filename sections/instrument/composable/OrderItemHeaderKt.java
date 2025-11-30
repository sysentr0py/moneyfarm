package com.moneyfarm.sections.instrument.composable;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: OrderItemHeader.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b¨\u0006\r"}, d2 = {"OrderItemHeader", "", "item", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$TicketInfo;", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$TicketInfo;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "(Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$TicketInfo;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PreviewOrderItemHeader", "(Landroidx/compose/runtime/Composer;I)V", "PreviewOrderItemHeaderClickable", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderItemHeaderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemHeader$lambda$2(OrderItemUIModel.TicketInfo ticketInfo, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        OrderItemHeader(ticketInfo, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemHeader$lambda$7(OrderItemUIModel.TicketInfo ticketInfo, Modifier modifier, int i, int i2, Composer composer, int i3) {
        OrderItemHeader(ticketInfo, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrderItemHeader$lambda$8(int i, Composer composer, int i2) {
        PreviewOrderItemHeader(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrderItemHeaderClickable$lambda$9(int i, Composer composer, int i2) {
        PreviewOrderItemHeaderClickable(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OrderItemHeader(final OrderItemUIModel.TicketInfo item, Modifier modifier, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function0<Unit> function02;
        Composer composer2;
        final Modifier modifier3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        int i5;
        Function0<Unit> function04;
        Unit unit;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer startRestartGroup = composer.startRestartGroup(1734274580);
        ComposerKt.sourceInformation(startRestartGroup, "C(OrderItemHeader)N(item,modifier,onClick):OrderItemHeader.kt#rko8ef");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 256 : 128;
                if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    final Modifier.Companion companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i4 != 0) {
                        function02 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1734274580, i3, -1, "com.moneyfarm.sections.instrument.composable.OrderItemHeader (OrderItemHeader.kt:17)");
                    }
                    if (function02 == null) {
                        startRestartGroup.startReplaceGroup(1612602823);
                        startRestartGroup.endReplaceGroup();
                        modifier4 = companion;
                        unit = null;
                        function04 = function02;
                        composer2 = startRestartGroup;
                        i5 = 0;
                    } else {
                        startRestartGroup.startReplaceGroup(1612602824);
                        ComposerKt.sourceInformation(startRestartGroup, "*19@836L55,19@809L82");
                        modifier4 = companion;
                        Function0<Unit> function05 = function02;
                        i5 = 0;
                        SurfaceKt.m2554SurfaceLPr_se0(function05, null, false, null, 0L, 0L, null, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1639070543, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit OrderItemHeader$lambda$1$lambda$0;
                                OrderItemHeader$lambda$1$lambda$0 = OrderItemHeaderKt.OrderItemHeader$lambda$1$lambda$0(OrderItemUIModel.TicketInfo.this, companion, (Composer) obj, ((Integer) obj2).intValue());
                                return OrderItemHeader$lambda$1$lambda$0;
                            }
                        }, startRestartGroup, 54), startRestartGroup, ((i3 >> 6) & 14) | 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                        function04 = function05;
                        composer2 = startRestartGroup;
                        composer2.endReplaceGroup();
                        unit = Unit.INSTANCE;
                    }
                    if (unit != null) {
                        composer2.startReplaceGroup(190566534);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(190570099);
                        ComposerKt.sourceInformation(composer2, "22@901L31");
                        OrderItemHeader(item, modifier4, composer2, i3 & WebSocketProtocol.PAYLOAD_SHORT, i5);
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    function03 = function04;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function03 = function02;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit OrderItemHeader$lambda$2;
                            OrderItemHeader$lambda$2 = OrderItemHeaderKt.OrderItemHeader$lambda$2(OrderItemUIModel.TicketInfo.this, modifier3, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return OrderItemHeader$lambda$2;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function02 = function0;
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemHeader$lambda$1$lambda$0(OrderItemUIModel.TicketInfo ticketInfo, Modifier modifier, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C20@850L31:OrderItemHeader.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1639070543, i, -1, "com.moneyfarm.sections.instrument.composable.OrderItemHeader.<anonymous>.<anonymous> (OrderItemHeader.kt:20)");
            }
            OrderItemHeader(ticketInfo, modifier, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OrderItemHeader(final OrderItemUIModel.TicketInfo item, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer startRestartGroup = composer.startRestartGroup(-816216120);
        ComposerKt.sourceInformation(startRestartGroup, "C(OrderItemHeader)N(item,modifier)27@1067L385,27@1049L403:OrderItemHeader.kt#rko8ef");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-816216120, i3, -1, "com.moneyfarm.sections.instrument.composable.OrderItemHeader (OrderItemHeader.kt:26)");
                }
                int i5 = ((i3 >> 3) & 14) | 1572864;
                modifier3 = companion;
                SurfaceKt.m2553SurfaceFjzlyU(modifier3, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1624545788, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit OrderItemHeader$lambda$6;
                        OrderItemHeader$lambda$6 = OrderItemHeaderKt.OrderItemHeader$lambda$6(OrderItemUIModel.TicketInfo.this, (Composer) obj, ((Integer) obj2).intValue());
                        return OrderItemHeader$lambda$6;
                    }
                }, startRestartGroup, 54), startRestartGroup, i5, 62);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit OrderItemHeader$lambda$7;
                        OrderItemHeader$lambda$7 = OrderItemHeaderKt.OrderItemHeader$lambda$7(OrderItemUIModel.TicketInfo.this, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return OrderItemHeader$lambda$7;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemHeader$lambda$6(final OrderItemUIModel.TicketInfo ticketInfo, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C29@1114L180,35@1315L26,36@1369L67,28@1077L369:OrderItemHeader.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1624545788, i, -1, "com.moneyfarm.sections.instrument.composable.OrderItemHeader.<anonymous> (OrderItemHeader.kt:28)");
            }
            InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(813678604, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit OrderItemHeader$lambda$6$lambda$3;
                    OrderItemHeader$lambda$6$lambda$3 = OrderItemHeaderKt.OrderItemHeader$lambda$6$lambda$3(OrderItemUIModel.TicketInfo.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return OrderItemHeader$lambda$6$lambda$3;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(146612130, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OrderItemHeader$lambda$6$lambda$4;
                    OrderItemHeader$lambda$6$lambda$4 = OrderItemHeaderKt.OrderItemHeader$lambda$6$lambda$4(OrderItemUIModel.TicketInfo.this, (Composer) obj, ((Integer) obj2).intValue());
                    return OrderItemHeader$lambda$6$lambda$4;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-527454655, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OrderItemHeader$lambda$6$lambda$5;
                    OrderItemHeader$lambda$6$lambda$5 = OrderItemHeaderKt.OrderItemHeader$lambda$6$lambda$5(OrderItemUIModel.TicketInfo.this, (Composer) obj, ((Integer) obj2).intValue());
                    return OrderItemHeader$lambda$6$lambda$5;
                }
            }, composer, 54), null, composer, 438, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemHeader$lambda$6$lambda$3(OrderItemUIModel.TicketInfo ticketInfo, BoxScope InstrumentHeader, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InstrumentHeader, "$this$InstrumentHeader");
        ComposerKt.sourceInformation(composer, "C30@1132L148:OrderItemHeader.kt#rko8ef");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(813678604, i, -1, "com.moneyfarm.sections.instrument.composable.OrderItemHeader.<anonymous>.<anonymous> (OrderItemHeader.kt:30)");
            }
            InstrumentHeaderKt.InstrumentHeaderLogo(ticketInfo.getIconUrl(), ticketInfo.getIconPlaceholderRes(), null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemHeader$lambda$6$lambda$4(OrderItemUIModel.TicketInfo ticketInfo, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C35@1317L22:OrderItemHeader.kt#rko8ef");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(146612130, i, -1, "com.moneyfarm.sections.instrument.composable.OrderItemHeader.<anonymous>.<anonymous> (OrderItemHeader.kt:35)");
            }
            TextKt.m2626Text4IGK_g(ticketInfo.getTitleHeader(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemHeader$lambda$6$lambda$5(OrderItemUIModel.TicketInfo ticketInfo, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@1387L35:OrderItemHeader.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-527454655, i, -1, "com.moneyfarm.sections.instrument.composable.OrderItemHeader.<anonymous>.<anonymous> (OrderItemHeader.kt:37)");
            }
            String subTitleHeader = ticketInfo.getSubTitleHeader();
            if (subTitleHeader == null) {
                subTitleHeader = "";
            }
            TextKt.m2626Text4IGK_g(subTitleHeader, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PreviewOrderItemHeader(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1349246405);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewOrderItemHeader)47@1548L369:OrderItemHeader.kt#rko8ef");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1349246405, i, -1, "com.moneyfarm.sections.instrument.composable.PreviewOrderItemHeader (OrderItemHeader.kt:46)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$OrderItemHeaderKt.INSTANCE.m18972getLambda$1742323649$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewOrderItemHeader$lambda$8;
                    PreviewOrderItemHeader$lambda$8 = OrderItemHeaderKt.PreviewOrderItemHeader$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewOrderItemHeader$lambda$8;
                }
            });
        }
    }

    private static final void PreviewOrderItemHeaderClickable(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1479265057);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewOrderItemHeaderClickable)64@2003L440:OrderItemHeader.kt#rko8ef");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1479265057, i, -1, "com.moneyfarm.sections.instrument.composable.PreviewOrderItemHeaderClickable (OrderItemHeader.kt:63)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$OrderItemHeaderKt.INSTANCE.getLambda$1614885277$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewOrderItemHeaderClickable$lambda$9;
                    PreviewOrderItemHeaderClickable$lambda$9 = OrderItemHeaderKt.PreviewOrderItemHeaderClickable$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewOrderItemHeaderClickable$lambda$9;
                }
            });
        }
    }
}
