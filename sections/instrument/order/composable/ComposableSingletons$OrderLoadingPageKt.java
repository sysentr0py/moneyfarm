package com.moneyfarm.sections.instrument.order.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: OrderLoadingPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OrderLoadingPageKt {
    public static final ComposableSingletons$OrderLoadingPageKt INSTANCE = new ComposableSingletons$OrderLoadingPageKt();

    /* renamed from: lambda$-624727595, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f649lambda$624727595 = ComposableLambdaKt.composableLambdaInstance(-624727595, false, new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__624727595$lambda$0;
            lambda__624727595$lambda$0 = ComposableSingletons$OrderLoadingPageKt.lambda__624727595$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__624727595$lambda$0;
        }
    });

    /* renamed from: lambda$-303746794, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f648lambda$303746794 = ComposableLambdaKt.composableLambdaInstance(-303746794, false, new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__303746794$lambda$1;
            lambda__303746794$lambda$1 = ComposableSingletons$OrderLoadingPageKt.lambda__303746794$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__303746794$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1714854871 = ComposableLambdaKt.composableLambdaInstance(1714854871, false, new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1714854871$lambda$6;
            lambda_1714854871$lambda$6 = ComposableSingletons$OrderLoadingPageKt.lambda_1714854871$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1714854871$lambda$6;
        }
    });

    /* renamed from: lambda$-1199099237, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f647lambda$1199099237 = ComposableLambdaKt.composableLambdaInstance(-1199099237, false, new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1199099237$lambda$7;
            lambda__1199099237$lambda$7 = ComposableSingletons$OrderLoadingPageKt.lambda__1199099237$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1199099237$lambda$7;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$282209211 = ComposableLambdaKt.composableLambdaInstance(282209211, false, new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_282209211$lambda$8;
            lambda_282209211$lambda$8 = ComposableSingletons$OrderLoadingPageKt.lambda_282209211$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda_282209211$lambda$8;
        }
    });

    /* renamed from: getLambda$-1199099237$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19500getLambda$1199099237$app_playStoreRelease() {
        return f647lambda$1199099237;
    }

    /* renamed from: getLambda$-303746794$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19501getLambda$303746794$app_playStoreRelease() {
        return f648lambda$303746794;
    }

    /* renamed from: getLambda$-624727595$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19502getLambda$624727595$app_playStoreRelease() {
        return f649lambda$624727595;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1714854871$app_playStoreRelease() {
        return lambda$1714854871;
    }

    public final Function2<Composer, Integer, Unit> getLambda$282209211$app_playStoreRelease() {
        return lambda$282209211;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_282209211$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C26@1075L2147:OrderLoadingPage.kt#1157a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(282209211, i, -1, "com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt.lambda$282209211.<anonymous> (OrderLoadingPage.kt:26)");
            }
            SmithersContextKt.SmithersContext(null, f647lambda$1199099237, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1199099237$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C27@1105L2107:OrderLoadingPage.kt#1157a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1199099237, i, -1, "com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt.lambda$-1199099237.<anonymous> (OrderLoadingPage.kt:27)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1714854871, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1714854871$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C28@1166L859,48@2249L949,43@2042L1156:OrderLoadingPage.kt#1157a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1714854871, i, -1, "com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt.lambda$1714854871.<anonymous> (OrderLoadingPage.kt:28)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1291908078, "CC(remember):OrderLoadingPage.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = CollectionsKt.listOf((Object[]) new OrderItemUIModel[]{new OrderItemUIModel.TicketInfo("", "", null, R.drawable.ic_placeholder_mf, 4, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null), new OrderItemUIModel.ItemInfo("", null, "", null, null, null, 58, null)});
                composer.updateRememberedValue(rememberedValue);
            }
            final List list = (List) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1291873332, "CC(remember):OrderLoadingPage.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(list);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1714854871$lambda$6$lambda$5$lambda$4;
                        lambda_1714854871$lambda$6$lambda$5$lambda$4 = ComposableSingletons$OrderLoadingPageKt.lambda_1714854871$lambda$6$lambda$5$lambda$4(list, (LazyListScope) obj);
                        return lambda_1714854871$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(fillMaxSize$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue2, composer, 12582912, 382);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__624727595$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2541L15,53@2500L57:OrderLoadingPage.kt#1157a1");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-624727595, i, -1, "com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt.lambda$-624727595.<anonymous> (OrderLoadingPage.kt:53)");
            }
            TextKt.m2626Text4IGK_g(StringsKt.repeat(StringUtils.SPACE, 30), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, true, 0L, null, 0L, null, null, composer, 54, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__303746794$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@2640L15,54@2599L57:OrderLoadingPage.kt#1157a1");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-303746794, i, -1, "com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt.lambda$-303746794.<anonymous> (OrderLoadingPage.kt:54)");
            }
            TextKt.m2626Text4IGK_g(StringsKt.repeat(StringUtils.SPACE, 12), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, true, 0L, null, 0L, null, null, composer, 54, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1714854871$lambda$6$lambda$5$lambda$4(final List list, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$lambda_1714854871$lambda$6$lambda$5$lambda$4$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.order.composable.ComposableSingletons$OrderLoadingPageKt$lambda_1714854871$lambda$6$lambda$5$lambda$4$$inlined$itemsIndexed$default$3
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
                OrderItemUIModel orderItemUIModel = (OrderItemUIModel) list.get(i);
                composer.startReplaceGroup(-755891052);
                ComposerKt.sourceInformation(composer, "CN(index,item):OrderLoadingPage.kt#1157a1");
                if (orderItemUIModel instanceof OrderItemUIModel.ItemInfo) {
                    composer.startReplaceGroup(-755828247);
                    ComposerKt.sourceInformation(composer, "52@2439L253");
                    TradingBreakdownSliceKt.TradingBreakdownSlice(ComposableSingletons$OrderLoadingPageKt.INSTANCE.m19502getLambda$624727595$app_playStoreRelease(), ComposableSingletons$OrderLoadingPageKt.INSTANCE.m19501getLambda$303746794$app_playStoreRelease(), null, null, false, false, null, null, composer, 54, 252);
                    if (i != CollectionsKt.getLastIndex(list) - 1) {
                        composer.startReplaceGroup(-758230034);
                    } else {
                        composer.startReplaceGroup(-755489944);
                        ComposerKt.sourceInformation(composer, "57@2796L30");
                        TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
                    }
                    composer.endReplaceGroup();
                    composer.endReplaceGroup();
                } else if (orderItemUIModel instanceof OrderItemUIModel.TicketInfo) {
                    composer.startReplaceGroup(-755295884);
                    ComposerKt.sourceInformation(composer, "62@2988L26");
                    InstrumentHeaderKt.InstrumentHeaderSkeleton(null, composer, 0, 1);
                    composer.endReplaceGroup();
                } else {
                    if (!Intrinsics.areEqual(orderItemUIModel, OrderItemUIModel.Divider.INSTANCE)) {
                        composer.startReplaceGroup(1499637071);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1499660946);
                    ComposerKt.sourceInformation(composer, "65@3102L30");
                    TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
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
}
