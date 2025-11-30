package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetsCarousel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AssetsCarouselKt {
    public static final ComposableSingletons$AssetsCarouselKt INSTANCE = new ComposableSingletons$AssetsCarouselKt();

    /* renamed from: lambda$-1140363649, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f612lambda$1140363649 = ComposableLambdaKt.composableLambdaInstance(-1140363649, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1140363649$lambda$2;
            lambda__1140363649$lambda$2 = ComposableSingletons$AssetsCarouselKt.lambda__1140363649$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1140363649$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1830525279 = ComposableLambdaKt.composableLambdaInstance(1830525279, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1830525279$lambda$3;
            lambda_1830525279$lambda$3 = ComposableSingletons$AssetsCarouselKt.lambda_1830525279$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1830525279$lambda$3;
        }
    });

    /* renamed from: lambda$-1004008885, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f611lambda$1004008885 = ComposableLambdaKt.composableLambdaInstance(-1004008885, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1004008885$lambda$6;
            lambda__1004008885$lambda$6 = ComposableSingletons$AssetsCarouselKt.lambda__1004008885$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1004008885$lambda$6;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1966880043 = ComposableLambdaKt.composableLambdaInstance(1966880043, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1966880043$lambda$7;
            lambda_1966880043$lambda$7 = ComposableSingletons$AssetsCarouselKt.lambda_1966880043$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1966880043$lambda$7;
        }
    });

    /* renamed from: getLambda$-1004008885$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19152getLambda$1004008885$app_playStoreRelease() {
        return f611lambda$1004008885;
    }

    /* renamed from: getLambda$-1140363649$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19153getLambda$1140363649$app_playStoreRelease() {
        return f612lambda$1140363649;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1830525279$app_playStoreRelease() {
        return lambda$1830525279;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1966880043$app_playStoreRelease() {
        return lambda$1966880043;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1830525279$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@5110L207:AssetsCarousel.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1830525279, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt.lambda$1830525279.<anonymous> (AssetsCarousel.kt:129)");
            }
            SmithersContextKt.SmithersContext(null, f612lambda$1140363649, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1140363649$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@5309L2,130@5136L175:AssetsCarousel.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1140363649, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt.lambda$-1140363649.<anonymous> (AssetsCarousel.kt:130)");
            }
            AssetsCarousel assetsCarousel = AssetsCarousel.INSTANCE;
            XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode = XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large;
            List<XOAssetItemUIModel> dummyInstruments = AssetsCarousel.INSTANCE.getDummyInstruments();
            ComposerKt.sourceInformationMarkerStart(composer, -672800351, "CC(remember):AssetsCarousel.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1140363649$lambda$2$lambda$1$lambda$0;
                        lambda__1140363649$lambda$2$lambda$1$lambda$0 = ComposableSingletons$AssetsCarouselKt.lambda__1140363649$lambda$2$lambda$1$lambda$0((String) obj);
                        return lambda__1140363649$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            assetsCarousel.invoke(viewMode, dummyInstruments, null, false, (Function1) rememberedValue, composer, 221190, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1140363649$lambda$2$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1966880043$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@5406L207:AssetsCarousel.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1966880043, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt.lambda$1966880043.<anonymous> (AssetsCarousel.kt:140)");
            }
            SmithersContextKt.SmithersContext(null, f611lambda$1004008885, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1004008885$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C144@5605L2,141@5432L175:AssetsCarousel.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1004008885, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt.lambda$-1004008885.<anonymous> (AssetsCarousel.kt:141)");
            }
            AssetsCarousel assetsCarousel = AssetsCarousel.INSTANCE;
            XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode = XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Small;
            List<XOAssetItemUIModel> dummyInstruments = AssetsCarousel.INSTANCE.getDummyInstruments();
            ComposerKt.sourceInformationMarkerStart(composer, 1515108973, "CC(remember):AssetsCarousel.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$AssetsCarouselKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1004008885$lambda$6$lambda$5$lambda$4;
                        lambda__1004008885$lambda$6$lambda$5$lambda$4 = ComposableSingletons$AssetsCarouselKt.lambda__1004008885$lambda$6$lambda$5$lambda$4((String) obj);
                        return lambda__1004008885$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            assetsCarousel.invoke(viewMode, dummyInstruments, null, false, (Function1) rememberedValue, composer, 221190, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1004008885$lambda$6$lambda$5$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
