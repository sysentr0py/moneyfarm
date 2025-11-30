package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.composables.InfoSmallCardStyleProvider;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoSmallCard.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001as\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a\u0088\u0001\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0015\b\u0002\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013¢\u0006\u0002\b\u000f2 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00102\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00012\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"InfoSmallCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "content", "illustration", "", "remoteIllustrationUrl", "style", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "cta", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/moneyfarm/ds/composables/models/CardStyle;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "InfoSmallCardImpl", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lcom/moneyfarm/ds/composables/models/CardStyle;Landroidx/compose/runtime/Composer;II)V", "InfoSmallCardPreview", "args", "Lcom/moneyfarm/ds/composables/InfoSmallCardStyleProvider$Args;", "(Lcom/moneyfarm/ds/composables/InfoSmallCardStyleProvider$Args;Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InfoSmallCardKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCard$lambda$6(Modifier modifier, String str, String str2, Integer num, String str3, CardStyle cardStyle, Function3 function3, int i, int i2, Composer composer, int i3) {
        InfoSmallCard(modifier, str, str2, num, str3, cardStyle, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardImpl$lambda$11(Modifier modifier, Function2 function2, Function2 function22, Function2 function23, Function3 function3, CardStyle cardStyle, int i, int i2, Composer composer, int i3) {
        InfoSmallCardImpl(modifier, function2, function22, function23, function3, cardStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardPreview$lambda$14(InfoSmallCardStyleProvider.Args args, int i, Composer composer, int i2) {
        InfoSmallCardPreview(args, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InfoSmallCard(Modifier modifier, String str, String str2, Integer num, String str3, CardStyle cardStyle, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final String str4;
        int i4;
        int i5;
        Integer num2;
        int i6;
        String str5;
        int i7;
        int i8;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32;
        final Modifier modifier3;
        final String str6;
        final Integer num3;
        final String str7;
        final String str8;
        final CardStyle cardStyle2;
        ScopeUpdateScope endRestartGroup;
        ComposableLambda rememberComposableLambda;
        ComposableLambda rememberComposableLambda2;
        Composer startRestartGroup = composer.startRestartGroup(-1609024694);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSmallCard)N(modifier,title,content,illustration,remoteIllustrationUrl,style,cta)43@1712L570:InfoSmallCard.kt#o4hur0");
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            str4 = str;
            i3 |= startRestartGroup.changed(str4) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(str2) ? 256 : 128;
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
                        str5 = str3;
                        i3 |= startRestartGroup.changed(str5) ? 16384 : 8192;
                        i7 = i2 & 32;
                        int i11 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        if (i7 == 0) {
                            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i11 = (i & 262144) == 0 ? startRestartGroup.changed(cardStyle) : startRestartGroup.changedInstance(cardStyle) ? 131072 : 65536;
                            }
                            i8 = i2 & 64;
                            if (i8 == 0) {
                                i3 |= 1572864;
                            } else if ((i & 1572864) == 0) {
                                i3 |= startRestartGroup.changedInstance(function3) ? 1048576 : 524288;
                            }
                            if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                                startRestartGroup.skipToGroupEnd();
                                function32 = function3;
                                modifier3 = modifier2;
                                str6 = str4;
                                num3 = num2;
                                str7 = str5;
                                str8 = str2;
                                cardStyle2 = cardStyle;
                            } else {
                                Modifier modifier4 = i9 != 0 ? Modifier.INSTANCE : modifier2;
                                ComposableLambda composableLambda = null;
                                if (i10 != 0) {
                                    str4 = null;
                                }
                                final String str9 = i4 != 0 ? null : str2;
                                final Integer num4 = i5 != 0 ? null : num2;
                                str7 = i6 != 0 ? null : str5;
                                CardStyle cardStyle3 = i7 != 0 ? CardStyle.Surface.INSTANCE : cardStyle;
                                Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33 = i8 != 0 ? null : function3;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1609024694, i3, -1, "com.moneyfarm.ds.composables.InfoSmallCard (InfoSmallCard.kt:42)");
                                }
                                if (str4 == null) {
                                    startRestartGroup.startReplaceGroup(1675713964);
                                    startRestartGroup.endReplaceGroup();
                                    rememberComposableLambda = null;
                                } else {
                                    startRestartGroup.startReplaceGroup(1675713965);
                                    ComposerKt.sourceInformation(startRestartGroup, "*45@1789L35");
                                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1815147459, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit InfoSmallCard$lambda$1$lambda$0;
                                            InfoSmallCard$lambda$1$lambda$0 = InfoSmallCardKt.InfoSmallCard$lambda$1$lambda$0(str4, (Composer) obj, ((Integer) obj2).intValue());
                                            return InfoSmallCard$lambda$1$lambda$0;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                }
                                if (str9 == null) {
                                    startRestartGroup.startReplaceGroup(1675785450);
                                    startRestartGroup.endReplaceGroup();
                                    rememberComposableLambda2 = null;
                                } else {
                                    startRestartGroup.startReplaceGroup(1675785451);
                                    ComposerKt.sourceInformation(startRestartGroup, "*46@1861L37");
                                    rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(892564837, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit InfoSmallCard$lambda$3$lambda$2;
                                            InfoSmallCard$lambda$3$lambda$2 = InfoSmallCardKt.InfoSmallCard$lambda$3$lambda$2(str9, (Composer) obj, ((Integer) obj2).intValue());
                                            return InfoSmallCard$lambda$3$lambda$2;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                }
                                if (num4 != null) {
                                    startRestartGroup.startReplaceGroup(1675898756);
                                    ComposerKt.sourceInformation(startRestartGroup, "49@1986L52");
                                    composableLambda = ComposableLambdaKt.rememberComposableLambda(-321136484, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit InfoSmallCard$lambda$4;
                                            InfoSmallCard$lambda$4 = InfoSmallCardKt.InfoSmallCard$lambda$4(num4, (Composer) obj, ((Integer) obj2).intValue());
                                            return InfoSmallCard$lambda$4;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                } else if (str7 != null) {
                                    startRestartGroup.startReplaceGroup(1676029173);
                                    ComposerKt.sourceInformation(startRestartGroup, "53@2117L67");
                                    composableLambda = ComposableLambdaKt.rememberComposableLambda(-247232763, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit InfoSmallCard$lambda$5;
                                            InfoSmallCard$lambda$5 = InfoSmallCardKt.InfoSmallCard$lambda$5(str7, (Composer) obj, ((Integer) obj2).intValue());
                                            return InfoSmallCard$lambda$5;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    startRestartGroup.startReplaceGroup(1676146259);
                                    startRestartGroup.endReplaceGroup();
                                }
                                InfoSmallCardImpl(modifier4, rememberComposableLambda, rememberComposableLambda2, composableLambda, function33, cardStyle3, startRestartGroup, (i3 & 14) | (57344 & (i3 >> 6)) | (458752 & i3), 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                num3 = num4;
                                str6 = str4;
                                function32 = function33;
                                cardStyle2 = cardStyle3;
                                str8 = str9;
                                modifier3 = modifier4;
                            }
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit InfoSmallCard$lambda$6;
                                        InfoSmallCard$lambda$6 = InfoSmallCardKt.InfoSmallCard$lambda$6(Modifier.this, str6, str8, num3, str7, cardStyle2, function32, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return InfoSmallCard$lambda$6;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i3 |= i11;
                        i8 = i2 & 64;
                        if (i8 == 0) {
                        }
                        if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    str5 = str3;
                    i7 = i2 & 32;
                    int i112 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    if (i7 == 0) {
                    }
                    i3 |= i112;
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
                str5 = str3;
                i7 = i2 & 32;
                int i1122 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                if (i7 == 0) {
                }
                i3 |= i1122;
                i8 = i2 & 64;
                if (i8 == 0) {
                }
                if (startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            num2 = num;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            str5 = str3;
            i7 = i2 & 32;
            int i11222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if (i7 == 0) {
            }
            i3 |= i11222;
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
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        num2 = num;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        str5 = str3;
        i7 = i2 & 32;
        int i112222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if (i7 == 0) {
        }
        i3 |= i112222;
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
    public static final Unit InfoSmallCard$lambda$1$lambda$0(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C45@1813L9:InfoSmallCard.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1815147459, i, -1, "com.moneyfarm.ds.composables.InfoSmallCard.<anonymous>.<anonymous> (InfoSmallCard.kt:45)");
            }
            InfoSmallCardDefaults.INSTANCE.Title(str, null, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCard$lambda$3$lambda$2(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@1885L11:InfoSmallCard.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(892564837, i, -1, "com.moneyfarm.ds.composables.InfoSmallCard.<anonymous>.<anonymous> (InfoSmallCard.kt:46)");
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
    public static final Unit InfoSmallCard$lambda$4(Integer num, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@2010L26:InfoSmallCard.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-321136484, i, -1, "com.moneyfarm.ds.composables.InfoSmallCard.<anonymous> (InfoSmallCard.kt:49)");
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
    public static final Unit InfoSmallCard$lambda$5(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2141L41:InfoSmallCard.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-247232763, i, -1, "com.moneyfarm.ds.composables.InfoSmallCard.<anonymous> (InfoSmallCard.kt:53)");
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InfoSmallCardImpl(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function2<? super Composer, ? super Integer, Unit> function23, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, CardStyle cardStyle, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Function2<? super Composer, ? super Integer, Unit> function24;
        int i4;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        int i5;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        int i6;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32;
        int i7;
        Composer composer2;
        final CardStyle cardStyle2;
        Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(1736796757);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSmallCardImpl)N(modifier,title,content,illustration,cta,style)75@2714L622,71@2609L727:InfoSmallCard.kt#o4hur0");
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function24 = function2;
            i3 |= startRestartGroup.changedInstance(function24) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function25 = function22;
                i3 |= startRestartGroup.changedInstance(function25) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function26 = function23;
                    i3 |= startRestartGroup.changedInstance(function26) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        function32 = function3;
                        i3 |= startRestartGroup.changedInstance(function32) ? 16384 : 8192;
                        i7 = i2 & 32;
                        int i10 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        if (i7 == 0) {
                            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i10 = (i & 262144) == 0 ? startRestartGroup.changed(cardStyle) : startRestartGroup.changedInstance(cardStyle) ? 131072 : 65536;
                            }
                            if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
                                composer2 = startRestartGroup;
                                composer2.skipToGroupEnd();
                                cardStyle2 = cardStyle;
                                companion = modifier2;
                            } else {
                                companion = i8 != 0 ? Modifier.INSTANCE : modifier2;
                                if (i9 != 0) {
                                    function24 = null;
                                }
                                if (i4 != 0) {
                                    function25 = null;
                                }
                                if (i5 != 0) {
                                    function26 = null;
                                }
                                if (i6 != 0) {
                                    function32 = null;
                                }
                                CardStyle.Surface surface = i7 != 0 ? CardStyle.Surface.INSTANCE : cardStyle;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1736796757, i3, -1, "com.moneyfarm.ds.composables.InfoSmallCardImpl (InfoSmallCard.kt:71)");
                                }
                                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), CardBorder.Default.INSTANCE, surface, ComposableLambdaKt.rememberComposableLambda(-1847582173, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit InfoSmallCardImpl$lambda$10;
                                        InfoSmallCardImpl$lambda$10 = InfoSmallCardKt.InfoSmallCardImpl$lambda$10(Function2.this, function32, function24, function25, (Composer) obj, ((Integer) obj2).intValue());
                                        return InfoSmallCardImpl$lambda$10;
                                    }
                                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 9) & 896) | 3120, 0);
                                composer2 = startRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                cardStyle2 = surface;
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function27 = function24;
                            final Function2<? super Composer, ? super Integer, Unit> function28 = function25;
                            final Function2<? super Composer, ? super Integer, Unit> function29 = function26;
                            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33 = function32;
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                                final Modifier modifier3 = companion;
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit InfoSmallCardImpl$lambda$11;
                                        InfoSmallCardImpl$lambda$11 = InfoSmallCardKt.InfoSmallCardImpl$lambda$11(Modifier.this, function27, function28, function29, function33, cardStyle2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return InfoSmallCardImpl$lambda$11;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i3 |= i10;
                        if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
                        }
                        final Function2 function272 = function24;
                        final Function2 function282 = function25;
                        final Function2 function292 = function26;
                        final Function3 function332 = function32;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    function32 = function3;
                    i7 = i2 & 32;
                    int i102 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    if (i7 == 0) {
                    }
                    i3 |= i102;
                    if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
                    }
                    final Function2 function2722 = function24;
                    final Function2 function2822 = function25;
                    final Function2 function2922 = function26;
                    final Function3 function3322 = function32;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                function26 = function23;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                function32 = function3;
                i7 = i2 & 32;
                int i1022 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                if (i7 == 0) {
                }
                i3 |= i1022;
                if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
                }
                final Function2 function27222 = function24;
                final Function2 function28222 = function25;
                final Function2 function29222 = function26;
                final Function3 function33222 = function32;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function25 = function22;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function26 = function23;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            function32 = function3;
            i7 = i2 & 32;
            int i10222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if (i7 == 0) {
            }
            i3 |= i10222;
            if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
            }
            final Function2 function272222 = function24;
            final Function2 function282222 = function25;
            final Function2 function292222 = function26;
            final Function3 function332222 = function32;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        function24 = function2;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function25 = function22;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function26 = function23;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        function32 = function3;
        i7 = i2 & 32;
        int i102222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if (i7 == 0) {
        }
        i3 |= i102222;
        if (startRestartGroup.shouldExecute((i3 & 74899) == 74898, i3 & 1)) {
        }
        final Function2 function2722222 = function24;
        final Function2 function2822222 = function25;
        final Function2 function2922222 = function26;
        final Function3 function3322222 = function32;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardImpl$lambda$10(Function2 function2, Function3 function3, Function2 function22, Function2 function23, Composer composer, int i) {
        Modifier.Companion paddingIfNotEmpty;
        ComposerKt.sourceInformation(composer, "C76@2720L614:InfoSmallCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1847582173, i, -1, "com.moneyfarm.ds.composables.InfoSmallCardImpl.<anonymous> (InfoSmallCard.kt:76)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 54);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1789887984, "C83@2956L372:InfoSmallCard.kt#o4hur0");
            if (function2 == null) {
                composer.startReplaceGroup(-1789886374);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1189187719);
                ComposerKt.sourceInformation(composer, "81@2938L8");
                function2.invoke(composer, 0);
                composer.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1671573147, "C84@2977L310:InfoSmallCard.kt#o4hur0");
            if (function3 == null) {
                paddingIfNotEmpty = Modifier.INSTANCE;
            } else {
                paddingIfNotEmpty = SpacersKt.paddingIfNotEmpty(Modifier.INSTANCE, PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null));
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, paddingIfNotEmpty);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1556045311, "C:InfoSmallCard.kt#o4hur0");
            if (function22 == null) {
                composer.startReplaceGroup(1556050982);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2028014789);
                ComposerKt.sourceInformation(composer, "91@3231L8");
                function22.invoke(composer, 0);
                composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (function23 != null) {
                composer.startReplaceGroup(-2028013701);
                ComposerKt.sourceInformation(composer, "92@3265L8");
                function23.invoke(composer, 0);
                composer.endReplaceGroup();
                Unit unit3 = Unit.INSTANCE;
            } else {
                composer.startReplaceGroup(1556084710);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (function3 == null) {
                composer.startReplaceGroup(-1671256980);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(500277813);
                ComposerKt.sourceInformation(composer, "95@3306L12");
                function3.invoke(columnScopeInstance, composer, 6);
                composer.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    public static final void InfoSmallCardPreview(@PreviewParameter(provider = InfoSmallCardStyleProvider.class) final InfoSmallCardStyleProvider.Args args, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(args, "args");
        Composer startRestartGroup = composer.startRestartGroup(424156311);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSmallCardPreview)N(args)197@6726L288,197@6711L303:InfoSmallCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(args) : startRestartGroup.changedInstance(args) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(424156311, i2, -1, "com.moneyfarm.ds.composables.InfoSmallCardPreview (InfoSmallCard.kt:197)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1161740955, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSmallCardPreview$lambda$13;
                    InfoSmallCardPreview$lambda$13 = InfoSmallCardKt.InfoSmallCardPreview$lambda$13(InfoSmallCardStyleProvider.Args.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSmallCardPreview$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSmallCardPreview$lambda$14;
                    InfoSmallCardPreview$lambda$14 = InfoSmallCardKt.InfoSmallCardPreview$lambda$14(InfoSmallCardStyleProvider.Args.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSmallCardPreview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardPreview$lambda$13(final InfoSmallCardStyleProvider.Args args, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C198@6740L272,198@6732L280:InfoSmallCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1161740955, i, -1, "com.moneyfarm.ds.composables.InfoSmallCardPreview.<anonymous> (InfoSmallCard.kt:198)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1689310505, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoSmallCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSmallCardPreview$lambda$13$lambda$12;
                    InfoSmallCardPreview$lambda$13$lambda$12 = InfoSmallCardKt.InfoSmallCardPreview$lambda$13$lambda$12(InfoSmallCardStyleProvider.Args.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSmallCardPreview$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardPreview$lambda$13$lambda$12(InfoSmallCardStyleProvider.Args args, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C199@6750L256:InfoSmallCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1689310505, i, -1, "com.moneyfarm.ds.composables.InfoSmallCardPreview.<anonymous>.<anonymous> (InfoSmallCard.kt:199)");
            }
            InfoSmallCard(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM()), args.getTitle(), args.getContent(), args.getIllustration(), null, args.getStyle(), args.getCta(), composer, 6, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
