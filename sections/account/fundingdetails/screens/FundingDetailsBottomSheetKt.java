package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsBottomSheet.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001au\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t\u0018\u00010\b2\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"FundingDetailsBottomSheet", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "title", "", "markdown", "cta", "Lkotlin/Pair;", "Lkotlin/Function0;", "secondaryCta", "iconBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "iconColor", "FundingDetailsBottomSheet-WMdw5o4", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Lkotlin/Pair;JJLandroidx/compose/runtime/Composer;II)V", "FundingDetailsBottomSheet_BankAccount", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsBottomSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBottomSheet_BankAccount$lambda$5(int i, Composer composer, int i2) {
        FundingDetailsBottomSheet_BankAccount(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBottomSheet_WMdw5o4$lambda$4(IconInterface iconInterface, String str, String str2, Pair pair, Pair pair2, long j, long j2, int i, int i2, Composer composer, int i3) {
        m18083FundingDetailsBottomSheetWMdw5o4(iconInterface, str, str2, pair, pair2, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* renamed from: FundingDetailsBottomSheet-WMdw5o4, reason: not valid java name */
    public static final void m18083FundingDetailsBottomSheetWMdw5o4(final IconInterface iconInterface, final String title, final String markdown, final Pair<String, ? extends Function0<Unit>> pair, Pair<String, ? extends Function0<Unit>> pair2, long j, long j2, Composer composer, final int i, final int i2) {
        int i3;
        long j3;
        final Pair<String, ? extends Function0<Unit>> pair3;
        final long j4;
        Composer composer2;
        final long j5;
        int i4;
        long j6;
        int i5;
        long j7;
        long j8;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Composer startRestartGroup = composer.startRestartGroup(-2023814182);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsBottomSheet)N(icon,title,markdown,cta,secondaryCta,iconBackgroundColor:c#ui.graphics.Color,iconColor:c#ui.graphics.Color)46@1794L10,47@1840L6,43@1671L200,49@1876L186,54@2067L10,73@2605L10:FundingDetailsBottomSheet.kt#13vzuu");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(iconInterface) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(title) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(markdown) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changed(pair2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= ((i2 & 32) == 0 && startRestartGroup.changed(j)) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            j3 = j2;
            i3 |= ((i2 & 64) == 0 && startRestartGroup.changed(j3)) ? 1048576 : 524288;
        } else {
            j3 = j2;
        }
        if (startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "31@1258L6,32@1339L6");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 32) != 0) {
                    i4 = -3670017;
                    j6 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getInfo().m12536getLightest0d7_KjU();
                    i3 &= -458753;
                } else {
                    i4 = -3670017;
                    j6 = j;
                }
                if ((i2 & 64) != 0) {
                    j3 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getInfo().m12538getStrong0d7_KjU();
                    i3 &= i4;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
                j6 = j;
            }
            long j9 = j3;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2023814182, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBottomSheet (FundingDetailsBottomSheet.kt:33)");
            }
            if (iconInterface != null) {
                startRestartGroup.startReplaceGroup(1302996291);
                ComposerKt.sourceInformation(startRestartGroup, "35@1415L245");
                int i8 = i3;
                long j10 = j6;
                i5 = i8;
                UniconKt.m12228UniconWithRoundBGlqbfp2Q(iconInterface, null, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), j10, 0.0f, j9, false, 0, startRestartGroup, (i8 & 14) | 48 | ((i8 >> 6) & 7168) | ((i8 >> 3) & 458752), 208);
                j8 = j10;
                j7 = j9;
                startRestartGroup = startRestartGroup;
            } else {
                i5 = i3;
                j7 = j9;
                j8 = j6;
                startRestartGroup.startReplaceGroup(1301593448);
            }
            startRestartGroup.endReplaceGroup();
            int i9 = i5;
            Composer composer3 = startRestartGroup;
            TextKt.m2626Text4IGK_g(title, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), composer3, (i9 >> 3) & 14, 0, 65528);
            Composer composer4 = composer3;
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(markdown, null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, composer4, (i9 >> 6) & 14, 102);
            SpacersKt.Spacer16(composer4, 0);
            if (pair != null) {
                composer4.startReplaceGroup(1303683375);
                ComposerKt.sourceInformation(composer4, "56@2109L10,62@2294L16,57@2128L182");
                SpacersKt.Spacer16(composer4, 0);
                String first = pair.getFirst();
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 734797002, "CC(remember):FundingDetailsBottomSheet.kt#9igjgp");
                boolean z = (i9 & 7168) == 2048;
                Object rememberedValue = composer4.rememberedValue();
                if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBottomSheetKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FundingDetailsBottomSheet_WMdw5o4$lambda$1$lambda$0;
                            FundingDetailsBottomSheet_WMdw5o4$lambda$1$lambda$0 = FundingDetailsBottomSheetKt.FundingDetailsBottomSheet_WMdw5o4$lambda$1$lambda$0(Pair.this);
                            return FundingDetailsBottomSheet_WMdw5o4$lambda$1$lambda$0;
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                i6 = 1;
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(first, fillMaxWidth$default, primary, null, null, null, false, false, (Function0) rememberedValue, composer4, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
                composer4 = composer4;
                composer4.endReplaceGroup();
                i7 = 1301593448;
            } else {
                i6 = 1;
                i7 = 1301593448;
                composer4.startReplaceGroup(1301593448);
                composer4.endReplaceGroup();
            }
            if (pair2 != null) {
                composer4.startReplaceGroup(1303930507);
                ComposerKt.sourceInformation(composer4, "71@2569L25,66@2392L202");
                if (pair != null) {
                    composer4.startReplaceGroup(734799555);
                    ComposerKt.sourceInformation(composer4, "65@2374L9");
                    SpacersKt.Spacer8(composer4, 0);
                } else {
                    composer4.startReplaceGroup(i7);
                }
                composer4.endReplaceGroup();
                String first2 = pair2.getFirst();
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i6, null);
                ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 734805811, "CC(remember):FundingDetailsBottomSheet.kt#9igjgp");
                int i10 = (i9 & 57344) == 16384 ? i6 : 0;
                Object rememberedValue2 = composer4.rememberedValue();
                if (i10 != 0 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    pair3 = pair2;
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBottomSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FundingDetailsBottomSheet_WMdw5o4$lambda$3$lambda$2;
                            FundingDetailsBottomSheet_WMdw5o4$lambda$3$lambda$2 = FundingDetailsBottomSheetKt.FundingDetailsBottomSheet_WMdw5o4$lambda$3$lambda$2(Pair.this);
                            return FundingDetailsBottomSheet_WMdw5o4$lambda$3$lambda$2;
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue2);
                } else {
                    pair3 = pair2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Composer composer5 = composer4;
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(first2, fillMaxWidth$default2, secondary, null, null, null, false, false, (Function0) rememberedValue2, composer5, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
                composer4 = composer5;
            } else {
                pair3 = pair2;
                composer4.startReplaceGroup(i7);
            }
            composer4.endReplaceGroup();
            SpacersKt.Spacer16(composer4, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composer4;
            j4 = j8;
            j5 = j7;
        } else {
            pair3 = pair2;
            startRestartGroup.skipToGroupEnd();
            j4 = j;
            composer2 = startRestartGroup;
            j5 = j3;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBottomSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsBottomSheet_WMdw5o4$lambda$4;
                    FundingDetailsBottomSheet_WMdw5o4$lambda$4 = FundingDetailsBottomSheetKt.FundingDetailsBottomSheet_WMdw5o4$lambda$4(IconInterface.this, title, markdown, pair, pair3, j4, j5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsBottomSheet_WMdw5o4$lambda$4;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBottomSheet_WMdw5o4$lambda$1$lambda$0(Pair pair) {
        ((Function0) pair.getSecond()).invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBottomSheet_WMdw5o4$lambda$3$lambda$2(Pair pair) {
        ((Function0) pair.getSecond()).invoke();
        return Unit.INSTANCE;
    }

    private static final void FundingDetailsBottomSheet_BankAccount(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(92927692);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsBottomSheet_BankAccount)78@2694L736:FundingDetailsBottomSheet.kt#13vzuu");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(92927692, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBottomSheet_BankAccount (FundingDetailsBottomSheet.kt:78)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FundingDetailsBottomSheetKt.INSTANCE.getLambda$1266127824$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBottomSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsBottomSheet_BankAccount$lambda$5;
                    FundingDetailsBottomSheet_BankAccount$lambda$5 = FundingDetailsBottomSheetKt.FundingDetailsBottomSheet_BankAccount$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsBottomSheet_BankAccount$lambda$5;
                }
            });
        }
    }
}
