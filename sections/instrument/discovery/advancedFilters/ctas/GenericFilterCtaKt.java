package com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.FilterInfoMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: GenericFilterCta.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"GenericFilterCta", "", "modifier", "Landroidx/compose/ui/Modifier;", "message", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/FilterInfoMessage;", "onClose", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/FilterInfoMessage;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewDividendYeldCta", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GenericFilterCtaKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenericFilterCta$lambda$1(Modifier modifier, FilterInfoMessage filterInfoMessage, Function0 function0, int i, int i2, Composer composer, int i3) {
        GenericFilterCta(modifier, filterInfoMessage, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewDividendYeldCta$lambda$2(int i, Composer composer, int i2) {
        PreviewDividendYeldCta(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void GenericFilterCta(Modifier modifier, final FilterInfoMessage message, final Function0<Unit> onClose, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer startRestartGroup = composer.startRestartGroup(-1538638082);
        ComposerKt.sourceInformation(startRestartGroup, "C(GenericFilterCta)N(modifier,message,onClose)22@1057L671,22@1028L700:GenericFilterCta.kt#lqp4ma");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(message) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onClose) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1538638082, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.GenericFilterCta (GenericFilterCta.kt:21)");
            }
            BottomSheetContentKt.BottomSheetContent(modifier3, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1856645975, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.GenericFilterCtaKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit GenericFilterCta$lambda$0;
                    GenericFilterCta$lambda$0 = GenericFilterCtaKt.GenericFilterCta$lambda$0(FilterInfoMessage.this, onClose, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return GenericFilterCta$lambda$0;
                }
            }, startRestartGroup, 54), startRestartGroup, (i3 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.GenericFilterCtaKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit GenericFilterCta$lambda$1;
                    GenericFilterCta$lambda$1 = GenericFilterCtaKt.GenericFilterCta$lambda$1(Modifier.this, message, onClose, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return GenericFilterCta$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenericFilterCta$lambda$0(FilterInfoMessage filterInfoMessage, Function0 function0, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C23@1090L7,27@1262L10,28@1312L6,24@1106L241,30@1356L79,33@1444L278:GenericFilterCta.kt#lqp4ma");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1856645975, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.GenericFilterCta.<anonymous> (GenericFilterCta.kt:23)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(filterInfoMessage.m19479getTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(filterInfoMessage.m19478getDescriptionJxLJQgU(), new MfSParam[0]), null, null, 0, 0, 0, 0, composer, 0, WebSocketProtocol.PAYLOAD_SHORT);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(filterInfoMessage.m19477getButtonMessageJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PreviewDividendYeldCta(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(377289354);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewDividendYeldCta)48@1893L435:GenericFilterCta.kt#lqp4ma");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(377289354, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.PreviewDividendYeldCta (GenericFilterCta.kt:47)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$GenericFilterCtaKt.INSTANCE.getLambda$1663076102$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.GenericFilterCtaKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewDividendYeldCta$lambda$2;
                    PreviewDividendYeldCta$lambda$2 = GenericFilterCtaKt.PreviewDividendYeldCta$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewDividendYeldCta$lambda$2;
                }
            });
        }
    }
}
