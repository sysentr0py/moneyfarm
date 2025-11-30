package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOCollectionGroupPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$XOCollectionGroupPageKt {
    public static final ComposableSingletons$XOCollectionGroupPageKt INSTANCE = new ComposableSingletons$XOCollectionGroupPageKt();

    /* renamed from: lambda$-1158807677, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f621lambda$1158807677 = ComposableLambdaKt.composableLambdaInstance(-1158807677, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1158807677$lambda$0;
            lambda__1158807677$lambda$0 = ComposableSingletons$XOCollectionGroupPageKt.lambda__1158807677$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1158807677$lambda$0;
        }
    });
    private static Function3<PaddingValues, Composer, Integer, Unit> lambda$562263112 = ComposableLambdaKt.composableLambdaInstance(562263112, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_562263112$lambda$3;
            lambda_562263112$lambda$3 = ComposableSingletons$XOCollectionGroupPageKt.lambda_562263112$lambda$3((PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_562263112$lambda$3;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$547040016 = ComposableLambdaKt.composableLambdaInstance(547040016, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_547040016$lambda$4;
            lambda_547040016$lambda$4 = ComposableSingletons$XOCollectionGroupPageKt.lambda_547040016$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_547040016$lambda$4;
        }
    });

    /* renamed from: lambda$-91974608, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f622lambda$91974608 = ComposableLambdaKt.composableLambdaInstance(-91974608, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__91974608$lambda$5;
            lambda__91974608$lambda$5 = ComposableSingletons$XOCollectionGroupPageKt.lambda__91974608$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__91974608$lambda$5;
        }
    });

    /* renamed from: getLambda$-1158807677$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19175getLambda$1158807677$app_playStoreRelease() {
        return f621lambda$1158807677;
    }

    /* renamed from: getLambda$-91974608$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19176getLambda$91974608$app_playStoreRelease() {
        return f622lambda$91974608;
    }

    public final Function2<Composer, Integer, Unit> getLambda$547040016$app_playStoreRelease() {
        return lambda$547040016;
    }

    public final Function3<PaddingValues, Composer, Integer, Unit> getLambda$562263112$app_playStoreRelease() {
        return lambda$562263112;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1158807677$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1901L15:XOCollectionGroupPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1158807677, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt.lambda$-1158807677.<anonymous> (XOCollectionGroupPage.kt:41)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__91974608$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C216@8177L227:XOCollectionGroupPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-91974608, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt.lambda$-91974608.<anonymous> (XOCollectionGroupPage.kt:216)");
            }
            SmithersContextKt.SmithersContext(null, lambda$547040016, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_547040016$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C217@8203L195:XOCollectionGroupPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(547040016, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt.lambda$547040016.<anonymous> (XOCollectionGroupPage.kt:217)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, lambda$562263112, composer, 0, 100663296, 262143);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_562263112$lambda$3(PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)222@8386L2,218@8228L160:XOCollectionGroupPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i |= composer.changed(it) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(562263112, i, -1, "com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt.lambda$562263112.<anonymous> (XOCollectionGroupPage.kt:218)");
            }
            CollectionsGrid collectionsGrid = CollectionsGrid.INSTANCE;
            XOCollectionGroupUIModel.Type type = XOCollectionGroupUIModel.Type.Geographies;
            List<XOCollectionGroupUIModel.Item> previewEntries = CollectionsGrid.INSTANCE.getPreviewEntries();
            ComposerKt.sourceInformationMarkerStart(composer, -831023158, "CC(remember):XOCollectionGroupPage.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.ComposableSingletons$XOCollectionGroupPageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_562263112$lambda$3$lambda$2$lambda$1;
                        lambda_562263112$lambda$3$lambda$2$lambda$1 = ComposableSingletons$XOCollectionGroupPageKt.lambda_562263112$lambda$3$lambda$2$lambda$1((XOCollectionGroupUIModel.Item) obj);
                        return lambda_562263112$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            collectionsGrid.invoke(it, type, previewEntries, (Function1) rememberedValue, composer, (i & 14) | 27696);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_562263112$lambda$3$lambda$2$lambda$1(XOCollectionGroupUIModel.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
