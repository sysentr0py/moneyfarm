package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOAllAssetsFiltersSheet.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$XOAllAssetsFiltersSheetKt {
    public static final ComposableSingletons$XOAllAssetsFiltersSheetKt INSTANCE = new ComposableSingletons$XOAllAssetsFiltersSheetKt();

    /* renamed from: lambda$-1629101872, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f618lambda$1629101872 = ComposableLambdaKt.composableLambdaInstance(-1629101872, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1629101872$lambda$4;
            lambda__1629101872$lambda$4 = ComposableSingletons$XOAllAssetsFiltersSheetKt.lambda__1629101872$lambda$4((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1629101872$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2120290551 = ComposableLambdaKt.composableLambdaInstance(2120290551, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2120290551$lambda$5;
            lambda_2120290551$lambda$5 = ComposableSingletons$XOAllAssetsFiltersSheetKt.lambda_2120290551$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2120290551$lambda$5;
        }
    });

    /* renamed from: lambda$-74249257, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f619lambda$74249257 = ComposableLambdaKt.composableLambdaInstance(-74249257, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__74249257$lambda$6;
            lambda__74249257$lambda$6 = ComposableSingletons$XOAllAssetsFiltersSheetKt.lambda__74249257$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__74249257$lambda$6;
        }
    });

    /* renamed from: getLambda$-1629101872$app_playStoreRelease, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m19162getLambda$1629101872$app_playStoreRelease() {
        return f618lambda$1629101872;
    }

    /* renamed from: getLambda$-74249257$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19163getLambda$74249257$app_playStoreRelease() {
        return f619lambda$74249257;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2120290551$app_playStoreRelease() {
        return lambda$2120290551;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__74249257$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C186@7422L640:XOAllAssetsFiltersSheet.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-74249257, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt.lambda$-74249257.<anonymous> (XOAllAssetsFiltersSheet.kt:186)");
            }
            SmithersContextKt.SmithersContext(null, lambda$2120290551, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2120290551$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C187@7448L608:XOAllAssetsFiltersSheet.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2120290551, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt.lambda$2120290551.<anonymous> (XOAllAssetsFiltersSheet.kt:187)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, f618lambda$1629101872, composer, 196992, 27);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1629101872$lambda$4(ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C200@8010L2,201@8030L2,190@7524L522:XOAllAssetsFiltersSheet.kt#6i9sck");
        if ((i & 6) == 0) {
            i |= composer.changed(BottomSheetContent) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1629101872, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt.lambda$-1629101872.<anonymous> (XOAllAssetsFiltersSheet.kt:190)");
            }
            AssetTypeEntity assetTypeEntity = AssetTypeEntity.ETF;
            XOFiltersUIModel xOFiltersUIModel = new XOFiltersUIModel(new SortTypeEntity(InstrumentsSortFieldEntity.Capitalization, SortTypeEntity.Order.Ascending), CollectionsKt.listOf((Object[]) new InstrumentsSortFieldEntity[]{InstrumentsSortFieldEntity.Name, InstrumentsSortFieldEntity.Capitalization, InstrumentsSortFieldEntity.LatestPrice}));
            ComposerKt.sourceInformationMarkerStart(composer, 2096180050, "CC(remember):XOAllAssetsFiltersSheet.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1629101872$lambda$4$lambda$1$lambda$0;
                        lambda__1629101872$lambda$4$lambda$1$lambda$0 = ComposableSingletons$XOAllAssetsFiltersSheetKt.lambda__1629101872$lambda$4$lambda$1$lambda$0((SortTypeEntity) obj);
                        return lambda__1629101872$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2096180690, "CC(remember):XOAllAssetsFiltersSheet.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOAllAssetsFiltersSheetKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheetContent(BottomSheetContent, assetTypeEntity, xOFiltersUIModel, function1, (Function0) rememberedValue2, composer, (i & 14) | 27696);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1629101872$lambda$4$lambda$1$lambda$0(SortTypeEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
