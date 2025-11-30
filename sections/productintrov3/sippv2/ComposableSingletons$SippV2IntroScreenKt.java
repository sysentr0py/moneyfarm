package com.moneyfarm.sections.productintrov3.sippv2;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.delegators.Route;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SippV2IntroScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$SippV2IntroScreenKt {
    public static final ComposableSingletons$SippV2IntroScreenKt INSTANCE = new ComposableSingletons$SippV2IntroScreenKt();

    /* renamed from: lambda$-741260819, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f759lambda$741260819 = ComposableLambdaKt.composableLambdaInstance(-741260819, false, new Function2() { // from class: com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__741260819$lambda$0;
            lambda__741260819$lambda$0 = ComposableSingletons$SippV2IntroScreenKt.lambda__741260819$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__741260819$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$924122317 = ComposableLambdaKt.composableLambdaInstance(924122317, false, new Function2() { // from class: com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_924122317$lambda$1;
            lambda_924122317$lambda$1 = ComposableSingletons$SippV2IntroScreenKt.lambda_924122317$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_924122317$lambda$1;
        }
    });

    /* renamed from: getLambda$-741260819$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20600getLambda$741260819$app_playStoreRelease() {
        return f759lambda$741260819;
    }

    public final Function2<Composer, Integer, Unit> getLambda$924122317$app_playStoreRelease() {
        return lambda$924122317;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_924122317$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@2692L1634:SippV2IntroScreen.kt#3t9w6j");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(924122317, i, -1, "com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt.lambda$924122317.<anonymous> (SippV2IntroScreen.kt:76)");
            }
            SmithersContextKt.SmithersContext(null, f759lambda$741260819, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__741260819$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C77@2745L7,78@2765L1551:SippV2IntroScreen.kt#3t9w6j");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-741260819, i, -1, "com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt.lambda$-741260819.<anonymous> (SippV2IntroScreen.kt:77)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SippV2IntroScreenKt.SippV2ProductIntroScreen(null, new ComposableSingletons$SippV2IntroScreenKt$lambda$741260819$1$1(composer, (SmithersContext) consume), new AppRouter() { // from class: com.moneyfarm.sections.productintrov3.sippv2.ComposableSingletons$SippV2IntroScreenKt$lambda$-741260819$1$2
                @Override // com.moneyfarm.ds.delegators.AppRouter
                public boolean canHandleDeepLink(String url, boolean fromExternalIntent) {
                    return true;
                }

                @Override // com.moneyfarm.ds.delegators.AppRouter
                public boolean handleUri(FragmentActivity context, Uri uri, boolean fallbackOnExternalBrowser, boolean fromExternalIntent) {
                    return true;
                }

                @Override // com.moneyfarm.ds.delegators.AppRouter
                public void navigateTo(Context context, Route routeTo, boolean fromExternalIntent) {
                    Intrinsics.checkNotNullParameter(routeTo, "routeTo");
                }
            }, false, composer, 0, 9);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
