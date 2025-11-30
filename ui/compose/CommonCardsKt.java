package com.moneyfarm.ui.compose;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommonCards.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"ContactUsCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ContactUsCardPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CommonCardsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsCard$lambda$1(Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        ContactUsCard(modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsCardPreview$lambda$2(int i, Composer composer, int i2) {
        ContactUsCardPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ContactUsCard(final Modifier modifier, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1314004812);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsCard)N(modifier,onClick)16@619L7,17@703L7,19@826L155,14@553L430:CommonCards.kt#b118cj");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1314004812, i3, -1, "com.moneyfarm.ui.compose.ContactUsCard (CommonCards.kt:14)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17267getSupportContactUsTitleJxLJQgU(), new MfSParam[0]);
            ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localSmithers2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i5 = (i3 & 14) | 1572864;
            Modifier modifier2 = modifier;
            InfoSmallCardKt.InfoSmallCard(modifier2, mo10998smithersCeaDx_A, ((SmithersContext) consume2).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17266getSupportContactUsDescriptionJxLJQgU(), new MfSParam[0]), Integer.valueOf(R.drawable.ic_signpost_advisor), null, null, ComposableLambdaKt.rememberComposableLambda(538738724, true, new Function3() { // from class: com.moneyfarm.ui.compose.CommonCardsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ContactUsCard$lambda$0;
                    ContactUsCard$lambda$0 = CommonCardsKt.ContactUsCard$lambda$0(Function0.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ContactUsCard$lambda$0;
                }
            }, startRestartGroup, 54), startRestartGroup, i5, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.CommonCardsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsCard$lambda$1;
                    ContactUsCard$lambda$1 = CommonCardsKt.ContactUsCard$lambda$1(Modifier.this, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsCard$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactUsCard$lambda$0(Function0 function0, ColumnScope InfoSmallCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
        ComposerKt.sourceInformation(composer, "C21@882L7,20@836L139:CommonCards.kt#b118cj");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538738724, i, -1, "com.moneyfarm.ui.compose.ContactUsCard.<anonymous> (CommonCards.kt:20)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17265getSupportContactUsCtaJxLJQgU(), new MfSParam[0]), null, 0, null, null, null, null, false, function0, composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void ContactUsCardPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-172788639);
        ComposerKt.sourceInformation(startRestartGroup, "C(ContactUsCardPreview)29@1068L71:CommonCards.kt#b118cj");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-172788639, i, -1, "com.moneyfarm.ui.compose.ContactUsCardPreview (CommonCards.kt:29)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CommonCardsKt.INSTANCE.m21307getLambda$987951259$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.CommonCardsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ContactUsCardPreview$lambda$2;
                    ContactUsCardPreview$lambda$2 = CommonCardsKt.ContactUsCardPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ContactUsCardPreview$lambda$2;
                }
            });
        }
    }
}
