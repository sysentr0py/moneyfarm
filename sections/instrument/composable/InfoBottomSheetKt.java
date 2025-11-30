package com.moneyfarm.sections.instrument.composable;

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
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoBottomSheet.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"InfoBottomSheet", "", "title", "", "message", "modifier", "Landroidx/compose/ui/Modifier;", "buttonMessage", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "onDismiss", "Lkotlin/Function0;", "InfoBottomSheet-DVSSGEo", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewInfoBottomSheet", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InfoBottomSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoBottomSheet_DVSSGEo$lambda$1(String str, String str2, Modifier modifier, String str3, Function0 function0, int i, int i2, Composer composer, int i3) {
        m18981InfoBottomSheetDVSSGEo(str, str2, modifier, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInfoBottomSheet$lambda$2(int i, Composer composer, int i2) {
        PreviewInfoBottomSheet(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0096  */
    /* renamed from: InfoBottomSheet-DVSSGEo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m18981InfoBottomSheetDVSSGEo(final String title, final String message, Modifier modifier, String str, final Function0<Unit> onDismiss, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final String str2;
        ScopeUpdateScope endRestartGroup;
        int i4;
        final String m13902getGenericCtaDismissJxLJQgU;
        int i5;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(-1412837086);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoBottomSheet)N(title,message,modifier,buttonMessage:com.moneyfarm.i18n.MfSSmithersKey,onDismiss)23@1134L712,23@1084L763:InfoBottomSheet.kt#rko8ef");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(message) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    if (startRestartGroup.changed(str != null ? MfSSmithersKey.m12702boximpl(str) : null)) {
                        i5 = 2048;
                        i3 |= i5;
                    }
                }
                i5 = 1024;
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
            }
            if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                } else {
                    Modifier.Companion companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i2 & 8) != 0) {
                        Modifier modifier3 = companion;
                        i4 = i3 & (-7169);
                        m13902getGenericCtaDismissJxLJQgU = MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU();
                        modifier2 = modifier3;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1412837086, i4, -1, "com.moneyfarm.sections.instrument.composable.InfoBottomSheet (InfoBottomSheet.kt:22)");
                        }
                        BottomSheetContentKt.BottomSheetContent(modifier2, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(637674089, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.InfoBottomSheetKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit InfoBottomSheet_DVSSGEo$lambda$0;
                                InfoBottomSheet_DVSSGEo$lambda$0 = InfoBottomSheetKt.InfoBottomSheet_DVSSGEo$lambda$0(title, message, m13902getGenericCtaDismissJxLJQgU, onDismiss, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return InfoBottomSheet_DVSSGEo$lambda$0;
                            }
                        }, startRestartGroup, 54), startRestartGroup, ((i4 >> 6) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str2 = m13902getGenericCtaDismissJxLJQgU;
                    } else {
                        modifier2 = companion;
                    }
                }
                i4 = i3;
                m13902getGenericCtaDismissJxLJQgU = str;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                BottomSheetContentKt.BottomSheetContent(modifier2, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(637674089, true, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.InfoBottomSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit InfoBottomSheet_DVSSGEo$lambda$0;
                        InfoBottomSheet_DVSSGEo$lambda$0 = InfoBottomSheetKt.InfoBottomSheet_DVSSGEo$lambda$0(title, message, m13902getGenericCtaDismissJxLJQgU, onDismiss, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return InfoBottomSheet_DVSSGEo$lambda$0;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i4 >> 6) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                if (ComposerKt.isTraceInProgress()) {
                }
                str2 = m13902getGenericCtaDismissJxLJQgU;
            } else {
                startRestartGroup.skipToGroupEnd();
                str2 = str;
            }
            final Modifier modifier4 = modifier2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.InfoBottomSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InfoBottomSheet_DVSSGEo$lambda$1;
                        InfoBottomSheet_DVSSGEo$lambda$1 = InfoBottomSheetKt.InfoBottomSheet_DVSSGEo$lambda$1(title, message, modifier4, str2, onDismiss, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InfoBottomSheet_DVSSGEo$lambda$1;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        final Modifier modifier42 = modifier2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoBottomSheet_DVSSGEo$lambda$0(String str, String str2, String str3, Function0 function0, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C24@1167L7,28@1311L10,29@1361L6,25@1183L213,33@1467L10,34@1520L6,31@1405L154,36@1568L272:InfoBottomSheet.kt#rko8ef");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(637674089, i, -1, "com.moneyfarm.sections.instrument.composable.InfoBottomSheet.<anonymous> (InfoBottomSheet.kt:24)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume).mo10998smithersCeaDx_A(str3, new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PreviewInfoBottomSheet(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-985472437);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInfoBottomSheet)51@1943L166:InfoBottomSheet.kt#rko8ef");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-985472437, i, -1, "com.moneyfarm.sections.instrument.composable.PreviewInfoBottomSheet (InfoBottomSheet.kt:50)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InfoBottomSheetKt.INSTANCE.m18966getLambda$1378549681$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.InfoBottomSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInfoBottomSheet$lambda$2;
                    PreviewInfoBottomSheet$lambda$2 = InfoBottomSheetKt.PreviewInfoBottomSheet$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInfoBottomSheet$lambda$2;
                }
            });
        }
    }
}
