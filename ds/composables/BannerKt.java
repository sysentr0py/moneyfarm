package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.CallToActionModel;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Banner.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u001ac\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u000e\u001a3\u0010\u000f\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bH\u0003¢\u0006\u0002\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0013H\u0003¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010 \u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a\r\u0010!\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0016¨\u0006\""}, d2 = {"Banner", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "content", "illustration", "", "remoteIllustrationUrl", "onDismiss", "Lkotlin/Function0;", "cta", "Lcom/moneyfarm/ds/composables/models/CallToActionModel;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/ds/composables/models/CallToActionModel;Landroidx/compose/runtime/Composer;II)V", "BannerHeader", "onIconClick", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "BannerButtonContent", "(Landroidx/compose/runtime/Composer;I)V", "BannerButtonPreview", "BannerIllustrationButtonContent", "BannerIllustrationButtonPreview", "BannerLinkContent", "BannerLinkPreview", "BannerIllustrationLinkContent", "BannerIllustrationLinkPreview", "BannerNoCtaContent", "BannerNoCtaPreview", "BannerIllustrationNoCtaContent", "BannerIllustrationNoCtaPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BannerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Banner$lambda$8(Modifier modifier, String str, String str2, Integer num, String str3, Function0 function0, CallToActionModel callToActionModel, int i, int i2, Composer composer, int i3) {
        Banner(modifier, str, str2, num, str3, function0, callToActionModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerButtonContent$lambda$17(int i, Composer composer, int i2) {
        BannerButtonContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerButtonPreview$lambda$18(int i, Composer composer, int i2) {
        BannerButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerHeader$lambda$10(String str, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        BannerHeader(str, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerIllustrationButtonContent$lambda$21(int i, Composer composer, int i2) {
        BannerIllustrationButtonContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerIllustrationButtonPreview$lambda$22(int i, Composer composer, int i2) {
        BannerIllustrationButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerIllustrationLinkContent$lambda$29(int i, Composer composer, int i2) {
        BannerIllustrationLinkContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerIllustrationLinkPreview$lambda$30(int i, Composer composer, int i2) {
        BannerIllustrationLinkPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerIllustrationNoCtaContent$lambda$33(int i, Composer composer, int i2) {
        BannerIllustrationNoCtaContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerIllustrationNoCtaPreview$lambda$34(int i, Composer composer, int i2) {
        BannerIllustrationNoCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerLinkContent$lambda$25(int i, Composer composer, int i2) {
        BannerLinkContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerLinkPreview$lambda$26(int i, Composer composer, int i2) {
        BannerLinkPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerNoCtaContent$lambda$31(int i, Composer composer, int i2) {
        BannerNoCtaContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerNoCtaPreview$lambda$32(int i, Composer composer, int i2) {
        BannerNoCtaPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$14(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Banner(Modifier modifier, String str, String str2, Integer num, String str3, Function0<Unit> function0, CallToActionModel callToActionModel, Composer composer, final int i, final int i2) {
        int i3;
        final String str4;
        int i4;
        final String str5;
        int i5;
        Integer num2;
        int i6;
        String str6;
        int i7;
        Function0<Unit> function02;
        int i8;
        final Modifier modifier2;
        final String str7;
        final String str8;
        final Integer num3;
        final String str9;
        final Function0<Unit> function03;
        final CallToActionModel callToActionModel2;
        ScopeUpdateScope endRestartGroup;
        int i9;
        Modifier modifier3;
        ComposableLambda rememberComposableLambda;
        ComposableLambda composableLambda;
        Integer num4;
        Composer startRestartGroup = composer.startRestartGroup(1734363947);
        ComposerKt.sourceInformation(startRestartGroup, "C(Banner)N(modifier,title,content,illustration,remoteIllustrationUrl,onDismiss,cta)33@1341L2,38@1452L68,36@1388L765:Banner.kt#o4hur0");
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            str4 = str;
            i3 |= startRestartGroup.changed(str4) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                str5 = str2;
                i3 |= startRestartGroup.changed(str5) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    num2 = num;
                    i3 |= startRestartGroup.changed(num2) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        str6 = str3;
                        i3 |= startRestartGroup.changed(str6) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((196608 & i) == 0) {
                            function02 = function0;
                            i3 |= startRestartGroup.changedInstance(function02) ? 131072 : 65536;
                            i8 = i2 & 64;
                            if (i8 == 0) {
                                i3 |= 1572864;
                            } else if ((i & 1572864) == 0) {
                                i3 |= startRestartGroup.changed(callToActionModel) ? 1048576 : 524288;
                            }
                            if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                                startRestartGroup.skipToGroupEnd();
                                modifier2 = modifier;
                                str7 = str4;
                                str8 = str5;
                                num3 = num2;
                                str9 = str6;
                                function03 = function02;
                                callToActionModel2 = callToActionModel;
                            } else {
                                if (i10 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                    i9 = i5;
                                } else {
                                    i9 = i5;
                                    modifier3 = modifier;
                                }
                                ComposableLambda composableLambda2 = null;
                                if (i11 != 0) {
                                    str4 = null;
                                }
                                if (i4 != 0) {
                                    str5 = null;
                                }
                                final Integer num5 = i9 != 0 ? null : num2;
                                final String str10 = i6 != 0 ? null : str6;
                                if (i7 != 0) {
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 276449581, "CC(remember):Banner.kt#9igjgp");
                                    Object rememberedValue = startRestartGroup.rememberedValue();
                                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda6
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Unit unit;
                                                unit = Unit.INSTANCE;
                                                return unit;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue);
                                    }
                                    function03 = (Function0) rememberedValue;
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                } else {
                                    function03 = function02;
                                }
                                final CallToActionModel callToActionModel3 = i8 != 0 ? null : callToActionModel;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1734363947, i3, -1, "com.moneyfarm.ds.composables.Banner (Banner.kt:35)");
                                }
                                if (str5 == null) {
                                    startRestartGroup.startReplaceGroup(-19789911);
                                    startRestartGroup.endReplaceGroup();
                                    rememberComposableLambda = null;
                                } else {
                                    startRestartGroup.startReplaceGroup(-19789910);
                                    ComposerKt.sourceInformation(startRestartGroup, "*41@1555L37");
                                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1026636604, true, new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit Banner$lambda$3$lambda$2;
                                            Banner$lambda$3$lambda$2 = BannerKt.Banner$lambda$3$lambda$2(str5, (Composer) obj, ((Integer) obj2).intValue());
                                            return Banner$lambda$3$lambda$2;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                }
                                if (num5 != null) {
                                    startRestartGroup.startReplaceGroup(-19676605);
                                    ComposerKt.sourceInformation(startRestartGroup, "44@1680L52");
                                    composableLambda = ComposableLambdaKt.rememberComposableLambda(-1536990785, true, new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit Banner$lambda$4;
                                            Banner$lambda$4 = BannerKt.Banner$lambda$4(num5, (Composer) obj, ((Integer) obj2).intValue());
                                            return Banner$lambda$4;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                } else if (str10 != null) {
                                    startRestartGroup.startReplaceGroup(-19546188);
                                    ComposerKt.sourceInformation(startRestartGroup, "48@1811L67");
                                    composableLambda = ComposableLambdaKt.rememberComposableLambda(-1101069784, true, new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda9
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit Banner$lambda$5;
                                            Banner$lambda$5 = BannerKt.Banner$lambda$5(str10, (Composer) obj, ((Integer) obj2).intValue());
                                            return Banner$lambda$5;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    startRestartGroup.startReplaceGroup(-19429102);
                                    startRestartGroup.endReplaceGroup();
                                    composableLambda = null;
                                }
                                CardStyle.Tertiary tertiary = CardStyle.Tertiary.INSTANCE;
                                if (callToActionModel3 != null) {
                                    startRestartGroup.startReplaceGroup(-19335636);
                                    ComposerKt.sourceInformation(startRestartGroup, "56@2019L83");
                                    num4 = num5;
                                    composableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1528184024, true, new Function3() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda10
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            Unit Banner$lambda$6;
                                            Banner$lambda$6 = BannerKt.Banner$lambda$6(CallToActionModel.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                            return Banner$lambda$6;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    num4 = num5;
                                    startRestartGroup.startReplaceGroup(-19225989);
                                    startRestartGroup.endReplaceGroup();
                                }
                                CallToActionModel callToActionModel4 = callToActionModel3;
                                InfoSmallCardKt.InfoSmallCardImpl(modifier3, ComposableLambdaKt.rememberComposableLambda(-1917444472, true, new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit Banner$lambda$7;
                                        Banner$lambda$7 = BannerKt.Banner$lambda$7(str4, function03, (Composer) obj, ((Integer) obj2).intValue());
                                        return Banner$lambda$7;
                                    }
                                }, startRestartGroup, 54), rememberComposableLambda, composableLambda, composableLambda2, tertiary, startRestartGroup, (i3 & 14) | 196656, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                str7 = str4;
                                str8 = str5;
                                callToActionModel2 = callToActionModel4;
                                str9 = str10;
                                modifier2 = modifier3;
                                num3 = num4;
                            }
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit Banner$lambda$8;
                                        Banner$lambda$8 = BannerKt.Banner$lambda$8(Modifier.this, str7, str8, num3, str9, function03, callToActionModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return Banner$lambda$8;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        function02 = function0;
                        i8 = i2 & 64;
                        if (i8 == 0) {
                        }
                        if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    str6 = str3;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    function02 = function0;
                    i8 = i2 & 64;
                    if (i8 == 0) {
                    }
                    if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                num2 = num;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                str6 = str3;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                function02 = function0;
                i8 = i2 & 64;
                if (i8 == 0) {
                }
                if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            str5 = str2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            num2 = num;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            str6 = str3;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            function02 = function0;
            i8 = i2 & 64;
            if (i8 == 0) {
            }
            if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        str4 = str;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        str5 = str2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        num2 = num;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        str6 = str3;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        function02 = function0;
        i8 = i2 & 64;
        if (i8 == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Banner$lambda$7(String str, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1466L44:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1917444472, i, -1, "com.moneyfarm.ds.composables.Banner.<anonymous> (Banner.kt:39)");
            }
            BannerHeader(str, null, function0, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Banner$lambda$3$lambda$2(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1579L11:Banner.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1026636604, i, -1, "com.moneyfarm.ds.composables.Banner.<anonymous>.<anonymous> (Banner.kt:41)");
            }
            InfoSmallCardDefaults.INSTANCE.Content(str, null, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Banner$lambda$4(Integer num, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1704L26:Banner.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1536990785, i, -1, "com.moneyfarm.ds.composables.Banner.<anonymous> (Banner.kt:44)");
            }
            InfoSmallCardDefaults.INSTANCE.Illustration(num.intValue(), null, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Banner$lambda$5(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@1835L41:Banner.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1101069784, i, -1, "com.moneyfarm.ds.composables.Banner.<anonymous> (Banner.kt:48)");
            }
            InfoSmallCardDefaults.INSTANCE.RemoteIllustration(str, null, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Banner$lambda$6(CallToActionModel callToActionModel, ColumnScope InfoSmallCardImpl, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCardImpl, "$this$InfoSmallCardImpl");
        ComposerKt.sourceInformation(composer, "C57@2037L51:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1528184024, i, -1, "com.moneyfarm.ds.composables.Banner.<anonymous> (Banner.kt:57)");
            }
            GenericCtaKt.GenericCta(callToActionModel, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void BannerHeader(final String str, Modifier modifier, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function0<Unit> function02;
        final Modifier modifier3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        Composer startRestartGroup = composer.startRestartGroup(-1795938595);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerHeader)N(title,modifier,onIconClick)68@2282L654:Banner.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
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
                if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    function03 = function02;
                } else {
                    Modifier modifier5 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    Function0<Unit> function04 = i4 != 0 ? null : function02;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1795938595, i3, -1, "com.moneyfarm.ds.composables.BannerHeader (Banner.kt:67)");
                    }
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, startRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -967436340, "C:Banner.kt#o4hur0");
                    if (str == null) {
                        startRestartGroup.startReplaceGroup(-969892223);
                    } else {
                        startRestartGroup.startReplaceGroup(-967430265);
                        ComposerKt.sourceInformation(startRestartGroup, "74@2515L12");
                        InfoSmallCardDefaults.INSTANCE.Title(str, null, startRestartGroup, (i3 & 14) | 384, 2);
                    }
                    startRestartGroup.endReplaceGroup();
                    if (function04 != null) {
                        startRestartGroup.startReplaceGroup(-967329670);
                        ComposerKt.sourceInformation(startRestartGroup, "80@2722L6,77@2585L335");
                        modifier4 = modifier5;
                        UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), "Dismiss", ClickableKt.m687clickableoSLSa3U$default(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), false, null, null, null, function04, 15, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 48);
                    } else {
                        modifier4 = modifier5;
                        startRestartGroup.startReplaceGroup(-969892223);
                    }
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    function03 = function04;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit BannerHeader$lambda$10;
                            BannerHeader$lambda$10 = BannerKt.BannerHeader$lambda$10(str, modifier3, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return BannerHeader$lambda$10;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-451028035);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)91@3026L140,91@3011L155:Banner.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-451028035, i2, -1, "com.moneyfarm.ds.composables.Preview (Banner.kt:90)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-716143815, true, new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13;
                    Preview$lambda$13 = BannerKt.Preview$lambda$13(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$14;
                    Preview$lambda$14 = BannerKt.Preview$lambda$14(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@3044L116,92@3036L124:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-716143815, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (Banner.kt:92)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1510546051, true, new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13$lambda$12;
                    Preview$lambda$13$lambda$12 = BannerKt.Preview$lambda$13$lambda$12(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13$lambda$12(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@3058L92:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1510546051, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (Banner.kt:93)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1832157065, "C94@3127L9:Banner.kt#o4hur0");
            function2.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void BannerButtonContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1904148543);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerButtonContent)106@3366L2,103@3233L142:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1904148543, i, -1, "com.moneyfarm.ds.composables.BannerButtonContent (Banner.kt:102)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 230688001, "CC(remember):Banner.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Banner(null, "Lorem Ipsum", DSExtensionsKt.LOREM_IPSUM_SHORT, null, null, null, new ButtonSimpleModel("Some Action", false, false, null, null, null, (Function0) rememberedValue, 62, null), startRestartGroup, 432, 57);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerButtonContent$lambda$17;
                    BannerButtonContent$lambda$17 = BannerKt.BannerButtonContent$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerButtonContent$lambda$17;
                }
            });
        }
    }

    public static final void BannerButtonPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2040676786);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerButtonPreview)113@3450L45:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2040676786, i, -1, "com.moneyfarm.ds.composables.BannerButtonPreview (Banner.kt:112)");
            }
            Preview(ComposableSingletons$BannerKt.INSTANCE.m11491getLambda$1150631893$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerButtonPreview$lambda$18;
                    BannerButtonPreview$lambda$18 = BannerKt.BannerButtonPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerButtonPreview$lambda$18;
                }
            });
        }
    }

    public static final void BannerIllustrationButtonContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1842829361);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerIllustrationButtonContent)125@3782L2,121@3583L208:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1842829361, i, -1, "com.moneyfarm.ds.composables.BannerIllustrationButtonContent (Banner.kt:120)");
            }
            int i2 = R.drawable.ic_markdown_list_item_biscotto;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1432480911, "CC(remember):Banner.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Banner(null, "Lorem Ipsum", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(i2), null, null, new ButtonSimpleModel("Some Action", false, false, null, null, null, (Function0) rememberedValue, 62, null), startRestartGroup, 432, 49);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerIllustrationButtonContent$lambda$21;
                    BannerIllustrationButtonContent$lambda$21 = BannerKt.BannerIllustrationButtonContent$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerIllustrationButtonContent$lambda$21;
                }
            });
        }
    }

    public static final void BannerIllustrationButtonPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1492687394);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerIllustrationButtonPreview)132@3878L57:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1492687394, i, -1, "com.moneyfarm.ds.composables.BannerIllustrationButtonPreview (Banner.kt:131)");
            }
            Preview(ComposableSingletons$BannerKt.INSTANCE.getLambda$448234555$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerIllustrationButtonPreview$lambda$22;
                    BannerIllustrationButtonPreview$lambda$22 = BannerKt.BannerIllustrationButtonPreview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerIllustrationButtonPreview$lambda$22;
                }
            });
        }
    }

    public static final void BannerLinkContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(530023927);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerLinkContent)143@4140L2,140@4009L140:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(530023927, i, -1, "com.moneyfarm.ds.composables.BannerLinkContent (Banner.kt:139)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1748107943, "CC(remember):Banner.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Banner(null, "Lorem Ipsum", DSExtensionsKt.LOREM_IPSUM_SHORT, null, null, null, new LinkSimpleModel("Some Action", false, false, null, null, (Function0) rememberedValue, 30, null), startRestartGroup, 432, 57);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerLinkContent$lambda$25;
                    BannerLinkContent$lambda$25 = BannerKt.BannerLinkContent$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerLinkContent$lambda$25;
                }
            });
        }
    }

    public static final void BannerLinkPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(880165894);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerLinkPreview)150@4222L43:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(880165894, i, -1, "com.moneyfarm.ds.composables.BannerLinkPreview (Banner.kt:149)");
            }
            Preview(ComposableSingletons$BannerKt.INSTANCE.m11492getLambda$39577309$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerLinkPreview$lambda$26;
                    BannerLinkPreview$lambda$26 = BannerKt.BannerLinkPreview$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerLinkPreview$lambda$26;
                }
            });
        }
    }

    public static final void BannerIllustrationLinkContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-895102585);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerIllustrationLinkContent)162@4548L2,158@4351L206:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-895102585, i, -1, "com.moneyfarm.ds.composables.BannerIllustrationLinkContent (Banner.kt:157)");
            }
            int i2 = R.drawable.ic_markdown_list_item_biscotto;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1200116055, "CC(remember):Banner.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Banner(null, "Lorem Ipsum", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(i2), null, null, new LinkSimpleModel("Some Action", false, false, null, null, (Function0) rememberedValue, 30, null), startRestartGroup, 432, 49);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerIllustrationLinkContent$lambda$29;
                    BannerIllustrationLinkContent$lambda$29 = BannerKt.BannerIllustrationLinkContent$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerIllustrationLinkContent$lambda$29;
                }
            });
        }
    }

    public static final void BannerIllustrationLinkPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-544960618);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerIllustrationLinkPreview)169@4642L55:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-544960618, i, -1, "com.moneyfarm.ds.composables.BannerIllustrationLinkPreview (Banner.kt:168)");
            }
            Preview(ComposableSingletons$BannerKt.INSTANCE.getLambda$1450352947$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerIllustrationLinkPreview$lambda$30;
                    BannerIllustrationLinkPreview$lambda$30 = BannerKt.BannerIllustrationLinkPreview$lambda$30(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerIllustrationLinkPreview$lambda$30;
                }
            });
        }
    }

    public static final void BannerNoCtaContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-759828810);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerNoCtaContent)177@4772L80:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-759828810, i, -1, "com.moneyfarm.ds.composables.BannerNoCtaContent (Banner.kt:176)");
            }
            Banner(null, "Lorem Ipsum", DSExtensionsKt.LOREM_IPSUM_SHORT, null, null, null, null, startRestartGroup, 432, 121);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerNoCtaContent$lambda$31;
                    BannerNoCtaContent$lambda$31 = BannerKt.BannerNoCtaContent$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerNoCtaContent$lambda$31;
                }
            });
        }
    }

    public static final void BannerNoCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-409686843);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerNoCtaPreview)186@4926L44:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-409686843, i, -1, "com.moneyfarm.ds.composables.BannerNoCtaPreview (Banner.kt:185)");
            }
            Preview(ComposableSingletons$BannerKt.INSTANCE.getLambda$1143044936$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerNoCtaPreview$lambda$32;
                    BannerNoCtaPreview$lambda$32 = BannerKt.BannerNoCtaPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerNoCtaPreview$lambda$32;
                }
            });
        }
    }

    public static final void BannerIllustrationNoCtaContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1989077722);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerIllustrationNoCtaContent)194@5057L146:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1989077722, i, -1, "com.moneyfarm.ds.composables.BannerIllustrationNoCtaContent (Banner.kt:193)");
            }
            Banner(null, "Lorem Ipsum", DSExtensionsKt.LOREM_IPSUM_SHORT, Integer.valueOf(R.drawable.ic_markdown_list_item_biscotto), null, null, null, startRestartGroup, 432, 113);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerIllustrationNoCtaContent$lambda$33;
                    BannerIllustrationNoCtaContent$lambda$33 = BannerKt.BannerIllustrationNoCtaContent$lambda$33(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerIllustrationNoCtaContent$lambda$33;
                }
            });
        }
    }

    public static final void BannerIllustrationNoCtaPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1638935755);
        ComposerKt.sourceInformation(startRestartGroup, "C(BannerIllustrationNoCtaPreview)204@5289L56:Banner.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1638935755, i, -1, "com.moneyfarm.ds.composables.BannerIllustrationNoCtaPreview (Banner.kt:203)");
            }
            Preview(ComposableSingletons$BannerKt.INSTANCE.getLambda$86242616$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BannerKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BannerIllustrationNoCtaPreview$lambda$34;
                    BannerIllustrationNoCtaPreview$lambda$34 = BannerKt.BannerIllustrationNoCtaPreview$lambda$34(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BannerIllustrationNoCtaPreview$lambda$34;
                }
            });
        }
    }
}
